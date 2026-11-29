package dev.renderhud.modules.crosshair;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/** Migrates the legacy Lunar crosshair option object without dropping unknown fields. */
public final class CrosshairLegacyMigrationAdapter {
    private CrosshairLegacyMigrationAdapter() { }

    public static JsonObject migrate(JsonObject input) {
        JsonObject output = input.deepCopy();
        if (!output.has("options")) return output;
        JsonObject options = output.remove("options").getAsJsonObject();
        String custom = primitiveString(output.remove("custom_crosshair"));
        String colorMode = primitiveString(options.remove("crosshairColor"));
        if (colorMode == null) colorMode = "crosshairColorVanilla";
        options.addProperty("colorVanilla", "crosshairColorVanilla".equals(colorMode));
        Double size = number(options.remove("crosshairSize"));
        if (size != null) { options.addProperty("crosshairWidth", size.intValue()); options.addProperty("crosshairHeight", size.intValue()); }
        Double thickness = number(options.remove("crosshairThickness"));
        if (thickness != null) options.addProperty("dotSize", thickness.intValue() * 3);
        JsonElement friendly = options.get("friendlyColor"), enemy = options.get("enemyColor");
        if ("crosshairColorDynamic".equals(colorMode)) {
            if (friendly != null) output.add("friendly", module(options, friendly, custom));
            if (enemy != null) output.add("enemy", module(options, enemy, custom));
        }
        output.add("normal", module(options, options.get("color"), custom));
        return output;
    }

    private static JsonObject module(JsonObject source, JsonElement color, String custom) {
        JsonObject options = source.deepCopy();
        if (color != null) options.add("color", color.deepCopy());
        JsonObject module = new JsonObject(); module.addProperty("enabled", true); module.add("options", options);
        if (custom != null) module.addProperty("customCrosshair", custom);
        return module;
    }

    private static String primitiveString(JsonElement value) {
        return value instanceof JsonPrimitive p ? p.getAsString() : null;
    }
    private static Double number(JsonElement value) {
        if (!(value instanceof JsonPrimitive p)) return null;
        try { return p.isString() ? Double.parseDouble(p.getAsString()) : p.getAsDouble(); }
        catch (RuntimeException ignored) { return null; }
    }
}
