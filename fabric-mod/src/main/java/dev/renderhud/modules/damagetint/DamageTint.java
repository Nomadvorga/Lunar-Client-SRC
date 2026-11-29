package dev.renderhud.modules.damagetint;

import java.util.OptionalInt;

/**
 * Lunar's damage tint math. The vignette is drawn with Minecraft's vignette blend, which
 * multiplies the screen by one minus the source colour, so the source is the inverted,
 * strength-scaled tint colour.
 */
public final class DamageTint {
    private int heartbeatTicks;

    /** The vignette vertex colour, or empty when no tint is shown for this health ratio. */
    public static OptionalInt vignetteColor(DamageTintSettings settings, float healthRatio) {
        if (healthRatio == 0.0f) return OptionalInt.empty();
        float threshold = settings.showVignetteBelow / 100.0f;
        if (healthRatio >= threshold) return OptionalInt.empty();
        float strength = Math.clamp((1.0f - healthRatio / threshold) * settings.vignetteIntensity, 0.0f, 1.0f);
        return OptionalInt.of(~scale(settings.vignetteColor & 0xFFFFFF, strength));
    }

    static int scale(int color, float factor) {
        if (factor >= 1.0f) return color;
        if (factor <= 0.0f) return color & 0xFF000000;
        int red = (int) ((color >> 16 & 0xFF) * factor);
        int green = (int) ((color >> 8 & 0xFF) * factor);
        int blue = (int) ((color & 0xFF) * factor);
        return color & 0xFF000000 | red << 16 | green << 8 | blue;
    }

    /**
     * Advances the heartbeat timer by one unpaused tick. The beat repeats every
     * {@code 17 + 3 * health} ticks and only sounds at or below half health and below the threshold.
     */
    public boolean heartbeatTick(DamageTintSettings settings, float health, float healthRatio) {
        if (heartbeatTicks > 0) {
            heartbeatTicks--;
            return false;
        }
        heartbeatTicks = (int) (17.0f + health * 3.0f);
        if (healthRatio == 0.0f || healthRatio > 0.5f) return false;
        return healthRatio < settings.showVignetteBelow / 100.0f;
    }
}
