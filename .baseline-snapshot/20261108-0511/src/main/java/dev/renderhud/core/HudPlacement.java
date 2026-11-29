package dev.renderhud.core;

import java.util.Objects;

/**
 * Recovered common HUD anchor math, before the renderer's scale matrix.
 * See docs/deobfuscation/HUD-PLACEMENT.md for original owners and Code offsets.
 * No viewport clamp or guessed module default is applied. Callers supply the
 * effective HUD scale, not the original client's global GUI-scale policy.
 */
public record HudPlacement(float x, float y, float scale, float width, float height) {
    public HudPlacement {
        finite(x, "x");
        finite(y, "y");
        positive(scale, "scale");
        nonnegative(width, "width");
        nonnegative(height, "height");
    }

    /** Keeps the original double viewport division and float anchor/offset operations. */
    public static HudPlacement calculate(HudAnchor anchor, double viewportWidth, double viewportHeight,
                                         float width, float height, float offsetX, float offsetY,
                                         float scale) {
        Objects.requireNonNull(anchor, "anchor");
        nonnegative(viewportWidth, "viewportWidth");
        nonnegative(viewportHeight, "viewportHeight");
        nonnegative(width, "width");
        nonnegative(height, "height");
        finite(offsetX, "offsetX");
        finite(offsetY, "offsetY");
        positive(scale, "scale");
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
            case BOTTOM_LEFT, BOTTOM_CENTER_L, BOTTOM_CENTER_R, BOTTOM_RIGHT ->
                    (float) (viewHeight - height - 2.0);
        };
        return new HudPlacement(baseX + offsetX / scale, baseY + offsetY / scale,
                scale, width, height);
    }

    /**
     * Original position-cache rounding, with an explicitly supplied grid factor.
     * The global client setting that selects that factor is not inferred here.
     */
    public HudPlacement pixelAligned(double gridFactor) {
        positive(gridFactor, "gridFactor");
        return new HudPlacement((float) (Math.round((double) x * gridFactor) / gridFactor),
                (float) (Math.round((double) y * gridFactor) / gridFactor), scale, width, height);
    }

    public float screenX() { return x * scale; }
    public float screenY() { return y * scale; }
    public float screenWidth() { return width * scale; }
    public float screenHeight() { return height * scale; }

    /** Fabric editor hit bounds, not a reconstruction of the original editor input route. */
    public boolean contains(double screenX, double screenY) {
        return screenX >= screenX() && screenY >= screenY()
                && screenX < screenX() + screenWidth() && screenY < screenY() + screenHeight();
    }

    /** Inverse for the port's drag editor; no clamp, rounding or persistence policy is imposed. */
    public static Offsets offsetsForScreenOrigin(HudAnchor anchor, double viewportWidth, double viewportHeight,
                                                 float width, float height, float scale,
                                                 double screenX, double screenY) {
        finite(screenX, "screenX");
        finite(screenY, "screenY");
        HudPlacement zero = calculate(anchor, viewportWidth, viewportHeight, width, height, 0, 0, scale);
        return new Offsets((float) (screenX - zero.screenX()), (float) (screenY - zero.screenY()));
    }

    public record Offsets(float x, float y) {
        public Offsets {
            finite(x, "offsetX");
            finite(y, "offsetY");
        }

        /** Port drag policy: translate the stored offsets, not a newly quantized screen origin. */
        public Offsets translatedBy(double screenDeltaX, double screenDeltaY) {
            finite(screenDeltaX, "screenDeltaX");
            finite(screenDeltaY, "screenDeltaY");
            return new Offsets((float) (x + screenDeltaX), (float) (y + screenDeltaY));
        }
    }

    private static void finite(double value, String name) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException(name + " must be finite");
    }

    private static void positive(double value, String name) {
        finite(value, name);
        if (value <= 0) throw new IllegalArgumentException(name + " must be positive");
    }

    private static void nonnegative(double value, String name) {
        finite(value, name);
        if (value < 0) throw new IllegalArgumentException(name + " must be nonnegative");
    }
}
