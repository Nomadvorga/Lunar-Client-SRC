package dev.lunarmodules.core;

import java.util.LinkedHashMap;
import java.util.Map;

/** Original position persistence is distinct from exported properties and constructor reset. */
public final class HudPositionState {
    private final float initialX, initialY;
    private final Anchor initialAnchor;

    public HudPositionState(HudSettings settings) {
        initialX = settings.x;
        initialY = settings.y;
        initialAnchor = settings.anchor;
    }
    public void resetOffsets(HudSettings settings) { settings.x = initialX; settings.y = initialY; }
    public void load(HudSettings settings, Map<String, ?> values) {
        Anchor found = values.get("position") instanceof String id ? Anchor.fromId(id) : null;
        settings.anchor = found == null ? initialAnchor : found;
        settings.x = values.get("x") instanceof Number value ? value.floatValue() : 0.0f;
        settings.y = values.get("y") instanceof Number value ? value.floatValue() : 0.0f;
    }
    public Map<String, Object> save(HudSettings settings) {
        Map<String, Object> values = new LinkedHashMap<>();
        if (settings.x != 0.0f) values.put("x", settings.x);
        if (settings.y != 0.0f) values.put("y", settings.y);
        if (settings.x != 0.0f || settings.y != 0.0f || settings.anchor != initialAnchor) {
            values.put("position", settings.anchor.id());
        }
        return values;
    }
    public Map<String, Object> properties(HudSettings settings) {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put("x", settings.x * 2.0f);
        values.put("y", settings.y * 2.0f);
        values.put("scale", settings.scale);
        values.put("position", settings.anchor.id());
        return values;
    }
}
