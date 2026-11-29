package dev.renderhud.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;

import java.util.Objects;

/** Small strict JSON boundary used only by the pure core state codecs. */
final class HudJson {
    static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .setStrictness(Strictness.STRICT)
            .create();

    private HudJson() {
    }

    static JsonObject object(String serialized, String name) {
        if (serialized == null || serialized.isBlank()) {
            throw new IllegalArgumentException(name + " JSON must not be blank");
        }
        try {
            JsonElement parsed = JsonParser.parseString(serialized);
            if (!parsed.isJsonObject()) throw new IllegalArgumentException(name + " JSON must be an object");
            return parsed.getAsJsonObject();
        } catch (JsonParseException | IllegalStateException invalid) {
            throw new IllegalArgumentException("Invalid " + name + " JSON", invalid);
        }
    }

    static int version(JsonObject object) {
        return integer(object, "version", 0);
    }

    static boolean bool(JsonObject object, String name, boolean fallback) {
        JsonPrimitive primitive = primitive(object, name);
        if (primitive == null) return fallback;
        if (!primitive.isBoolean()) throw invalid(name, "boolean");
        return primitive.getAsBoolean();
    }

    static int integer(JsonObject object, String name, int fallback) {
        JsonPrimitive primitive = primitive(object, name);
        if (primitive == null) return fallback;
        if (!primitive.isNumber()) throw invalid(name, "integer");
        try {
            double value = primitive.getAsDouble();
            if (!Double.isFinite(value) || value != Math.rint(value)
                    || value < Integer.MIN_VALUE || value > Integer.MAX_VALUE) {
                throw invalid(name, "integer");
            }
            return (int) value;
        } catch (NumberFormatException invalid) {
            throw new IllegalArgumentException(name + " must be an integer", invalid);
        }
    }

    static float floating(JsonObject object, String name, float fallback) {
        JsonPrimitive primitive = primitive(object, name);
        if (primitive == null) return fallback;
        if (!primitive.isNumber()) throw invalid(name, "number");
        double value = primitive.getAsDouble();
        if (!Double.isFinite(value) || !Float.isFinite((float) value)) {
            throw invalid(name, "finite number");
        }
        return (float) value;
    }

    static double decimal(JsonObject object, String name, double fallback) {
        JsonPrimitive primitive = primitive(object, name);
        if (primitive == null) return fallback;
        if (!primitive.isNumber()) throw invalid(name, "number");
        double value = primitive.getAsDouble();
        if (!Double.isFinite(value)) throw invalid(name, "finite number");
        return value;
    }

    static String text(JsonObject object, String name, String fallback) {
        JsonPrimitive primitive = primitive(object, name);
        if (primitive == null) return fallback;
        if (!primitive.isString()) throw invalid(name, "string");
        return primitive.getAsString();
    }

    static JsonObject childObject(JsonObject object, String name) {
        JsonElement value = object.get(name);
        if (value == null) return null;
        if (!value.isJsonObject()) throw invalid(name, "object");
        return value.getAsJsonObject();
    }

    static JsonObject offsetJson(HudWidgetPlacement placement) {
        JsonObject object = new JsonObject();
        object.addProperty("x", placement.x());
        object.addProperty("y", placement.y());
        object.addProperty("anchor", placement.anchor().id());
        object.addProperty("scale", placement.scale());
        return object;
    }

    static HudWidgetPlacement placement(JsonObject object, HudWidgetPlacement fallback) {
        Objects.requireNonNull(fallback, "fallback");
        if (object == null) return fallback;
        float x = floating(object, "x", fallback.x());
        float y = floating(object, "y", fallback.y());
        float scale = floating(object, "scale", fallback.scale());
        if (scale < 0.25f || scale > 5.0f) {
            throw new IllegalArgumentException("scale must be between 0.25 and 5.0");
        }
        String anchorId = text(object, "anchor", fallback.anchor().id());
        HudAnchor anchor = HudAnchor.fromId(anchorId);
        if (anchor == null) throw new IllegalArgumentException("Unknown anchor: " + anchorId);
        return new HudWidgetPlacement(x, y, anchor, scale);
    }

    static JsonObject settingsObject(JsonObject root) {
        JsonObject settings = childObject(root, "settings");
        return settings == null ? root : settings;
    }

    private static JsonPrimitive primitive(JsonObject object, String name) {
        JsonElement value = object.get(name);
        if (value == null) return null;
        if (!value.isJsonPrimitive()) throw invalid(name, "primitive");
        return value.getAsJsonPrimitive();
    }

    private static IllegalArgumentException invalid(String name, String type) {
        return new IllegalArgumentException(name + " must be a " + type);
    }
}
