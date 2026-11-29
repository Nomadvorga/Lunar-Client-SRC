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
            case CPS -> {
                object.addProperty("rightClick", settings.rightClick);
                object.addProperty("showCPSText", settings.showCpsText);
                object.addProperty("reverseText", settings.reverseText);
                object.addProperty("ignoreCancelledClicks", settings.ignoreCancelledClicks);
                object.addProperty("lineColor", settings.lineColor);
            }
            case REACH_DISPLAY -> {
                object.addProperty("reverseOrder", settings.reverseOrder);
                object.addProperty("hideZero", settings.hideZero);
            }
            case SERVER_ADDRESS -> object.addProperty("serverIcon", settings.serverIcon);
            case PING -> {
                object.addProperty("updateIntervalSec", settings.updateIntervalSec);
                object.addProperty("pingMode", settings.pingMode.id());
                object.addProperty("averageSamples", settings.averageSamples);
                object.addProperty("pingSpikeDetection", settings.pingSpikeDetection);
                object.addProperty("mediumSpikeThreshold", settings.mediumSpikeThreshold);
                object.addProperty("largeSpikeThreshold", settings.largeSpikeThreshold);
                object.addProperty("mediumSpikeColor", settings.mediumSpikeColor);
                object.addProperty("largeSpikeColor", settings.largeSpikeColor);
                object.addProperty("pingShowMs", settings.pingShowMs);
                object.addProperty("showPingPrefix", settings.showPingPrefix);
                object.addProperty("pingPrefix", settings.pingPrefix);
                object.addProperty("pingPrefixColor", settings.pingPrefixColor);
                object.addProperty("dynamicPingColor", settings.dynamicPingColor);
                object.addProperty("pingNumberColor", settings.pingNumberColor);
                object.addProperty("lowPingNumberColor", settings.lowPingNumberColor);
                object.addProperty("mediumPingNumberColor", settings.mediumPingNumberColor);
                object.addProperty("highPingNumberColor", settings.highPingNumberColor);
                object.addProperty("extremePingNumberColor", settings.extremePingNumberColor);
                object.addProperty("iconMode", settings.iconMode);
                object.addProperty("iconShadow", settings.iconShadow);
                object.addProperty("dynamicIconColor", settings.dynamicIconColor);
                object.addProperty("pingIconColor", settings.pingIconColor);
                object.addProperty("pingIconBackgroundColor", settings.pingIconBackgroundColor);
                object.addProperty("overridePingTextColor", settings.overridePingTextColor);
                object.addProperty("pingTextColor", settings.pingTextColor);
            }
            case COMBO -> { }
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
            case CPS -> {
                settings.rightClick = HudJson.bool(object, "rightClick", settings.rightClick);
                settings.showCpsText = HudJson.bool(object, "showCPSText", settings.showCpsText);
                settings.reverseText = HudJson.bool(object, "reverseText", settings.reverseText);
                settings.ignoreCancelledClicks = HudJson.bool(object, "ignoreCancelledClicks",
                        settings.ignoreCancelledClicks);
                settings.lineColor = HudJson.integer(object, "lineColor", settings.lineColor);
            }
            case REACH_DISPLAY -> {
                settings.reverseOrder = HudJson.bool(object, "reverseOrder", settings.reverseOrder);
                settings.hideZero = HudJson.bool(object, "hideZero", settings.hideZero);
            }
            case SERVER_ADDRESS -> settings.serverIcon = HudJson.bool(object, "serverIcon", settings.serverIcon);
            case PING -> {
                settings.updateIntervalSec = HudJson.integer(object, "updateIntervalSec", settings.updateIntervalSec);
                String mode = HudJson.text(object, "pingMode", settings.pingMode.id());
                settings.pingMode = LocalHudSettings.PingMode.fromId(mode);
                if (settings.pingMode == null) throw new IllegalArgumentException("Unknown pingMode: " + mode);
                settings.averageSamples = HudJson.integer(object, "averageSamples", settings.averageSamples);
                settings.pingSpikeDetection = HudJson.bool(object, "pingSpikeDetection", settings.pingSpikeDetection);
                settings.mediumSpikeThreshold = HudJson.integer(object, "mediumSpikeThreshold", settings.mediumSpikeThreshold);
                settings.largeSpikeThreshold = HudJson.integer(object, "largeSpikeThreshold", settings.largeSpikeThreshold);
                settings.mediumSpikeColor = HudJson.integer(object, "mediumSpikeColor", settings.mediumSpikeColor);
                settings.largeSpikeColor = HudJson.integer(object, "largeSpikeColor", settings.largeSpikeColor);
                settings.pingShowMs = HudJson.bool(object, "pingShowMs", settings.pingShowMs);
                settings.showPingPrefix = HudJson.bool(object, "showPingPrefix", settings.showPingPrefix);
                settings.pingPrefix = HudJson.text(object, "pingPrefix", settings.pingPrefix);
                settings.pingPrefixColor = HudJson.integer(object, "pingPrefixColor", settings.pingPrefixColor);
                settings.dynamicPingColor = HudJson.bool(object, "dynamicPingColor", settings.dynamicPingColor);
                settings.pingNumberColor = HudJson.integer(object, "pingNumberColor", settings.pingNumberColor);
                settings.lowPingNumberColor = HudJson.integer(object, "lowPingNumberColor", settings.lowPingNumberColor);
                settings.mediumPingNumberColor = HudJson.integer(object, "mediumPingNumberColor", settings.mediumPingNumberColor);
                settings.highPingNumberColor = HudJson.integer(object, "highPingNumberColor", settings.highPingNumberColor);
                settings.extremePingNumberColor = HudJson.integer(object, "extremePingNumberColor",
                        settings.extremePingNumberColor);
                settings.iconMode = HudJson.bool(object, "iconMode", settings.iconMode);
                settings.iconShadow = HudJson.bool(object, "iconShadow", settings.iconShadow);
                settings.dynamicIconColor = HudJson.bool(object, "dynamicIconColor", settings.dynamicIconColor);
                settings.pingIconColor = HudJson.integer(object, "pingIconColor", settings.pingIconColor);
                settings.pingIconBackgroundColor = HudJson.integer(object, "pingIconBackgroundColor",
                        settings.pingIconBackgroundColor);
                settings.overridePingTextColor = HudJson.bool(object, "overridePingTextColor",
                        settings.overridePingTextColor);
                settings.pingTextColor = HudJson.integer(object, "pingTextColor", settings.pingTextColor);
            }
            case COMBO -> { }
        }
        settings.normalize(module);
        return settings;
    }
}
