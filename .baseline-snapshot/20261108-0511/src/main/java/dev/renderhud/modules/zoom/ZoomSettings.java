package dev.renderhud.modules.zoom;

/** Source-derived Zoom settings from ModZoom and its native client owner. */
public final class ZoomSettings {
    public static final float SCROLL_SPEED_MIN = 0.25f;
    public static final float SCROLL_SPEED_MAX = 5.0f;
    public static final int DIVISOR_MIN = 2;
    public static final int DIVISOR_MAX = 10;
    public static final float SENSITIVITY_MIN = 0.1f;
    public static final float SENSITIVITY_MAX = 2.0f;

    public boolean enabled = true;
    public boolean toggleKeyZoom = false;
    public boolean smoothCamera = true;
    public boolean smoothZoom = true;
    public boolean variableZoom = false;
    public float zoomScrollSpeed = 1.0f;
    public int zoomDivisor = 4;
    public float cameraSensitivity = 1.0f;

    public ZoomSettings copy() {
        ZoomSettings copy = new ZoomSettings();
        copy.enabled = enabled;
        copy.toggleKeyZoom = toggleKeyZoom;
        copy.smoothCamera = smoothCamera;
        copy.smoothZoom = smoothZoom;
        copy.variableZoom = variableZoom;
        copy.zoomScrollSpeed = zoomScrollSpeed;
        copy.zoomDivisor = zoomDivisor;
        copy.cameraSensitivity = cameraSensitivity;
        return copy;
    }

    public void normalize() {
        zoomScrollSpeed = finite(zoomScrollSpeed, 1.0f, SCROLL_SPEED_MIN, SCROLL_SPEED_MAX);
        zoomDivisor = Math.clamp(zoomDivisor, DIVISOR_MIN, DIVISOR_MAX);
        cameraSensitivity = finite(cameraSensitivity, 1.0f, SENSITIVITY_MIN, SENSITIVITY_MAX);
    }

    private static float finite(float value, float fallback, float min, float max) {
        return Float.isFinite(value) ? Math.clamp(value, min, max) : fallback;
    }
}
