package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.core.HudSettings;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dev.renderhud.menu.BridgeJson.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuBridgeTest {
    private TestHost host;
    private MenuBridge bridge;

    @BeforeEach void setUp() { host = new TestHost(); bridge = new MenuBridge(host); }

    @Test void originalHomeButtonsReachGameHost() {
        JsonArray buttons = payload("homeButtons", "").getAsJsonObject().getAsJsonArray("buttons");
        assertEquals(3, buttons.size());
        for (JsonElement button : buttons) call("onClick", button.getAsJsonObject().get("id").getAsString());
        call("onClick", "gui.components.btnOptions");
        call("onClick", "game-exit");
        assertEquals(List.of("singleplayer", "multiplayer", "uri:" + MenuBridge.STORE_URL, "options", "quit"), host.actions);
    }

    @Test void homeButtonPayloadsMatchLunarButtonProviderDefaults() {
        JsonArray buttons = payload("homeButtons", "").getAsJsonObject().getAsJsonArray("buttons");
        JsonObject store = buttons.get(2).getAsJsonObject();
        assertEquals(List.of("id", "style", "type", "icon", "defaultPinned"), List.copyOf(store.keySet()));
        assertEquals("secondary", store.get("style").getAsString());
        assertTrue(buttons.get(0).getAsJsonObject().get("defaultPinned").getAsBoolean());

        JsonArray navigation = payload("homeNavigation", "").getAsJsonArray();
        assertEquals(List.of("gui.components.btnMenu", "gui.components.btnOptions", "gui.components.btnLanguage",
                "gui.components.btnRealms"), ids(navigation));
        for (JsonElement button : navigation) {
            JsonObject value = button.getAsJsonObject();
            assertEquals("primary", value.get("style").getAsString());
            assertFalse(value.has("unread") || value.has("notification") || value.has("badge"));
        }
        assertEquals("vanilla", navigation.get(3).getAsJsonObject().get("type").getAsString());
        assertError(call("onClick", "gui.components.btnFabricModMenu"), "unavailable");

        host.modMenu = true;
        JsonArray withModMenu = payload("homeNavigation", "").getAsJsonArray();
        assertEquals(MenuPayloads.NAVIGATION, ids(withModMenu));
        assertEquals("external", withModMenu.get(4).getAsJsonObject().get("type").getAsString());
        call("onClick", "gui.components.btnRealms");
        call("onClick", "gui.components.btnFabricModMenu");
        call("setScreen", "REALMS");
        assertEquals(List.of("realms", "modmenu", "realms"), host.actions);
    }

    @Test void webLinksOpenAndClipboardShowsLunarNotification() {
        call("openUri", "https://www.lunarclient.com/", "INITIATOR_HOME_BUTTON");
        assertError(call("openUri", "javascript:alert(1)"), "unavailable");
        bridge.drainEvents();
        call("copyToClipboard", "text");
        assertEquals(List.of("uri:https://www.lunarclient.com/", "clipboard"), host.actions);
        JsonObject notification = event(bridge.drainEvents(), "data:notification").getAsJsonObject();
        assertEquals("Copied to clipboard!", notification.get("message").getAsString());
        assertEquals("topRight", notification.get("anchor").getAsString());
        assertEquals(2500, notification.get("durationMs").getAsInt());
        assertFalse(notification.has("type"));
    }

    @Test void quickNavigationIsUnsetSoDefaultPinnedApplies() {
        assertFalse(payload("uiState", "").getAsJsonObject().has("quickNavigation"));
        host.state = JsonParser.parseString("{\"quickNavigation\":{\"order\":[\"gui.components.btnMenu\",\"gui.components.btnOptions\","
                + "\"gui.components.btnLanguage\"],\"pinned\":[\"gui.components.btnMenu\",\"gui.components.btnOptions\","
                + "\"gui.components.btnLanguage\"]}}").getAsJsonObject();
        assertFalse(payload(new MenuBridge(host), "uiState").has("quickNavigation"), "Legacy seeded value is dropped");
        host.state = JsonParser.parseString("{\"quickNavigation\":{\"order\":[\"gui.components.btnRealms\"],"
                + "\"pinned\":[]}}").getAsJsonObject();
        assertTrue(payload(new MenuBridge(host), "uiState").has("quickNavigation"), "User choices are kept");
    }

    private static JsonObject payload(MenuBridge other, String name) {
        return JsonParser.parseString(other.dispatch("requestPayload", array(name, "")).getAsString()).getAsJsonObject();
    }

    private static List<String> ids(JsonArray buttons) {
        return buttons.asList().stream().map(button -> button.getAsJsonObject().get("id").getAsString()).toList();
    }

    @Test void originalJniTransportRestoresOnlySchemaDefinedScalarSlots() {
        bridge.dispatchNative("onClick", List.of("gui.components.singleplayer"));
        bridge.dispatchNative("settings", List.of("update", "FEATURE", "enabled", "false", "FPS"));
        assertFalse(host.hud.enabled);
        bridge.dispatchNative("language", List.of("setForceUnicode", "true"));
        assertTrue(host.unicode);
        bridge.dispatchNative("uiState", List.of("setWindowState", "mods", "900", "600", "null", "null", "false", "true"));
        var state = payload("uiState", "").getAsJsonObject().getAsJsonObject("windows").getAsJsonObject("mods");
        assertEquals(900, state.get("width").getAsInt());
        assertFalse(state.get("fullscreen").getAsBoolean());
        assertFalse(state.has("x"));
        assertNotNull(bridge.dispatchNative("requestPayload", List.of("settings")));
        assertEquals("singleplayer", host.actions.getFirst());
    }

    @Test void originalNavigationOpensActualHudAndOriginalSettingsOverlay() {
        call("onClick", "gui.components.btnMenu");
        JsonArray events = bridge.drainEvents();
        assertEquals("/", event(events, "route").getAsJsonObject().get("route").getAsString());
        assertTrue(event(events, "overlay").getAsJsonObject().get("state").getAsBoolean());
        assertEquals("lockerSettings", event(events, "overlay").getAsJsonObject().get("overlay").getAsString());
        call("setActiveRoute", "/hud");
        assertTrue(bridge.drainEvents().isEmpty(), "Router ACK must not loop back into navigation");
        call("onClick", "game-exit");
        assertEquals(List.of("close"), host.actions);
        call("settings", "invokeAction", "GENERAL", "scale", "");
        assertEquals(List.of("close", "editor"), host.actions);
    }

    @Test void installedFpsIsTheOnlyModAndBothOriginalSettingsScopesAreComplete() {
        JsonArray mods = payload("mods", "").getAsJsonObject().getAsJsonArray("details");
        assertEquals(1, mods.size());
        assertEquals("fps", mods.get(0).getAsJsonObject().get("id").getAsString());
        assertTrue(mods.get(0).getAsJsonObject().get("allowed").getAsBoolean());
        JsonObject settings = payload("settings", "").getAsJsonObject();
        assertEquals(1, settings.getAsJsonObject("features").size());
        JsonArray categories = settings.getAsJsonObject("features").getAsJsonArray("FPS");
        JsonArray local = settings.getAsJsonArray("general").get(0).getAsJsonObject().getAsJsonArray("children");
        assertEquals("interfaceOptions", settings.getAsJsonArray("general").get(0).getAsJsonObject().get("id").getAsString());
        assertEquals(FpsSettingsModel.IDS.size(), local.size());
        for (String id : FpsSettingsModel.IDS) {
            JsonObject option = find(categories, id);
            assertNotNull(option);
            for (String key : List.of("id", "name", "type", "value", "default", "isDefault", "isHidden", "children", "badges")) assertTrue(option.has(key), id + ":" + key);
            assertEquals(option, find(local, id));
        }
        JsonObject color = find(categories, "textColor");
        assertEquals("color_picker", color.get("type").getAsString());
        assertEquals("ffffffff", color.get("hex").getAsString());
        assertNotNull(color.getAsJsonObject("chroma").getAsJsonObject("chromaType").getAsJsonArray("choices"));
    }

    @Test void originalSettingsUpdatePersistsAndNotifiesBothScopesAndHudProviders() {
        payload("settings", ""); payload("mods", ""); payload("hudModProperty", "fps");
        assertTrue(call("settings", "update", "FEATURE", "scale", "1.75", "FPS").isJsonNull());
        assertEquals(1.75, host.hud.scale);
        assertEquals(1, host.hudWrites);
        call("invoke", "settings", "update", "GENERAL", "x", "94", "");
        call("settings", "update", "GENERAL", "enabled", "false", "");
        JsonArray events = bridge.drainEvents();
        assertNotNull(event(events, "data:settings"));
        assertNotNull(event(events, "data:mods"));
        assertNotNull(event(events, "data:hudModProperty-fps"));
        assertNotNull(event(events, "renderhud:persisted"));
        JsonArray optionUpdates = event(events, "option:update").getAsJsonArray();
        assertEquals("GENERAL", optionUpdates.get(0).getAsJsonObject().get("scope").getAsString());
        assertEquals("FPS", optionUpdates.get(1).getAsJsonObject().get("id").getAsString());
        assertEquals(94, host.hud.x);
        assertFalse(host.hud.enabled);
        MenuBridge reopened = new MenuBridge(host);
        assertEquals(1.75, JsonParser.parseString(reopened.dispatch("requestPayload", array("hudModProperty", "fps")).getAsString())
                .getAsJsonObject().get("scale").getAsDouble());
    }

    @Test void settingsNormalizeAndResetUsingExistingHudLimits() {
        call("settings", "update", "FEATURE", "scale", "100", "FPS");
        call("settings", "update", "FEATURE", "backgroundWidth", "4", "FPS");
        assertEquals(5, host.hud.scale);
        assertEquals(50, host.hud.backgroundWidth);
        call("settings", "reset", "FEATURE", "scale", "FPS");
        assertEquals(new HudSettings().scale, host.hud.scale);
        int writes = host.hudWrites;
        for (String value : List.of("\"NaN\"", "null", "{}", "{", "1.5", "2147483648")) {
            assertError(call("settings", "update", "FEATURE", "x", value, "FPS"), "invalid_arguments");
        }
        assertError(call("settings", "update", "FEATURE", "enabled", "\"false\"", "FPS"), "invalid_arguments");
        assertError(call("settings", "update", "FEATURE", "background", "false", "FLY"), "invalid_arguments");
        assertEquals(writes, host.hudWrites);
    }

    @Test void colorPatchesUseOriginalHsvOpacityAndArgbHexWithoutAwt() {
        call("settings", "update", "FEATURE", "textColor", "{\"hex\":\"8044aaff\"}", "FPS");
        assertEquals(0x8044AAFF, host.hud.textColor);
        call("settings", "update", "GENERAL", "textColor", "{\"hue\":0,\"saturation\":1,\"brightness\":1,\"opacity\":0.5}", "");
        assertEquals(0x80FF0000, host.hud.textColor);
        call("settings", "update", "GENERAL", "textColor", "{\"chroma\":{\"chroma\":false,\"chromaSpeed\":40,\"chromaType\":\"STATIC\"},\"hue\":0,\"saturation\":1,\"brightness\":1,\"opacity\":0.5}", "");
        assertEquals(0x80FF0000, host.hud.textColor, "Original color clipboard includes the static chroma fields");
        assertError(call("settings", "update", "GENERAL", "textColor", "{\"chroma\":{\"chroma\":true}}", ""), "unavailable");
        assertEquals(0x80FF0000, host.hud.textColor);
        call("settings", "reset", "FEATURE", "textColor", "FPS");
        assertEquals(0xFFFFFFFF, host.hud.textColor);
    }

    @Test void failedPersistenceDoesNotPublishSuccessOrChangeHostSettings() {
        payload("settings", "");
        host.failWrites = true;
        assertError(call("settings", "update", "GENERAL", "scale", "2", ""), "host_failure");
        assertEquals(1, host.hud.scale);
        JsonArray events = bridge.drainEvents();
        assertNull(event(events, "option:update"));
        assertNull(event(events, "renderhud:persisted"));
        assertNotNull(event(events, "data:notification"));
        assertFalse(events.toString().contains("sensitive-path"));
    }

    @Test void languageUsesInstalledHostValuesAndPersistsActualSelection() {
        JsonObject language = payload("language", "").getAsJsonObject();
        assertEquals("en_us", language.get("active").getAsString());
        assertEquals(2, language.getAsJsonArray("available").size());
        call("language", "selectLanguage", "RU_RU");
        call("language", "setForceUnicode", true);
        assertEquals("ru_ru", host.language);
        assertTrue(host.unicode);
        assertNotNull(event(bridge.drainEvents(), "data:language"));
        assertError(call("language", "selectLanguage", "zz_zz"), "invalid_arguments");
        call("language", "resetToDefault");
        assertEquals("en_us", host.language);
        assertEquals(List.of("language:ru_ru", "unicode:true", "language:en_us"), host.actions);
    }

    @Test void originalUiStateArgumentOrderAndNullablePartialUpdatesSurviveReopen() {
        payload("uiState", "");
        call("uiState", "setWindowState", "fps-settings", 900, 600, 25, 35, false, true);
        call("uiState", "setWindowState", "fps-settings", null, null, null, null, null, false);
        call("uiState", "setSortState", "mods", "name");
        call("uiState", "setQuickNavigationState", "{\"order\":[\"gui.components.btnMenu\"],\"pinned\":[\"gui.components.btnMenu\"]}");
        call("settings", "setAdvancedMode", true);
        JsonObject state = payload("uiState", "").getAsJsonObject();
        JsonObject window = state.getAsJsonObject("windows").getAsJsonObject("fps-settings");
        assertEquals(900, window.get("width").getAsInt());
        assertEquals(600, window.get("height").getAsInt());
        assertEquals(25, window.get("x").getAsInt());
        assertFalse(window.get("shown").getAsBoolean());
        assertEquals(state, JsonParser.parseString(new MenuBridge(host).dispatch("requestPayload", array("uiState", "")).getAsString()));
        assertNotNull(event(bridge.drainEvents(), "data:uiState"));
    }

    @Test void providerRefreshTracksRealFpsAndExternalHudChangesAndUnregisterStopsUpdates() {
        JsonObject properties = payload("hudModProperty", "fps").getAsJsonObject();
        assertEquals(140, properties.get("x").getAsDouble());
        assertEquals(92, properties.get("y").getAsDouble());
        payload("hudModMetadata", "fps");
        host.fps = 147; host.hud.x = 81;
        bridge.refresh();
        JsonArray events = bridge.drainEvents();
        assertEquals(147, event(events, "data:hudModMetadata-fps").getAsJsonObject().getAsJsonObject("metadata").get("fps").getAsInt());
        assertEquals(162, event(events, "data:hudModProperty-fps").getAsJsonObject().get("x").getAsDouble());
        bridge.refresh(); assertTrue(bridge.drainEvents().isEmpty());
        call("unregisterPayload", "hudModMetadata", "fps");
        host.fps = 190; bridge.refresh();
        assertTrue(bridge.drainEvents().isEmpty());
        assertTrue(payload("hudModMetadata", "flight").isJsonNull());
    }

    @Test void unsupportedServicesAndUnsafeOperationsNeverBecomeHostCommands() {
        for (String method : List.of("openUri", "exec", "openFile", "accounts", "cosmetics", "friends", "analytics")) {
            assertError(call(method, "file:///private", "arbitrary"), "unavailable");
        }
        assertError(call("setActiveRoute", "javascript:alert(1)"), "unavailable");
        assertError(call("uiState", "setWindowState", "__proto__", 1, 1, 1, 1, false, true), "invalid_arguments");
        assertTrue(host.actions.isEmpty());
        JsonObject bootstrap = bridge.bootstrap();
        assertFalse(bootstrap.toString().contains("accessToken"));
        assertFalse(payload("assetsClient", "").getAsJsonObject().get("available").getAsBoolean());
        assertTrue(payload("conversations", "").getAsJsonObject().getAsJsonArray("threads").isEmpty());
        assertTrue(payload("friends", "").getAsJsonObject().getAsJsonArray("friendRequests").isEmpty());
        assertEquals("CurrentPlayer", payload("accounts", "").getAsJsonObject().getAsJsonObject("selectedAccount").get("username").getAsString());
    }

    @Test void pollingEnvelopeAndDetachedPayloadsRespectOriginalWireTypes() {
        JsonObject reply = bridge.dispatchCommand(object("id", 7, "method", "requestPayload", "args", array("settings", "")));
        assertEquals(7, reply.get("id").getAsInt());
        assertTrue(reply.getAsJsonPrimitive("result").isString());
        JsonObject initial = bridge.bootstrap();
        initial.getAsJsonArray("payloads").get(0).getAsJsonObject().addProperty("name", "mutated");
        assertEquals("metadata", bridge.bootstrap().getAsJsonArray("payloads").get(0).getAsJsonObject().get("name").getAsString());
        call("copyToClipboard", "ordinary text");
        assertEquals("ordinary text", call("getClipboardString").getAsString());
        call("setScreen", "SINGLEPLAYER"); call("setScreen", "MULTIPLAYER"); call("setScreen", "SETTINGS");
        host.mainMenu = false;
        call("setScreen", "NULL");
        assertEquals(List.of("clipboard", "singleplayer", "multiplayer", "options", "close"), host.actions);
    }

    private JsonElement call(String method, Object... args) { return bridge.dispatch(method, array(args)); }
    private JsonElement payload(String name, String argument) { return JsonParser.parseString(call("requestPayload", name, argument).getAsString()); }
    private static void assertError(JsonElement reply, String code) { assertEquals(code, reply.getAsJsonObject().getAsJsonObject("error").get("code").getAsString(), reply.toString()); }
    private static JsonElement event(JsonArray events, String name) {
        for (JsonElement value : events) if (value.getAsJsonObject().get("name").getAsString().equals(name)) return value.getAsJsonObject().get("detail");
        return null;
    }
    private static JsonObject find(JsonArray options, String id) {
        for (JsonElement value : options) {
            JsonObject option = value.getAsJsonObject();
            if (option.get("id").getAsString().equals(id)) return option;
            JsonObject child = find(option.getAsJsonArray("children"), id);
            if (child != null) return child;
        }
        return null;
    }
}
