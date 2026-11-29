package dev.renderhud.core;

import com.google.gson.JsonObject;

import java.util.Objects;

/** Versioned JSON codec for Direction HUD state and its recovered placement. */
public record DirectionHudStateConfig(int version, DirectionHudState state) {
    public static final int CURRENT_VERSION = DirectionHudState.CURRENT_VERSION;

    public DirectionHudStateConfig {
        if (version != CURRENT_VERSION) throw new IllegalArgumentException("Unsupported Direction version: " + version);
        Objects.requireNonNull(state, "state");
    }

    public static DirectionHudStateConfig defaults() {
        return new DirectionHudStateConfig(CURRENT_VERSION, DirectionHudState.defaults());
    }

    public DirectionHudStateConfig reset() {
        return defaults();
    }

    public DirectionHudStateConfig withState(DirectionHudState next) {
        return new DirectionHudStateConfig(CURRENT_VERSION, next);
    }

    public String save() {
        JsonObject root = new JsonObject();
        root.addProperty("version", CURRENT_VERSION);
        root.add("settings", settingsJson(state.settings()));
        root.add("placement", HudJson.offsetJson(state.placement()));
        return HudJson.GSON.toJson(root) + "\n";
    }

    public static DirectionHudStateConfig load(String serialized) {
        JsonObject root = HudJson.object(serialized, "Direction HUD state");
        int sourceVersion = HudJson.version(root);
        if (sourceVersion > CURRENT_VERSION) throw new IllegalArgumentException("Unsupported Direction version: " + sourceVersion);
        DirectionHudState defaults = DirectionHudState.defaults();
        DirectionHudSettings settings = readSettings(HudJson.settingsObject(root));
        JsonObject encodedPlacement = HudJson.childObject(root, "placement");
        if (encodedPlacement == null && sourceVersion == 0) encodedPlacement = HudJson.childObject(root, "position");
        HudWidgetPlacement placement = HudJson.placement(encodedPlacement, defaults.placement());
        HudLifecycleReducer.State lifecycle = HudLifecycleReducer.reduce(defaults.lifecycle(),
                new HudLifecycleReducer.Load(settings.enabled, sourceVersion, CURRENT_VERSION));
        return new DirectionHudStateConfig(CURRENT_VERSION,
                new DirectionHudState(settings, placement, lifecycle));
    }

    private static JsonObject settingsJson(DirectionHudSettings settings) {
        DirectionHudSettings normalized = settings.copy();
        normalized.normalize();
        JsonObject object = new JsonObject();
        object.addProperty("enabled", normalized.enabled);
        object.addProperty("scale", normalized.scale);
        object.addProperty("background", normalized.background);
        object.addProperty("border", normalized.border);
        object.addProperty("borderThickness", normalized.borderThickness);
        object.addProperty("showWithTab", normalized.showWithTab);
        object.addProperty("style", normalized.style.id());
        object.addProperty("width", normalized.width);
        object.addProperty("textShadow", normalized.textShadow);
        object.addProperty("boldDirections", normalized.boldDirections);
        object.addProperty("showMarker", normalized.showMarker);
        object.addProperty("showMarkerValue", normalized.showMarkerValue);
        object.addProperty("borderColor", normalized.borderColor);
        object.addProperty("backgroundColor", normalized.backgroundColor);
        object.addProperty("directionColor", normalized.directionColor);
        object.addProperty("markerColor", normalized.markerColor);
        object.addProperty("teammates", normalized.teammates.name());
        object.addProperty("waypoints", normalized.waypoints.name());
        object.addProperty("externalMarkers", normalized.externalMarkers.name());
        object.addProperty("showTeammates", normalized.showTeammates);
        object.addProperty("showWaypoints", normalized.showWaypoints);
        object.addProperty("showExternalMarkers", normalized.showExternalMarkers);
        return object;
    }

    private static DirectionHudSettings readSettings(JsonObject object) {
        DirectionHudSettings settings = DirectionHudSettings.defaults();
        settings.enabled = HudJson.bool(object, "enabled", settings.enabled);
        settings.scale = HudJson.decimal(object, "scale", settings.scale);
        settings.background = HudJson.bool(object, "background", settings.background);
        settings.border = HudJson.bool(object, "border", settings.border);
        settings.borderThickness = HudJson.floating(object, "borderThickness", settings.borderThickness);
        settings.showWithTab = HudJson.bool(object, "showWithTab", settings.showWithTab);
        String style = HudJson.text(object, "style", settings.style.id());
        if (object.has("useLegacyStyle") && !object.has("style")
                && HudJson.bool(object, "useLegacyStyle", false)) style = DirectionHudLayout.Style.LEGACY.id();
        settings.style = DirectionHudLayout.Style.fromId(style);
        settings.width = HudJson.floating(object, "width", settings.width);
        settings.textShadow = HudJson.bool(object, "textShadow", settings.textShadow);
        settings.boldDirections = HudJson.bool(object, "boldDirections", settings.boldDirections);
        settings.showMarker = HudJson.bool(object, "showMarker", settings.showMarker);
        settings.showMarkerValue = HudJson.bool(object, "showMarkerValue", settings.showMarkerValue);
        settings.borderColor = HudJson.integer(object, "borderColor", settings.borderColor);
        settings.backgroundColor = HudJson.integer(object, "backgroundColor", settings.backgroundColor);
        settings.directionColor = HudJson.integer(object, "directionColor", settings.directionColor);
        settings.markerColor = HudJson.integer(object, "markerColor", settings.markerColor);
        settings.teammates = markerSide(object, "teammates", settings.teammates);
        settings.waypoints = markerSide(object, "waypoints", settings.waypoints);
        settings.externalMarkers = markerSide(object, "externalMarkers", settings.externalMarkers);
        settings.showTeammates = HudJson.bool(object, "showTeammates", settings.showTeammates);
        settings.showWaypoints = HudJson.bool(object, "showWaypoints", settings.showWaypoints);
        settings.showExternalMarkers = HudJson.bool(object, "showExternalMarkers", settings.showExternalMarkers);
        settings.normalize();
        return settings;
    }

    private static DirectionHudLayout.MarkerSide markerSide(JsonObject object, String name,
                                                             DirectionHudLayout.MarkerSide fallback) {
        String value = HudJson.text(object, name, fallback.name());
        try {
            return DirectionHudLayout.MarkerSide.valueOf(value.toUpperCase(java.util.Locale.ROOT));
        } catch (IllegalArgumentException invalid) {
            throw new IllegalArgumentException("Unknown marker side: " + value, invalid);
        }
    }
}
