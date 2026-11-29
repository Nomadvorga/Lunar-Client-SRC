package dev.renderhud.client;

import dev.renderhud.modules.zoom.ZoomSettings;

/** Render-local port of Lunar's Zoom module state machine; it never writes Minecraft world state. */
final class ZoomRuntime {
    /** Lunar's keybind manager reports releases within this window as taps. */
    static final long TAP_MILLIS = 200L;

    interface Host {
        boolean smoothCamera();

        void setSmoothCamera(boolean enabled);

        void scheduleTerrainUpdate();
    }

    private final Host host;
    private ZoomSettings settings = new ZoomSettings();
    private boolean active;
    private boolean applied;
    private boolean savedSmoothCamera;
    private boolean settled;
    private float scrollFactor = 1.0f;
    // Lunar leaves both at 0.0f until the first tick; starting at 1.0f avoids a zero FOV frame.
    private float current = 1.0f;
    private float previous = 1.0f;
    private boolean keyDown;
    private long pressedAt;

    ZoomRuntime(Host host) {
        this.host = host;
    }

    void updateSettings(ZoomSettings next) {
        settings = next.copy();
        settings.normalize();
        if (!settings.enabled) reset();
    }

    ZoomSettings settings() { return settings.copy(); }
    boolean active() { return active; }
    boolean applied() { return applied; }
    float scrollFactor() { return scrollFactor; }

    private void reset() {
        if (applied) {
            applied = false;
            host.setSmoothCamera(savedSmoothCamera);
            host.scheduleTerrainUpdate();
        }
        active = false;
        keyDown = false;
        scrollFactor = 1.0f;
        current = 1.0f;
        previous = 1.0f;
    }

    void key(boolean down, long nowMillis) {
        if (!settings.enabled || down == keyDown) return;
        keyDown = down;
        if (down) {
            pressedAt = nowMillis;
            if (!active) active = true;
            else pressedAt = 0L;
            return;
        }
        boolean tap = nowMillis - pressedAt <= TAP_MILLIS;
        if (settings.toggleKeyZoom && tap) return;
        active = false;
    }

    void tick() {
        if (!settings.enabled || !settings.smoothZoom) return;
        float target = applied ? (float) (1.0 / divisor()) : 1.0f;
        previous = current;
        current += (target - current) * 0.75f;
    }

    void screenOpened() {
        if (settings.enabled) active = false;
    }

    void screenChanged() {
        if (settings.enabled && applied && !active) current = 1.0f;
    }

    /** Returns true when the scroll was consumed and must not reach the hotbar. */
    boolean scroll(double amount, boolean screenOpen) {
        if (!settings.enabled || !applied || !settings.variableZoom || screenOpen || !Double.isFinite(amount)) return false;
        float step = (amount < 0.0 ? -1.0f : 1.0f) * settings.zoomScrollSpeed;
        scrollFactor = (float) Math.max(1.4 / settings.zoomDivisor, Math.min(scrollFactor + step * 0.5, 10.0));
        host.scheduleTerrainUpdate();
        return true;
    }

    float fov(float original, float tickDelta, boolean screenOpen) {
        if (!settings.enabled || screenOpen) return original;
        if (active) {
            if (!applied) {
                applied = true;
                settled = false;
                savedSmoothCamera = host.smoothCamera();
                host.scheduleTerrainUpdate();
            }
            if (settings.smoothCamera) host.setSmoothCamera(true);
            return settings.smoothZoom ? original * lerp(previous, current, tickDelta) : original / divisor();
        }
        if (applied) {
            applied = false;
            host.setSmoothCamera(savedSmoothCamera);
            host.scheduleTerrainUpdate();
            scrollFactor = 1.0f;
        }
        if (!settings.smoothZoom) return original;
        if (current != 1.0f) {
            host.scheduleTerrainUpdate();
            return original * lerp(previous, current, tickDelta);
        }
        if (!settled) {
            host.scheduleTerrainUpdate();
            settled = true;
        }
        return original;
    }

    double sensitivity() {
        return settings.enabled && applied ? settings.cameraSensitivity : 1.0;
    }

    private float divisor() {
        return settings.zoomDivisor * (settings.variableZoom ? scrollFactor : 1.0f);
    }

    private static float lerp(float from, float to, float delta) {
        return delta >= 1.0f ? to : delta <= 0.0f ? from : from + (to - from) * delta;
    }
}
