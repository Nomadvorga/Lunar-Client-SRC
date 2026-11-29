package dev.renderhud.menu;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** Minecraft-independent presentation adapter for the existing FPS settings model. */
public final class NativeFpsSettings {
    public enum Kind { TOGGLE, SLIDER, COLOR }

    /** Range and step are only meaningful for sliders. */
    public record Option(String id, String label, Kind kind, double min, double max, double step) {}

    private static final List<Option> OPTIONS = List.of(
            describe("background", "Background"),
            describe("textShadow", "Text Shadow"),
            describe("brackets", "Brackets"),
            describe("reverseOrder", "Reverse Order"),
            describe("staticBackgroundWidth", "Static Background Width"),
            describe("staticBackgroundHeight", "Static Background Height"),
            describe("border", "Border"),
            describe("enabled", "FPS HUD enabled"),
            describe("scale", "HUD scale"),
            describe("backgroundWidth", "Background Width"),
            describe("backgroundHeight", "Background Height"),
            describe("borderThickness", "Border Thickness"),
            describe("x", "X (GUI pixels)"),
            describe("y", "Y (GUI pixels)"),
            describe("textColor", "Text Color"),
            describe("bracketColor", "Bracket Color"),
            describe("backgroundColor", "Background Color"),
            describe("borderColor", "Border Color"));

    private NativeFpsSettings() {}

    public static List<Option> options(String query) {
        String needle = ModBrowserLayout.normalizeQuery(query);
        return OPTIONS.stream()
                .filter(option -> ModBrowserLayout.normalizeQuery(option.label()).contains(needle)
                        || ModBrowserLayout.normalizeQuery(option.id()).contains(needle))
                .toList();
    }

    public static Option option(String id) {
        for (Option option : OPTIONS) if (option.id().equals(id)) return option;
        throw new IllegalArgumentException("Unknown FPS setting: " + id);
    }

    public static HudSettings copy(HudSettings settings) {
        return FpsSettingsModel.copy(settings);
    }

    public static HudSettings update(HudSettings current, String id, String encoded, boolean reset) {
        return FpsSettingsModel.update(current, id, encoded, reset);
    }

    public static boolean toggleValue(HudSettings settings, String id) {
        return value(settings, id, Kind.TOGGLE).getAsBoolean();
    }

    public static double numberValue(HudSettings settings, String id) {
        return value(settings, id, Kind.SLIDER).getAsDouble();
    }

    /** Returns packed ARGB, using the configuration's existing color representation. */
    public static int colorValue(HudSettings settings, String id) {
        return value(settings, id, Kind.COLOR).getAsInt();
    }

    /** Encodes a finite slider fraction, clamped and rounded to the nearest min-relative step. */
    public static String sliderValue(Option option, double fraction) {
        requireKind(option, Kind.SLIDER);
        if (!Double.isFinite(fraction)) throw new IllegalArgumentException("Expected finite slider fraction");
        BigDecimal min = BigDecimal.valueOf(option.min());
        BigDecimal max = BigDecimal.valueOf(option.max());
        BigDecimal step = BigDecimal.valueOf(option.step());
        BigDecimal offset = max.subtract(min).multiply(BigDecimal.valueOf(Math.clamp(fraction, 0, 1)));
        BigDecimal steps = offset.divide(step, 0, RoundingMode.HALF_UP);
        return min.add(steps.multiply(step)).max(min).min(max).stripTrailingZeros().toPlainString();
    }

    /** Builds an existing hex patch; color conversion remains in FpsSettingsModel. */
    public static String colorPatch(String hex) {
        if (hex == null || !hex.matches("#?[a-fA-F0-9]{6}([a-fA-F0-9]{2})?")) {
            throw new IllegalArgumentException("Expected RRGGBB or AARRGGBB");
        }
        return BridgeJson.object("hex", hex).toString();
    }

    private static Option describe(String id, String label) {
        JsonObject model = FpsSettingsModel.option(new HudSettings(), id);
        Kind kind = switch (model.get("type").getAsString()) {
            case "toggle" -> Kind.TOGGLE;
            case "slider" -> Kind.SLIDER;
            case "color_picker" -> Kind.COLOR;
            default -> throw new IllegalArgumentException("Unknown FPS setting kind");
        };
        return kind == Kind.SLIDER
                ? new Option(id, label, kind, model.get("min").getAsDouble(),
                        model.get("max").getAsDouble(), model.get("roundTo").getAsDouble())
                : new Option(id, label, kind, 0, 0, 0);
    }

    private static JsonElement value(HudSettings settings, String id, Kind kind) {
        requireKind(option(id), kind);
        return BridgeJson.GSON.toJsonTree(settings).getAsJsonObject().get(id);
    }

    private static void requireKind(Option option, Kind kind) {
        if (option.kind() != kind) throw new IllegalArgumentException("Expected " + kind + " setting: " + option.id());
    }
}
