package dev.renderhud.cosmetics.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;

/** Shared strict shape checks; limits are adapter safeguards, not claimed original behavior. */
final class ModelJson {
    private ModelJson() {}
    static JsonObject object(JsonElement value, String context) {
        if (value == null || !value.isJsonObject()) throw new IllegalArgumentException(context + ": expected object");
        return value.getAsJsonObject();
    }
    static JsonArray array(JsonElement value, String context) {
        if (value == null || !value.isJsonArray()) throw new IllegalArgumentException(context + ": expected array");
        return value.getAsJsonArray();
    }
    static double number(JsonElement value, String context) {
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber())
            throw new IllegalArgumentException(context + ": expected number");
        double result = value.getAsDouble();
        if (!Double.isFinite(result)) throw new IllegalArgumentException(context + ": non-finite number");
        return result;
    }
    static Vec3 vector(JsonElement value, Vec3 fallback, String context) {
        if (value == null) return fallback;
        JsonArray array = array(value, context);
        if (array.size() < 3) throw new IllegalArgumentException(context + ": expected three components");
        return new Vec3(number(array.get(0),context), number(array.get(1),context), number(array.get(2),context));
    }
    static Boolean optionalBoolean(JsonObject value, String key) {
        if (!value.has(key)) return null;
        JsonElement element = value.get(key);
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isBoolean())
            throw new IllegalArgumentException(key + ": expected boolean");
        return element.getAsBoolean();
    }
    static String text(JsonObject value, String key, String fallback) {
        if (!value.has(key)) return fallback;
        JsonElement element = value.get(key);
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString())
            throw new IllegalArgumentException(key + ": expected string");
        return element.getAsString();
    }
    static Vec3 reflectedPivot(Vec3 value) { return new Vec3(-value.x(),value.y(),value.z()); }
    static Vec3 rotation(Vec3 degrees) {
        return new Vec3(Math.toRadians(-degrees.x()),Math.toRadians(-degrees.y()),Math.toRadians(degrees.z()));
    }
}
