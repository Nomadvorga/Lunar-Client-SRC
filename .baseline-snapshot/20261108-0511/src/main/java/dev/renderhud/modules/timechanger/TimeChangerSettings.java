package dev.renderhud.modules.timechanger;

/**
 * Client-local settings recovered from {@code ModTimeChanger} and its native
 * implementation.  The defaults and bounds are source facts, not UI policy.
 */
public final class TimeChangerSettings {
    public static final int TIME_MIN = 0;
    public static final int TIME_MAX = 24_000;
    public static final int HORIZON_MIN = 0;
    public static final int HORIZON_MAX = 63;
    public static final int SPEED_MIN = 0;
    public static final int SPEED_MAX = 20;

    /** ModTimeChanger.ENABLED: default false. */
    public boolean enabled = false;
    /** ModTimeChanger.TIME_CHANGER_TIME: default 12000, range 0..24000. */
    public int timeChangerTime = 12_000;
    /** ModTimeChanger.HORIZON_YLEVEL: default 63, range 0..63. */
    public int horizonYLevel = 63;
    /** ModTimeChanger.USE_REAL_TIME: default false. */
    public boolean useRealTime = false;
    /** ModTimeChanger.TIME_PASSAGE: default false. */
    public boolean timePassage = false;
    /** ModTimeChanger.SPEED: default 1, range 0..20. */
    public int speed = 1;

    public TimeChangerSettings() {
    }

    private TimeChangerSettings(TimeChangerSettings source) {
        this.enabled = source.enabled;
        this.timeChangerTime = source.timeChangerTime;
        this.horizonYLevel = source.horizonYLevel;
        this.useRealTime = source.useRealTime;
        this.timePassage = source.timePassage;
        this.speed = source.speed;
    }

    public TimeChangerSettings copy() {
        return new TimeChangerSettings(this);
    }

    /** Apply the exact numeric contracts of the native number settings. */
    public void normalize() {
        timeChangerTime = clamp(timeChangerTime, TIME_MIN, TIME_MAX);
        horizonYLevel = clamp(horizonYLevel, HORIZON_MIN, HORIZON_MAX);
        speed = clamp(speed, SPEED_MIN, SPEED_MAX);
    }

    public TimeChangerMode mode() {
        if (useRealTime) return TimeChangerMode.REAL_TIME;
        return timePassage ? TimeChangerMode.DAY_CYCLE : TimeChangerMode.FIXED;
    }

    static int clamp(int value, int minimum, int maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }
}
