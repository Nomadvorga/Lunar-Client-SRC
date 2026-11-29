package dev.renderhud.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HudConfigStoreTest {
    @TempDir
    Path temporaryDirectory;

    @Test
    void saveReplacesExistingConfigAndRoundTripsEveryFieldAsPrettyJson() throws IOException {
        Path path = temporaryDirectory.resolve("nested/config/hud.json");
        HudConfigStore store = new HudConfigStore(path);
        store.save(new HudSettings());
        HudSettings expected = new HudSettings();
        expected.enabled = false;
        expected.x = 123;
        expected.y = 456;
        expected.scale = 2.25;
        expected.background = false;
        expected.staticBackgroundWidth = false;
        expected.staticBackgroundHeight = false;
        expected.backgroundWidth = 61;
        expected.backgroundHeight = 21;
        expected.brackets = false;
        expected.textShadow = false;
        expected.reverseOrder = true;
        expected.textColor = 0x12345678;
        expected.bracketColor = 0x89ABCDEF;
        expected.backgroundColor = 0x34567890;
        expected.border = true;
        expected.borderThickness = 2.75f;
        expected.borderColor = 0xFEDCBA98;

        store.save(expected);
        HudSettings actual = new HudConfigStore(path).load();

        assertSettingsEqual(expected, actual);
        String json = Files.readString(path, StandardCharsets.UTF_8);
        assertTrue(json.contains("\n  \"enabled\": false"), "JSON should be pretty-printed");
        assertEquals(List.of(path), children(path.getParent()), "No temporary or backup files remain");
    }

    @Test
    void missingConfigCreatesParentsAndPersistedDefaults() throws IOException {
        Path path = temporaryDirectory.resolve("not/yet/present/hud.json");
        assertFalse(Files.exists(path.getParent()));

        HudSettings loaded = new HudConfigStore(path).load();

        assertTrue(Files.isRegularFile(path));
        assertSettingsEqual(new HudSettings(), loaded);
        assertSettingsEqual(loaded, new HudConfigStore(path).load());
        assertEquals(List.of(path), children(path.getParent()));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{", "{\"x\":", "{\"x\":\"not-an-integer\"}", "", " \n\t ", "null", "[]",
            "{\"enabled\":true} trailing", "{enabled:true}", "// comment\n{}"
    })
    void corruptEmptyOrNullConfigIsPreservedBeforeDefaultsReplaceIt(String original) throws IOException {
        Path path = temporaryDirectory.resolve("hud.json");
        byte[] originalBytes = original.getBytes(StandardCharsets.UTF_8);
        Files.write(path, originalBytes);
        HudConfigStore store = new HudConfigStore(path);

        HudSettings recovered = store.load();

        assertSettingsEqual(new HudSettings(), recovered);
        List<Path> backups = invalidBackups(path);
        assertEquals(1, backups.size());
        assertTrue(backups.getFirst().getFileName().toString().endsWith(".json"));
        assertArrayEquals(originalBytes, Files.readAllBytes(backups.getFirst()));
        assertSettingsEqual(new HudSettings(), new HudConfigStore(path).load());
        assertEquals(2, children(temporaryDirectory).size(), "Reload must not create another backup or temp file");
    }

    @Test
    void repeatedCorruptionProducesDistinctBackupsWithoutReplacingEarlierEvidence() throws IOException {
        Path path = temporaryDirectory.resolve("hud.json");
        HudConfigStore store = new HudConfigStore(path);
        Files.writeString(path, "{first broken document", StandardCharsets.UTF_8);
        store.load();
        Files.writeString(path, "{second broken document", StandardCharsets.UTF_8);
        store.load();

        List<Path> backups = invalidBackups(path);
        assertEquals(2, backups.size());
        Set<String> preserved = new HashSet<>();
        for (Path backup : backups) {
            preserved.add(Files.readString(backup, StandardCharsets.UTF_8));
        }
        assertEquals(Set.of("{first broken document", "{second broken document"), preserved);
        assertEquals(3, children(temporaryDirectory).size());
    }

    @Test
    void validPartialConfigGetsDefaultsAndNormalizationWithoutRewritingTheFile() throws IOException {
        Path path = temporaryDirectory.resolve("hud.json");
        String original = """
                {
                  "x": -5,
                  "y": -12,
                  "scale": 900,
                  "backgroundWidth": 1,
                  "backgroundHeight": 900,
                  "borderThickness": 0.1,
                  "textColor": -1234,
                  "someFutureOption": true
                }
                """;
        Files.writeString(path, original, StandardCharsets.UTF_8);

        HudSettings settings = new HudConfigStore(path).load();

        assertAll(
                () -> assertTrue(settings.enabled),
                () -> assertTrue(settings.background),
                () -> assertEquals(-5, settings.x),
                () -> assertEquals(-12, settings.y),
                () -> assertEquals(5.0, settings.scale),
                () -> assertEquals(50, settings.backgroundWidth),
                () -> assertEquals(22, settings.backgroundHeight),
                () -> assertEquals(0.5f, settings.borderThickness),
                () -> assertEquals(-1234, settings.textColor),
                () -> assertEquals(original, Files.readString(path, StandardCharsets.UTF_8)),
                () -> assertEquals(List.of(path), children(temporaryDirectory)));
    }

    @Test
    void saveNormalizesInvalidLiveSettingsBeforeSerializing() throws IOException {
        Path path = temporaryDirectory.resolve("hud.json");
        HudSettings settings = new HudSettings();
        settings.x = -10;
        settings.y = -20;
        settings.scale = Double.NaN;
        settings.backgroundWidth = Integer.MAX_VALUE;
        settings.backgroundHeight = Integer.MIN_VALUE;
        settings.borderThickness = Float.POSITIVE_INFINITY;
        HudConfigStore store = new HudConfigStore(path);

        store.save(settings);
        HudSettings loaded = store.load();

        assertAll(
                () -> assertEquals(-10, loaded.x),
                () -> assertEquals(-20, loaded.y),
                () -> assertEquals(1.0, loaded.scale),
                () -> assertEquals(62, loaded.backgroundWidth),
                () -> assertEquals(10, loaded.backgroundHeight),
                () -> assertEquals(0.5f, loaded.borderThickness));
        assertSettingsEqual(settings, loaded);
    }

    @Test
    void readErrorsPropagateWithoutRecoveringOrReplacingTheTarget() throws IOException {
        Path path = Files.createDirectory(temporaryDirectory.resolve("hud.json"));
        Path marker = path.resolve("keep.txt");
        Files.writeString(marker, "keep this content", StandardCharsets.UTF_8);

        assertThrows(IOException.class, () -> new HudConfigStore(path).load());

        assertTrue(Files.isDirectory(path));
        assertEquals("keep this content", Files.readString(marker, StandardCharsets.UTF_8));
        assertEquals(List.of(path), children(temporaryDirectory));
    }

    @Test
    void failedReplacementPreservesTheTargetAndRemovesItsTemporarySibling() throws IOException {
        Path path = Files.createDirectory(temporaryDirectory.resolve("hud.json"));
        Path marker = path.resolve("keep.txt");
        Files.writeString(marker, "keep this content", StandardCharsets.UTF_8);

        assertThrows(IOException.class, () -> new HudConfigStore(path).save(new HudSettings()));

        assertTrue(Files.isDirectory(path));
        assertEquals("keep this content", Files.readString(marker, StandardCharsets.UTF_8));
        assertEquals(List.of(path), children(temporaryDirectory));
    }

    @Test
    void parentCreationErrorsPropagateWithoutOverwritingTheObstructingFile() throws IOException {
        Path obstructingFile = temporaryDirectory.resolve("parent-is-a-file");
        Files.writeString(obstructingFile, "keep this content", StandardCharsets.UTF_8);
        HudConfigStore store = new HudConfigStore(obstructingFile.resolve("hud.json"));

        assertThrows(IOException.class, store::load);
        assertThrows(IOException.class, () -> store.save(new HudSettings()));

        assertEquals("keep this content", Files.readString(obstructingFile, StandardCharsets.UTF_8));
        assertEquals(List.of(obstructingFile), children(temporaryDirectory));
    }

    private static List<Path> children(Path directory) throws IOException {
        try (var children = Files.list(directory)) {
            return children.toList();
        }
    }

    private static List<Path> invalidBackups(Path path) throws IOException {
        String prefix = path.getFileName() + ".invalid-";
        return children(path.getParent()).stream()
                .filter(child -> child.getFileName().toString().startsWith(prefix))
                .toList();
    }

    private static void assertSettingsEqual(HudSettings expected, HudSettings actual) {
        assertAll(
                () -> assertEquals(expected.enabled, actual.enabled, "enabled"),
                () -> assertEquals(expected.x, actual.x, "x"),
                () -> assertEquals(expected.y, actual.y, "y"),
                () -> assertEquals(expected.scale, actual.scale, "scale"),
                () -> assertEquals(expected.background, actual.background, "background"),
                () -> assertEquals(expected.staticBackgroundWidth, actual.staticBackgroundWidth, "static width"),
                () -> assertEquals(expected.staticBackgroundHeight, actual.staticBackgroundHeight, "static height"),
                () -> assertEquals(expected.backgroundWidth, actual.backgroundWidth, "background width"),
                () -> assertEquals(expected.backgroundHeight, actual.backgroundHeight, "background height"),
                () -> assertEquals(expected.brackets, actual.brackets, "brackets"),
                () -> assertEquals(expected.textShadow, actual.textShadow, "text shadow"),
                () -> assertEquals(expected.reverseOrder, actual.reverseOrder, "reverse order"),
                () -> assertEquals(expected.textColor, actual.textColor, "text color"),
                () -> assertEquals(expected.bracketColor, actual.bracketColor, "bracket color"),
                () -> assertEquals(expected.backgroundColor, actual.backgroundColor, "background color"),
                () -> assertEquals(expected.border, actual.border, "border"),
                () -> assertEquals(expected.borderThickness, actual.borderThickness, "border thickness"),
                () -> assertEquals(expected.borderColor, actual.borderColor, "border color"));
    }
}
