package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CoordinatesStateConfigStoreTest {
    @Test
    void storeCreatesDefaultsAndRoundTripsAggregateAndChildMovers() throws Exception {
        var directory = Files.createTempDirectory("renderhud-coordinates-state");
        var store = new CoordinatesStateConfigStore(directory.resolve("state.json"));
        var defaults = store.load();
        var moved = defaults.withAggregateOffset(new HudPlacement.Offsets(31.5f, -7.25f))
                .withChildOffset(CoordinatesHudLayout.Row.Y, new HudPlacement.Offsets(2.0f, 3.0f));
        store.save(moved);

        assertEquals(moved, store.load());
    }
}
