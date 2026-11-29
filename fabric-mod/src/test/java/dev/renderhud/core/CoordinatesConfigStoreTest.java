package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CoordinatesConfigStoreTest {
    @TempDir Path temporaryDirectory;

    @Test
    void missingConfigCreatesDefaultsAndRoundTripsOptions() throws IOException {
        Path path = temporaryDirectory.resolve("config/coordinates.json");
        CoordinatesConfigStore store = new CoordinatesConfigStore(path);

        CoordinatesSettings settings = store.load();
        settings.enabled = false;
        settings.scale = 2.0;
        settings.decimalCoordinates = true;
        store.save(settings);

        CoordinatesSettings loaded = new CoordinatesConfigStore(path).load();
        assertEquals(false, loaded.enabled);
        assertEquals(2.0, loaded.scale);
        assertEquals(true, loaded.decimalCoordinates);
        assertTrue(Files.isRegularFile(path));
    }

    @Test
    void invalidConfigIsBackedUpBeforeDefaultsReturn() throws IOException {
        Path path = temporaryDirectory.resolve("coordinates.json");
        Files.createDirectories(path.getParent());
        Files.writeString(path, "{broken", StandardCharsets.UTF_8);

        CoordinatesSettings settings = new CoordinatesConfigStore(path).load();

        assertTrue(settings.enabled);
        try (var files = Files.list(path.getParent())) {
            assertEquals(1, files.filter(item ->
                    item.getFileName().toString().startsWith("coordinates.json.invalid-")).count());
        }
    }
}
