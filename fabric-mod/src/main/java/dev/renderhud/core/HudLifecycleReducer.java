package dev.renderhud.core;

import java.util.Objects;

/** Pure lifecycle reducer shared by the three isolated HUD state models. */
public final class HudLifecycleReducer {
    private HudLifecycleReducer() {
    }

    public enum Phase {
        DEFAULTS,
        ENABLED,
        DISABLED,
        RESET,
        LOADED,
        MIGRATED,
        SAVED
    }

    public sealed interface Action permits Enable, Disable, Reset, Load, Save {
    }

    public record Enable() implements Action {
    }

    public record Disable() implements Action {
    }

    public record Reset(boolean defaultEnabled, int currentVersion) implements Action {
        public Reset {
            version(currentVersion);
        }
    }

    public record Load(boolean enabled, int sourceVersion, int currentVersion) implements Action {
        public Load {
            version(sourceVersion);
            version(currentVersion);
            if (sourceVersion > currentVersion) {
                throw new IllegalArgumentException("Unsupported source version: " + sourceVersion);
            }
        }
    }

    public record Save() implements Action {
    }

    /** Persisted lifecycle metadata is deliberately small and adapter-free. */
    public record State(boolean enabled, Phase phase, boolean dirty, int version) {
        public State {
            Objects.requireNonNull(phase, "phase");
            HudLifecycleReducer.version(version);
        }

        public static State defaults(boolean enabled, int version) {
            return new State(enabled, Phase.DEFAULTS, false, version);
        }
    }

    public static State reduce(State current, Action action) {
        Objects.requireNonNull(current, "current");
        Objects.requireNonNull(action, "action");
        return switch (action) {
            case Enable ignored -> new State(true, Phase.ENABLED, true, current.version());
            case Disable ignored -> new State(false, Phase.DISABLED, true, current.version());
            case Reset reset -> new State(reset.defaultEnabled(), Phase.RESET, true, reset.currentVersion());
            case Load load -> new State(load.enabled(),
                    load.sourceVersion() < load.currentVersion() ? Phase.MIGRATED : Phase.LOADED,
                    load.sourceVersion() < load.currentVersion(), load.currentVersion());
            case Save ignored -> new State(current.enabled(), Phase.SAVED, false, current.version());
        };
    }

    private static void version(int value) {
        if (value < 0) throw new IllegalArgumentException("version must be non-negative");
    }
}
