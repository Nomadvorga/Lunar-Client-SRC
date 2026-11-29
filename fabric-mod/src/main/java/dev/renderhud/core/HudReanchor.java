package dev.renderhud.core;

import java.util.Objects;

/**
 * Source-backed region classification and release-time anchor preservation.
 *
 * <p>This is deliberately a pure helper. Callers provide the normalized point,
 * viewport, HUD geometry and effective scale; this class does not choose a
 * scale/grid, snap, update a renderer, or persist a schema.</p>
 */
public final class HudReanchor {
    private HudReanchor() {
    }

    /**
     * Selects the original editor region for a finite point.
     *
     * <p>{@code centerX}/{@code centerY} are in the same normalized coordinate
     * space as the nonnegative finite {@code regionWidth}/{@code regionHeight}.
     * The point is not clamped, so callers may supply an offscreen HUD center.
     * Boundaries intentionally follow the original strict, ordered tests.</p>
     */
    public static HudAnchor selectRegionAnchor(double centerX, double centerY,
                                               double regionWidth, double regionHeight) {
        finite(centerX, "centerX");
        finite(centerY, "centerY");
        nonnegative(regionWidth, "regionWidth");
        nonnegative(regionHeight, "regionHeight");

        double thirdWidth = regionWidth / 3.0;
        double thirdHeight = regionHeight / 3.0;
        double twoThirdsWidth = thirdWidth * 2.0;
        double twoThirdsHeight = thirdHeight * 2.0;

        if (centerX < thirdWidth && centerY < thirdHeight) return HudAnchor.TOP_LEFT;
        if (centerX > twoThirdsWidth && centerY < thirdHeight) return HudAnchor.TOP_RIGHT;
        if (centerY < thirdHeight) return HudAnchor.TOP_CENTER;
        if (centerX < thirdWidth && centerY < twoThirdsHeight) return HudAnchor.MIDDLE_LEFT;
        if (centerX > twoThirdsWidth && centerY < twoThirdsHeight) return HudAnchor.MIDDLE_RIGHT;
        if (centerY < twoThirdsHeight) return HudAnchor.MIDDLE_CENTER;
        if (centerX < thirdWidth) return HudAnchor.BOTTOM_LEFT;
        if (centerX < twoThirdsWidth) {
            if (centerX > thirdWidth + regionWidth / 6.0) return HudAnchor.BOTTOM_CENTER_R;
            return HudAnchor.BOTTOM_CENTER_L;
        }
        return HudAnchor.BOTTOM_RIGHT;
    }

    /**
     * Preserves the original calculated screen origin while changing anchors.
     *
     * <p>{@code viewportWidth}/{@code viewportHeight} are the calculator's
     * viewport dimensions; {@code width}/{@code height} are unscaled HUD
     * dimensions; {@code scale} is the already-selected positive effective
     * HUD scale. Offsets are the stored float offsets before the anchor write.
     * All geometry is finite, viewport/dimensions are nonnegative, scale is
     * positive, and no input is rounded or clamped.</p>
     *
     * <p>The returned offsets implement the original operation on each axis:
     * {@code oldOffset - newCalculatedScreen + oldCalculatedScreen}. The
     * calculations include the old offsets, use {@link HudPlacement}'s
     * source-compatible float anchor operations, widen the calculated float
     * to double for the scale multiplication, and cast the final result to
     * float.</p>
     */
    public static HudPlacement.Offsets reanchorOffsets(
            HudAnchor oldAnchor, HudAnchor newAnchor,
            double viewportWidth, double viewportHeight,
            float width, float height, float scale,
            float oldOffsetX, float oldOffsetY) {
        Objects.requireNonNull(oldAnchor, "oldAnchor");
        Objects.requireNonNull(newAnchor, "newAnchor");

        HudPlacement oldPlacement = HudPlacement.calculate(
                oldAnchor, viewportWidth, viewportHeight, width, height,
                oldOffsetX, oldOffsetY, scale);
        if (oldAnchor == newAnchor) {
            return new HudPlacement.Offsets(oldOffsetX, oldOffsetY);
        }

        HudPlacement newPlacement = HudPlacement.calculate(
                newAnchor, viewportWidth, viewportHeight, width, height,
                oldOffsetX, oldOffsetY, scale);
        double oldCalculatedScreenX = (double) oldPlacement.x() * (double) scale;
        double oldCalculatedScreenY = (double) oldPlacement.y() * (double) scale;
        double newCalculatedScreenX = (double) newPlacement.x() * (double) scale;
        double newCalculatedScreenY = (double) newPlacement.y() * (double) scale;
        return new HudPlacement.Offsets(
                (float) ((double) oldOffsetX - newCalculatedScreenX + oldCalculatedScreenX),
                (float) ((double) oldOffsetY - newCalculatedScreenY + oldCalculatedScreenY));
    }

    private static void finite(double value, String name) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException(name + " must be finite");
    }

    private static void nonnegative(double value, String name) {
        finite(value, name);
        if (value < 0.0) throw new IllegalArgumentException(name + " must be nonnegative");
    }
}
