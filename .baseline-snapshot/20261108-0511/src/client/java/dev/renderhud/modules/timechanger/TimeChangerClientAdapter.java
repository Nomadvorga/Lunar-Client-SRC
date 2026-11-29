package dev.renderhud.modules.timechanger;

import java.time.Clock;
import java.time.ZoneId;
import java.util.Objects;

/**
 * Client-side policy adapter.  It can only talk to an explicitly supplied
 * render-local hook; it has no Minecraft world reference and cannot send
 * packets or mutate shared world state by itself.
 */
public final class TimeChangerClientAdapter {
    private final TimeChangerRenderHook hook;
    private final Clock clock;
    private final ZoneId zone;
    private TimeChangerSettings settings = new TimeChangerSettings();
    private boolean active;

    public TimeChangerClientAdapter(TimeChangerRenderHook hook) {
        this(hook, Clock.systemDefaultZone());
    }

    public TimeChangerClientAdapter(TimeChangerRenderHook hook, Clock clock) {
        this.hook = Objects.requireNonNull(hook, "hook");
        this.clock = Objects.requireNonNull(clock, "clock");
        this.zone = clock.getZone();
    }

    public synchronized void updateSettings(TimeChangerSettings next) {
        TimeChangerSettings copy = Objects.requireNonNull(next, "next").copy();
        copy.normalize();
        settings = copy;
    }

    public synchronized TimeChangerSettings readback() {
        return settings.copy();
    }

    /** Advance only the adapter's local setting, matching the native update. */
    public synchronized void advanceDayCycle() {
        if (settings.mode() == TimeChangerMode.DAY_CYCLE) {
            settings.timeChangerTime = TimeChangerCalculator.advanceDayCycle(
                    settings.timeChangerTime, settings.speed);
        }
    }

    /** Apply or restore through the caller-provided render-local hook. */
    public synchronized TimeChangerLifecycle.Decision onRender(TimeChangerLifecycle.Context context) {
        TimeChangerLifecycle.Decision decision = TimeChangerLifecycle.decide(
                settings.enabled, active, context);
        switch (decision.action()) {
            case APPLY_RENDER_TIME -> hook.applyRenderTime(TimeChangerCalculator.renderTime(
                    settings, clock.instant(), zone));
            case RESTORE_RENDER_TIME -> hook.restoreRenderTime();
            case NOOP -> {
            }
        }
        active = decision.activeAfter();
        return decision;
    }
}
