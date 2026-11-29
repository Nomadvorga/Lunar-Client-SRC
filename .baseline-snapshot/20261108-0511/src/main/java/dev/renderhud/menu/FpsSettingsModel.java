package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;

import java.util.List;
import java.util.Locale;

import static dev.renderhud.menu.BridgeJson.*;

/** Original option model, limited to fields implemented by the installed FPS painter. */
final class FpsSettingsModel {
    static final List<String> IDS = List.of("enabled", "x", "y", "scale", "background", "staticBackgroundWidth",
            "staticBackgroundHeight", "backgroundWidth", "backgroundHeight", "brackets", "textShadow",
            "reverseOrder", "textColor", "bracketColor", "backgroundColor", "border", "borderThickness", "borderColor");

    private FpsSettingsModel() {}

    static HudSettings copy(HudSettings settings) {
        HudSettings copy = GSON.fromJson(GSON.toJsonTree(settings), HudSettings.class);
        copy.normalize();
        return copy;
    }

    static JsonArray categories(HudSettings settings) {
        JsonArray general = new JsonArray();
        JsonArray colors = new JsonArray();
        for (String id : IDS) (id.endsWith("Color") ? colors : general).add(option(settings, id));
        return array(category("general", "FPS HUD", general), category("color", "Colors", colors));
    }

    static JsonObject category(String id, String name, JsonArray children) {
        return object("id", id, "name", name, "type", "category", "value", "null", "default", "null",
                "isDefault", true, "isHidden", false, "children", children, "badges", array());
    }

    static JsonObject option(HudSettings settings, String id) {
        if (!IDS.contains(id)) throw invalid("Unknown FPS setting");
        JsonElement value = GSON.toJsonTree(settings).getAsJsonObject().get(id);
        JsonElement defaults = GSON.toJsonTree(new HudSettings()).getAsJsonObject().get(id);
        String name = switch (id) {
            case "enabled" -> "FPS HUD enabled";
            case "x" -> "X (GUI pixels)";
            case "y" -> "Y (GUI pixels)";
            case "scale" -> "HUD scale";
            case "brackets" -> "Brackets (when background is off)";
            case "reverseOrder" -> "Reverse text order";
            default -> Character.toUpperCase(id.charAt(0)) + id.substring(1).replaceAll("([A-Z])", " $1").toLowerCase(Locale.ROOT);
        };
        String type = id.endsWith("Color") ? "color_picker" : value.getAsJsonPrimitive().isBoolean() ? "toggle" : "slider";
        JsonObject result = object("id", id, "name", name, "type", type, "value", value, "default", defaults,
                "isDefault", value.equals(defaults), "isHidden", false, "children", array(), "badges", array());
        if (id.equals("scale")) {
            // dh shows action badges in FULL layout, selected by the original description field.
            result.addProperty("description", "Scale the installed FPS HUD, or open its position editor.");
            result.add("actionButton", object("text", "Open HUD editor"));
        }
        if (type.equals("slider")) {
            double min = 0, max = 4096, step = 1;
            switch (id) {
                case "scale" -> { min = 0.25; max = 5; step = 0.05; }
                case "backgroundWidth" -> { min = 50; max = 62; }
                case "backgroundHeight" -> { min = 10; max = 22; }
                case "borderThickness" -> { min = 0.5; max = 3; step = 0.5; }
                default -> { }
            }
            result.addProperty("min", min);
            result.addProperty("max", max);
            result.addProperty("roundTo", step);
        } else if (type.equals("color_picker")) {
            int argb = value.getAsInt();
            double[] hsv = hsv(argb);
            result.addProperty("value", String.format(Locale.ROOT, "#%08x", Integer.rotateLeft(argb, 8)));
            result.addProperty("hex", String.format(Locale.ROOT, "%08x", argb));
            result.addProperty("hue", hsv[0]);
            result.addProperty("saturation", hsv[1]);
            result.addProperty("brightness", hsv[2]);
            result.addProperty("alpha", (argb >>> 24) / 255.0);
            // Original Ny always reads these models. Chroma is explicitly unavailable locally.
            result.add("chroma", object("chroma", object("value", false), "chromaSpeed", object("value", 40, "min", 1, "max", 100),
                    "chromaType", object("value", "STATIC", "choices", array(object("id", "STATIC", "name", "Static color")))));
        }
        return result;
    }

    static HudSettings update(HudSettings current, String id, String encoded, boolean reset) {
        if (!IDS.contains(id)) throw invalid("Unknown FPS setting");
        JsonObject target = GSON.toJsonTree(copy(current)).getAsJsonObject();
        JsonElement old = target.get(id);
        JsonElement value = reset ? GSON.toJsonTree(new HudSettings()).getAsJsonObject().get(id) : parse(encoded);
        if (id.endsWith("Color") && !reset) value = json(color(old.getAsInt(), value));
        else if (old.getAsJsonPrimitive().isBoolean()) bool(value);
        else {
            double numeric = number(value);
            if (!id.equals("scale") && !id.equals("borderThickness")
                    && (numeric != Math.rint(numeric) || numeric < Integer.MIN_VALUE || numeric > Integer.MAX_VALUE)) {
                throw invalid("Expected 32-bit integer");
            }
        }
        target.add(id, value);
        return copy(GSON.fromJson(target, HudSettings.class));
    }

    private static int color(int current, JsonElement patch) {
        if (!patch.isJsonObject()) throw invalid("Expected color JSON object");
        JsonObject update = patch.getAsJsonObject();
        for (String key : update.keySet()) {
            if (!List.of("hex", "hue", "saturation", "brightness", "opacity", "chroma").contains(key)) throw invalid("Unknown color field");
        }
        if (update.has("chroma")) {
            JsonObject chroma = update.getAsJsonObject("chroma");
            for (var entry : chroma.entrySet()) {
                boolean supported = switch (entry.getKey()) {
                    case "chroma" -> !bool(entry.getValue());
                    case "chromaSpeed" -> number(entry.getValue()) == 40;
                    case "chromaType" -> entry.getValue().isJsonPrimitive()
                            && entry.getValue().getAsJsonPrimitive().isString() && entry.getValue().getAsString().equals("STATIC");
                    default -> false;
                };
                if (!supported) throw new UnsupportedOperationException("Animated chroma is unavailable");
            }
        }
        if (update.has("hex")) {
            String hex = update.get("hex").getAsString().replaceFirst("^#", "");
            if (!hex.matches("[a-fA-F0-9]{6}([a-fA-F0-9]{2})?")) throw invalid("Expected RRGGBB or AARRGGBB");
            current = (int) Long.parseLong(hex.length() == 6 ? "ff" + hex : hex, 16);
        }
        double[] hsv = hsv(current);
        double hue = component(update, "hue", hsv[0]);
        double saturation = component(update, "saturation", hsv[1]);
        double brightness = component(update, "brightness", hsv[2]);
        double alpha = component(update, "opacity", (current >>> 24) / 255.0);
        double h = (hue % 1) * 6, c = brightness * saturation, x = c * (1 - Math.abs(h % 2 - 1)), m = brightness - c;
        double[] rgb = switch ((int) h) {
            case 0 -> new double[]{c, x, 0}; case 1 -> new double[]{x, c, 0}; case 2 -> new double[]{0, c, x};
            case 3 -> new double[]{0, x, c}; case 4 -> new double[]{x, 0, c}; default -> new double[]{c, 0, x};
        };
        return ((int) Math.round(alpha * 255) << 24) | ((int) Math.round((rgb[0] + m) * 255) << 16)
                | ((int) Math.round((rgb[1] + m) * 255) << 8) | (int) Math.round((rgb[2] + m) * 255);
    }

    private static double component(JsonObject update, String key, double fallback) {
        double value = update.has(key) ? number(update.get(key)) : fallback;
        if (value < 0 || value > 1) throw invalid("Color components must be between 0 and 1");
        return value;
    }

    private static double[] hsv(int argb) {
        double r = ((argb >>> 16) & 255) / 255.0, g = ((argb >>> 8) & 255) / 255.0, b = (argb & 255) / 255.0;
        double max = Math.max(r, Math.max(g, b)), min = Math.min(r, Math.min(g, b)), delta = max - min;
        double hue = delta == 0 ? 0 : max == r ? ((g - b) / delta) / 6 : max == g ? ((b - r) / delta + 2) / 6 : ((r - g) / delta + 4) / 6;
        return new double[]{hue < 0 ? hue + 1 : hue, max == 0 ? 0 : delta / max, max};
    }
}
