package dev.renderhud.menu;

import java.util.ArrayList;
import java.util.List;

/**
 * Original global settings, rather than an FPS/module settings alias.
 *
 * Source: decompiled/render-complete/readable/com/moonsworth/lunar/client/
 * OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/
 * HRIIORRRCCIIHRRIOHOHHIHROCIOHI/{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO,
 * CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC,CIOOHHCHIIHOOIIRRIIHHRCOICOIOC}.java.
 * Constructor values are reset defaults. Bundled profiles contain overrides (for
 * example UHC disables achievements and selects highest lazy chunk loading).
 * Those profiles are deliberately not installed over a user's configuration.
 */
public final class LunarGlobalSettingsCatalog {
    private LunarGlobalSettingsCatalog() { }

    public record Setting(String category, String section, NativeModuleSettings.Option option, Object defaults) {
        public String id() { return option.id(); }

        /** Reject invalid input before any live owner or config file is touched. */
        public Object decode(String encoded) {
            if (encoded == null) throw new IllegalArgumentException("A value is required");
            return switch (option.kind()) {
                case TOGGLE -> {
                    if (!encoded.equals("true") && !encoded.equals("false"))
                        throw new IllegalArgumentException("Choose On or Off");
                    yield Boolean.valueOf(encoded);
                }
                case CHOICE -> {
                    if (!option.choices().contains(encoded)) throw new IllegalArgumentException("Unknown choice: " + encoded);
                    yield encoded;
                }
                case SLIDER -> {
                    double value;
                    try { value = Double.parseDouble(encoded); }
                    catch (NumberFormatException invalid) { throw new IllegalArgumentException("Enter a number", invalid); }
                    if (!Double.isFinite(value) || value < option.min() || value > option.max())
                        throw new IllegalArgumentException("Value must be between " + option.min() + " and " + option.max());
                    if (defaults instanceof Integer) {
                        if (value != Math.rint(value)) throw new IllegalArgumentException("Enter a whole number");
                        yield (int) value;
                    }
                    yield value;
                }
                case COLOR -> {
                    String hex = encoded.startsWith("#") ? encoded.substring(1) : encoded;
                    if (hex.startsWith("0x") || hex.startsWith("0X")) hex = hex.substring(2);
                    if (!hex.matches("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}"))
                        throw new IllegalArgumentException("Use RRGGBB or AARRGGBB");
                    long bits = Long.parseLong(hex, 16);
                    yield (int) (hex.length() == 6 ? bits | 0xff000000L : bits);
                }
                case KEYBIND -> {
                    // The client adapter validates InputUtil translation keys, including mouse bindings.
                    if (!encoded.matches("key\\.(keyboard|mouse)\\.[a-z0-9_.]+"))
                        throw new IllegalArgumentException("Select a keyboard or mouse button");
                    yield encoded;
                }
                default -> throw new IllegalArgumentException("Unsupported global control");
            };
        }

        public String encode(Object value) {
            return option.kind() == NativeModuleSettings.Kind.COLOR
                    ? String.format(java.util.Locale.ROOT, "%08X", ((Number) value).intValue()) : String.valueOf(value);
        }
    }

    private static final List<Setting> SETTINGS = build();
    public static List<Setting> settings() { return SETTINGS; }
    public static Setting setting(String id) {
        return SETTINGS.stream().filter(setting -> setting.id().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown global setting: " + id));
    }

    private static List<Setting> build() {
        List<Setting> result = new ArrayList<>();
        String category = "general", section = "General Options";
        toggle(result, category, section, "advancedMode", "Advanced Mode", false);
        toggle(result, category, section, "borderlessFullscreen", "Borderless Fullscreen", false);
        toggle(result, category, section, "rawMouseInput", "Raw Mouse Input", true);
        toggle(result, category, section, "smartDisconnect", "Smart Disconnect", false);
        toggle(result, category, section, "modernKeybindHandling", "Modern Keybind Handling", false);
        toggle(result, category, section, "keepInventoryCentered", "Keep Inventory Centered", true);
        toggle(result, category, section, "compactMenu", "Compact Menu", false);
        toggle(result, category, section, "noxesiumCustomRenderType", "Noxesium Custom Render Type", false);
        toggle(result, category, section, "fastReloadScreen", "Fast Reload Screen", false);
        toggle(result, category, section, "disableHotbarScrolling", "Disable Hotbar Scrolling", false);
        toggle(result, category, section, "verifyTransfers", "Verify Server Transfers", true);
        choice(result, category, section, "mainMenuStyle", "Main Menu Style", "LUNAR", "LUNAR", "VANILLA");
        toggle(result, category, section, "enableAprilFools", "April Fools Features", true);
        toggle(result, category, section, "enableAnniversary", "Anniversary Features", true);
        section = "HUD Options";
        toggle(result, category, section, "showHudInDebug", "Show HUD in Debug", false);
        toggle(result, category, section, "showHudInShiftTab", "Show HUD in Friends Menu", false);
        toggle(result, category, section, "friendsMenu", "Friends Menu", true);
        toggle(result, category, section, "showInF5", "Show HUD in Third Person", true);
        choice(result, category, section, "useMinecraftScale", "Use Minecraft Scale", "AUTO", "AUTO", "OFF", "MODS", "ALL");
        toggle(result, category, section, "highDPIScale", "High DPI Scale", true);
        section = "Notification Options";
        toggle(result, category, section, "achievements", "Advancements", true);
        toggle(result, category, section, "tutorialHints", "Tutorial Hints", true);
        toggle(result, category, section, "unsecureServer", "Unsecure Server Warning", true);
        toggle(result, category, section, "showNewBubbles", "Show New Indicators", true);
        toggle(result, category, section, "friendOnlineStatus", "Friend Online Notifications", true);
        choice(result, category, section, "popupLocation", "Notification Location", "TOP_RIGHT", "TOP_LEFT", "BOTTOM_LEFT", "TOP_RIGHT", "BOTTOM_RIGHT");
        section = "Resource Pack Options";
        toggle(result, category, section, "transparentBackground", "Transparent Background", false);
        toggle(result, category, section, "packPreviews", "Pack Previews", true);
        slider(result, category, section, "sneakAnimationSpeed", "Sneak Animation Speed", 1.0, 0, 2, .05);
        section = "Mod Options";
        choice(result, category, section, "sortingOptions", "Sort Mods", "CUSTOM", "LAST_MODIFIED", "ALPHABETICAL", "CUSTOM");
        toggle(result, category, section, "searchOptions", "Search Settings", true);
        toggle(result, category, section, "lockMods", "Lock HUD Modules", false);
        section = "Cosmetic Options";
        for (String[] entry : new String[][] {{"renderCosmeticParticles", "Cosmetic Particles"}, {"tabLogo", "Tab Logo"},
                {"nametagLogo", "Nametag Logo"}, {"tabBadge", "Tab Badge"}, {"nametagBadge", "Nametag Badge"},
                {"renderClothCloaks", "Cloth Cloaks"}, {"showCloakOnElytra", "Show Cloak on Elytra"},
                {"scaleHatWithSkinLayer", "Scale Hat with Skin Layer"}})
            toggle(result, category, section, entry[0], entry[1], true);
        choice(result, category, section, "cosmeticRenderMode", "Render Cosmetics For", "EVERYONE", "EVERYONE", "SELF_ONLY", "FRIENDS");
        section = "Emote Options";
        toggle(result, category, section, "renderEmotes", "Render Emotes", true);
        toggle(result, category, section, "renderEmoteParticles", "Emote Particles", true);
        toggle(result, category, section, "useSimpleEmoteModels", "Simple Emote Models", true);
        toggle(result, category, section, "playJams", "Play Jams", true);
        slider(result, category, section, "ownJamsVolume", "Own Jams Volume", .5, 0, 1, .01);
        slider(result, category, section, "jamsOthersVolume", "Other Players' Jams Volume", .3, 0, 1, .01);
        section = "Spray Options";
        toggle(result, category, section, "renderSprays", "Render Sprays", true);
        choice(result, category, section, "sprayRenderMode", "Render Sprays For", "EVERYONE", "EVERYONE", "SELF_ONLY", "FRIENDS");
        section = "Interface Options";
        toggle(result, category, section, "ingameUiTransparency", "In-Game UI Transparency", true);
        slider(result, category, section, "uiScrollSpeed", "UI Scroll Speed", 32, 1, 100, 1);
        toggle(result, category, section, "showUICursors", "Custom UI Cursors", true);
        toggle(result, category, section, "streamerMode", "Streamer Mode", true);
        choice(result, category, section, "streamerModeBehaviour", "Streamer Mode Behavior", "AUTOMATIC", "AUTOMATIC", "ALWAYS_ON");
        toggle(result, category, section, "streamerModeNotification", "Streamer Mode Notification", true);
        section = "Global Color Options";
        color(result, category, section, "hudLayoutColor", "HUD Layout Color", -1);
        color(result, category, section, "textColor", "Text Color", -1);
        color(result, category, section, "borderColor", "Border Color", -1);
        color(result, category, section, "bracketColor", "Bracket Color", -1);
        color(result, category, section, "backgroundColor", "Background Color", 0x6f000000);
        section = "Global Background Options";
        slider(result, category, section, "backgroundHeight", "Background Height", 18, 10, 24, 1);
        slider(result, category, section, "backgroundWidth", "Background Width", 56, 40, 72, 1);
        slider(result, category, section, "borderThickness", "Border Thickness", .5, .5, 3, .05);
        section = "Global Boolean Options";
        toggle(result, category, section, "background", "Background", true);
        toggle(result, category, section, "brackets", "Brackets", true);
        toggle(result, category, section, "border", "Border", false);
        toggle(result, category, section, "textShadow", "Text Shadow", true);
        category = "performance"; section = "Turbo Options";
        toggle(result, category, section, "turboEntityMode", "Turbo Entity Mode", true);
        section = "General Options";
        toggle(result, category, section, "fastNametags", "Fast Nametags", true);
        toggle(result, category, section, "renderRegions", "Render Regions", true);
        choice(result, category, section, "lazyChunkLoading", "Lazy Chunk Loading", "MEDIUM", "NORMAL", "HIGHEST", "HIGH", "MEDIUM", "LOW", "EXTREME_LOW");
        toggle(result, category, section, "hudCaching", "HUD Caching", true);
        toggle(result, category, section, "shouldLimitUnfocusedFps", "Limit Unfocused FPS", true);
        slider(result, category, section, "limitFps", "Unfocused FPS Limit", 30, 15, 300, 1);
        slider(result, category, section, "menuFpsLimit", "Menu FPS Limit", 120, 30, 500, 1);
        toggle(result, category, section, "particlePhysics", "Particle Physics", false);
        section = "Entity Options";
        slider(result, category, section, "entities", "Entity Render Distance", 48, 16, 256, 1);
        slider(result, category, section, "tileEntities", "Block Entity Render Distance", 48, 16, 256, 1);
        category = "controls"; section = "Controls";
        key(result, category, section, "modMenu", "Mod Menu", "key.keyboard.right.shift");
        key(result, category, section, "waypointsKeybind", "Waypoints", "key.keyboard.m");
        key(result, category, section, "dropStack", "Drop Stack Modifier", "key.keyboard.left.control");
        key(result, category, section, "friendMenuKey", "Friends Menu (Shift + Tab)", "key.keyboard.tab");
        section = "Emote Keys";
        key(result, category, section, "emoteWheelKeybind", "Emote Wheel", "key.keyboard.b");
        for (int slot = 1; slot <= 8; slot++) key(result, category, section, "emote" + slot + "Keybind", "Emote " + slot, "key.keyboard.unknown");
        section = "Spray Keys";
        key(result, category, section, "sprayWheelKeybind", "Spray Wheel", "key.keyboard.y");
        for (int slot = 1; slot <= 8; slot++) key(result, category, section, "spray" + slot + "Keybind", "Spray " + slot, "key.keyboard.unknown");
        key(result, category, section, "removeSprayKeybind", "Remove Spray", "key.keyboard.unknown");
        toggle(result, category, section, "sprayAlwaysSnap", "Always Snap Sprays", true);
        key(result, category, section, "spraySnapKeybind", "Snap Spray", "key.keyboard.unknown");
        return List.copyOf(result);
    }

    private static void toggle(List<Setting> result, String category, String section, String id, String label, boolean value) {
        result.add(new Setting(category, section, NativeModuleSettings.Option.toggle(id, label), value));
    }
    private static void slider(List<Setting> result, String category, String section, String id, String label,
                               Number value, double min, double max, double step) {
        result.add(new Setting(category, section, NativeModuleSettings.Option.slider(id, label, min, max, step), value));
    }
    private static void choice(List<Setting> result, String category, String section, String id, String label, String value, String... choices) {
        result.add(new Setting(category, section, NativeModuleSettings.Option.choice(id, label, List.of(choices)), value));
    }
    private static void color(List<Setting> result, String category, String section, String id, String label, int value) {
        result.add(new Setting(category, section, NativeModuleSettings.Option.color(id, label), value));
    }
    private static void key(List<Setting> result, String category, String section, String id, String label, String value) {
        result.add(new Setting(category, section, NativeModuleSettings.Option.keybind(id, label), value));
    }
}
