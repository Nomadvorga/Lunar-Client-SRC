package dev.renderhud.core;

import com.google.gson.JsonObject;

import java.util.Objects;

/** Versioned JSON codec for the isolated F3 state. */
public record F3DisplayStateConfig(int version, F3DisplayState state) {
    public static final int CURRENT_VERSION = F3DisplayState.CURRENT_VERSION;

    public F3DisplayStateConfig {
        if (version != CURRENT_VERSION) throw new IllegalArgumentException("Unsupported F3 version: " + version);
        Objects.requireNonNull(state, "state");
    }

    public static F3DisplayStateConfig defaults() {
        return new F3DisplayStateConfig(CURRENT_VERSION, F3DisplayState.defaults());
    }

    public F3DisplayStateConfig reset() {
        return defaults();
    }

    public F3DisplayStateConfig withState(F3DisplayState next) {
        return new F3DisplayStateConfig(CURRENT_VERSION, next);
    }

    public String save() {
        JsonObject root = new JsonObject();
        root.addProperty("version", CURRENT_VERSION);
        root.add("settings", settingsJson(state.settings()));
        JsonObject placements = new JsonObject();
        for (F3DisplayChild child : F3DisplayChild.values()) {
            placements.add(child.id(), HudJson.offsetJson(state.placements().get(child)));
        }
        root.add("placements", placements);
        return HudJson.GSON.toJson(root) + "\n";
    }

    public static F3DisplayStateConfig load(String serialized) {
        JsonObject root = HudJson.object(serialized, "F3 Display state");
        int sourceVersion = HudJson.version(root);
        if (sourceVersion > CURRENT_VERSION) throw new IllegalArgumentException("Unsupported F3 version: " + sourceVersion);

        F3DisplayState defaults = F3DisplayState.defaults();
        F3DisplaySettings settings = readSettings(HudJson.settingsObject(root));
        java.util.EnumMap<F3DisplayChild, HudWidgetPlacement> placements =
                new java.util.EnumMap<>(F3DisplayChild.class);
        placements.putAll(defaults.placements());
        JsonObject encoded = HudJson.childObject(root, "placements");
        if (encoded == null && sourceVersion == 0) encoded = HudJson.childObject(root, "children");
        if (encoded != null) {
            for (F3DisplayChild child : F3DisplayChild.values()) {
                JsonObject value = HudJson.childObject(encoded, child.id());
                if (value == null) value = HudJson.childObject(encoded, child.name());
                placements.put(child, HudJson.placement(value, child.defaultPlacement()));
            }
        }
        HudLifecycleReducer.State lifecycle = HudLifecycleReducer.reduce(defaults.lifecycle(),
                new HudLifecycleReducer.Load(settings.enabled, sourceVersion, CURRENT_VERSION));
        return new F3DisplayStateConfig(CURRENT_VERSION,
                new F3DisplayState(settings, placements, lifecycle));
    }

    private static JsonObject settingsJson(F3DisplaySettings settings) {
        F3DisplaySettings normalized = settings.copy();
        normalized.normalize();
        JsonObject object = new JsonObject();
        object.addProperty("enabled", normalized.enabled);
        object.addProperty("background", normalized.background);
        object.addProperty("backgroundColor", normalized.backgroundColor);
        object.addProperty("enterAnimationDuration", normalized.enterAnimationDuration);
        object.addProperty("exitAnimationDuration", normalized.exitAnimationDuration);
        object.addProperty("labelColor", normalized.labelColor);
        object.addProperty("onlyMoversInF3", normalized.onlyMoversInF3);
        object.addProperty("textShadow", normalized.textShadow);
        object.addProperty("valueColor", normalized.valueColor);
        return object;
    }

    private static F3DisplaySettings readSettings(JsonObject object) {
        F3DisplaySettings settings = F3DisplaySettings.defaults();
        settings.enabled = HudJson.bool(object, "enabled", settings.enabled);
        settings.background = HudJson.bool(object, "background", settings.background);
        settings.backgroundColor = HudJson.integer(object, "backgroundColor", settings.backgroundColor);
        settings.enterAnimationDuration = HudJson.decimal(object, "enterAnimationDuration", settings.enterAnimationDuration);
        settings.exitAnimationDuration = HudJson.decimal(object, "exitAnimationDuration", settings.exitAnimationDuration);
        settings.labelColor = HudJson.integer(object, "labelColor", settings.labelColor);
        settings.onlyMoversInF3 = HudJson.bool(object, "onlyMoversInF3", settings.onlyMoversInF3);
        settings.textShadow = HudJson.bool(object, "textShadow", settings.textShadow);
        settings.valueColor = HudJson.integer(object, "valueColor", settings.valueColor);
        settings.normalize();
        return settings;
    }
}
