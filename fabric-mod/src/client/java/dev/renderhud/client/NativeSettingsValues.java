package dev.renderhud.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.menu.NativeModuleSettings;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Set;

/** Value conversions shared by the native settings adapters, independent of Minecraft widgets. */
final class NativeSettingsValues {
    private static final Set<String> COLOR_COMPONENTS = Set.of("hex", "hue", "saturation", "brightness", "opacity");

    private NativeSettingsValues() { }

    /** Numeric settings use decimal even when their text happens to have six or eight digits. */
    static int integer(String encoded) {
        return new BigDecimal(encoded.trim()).intValueExact();
    }

    /** Apply the published control contract before copying values into an owner. */
    static String normalize(NativeModuleSettings.Option option, String encoded) {
        if (option.kind() == NativeModuleSettings.Kind.CHOICE && !option.choices().contains(encoded))
            throw new IllegalArgumentException("Unknown choice: " + encoded);
        if (option.kind() == NativeModuleSettings.Kind.TEXT && encoded.length() > option.max())
            throw new IllegalArgumentException("Text is too long");
        boolean slider = option.kind() == NativeModuleSettings.Kind.SLIDER;
        boolean boundedNumber = option.kind() == NativeModuleSettings.Kind.NUMBER && option.min() != option.max();
        if (!slider && !boundedNumber) return encoded;
        BigDecimal number = new BigDecimal(encoded.trim());
        if (!Double.isFinite(number.doubleValue())) throw new IllegalArgumentException("Enter a finite number");
        BigDecimal min = BigDecimal.valueOf(option.min()), max = BigDecimal.valueOf(option.max());
        BigDecimal step = BigDecimal.valueOf(option.step());
        number = number.max(min).min(max);
        // Slider ticks start at the minimum, including ranges whose minimum is not a step multiple.
        if (slider) number = number.subtract(min).divide(step, 0, RoundingMode.HALF_UP).multiply(step).add(min);
        return number.max(min).min(max).stripTrailingZeros().toPlainString();
    }

    /** Color text follows the shell's RGB/ARGB convention; decimal packed values preserve all 32 bits. */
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
        if (text.startsWith("0x") || text.startsWith("0X")) {
            String hex = text.substring(2);
            if (!hex.matches("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}"))
                throw new IllegalArgumentException("Use six RGB or eight ARGB hex digits");
            return (int) (Long.parseLong(hex, 16) | (hex.length() == 6 ? 0xFF000000L : 0));
        }
        if (text.matches("#?[0-9a-fA-F]{6}")) return (int) Long.parseLong("FF" + text.replace("#", ""), 16);
        if (text.matches("#?[0-9a-fA-F]{8}")) return (int) Long.parseLong(text.replace("#", ""), 16);
        if (text.startsWith("#")) throw new IllegalArgumentException("Use six RGB or eight ARGB hex digits");
        long packed = new BigDecimal(text).longValueExact();
        if (packed < Integer.MIN_VALUE || packed > 0xFFFFFFFFL)
            throw new IllegalArgumentException("Packed ARGB must fit 32 bits");
        return (int) packed;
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
