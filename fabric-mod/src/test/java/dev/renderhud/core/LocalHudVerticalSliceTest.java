package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocalHudVerticalSliceTest {
    private static final LocalHudLayout.TextMetrics METRICS =
            new LocalHudLayout.TextMetrics(String::length, 9.0f);

    @Test
    void defaultsKeepRecoveredLocalAnchorsAndModuleSpecificWidths() {
        assertEquals(new HudWidgetPlacement(-10, 10, HudAnchor.TOP_RIGHT, 1),
                LocalHudState.defaults(LocalHudModule.CLOCK).placement());
        assertEquals(new HudWidgetPlacement(-10, 50, HudAnchor.TOP_RIGHT, 1),
                LocalHudState.defaults(LocalHudModule.MEMORY).placement());
        assertEquals(new HudWidgetPlacement(0, 0, HudAnchor.TOP_CENTER, 1),
                LocalHudState.defaults(LocalHudModule.DAY_COUNTER).placement());
        assertEquals(new HudWidgetPlacement(90, 46, HudAnchor.TOP_LEFT, 1),
                LocalHudState.defaults(LocalHudModule.PLAYTIME).placement());
        assertEquals(80, LocalHudSettings.defaults(LocalHudModule.PLAYTIME).backgroundWidth);
        assertFalse(LocalHudSettings.defaults(LocalHudModule.CLOCK).enabled);
    }

    @Test
    void clockUsesOnlyTheSuppliedLocalInstantAndItsSettings() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.CLOCK);
        settings.showAmPm = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.CLOCK).withSettings(settings);
        Instant instant = Instant.parse("2026-01-02T17:05:00Z");

        assertEquals("5:05 PM", LocalHudRenderData.formatClock(instant, ZoneId.of("UTC"), settings));
        settings.militaryTime = true;
        assertEquals("17:05", LocalHudRenderData.formatClock(instant, ZoneId.of("UTC"), settings));
        settings.militaryTime = false;
        settings.showAmPm = false;
        LocalHudRenderData data = LocalHudRenderData.clock(state.withSettings(settings), instant,
                ZoneId.of("UTC"), METRICS, 320, 180);
        assertEquals("5:05", data.layout().text());
    }

    @Test
    void dayCounterSelectsWorldOrGameTimeWithoutInventingMissingWorldState() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.DAY_COUNTER);
        settings.enabled = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.DAY_COUNTER).withSettings(settings);
        LocalHudRenderData gameTime = LocalHudRenderData.dayCounter(state,
                new LocalHudRenderData.WorldTimeSnapshot(24000, 48000), METRICS, 320, 180);
        assertEquals("2 Days", gameTime.layout().text());

        settings.useWorldType = true;
        LocalHudRenderData worldTime = LocalHudRenderData.dayCounter(state.withSettings(settings),
                new LocalHudRenderData.WorldTimeSnapshot(24000, 48000), METRICS, 320, 180);
        assertEquals("1 Day", worldTime.layout().text());
    }

    @Test
    void memoryUsesRuntimeSnapshotModesAndUsageColorThresholds() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.MEMORY);
        settings.enabled = true;
        settings.colorBasedOnUsage = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.MEMORY).withSettings(settings);
        LocalHudRenderData percentage = LocalHudRenderData.memory(state,
                new LocalHudRenderData.MemorySnapshot(75, 100), METRICS, 320, 180);
        assertEquals("Mem: 75%", percentage.layout().text());
        assertEquals(settings.lowMemoryColor, percentage.textColor());
        assertEquals(settings.mediumMemoryColor, LocalHudRenderData.memory(state,
                new LocalHudRenderData.MemorySnapshot(50, 100), METRICS, 320, 180).textColor());
        assertEquals(settings.highMemoryColor, LocalHudRenderData.memory(state,
                new LocalHudRenderData.MemorySnapshot(49, 100), METRICS, 320, 180).textColor());

        settings.memoryDisplayMode = LocalHudSettings.MemoryDisplayMode.MEGABYTES;
        LocalHudRenderData megabytes = LocalHudRenderData.memory(state.withSettings(settings),
                new LocalHudRenderData.MemorySnapshot(2L * 0x100000L, 4L * 0x100000L),
                METRICS, 320, 180);
        assertEquals("Mem: 2/4 MB", megabytes.layout().text());
    }

    @Test
    void playtimeDefaultAndAlternateFormatsAreDeterministic() {
        LocalHudSettings settings = LocalHudSettings.defaults(LocalHudModule.PLAYTIME);
        settings.enabled = true;
        LocalHudState state = LocalHudState.defaults(LocalHudModule.PLAYTIME).withSettings(settings);
        LocalHudRenderData data = LocalHudRenderData.playtime(state, 3_723_456, METRICS, 320, 180);
        assertEquals("1:02:03", data.layout().text());
        assertEquals("1:02:03.456", LocalHudRenderData.formatPlaytime(3_723_456,
                LocalHudSettings.PlaytimeDisplayOption.COMPACT_2));
        assertEquals("3723456ms", LocalHudRenderData.formatPlaytime(3_723_456,
                LocalHudSettings.PlaytimeDisplayOption.MILLISECONDS));
        assertEquals("0:00:00", LocalHudRenderData.formatPlaytime(24L * 60 * 60 * 1000,
                LocalHudSettings.PlaytimeDisplayOption.DEFAULT));
        assertEquals("1:00:00", LocalHudRenderData.formatPlaytime(25L * 60 * 60 * 1000,
                LocalHudSettings.PlaytimeDisplayOption.DEFAULT));
        assertEquals(" 1h  0m", LocalHudRenderData.formatPlaytime(25L * 60 * 60 * 1000,
                LocalHudSettings.PlaytimeDisplayOption.EASY_1));
        assertEquals("90061.000s", LocalHudRenderData.formatPlaytime(90_061_000L,
                LocalHudSettings.PlaytimeDisplayOption.STOPWATCH));
        assertEquals("5.0s", LocalHudRenderData.formatPlaytime(4_960L,
                LocalHudSettings.PlaytimeDisplayOption.COMPACT_DYNAMIC));
        assertEquals("1m0s", LocalHudRenderData.formatPlaytime(60_000L,
                LocalHudSettings.PlaytimeDisplayOption.COMPACT_DYNAMIC));
        assertEquals("1d 1h 1m 1s", LocalHudRenderData.formatPlaytime(90_061_000L,
                LocalHudSettings.PlaytimeDisplayOption.EASY_DYNAMIC_1));
        assertThrows(IllegalArgumentException.class,
                () -> new LocalHudRenderData.MemorySnapshot(101, 100));
    }

    @Test
    void onlyDefaultStyleWidgetsHonourStaticBackgroundWidth() {
        assertEquals(Set.of(LocalHudModule.CLOCK, LocalHudModule.CPS), Arrays.stream(LocalHudModule.values())
                .filter(LocalHudModule::staticBackgroundWidthAvailable).collect(Collectors.toSet()));
        for (LocalHudModule module : LocalHudModule.values()) {
            LocalHudSettings settings = LocalHudSettings.defaults(module);
            settings.staticBackgroundWidth = true;
            settings.backgroundWidth = 60;
            LocalHudLayout.Layout layout = LocalHudLayout.measure(module, settings,
                    module.defaultPlacement(), "12345", 30, 9, 320, 180);
            assertEquals(module.staticBackgroundWidthAvailable() ? 60 : 38, layout.width(), module.id());
            assertEquals(18, layout.height(), module.id());
        }
    }

    @Test
    void disabledLocalHudStillProducesEditorGeometryButNoVisibleRenderData() {
        LocalHudState state = LocalHudState.defaults(LocalHudModule.CLOCK);
        LocalHudRenderData data = LocalHudRenderData.clock(state, Instant.EPOCH, ZoneId.of("UTC"),
                METRICS, 320, 180);
        assertFalse(data.visible());
        assertTrue(data.layout().width() > 0);
    }

    @Test
    void everyModuleRoundTripsVersionedSettingsAndPlacement() {
        for (LocalHudModule module : LocalHudModule.values()) {
            LocalHudSettings settings = LocalHudSettings.defaults(module);
            settings.enabled = true;
            settings.scale = 1.5;
            LocalHudState configured = LocalHudState.defaults(module).withSettings(settings)
                    .withPlacement(new HudWidgetPlacement(4, -6, HudAnchor.MIDDLE_LEFT, 1.25f));
            LocalHudState loaded = LocalHudStateConfig.load(
                    new LocalHudStateConfig(LocalHudStateConfig.CURRENT_VERSION, configured).save(), module).state();
            assertEquals(configured.settings(), loaded.settings(), module.id());
            assertEquals(configured.placement(), loaded.placement(), module.id());
        }
    }

    @Test
    void versionZeroMigratesAndUnknownFutureVersionsAreRejected() {
        LocalHudState migrated = LocalHudStateConfig.load(
                "{\"version\":0,\"module\":\"clock\",\"enabled\":true,\"militaryTime\":true}",
                LocalHudModule.CLOCK).state();
        assertTrue(migrated.settings().enabled);
        assertTrue(migrated.settings().militaryTime);
        assertEquals(HudLifecycleReducer.Phase.MIGRATED, migrated.lifecycle().phase());

        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> LocalHudStateConfig.load("{\"version\":99,\"module\":\"clock\"}",
                        LocalHudModule.CLOCK));
    }

    @Test
    void storesCreateDefaultsRoundTripAndPreserveInvalidInput() throws Exception {
        var directory = Files.createTempDirectory("renderhud-local-hud");
        var store = new LocalHudStateConfigStore(directory.resolve("clock.json"), LocalHudModule.CLOCK);
        LocalHudState defaults = store.load();
        LocalHudSettings settings = defaults.settings().copy();
        settings.enabled = true;
        LocalHudState configured = defaults.withSettings(settings);
        store.save(configured);
        LocalHudState loaded = store.load();
        assertEquals(configured.settings(), loaded.settings());
        assertEquals(configured.placement(), loaded.placement());
        assertEquals(HudLifecycleReducer.Phase.LOADED, loaded.lifecycle().phase());

        Files.writeString(directory.resolve("clock.json"),
                "{\"version\":0,\"module\":\"clock\",\"enabled\":true}");
        LocalHudState migratedAndSaved = store.load();
        assertEquals(HudLifecycleReducer.Phase.SAVED, migratedAndSaved.lifecycle().phase());
        assertTrue(Files.readString(directory.resolve("clock.json")).contains("\"version\": 1"));

        Files.writeString(directory.resolve("clock.json"), "not-json");
        LocalHudState recovered = store.load();
        assertEquals(LocalHudState.defaults(LocalHudModule.CLOCK), recovered);
        try (var files = Files.list(directory)) {
            assertTrue(files.anyMatch(path -> path.getFileName().toString().startsWith("clock.json.invalid-")));
        }
    }
}
