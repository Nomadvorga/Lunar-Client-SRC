package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.cosmetics.wardrobe.LocalWardrobe;

import java.util.List;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static dev.renderhud.menu.BridgeJson.*;

/** Recovered Locker transport over the offline wardrobe, retaining the original React widgets. */
public final class WebCosmetics {
    public static final List<String> PROVIDERS = List.of("cosmetics", "outfits", "emotes", "sprays", "badges", "savedSkins", "styngr", "lunarPlus");
    private final LocalWardrobe wardrobe;
    private final Runnable openLocker;

    public WebCosmetics(LocalWardrobe wardrobe) { this(wardrobe, () -> { }); }
    public WebCosmetics(LocalWardrobe wardrobe, Runnable openLocker) {
        this.wardrobe = Objects.requireNonNull(wardrobe);
        this.openLocker = Objects.requireNonNull(openLocker);
    }
    public LocalWardrobe wardrobe() { return wardrobe; }

    /** Original Locker categories use the existing live global owner and its persistence path. */
    public static JsonObject settings(JsonObject base, NativeModuleSettings.Page globals) {
        JsonObject result = base.deepCopy();
        JsonArray general = result.has("general") ? result.getAsJsonArray("general") : array();
        for (String section : List.of("Interface Options", "Cosmetic Options", "Emote Options", "Spray Options")) {
            String category = switch (section) {
                case "Interface Options" -> "interfaceOptions";
                case "Cosmetic Options" -> "cosmeticOptions";
                case "Emote Options" -> "emoteOptions";
                default -> "sprayOptions";
            };
            JsonArray children = array();
            for (var setting : LunarGlobalSettingsCatalog.settings()) {
                if (!setting.section().equals(section)) continue;
                var option = setting.option();
                Object current = globals.value(setting.id()), defaults = globals.defaultValue(setting.id());
                JsonObject model = object("id", setting.id(), "name", option.label(), "description", option.label(),
                        "type", switch (option.kind()) { case TOGGLE -> "toggle"; case CHOICE -> "dropdown"; case SLIDER -> "slider";
                            default -> throw invalid("Unsupported Locker global control"); },
                        "value", current, "default", defaults, "isDefault", Objects.equals(current, defaults),
                        "enabled", globals.enabled(setting.id()), "canReset", globals.canReset(setting.id()),
                        "isHidden", false, "children", array(), "badges", array());
                if (option.kind() == NativeModuleSettings.Kind.SLIDER) {
                    model.addProperty("min", option.min()); model.addProperty("max", option.max()); model.addProperty("roundTo", option.step());
                }
                if (option.kind() == NativeModuleSettings.Kind.CHOICE) {
                    JsonArray choices = array();
                    for (String choice : option.choices()) choices.add(object("id", choice, "name", choice.replace('_', ' ')));
                    model.add("choices", choices);
                }
                children.add(model);
            }
            general.add(object("id", category, "name", section, "type", "category", "value", null, "default", null,
                    "isDefault", true, "isHidden", false, "children", children, "badges", array()));
        }
        result.add("general", general);
        return result;
    }

    public static boolean settingsAction(String provider, String operation, JsonArray args, NativeModuleSettings.Page globals) {
        if (!provider.equals("settings") || !List.of("update", "reset").contains(operation) || args.size() < 2
                || !string(args, 0).equals("GENERAL")) return false;
        String id = string(args, 1);
        var setting = LunarGlobalSettingsCatalog.settings().stream().filter(value -> value.id().equals(id)
                && List.of("Interface Options", "Cosmetic Options", "Emote Options", "Spray Options").contains(value.section())).findFirst().orElse(null);
        if (setting == null) return false;
        if (args.size() != (operation.equals("update") ? 4 : 3)) throw invalid("Invalid Locker settings arguments");
        if (!globals.enabled(id)) throw new UnsupportedOperationException("Setting requires an unavailable runtime owner: " + id);
        if (operation.equals("reset")) globals.reset(id);
        else globals.update(id, args.get(2).getAsString());
        return true;
    }

    /** Null means another adapter owns the provider. */
    public JsonElement payload(String name, String argument) {
        if (argument != null && !argument.isEmpty()) return null;
        return switch (name) {
            case "cosmetics" -> cosmetics();
            case "outfits" -> {
                JsonObject state = wardrobe.state();
                yield object("outfits", state.get("outfits"), "defaultOutfitId", state.get("defaultOutfitId"),
                        "available", true, "localOnly", true);
            }
            // These original sidebar tabs subscribe on mount even when no matching resources exist.
            case "emotes" -> object("ownedEmotes", array(), "equippedEmotes", array(), "freeLunarPlusEmote", null,
                    "ownsLunarPlusEmote", false, "available", false, "localOnly", true);
            case "sprays" -> object("ownedSprays", array(), "equippedSprays", array(), "freeLunarPlusSpray", null,
                    "ownsLunarPlusSpray", false, "available", false, "localOnly", true);
            case "badges" -> object("ownedBadges", array(), "available", false, "localOnly", true);
            case "savedSkins" -> object("savedSkins", array(), "actual", null, "available", false, "localOnly", true);
            case "styngr" -> object("items", array(), "available", false, "localOnly", true);
            case "lunarPlus" -> object("lunarPlus", object("isLunarPlus", false, "logoColor", "#ffffff", "plusColor", "#000000"),
                    "availableColors", array(), "active", 0, "available", false);
            default -> null;
        };
    }

    public JsonElement action(String provider, String operation, JsonArray args) {
        if (provider.equals("outfits")) return outfitAction(operation, args);
        if (provider.equals("savedSkins") && operation.equals("save")) { arity(args, 0); return JsonNull.INSTANCE; }
        if (!provider.equals("cosmetics")) return null;
        switch (operation) {
            case "toggleCosmetic" -> { arity(args, 1); wardrobe.toggle(id(args, 0)); }
            case "unequipAll" -> { arity(args, 0); wardrobe.unequipAll(); }
            case "requestData" -> { arity(args, 1); return data(id(args, 0)); }
            case "getCosmeticData" -> {
                arity(args, 1); JsonArray result = array();
                WardrobeView view = view(wardrobe.state());
                for (JsonElement value : decoded(args.get(0)).getAsJsonArray()) {
                    int id = integer(value);
                    if (!wardrobe.available(id)) continue;
                    JsonObject item = cosmetic(wardrobe.item(id), view);
                    item.addProperty("owned", false); // Bulk rewards API asks about service ownership, which remains disconnected.
                    result.add(item);
                }
                return result;
            }
            case "previewCosmetics" -> {
                if (args.size() != 1 && args.size() != 2) throw invalid("Expected preview and optional replacement flag");
                boolean conflictsOnly = args.size() == 2 && booleanValue(args.get(1));
                JsonObject request = decoded(args.get(0)).getAsJsonObject();
                JsonArray active = request.getAsJsonArray("active");
                if (active == null || active.size() > 256 || !request.has("preview") || !request.get("preview").isJsonObject())
                    throw invalid("Invalid cosmetic preview");
                JsonArray result = wardrobe.preview(active, request.getAsJsonObject("preview"), conflictsOnly);
                for (JsonElement value : result) {
                    JsonObject reference = value.getAsJsonObject(), source = wardrobe.item(reference.get("id").getAsInt());
                    reference.add("name", source.get("name").deepCopy());
                    reference.add("type", source.get("type").deepCopy());
                }
                return object("cosmetics", result);
            }
            case "setCosmeticFavorite" -> { arity(args, 2); wardrobe.favorite(id(args, 0), booleanValue(args.get(1))); }
            case "markAsSeen" -> {
                arity(args, 1); JsonObject request = decoded(args.get(0)).getAsJsonObject();
                if (!request.has("seen") || !request.get("seen").isJsonArray()) throw invalid("Expected seen cosmetic IDs");
                wardrobe.markSeen(request.getAsJsonArray("seen"));
            }
            case "markAllAsSeen" -> { arity(args, 0); wardrobe.markAllSeen(); }
            case "updateCosmeticOption" -> {
                arity(args, 3); int id = id(args, 0); String key = string(args, 1);
                JsonObject option = findOption(options(id), key);
                if (option == null) throw invalid("Cosmetic setting is not declared by the local source: " + key);
                wardrobe.updateMetadata(id, optionMetadataKey(key), optionValue(option, args.get(2)));
                return data(id);
            }
            case "sync", "updateContext" -> { arity(args, 0); wardrobe.reload(); }
            case "showCosmeticLocker" -> { arity(args, 0); openLocker.run(); }
            default -> { return null; }
        }
        return JsonNull.INSTANCE;
    }

    private JsonElement outfitAction(String operation, JsonArray args) {
        switch (operation) {
            case "add" -> { arity(args, 1); return new JsonPrimitive(wardrobe.addOutfit(string(args, 0))); }
            case "delete" -> { arity(args, 1); wardrobe.deleteOutfit(string(args, 0)); }
            case "setDefault" -> { arity(args, 1); wardrobe.setDefault(string(args, 0)); }
            case "setFavorite" -> { arity(args, 1); wardrobe.favoriteOutfit(string(args, 0)); }
            case "rename" -> { arity(args, 2); wardrobe.rename(string(args, 0), string(args, 1)); }
            default -> { return null; }
        }
        return JsonNull.INSTANCE;
    }

    private JsonObject cosmetics() {
        JsonObject catalog = wardrobe.catalog(), state = wardrobe.state();
        WardrobeView view = view(state);
        JsonArray items = array();
        for (JsonElement value : catalog.getAsJsonArray("items")) items.add(cosmetic(value.getAsJsonObject(), view));
        JsonArray types = catalog.has("types") ? catalog.getAsJsonArray("types").deepCopy() : array();
        normalizeTypes(types);
        return object("ownedCosmetics", items, "types", types, "available", true, "localOnly", true,
                "catalogSource", "local-resources", "serviceEntitlements", false);
    }

    private record WardrobeView(JsonObject metadata, Map<Integer, JsonObject> activeMetadata, Set<Integer> seen, Set<Integer> favorites) { }
    private static WardrobeView view(JsonObject state) {
        Set<Integer> seen = new HashSet<>(), favorites = new HashSet<>();
        for (JsonElement id : state.getAsJsonArray("seen")) seen.add(id.getAsInt());
        for (JsonElement id : state.getAsJsonArray("favorites")) favorites.add(id.getAsInt());
        Map<Integer, JsonObject> metadata = new LinkedHashMap<>();
        for (JsonElement outfit : state.getAsJsonArray("outfits")) {
            if (!outfit.getAsJsonObject().get("id").equals(state.get("defaultOutfitId"))) continue;
            for (JsonElement reference : outfit.getAsJsonObject().getAsJsonArray("cosmetics")) {
                JsonObject value = reference.getAsJsonObject();
                metadata.put(value.get("id").getAsInt(), value.has("metadata") ? value.getAsJsonObject("metadata") : object());
            }
        }
        return new WardrobeView(state.getAsJsonObject("metadata"), metadata, seen, favorites);
    }
    private JsonObject cosmetic(int id) { return cosmetic(wardrobe.item(id), view(wardrobe.state())); }
    private JsonObject cosmetic(JsonObject source, WardrobeView state) {
        JsonObject value = source.deepCopy(); int id = value.get("id").getAsInt();
        for (String key : List.of("tags", "colors", "artistWarnings", "artistErrors")) if (!value.has(key)) value.add(key, array());
        JsonObject metadata = value.has("metadata") && value.get("metadata").isJsonObject() ? value.getAsJsonObject("metadata").deepCopy() : object();
        JsonObject saved = state.activeMetadata.containsKey(id) ? state.activeMetadata.get(id) : state.metadata.getAsJsonObject(Integer.toString(id));
        if (saved != null) for (String key : saved.keySet()) metadata.add(key, saved.get(key).deepCopy());
        value.add("metadata", metadata);
        if (value.has("options")) applyOptionValues(value.getAsJsonArray("options"), metadata);
        value.addProperty("isKnown", state.seen.contains(id));
        value.addProperty("isFavorite", state.favorites.contains(id));
        value.addProperty("isFreeLunarPlus", false); value.addProperty("localOnly", true);
        // No acquired date, gifter or ownership claim is invented from packaged resource presence.
        if (!value.has("grantedAt")) value.addProperty("grantedAt", 0);
        return value;
    }

    private JsonObject data(int id) {
        JsonObject item = cosmetic(id);
        return object("cosmetic", item, "options", item.has("options") ? item.getAsJsonArray("options").deepCopy() : array());
    }
    private JsonArray options(int id) {
        JsonObject item = cosmetic(id);
        return item.has("options") && item.get("options").isJsonArray() ? item.getAsJsonArray("options").deepCopy() : array();
    }
    private static void applyOptionValues(JsonArray options, JsonObject metadata) {
        for (JsonElement value : options) {
            JsonObject option = value.getAsJsonObject(); String id = option.get("id").getAsString();
            String key = optionMetadataKey(id);
            if (metadata.has(key)) {
                option.add("value", metadata.get(key).deepCopy());
                if (option.has("default")) option.addProperty("isDefault", option.get("value").equals(option.get("default")));
            }
            if (option.has("children")) applyOptionValues(option.getAsJsonArray("children"), metadata);
        }
    }
    private static String optionMetadataKey(String id) {
        try { return CosmeticRenderSettings.metadataKeyForOption(id); }
        catch (IllegalArgumentException custom) { return id; }
    }
    private static JsonObject findOption(JsonArray options, String id) {
        for (JsonElement value : options) {
            JsonObject option = value.getAsJsonObject();
            if (option.get("id").getAsString().equals(id)) return option;
            JsonObject found = option.has("children") ? findOption(option.getAsJsonArray("children"), id) : null;
            if (found != null) return found;
        }
        return null;
    }
    private static JsonElement optionValue(JsonObject option, JsonElement value) {
        String type = option.get("type").getAsString();
        if (option.has("isHidden") && option.get("isHidden").getAsBoolean()) throw invalid("Cosmetic setting is hidden");
        return switch (type) {
            case "toggle", "checkbox" -> new JsonPrimitive(booleanValue(value));
            case "slider" -> {
                double numeric;
                try { numeric = Double.parseDouble(value.getAsString()); } catch (RuntimeException invalid) { throw invalid("Expected numeric cosmetic setting"); }
                if (!Double.isFinite(numeric) || option.has("min") && numeric < option.get("min").getAsDouble()
                        || option.has("max") && numeric > option.get("max").getAsDouble()) throw invalid("Cosmetic setting outside range");
                yield new JsonPrimitive(numeric);
            }
            case "dropdown", "radio" -> {
                String selected = value.getAsString(); boolean valid = false;
                for (JsonElement choice : option.getAsJsonArray("choices")) if (choice.getAsJsonObject().get("id").getAsString().equals(selected)) valid = true;
                if (!valid) throw invalid("Unknown cosmetic setting choice");
                yield new JsonPrimitive(selected);
            }
            case "text" -> {
                String text = value.getAsString(); if (text.length() > 1024) throw invalid("Cosmetic setting too long"); yield new JsonPrimitive(text);
            }
            default -> throw invalid("Unsupported source cosmetic setting type: " + type);
        };
    }
    private static void normalizeTypes(JsonArray types) {
        for (JsonElement value : types) {
            JsonObject type = value.getAsJsonObject();
            if (!type.has("children")) type.add("children", array());
            if (!type.has("hasNewItems")) type.addProperty("hasNewItems", false);
            if (!type.has("isShown")) type.addProperty("isShown", true);
            normalizeTypes(type.getAsJsonArray("children"));
        }
    }
    private static JsonElement decoded(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) return value;
        String text = value.getAsString(); if (text.length() > 131072) throw invalid("Cosmetic request too large");
        return JsonParser.parseString(text);
    }
    private static int id(JsonArray args, int index) { int id = integer(args.get(index)); if (id <= 0) throw invalid("Invalid cosmetic ID"); return id; }
    private static int integer(JsonElement value) {
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) throw invalid("Expected numeric cosmetic ID");
        try { return value.getAsBigDecimal().intValueExact(); }
        catch (ArithmeticException invalid) { throw invalid("Expected whole cosmetic ID"); }
    }
    private static boolean booleanValue(JsonElement value) {
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) return value.getAsBoolean();
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() && List.of("true", "false").contains(value.getAsString())) return Boolean.parseBoolean(value.getAsString());
        throw invalid("Expected boolean cosmetic setting");
    }
}
