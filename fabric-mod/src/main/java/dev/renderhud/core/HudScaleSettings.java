package dev.renderhud.core;

import java.util.Objects;

/** Persisted raw settings that feed the original global HUD scale policy. */
public final class HudScaleSettings {
    public static final int CURRENT_VERSION = 1;

    /** AUTO is deliberately retained here; HudScalePolicy resolves it separately. */
    public HudScalePolicy.Mode mode = HudScalePolicy.Mode.AUTO;
    /** Original high-DPI setting default. */
    public boolean highDpiScale = true;

    public HudScaleSettings copy() {
        HudScaleSettings copy = new HudScaleSettings();
        copy.mode = mode;
        copy.highDpiScale = highDpiScale;
        return copy;
    }

    public void normalize() {
        if (mode == null) mode = HudScalePolicy.Mode.AUTO;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof HudScaleSettings that)) return false;
        return mode == that.mode && highDpiScale == that.highDpiScale;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mode, highDpiScale);
    }
}
