package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.core.HudSettings;

import java.util.ArrayList;
import java.util.List;

/** A recording host used only by tests; production receives the actual Minecraft host. */
final class TestHost implements MenuBridge.Host {
    HudSettings hud = new HudSettings();
    JsonObject state = new JsonObject();
    final List<String> actions = new ArrayList<>();
    String language = "en_us", clipboard = "";
    int fps = 83, hudWrites, clicks;
    boolean unicode, mainMenu = true, failWrites, modMenu, nativeMods, localLocker;
    java.util.function.BiFunction<String, String, JsonElement> payloads = (name, argument) -> null;
    WebAction webAction = (provider, operation, args) -> false;
    WebResult webResult = (provider, operation, args) -> null;
    java.util.function.BiFunction<String, JsonArray, JsonElement> webCommand = (method, args) -> null;
    java.util.function.Consumer<String> homeSounds;
    interface WebAction { boolean handle(String provider, String operation, JsonArray args); }
    interface WebResult { JsonElement handle(String provider, String operation, JsonArray args); }
    public String username() { return "CurrentPlayer"; }
    public String language() { return language; }
    public String defaultLanguage() { return "en_us"; }
    public List<MenuBridge.Language> languages() { return List.of(new MenuBridge.Language("en_us", "English", "US"), new MenuBridge.Language("ru_ru", "Русский", "Россия")); }
    public String minecraftVersion() { return "1.21.4"; }
    public String version() { return "Render HUD test"; }
    public int fps() { return fps; }
    public HudSettings hudSettings() { return hud; }
    public void persistHudSettings(HudSettings settings) {
        if (failWrites) throw new RuntimeException("sensitive-path");
        hud = FpsSettingsModel.copy(settings); hudWrites++;
    }
    public JsonObject uiState() { return state; }
    public void persistUiState(JsonObject value) {
        if (failWrites) throw new RuntimeException("sensitive-path");
        state = value.deepCopy();
    }
    public boolean forceUnicode() { return unicode; }
    public void setForceUnicode(boolean value) { unicode = value; actions.add("unicode:" + value); }
    public void openSingleplayer() { actions.add("singleplayer"); }
    public void openMultiplayer() { actions.add("multiplayer"); }
    public void openOptions() { actions.add("options"); }
    public void selectLanguage(String code) { language = code; actions.add("language:" + code); }
    public void quit() { actions.add("quit"); }
    public void closeGui() { actions.add("close"); }
    public void openHudEditor() { actions.add("editor"); }
    public boolean openModBrowser() {
        if (nativeMods) actions.add("native-mods");
        return nativeMods;
    }
    public void copyToClipboard(String value) { clipboard = value; actions.add("clipboard"); }
    public String clipboard() { return clipboard; }
    public boolean isMainMenu() { return mainMenu; }
    public boolean localLockerAvailable() { return localLocker; }
    public void playClickSound() { clicks++; }
    public void playHomeSound(String operation) {
        if (homeSounds == null) MenuBridge.Host.super.playHomeSound(operation);
        else homeSounds.accept(operation);
    }
    public boolean modLoaded(String id) { return modMenu && id.equals("modmenu"); }
    public void openRealms() { actions.add("realms"); }
    public void openModMenu() { actions.add("modmenu"); }
    public void openUri(String uri) { actions.add("uri:" + uri); }
    public JsonElement webPayload(String name, String argument) { return payloads.apply(name, argument); }
    public boolean webAction(String provider, String operation, JsonArray args) { return webAction.handle(provider, operation, args); }
    public JsonElement webResult(String provider, String operation, JsonArray args) { return webResult.handle(provider, operation, args); }
    public JsonElement webCommand(String method, JsonArray args) { return webCommand.apply(method, args); }
}
