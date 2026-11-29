package dev.renderhud.core;

import com.google.gson.JsonObject;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Objects;

/** Versioned JSON codec for Armor aggregate and individually placed children. */
public record ArmorStatusStateConfig(int version, ArmorStatusState state) {
    public static final int CURRENT_VERSION = ArmorStatusState.CURRENT_VERSION;

    public ArmorStatusStateConfig {
        if (version != CURRENT_VERSION) throw new IllegalArgumentException("Unsupported Armor Status version: " + version);
        Objects.requireNonNull(state, "state");
    }

    public static ArmorStatusStateConfig defaults() {
        return new ArmorStatusStateConfig(CURRENT_VERSION, ArmorStatusState.defaults());
    }

    public ArmorStatusStateConfig reset() {
        return defaults();
    }

    public ArmorStatusStateConfig withState(ArmorStatusState next) {
        return new ArmorStatusStateConfig(CURRENT_VERSION, next);
    }

    public String save() {
        JsonObject root = new JsonObject();
        root.addProperty("version", CURRENT_VERSION);
        root.add("settings", settingsJson(state.settings()));
        root.add("aggregatePlacement", HudJson.offsetJson(state.aggregatePlacement()));
        JsonObject children = new JsonObject();
        for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
            children.add(slot.id(), HudJson.offsetJson(state.placements().get(slot)));
        }
        root.add("placements", children);
        return HudJson.GSON.toJson(root) + "\n";
    }

    public static ArmorStatusStateConfig load(String serialized) {
        JsonObject root = HudJson.object(serialized, "Armor Status state");
        int sourceVersion = HudJson.version(root);
        if (sourceVersion > CURRENT_VERSION) throw new IllegalArgumentException("Unsupported Armor Status version: " + sourceVersion);
        ArmorStatusState defaults = ArmorStatusState.defaults();
        JsonObject settingsObject = HudJson.settingsObject(root);
        ArmorStatusSettings settings = readSettings(settingsObject);
        JsonObject aggregateObject = HudJson.childObject(root, "aggregatePlacement");
        if (aggregateObject == null && sourceVersion == 0) aggregateObject = HudJson.childObject(root, "aggregate");
        HudWidgetPlacement aggregate = HudJson.placement(aggregateObject, defaults.aggregatePlacement());
        // Lunar load(): without a stored side, a right-anchored aggregate draws text LEFT. Version 1
        // files carried the port's old RIGHT default rather than a user choice.
        boolean storedSide = settingsObject.has("durabilityPosition");
        if (rightAligned(aggregate.anchor()) && (!storedSide
                || sourceVersion < 2 && settings.durabilityPosition == ArmorStatusSettings.DurabilityPosition.RIGHT)) {
            settings.durabilityPosition = ArmorStatusSettings.DurabilityPosition.LEFT;
        }
        EnumMap<ArmorStatusSlot, HudWidgetPlacement> placements = new EnumMap<>(ArmorStatusSlot.class);
        placements.putAll(defaults.placements());
        JsonObject children = HudJson.childObject(root, "placements");
        if (children == null && sourceVersion == 0) children = HudJson.childObject(root, "children");
        if (children != null) {
            for (ArmorStatusSlot slot : ArmorStatusSlot.values()) {
                JsonObject encoded = HudJson.childObject(children, slot.id());
                if (encoded == null) encoded = HudJson.childObject(children, slot.name());
                placements.put(slot, HudJson.placement(encoded, placements.get(slot)));
            }
        }
        HudLifecycleReducer.State lifecycle = HudLifecycleReducer.reduce(defaults.lifecycle(),
                new HudLifecycleReducer.Load(settings.enabled, sourceVersion, CURRENT_VERSION));
        return new ArmorStatusStateConfig(CURRENT_VERSION,
                new ArmorStatusState(settings, aggregate, placements, lifecycle));
    }

    private static JsonObject settingsJson(ArmorStatusSettings settings) {
        ArmorStatusSettings normalized = settings.copy();
        normalized.normalize();
        JsonObject object = new JsonObject();
        object.addProperty("enabled", normalized.enabled);
        object.addProperty("scale", normalized.scale);
        object.addProperty("showWhileTyping", normalized.showWhileTyping);
        object.addProperty("moveArmorIndividually", normalized.moveArmorIndividually);
        object.addProperty("textShadow", normalized.textShadow);
        object.addProperty("damageOverlay", normalized.damageOverlay);
        object.addProperty("itemDamage", normalized.itemDamage);
        object.addProperty("armorDamage", normalized.armorDamage);
        object.addProperty("maxDamage", normalized.maxDamage);
        object.addProperty("hideUnbreakableDurability", normalized.hideUnbreakableDurability);
        object.addProperty("durabilityPosition", normalized.durabilityPosition.name());
        object.addProperty("listMode", normalized.listMode.name());
        object.addProperty("damageDisplay", normalized.damageDisplay.name());
        object.addProperty("damageThreshold", normalized.damageThreshold.name());
        object.addProperty("staticDamageColors", normalized.staticDamageColors);
        object.addProperty("itemName", normalized.itemName);
        object.addProperty("itemCount", normalized.itemCount);
        object.addProperty("nameTextColor", normalized.nameTextColor);
        object.addProperty("lowestColor", normalized.lowestColor);
        object.addProperty("lowColor", normalized.lowColor);
        object.addProperty("mediumLowColor", normalized.mediumLowColor);
        object.addProperty("mediumColor", normalized.mediumColor);
        object.addProperty("highColor", normalized.highColor);
        object.addProperty("highestColor", normalized.highestColor);
        return object;
    }

    private static ArmorStatusSettings readSettings(JsonObject object) {
        ArmorStatusSettings settings = ArmorStatusSettings.defaults();
        settings.enabled = HudJson.bool(object, "enabled", settings.enabled);
        settings.scale = HudJson.decimal(object, "scale", settings.scale);
        settings.showWhileTyping = HudJson.bool(object, "showWhileTyping", settings.showWhileTyping);
        settings.moveArmorIndividually = HudJson.bool(object, "moveArmorIndividually", settings.moveArmorIndividually);
        settings.textShadow = HudJson.bool(object, "textShadow", settings.textShadow);
        settings.damageOverlay = HudJson.bool(object, "damageOverlay", settings.damageOverlay);
        settings.itemDamage = HudJson.bool(object, "itemDamage", settings.itemDamage);
        settings.armorDamage = HudJson.bool(object, "armorDamage", settings.armorDamage);
        settings.maxDamage = HudJson.bool(object, "maxDamage", settings.maxDamage);
        settings.hideUnbreakableDurability = HudJson.bool(object, "hideUnbreakableDurability", settings.hideUnbreakableDurability);
        settings.durabilityPosition = enumValue(object, "durabilityPosition", settings.durabilityPosition);
        settings.listMode = enumValue(object, "listMode", settings.listMode);
        settings.damageDisplay = enumValue(object, "damageDisplay", settings.damageDisplay);
        settings.damageThreshold = enumValue(object, "damageThreshold", settings.damageThreshold);
        settings.staticDamageColors = HudJson.bool(object, "staticDamageColors", settings.staticDamageColors);
        settings.itemName = HudJson.bool(object, "itemName", settings.itemName);
        settings.itemCount = HudJson.bool(object, "itemCount", settings.itemCount);
        settings.nameTextColor = HudJson.integer(object, "nameTextColor", settings.nameTextColor);
        settings.lowestColor = HudJson.integer(object, "lowestColor", settings.lowestColor);
        settings.lowColor = HudJson.integer(object, "lowColor", settings.lowColor);
        settings.mediumLowColor = HudJson.integer(object, "mediumLowColor", settings.mediumLowColor);
        settings.mediumColor = HudJson.integer(object, "mediumColor", settings.mediumColor);
        settings.highColor = HudJson.integer(object, "highColor", settings.highColor);
        settings.highestColor = HudJson.integer(object, "highestColor", settings.highestColor);
        settings.normalize();
        return settings;
    }

    private static boolean rightAligned(HudAnchor anchor) {
        return anchor == HudAnchor.TOP_RIGHT || anchor == HudAnchor.MIDDLE_RIGHT || anchor == HudAnchor.BOTTOM_RIGHT;
    }

    private static <E extends Enum<E>> E enumValue(JsonObject object, String name, E fallback) {
        String value = HudJson.text(object, name, fallback.name());
        try {
            return Enum.valueOf(fallback.getDeclaringClass(), value.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException invalid) {
            throw new IllegalArgumentException("Unknown " + name + ": " + value, invalid);
        }
    }
}
