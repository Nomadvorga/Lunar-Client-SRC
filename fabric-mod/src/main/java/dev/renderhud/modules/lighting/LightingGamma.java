package dev.renderhud.modules.lighting;

/** Exact gamma policy of the recovered lighting owner. */
public final class LightingGamma {
    public static final float FULL_BRIGHT_GAMMA = 100.0f;

    private LightingGamma() {
    }

    public static float effectiveGamma(LightingSettings settings) {
        if (settings == null || !settings.enabled) {
            throw new IllegalArgumentException("Gamma is undefined while lighting is disabled");
        }
        return settings.fullBright ? FULL_BRIGHT_GAMMA : settings.brightnessBoost;
    }
}
