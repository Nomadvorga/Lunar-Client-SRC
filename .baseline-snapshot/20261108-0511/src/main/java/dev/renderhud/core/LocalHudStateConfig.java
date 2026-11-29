package dev.renderhud.core;

import com.google.gson.JsonObject;

import java.util.Objects;

/** Versioned JSON codec for one local HUD module's settings and placement. */
public record LocalHudStateConfig(int version, LocalHudState state) {
    public static final int CURRENT_VERSION = LocalHudState.CURRENT_VERSION;

    public LocalHudStateConfig {
        if (version != CURRENT_VERSION) {
            throw new IllegalArgumentException("Unsupported local HUD version: " + version);
        }
        Objects.requireNonNull(state, "state");
    }

    public static LocalHudStateConfig defaults(LocalHudModule module) {
        return new LocalHudStateConfig(CURRENT_VERSION, LocalHudState.defaults(module));
    }

    public LocalHudStateConfig withState(LocalHudState next) {
        if (next.module() != state.module()) {
            throw new IllegalArgumentException("Local HUD module cannot change in a state config");
        }
        return new LocalHudStateConfig(CURRENT_VERSION, next);
    }

    public String save() {
        LocalHudModule module = state.module();
        LocalHudSettings settings = state.settings().copy();
        settings.normalize(module);
        JsonObject root = new JsonObject();
        root.addProperty("version", CURRENT_VERSION);
        root.addProperty("module", module.id());
        root.add("settings", settingsJson(settings, module));
        root.add("placement", HudJson.offsetJson(state.placement()));
        return HudJson.GSON.toJson(root) + "\n";
    }

    public static LocalHudStateConfig load(String serialized, LocalHudModule expectedModule) {
        Objects.requireNonNull(expectedModule, "expectedModule");
        JsonObject root = HudJson.object(serialized, expectedModule.displayName() + " state");
        int sourceVersion = HudJson.version(root);
        if (sourceVersion > CURRENT_VERSION) {
            throw new IllegalArgumentException("Unsupported local HUD version: " + sourceVersion);
        }
        String moduleId = HudJson.text(root, "module", expectedModule.id());
        LocalHudModule encodedModule = LocalHudModule.fromId(moduleId);
        if (encodedModule != expectedModule) {
            throw new IllegalArgumentException("Expected " + expectedModule.id() + " state, got " + moduleId);
        }
        LocalHudState defaults = LocalHudState.defaults(expectedModule);
        LocalHudSettings settings = readSettings(HudJson.settingsObject(root), expectedModule);
        JsonObject placementObject = HudJson.childObject(root, "placement");
        if (placementObject == null && sourceVersion == 0) {
            placementObject = HudJson.childObject(root, "position");
        }
        HudWidgetPlacement placement = HudJson.placement(placementObject, defaults.placement());
        HudLifecycleReducer.State lifecycle = HudLifecycleReducer.reduce(defaults.lifecycle(),
                new HudLifecycleReducer.Load(settings.enabled, sourceVersion, CURRENT_VERSION));
        return new LocalHudStateConfig(CURRENT_VERSION,
                new LocalHudState(expectedModule, settings, placement, lifecycle));
    }

    private static JsonObject settingsJson(LocalHudSettings settings, LocalHudModule module) {
        JsonObject object = new JsonObject();
        object.addProperty("enabled", settings.enabled);
        object.addProperty("scale", settings.scale);
        object.addProperty("textShadow", settings.textShadow);
        object.addProperty("brackets", settings.brackets);
        object.addProperty("bracketColor", settings.bracketColor);
        object.addProperty("background", settings.background);
        object.addProperty("staticBackgroundWidth", settings.staticBackgroundWidth);
        object.addProperty("staticBackgroundHeight", settings.staticBackgroundHeight);
        object.addProperty("backgroundWidth", settings.backgroundWidth);
        object.addProperty("backgroundHeight", settings.backgroundHeight);
        object.addProperty("border", settings.border);
        object.addProperty("borderThickness", settings.borderThickness);
        object.addProperty("borderColor", settings.borderColor);
        object.addProperty("backgroundColor", settings.backgroundColor);
        object.addProperty("textColor", settings.textColor);
        switch (module) {
            case CLOCK -> {
                object.addProperty("militaryTime", settings.militaryTime);
                object.addProperty("showAmPm", settings.showAmPm);
            }
            case DAY_COUNTER -> object.addProperty("useWorldType", settings.useWorldType);
            case MEMORY -> {
                object.addProperty("memoryDisplayMode", settings.memoryDisplayMode.id());
                object.addProperty("colorBasedOnUsage", settings.colorBasedOnUsage);
                object.addProperty("lowMemoryColor", settings.lowMemoryColor);
                object.addProperty("mediumMemoryColor", settings.mediumMemoryColor);
                object.addProperty("highMemoryColor", settings.highMemoryColor);
            }
            case PLAYTIME -> object.addProperty("playtimeDisplayOption", settings.playtimeDisplayOption.id());
        }
        return object;
    }

    private static LocalHudSettings readSettings(JsonObject object, LocalHudModule module) {
        LocalHudSettings settings = LocalHudSettings.defaults(module);
        settings.enabled = HudJson.bool(object, "enabled", settings.enabled);
        settings.scale = HudJson.decimal(object, "scale", settings.scale);
        settings.textShadow = HudJson.bool(object, "textShadow", settings.textShadow);
        settings.brackets = HudJson.bool(object, "brackets", settings.brackets);
        settings.bracketColor = HudJson.integer(object, "bracketColor", settings.bracketColor);
        settings.background = HudJson.bool(object, "background", settings.background);
        settings.staticBackgroundWidth = HudJson.bool(object, "staticBackgroundWidth", settings.staticBackgroundWidth);
        settings.staticBackgroundHeight = HudJson.bool(object, "staticBackgroundHeight", settings.staticBackgroundHeight);
        settings.backgroundWidth = HudJson.integer(object, "backgroundWidth", settings.backgroundWidth);
        settings.backgroundHeight = HudJson.integer(object, "backgroundHeight", settings.backgroundHeight);
        settings.border = HudJson.bool(object, "border", settings.border);
        settings.borderThickness = HudJson.floating(object, "borderThickness", settings.borderThickness);
        settings.borderColor = HudJson.integer(object, "borderColor", settings.borderColor);
        settings.backgroundColor = HudJson.integer(object, "backgroundColor", settings.backgroundColor);
        settings.textColor = HudJson.integer(object, "textColor", settings.textColor);
        switch (module) {
            case CLOCK -> {
                settings.militaryTime = HudJson.bool(object, "militaryTime", settings.militaryTime);
                settings.showAmPm = HudJson.bool(object, "showAmPm", settings.showAmPm);
            }
            case DAY_COUNTER -> settings.useWorldType = HudJson.bool(object, "useWorldType", settings.useWorldType);
            case MEMORY -> {
                String displayMode = HudJson.text(object, "memoryDisplayMode", settings.memoryDisplayMode.id());
                settings.memoryDisplayMode = LocalHudSettings.MemoryDisplayMode.fromId(displayMode);
                if (settings.memoryDisplayMode == null) {
                    throw new IllegalArgumentException("Unknown memoryDisplayMode: " + displayMode);
                }
                settings.colorBasedOnUsage = HudJson.bool(object, "colorBasedOnUsage", settings.colorBasedOnUsage);
                settings.lowMemoryColor = HudJson.integer(object, "lowMemoryColor", settings.lowMemoryColor);
                settings.mediumMemoryColor = HudJson.integer(object, "mediumMemoryColor", settings.mediumMemoryColor);
                settings.highMemoryColor = HudJson.integer(object, "highMemoryColor", settings.highMemoryColor);
            }
            case PLAYTIME -> {
                String option = HudJson.text(object, "playtimeDisplayOption", settings.playtimeDisplayOption.id());
                settings.playtimeDisplayOption = LocalHudSettings.PlaytimeDisplayOption.fromId(option);
                if (settings.playtimeDisplayOption == null) {
                    throw new IllegalArgumentException("Unknown playtimeDisplayOption: " + option);
                }
            }
        }
        settings.normalize(module);
        return settings;
    }
}
