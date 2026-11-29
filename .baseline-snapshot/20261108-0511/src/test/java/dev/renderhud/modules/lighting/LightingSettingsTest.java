package dev.renderhud.modules.lighting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LightingSettingsTest {
    @Test
    void sourceDefaultsAndInclusiveBoundsArePreserved() {
        LightingSettings settings = new LightingSettings();
        assertEquals(true, settings.enabled);
        assertEquals(true, settings.fullBright);
        assertEquals(1.0f, settings.brightnessBoost);
        settings.setBrightnessBoost(-4.0f);
        assertEquals(1.0f, settings.brightnessBoost);
        settings.setBrightnessBoost(40.0f);
        assertEquals(10.0f, settings.brightnessBoost);
    }
}
