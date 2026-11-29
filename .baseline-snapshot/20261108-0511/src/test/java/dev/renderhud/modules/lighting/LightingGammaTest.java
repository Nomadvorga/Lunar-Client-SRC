package dev.renderhud.modules.lighting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LightingGammaTest {
    @Test
    void fullBrightUsesTheExactOwnerOverride() {
        LightingSettings settings = new LightingSettings();
        settings.fullBright = true;
        settings.brightnessBoost = 10.0f;
        assertEquals(100.0f, LightingGamma.effectiveGamma(settings));
    }

    @Test
    void boostUsesGammaUnitsWithoutPercentageDivision() {
        LightingSettings settings = new LightingSettings();
        settings.fullBright = false;
        settings.brightnessBoost = 7.5f;
        assertEquals(7.5f, LightingGamma.effectiveGamma(settings));
    }

    @Test
    void disabledHasNoEffectiveGamma() {
        LightingSettings settings = new LightingSettings();
        settings.enabled = false;
        assertThrows(IllegalArgumentException.class, () -> LightingGamma.effectiveGamma(settings));
    }
}
