package dev.renderhud.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.Set;

/** Value conversions shared by the native settings adapters, independent of Minecraft widgets. */
final class NativeSettingsValues {
    private static final Set<String> COLOR_COMPONENTS = Set.of("hex", "hue", "saturation", "brightness", "opacity");

    private NativeSettingsValues() { }

    /** Numeric settings use decimal even when their text happens to have six or eight digits. */
    static int integer(String encoded) {
        return new BigDecimal(encoded.trim()).intValueExact();
    }

    /** Color text follows the shell's RGB/ARGB convention; a signed decimal preserves packed int values. */
    static int color(int current, String encoded) {
        String text = encoded.trim();
        if (!text.startsWith("{")) return hexOrPacked(text);
        JsonElement parsed = JsonParser.parseString(text);
        if (!parsed.isJsonObject()) throw new IllegalArgumentException("A color object is required");
        JsonObject patch = parsed.getAsJsonObject();
        if (patch.isEmpty() || !COLOR_COMPONENTS.containsAll(patch.keySet()))
            throw new IllegalArgumentException("Unknown color component");
        if (patch.has("hex")) {
            if (patch.size() != 1 || !patch.get("hex").isJsonPrimitive())
                throw new IllegalArgumentException("Hex cannot be combined with color components");
            return hexOrPacked(patch.get("hex").getAsString());
        }
        float[] hsv = Color.RGBtoHSB(current >> 16 & 255, current >> 8 & 255, current & 255, null);
        float hue = component(patch, "hue", hsv[0]);
        float saturation = component(patch, "saturation", hsv[1]);
        float brightness = component(patch, "brightness", hsv[2]);
        int alpha = patch.has("opacity") ? Math.round(component(patch, "opacity", 0) * 255) : current >>> 24;
        return alpha << 24 | Color.HSBtoRGB(hue, saturation, brightness) & 0x00FFFFFF;
    }

    private static int hexOrPacked(String encoded) {
        String text = encoded.trim();
        if (text.matches("#?[0-9a-fA-F]{6}")) return (int) Long.parseLong("FF" + text.replace("#", ""), 16);
        if (text.matches("#?[0-9a-fA-F]{8}")) return (int) Long.parseLong(text.replace("#", ""), 16);
        if (text.startsWith("#")) throw new IllegalArgumentException("Use six RGB or eight ARGB hex digits");
        return integer(text);
    }

    private static float component(JsonObject patch, String name, float fallback) {
        if (!patch.has(name)) return fallback;
        JsonElement element = patch.get(name);
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber())
            throw new IllegalArgumentException("A numeric " + name + " is required");
        float value = element.getAsFloat();
        if (!Float.isFinite(value) || value < 0 || value > 1)
            throw new IllegalArgumentException(name + " must be between zero and one");
        return value;
    }
}
