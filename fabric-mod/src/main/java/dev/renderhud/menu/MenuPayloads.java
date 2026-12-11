package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonParser;

import static dev.renderhud.menu.BridgeJson.*;

final class MenuPayloads {
    private static final Map<String, JsonObject> DICTIONARIES = new ConcurrentHashMap<>();
    static final List<String> PROVIDERS = List.of("metadata", "language", "accounts", "mods", "settings", "uiState",
            "homeButtons", "homeNavigation", "homeTheme", "homeRadio", "alerts", "blogPosts", "socialMedia", "promotion",
            "outfits", "lunarPlus", "assetsClient", "friends", "hostedWorlds", "conversations", "colors", "skyblock", "waypoints", "player", "markers");

    private MenuPayloads() {}

    static JsonElement provide(MenuBridge.Host host, JsonObject uiState, String name, String argument) {
        JsonElement provided = host.webPayload(name, argument);
        if (provided != null) return provided.deepCopy();
        HudSettings hud = FpsSettingsModel.copy(host.hudSettings());
        if (name.equals("hudModProperty") || name.equals("hudModMetadata")) {
            if (!argument.equals("fps")) return JsonNull.INSTANCE;
            return name.equals("hudModProperty")
                    ? object("x", hud.x * 2.0, "y", hud.y * 2.0, "scale", hud.scale, "position", "top_left")
                    : object("metadata", object("fps", host.fps()));
        }
        if (!argument.isEmpty()) return JsonNull.INSTANCE;
        return switch (name) {
            case "metadata" -> object("lunarInfo", object("branch", "lunar", "fullGitHash", "", "production", false,
                    "minecraftVersionStr", host.minecraftVersion(), "minecraftVersion", 0, "version", host.version(), "scale", host.uiScale(),
                    "uiBranch", "lunar", "uiGitHash", "", "modern", true, "legacy", false));
            case "language" -> language(host);
            // This is the current Minecraft identity, not an authenticated Lunar account.
            case "accounts" -> object("accounts", array(object("username", host.username(), "uuid", "", "localId", "minecraft-session",
                    "localOnly", true, "loading", false, "invalid", false)), "selectedAccount", object("username", host.username(), "uuid", "",
                    "localOnly", true, "loading", false, "invalid", false), "loggingIn", false, "addingAccount", false, "available", false);
            case "mods" -> object("details", array(object("id", "fps", "name", "FPS HUD", "enabled", hud.enabled,
                    "allowed", true, "rewind", false, "categories", array("hud"), "aliases", array("FPS"), "children", array())));
            case "settings" -> settings(hud, uiState);
            case "uiState" -> uiState.deepCopy();
            case "homeButtons" -> object("buttons", array(button("gui.components.singleplayer", 977, "primary", "lunar"),
                    button("gui.components.multiplayer", 973, "primary", "lunar"),
                    button("settings.labels.store", 713, "secondary", "lunar")));
            case "homeNavigation" -> navigation(host);
            case "homeTheme" -> HomeThemeCatalog.payload(uiState);
            case "homeRadio" -> object("currentSong", "", "musicPlaying", false, "volume", 0, "available", false);
            case "alerts" -> object("alerts", array(), "dismissed", array());
            case "blogPosts" -> object("blogPosts", array());
            case "socialMedia" -> object("connected", false, "socials", array(), "available", false);
            case "promotion" -> object("promotions", array(), "pendingRewards", array(), "available", false);
            case "outfits" -> object("outfits", array(), "defaultOutfitId", "", "available", false);
            case "lunarPlus" -> object("lunarPlus", object("isLunarPlus", false, "logoColor", "#ffffff", "plusColor", "#000000"), "available", false);
            case "assetsClient" -> object("state", "disconnected", "cosmeticState", "disconnected", "coins", 0,
                    "onlineStatus", "OFFLINE", "admin", false, "allowFriendRequests", false, "statusDetails", "Lunar services unavailable",
                    "lastSeenVisibility", "LAST_SEEN_VISIBILITY_NOONE", "incomingGiftPrivacy", "INCOMING_GIFT_PRIVACY_NOONE",
                    "cosmeticOwnershipVisibility", "COSMETIC_OWNERSHIP_VISIBILITY_NOONE", "available", false);
            case "friends" -> object("friends", array(), "friendRequests", array(), "available", false);
            case "hostedWorlds" -> object("players", array(), "isHostingWorld", false, "isInSomeonesHostedWorld", false,
                    "whitelistedUUIDs", array(), "title", "", "description", "", "available", false);
            case "conversations" -> object("available", false, "service", object("participantLimit", 0, "totalConversations", 0,
                    "maxMessageLength", 0, "stickerPacks", array(), "emojiCategories", array()), "threads", array());
            case "colors" -> object("colors", favoriteColors(uiState));
            case "skyblock" -> object("spiritLeap", object("defaultMapView", "MAP"), "isOnSkyBlock", false, "locationId", "NONE", "locations", array());
            case "waypoints" -> object("waypoints", object(), "groups", array(), "server", "", "loadedWorld", "",
                     "knownDimensions", object(), "activeSortIndex", 0, "available", false);
            case "player" -> JsonNull.INSTANCE;
            default -> JsonNull.INSTANCE;
        };
    }

    static JsonObject settings(HudSettings hud, JsonObject uiState) {
        JsonArray feature = FpsSettingsModel.categories(hud);
        JsonArray local = new JsonArray();
        for (JsonElement category : feature) for (JsonElement option : category.getAsJsonObject().getAsJsonArray("children")) local.add(option.deepCopy());
        boolean advanced = uiState.has("advancedMode") && uiState.get("advancedMode").getAsBoolean();
        return object("general", array(FpsSettingsModel.category("interfaceOptions", "FPS HUD", local),
                        object("id", "advancedMode", "name", "Advanced mode", "type", "toggle", "value", advanced,
                                "default", false, "isDefault", !advanced, "isHidden", false, "children", array(), "badges", array())),
                "controls", array(), "performance", array(), "rewind", array(), "features", object("FPS", feature));
    }

    static JsonArray favoriteColors(JsonObject uiState) {
        JsonElement colors = uiState.get("favoriteColors");
        return colors != null && colors.isJsonArray() ? colors.getAsJsonArray().deepCopy() : array();
    }

    /** Original colors.add/remove receive the same JSON patch that Ny sends to a color setting. */
    static JsonObject favoriteColor(JsonObject patch) {
        JsonObject color = patch.deepCopy();
        JsonElement chromaValue = color.remove("chroma");
        HudSettings decoded = FpsSettingsModel.update(new HudSettings(), "textColor", color.toString(), false);
        JsonObject result = FpsSettingsModel.option(decoded, "textColor");
        result.addProperty("id", "favoriteColor");
        JsonObject chroma = chromaValue == null ? object() : chromaValue.getAsJsonObject();
        for (String key : chroma.keySet())
            if (!List.of("chroma", "chromaSpeed", "chromaType").contains(key)) throw invalid("Unknown chroma field");
        boolean animated = chroma.has("chroma") && bool(chroma.get("chroma"));
        double speed = chroma.has("chromaSpeed") ? number(chroma.get("chromaSpeed")) : 40;
        if (speed < 1 || speed > 100 || speed != Math.rint(speed)) throw invalid("Invalid chroma speed");
        String type = chroma.has("chromaType") ? string(array(chroma.get("chromaType")), 0) : "WAVE";
        if (!type.matches("[a-zA-Z0-9_.:-]{1,128}")) throw invalid("Invalid chroma type");
        result.add("chroma", object("chroma", object("value", animated),
                "chromaSpeed", object("value", (int) speed, "min", 1, "max", 100),
                "chromaType", object("value", type, "choices", array(object("id", type, "name", type)))));
        return result;
    }

    /**
     * Lunar's homeNavigation order. Locker is supplied by the local wardrobe host.
     * Satellite, Rewind, ReplayMod and Flashback need services or separate integrations.
     */
    static final List<String> NAVIGATION = List.of("gui.components.btnMenu", "gui.components.btnOptions",
            "gui.components.btnLanguage", "gui.components.btnRealms", "gui.components.btnFabricModMenu");

    private static JsonArray navigation(MenuBridge.Host host) {
        JsonArray buttons = array(button("gui.components.btnMenu", "icons/mainmenu/logo.svg", "primary", "lunar"));
        if (host.localLockerAvailable())
            buttons.add(button("gui.components.btnLocker", "icons/mainmenu/cosmetics.svg", "primary", "lunar"));
        buttons.add(button("gui.components.btnOptions", "icons/mainmenu/cog.svg", "primary", "vanilla"));
        buttons.add(button("gui.components.btnLanguage", "icons/mainmenu/globe.svg", "primary", "lunar"));
        buttons.add(button("gui.components.btnRealms", "icons/mainmenu/gem.svg", "primary", "vanilla"));
        if (host.modLoaded("modmenu"))
            buttons.add(button("gui.components.btnFabricModMenu", "icons/mainmenu/modmenu.svg", "primary", "external"));
        return buttons;
    }

    /** ButtonProvider.provide(): unread/notification/badge are only written when set. */
    private static JsonObject button(String id, Object icon, String style, String type) {
        return object("id", id, "style", style, "type", type, "icon", icon, "defaultPinned", true);
    }

    static JsonObject notification(String type, String title, String message) {
        JsonObject result = new JsonObject();
        if (type != null) result.addProperty("type", type);
        result.addProperty("anchor", "topRight");
        result.addProperty("durationMs", 2500L);
        result.addProperty("title", title);
        result.addProperty("message", message);
        return result;
    }

    private static JsonObject language(MenuBridge.Host host) {
        JsonArray available = new JsonArray();
        for (MenuBridge.Language language : host.languages()) available.add(object("code", language.code(), "name", language.name(),
                "region", language.region(), "lunarSupported", false));
        JsonObject english = object("gui", object("components", object("singleplayer", "Singleplayer", "multiplayer", "Multiplayer",
                "btnMenu", "Mods", "btnOptions", "Options", "btnLanguage", "Language", "languageSelectorTitle", "Language",
                "languages", "Languages", "selected", "Selected", "resetToDefault", "Reset to default", "search", "Search")),
                "settings", object("forceUnicode", "Force Unicode font", "forceUnicodeDescription", "Use the game's Unicode font"));
        JsonObject fallback = dictionary("en_US", english);
        String local = host.language().equalsIgnoreCase("ru_ru") ? "ru_RU" : "en_US";
        return object("active", host.language(), "default", host.defaultLanguage(), "forceUnicode", host.forceUnicode(),
                "available", available, "lang", dictionary(local, fallback), "defaultLang", fallback);
    }

    private static JsonObject dictionary(String language, JsonObject fallback) {
        return DICTIONARIES.computeIfAbsent(language, code -> {
            try (var in = MenuPayloads.class.getResourceAsStream("/assets/renderhud/web/lang/" + code + ".json")) {
                return in == null ? fallback.deepCopy() : JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
            } catch (java.io.IOException | RuntimeException failure) { return fallback.deepCopy(); }
        }).deepCopy();
    }
}
