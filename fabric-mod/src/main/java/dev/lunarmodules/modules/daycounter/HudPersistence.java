package dev.lunarmodules.modules.daycounter;

import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Local current-schema option codec, derived from C_04338 and C_02712/C_02748. */
final class HudPersistence {
    private HudPersistence() {}
    static Map<String, Object> save(HudSettings h, HudSize size) {
        Map<String, Object> o = new LinkedHashMap<>();
        delta(o, "scale", h.scale, 1f); delta(o, "background", h.background, true);
        delta(o, "brackets", h.brackets, true); delta(o, "staticBackgroundWidth", h.staticBackgroundWidth, true);
        delta(o, "staticBackgroundHeight", h.staticBackgroundHeight, true);
        delta(o, "backgroundWidth", h.backgroundWidth, size.width());
        delta(o, "backgroundHeight", h.backgroundHeight, size.height());
        delta(o, "border", h.border, false); delta(o, "textShadow", h.textShadow, true);
        color(o, "textColor", h.textColor, -1, h.textColorEffect);
        color(o, "bracketColor", h.bracketColor, -1, h.bracketColorEffect);
        color(o, "backgroundColor", h.backgroundColor, 1862270976, h.backgroundColorEffect);
        color(o, "borderColor", h.borderColor, -1627389952, h.borderColorEffect);
        delta(o, "borderThickness", h.borderThickness, 0.5f);
        return o;
    }
    static void load(HudSettings h, HudSize size, Map<String, Object> o) {
        h.scale = number(o, "scale", 1f, h.scale, 0.25f, 5f);
        h.background = bool(o, "background", true); h.brackets = bool(o, "brackets", true);
        h.staticBackgroundWidth = bool(o, "staticBackgroundWidth", true);
        h.staticBackgroundHeight = bool(o, "staticBackgroundHeight", true);
        int width = integer(o, "backgroundWidth", size.width(), h.backgroundWidth, size.minWidth(), size.maxWidth());
        int height = integer(o, "backgroundHeight", size.height(), h.backgroundHeight, size.minHeight(), size.maxHeight());
        // C_04338's option listeners publish both dimensions only when an option changes.
        if (width != h.backgroundWidth || height != h.backgroundHeight) h.setBackgroundSize(width, height);
        h.border = bool(o, "border", false); h.textShadow = bool(o, "textShadow", true);
        h.textColor = color(o, "textColor", -1); h.bracketColor = color(o, "bracketColor", -1);
        h.backgroundColor = color(o, "backgroundColor", 1862270976);
        h.borderColor = color(o, "borderColor", -1627389952);
        h.textColorEffect = null; h.bracketColorEffect = null;
        h.backgroundColorEffect = null; h.borderColorEffect = null;
        h.borderThickness = number(o, "borderThickness", 0.5f, h.borderThickness, 0.5f, 3f);
    }
    static void currentSchema(Map<String, Object> root) {
        if (!(root.get("version") instanceof Number n) || n.intValue() != 26)
            throw new UnsupportedOperationException("Normalize historical config through C_02788 before loading schema 26");
    }
    static void delta(Map<String, Object> o, String key, Object value, Object defaultValue) {
        if (!Objects.equals(value, defaultValue)) o.put(key, value);
    }
    static boolean bool(Map<String, Object> o, String key, boolean fallback) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Boolean b) return b;
        throw new IllegalArgumentException("Expected boolean: " + key);
    }
    // C_02712.load preserves the current option when C_02697's range codec rejects it.
    private static float number(Map<String, Object> o, String key, float fallback, float current, float min, float max) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Number n && Float.isFinite(n.floatValue()) && n.floatValue() >= min && n.floatValue() <= max)
            return n.floatValue();
        return current;
    }
    private static int integer(Map<String, Object> o, String key, int fallback, int current, int min, int max) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Number n && n.intValue() >= min && n.intValue() <= max) return n.intValue();
        return current;
    }
    private static void color(Map<String, Object> o, String key, int value, int fallback, HudColor effect) {
        if (effect != null) throw new UnsupportedOperationException("Animated color config requires the host codec: " + key);
        if (value != fallback) o.put(key, Map.of("value", value));
    }
    private static int color(Map<String, Object> o, String key, int fallback) {
        Object value = o.get(key);
        if (value == null) return fallback;
        if (value instanceof Number n) return n.intValue();
        Map<String, Object> c = object(value);
        if (c.containsKey("chroma") || c.containsKey("chromaSpeed") || c.containsKey("chromaType"))
            throw new UnsupportedOperationException("Chroma config requires the host codec: " + key);
        if (c.get("value") instanceof Number n) return n.intValue();
        throw new IllegalArgumentException("Invalid HUD color: " + key);
    }
    @SuppressWarnings("unchecked")
    static Map<String, Object> object(Object value) {
        if (value == null) return Map.of();
        if (value instanceof Map<?, ?>) return (Map<String, Object>)value;
        throw new IllegalArgumentException("Expected config object");
    }
}
