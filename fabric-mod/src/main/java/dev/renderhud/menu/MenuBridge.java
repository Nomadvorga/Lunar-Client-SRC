package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.renderhud.core.HudSettings;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static dev.renderhud.menu.BridgeJson.*;

/**
 * Minecraft-free dispatcher for the recovered d2f97c UI. All calls, including refresh, must be
 * serialized by the parent on its game thread. Returned JSON is detached from host state.
 * See package documentation for the polling protocol and source evidence.
 */
public final class MenuBridge {
    public record Language(String code, String name, String region) {}

    /** Persistence callbacks must save/apply the supplied snapshot before returning, or throw. */
    public interface Host {
        String username();
        String language();
        String defaultLanguage();
        List<Language> languages();
        String minecraftVersion();
        String version();
        int fps();
        HudSettings hudSettings();
        void persistHudSettings(HudSettings settings);
        JsonObject uiState();
        void persistUiState(JsonObject state);
        boolean forceUnicode();
        void setForceUnicode(boolean enabled);
        void openSingleplayer();
        void openMultiplayer();
        void openOptions();
        void selectLanguage(String code);
        void quit();
        void closeGui();
        void openHudEditor();
        void copyToClipboard(String text);
        String clipboard();
        default boolean isMainMenu() { return true; }
        default double uiScale() { return 1; }
        default void playClickSound() {}
        default void setAllowKeybinds(boolean allowed) {}
        default boolean openModBrowser() { return false; }
        default void closeHudSettings() {}
        default boolean modLoaded(String id) { return false; }
        default void openRealms() { throw new UnsupportedOperationException("Realms is unavailable"); }
        default void openModMenu() { throw new UnsupportedOperationException("Mod Menu is not installed"); }
        /** Only http(s) URIs reach the host; Lunar hands these to the launcher's browser. */
        default void openUri(String uri) { throw new UnsupportedOperationException("External URI opening is disabled"); }
    }

    static final String STORE_URL = "https://store.lunarclient.com";
    /** The quickNavigation value older builds wrote; Lunar leaves it unset so defaultPinned applies. */
    private static final JsonObject LEGACY_NAVIGATION = object(
            "order", array("gui.components.btnMenu", "gui.components.btnOptions", "gui.components.btnLanguage"),
            "pinned", array("gui.components.btnMenu", "gui.components.btnOptions", "gui.components.btnLanguage"));

    private record PayloadKey(String name, String argument) {
        String event() { return "data:" + name + (argument.isEmpty() ? "" : "-" + argument); }
    }

    private final Host host;
    private final Map<PayloadKey, JsonElement> tracked = new LinkedHashMap<>();
    private JsonArray events = new JsonArray();
    private JsonObject uiState;
    private String route = "/home";
    private String overlay = "";

    public MenuBridge(Host host) {
        this.host = Objects.requireNonNull(host);
        uiState = host.uiState() == null ? object() : host.uiState().deepCopy();
        if (!uiState.has("windows")) uiState.add("windows", object());
        if (!uiState.has("sorts")) uiState.add("sorts", object());
        if (LEGACY_NAVIGATION.equals(uiState.get("quickNavigation"))) uiState.remove("quickNavigation");
    }

    /** Native-equivalent result. requestPayload returns a JSON STRING; data events carry OBJECTS. */
    public JsonElement dispatch(String method, JsonArray args) {
        try {
            Objects.requireNonNull(method);
            Objects.requireNonNull(args);
            return dispatchChecked(method, args);
        } catch (UnsupportedOperationException failure) {
            return failure("unavailable", failure.getMessage());
        } catch (IllegalArgumentException | IllegalStateException | NullPointerException failure) {
            return failure("invalid_arguments", "Invalid arguments for " + method);
        } catch (RuntimeException failure) {
            // Do not leak exception messages, paths, or host internals into the web view.
            return failure("host_failure", "The game could not complete " + method);
        }
    }

    /** Original JNI coerces arguments to strings; restore only schema-defined numeric/boolean slots. */
    public String dispatchNative(String method, List<String> values) {
        JsonArray args = new JsonArray();
        values.forEach(args::add);
        if ((method.equals("requestPayload") || method.equals("unregisterPayload")) && args.size() == 1) args.add("");
        if (Set.of("setAllowKeybinds", "setPickingColor").contains(method) && args.size() == 1)
            nativeScalar(args, 0);
        String provider = method;
        int offset = 0;
        if (method.equals("invoke") && args.size() >= 2) { provider = values.getFirst(); offset = 1; }
        if (args.size() > offset) {
            String operation = args.get(offset).getAsString();
            if (provider.equals("uiState") && operation.equals("setWindowState"))
                for (int i = offset + 2; i < args.size(); i++) nativeScalar(args, i);
            if (provider.equals("language") && operation.equals("setForceUnicode")
                    || provider.equals("settings") && operation.equals("setAdvancedMode"))
                if (args.size() > offset + 1) nativeScalar(args, offset + 1);
        }
        JsonElement result = dispatch(method, args);
        return result.isJsonNull() ? null : result.isJsonPrimitive() && result.getAsJsonPrimitive().isString()
                ? result.getAsString() : result.toString();
    }

    private static void nativeScalar(JsonArray args, int index) {
        try {
            String value = args.get(index).getAsString();
            JsonElement parsed = com.google.gson.JsonParser.parseString(value);
            if (parsed.isJsonNull() || parsed.isJsonPrimitive() && !parsed.getAsJsonPrimitive().isString()) args.set(index, parsed);
        } catch (RuntimeException invalid) { /* dispatch will return invalid_arguments */ }
    }

    /** Convenience polling envelope; resolve the matching JS promise with this entire object. */
    public JsonObject dispatchCommand(JsonObject command) {
        if (command == null || !command.has("id") || !command.has("method") || !command.has("args")) {
            return object("id", null, "result", failure("invalid_command", "Expected id, method and args"));
        }
        try {
            return object("id", command.get("id").deepCopy(), "result",
                    dispatch(command.get("method").getAsString(), command.getAsJsonArray("args")));
        } catch (RuntimeException invalid) {
            return object("id", command.get("id").deepCopy(), "result", failure("invalid_command", "Malformed command"));
        }
    }

    /** Inject as window.renderhudBridgeBootstrap before loading bridge.js and the original bundle. */
    public JsonObject bootstrap() {
        JsonArray payloads = new JsonArray();
        for (String name : MenuPayloads.PROVIDERS) payloads.add(object("name", name, "argument", "", "payload", payload(name, "")));
        for (String name : List.of("hudModProperty", "hudModMetadata")) payloads.add(object("name", name, "argument", "fps", "payload", payload(name, "fps")));
        return object("protocol", 1, "route", route, "state", routeState(), "payloads", payloads);
    }

    /** Compare only registered providers, including FPS supplied by the host; queue changed objects. */
    public void refresh() {
        for (var entry : tracked.entrySet()) {
            JsonElement next = payload(entry.getKey().name, entry.getKey().argument);
            if (!next.equals(entry.getValue())) {
                entry.setValue(next.deepCopy());
                emit(entry.getKey().event(), next);
            }
        }
    }

    public JsonArray drainEvents() {
        JsonArray drained = events;
        events = new JsonArray();
        return drained;
    }

    /** Parent-initiated navigation, e.g. opening this screen from a game keybind. */
    public void showHome() { navigate("/home"); }

    /** DriverRoute /language replaces the vanilla language options screen. */
    public void showLanguage() { navigate("/language"); }

    /** Original reusable ca/Fn settings GUI over an empty route, not the diagnostic /hud readout. */
    public void showHudSettings() {
        navigate("/");
        overlay = "lockerSettings";
        emit("overlay", object("overlay", overlay, "state", true, "params", object()));
    }

    private JsonElement dispatchChecked(String method, JsonArray args) {
        switch (method) {
            case "requestPayload" -> {
                arity(args, 2);
                PayloadKey key = new PayloadKey(string(args, 0), string(args, 1));
                JsonElement value = payload(key.name, key.argument);
                tracked.put(key, value.deepCopy());
                return new JsonPrimitive(value.toString());
            }
            case "unregisterPayload" -> {
                arity(args, 2);
                tracked.remove(new PayloadKey(string(args, 0), string(args, 1)));
            }
            case "invoke" -> {
                if (args.size() < 2) throw invalid("Expected provider and operation");
                JsonArray nested = args.deepCopy();
                String provider = string(nested, 0);
                nested.remove(0);
                return provider(provider, nested);
            }
            case "onClick" -> { arity(args, 1); click(string(args, 0)); }
            case "setScreen" -> { arity(args, 1); screen(string(args, 0)); }
            case "setActiveRoute" -> {
                arity(args, 1);
                String next = string(args, 0);
                if (!Set.of("/", "/home", "/home_wrapped", "/hud", "/language").contains(next)) throw unavailable("This route is unavailable");
                // Router acknowledgement, not another route event (prevents navigation feedback loops).
                route = next;
            }
            case "setActiveOverlay" -> {
                arity(args, 1);
                String next = string(args, 0);
                if (!next.equals("lockerSettings")) throw unavailable("Lunar account, social and theme services are unavailable");
                overlay = next;
                emit("overlay", object("overlay", overlay, "state", true, "params", object()));
            }
            case "hideOverlay" -> {
                arity(args, 0);
                boolean settings = overlay.equals("lockerSettings");
                hideOverlay();
                if (settings) host.closeHudSettings();
            }
            case "copyToClipboard" -> {
                arity(args, 1);
                host.copyToClipboard(string(args, 0));
                emit("data:notification", MenuPayloads.notification(null, null, "Copied to clipboard!"));
            }
            case "getClipboardString" -> { arity(args, 0); return json(host.clipboard()); }
            case "playClickSound" -> { arity(args, 0); host.playClickSound(); }
            case "setAllowKeybinds" -> { arity(args, 1); host.setAllowKeybinds(bool(args.get(0))); }
            case "setPickingColor" -> {
                arity(args, 1);
                if (bool(args.get(0))) throw unavailable("Screen color picking is unavailable; use the color controls");
            }
            case "openUri" -> {
                if (args.isEmpty() || args.size() > 2) throw invalid("Expected URI and optional initiator");
                openUri(string(args, 0));
            }
            default -> { return provider(method, args); }
        }
        return JsonNull.INSTANCE;
    }

    private JsonElement provider(String provider, JsonArray args) {
        if (args.isEmpty()) throw invalid("Expected operation");
        String operation = string(args, 0);
        JsonArray values = args.deepCopy();
        values.remove(0);
        switch (provider) {
            case "settings" -> settings(operation, values);
            case "language" -> {
                switch (operation) {
                    case "selectLanguage" -> { arity(values, 1); selectLanguage(string(values, 0)); }
                    case "setForceUnicode" -> { arity(values, 1); host.setForceUnicode(bool(values.get(0))); }
                    case "resetToDefault" -> { arity(values, 0); selectLanguage(host.defaultLanguage()); }
                    default -> throw unavailable("Language operation unavailable");
                }
                refresh();
            }
            case "uiState" -> updateUiState(operation, values);
            case "homeRadio" -> {
                arity(values, 0);
                if (!operation.equals("close")) throw unavailable("Home radio is unavailable");
            }
            default -> throw unavailable("Lunar service or operation unavailable: " + provider);
        }
        return JsonNull.INSTANCE;
    }

    private void settings(String operation, JsonArray args) {
        if (operation.equals("setAdvancedMode")) {
            arity(args, 1);
            JsonObject next = uiState.deepCopy();
            next.addProperty("advancedMode", bool(args.get(0)));
            saveUiState(next);
            return;
        }
        if (!Set.of("update", "reset", "invokeAction").contains(operation)) throw unavailable("No editable keybind in the FPS model");
        arity(args, operation.equals("update") ? 4 : 3);
        String scope = string(args, 0), id = string(args, 1), feature = string(args, args.size() - 1);
        if (!(scope.equals("FEATURE") && feature.equals("FPS") || scope.equals("GENERAL") && feature.isEmpty())) {
            throw invalid("Only local FPS settings are supported");
        }
        if (operation.equals("invokeAction")) {
            if (!id.equals("scale")) throw invalid("Unknown setting action");
            host.openHudEditor();
            return;
        }
        if (id.equals("advancedMode") && scope.equals("GENERAL")) {
            JsonObject next = uiState.deepCopy();
            next.addProperty("advancedMode", !operation.equals("reset") && bool(parse(string(args, 2))));
            saveUiState(next);
            return;
        }
        HudSettings next = FpsSettingsModel.update(host.hudSettings(), id,
                operation.equals("update") ? string(args, 2) : "", operation.equals("reset"));
        host.persistHudSettings(next);
        refresh();
        // Original reducer accepts [{scope,id,option}], with FEATURE ID in id, not the setting ID.
        emit("option:update", array(object("scope", "GENERAL", "id", "", "option", FpsSettingsModel.option(next, id)),
                object("scope", "FEATURE", "id", "FPS", "option", FpsSettingsModel.option(next, id))));
        emit("renderhud:persisted", object("kind", "hud", "setting", id));
    }

    private void updateUiState(String operation, JsonArray args) {
        JsonObject next = uiState.deepCopy();
        switch (operation) {
            case "setWindowState" -> {
                arity(args, 7);
                String id = identifier(string(args, 0));
                JsonObject windows = next.getAsJsonObject("windows");
                JsonObject window = windows.has(id) ? windows.getAsJsonObject(id).deepCopy() : object();
                String[] fields = {"width", "height", "x", "y", "fullscreen", "shown"};
                for (int i = 1; i < 7; i++) {
                    JsonElement value = args.get(i);
                    if (value.isJsonNull()) continue;
                    if (i <= 4) {
                        double n = number(value);
                        if (Math.abs(n) > 100000 || (i <= 2 && n < 0)) throw invalid("Invalid window dimensions");
                    } else bool(value);
                    window.add(fields[i - 1], value.deepCopy());
                }
                windows.add(id, window);
            }
            case "setSortState" -> { arity(args, 2); next.getAsJsonObject("sorts").addProperty(identifier(string(args, 0)), identifier(string(args, 1))); }
            case "setQuickNavigationState" -> {
                arity(args, 1);
                JsonObject state = parse(string(args, 0)).getAsJsonObject();
                for (String key : List.of("order", "pinned")) {
                    if (!state.has(key) || !state.get(key).isJsonArray() || state.getAsJsonArray(key).size() > 64) throw invalid("Invalid navigation state");
                    for (JsonElement id : state.getAsJsonArray(key)) identifier(id.getAsString());
                }
                next.add("quickNavigation", object("order", state.get("order").deepCopy(), "pinned", state.get("pinned").deepCopy()));
            }
            default -> throw unavailable("UI state operation unavailable");
        }
        saveUiState(next);
    }

    private static String identifier(String id) {
        if (!id.matches("[a-zA-Z0-9_.:-]{1,128}") || Set.of("__proto__", "constructor", "prototype").contains(id)) throw invalid("Invalid identifier");
        return id;
    }

    private void saveUiState(JsonObject next) {
        host.persistUiState(next.deepCopy());
        uiState = next;
        refresh();
        emit("renderhud:persisted", object("kind", "uiState"));
    }

    private void selectLanguage(String code) {
        String installed = host.languages().stream().map(Language::code).filter(id -> id.equalsIgnoreCase(code)).findFirst()
                .orElseThrow(() -> invalid("Language is not installed"));
        host.selectLanguage(installed);
    }

    private void openUri(String uri) {
        String scheme = java.net.URI.create(uri).getScheme();
        if (scheme == null || !Set.of("http", "https").contains(scheme.toLowerCase(java.util.Locale.ROOT)))
            throw unavailable("Only web links can be opened");
        host.openUri(uri);
    }

    /** Button onClick runnables from the homeButtons/homeNavigation providers, then game-exit. */
    private void click(String id) {
        switch (id) {
            case "gui.components.singleplayer" -> screen("SINGLEPLAYER");
            case "gui.components.multiplayer" -> screen("MULTIPLAYER");
            case "settings.labels.store" -> { host.playClickSound(); host.openUri(STORE_URL); }
            case "gui.components.btnOptions" -> screen("SETTINGS");
            case "gui.components.btnRealms" -> screen("REALMS");
            case "gui.components.btnLanguage" -> { host.playClickSound(); navigate("/language"); }
            case "gui.components.btnMenu" -> { if (!host.openModBrowser()) showHudSettings(); }
            case "gui.components.btnFabricModMenu" -> {
                if (!host.modLoaded("modmenu")) throw unavailable("Mod Menu is not installed");
                host.playClickSound();
                host.openModMenu();
            }
            case "game-exit" -> { if (host.isMainMenu() && route.equals("/home")) host.quit(); else host.closeGui(); }
            default -> throw unavailable("This menu action is unavailable");
        }
    }

    /** setScreen: NULL on the title screen re-shows home; others play the click sound, then open the vanilla screen. */
    private void screen(String name) {
        if (name.equals("NULL")) {
            if (host.isMainMenu()) navigate("/home"); else host.closeGui();
            return;
        }
        Runnable open = switch (name) {
            case "SINGLEPLAYER" -> host::openSingleplayer;
            case "MULTIPLAYER" -> host::openMultiplayer;
            case "SETTINGS" -> host::openOptions;
            case "REALMS" -> host::openRealms;
            case "LANGUAGE" -> () -> navigate("/language");
            default -> throw unavailable("This game screen is unavailable");
        };
        host.playClickSound();
        open.run();
    }

    private void navigate(String next) {
        hideOverlay();
        route = next;
        emit("route", object("route", route, "state", routeState()));
    }

    private JsonObject routeState() { return object("isMainMenu", host.isMainMenu(), "streaming", false, "creative", false); }

    private void hideOverlay() {
        if (!overlay.isEmpty()) emit("overlay", object("overlay", overlay, "state", false, "params", object()));
        overlay = "";
    }

    private JsonElement payload(String name, String argument) { return MenuPayloads.provide(host, uiState, name, argument); }

    private void emit(String name, JsonElement detail) { events.add(object("name", name, "detail", detail.deepCopy())); }

    private JsonObject failure(String code, String message) {
        emit("data:notification", MenuPayloads.notification("WARNING", "Render HUD", message));
        return object("ok", false, "available", false, "error", object("code", code, "message", message));
    }

    private static UnsupportedOperationException unavailable(String message) { return new UnsupportedOperationException(message); }
}
