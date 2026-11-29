package dev.renderhud.modules.lighting;

import java.util.Objects;

/**
 * Settings recovered from the readable Lunar lighting owner.
 *
 * <p>The owner uses a boolean {@code fullBright}, a float
 * {@code brightnessBoost} in the inclusive range 1..10, and a key binding
 * named {@code fullBrightToggle} whose default is unbound.  The values here
 * intentionally remain in gamma units; no percentage conversion is applied.</p>
 */
public final class LightingSettings {
    public static final float BRIGHTNESS_MIN = 1.0f;
    public static final float BRIGHTNESS_MAX = 10.0f;

    /** The source module is constructed enabled. */
    public boolean enabled = true;
    /** Source default: fullBright=true. */
    public boolean fullBright = true;
    /** Source default and range: 1.0..10.0. */
    public float brightnessBoost = BRIGHTNESS_MIN;

    public LightingSettings copy() {
        LightingSettings copy = new LightingSettings();
        copy.enabled = enabled;
        copy.fullBright = fullBright;
        copy.brightnessBoost = brightnessBoost;
        return copy;
    }

    public void normalize() {
        if (!Float.isFinite(brightnessBoost)) brightnessBoost = BRIGHTNESS_MIN;
        brightnessBoost = Math.max(BRIGHTNESS_MIN, Math.min(BRIGHTNESS_MAX, brightnessBoost));
    }

    public void setFullBright(boolean value) {
        fullBright = value;
    }

    public void setBrightnessBoost(float value) {
        brightnessBoost = value;
        normalize();
    }

    public void toggleFullBright() {
        fullBright = !fullBright;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof LightingSettings other)) return false;
        return enabled == other.enabled
                && fullBright == other.fullBright
                && Float.compare(brightnessBoost, other.brightnessBoost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, fullBright, brightnessBoost);
    }
}
