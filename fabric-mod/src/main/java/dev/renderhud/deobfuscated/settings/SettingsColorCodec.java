package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Color;
import java.util.Locale;

/** Shared AARRGGBB and HSV edit boundary for recovered Lunar settings pages. */
public final class SettingsColorCodec {
    private SettingsColorCodec() { }

    public static int decode(int current, String encoded) {
        String value = encoded.trim();
        if (!value.startsWith("{")) {
            String hex = value.replaceFirst("^(#|0[xX])", "");
            if (!hex.matches("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}"))
                throw new IllegalArgumentException("Use RRGGBB or AARRGGBB");
            long parsed = Long.parseLong(hex, 16);
            return (int) (hex.length() == 6 ? parsed | 0xFF000000L : parsed);
        }
        JsonObject patch = JsonParser.parseString(value).getAsJsonObject();
        float[] hsv = Color.RGBtoHSB(current >>> 16 & 255, current >>> 8 & 255, current & 255, null);
        double alpha = (current >>> 24) / 255.0;
        for (var entry : patch.entrySet()) {
            double number = entry.getValue().getAsDouble();
            if (!Double.isFinite(number) || number < 0 || number > 1)
                throw new IllegalArgumentException("Color components must be between 0 and 1");
            switch (entry.getKey().toLowerCase(Locale.ROOT)) {
                case "hue" -> hsv[0] = (float) number;
                case "saturation" -> hsv[1] = (float) number;
                case "brightness" -> hsv[2] = (float) number;
                case "opacity" -> alpha = number;
                default -> throw new IllegalArgumentException("Unknown color component " + entry.getKey());
            }
        }
        return (int) Math.round(alpha * 255) << 24 | Color.HSBtoRGB(hsv[0], hsv[1], hsv[2]) & 0xFFFFFF;
    }
}
