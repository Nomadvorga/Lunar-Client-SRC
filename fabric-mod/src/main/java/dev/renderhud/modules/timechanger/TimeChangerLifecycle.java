package dev.renderhud.modules.timechanger;

import java.util.Objects;

/** Version- and lifecycle-gated decision making with no Minecraft writes. */
public final class TimeChangerLifecycle {
    private TimeChangerLifecycle() {
    }

    /**
     * {@code mcVersionOrdinal} is the native adapter ordinal, not a guessed
     * Minecraft version number.  The native candidate registers its world
     * callback only above ordinal 5 and exposes reset from ordinal 36.
     */
    public record Context(boolean clientWorld, boolean worldPresent, int mcVersionOrdinal) {
    }

    public enum Action {
        NOOP,
        APPLY_RENDER_TIME,
        RESTORE_RENDER_TIME
    }

    public record Decision(Action action, boolean activeAfter) {
        public Decision {
            Objects.requireNonNull(action, "action");
        }
    }

    public static boolean renderHookSupported(int mcVersionOrdinal) {
        return mcVersionOrdinal > 5;
    }

    public static boolean resetSupported(int mcVersionOrdinal) {
        return mcVersionOrdinal >= 36;
    }

    /**
     * Decide only; callers remain responsible for a narrowly scoped render
     * hook.  A missing/non-client world never triggers a world mutation.
     */
    public static Decision decide(boolean enabled, boolean wasActive, Context context) {
        Objects.requireNonNull(context, "context");
        if (!context.clientWorld() || !context.worldPresent()
                || !renderHookSupported(context.mcVersionOrdinal())) {
            return new Decision(Action.NOOP, false);
        }
        if (enabled) return new Decision(Action.APPLY_RENDER_TIME, true);
        if (wasActive && resetSupported(context.mcVersionOrdinal())) {
            return new Decision(Action.RESTORE_RENDER_TIME, false);
        }
        return new Decision(Action.NOOP, false);
    }
}
