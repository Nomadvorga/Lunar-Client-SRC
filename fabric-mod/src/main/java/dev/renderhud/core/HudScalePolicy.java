package dev.renderhud.core;

import java.util.Objects;

/**
 * Original native HUD global-scale/grid decision, evaluated from explicit inputs.
 * No settings, platform or target-client state is read here. The port currently
 * opts into Minecraft GUI units (the ALL branch), not the original AUTO default.
 */
public final class HudScalePolicy {
    private HudScalePolicy() { }

    public enum Mode {
        AUTO, OFF, MODS, ALL;

        /** Original settings accessor maps AUTO to OFF, but the raw AUTO flag is still needed. */
        public Mode resolved() { return this == AUTO ? OFF : this; }
    }

    public enum ScreenContext {
        NONE, HUD_EDITOR, SPECIAL_BRIDGE_SCREEN, OTHER
    }

    /**
     * resolutionScale is the original scaled-resolution integer, not a guessed DPI ratio.
     * highDpiActive is the result of the separately exposed suppression/version/settings gate.
     * A missing resolution takes the original 1-scale/2-grid fallback; its factor is unused.
     */
    public record Inputs(Mode configuredMode, boolean settingsAvailable, boolean clientStarted,
                         boolean resolutionAvailable, int resolutionScale,
                         ScreenContext screen, int version, boolean highDpiActive, double deviceScale) {
        public Inputs {
            Objects.requireNonNull(configuredMode, "configuredMode");
            Objects.requireNonNull(screen, "screen");
            if (resolutionAvailable && resolutionScale <= 0)
                throw new IllegalArgumentException("resolutionScale must be positive when available");
            if (resolutionAvailable && clientStarted && !settingsAvailable)
                throw new IllegalArgumentException("Started policy needs an available settings snapshot");
            if (!Double.isFinite(deviceScale) || deviceScale < 1)
                throw new IllegalArgumentException("deviceScale must be finite and at least one");
        }
    }

    /**
     * Deliberately retains source zero-denominator/nonfinite outcomes. Geometry
     * callers must check usable(), rather than silently repairing source policy.
     */
    public record Decision(float globalScale, int gridFactor) {
        public boolean usable() {
            return Float.isFinite(globalScale) && globalScale > 0 && gridFactor > 0;
        }

        public float effectiveHudScale(float configuredScale, boolean compensateGlobalScale) {
            return configuredScale / (compensateGlobalScale ? globalScale : 1.0f);
        }

        public int positionGrid(boolean compensateGlobalScale) {
            return compensateGlobalScale ? 1 : gridFactor;
        }
    }

    public static Decision resolve(Inputs input) {
        Objects.requireNonNull(input, "input");
        if (!input.resolutionAvailable()) return new Decision(1.0f, 2);
        Mode mode = input.configuredMode().resolved();
        boolean minecraftContext = input.settingsAvailable() && (mode == Mode.ALL
                || mode == Mode.MODS && (input.screen() == ScreenContext.NONE
                || input.screen() == ScreenContext.HUD_EDITOR
                || input.version() >= 7 && input.screen() == ScreenContext.SPECIAL_BRIDGE_SCREEN));
        float globalScale;
        if (minecraftContext) {
            globalScale = 1.0f;
        } else {
            float base = input.clientStarted() && input.configuredMode() == Mode.AUTO
                    && input.resolutionScale() > 4 ? 4.0f : 2.0f;
            float dpi = input.highDpiActive() ? (float) input.deviceScale() : 1.0f;
            // Keep fdiv -> f2i -> i2f -> fdiv; replacing this with real division is wrong.
            globalScale = base / (float) ((int) ((float) input.resolutionScale() / dpi));
        }
        return new Decision(globalScale, (int) ((float) input.resolutionScale() * globalScale));
    }

    /** Source highDPIScale gate; managerAvailable combines the two preceding null guards. */
    public static boolean highDpiActive(boolean suppressed, int version, boolean clientAvailable,
                                        boolean managerAvailable, boolean enabled) {
        return !suppressed && version > 5 && clientAvailable && managerAvailable && enabled;
    }

    /** Original ratio uses integer height division before widening to double. */
    public static double deviceScale(boolean supported, int displayHeight, int logicalHeight) {
        if (!supported || displayHeight <= 0 || logicalHeight <= 0) return 1.0;
        return Math.max(1, displayHeight / logicalHeight);
    }

    /** Explicit port compatibility policy: source ALL has scale 1 and an i2f/f2i position grid. */
    public static Decision minecraftUnits(double minecraftGuiScale) {
        if (!Double.isFinite(minecraftGuiScale) || minecraftGuiScale < 1
                || minecraftGuiScale > Integer.MAX_VALUE || minecraftGuiScale != Math.rint(minecraftGuiScale))
            throw new IllegalArgumentException("Minecraft GUI scale must be a positive integer");
        int resolutionScale = (int) minecraftGuiScale;
        return new Decision(1.0f, (int) (float) resolutionScale);
    }
}
