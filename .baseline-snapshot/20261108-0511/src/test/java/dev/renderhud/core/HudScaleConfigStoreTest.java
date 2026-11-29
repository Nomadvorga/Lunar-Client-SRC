package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudScaleConfigStoreTest {
    @Test
    void missingConfigUsesOriginalRawDefaultsAndRoundTrips() throws Exception {
        var directory = Files.createTempDirectory("renderhud-scale");
        var store = new HudScaleConfigStore(directory.resolve("scale.json"));

        var defaults = store.load();
        assertEquals(HudScalePolicy.Mode.AUTO, defaults.mode);
        assertTrue(defaults.highDpiScale);

        defaults.mode = HudScalePolicy.Mode.MODS;
        defaults.highDpiScale = false;
        store.save(defaults);
        assertEquals(defaults, store.load());
    }

    @Test
    void legacyMissingVersionIsMigratedWithoutDroppingKnownFields() throws Exception {
        var directory = Files.createTempDirectory("renderhud-scale-migration");
        var path = directory.resolve("scale.json");
        Files.writeString(path, "{\"mode\":\"OFF\",\"highDpiScale\":false}");

        var settings = new HudScaleConfigStore(path).load();
        assertEquals(HudScalePolicy.Mode.OFF, settings.mode);
        assertTrue(!settings.highDpiScale);
    }
}
