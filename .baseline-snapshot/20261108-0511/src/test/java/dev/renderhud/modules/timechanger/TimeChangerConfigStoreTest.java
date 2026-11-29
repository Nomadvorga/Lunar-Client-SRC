package dev.renderhud.modules.timechanger;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeChangerConfigStoreTest {
    @TempDir Path temporaryDirectory;

    @Test
    void missingConfigUsesOnlyRecoveredDefaultsAndReadsBackAtomically() throws IOException {
        Path path = temporaryDirectory.resolve("config/timechanger.json");
        TimeChangerConfigStore store = new TimeChangerConfigStore(path);

        TimeChangerSettings defaults = store.load();
        assertEquals(false, defaults.enabled);
        assertEquals(12_000, defaults.timeChangerTime);
        assertEquals(63, defaults.horizonYLevel);
        assertEquals(false, defaults.useRealTime);
        assertEquals(false, defaults.timePassage);
        assertEquals(1, defaults.speed);

        defaults.enabled = true;
        defaults.timeChangerTime = 23_456;
        defaults.horizonYLevel = 12;
        defaults.useRealTime = true;
        defaults.timePassage = true;
        defaults.speed = 17;
        store.save(defaults);

        TimeChangerSettings loaded = new TimeChangerConfigStore(path).load();
        assertEquals(defaults.enabled, loaded.enabled);
        assertEquals(defaults.timeChangerTime, loaded.timeChangerTime);
        assertEquals(defaults.horizonYLevel, loaded.horizonYLevel);
        assertEquals(defaults.useRealTime, loaded.useRealTime);
        assertEquals(defaults.timePassage, loaded.timePassage);
        assertEquals(defaults.speed, loaded.speed);
        try (var files = Files.list(path.getParent())) {
            assertEquals(1, files.filter(item -> item.equals(path)).count());
        }
    }

    @Test
    void omittedFieldsReadAsTheirSourceDefaults() throws IOException {
        Path path = temporaryDirectory.resolve("timechanger.json");
        Files.writeString(path, "{\"enabled\":true}", StandardCharsets.UTF_8);

        TimeChangerSettings loaded = new TimeChangerConfigStore(path).load();
        assertTrue(loaded.enabled);
        assertEquals(12_000, loaded.timeChangerTime);
        assertEquals(63, loaded.horizonYLevel);
        assertEquals(1, loaded.speed);
    }

    @Test
    void invalidConfigIsBackedUpBeforeRecoveredDefaults() throws IOException {
        Path path = temporaryDirectory.resolve("timechanger.json");
        Files.writeString(path, "{\"speed\":1.5}", StandardCharsets.UTF_8);

        TimeChangerSettings loaded = new TimeChangerConfigStore(path).load();

        assertEquals(1, loaded.speed);
        try (var files = Files.list(path.getParent())) {
            assertEquals(1, files.filter(item -> item.getFileName().toString()
                    .startsWith("timechanger.json.invalid-")).count());
        }
    }
}
