package dev.renderhud.client;

import dev.renderhud.modules.zoom.ZoomSettings;
import net.minecraft.client.option.KeyBinding;

/** Render-local Zoom runtime; it never writes Minecraft world state. */
final class ZoomRuntime {
    private ZoomSettings settings = new ZoomSettings();
    private boolean active;
    private boolean toggleState;
    private float depth = 1.0f;
    private float previousDepth = 1.0f;

    void updateSettings(ZoomSettings next) {
        settings = next.copy();
        settings.normalize();
        if (!settings.enabled) {
            active = false;
            toggleState = false;
        }
    }

    ZoomSettings settings() { return settings.copy(); }
    boolean active() { return active; }

    void tick(KeyBinding key) {
        if (!settings.enabled) {
            active = false;
            return;
        }
        if (settings.toggleKeyZoom) {
            while (key.wasPressed()) toggleState = !toggleState;
            active = toggleState;
        } else {
            active = key.isPressed();
        }
        previousDepth = depth;
        float target = active ? depth : 1.0f;
        depth += (target - depth) * (settings.smoothZoom ? 0.35f : 1.0f);
        if (!active && Math.abs(depth - 1.0f) < 0.001f) depth = 1.0f;
    }

    void scroll(double amount) {
        if (!settings.enabled || !active || !settings.variableZoom || !Double.isFinite(amount)) return;
        previousDepth = depth;
        depth = Math.clamp(depth + (float) amount * settings.zoomScrollSpeed * 0.5f, 1.4f / settings.zoomDivisor, 10.0f);
    }

    double fov(double original) {
        if (!active && depth == 1.0f) return original;
        float transition = settings.smoothZoom ? depth : (active ? 1.0f : depth);
        float divisor = settings.zoomDivisor * (settings.variableZoom ? transition : 1.0f);
        return original / Math.max(1.0f, divisor);
    }
}
