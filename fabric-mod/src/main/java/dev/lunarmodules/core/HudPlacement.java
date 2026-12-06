package dev.lunarmodules.core;

import java.util.Objects;

/** Recovered C_04309 anchor math, retaining double viewport and float offset operations. */
public record HudPlacement(float x, float y, float scale, float width, float height) {
    public static HudPlacement calculate(Anchor anchor, double viewportWidth, double viewportHeight,
                                         float width, float height, float offsetX, float offsetY, float scale) {
        Objects.requireNonNull(anchor);
        if (!(scale > 0) || !Float.isFinite(scale)) throw new IllegalArgumentException("scale must be positive and finite");
        double viewWidth = viewportWidth / scale;
        double viewHeight = viewportHeight / scale;
        float baseX = switch (anchor) {
            case TOP_LEFT, MIDDLE_LEFT, BOTTOM_LEFT -> 2.0f;
            case TOP_CENTER, MIDDLE_CENTER -> (float) (viewWidth / 2.0) - width / 2.0f;
            case BOTTOM_CENTER_L -> (float) (viewWidth / 2.0) - width + 30.0f;
            case BOTTOM_CENTER_R -> (float) (viewWidth / 2.0) - 30.0f;
            case TOP_RIGHT, MIDDLE_RIGHT, BOTTOM_RIGHT -> (float) (viewWidth - width - 2.0);
        };
        float baseY = switch (anchor) {
            case TOP_LEFT, TOP_CENTER, TOP_RIGHT -> 2.0f;
            case MIDDLE_LEFT, MIDDLE_CENTER, MIDDLE_RIGHT -> (float) (viewHeight / 2.0) - height / 2.0f;
            case BOTTOM_LEFT, BOTTOM_CENTER_L, BOTTOM_CENTER_R, BOTTOM_RIGHT -> (float) (viewHeight - height - 2.0);
        };
        return new HudPlacement(baseX + offsetX / scale, baseY + offsetY / scale, scale, width, height);
    }

    public HudPlacement pixelAligned(double gridFactor) {
        if (!(gridFactor > 0) || !Double.isFinite(gridFactor)) throw new IllegalArgumentException("grid factor must be positive and finite");
        return new HudPlacement((float) (Math.round((double) x * gridFactor) / gridFactor),
                (float) (Math.round((double) y * gridFactor) / gridFactor), scale, width, height);
    }
    public float screenX() { return x * scale; }
    public float screenY() { return y * scale; }
    public float screenWidth() { return width * scale; }
    public float screenHeight() { return height * scale; }
}
