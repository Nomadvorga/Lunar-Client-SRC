package dev.renderhud.modules;

import dev.renderhud.modules.damagetint.DamageTint;
import dev.renderhud.modules.damagetint.DamageTintSettings;
import dev.renderhud.modules.hurtcam.HurtCamSettings;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimpleModulesTest {
    @Test
    void hurtCamMultiplierFollowsTheModuleOptions() {
        HurtCamSettings settings = new HurtCamSettings();
        settings.hurtShakingIntensity = 0.5f;
        assertEquals(1.0f, settings.shakeMultiplier());
        settings.enabled = true;
        assertEquals(0.5f, settings.shakeMultiplier());
        settings.disableHurtCam = true;
        assertEquals(0.0f, settings.shakeMultiplier());
        settings.hurtShakingIntensity = 9;
        settings.normalize();
        assertEquals(2.0f, settings.hurtShakingIntensity);
    }

    @Test
    void damageTintInvertsTheScaledColourBelowTheThreshold() {
        DamageTintSettings settings = new DamageTintSettings();
        settings.showVignetteBelow = 50;
        assertEquals(OptionalInt.empty(), DamageTint.vignetteColor(settings, 0.5f));
        assertEquals(OptionalInt.empty(), DamageTint.vignetteColor(settings, 0.0f));
        // Quarter health under a 50% threshold is half strength: red 255 -> 127, inverted.
        assertEquals(OptionalInt.of(~0x007F0000), DamageTint.vignetteColor(settings, 0.25f));
        settings.vignetteIntensity = 0.0f;
        assertEquals(OptionalInt.of(0xFFFFFFFF), DamageTint.vignetteColor(settings, 0.25f));
    }

    @Test
    void heartbeatRepeatsByHealthAndOnlySoundsAtLowHealth() {
        DamageTintSettings settings = new DamageTintSettings();
        DamageTint tint = new DamageTint();
        assertTrue(tint.heartbeatTick(settings, 4.0f, 0.2f));
        for (int i = 0; i < 29; i++) assertFalse(tint.heartbeatTick(settings, 4.0f, 0.2f));
        assertTrue(tint.heartbeatTick(settings, 4.0f, 0.2f));
        DamageTint healthy = new DamageTint();
        assertFalse(healthy.heartbeatTick(settings, 15.0f, 0.75f));
    }

    @Test
    void storeCreatesDefaultsRoundTripsAndQuarantinesInvalidJson(@TempDir Path directory) throws Exception {
        Path path = directory.resolve("renderhud-hurt-cam.json");
        var store = new SimpleModuleStore<>(path, HurtCamSettings.class, HurtCamSettings::new);
        assertFalse(store.load().enabled);
        assertTrue(Files.isRegularFile(path));
        HurtCamSettings next = new HurtCamSettings();
        next.enabled = true;
        next.oldCameraTilt = true;
        next.hurtShakingIntensity = 1.25f;
        store.save(next);
        HurtCamSettings loaded = store.load();
        assertTrue(loaded.enabled && loaded.oldCameraTilt);
        assertEquals(1.25f, loaded.hurtShakingIntensity);
        Files.writeString(path, "{not json");
        assertFalse(store.load().enabled);
        try (var files = Files.list(directory)) {
            assertTrue(files.anyMatch(file -> file.getFileName().toString().contains(".invalid-")));
        }
    }
}
