package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;

/** Original WebOSR model element payload and its native drag/rotation/zoom state. */
final class WebModelElement {
    private JsonObject payload;
    double panX, panY;
    float horizontal, vertical, zoomOffset;
    int button = -1;
    double startX, startY, initialX, initialY;
    long lastFrame;
    boolean ready;

    WebModelElement(JsonObject payload) { this.payload = payload.deepCopy(); }
    String id() { return text("id", ""); }
    String type() { return text("type", ""); }
    JsonObject payload() { return payload.deepCopy(); }
    void update(JsonObject next) {
        for (var field : next.entrySet()) {
            if (field.getKey().equals("position") && field.getValue().isJsonObject()
                    && payload.has("position") && payload.get("position").isJsonObject()) {
                for (var dimension : field.getValue().getAsJsonObject().entrySet())
                    payload.getAsJsonObject("position").add(dimension.getKey(), dimension.getValue().deepCopy());
            } else payload.add(field.getKey(), field.getValue().deepCopy());
        }
        lastFrame = 0;
    }
    int width() { return dimension("width"); }
    int height() { return dimension("height"); }
    private int dimension(String name) {
        if (!payload.has("position") || !payload.get("position").isJsonObject()) return 0;
        var value = payload.getAsJsonObject("position").get(name);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) return 0;
        double size = value.getAsDouble();
        return Double.isFinite(size) && size > 0 ? Math.min(2048, (int) Math.ceil(size)) : 0;
    }
    float zoom() { return Math.max(.05f, Math.min(8, number("zoom", 1) + zoomOffset)); }
    boolean flag(String name) { return payload.has(name) && payload.get(name).isJsonPrimitive()
            && payload.getAsJsonPrimitive(name).isBoolean() && payload.get(name).getAsBoolean(); }
    String text(String name, String fallback) { return payload.has(name) && payload.get(name).isJsonPrimitive() ? payload.get(name).getAsString() : fallback; }
    float number(String name, float fallback) {
        if (!payload.has(name) || !payload.get(name).isJsonPrimitive() || !payload.getAsJsonPrimitive(name).isNumber()) return fallback;
        float value = payload.get(name).getAsFloat(); return Float.isFinite(value) ? value : fallback;
    }

    void press(int button, double x, double y) {
        if (button == 2) { panX = panY = horizontal = vertical = zoomOffset = 0; this.button = -1; return; }
        if (button == 1 && flag("canDragModel")) { this.button = button; initialX = panX; initialY = panY; }
        else if (button == 0 && (flag("canRotateHorizontal") || flag("canRotateVertical"))) {
            this.button = button; initialX = horizontal; initialY = vertical;
        } else return;
        startX = x; startY = y;
    }
    void move(double x, double y) {
        if (button == 1) { panX = initialX + x - startX; panY = initialY + y - startY; }
        else if (button == 0) {
            if (flag("canRotateHorizontal")) horizontal = (float) (initialX + x - startX);
            if (flag("canRotateVertical")) vertical = (float) (initialY + y - startY);
        }
    }
    void scroll(double delta) {
        if (flag("canManuallyZoom")) zoomOffset = Math.max(-number("zoom", 1) + .05f, Math.min(7, zoomOffset + (float) delta * .1f));
    }
}
