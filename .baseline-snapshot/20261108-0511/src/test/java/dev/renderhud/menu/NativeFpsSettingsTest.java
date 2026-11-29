package dev.renderhud.menu;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.NativeFpsSettings.Kind;
import dev.renderhud.menu.NativeFpsSettings.Option;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static dev.renderhud.menu.NativeFpsSettings.*;
import static org.junit.jupiter.api.Assertions.*;

class NativeFpsSettingsTest {
    private static final double EPSILON = 1e-9;

    @Test void allEighteenExistingSettingsAppearOnceInNativeOrder() {
        List<Option> all = options("");
        List<String> ids = all.stream().map(Option::id).toList();
        assertEquals(List.of("background", "textShadow", "brackets", "reverseOrder",
                "staticBackgroundWidth", "staticBackgroundHeight", "border", "enabled",
                "scale", "backgroundWidth", "backgroundHeight", "borderThickness", "x", "y",
                "textColor", "bracketColor", "backgroundColor", "borderColor"), ids);
        assertEquals(18, new HashSet<>(ids).size());
        assertEquals(new HashSet<>(FpsSettingsModel.IDS), new HashSet<>(ids));
        assertTrue(all.subList(0, 8).stream().allMatch(option -> option.kind() == Kind.TOGGLE));
        assertTrue(all.subList(8, 14).stream().allMatch(option -> option.kind() == Kind.SLIDER));
        assertTrue(all.subList(14, 18).stream().allMatch(option -> option.kind() == Kind.COLOR));
        for (Option option : all) {
            assertEquals(option, option(option.id()));
            assertTrue(option.label().matches("[A-Za-z ()]+"));
            assertTrue(option.label().length() <= 30);
        }
        assertThrows(UnsupportedOperationException.class, () -> all.clear());
    }

    @ParameterizedTest
    @CsvSource({"scale,0.25,5,0.05", "backgroundWidth,50,62,1", "backgroundHeight,10,22,1",
            "borderThickness,0.5,3,0.5", "x,0,4096,1", "y,0,4096,1"})
    void sliderMetadataMatchesTheExistingModelExactly(String id, double min, double max, double step) {
        Option option = option(id);
        JsonObject existing = FpsSettingsModel.option(new HudSettings(), id);
        assertEquals(min, option.min());
        assertEquals(max, option.max());
        assertEquals(step, option.step());
        assertEquals(existing.get("min").getAsDouble(), option.min());
        assertEquals(existing.get("max").getAsDouble(), option.max());
        assertEquals(existing.get("roundTo").getAsDouble(), option.step());
    }

    @Test void searchNormalizesLabelsAndIdsWithoutReorderingMatches() {
        assertEquals(options(""), options(null));
        assertEquals(options(""), options("  -_  "));
        assertEquals(List.of(option("scale")), options("HÚD-scale"));
        assertEquals(List.of(option("enabled")), options("eNaBLeD"));
        assertEquals(List.of(option("x")), options("X (GUI pixels)"));
        assertEquals(List.of(option("textColor"), option("bracketColor"),
                option("backgroundColor"), option("borderColor")), options("CÓL-OR"));
        assertEquals(List.of(option("background"), option("staticBackgroundWidth"),
                option("staticBackgroundHeight"), option("backgroundWidth"),
                option("backgroundHeight"), option("backgroundColor")), options("background"));
        assertTrue(options("zoom").isEmpty());
        assertTrue(options("text.color").isEmpty(), "Periods are retained by the existing normalizer");
        Locale previous = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("tr-TR"));
            assertEquals(List.of(option("borderThickness")), options("BORDER THICKNESS"));
        } finally { Locale.setDefault(previous); }
    }

    @ParameterizedTest
    @ValueSource(strings = {"background", "textShadow", "brackets", "reverseOrder",
            "staticBackgroundWidth", "staticBackgroundHeight", "border", "enabled"})
    void booleansUseLiveValuesAndUpdatesLeaveCurrentUntouched(String id) {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        boolean initial = before.get(id).getAsBoolean();
        assertEquals(initial, toggleValue(current, id));
        HudSettings updated = update(current, id, Boolean.toString(!initial), false);
        assertNotSame(current, updated);
        assertEquals(!initial, toggleValue(updated, id));
        assertOnlyChanged(before, updated, id, BridgeJson.json(!initial));
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @CsvSource({"scale,1.234", "backgroundWidth,60", "backgroundHeight,20",
            "borderThickness,1.25", "x,5000", "y,2147483647"})
    void directNumericUpdatesPreserveExistingOffStepValuesAndUnboundedPositions(String id, String encoded) {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        assertEquals(before.get(id).getAsDouble(), numberValue(current, id));
        HudSettings updated = update(current, id, encoded, false);
        assertEquals(Double.parseDouble(encoded), numberValue(updated, id), EPSILON);
        assertOnlyChanged(before, updated, id, JsonParser.parseString(encoded));
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @CsvSource({"scale,-100,0.25", "scale,100,5", "backgroundWidth,4,50", "backgroundWidth,100,62",
             "backgroundHeight,0,10", "backgroundHeight,100,22", "borderThickness,-1,0.5",
             "borderThickness,10,3", "x,-1,-1", "y,-100,-100"})
    void updatesRetainExistingNormalization(String id, String encoded, double expected) {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        HudSettings updated = update(current, id, encoded, false);
        assertEquals(expected, numberValue(updated, id));
        assertEquals(snapshot(FpsSettingsModel.update(current, id, encoded, false)), snapshot(updated));
        assertEquals(before, snapshot(current));
    }

    @Test void hexPatchesRoundTripAllFourPackedArgbColorsWithoutMutation() {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        for (Option option : options("color")) {
            assertEquals(before.get(option.id()).getAsInt(), colorValue(current, option.id()));
            for (var sample : List.of(Map.entry("44aaff", 0xFF44AAFF), Map.entry("#44AAff", 0xFF44AAFF),
                    Map.entry("8044aaff", 0x8044AAFF), Map.entry("#8044AAFF", 0x8044AAFF),
                    Map.entry("00010203", 0x00010203), Map.entry("FFFFFFFF", 0xFFFFFFFF))) {
                String patch = colorPatch(sample.getKey());
                JsonObject json = JsonParser.parseString(patch).getAsJsonObject();
                assertEquals(1, json.size());
                assertEquals(sample.getKey(), json.get("hex").getAsString());
                HudSettings updated = update(current, option.id(), patch, false);
                assertEquals(sample.getValue().intValue(), colorValue(updated, option.id()));
                assertOnlyChanged(before, updated, option.id(), BridgeJson.json(sample.getValue()));
                assertEquals(before, snapshot(current));
            }
        }
    }

    @Test void colorUpdatesKeepExistingHsvOpacityAndStaticChromaSemantics() {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        String patch = "{\"hue\":0,\"saturation\":1,\"brightness\":1,\"opacity\":0.5,"
                + "\"chroma\":{\"chroma\":false,\"chromaSpeed\":40,\"chromaType\":\"STATIC\"}}";
        for (Option option : options("color")) {
            HudSettings red = update(current, option.id(), patch, false);
            assertEquals(0x80FF0000, colorValue(red, option.id()));
            assertEquals(0xFFFF0000, colorValue(update(red, option.id(), "{\"opacity\":1}", false), option.id()));
            assertEquals(0x80FF0000, colorValue(red, option.id()));
            assertThrows(UnsupportedOperationException.class,
                    () -> update(current, option.id(), "{\"chroma\":{\"chroma\":true}}", false));
        }
        assertEquals(before, snapshot(current));
    }

    @Test void resetRestoresEachExistingDefaultAndIgnoresEncodedInputWithoutMutation() {
        HudSettings defaults = new HudSettings();
        JsonObject defaultValues = snapshot(defaults);
        for (Option option : options("")) {
            String encoded = switch (option.kind()) {
                case TOGGLE -> Boolean.toString(!toggleValue(defaults, option.id()));
                case SLIDER -> sliderValue(option, 1);
                case COLOR -> colorPatch("8044aaff");
            };
            HudSettings changed = update(defaults, option.id(), encoded, false);
            JsonObject beforeReset = snapshot(changed);
            assertNotEquals(defaultValues.get(option.id()), beforeReset.get(option.id()), option.id());
            HudSettings reset = update(changed, option.id(), "{", true);
            assertNotSame(changed, reset);
            assertEquals(defaultValues, snapshot(reset), option.id());
            assertEquals(beforeReset, snapshot(changed));
        }
        assertEquals(defaultValues, snapshot(defaults));
    }

    @Test void copyIsDetachedAndUsesExistingNormalizationWithoutMutatingItsSource() {
        HudSettings current = new HudSettings();
        current.x = -10;
        current.y = Integer.MAX_VALUE;
        current.scale = 100;
        current.backgroundWidth = 0;
        current.backgroundHeight = 100;
        current.borderThickness = 4;
        current.textColor = 0x12345678;
        JsonObject before = snapshot(current);
        HudSettings copied = copy(current);
        assertNotSame(current, copied);
        assertEquals(snapshot(FpsSettingsModel.copy(current)), snapshot(copied));
        assertEquals(-10, copied.x);
        assertEquals(Integer.MAX_VALUE, copied.y);
        assertEquals(5, copied.scale);
        assertEquals(50, copied.backgroundWidth);
        assertEquals(22, copied.backgroundHeight);
        assertEquals(3, copied.borderThickness);
        assertEquals(0x12345678, copied.textColor);
        copied.textColor = 0;
        copied.enabled = false;
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @CsvSource({"scale,-100,0.25", "scale,0,0.25", "scale,0.1,0.75", "scale,0.5,2.65",
            "scale,1,5", "scale,100,5", "borderThickness,0.1,1", "borderThickness,0.5,2",
            "backgroundWidth,0.125,52", "backgroundHeight,0.125,12",
            "x,0.0001220703125,1", "y,0.5001220703125,2049"})
    void sliderEncodingClampsAndRoundsMinRelativeHalfSteps(String id, double fraction, String expected) {
        String encoded = sliderValue(option(id), fraction);
        assertEquals(expected, encoded);
        assertEquals(Double.parseDouble(expected), numberValue(update(new HudSettings(), id, encoded, false), id));
    }

    @Test void everySliderRoundTripsWithinBoundsAndOnItsStepGrid() {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        for (Option option : options("")) {
            if (option.kind() != Kind.SLIDER) continue;
            for (int sample = 0; sample <= 100; sample++) {
                String encoded = sliderValue(option, sample / 100.0);
                double value = Double.parseDouble(encoded);
                assertTrue(value >= option.min() && value <= option.max(), option.id());
                double steps = (value - option.min()) / option.step();
                assertEquals(Math.rint(steps), steps, EPSILON, option.id());
                HudSettings updated = update(current, option.id(), encoded, false);
                assertEquals(value, numberValue(updated, option.id()), EPSILON, option.id());
                assertEquals(encoded, sliderValue(option, (value - option.min()) / (option.max() - option.min())));
                if (List.of("x", "y", "backgroundWidth", "backgroundHeight").contains(option.id())) {
                    assertTrue(encoded.matches("[0-9]+"), encoded);
                }
            }
        }
        assertEquals(before, snapshot(current));
    }

    @ParameterizedTest
    @ValueSource(doubles = {Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void nonfiniteSliderFractionsAreRejected(double fraction) {
        for (Option option : options("")) {
            if (option.kind() == Kind.SLIDER) {
                assertThrows(IllegalArgumentException.class, () -> sliderValue(option, fraction), option.id());
            }
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "zoom", "unknown", "Scale", "textcolor"})
    void unknownIdsAreRejectedByLookupsTypedAccessAndUpdates(String id) {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        assertThrows(IllegalArgumentException.class, () -> option(id));
        assertThrows(IllegalArgumentException.class, () -> toggleValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> numberValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> colorValue(current, id));
        assertThrows(IllegalArgumentException.class, () -> update(current, id, "true", false));
        assertThrows(IllegalArgumentException.class, () -> update(current, id, null, true));
        assertEquals(before, snapshot(current));
    }

    @Test void typedAccessRejectsEveryWrongKindAndNullLookup() {
        HudSettings current = new HudSettings();
        for (Option option : options("")) {
            if (option.kind() != Kind.TOGGLE) {
                assertThrows(IllegalArgumentException.class, () -> toggleValue(current, option.id()));
            }
            if (option.kind() != Kind.SLIDER) {
                assertThrows(IllegalArgumentException.class, () -> numberValue(current, option.id()));
                assertThrows(IllegalArgumentException.class, () -> sliderValue(option, 0.5));
            }
            if (option.kind() != Kind.COLOR) {
                assertThrows(IllegalArgumentException.class, () -> colorValue(current, option.id()));
            }
        }
        assertThrows(IllegalArgumentException.class, () -> option(null));
        assertThrows(IllegalArgumentException.class, () -> toggleValue(current, null));
        assertThrows(IllegalArgumentException.class, () -> numberValue(current, null));
        assertThrows(IllegalArgumentException.class, () -> colorValue(current, null));
    }

    @Test void invalidBooleanNumericAndColorUpdatesLeaveCurrentUntouched() {
        HudSettings current = new HudSettings();
        JsonObject before = snapshot(current);
        for (Option option : options("")) {
            List<String> invalid = switch (option.kind()) {
                case TOGGLE -> List.of("\"false\"", "0", "null", "{}", "{");
                case SLIDER -> List.of("\"1\"", "true", "null", "{}", "{", "NaN", "Infinity", "1e309");
                case COLOR -> List.of("1", "\"ff0000\"", "null", "{", "{\"hex\":\"xyz\"}",
                        "{\"opacity\":1.1}", "{\"hue\":-0.1}", "{\"brightness\":\"1\"}", "{\"unknown\":0}");
            };
            for (String encoded : invalid) {
                assertThrows(IllegalArgumentException.class, () -> update(current, option.id(), encoded, false),
                        option.id() + ": " + encoded);
            }
        }
        for (String id : List.of("x", "y", "backgroundWidth", "backgroundHeight")) {
            for (String encoded : List.of("1.5", "2147483648", "-2147483649")) {
                assertThrows(IllegalArgumentException.class, () -> update(current, id, encoded, false));
            }
        }
        assertEquals(before, snapshot(current));
    }

    @Test void invalidHexCannotBecomeAColorPatch() {
        for (String hex : List.of("", "#fff", "12345", "1234567", "123456789", "gg1122", "##112233",
                " 112233", "112233 ", "0xff112233", "\"},\"opacity\":0")) {
            assertThrows(IllegalArgumentException.class, () -> colorPatch(hex), hex);
        }
        assertThrows(IllegalArgumentException.class, () -> colorPatch(null));
    }

    private static JsonObject snapshot(HudSettings settings) {
        return BridgeJson.GSON.toJsonTree(settings).getAsJsonObject();
    }

    private static void assertOnlyChanged(JsonObject before, HudSettings updated, String id, JsonElement expected) {
        JsonObject target = before.deepCopy();
        target.add(id, expected);
        assertEquals(target, snapshot(updated));
    }
}
