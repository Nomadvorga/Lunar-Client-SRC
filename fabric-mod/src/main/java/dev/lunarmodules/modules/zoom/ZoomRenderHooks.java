package dev.lunarmodules.modules.zoom;

import java.util.Objects;

/** Zoom-dependent portions of the recovered marker and waypoint consumers. */
public final class ZoomRenderHooks {
    private ZoomRenderHooks() {}

    /** Native matrix operations, without combining the two source scale calls. */
    public interface Matrix {
        void push();
        void translate(double x, double y, double z);
        void scale(float x, float y, float z);
        void pop();
    }

    public record Marker(double projectedX, double projectedY, int resolutionScale,
                         float zoomFactor, float markerScale, float hoverAnimation, float distance) {}

    /** C_03267.m_17070: call after the consumer's m_17071 hover-state update. */
    public static void applyMarkerTransform(Matrix matrix, Marker marker) {
        double x = (double) Math.round(marker.projectedX() * marker.resolutionScale()) / marker.resolutionScale();
        double y = (double) Math.round(marker.projectedY() * marker.resolutionScale()) / marker.resolutionScale();
        matrix.translate(x, y, 0.0);
        float inverseZoom = 1.0F / marker.zoomFactor();
        matrix.scale(inverseZoom, inverseZoom, inverseZoom);
        float scale = marker.markerScale() + 0.05F;
        scale *= 1.0F + marker.hoverAnimation() * 0.25F;
        scale -= marker.distance() / 325.0F;
        scale /= marker.resolutionScale();
        scale *= 2.0F;
        matrix.scale(scale, scale, 1.0F);
    }

    /** The strict bounds in m_17071, evaluated only when the marker age is greater than 1000 ms. */
    public static boolean markerInCenter(double roundedX, double roundedY, int scaledWidth,
                                         int scaledHeight, float zoomFactor) {
        float centerX = scaledWidth / 2.0F;
        float centerY = scaledHeight / 2.0F;
        float radius = 5.0F / zoomFactor;
        return roundedX > centerX - radius && roundedX < centerX + radius
                && roundedY > centerY - radius && roundedY < centerY + radius;
    }

    /** C_03267.m_17068's actual push/try/finally/pop around the two marker draw passes. */
    public static void renderMarker(Matrix matrix, Marker marker, Runnable drawFlag, Runnable drawText) {
        Objects.requireNonNull(matrix); Objects.requireNonNull(marker);
        Objects.requireNonNull(drawFlag); Objects.requireNonNull(drawText);
        matrix.push();
        try {
            applyMarkerTransform(matrix, marker);
            drawFlag.run();
            drawText.run();
        } finally {
            matrix.pop();
        }
    }

    /** Waypoints.m_15113 has a float result, unlike the marker's double-position rounding. */
    public static float roundWaypoint(double resolutionScale, double value) {
        return (float) (Math.round(value * resolutionScale) / resolutionScale);
    }

    /** Waypoints.m_15111 prefix; the owning consumer supplies its push/pop and label draws. */
    public static void applyWaypointTransform(Matrix matrix, double x, double y, double resolutionScale,
                                              float zoomFactor, float labelScale) {
        matrix.translate(roundWaypoint(resolutionScale, x), roundWaypoint(resolutionScale, y), 0.0);
        float inverseZoom = 1.0F / zoomFactor;
        matrix.scale(inverseZoom, inverseZoom, inverseZoom);
        matrix.scale(labelScale, labelScale, labelScale);
    }
}
