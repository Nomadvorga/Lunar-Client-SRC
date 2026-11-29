package dev.renderhud.core;

import java.util.Objects;

/**
 * Minecraft-independent placement state for a future HUD adapter.
 *
 * <p>The x/y values are the recovered offsets consumed by {@link HudPlacement};
 * they are not screen coordinates and are intentionally not clamped.</p>
 */
public record HudWidgetPlacement(float x, float y, HudAnchor anchor, float scale) {
    public HudWidgetPlacement {
        finite(x, "x");
        finite(y, "y");
        Objects.requireNonNull(anchor, "anchor");
        finite(scale, "scale");
        if (scale <= 0.0f) throw new IllegalArgumentException("scale must be positive");
    }

    public static HudWidgetPlacement of(float x, float y, HudAnchor anchor) {
        return new HudWidgetPlacement(x, y, anchor, 1.0f);
    }

    public HudWidgetPlacement withOffset(float nextX, float nextY) {
        return new HudWidgetPlacement(nextX, nextY, anchor, scale);
    }

    public HudWidgetPlacement withScale(float nextScale) {
        return new HudWidgetPlacement(x, y, anchor, nextScale);
    }

    private static void finite(float value, String name) {
        if (!Float.isFinite(value)) throw new IllegalArgumentException(name + " must be finite");
    }
}
