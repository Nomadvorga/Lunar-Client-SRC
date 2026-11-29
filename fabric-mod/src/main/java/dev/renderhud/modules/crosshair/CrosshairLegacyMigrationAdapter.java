package dev.renderhud.modules.crosshair;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * Lunar's migration of the pre-children crosshair object: the flat {@code options} become one
 * {@code CROSSHAIR_*} child per colour, without dropping unknown fields.
 */
public final class CrosshairLegacyMigrationAdapter {
    private CrosshairLegacyMigrationAdapter() { }

    public static JsonObject migrate(JsonObject input) {
        JsonObject output = input.deepCopy();
        if (!output.has("options")) return output;
        JsonObject options = output.remove("options").getAsJsonObject();
        String custom = output.has("custom_crosshair") ? output.remove("custom_crosshair").getAsString() : null;
        String colorMode = options.has("crosshairColor") ? options.remove("crosshairColor").getAsString()
                : "crosshairColorVanilla";
        options.addProperty("crosshairColorVanilla", "crosshairColorVanilla".equals(colorMode));
        Double size = number(options, "crosshairSize");
        if (size != null) {
            options.addProperty("crosshairWidth", size.intValue());
            options.addProperty("crosshairHeight", size.intValue());
        }
        Double thickness = number(options, "crosshairThickness");
        if (thickness != null) options.addProperty("dotSize", thickness.intValue() * 3);
        JsonObject friendly = removeObject(options, "friendlyColor");
        JsonObject enemy = removeObject(options, "enemyColor");
        if ("crosshairColorDynamic".equals(colorMode)) {
            if (friendly != null) output.add(CrosshairSettings.Type.FRIENDLY.id, child(withColor(options, friendly), custom));
            if (enemy != null) output.add(CrosshairSettings.Type.ENEMY.id, child(withColor(options, enemy), custom));
        }
        output.add(CrosshairSettings.Type.NORMAL.id, child(options.deepCopy(), custom));
        return output;
    }

    private static JsonObject withColor(JsonObject options, JsonObject color) {
        JsonObject copy = options.deepCopy();
        copy.remove("color");
        copy.add("color", color);
        return copy;
    }

    private static JsonObject child(JsonObject options, String custom) {
        JsonObject child = new JsonObject();
        child.addProperty("enabled", true);
        child.add("options", options);
        if (custom != null) child.addProperty("customCrosshair", custom);
        return child;
    }

    private static JsonObject removeObject(JsonObject source, String key) {
        return source.get(key) instanceof JsonObject ? source.remove(key).getAsJsonObject() : null;
    }

    private static Double number(JsonObject source, String key) {
        if (!source.has(key)) return null;
        JsonElement value = source.remove(key);
        if (!(value instanceof JsonPrimitive primitive)) return null;
        return primitive.isString() ? Double.parseDouble(primitive.getAsString()) : primitive.getAsDouble();
    }
}
