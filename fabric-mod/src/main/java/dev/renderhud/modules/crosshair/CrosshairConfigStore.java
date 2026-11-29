package dev.renderhud.modules.crosshair;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/** Atomic client-local persistence for the recovered crosshair option set. */
public final class CrosshairConfigStore {
    private final Path path;

    public CrosshairConfigStore(Path path) {
        this.path = path.toAbsolutePath().normalize();
    }

    public synchronized CrosshairSettings load() throws IOException {
        try {
            return decode(Files.readString(path, StandardCharsets.UTF_8));
        } catch (java.nio.file.NoSuchFileException missing) {
            CrosshairSettings defaults = new CrosshairSettings();
            save(defaults);
            return defaults;
        } catch (RuntimeException invalid) {
            Path backup = path.resolveSibling(path.getFileName() + ".invalid-" + UUID.randomUUID() + ".json");
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            CrosshairSettings defaults = new CrosshairSettings();
            save(defaults);
            return defaults;
        }
    }

    public synchronized void save(CrosshairSettings settings) throws IOException {
        settings = settings.copy();
        settings.normalize();
        Files.createDirectories(path.getParent());
        Path temporary = Files.createTempFile(path.getParent(), ".crosshair-", ".tmp");
        try {
            Files.writeString(temporary, encode(settings).toString() + "\n", StandardCharsets.UTF_8);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (java.nio.file.AtomicMoveNotSupportedException unsupported) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException | Error failure) {
            Files.deleteIfExists(temporary);
            throw failure;
        }
    }

    private static JsonObject encode(CrosshairSettings s) {
        JsonObject o = encodeOptions(s);
        o.addProperty("normalEnabled", s.normalEnabled);
        o.addProperty("showInF5", s.showInF5);
        if (s.friendly != null) o.add("friendly", encodeOptions(s.friendly));
        if (s.enemy != null) o.add("enemy", encodeOptions(s.enemy));
        return o;
    }

    private static JsonObject encodeOptions(CrosshairSettings s) {
        JsonObject o = new JsonObject();
        o.addProperty("enabled", s.enabled);
        o.addProperty("mode", s.mode.name());
        o.addProperty("thickness", s.thickness);
        o.addProperty("width", s.width);
        o.addProperty("height", s.height);
        o.addProperty("gap", s.gap);
        o.addProperty("dot", s.dot);
        o.addProperty("dotSize", s.dotSize);
        o.addProperty("outline", s.outline);
        o.addProperty("outlineColor", Integer.toUnsignedString(s.outlineColor));
        o.addProperty("outlineThickness", s.outlineThickness);
        o.addProperty("color", Integer.toUnsignedString(s.color));
        o.addProperty("colorVanilla", s.colorVanilla);
        o.addProperty("customScale", s.customScale);
        o.addProperty("scale", s.scale.name());
        o.addProperty("healthColorShift", s.healthColorShift);
        o.addProperty("healthShiftColor", Integer.toUnsignedString(s.healthShiftColor));
        o.addProperty("healthShiftThreshold", s.healthShiftThreshold);
        o.addProperty("dynamicBow", s.dynamicBow);
        o.addProperty("dynamicAttack", s.dynamicAttack);
        o.addProperty("visibleInSpectator", s.visibleInSpectator);
        o.addProperty("customCrosshair", CrosshairPresets.encode(s.customBitmap));
        return o;
    }

    private static CrosshairSettings decode(String json) {
        JsonElement parsed = JsonParser.parseString(json);
        if (!parsed.isJsonObject()) throw new IllegalArgumentException("Crosshair config must be an object");
        JsonObject o = parsed.getAsJsonObject();
        CrosshairSettings s = new CrosshairSettings();
        decodeOptions(o, s);
        s.normalEnabled = bool(o, "normalEnabled", s.normalEnabled);
        s.showInF5 = bool(o, "showInF5", s.showInF5);
        if (o.has("friendly") && o.get("friendly").isJsonObject()) decodeOptions(o.getAsJsonObject("friendly"), s.friendly);
        if (o.has("enemy") && o.get("enemy").isJsonObject()) decodeOptions(o.getAsJsonObject("enemy"), s.enemy);
        s.normalize();
        return s;
    }

    private static void decodeOptions(JsonObject o, CrosshairSettings s) {
        s.enabled = bool(o, "enabled", s.enabled);
        s.mode = enumValue(o, "mode", CrosshairSettings.Mode.class, s.mode);
        s.thickness = integer(o, "thickness", s.thickness);
        s.width = integer(o, "width", s.width);
        s.height = integer(o, "height", s.height);
        s.gap = integer(o, "gap", s.gap);
        s.dot = bool(o, "dot", s.dot);
        s.dotSize = integer(o, "dotSize", s.dotSize);
        s.outline = bool(o, "outline", s.outline);
        s.outlineColor = color(o, "outlineColor", s.outlineColor);
        s.outlineThickness = decimal(o, "outlineThickness", s.outlineThickness);
        s.color = color(o, "color", s.color);
        s.colorVanilla = bool(o, "colorVanilla", s.colorVanilla);
        s.customScale = bool(o, "customScale", s.customScale);
        s.scale = enumValue(o, "scale", CrosshairSettings.Scale.class, s.scale);
        s.healthColorShift = bool(o, "healthColorShift", s.healthColorShift);
        s.healthShiftColor = color(o, "healthShiftColor", s.healthShiftColor);
        s.healthShiftThreshold = integer(o, "healthShiftThreshold", s.healthShiftThreshold);
        s.dynamicBow = bool(o, "dynamicBow", s.dynamicBow);
        s.dynamicAttack = bool(o, "dynamicAttack", s.dynamicAttack);
        s.visibleInSpectator = bool(o, "visibleInSpectator", s.visibleInSpectator);
        boolean[] custom = CrosshairPresets.decode(string(o, "customCrosshair", ""));
        if (custom != null) System.arraycopy(custom, 0, s.customBitmap, 0, s.customBitmap.length);
        else {
            String bitmap = string(o, "customBitmap", "");
            if (!bitmap.isEmpty()) readBitmap(bitmap, s.customBitmap);
        }
    }

    private static void readBitmap(String encoded, boolean[] target) {
        for (int i = 0; i < target.length && i < encoded.length(); i++) target[i] = encoded.charAt(i) == '1';
    }

    private static boolean bool(JsonObject o, String key, boolean fallback) {
        return o.has(key) && o.get(key).isJsonPrimitive() && o.getAsJsonPrimitive(key).isBoolean()
                ? o.getAsJsonPrimitive(key).getAsBoolean() : fallback;
    }

    private static int integer(JsonObject o, String key, int fallback) {
        try { return o.has(key) ? o.get(key).getAsInt() : fallback; }
        catch (RuntimeException ignored) { return fallback; }
    }

    private static float decimal(JsonObject o, String key, float fallback) {
        try { return o.has(key) ? o.get(key).getAsFloat() : fallback; }
        catch (RuntimeException ignored) { return fallback; }
    }

    private static int color(JsonObject o, String key, int fallback) {
        try {
            if (!o.has(key)) return fallback;
            JsonPrimitive p = o.getAsJsonPrimitive(key);
            return p.isString() ? (int) Long.parseLong(p.getAsString()) : p.getAsInt();
        } catch (RuntimeException ignored) { return fallback; }
    }

    private static String string(JsonObject o, String key, String fallback) {
        try { return o.has(key) ? o.get(key).getAsString() : fallback; }
        catch (RuntimeException ignored) { return fallback; }
    }

    private static <T extends Enum<T>> T enumValue(JsonObject o, String key, Class<T> type, T fallback) {
        try { return o.has(key) ? Enum.valueOf(type, o.get(key).getAsString().toUpperCase(java.util.Locale.ROOT)) : fallback; }
        catch (RuntimeException ignored) { return fallback; }
    }
}
