package dev.renderhud.core;

import java.util.Objects;

/** Source-derived Direction HUD settings and bounds. */
public final class DirectionHudSettings {
    public static final float WIDTH_MIN = 168.0f;
    public static final float WIDTH_MAX = 448.0f;

    public boolean enabled = true;
    public double scale = 1.0;
    public boolean background = false;
    public boolean border = false;
    public float borderThickness = 0.5f;
    public boolean showWithTab = false;
    public DirectionHudLayout.Style style = DirectionHudLayout.Style.NORMAL;
    public float width = 280.0f;
    public boolean textShadow = false;
    public boolean boldDirections = false;
    public boolean showMarker = true;
    public boolean showMarkerValue = true;
    public int borderColor = 0x9F000000;
    public int backgroundColor = 0x6F000000;
    public int directionColor = 0xFFFFFFFF;
    public int markerColor = 0xFFFFFFFF;
    public DirectionHudLayout.MarkerSide teammates = DirectionHudLayout.MarkerSide.ABOVE;
    public DirectionHudLayout.MarkerSide waypoints = DirectionHudLayout.MarkerSide.ABOVE;
    public DirectionHudLayout.MarkerSide externalMarkers = DirectionHudLayout.MarkerSide.BELOW;
    public boolean showTeammates = true;
    public boolean showWaypoints = true;
    public boolean showExternalMarkers = true;

    public static DirectionHudSettings defaults() {
        return new DirectionHudSettings();
    }

    public DirectionHudSettings copy() {
        DirectionHudSettings copy = new DirectionHudSettings();
        copy.enabled = enabled;
        copy.scale = scale;
        copy.background = background;
        copy.border = border;
        copy.borderThickness = borderThickness;
        copy.showWithTab = showWithTab;
        copy.style = style;
        copy.width = width;
        copy.textShadow = textShadow;
        copy.boldDirections = boldDirections;
        copy.showMarker = showMarker;
        copy.showMarkerValue = showMarkerValue;
        copy.borderColor = borderColor;
        copy.backgroundColor = backgroundColor;
        copy.directionColor = directionColor;
        copy.markerColor = markerColor;
        copy.teammates = teammates;
        copy.waypoints = waypoints;
        copy.externalMarkers = externalMarkers;
        copy.showTeammates = showTeammates;
        copy.showWaypoints = showWaypoints;
        copy.showExternalMarkers = showExternalMarkers;
        return copy;
    }

    public void normalize() {
        scale = Double.isFinite(scale) ? Math.clamp(scale, 0.25, 5.0) : 1.0;
        width = Float.isFinite(width) ? Math.clamp(width, WIDTH_MIN, WIDTH_MAX) : 280.0f;
        borderThickness = Float.isFinite(borderThickness)
                ? Math.clamp(borderThickness, 0.5f, 3.0f) : 0.5f;
        if (style == null) style = DirectionHudLayout.Style.NORMAL;
        if (teammates == null) teammates = DirectionHudLayout.MarkerSide.ABOVE;
        if (waypoints == null) waypoints = DirectionHudLayout.MarkerSide.ABOVE;
        if (externalMarkers == null) externalMarkers = DirectionHudLayout.MarkerSide.BELOW;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof DirectionHudSettings that)) return false;
        return enabled == that.enabled && Double.compare(scale, that.scale) == 0
                && background == that.background && border == that.border
                && Float.compare(borderThickness, that.borderThickness) == 0
                && showWithTab == that.showWithTab && style == that.style
                && Float.compare(width, that.width) == 0 && textShadow == that.textShadow
                && boldDirections == that.boldDirections && showMarker == that.showMarker
                && showMarkerValue == that.showMarkerValue && borderColor == that.borderColor
                && backgroundColor == that.backgroundColor && directionColor == that.directionColor
                && markerColor == that.markerColor && teammates == that.teammates
                && waypoints == that.waypoints && externalMarkers == that.externalMarkers
                && showTeammates == that.showTeammates && showWaypoints == that.showWaypoints
                && showExternalMarkers == that.showExternalMarkers;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, scale, background, border, borderThickness, showWithTab, style,
                width, textShadow, boldDirections, showMarker, showMarkerValue, borderColor,
                backgroundColor, directionColor, markerColor, teammates, waypoints, externalMarkers,
                showTeammates, showWaypoints, showExternalMarkers);
    }
}
