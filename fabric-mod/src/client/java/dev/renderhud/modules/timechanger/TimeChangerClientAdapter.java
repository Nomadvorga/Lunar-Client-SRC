package dev.renderhud.modules.timechanger;

import java.time.Clock;
import java.time.ZoneId;
import java.util.Objects;

/**
 * Client tick flow of Lunar's Time Changer: key steps, time passage, then the client world
 * override. It only writes {@link TimeChangerRenderOverride}; it never sends packets.
 */
public final class TimeChangerClientAdapter {
    static final int KEY_STEP = 100;
    static final long REAL_TIME_CACHE_MILLIS = 3600L;

    private final Clock clock;
    private final ZoneId zone;
    private TimeChangerSettings settings = new TimeChangerSettings();
    private int realTimeTicks;
    private long realTimeAt;
    private boolean worldPresent;

    public TimeChangerClientAdapter() {
        this(Clock.systemDefaultZone());
    }

    public TimeChangerClientAdapter(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
        this.zone = clock.getZone();
    }

    public synchronized void updateSettings(TimeChangerSettings next) {
        TimeChangerSettings copy = Objects.requireNonNull(next, "next").copy();
        copy.normalize();
        settings = copy;
        refresh();
    }

    public synchronized TimeChangerSettings readback() {
        return settings.copy();
    }

    /** One client tick; returns true when the stored fixed time changed. */
    public synchronized boolean tick(boolean increase, boolean decrease, boolean worldPresent) {
        this.worldPresent = worldPresent;
        int before = settings.timeChangerTime;
        if (settings.enabled) {
            if (increase) settings.timeChangerTime = Math.min(TimeChangerSettings.TIME_MAX, settings.timeChangerTime + KEY_STEP);
            if (decrease) settings.timeChangerTime = Math.max(TimeChangerSettings.TIME_MIN, settings.timeChangerTime - KEY_STEP);
            if (settings.mode() == TimeChangerMode.DAY_CYCLE) {
                settings.timeChangerTime = TimeChangerCalculator.advanceDayCycle(settings.timeChangerTime, settings.speed);
            }
        }
        refresh();
        return settings.timeChangerTime != before;
    }

    private void refresh() {
        if (!settings.enabled || !worldPresent) {
            TimeChangerRenderOverride.clear();
            return;
        }
        long time = settings.useRealTime ? realTime() : TimeChangerCalculator.offsetWorldTime(settings.timeChangerTime);
        TimeChangerRenderOverride.apply(time, settings.horizonYLevel, settings.overworldSky.fogColor());
    }

    private int realTime() {
        long now = clock.millis();
        if (now - realTimeAt < REAL_TIME_CACHE_MILLIS) return realTimeTicks;
        realTimeTicks = TimeChangerCalculator.realTimeTicks(clock.instant(), zone);
        realTimeAt = now;
        return realTimeTicks;
    }
}
