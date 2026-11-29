package dev.renderhud.menu;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.core.CoordinatesConfigStore;
import dev.renderhud.core.CoordinatesSettings;
import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.NativeCoordinatesSettings.Kind;
import dev.renderhud.menu.NativeCoordinatesSettings.Option;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static dev.renderhud.menu.NativeCoordinatesSettings.*;
import static org.junit.jupiter.api.Assertions.*;

class NativeCoordinatesSettingsTest {
    private static final List<String> DECLARED_IDS = List.of("enabled", "scale", "textShadow", "showWhileTyping",
            "background", "border", "borderThickness", "decimalCoordinates", "moveChildrenIndividually",
            "backgroundColor", "borderColor");

    @Test void allElevenConfigIdsAppearOnceInDeclarationOrderRatherThanGuiOrder() {
        List<Option> all = options("");
        List<String> ids = all.stream().map(Option::id).toList();
        assertEquals(DECLARED_IDS, ids);
        assertEquals(11, new HashSet<>(ids).size());
        Set<String> configFields = Arrays.stream(CoordinatesSettings.class.getDeclaredFields())
                .filter(field -> !Modifier.isStatic(field.getModifiers()))
                .map(field -> field.getName()).collect(Collectors.toSet());
        assertEquals(configFields, new HashSet<>(ids));
        assertEquals(7, all.stream().filter(option -> option.kind() == Kind.TOGGLE).count());
        assertEquals(2, all.stream().filter(option -> option.kind() == Kind.NUMBER).count());
        assertEquals(2, all.stream().filter(option -> option.kind() == Kind.COLOR).count());
        for (Option option : all) {
            assertEquals(option, option(option.id()));
            assertFalse(option.label().isBlank());
        }
        // A declaration in the catalog is not a claim of a working child-movement editor.
        assertEquals(Kind.TOGGLE, option("moveChildrenIndividually").kind());
        assertThrows(UnsupportedOperationException.class, all::clear);
        assertThrows(UnsupportedOperationException.class, () -> options("color").clear());
    }

    @ParameterizedTest
    @CsvSource({"scale,0.25,5", "borderThickness,0.5,3"})
    void numberMetadataContainsProvenSourceLimitsWithoutASliderStep(String id, double min, double max) {
        Option option = option(id);
        assertEquals(Kind.NUMBER, option.kind());
        assertEquals(min, option.min());
        assertEquals(max, option.max());
    }

    @Test void queryFilteringUsesNativeNormalizationAndKeepsDeclarationOrder() {
        assertEquals(options(""), options(null));
        assertEquals(options(""), options("  -_  "));
        assertEquals(List.of(option("scale")), options("HÚD-scale"));
        assertEquals(List.of(option("showWhileTyping")), options("SHOW-WHÍLE-TYPING"));
        assertEquals(List.of(option("background"), option("backgroundColor")), options("background"));
        assertEquals(List.of(option("border"), option("borderThickness"), option("borderColor")), options("border"));
        assertEquals(List.of(option("backgroundColor"), option("borderColor")), options("CÓL-OR"));
        assertEquals(List.of(option("enabled"), option("decimalCoordinates")), options("coordinates"));
        assertTrue(options("zoom").isEmpty());
        assertTrue(options("border.color").isEmpty(), "The existing normalizer retains periods");
        Locale previous = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("tr-TR"));
            assertEquals(List.of(option("moveChildrenIndividually")), options("MOVE CHILDREN INDIVIDUALLY"));
        } finally { Locale.setDefault(previous); }
    }

    @Test void typedDefaultValuesMatchTheReadableDeclarationsAndCurrentSchema() {
        CoordinatesSettings defaults = new CoordinatesSettings();
        assertTrue(toggleValue(defaults, "enabled"));
        assertEquals(1, numberValue(defaults, "scale"));
        for (String id : List.of("textShadow", "showWhileTyping", "background")) assertTrue(toggleValue(defaults, id));
        for (String id : List.of("border", "decimalCoordinates", "moveChildrenIndividually")) assertFalse(toggleValue(defaults, id));
        assertEquals(0.5, numberValue(defaults, "borderThickness"));
        assertEquals(0x6F000000, colorValue(defaults, "backgroundColor"));
        assertEquals(0x9F000000, colorValue(defaults, "borderColor"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"enabled", "textShadow", "showWhileTyping", "background", "border",
            "decimalCoordinates", "moveChildrenIndividually"})
    void booleanTransactionsReadLiveValuesAndPreserveEveryOtherField(String id) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        boolean initial = before.get(id).getAsBoolean();
        assertEquals(initial, toggleValue(current, id));
        CoordinatesSettings updated = update(current, id, Boolean.toString(!initial), false);
        assertNotSame(current, updated);
        assertEquals(!initial, toggleValue(updated, id));
        assertOnlyChanged(before, updated, id, BridgeJson.json(!initial));
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @CsvSource({"scale,1.23456789", "scale,4.999999", "borderThickness,1.23456789", "borderThickness,2.999999"})
    void directNumbersPreserveOffStepValuesWithExistingDoubleOrFloatStorage(String id, String encoded) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        assertEquals(before.get(id).getAsDouble(), numberValue(current, id));
        double parsed = Double.parseDouble(encoded);
        double expected = id.equals("scale") ? parsed : (double) (float) parsed;
        CoordinatesSettings updated = update(current, id, encoded, false);
        assertEquals(expected, numberValue(updated, id));
        assertOnlyChanged(before, updated, id, BridgeJson.json(expected));
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @CsvSource({"scale,-100,0.25", "scale,0.25,0.25", "scale,5,5", "scale,100,5", "scale,1.7976931348623157e308,5",
            "borderThickness,-100,0.5", "borderThickness,0.5,0.5", "borderThickness,3,3", "borderThickness,100,3",
            "borderThickness,1.7976931348623157e308,3", "borderThickness,-1.7976931348623157e308,0.5"})
    void finiteNumericPatchesClampBeforeStorageWithoutFloatOverflow(String id, String encoded, double expected) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        CoordinatesSettings updated = update(current, id, encoded, false);
        assertEquals(expected, numberValue(updated, id));
        assertOnlyChanged(before, updated, id, BridgeJson.json(expected));
        assertEquals(before, snapshot(current));
    }

    @Test void copyIsDetachedAndPreservesAllElevenFields() {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        CoordinatesSettings detached = copy(current);
        assertNotSame(current, detached);
        assertEquals(before, snapshot(detached));
        detached.backgroundColor = 0;
        detached.enabled = !current.enabled;
        detached.moveChildrenIndividually = !current.moveChildrenIndividually;
        assertEquals(before, snapshot(current));
    }

    @Test void copyingAndSuccessfulTransactionsNormalizeOnlyTheDetachedCandidate() {
        CoordinatesSettings current = customized();
        current.scale = 100;
        current.borderThickness = -1;
        JsonObject before = snapshot(current);
        CoordinatesSettings detached = copy(current);
        assertEquals(5, detached.scale);
        assertEquals(0.5f, detached.borderThickness);
        CoordinatesSettings updated = update(current, "enabled", "true", false);
        assertEquals(5, updated.scale);
        assertEquals(0.5f, updated.borderThickness);
        assertTrue(updated.enabled);
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void copyRepairsNonfiniteStoredNumbersWithoutChangingTheSource(double value) {
        CoordinatesSettings current = customized();
        current.scale = value;
        current.borderThickness = (float) value;
        CoordinatesSettings detached = copy(current);
        assertEquals(1, detached.scale);
        assertEquals(0.5f, detached.borderThickness);
        assertEquals(value, current.scale);
        assertEquals((float) value, current.borderThickness);
        assertEquals(current.backgroundColor, detached.backgroundColor);
        assertEquals(current.moveChildrenIndividually, detached.moveChildrenIndividually);
    }

    @ParameterizedTest
    @ValueSource(strings = {"backgroundColor", "borderColor"})
    void hexPatchesKeepPackedArgbOrderingAndMatchThePublicFpsApi(String id) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        assertEquals(before.get(id).getAsInt(), colorValue(current, id));
        for (var sample : List.of(Map.entry("44aaff", 0xFF44AAFF), Map.entry("#44AAff", 0xFF44AAFF),
                Map.entry("8044aaff", 0x8044AAFF), Map.entry("#8044AAFF", 0x8044AAFF),
                Map.entry("00010203", 0x00010203), Map.entry("FFFFFFFF", 0xFFFFFFFF))) {
            String patch = colorPatch(sample.getKey());
            assertEquals(NativeFpsSettings.colorPatch(sample.getKey()), patch);
            assertEquals(sample.getKey(), JsonParser.parseString(patch).getAsJsonObject().get("hex").getAsString());
            CoordinatesSettings updated = update(current, id, patch, false);
            assertEquals(sample.getValue().intValue(), colorValue(updated, id));
            assertFpsColorParity(current, updated, id, patch);
            assertOnlyChanged(before, updated, id, BridgeJson.json(sample.getValue()));
            assertEquals(before, snapshot(current));
        }
    }

    @ParameterizedTest
    @CsvSource({"0,FFFF0000", "0.16666666666666666,FFFFFF00", "0.3333333333333333,FF00FF00",
            "0.5,FF00FFFF", "0.6666666666666666,FF0000FF", "0.8333333333333334,FFFF00FF", "1,FFFF0000"})
    void hsvConversionCoversAllSixSectorsAndTheHueWrap(double hue, String expectedHex) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        String patch = "{\"hue\":" + hue + ",\"saturation\":1,\"brightness\":1,\"opacity\":1}";
        int expected = (int) Long.parseLong(expectedHex, 16);
        for (String id : List.of("backgroundColor", "borderColor")) {
            CoordinatesSettings updated = update(current, id, patch, false);
            assertEquals(expected, colorValue(updated, id));
            assertFpsColorParity(current, updated, id, patch);
            assertOnlyChanged(before, updated, id, BridgeJson.json(expected));
        }
        assertEquals(before, snapshot(current));
    }

    @Test void partialColorPatchesRetainUnspecifiedComponentsAndRoundOpacityLikeFps() {
        CoordinatesSettings current = customized();
        current.backgroundColor = 0x40204080;
        current.borderColor = 0x40204080;
        JsonObject before = snapshot(current);
        Map<String, Integer> patches = Map.of(
                "{}", 0x40204080,
                "{\"opacity\":0}", 0x00204080,
                "{\"opacity\":0.1}", 0x1A204080,
                "{\"opacity\":0.5}", 0x80204080,
                "{\"opacity\":1}", 0xFF204080,
                "{\"saturation\":0}", 0x40808080,
                "{\"brightness\":0}", 0x40000000,
                "{\"hue\":0}", 0x40802020,
                "{\"hex\":\"404488cc\",\"hue\":0,\"saturation\":1,\"brightness\":1,\"opacity\":0.5}", 0x80FF0000);
        for (String id : List.of("backgroundColor", "borderColor")) {
            for (var patch : patches.entrySet()) {
                CoordinatesSettings updated = update(current, id, patch.getKey(), false);
                assertEquals(patch.getValue().intValue(), colorValue(updated, id), patch.getKey());
                assertFpsColorParity(current, updated, id, patch.getKey());
                assertOnlyChanged(before, updated, id, BridgeJson.json(patch.getValue()));
            }
        }
        assertEquals(before, snapshot(current));
    }

    @Test void staticChromaMetadataIsAcceptedAndAnimatedSettingsAreExplicitlyUnavailable() {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        for (String id : List.of("backgroundColor", "borderColor")) {
            for (String patch : List.of("{\"chroma\":{}}",
                    "{\"chroma\":{\"chroma\":false,\"chromaSpeed\":40,\"chromaType\":\"STATIC\"}}")) {
                CoordinatesSettings updated = update(current, id, patch, false);
                assertEquals(before, snapshot(updated));
                assertFpsColorParity(current, updated, id, patch);
            }
            for (String patch : List.of("{\"chroma\":{\"chroma\":true}}", "{\"chroma\":{\"chromaSpeed\":41}}",
                    "{\"chroma\":{\"chromaType\":\"RAINBOW\"}}")) {
                assertThrows(UnsupportedOperationException.class, () -> update(current, id, patch, false));
                assertEquals(before, snapshot(current));
            }
        }
    }

    @Test void resettingEveryIdUsesItsCurrentSchemaDefaultAndPreservesOtherFields() {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        JsonObject defaults = snapshot(new CoordinatesSettings());
        for (Option option : options("")) {
            String id = option.id();
            assertNotEquals(defaults.get(id), before.get(id), id);
            for (String ignored : Arrays.asList(null, "{invalid")) {
                CoordinatesSettings reset = update(current, id, ignored, true);
                assertNotSame(current, reset);
                assertOnlyChanged(before, reset, id, defaults.get(id));
                assertEquals(before, snapshot(current));
            }
        }
    }

    @Test void allTransactionsRoundTripThroughTheExistingConfigStoreWithoutSchemaAdditions(@TempDir Path directory)
            throws IOException {
        CoordinatesSettings expected = customized();
        JsonObject values = snapshot(expected);
        CoordinatesSettings candidate = new CoordinatesSettings();
        for (Option option : options("")) {
            String id = option.id();
            String patch = option.kind() == Kind.COLOR
                    ? colorPatch(String.format(Locale.ROOT, "%08x", colorValue(expected, id)))
                    : values.get(id).toString();
            candidate = update(candidate, id, patch, false);
        }
        Path path = directory.resolve("config/coordinates.json");
        CoordinatesConfigStore store = new CoordinatesConfigStore(path);
        store.save(candidate);
        assertEquals(values, snapshot(new CoordinatesConfigStore(path).load()));
        JsonObject stored = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
        assertEquals(new HashSet<>(DECLARED_IDS), stored.keySet());
        assertEquals(values.get("backgroundColor").getAsInt(), stored.get("backgroundColor").getAsInt());
        assertEquals(values.get("borderColor").getAsInt(), stored.get("borderColor").getAsInt());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "unknown", "Scale", "text-shadow", "textshadow", "x", "y", "mode", "copyCoords", "biome"})
    void unknownIdsAreRejectedByAllAccessorsAndTransactions(String id) {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        assertThrows(IllegalArgumentException.class, () -> option(id));
        assertThrows(IllegalArgumentException.class, () -> toggleValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> numberValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> colorValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> update(current, id, "true", false));
        assertThrows(IllegalArgumentException.class, () -> update(current, id, null, true));
        assertEquals(before, snapshot(current));
    }

    @Test void typedAccessRejectsEveryWrongKind() {
        CoordinatesSettings current = customized();
        for (Option option : options("")) {
            String id = option.id();
            if (option.kind() != Kind.TOGGLE) assertThrows(IllegalArgumentException.class, () -> toggleValue(current, id));
            if (option.kind() != Kind.NUMBER) assertThrows(IllegalArgumentException.class, () -> numberValue(current, id));
            if (option.kind() != Kind.COLOR) assertThrows(IllegalArgumentException.class, () -> colorValue(current, id));
        }
    }

    @Test void invalidBooleanNumericAndColorPatchesAreRejectedTransactionally() {
        CoordinatesSettings current = customized();
        JsonObject before = snapshot(current);
        for (Option option : options("")) {
            List<String> invalid = switch (option.kind()) {
                case TOGGLE -> List.of("\"false\"", "0", "null", "[]", "{}", "{", "", "true false",
                        "/* comment */ true", "True");
                case NUMBER -> List.of("\"1\"", "true", "null", "[]", "{}", "{", "", "NaN", "Infinity",
                        "-Infinity", "1e309", "-1e309", "1 2", "01", "/* comment */ 1");
                case COLOR -> List.of("1", "\"ff0000\"", "null", "[]", "{", "", "{hex:'112233'}",
                        "{\"hex\":\"112233\"} {}", "{\"hex\":\"xyz\"}", "{\"hex\":null}", "{\"hex\":112233}",
                        "{\"hex\":[\"112233\"]}", "{\"hue\":-0.1}", "{\"saturation\":1.1}", "{\"brightness\":\"1\"}",
                        "{\"opacity\":true}", "{\"opacity\":null}", "{\"opacity\":[]}", "{\"opacity\":1e309}",
                        "{\"brightness\":NaN}", "{\"hue\":Infinity}", "{\"unknown\":0}", "{\"chroma\":null}",
                        "{\"chroma\":false}", "{\"chroma\":[]}", "{\"chroma\":{\"unknown\":0}}",
                        "{\"chroma\":{\"chroma\":\"false\"}}", "{\"chroma\":{\"chromaSpeed\":\"40\"}}",
                        "{\"chroma\":{\"chromaSpeed\":1e309}}", "{\"chroma\":{\"chromaType\":[\"STATIC\"]}}",
                        "{\"hex\":\"ff112233\",\"hue\":0.5,\"opacity\":-1}");
            };
            for (String encoded : invalid) {
                assertThrows(IllegalArgumentException.class, () -> update(current, option.id(), encoded, false),
                        option.id() + ": " + encoded);
                assertEquals(before, snapshot(current));
            }
            assertThrows(IllegalArgumentException.class, () -> update(current, option.id(), null, false));
            assertEquals(before, snapshot(current));
        }
    }

    @Test void rejectedTransactionsDoNotNormalizeInvalidCallerStateEither() {
        CoordinatesSettings current = customized();
        current.scale = 100;
        current.borderThickness = Float.NaN;
        assertThrows(IllegalArgumentException.class, () -> update(current, "scale", "1e309", false));
        assertThrows(IllegalArgumentException.class,
                () -> update(current, "backgroundColor", "{\"hex\":\"ff0000\",\"unknown\":0}", false));
        assertThrows(UnsupportedOperationException.class,
                () -> update(current, "borderColor", "{\"opacity\":0.5,\"chroma\":{\"chroma\":true}}", false));
        assertEquals(100, current.scale);
        assertTrue(Float.isNaN(current.borderThickness));
        assertEquals(0x40204080, current.backgroundColor);
        assertEquals(0x80775533, current.borderColor);
    }

    @Test void invalidHexCannotBecomeAPatch() {
        for (String hex : List.of("", "#fff", "12345", "1234567", "123456789", "gg1122", "##112233",
                " 112233", "112233 ", "0xff112233", "\"},\"opacity\":0")) {
            assertThrows(IllegalArgumentException.class, () -> colorPatch(hex), hex);
        }
        assertThrows(IllegalArgumentException.class, () -> colorPatch(null));
    }

    private static CoordinatesSettings customized() {
        CoordinatesSettings settings = new CoordinatesSettings();
        settings.enabled = false;
        settings.scale = 2.125;
        settings.textShadow = false;
        settings.showWhileTyping = false;
        settings.background = false;
        settings.border = true;
        settings.borderThickness = 1.375f;
        settings.decimalCoordinates = true;
        settings.moveChildrenIndividually = true;
        settings.backgroundColor = 0x40204080;
        settings.borderColor = 0x80775533;
        return settings;
    }

    private static JsonObject snapshot(CoordinatesSettings settings) {
        return BridgeJson.GSON.toJsonTree(settings).getAsJsonObject();
    }

    private static void assertOnlyChanged(JsonObject before, CoordinatesSettings updated, String id, JsonElement expected) {
        JsonObject target = before.deepCopy();
        target.add(id, expected);
        assertEquals(target, snapshot(updated));
    }

    private static void assertFpsColorParity(CoordinatesSettings current, CoordinatesSettings updated, String id, String patch) {
        HudSettings fps = new HudSettings();
        fps.backgroundColor = colorValue(current, id);
        JsonElement fpsBefore = BridgeJson.GSON.toJsonTree(fps);
        HudSettings fpsUpdated = NativeFpsSettings.update(fps, "backgroundColor", patch, false);
        assertEquals(NativeFpsSettings.colorValue(fpsUpdated, "backgroundColor"), colorValue(updated, id));
        assertEquals(fpsBefore, BridgeJson.GSON.toJsonTree(fps));
    }
}
