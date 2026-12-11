package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;
import dev.renderhud.cosmetics.wardrobe.LocalCosmeticCatalog;
import dev.renderhud.cosmetics.wardrobe.LocalWardrobe;
import dev.renderhud.menu.MenuBridge;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.UiStateStore;
import dev.renderhud.menu.WebCosmetics;
import dev.renderhud.menu.WebWaypoints;
import dev.renderhud.deobfuscated.navigation.NavigationModules;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.function.Function;

/** Minecraft operations are deferred until outside the browser's render/callback iteration. */
final class MinecraftMenuHost implements MenuBridge.Host {
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final MenuController menus;
    private final RenderHudClient hud;
    private final WebModuleSettings moduleSettings;
    private final LocalWardrobe wardrobe = new LocalWardrobe(
            FabricLoader.getInstance().getConfigDir().resolve("renderhud-wardrobe.json"), LocalCosmeticCatalog::bundled);
    private final WebCosmetics cosmetics;
    private final NativeModuleSettings.Page lockerSettings;
    final dev.renderhud.deobfuscated.navigation.MarkerWheelHost markerWheel = new dev.renderhud.deobfuscated.navigation.MarkerWheelHost();
    private final WebWaypoints waypoints = new WebWaypoints(NavigationModules::waypointHost, new WebWaypoints.Files() {
        public String importDocument() {
            String path = chooseWaypointFile(false);
            return path == null ? null : NavigationModules.waypointHost().read(path);
        }
        public void exportDocument(String document) {
            String path = chooseWaypointFile(true);
            if (path != null) NavigationModules.waypointHost().export(path, document);
        }
        public String searchDirectory() { return FabricLoader.getInstance().getGameDir().toAbsolutePath().toString(); }
    });
    private final UiStateStore uiStore = new UiStateStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud-ui.json"));
    private JsonObject ui;

    MinecraftMenuHost(MenuController menus, RenderHudClient hud) {
        this.menus = menus;
        this.hud = hud;
        moduleSettings = new WebModuleSettings(id -> {
            Screen parent = parent();
            menus.enqueue(() -> hud.openNativeModuleSettings(id, parent));
        });
        cosmetics = new WebCosmetics(wardrobe, () -> menus.enqueue(() -> menus.bridge().showLocker()));
        lockerSettings = LunarGlobalSettingsPage.create();
        try { ui = uiStore.load(); }
        catch (IOException failure) { ui = new JsonObject(); }
    }

    public String username() { return client.getSession().getUsername(); }
    public String language() { return client.options.language; }
    public String defaultLanguage() { return "en_us"; }
    public List<MenuBridge.Language> languages() {
        return client.getLanguageManager().getAllLanguages().entrySet().stream()
                .map(e -> new MenuBridge.Language(e.getKey(), e.getValue().name(), e.getValue().region())).toList();
    }
    public String minecraftVersion() { return "1.21.4"; }
    public String version() { return FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getMetadata().getVersion().getFriendlyString(); }
    public int fps() { return client.getCurrentFps(); }
    public HudSettings hudSettings() { return hud.settings(); }
    public void persistHudSettings(HudSettings settings) { hud.applyAndSave(settings); }
    public boolean localLockerAvailable() { return true; }
    LocalWardrobe wardrobe() { return wardrobe; }
    public JsonElement webPayload(String name, String argument) {
        JsonElement marker = markerWheel.payload(name, argument);
        if (marker != null) return marker;
        if (name.equals("accounts") && argument.isEmpty()) return accounts();
        JsonElement waypoint = waypoints.payload(name, argument);
        if (waypoint != null) return waypoint;
        JsonElement cosmetic = cosmetics.payload(name, argument);
        if (cosmetic != null) return cosmetic;
        JsonElement modules = moduleSettings.payload(name, argument);
        return name.equals("settings") && argument.isEmpty() && modules != null
                ? WebCosmetics.settings(modules.getAsJsonObject(), lockerSettings) : modules;
    }
    public JsonElement webResult(String provider, String operation, JsonArray args) {
        JsonElement marker = markerWheel.action(provider, operation, args, menus::finishMarkerWheel);
        if (marker != null) return marker;
        JsonElement cosmetic = cosmetics.action(provider, operation, args);
        if (cosmetic != null) return cosmetic;
        return waypoints.action(provider, operation, args);
    }
    public JsonElement webCommand(String method, JsonArray args) { return menus.cosmeticCommand(method, args); }
    private String chooseWaypointFile(boolean save) {
        try (var dialog = new WaypointFileDialog(save)) { return dialog.choose(); }
    }
    private static final class WaypointFileDialog implements AutoCloseable {
        private final java.awt.FileDialog dialog;
        WaypointFileDialog(boolean save) {
            dialog = new java.awt.FileDialog((java.awt.Frame) null, save ? "Export Waypoints" : "Import Waypoints",
                    save ? java.awt.FileDialog.SAVE : java.awt.FileDialog.LOAD);
            dialog.setDirectory(FabricLoader.getInstance().getGameDir().toString());
            dialog.setFile(save ? "waypoints-export.json" : "*.json");
        }
        String choose() {
            dialog.setVisible(true);
            return dialog.getFile() == null ? null : java.nio.file.Path.of(dialog.getDirectory(), dialog.getFile()).toString();
        }
        public void close() { dialog.dispose(); }
    }
    public void confirmWaypointDelete(JsonObject reference) { menus.confirmWaypointDelete(reference); }
    void waypointEntry(dev.lunarmodules.modules.waypoints.Waypoint draft) { waypoints.entry(draft); }
    void leaveWaypoints() { waypoints.leave(); }
    public boolean webAction(String provider, String operation, JsonArray args) {
        return WebCosmetics.settingsAction(provider, operation, args, lockerSettings)
                || moduleSettings.action(provider, operation, args);
    }
    public JsonObject uiState() { return ui.deepCopy(); }
    public void persistUiState(JsonObject state) {
        // The web bridge holds a snapshot while native tabs can update the same file.
        // Retain the last submitted snapshot for the next delta, rather than importing
        // native changes into that baseline and treating the bridge's older copy as edits.
        try { uiStore.saveChanges(ui, state); ui = state.deepCopy(); }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }
    public boolean forceUnicode() { return client.options.getForceUnicodeFont().getValue(); }
    public void setForceUnicode(boolean enabled) {
        client.options.getForceUnicodeFont().setValue(enabled);
        client.options.write();
    }
    public void openSingleplayer() { screen(SelectWorldScreen::new); }
    public void openMultiplayer() {
        if (!client.isMultiplayerEnabled()) throw new UnsupportedOperationException("Multiplayer is disabled for this Minecraft account");
        screen(MultiplayerScreen::new);
    }
    public void openOptions() { screen(parent -> new OptionsScreen(parent, client.options)); }
    public void selectLanguage(String code) {
        client.options.language = code;
        client.getLanguageManager().setLanguage(code);
        client.options.write();
        menus.enqueue(() -> client.reloadResources());
    }
    public void quit() { menus.enqueue(client::scheduleStop); }
    public void closeGui() {
        if (menus.markerWheelActive()) { menus.unmountMarkerWheel(); return; }
        Screen screen = parent();
        menus.enqueue(() -> {
            if (screen instanceof LunarMenuScreen menu) menu.close();
            else if (client.world == null) menus.open(true);
            else client.setScreen(null);
        });
    }
    public void openHudEditor() { screen(parent -> new HudEditorScreen(hud, parent)); }
    public boolean openModBrowser() { menus.enqueue(menus::openModBrowser); return true; }
    public void closeHudSettings() {
        if (client.currentScreen instanceof LunarMenuScreen screen) menus.enqueue(screen::close);
    }
    public void copyToClipboard(String text) { client.keyboard.setClipboard(text); }
    public String clipboard() { return client.keyboard.getClipboard(); }
    public boolean isMainMenu() { return client.world == null; }
    public void setAllowKeybinds(boolean allowed) { hud.setWebKeybindsAllowed(allowed); }
    public void playClickSound() { client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK, 1)); }
    @Override public void playHomeSound(String operation) {
        SoundEvent sound = switch (operation) {
            case "playSound" -> SoundEvent.of(Identifier.of("renderhud", "menu.transition"));
            case "playSuccessSound" -> SoundEvents.ENTITY_FIREWORK_ROCKET_BLAST;
            case "playFailSound" -> SoundEvents.ENTITY_VILLAGER_HURT;
            default -> throw new IllegalArgumentException("Unknown home sound operation");
        };
        client.getSoundManager().play(PositionedSoundInstance.master(sound, 1));
    }
    public boolean modLoaded(String id) { return FabricLoader.getInstance().isModLoaded(id); }
    public void openRealms() {
        if (!client.isRealmsEnabled()) throw new UnsupportedOperationException("Realms is disabled for this Minecraft account");
        screen(RealmsMainScreen::new);
    }
    public void openModMenu() {
        if (!modLoaded("modmenu")) throw new UnsupportedOperationException("Mod Menu is not installed");
        Screen parent = parent();
        menus.enqueue(() -> {
            try {
                Object screen = Class.forName("com.terraformersmc.modmenu.api.ModMenuApi")
                        .getMethod("createModsScreen", Screen.class).invoke(null, parent);
                client.setScreen((Screen) screen);
            } catch (ReflectiveOperationException | LinkageError failure) {
                throw new IllegalStateException("Mod Menu could not open its screen", failure);
            }
        });
    }
    public void openUri(String uri) { Util.getOperatingSystem().open(uri); }

    /** The current Minecraft session is local identity; this does not authenticate any Lunar service. */
    private JsonObject accounts() {
        JsonObject account = new JsonObject();
        account.addProperty("username", username());
        var uuid = client.getSession().getUuidOrNull();
        account.addProperty("uuid", uuid == null ? "" : uuid.toString());
        account.addProperty("localId", "minecraft-session");
        account.addProperty("localOnly", true);
        account.addProperty("loading", false);
        account.addProperty("invalid", false);
        JsonArray accounts = new JsonArray();
        accounts.add(account.deepCopy());
        JsonObject payload = new JsonObject();
        payload.add("accounts", accounts);
        payload.add("selectedAccount", account);
        payload.addProperty("loggingIn", false);
        payload.addProperty("addingAccount", false);
        payload.addProperty("available", false);
        return payload;
    }

    private Screen parent() { return client.currentScreen; }
    private void screen(Function<Screen, Screen> create) {
        Screen parent = parent();
        menus.enqueue(() -> client.setScreen(create.apply(parent)));
    }
}
