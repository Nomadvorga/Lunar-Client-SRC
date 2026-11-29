package dev.renderhud.modules.timechanger;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;

/** Pure, client-side calculations recovered from the native Code path. */
public final class TimeChangerCalculator {
    private static final int OFFSET_TICKS = 18_000;
    private static final double TICKS_PER_SECOND = 3.6D;

    private TimeChangerCalculator() {
    }

    /**
     * Native fixed/day-cycle conversion: (timeChangerTime + 18000) modulo a
     * Minecraft day.  floorMod also gives deterministic behavior for direct
     * callers that supply a negative value; settings themselves are clamped.
     */
    public static int offsetWorldTime(int timeChangerTime) {
        return (int) Math.floorMod((long) timeChangerTime + OFFSET_TICKS,
                TimeChangerSettings.TIME_MAX);
    }

    /**
     * Native time-passage update.  The native number option clamps first and
     * wraps to its minimum once the result reaches its inclusive maximum.
     */
    public static int advanceDayCycle(int timeChangerTime, int speed) {
        int current = TimeChangerSettings.clamp(timeChangerTime,
                TimeChangerSettings.TIME_MIN, TimeChangerSettings.TIME_MAX);
        int increment = TimeChangerSettings.clamp(speed,
                TimeChangerSettings.SPEED_MIN, TimeChangerSettings.SPEED_MAX);
        int next = current + increment;
        return next >= TimeChangerSettings.TIME_MAX
                ? TimeChangerSettings.TIME_MIN : next;
    }

    /**
     * Native real-time formula using the supplied local zone.  It intentionally
     * does not modulo the result: the recovered implementation returns 24000
     * at local 06:00 and passes that value through to its bridge.
     */
    public static int realTimeTicks(Instant instant, ZoneId zone) {
        ZonedDateTime local = ZonedDateTime.ofInstant(
                Objects.requireNonNull(instant, "instant"),
                Objects.requireNonNull(zone, "zone"));
        int hours = local.getHour() - 6;
        if (hours <= 0) hours += 24;
        int wholeHourTicks = hours * 1_000;
        int elapsedSeconds = local.getSecond() + local.getMinute() * 60;
        return (int) ((double) wholeHourTicks + elapsedSeconds / TICKS_PER_SECOND);
    }

    /** Calculate the value a supplied render-time hook may use. */
    public static int renderTime(TimeChangerSettings source, Instant instant, ZoneId zone) {
        Objects.requireNonNull(source, "source");
        return switch (source.mode()) {
            case REAL_TIME -> realTimeTicks(instant, zone);
            case FIXED, DAY_CYCLE -> offsetWorldTime(source.timeChangerTime);
        };
    }
}
