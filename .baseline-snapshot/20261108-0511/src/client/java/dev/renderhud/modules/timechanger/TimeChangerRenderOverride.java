package dev.renderhud.modules.timechanger;

/** Render-thread-only override consumed by the client World time accessor mixin. */
public final class TimeChangerRenderOverride {
    private static volatile Long value;

    private TimeChangerRenderOverride() {
    }

    public static void apply(long ticks) {
        value = ticks;
    }

    public static void clear() {
        value = null;
    }

    public static Long value() {
        return value;
    }
}
