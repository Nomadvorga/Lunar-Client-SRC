package dev.renderhud.modules.timechanger;

/** Client-world overrides read by the Time Changer mixins; nothing is sent to the server. */
public final class TimeChangerRenderOverride {
    private static volatile Long timeOfDay;
    private static volatile Double horizonHeight;
    private static volatile float[] fogColor;

    private TimeChangerRenderOverride() {
    }

    public static void apply(long ticks, double horizon, float[] fog) {
        timeOfDay = ticks;
        horizonHeight = horizon;
        fogColor = fog;
    }

    public static void clear() {
        timeOfDay = null;
        horizonHeight = null;
        fogColor = null;
    }

    public static Long value() {
        return timeOfDay;
    }

    public static Double horizonHeight() {
        return horizonHeight;
    }

    public static float[] fogColor() {
        return fogColor;
    }
}
