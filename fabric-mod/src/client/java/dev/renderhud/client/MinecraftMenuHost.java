package dev.renderhud.client;

import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.MenuBridge;
import dev.renderhud.menu.UiStateStore;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsMainScreen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;

/** Minecraft operations are deferred until outside the browser's render/callback iteration. */
final class MinecraftMenuHost implements MenuBridge.Host {
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final MenuController menus;
    private final RenderHudClient hud;
    private final UiStateStore uiStore = new UiStateStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud-ui.json"));
    private JsonObject ui;

    MinecraftMenuHost(MenuController menus, RenderHudClient hud) {
        this.menus = menus;
        this.hud = hud;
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
    public JsonObject uiState() { return ui.deepCopy(); }
    public void persistUiState(JsonObject state) {
        try { uiStore.save(state); ui = state.deepCopy(); }
        catch (IOException failure) { throw new UncheckedIOException(failure); }
    }
    public boolean forceUnicode() { return client.options.getForceUnicodeFont().getValue(); }
    public void setForceUnicode(boolean enabled) {
        client.options.getForceUnicodeFont().setValue(enabled);
        client.options.write();
    }
    public void openSingleplayer() { screen(new SelectWorldScreen(parent())); }
    public void openMultiplayer() {
        if (!client.isMultiplayerEnabled()) throw new UnsupportedOperationException("Multiplayer is disabled for this Minecraft account");
        screen(new MultiplayerScreen(parent()));
    }
    public void openOptions() { screen(new OptionsScreen(parent(), client.options)); }
    public void selectLanguage(String code) {
        client.options.language = code;
        client.getLanguageManager().setLanguage(code);
        client.options.write();
        menus.enqueue(() -> client.reloadResources());
    }
    public void quit() { menus.enqueue(client::scheduleStop); }
    public void closeGui() { menus.enqueue(() -> { if (client.world == null) menus.open(true); else client.setScreen(null); }); }
    public void openHudEditor() { screen(new HudEditorScreen(hud, parent())); }
    public boolean openModBrowser() { menus.enqueue(menus::openModBrowser); return true; }
    public void closeHudSettings() {
        if (client.currentScreen instanceof LunarMenuScreen screen) menus.enqueue(screen::close);
    }
    public void copyToClipboard(String text) { client.keyboard.setClipboard(text); }
    public String clipboard() { return client.keyboard.getClipboard(); }
    public boolean isMainMenu() { return client.world == null; }
    public void playClickSound() { client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK, 1)); }
    public boolean modLoaded(String id) { return FabricLoader.getInstance().isModLoaded(id); }
    public void openRealms() { screen(new RealmsMainScreen(parent())); }
    public void openModMenu() {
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
    private Screen parent() { return client.currentScreen; }
    private void screen(Screen screen) { menus.enqueue(() -> client.setScreen(screen)); }
}
