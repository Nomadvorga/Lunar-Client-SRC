package dev.renderhud.modules.lighting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LightingConfigStoreTest {
    @TempDir Path temp;

    @Test
    void defaultsRoundTripWithoutGameOptionsGamma() throws Exception {
        Path path = temp.resolve("renderhud-lighting.json");
        LightingConfigStore store = new LightingConfigStore(path);
        LightingSettings settings = store.load();
        settings.fullBright = false;
        settings.brightnessBoost = 9.0f;
        store.save(settings);

        LightingSettings loaded = store.load();
        assertTrue(Files.exists(path));
        assertEquals(false, loaded.fullBright);
        assertEquals(9.0f, loaded.brightnessBoost);
    }

    @Test
    void invalidConfigIsQuarantinedAndRestoredToSourceDefaults() throws Exception {
        Path path = temp.resolve("renderhud-lighting.json");
        Files.writeString(path, "{\"brightnessBoost\":\"bad\"}");
        LightingSettings loaded = new LightingConfigStore(path).load();
        assertEquals(true, loaded.enabled);
        assertEquals(true, loaded.fullBright);
        assertEquals(1.0f, loaded.brightnessBoost);
        try (var files = Files.list(temp)) {
            assertTrue(files.anyMatch(file -> file.getFileName().toString().startsWith("renderhud-lighting.json.invalid-")));
        }
    }
}
