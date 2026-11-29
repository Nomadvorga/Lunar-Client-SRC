package dev.renderhud.menu;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

final class BridgeJson {
    static final Gson GSON = new Gson();

    private BridgeJson() {}

    static JsonObject object(Object... pairs) {
        JsonObject result = new JsonObject();
        for (int i = 0; i < pairs.length; i += 2) result.add((String) pairs[i], json(pairs[i + 1]));
        return result;
    }

    static JsonArray array(Object... values) {
        JsonArray result = new JsonArray();
        for (Object value : values) result.add(json(value));
        return result;
    }

    static JsonElement json(Object value) {
        return value == null ? JsonNull.INSTANCE : value instanceof JsonElement element ? element : GSON.toJsonTree(value);
    }

    static String string(JsonArray args, int index) {
        if (index >= args.size() || !args.get(index).isJsonPrimitive()
                || !args.get(index).getAsJsonPrimitive().isString()) throw invalid("Expected string argument " + index);
        String value = args.get(index).getAsString();
        if (value.length() > 32768) throw invalid("Argument too long");
        return value;
    }

    static boolean bool(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) throw invalid("Expected boolean");
        return value.getAsBoolean();
    }

    static double number(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) throw invalid("Expected number");
        double number = value.getAsDouble();
        if (!Double.isFinite(number)) throw invalid("Expected finite number");
        return number;
    }

    static void arity(JsonArray args, int expected) {
        if (args.size() != expected) throw invalid("Expected " + expected + " arguments");
    }

    static JsonElement parse(String encoded) {
        try {
            return JsonParser.parseString(encoded);
        } catch (JsonParseException invalidJson) {
            throw invalid("Expected JSON-encoded value");
        }
    }

    static IllegalArgumentException invalid(String message) {
        return new IllegalArgumentException(message);
    }
}
