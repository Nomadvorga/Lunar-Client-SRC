package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.waypoints.Json;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointImporters;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.lunarmodules.modules.waypoints.Waypoints;
import dev.renderhud.deobfuscated.navigation.WaypointCatalogModel;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.util.List;
import java.util.UUID;

import static dev.renderhud.menu.BridgeJson.*;
import static org.junit.jupiter.api.Assertions.*;

class WebWaypointsTest {
    @Test void externalImportSearchPublishesRecoveredDecoderResultsWithoutAddingUntilSelectionSave() {
        var host = new Host();
        var web = new WebWaypoints(() -> host, new WebWaypoints.Files() {
            public String importDocument() { return null; }
            public void exportDocument(String document) { }
            public String searchDirectory() { return "test-game-directory"; }
        });
        var recorder = new TestHost(); var bridge = bridge(web, recorder);
        assertEquals(WaypointImporters.NAMES.size(), web.payload("waypointModImport", "").getAsJsonArray().size());
        bridge.dispatch("waypointModImport", array("searchForWaypoints"));
        var results = bridge.drainEvents().asList().stream()
                .map(JsonElement::getAsJsonObject).filter(event -> event.get("name").getAsString().equals("waypoints:searchResult")).toList();
        assertEquals(WaypointImporters.NAMES.size(), results.size());
        assertEquals(WaypointImporters.Format.values().length, host.discoveries);
        var decoded = results.stream().map(event -> event.getAsJsonObject("detail"))
                .filter(result -> result.get("name").getAsString().equals("JourneyMap")).findFirst().orElseThrow().getAsJsonObject("decoded");
        assertFalse(decoded.getAsJsonObject("context").isEmpty()); assertTrue(host.manager.waypoints.isEmpty());
        web.action("waypointImportExport", "saveImportedWaypoints", array(decoded.get("waypoints").toString()));
        assertEquals("From JourneyMap", host.manager.waypoints.iterator().next().name);
    }
    @Test void routeBootstrapAndEscapePreserveStandaloneParentEvenAtTitleScreen() {
        var host = new Host(); var web = new WebWaypoints(() -> host); var recorder = new TestHost();
        var bridge = bridge(web, recorder);
        JsonObject ref = object("server", "mp:opaque:25565", "world", "world:opaque", "name", "Base");
        bridge.showWaypoint(ref, object("x", 12, "y", 84, "z", 50, "world", object("name", "world:opaque")));
        JsonObject boot = bridge.bootstrap();
        assertEquals("/configure_waypoint", boot.get("route").getAsString());
        assertEquals(ref, boot.getAsJsonObject("state").getAsJsonObject("waypoint"));
        assertFalse(bridge.escape(), "Native screen must get Escape and restore its original parent even without a world");
        bridge.dispatch("setScreen", array("NULL"));
        assertEquals(List.of("close"), recorder.actions);
        bridge.showNavigator(false);
        assertFalse(bridge.bootstrap().getAsJsonObject("state").get("enabled").getAsBoolean());
        assertTrue(bridge.bootstrap().getAsJsonObject("state").get("locked").getAsBoolean());
    }

    @Test void originalJniProviderReturnsColorAndPublishesRealSavedData() {
        var host = new Host(); var web = new WebWaypoints(() -> host); var recorder = new TestHost();
        var bridge = bridge(web, recorder);
        var color = JsonParser.parseString(bridge.dispatchNative("waypointUtility", List.of("requestColor"))).getAsJsonObject();
        assertTrue(color.getAsJsonObject("chroma").getAsJsonObject("chroma").has("value"));
        bridge.dispatch("requestPayload", array("waypoints", "")); bridge.drainEvents();
        var create = save(host.playerLocation(), "Native saved"); create.set(0, json(""));
        var nativeArgs = new java.util.ArrayList<String>(); nativeArgs.add("addWaypoint");
        create.forEach(arg -> nativeArgs.add(arg.getAsString()));
        assertNull(bridge.dispatchNative("waypoints", nativeArgs));
        assertEquals(1, host.manager.waypoints.size());
        assertTrue(bridge.drainEvents().asList().stream().anyMatch(event -> event.getAsJsonObject().get("name").getAsString().equals("data:waypoints")));
    }

    @Test void failedStandaloneSaveDoesNotRunItsImmediateCloseCallback() {
        var host = new Host(); var web = new WebWaypoints(() -> host); var recorder = new TestHost();
        Waypoint value = host.local("Base"); host.manager.waypoints.addAll(List.of(value, host.local("Taken")));
        var bridge = bridge(web, recorder); bridge.showWaypoint(object("server", value.server, "world", value.world, "name", value.name), null);
        JsonArray request = array("waypoints", "addWaypoint"); save(value, "Taken").forEach(request::add);
        JsonElement result = bridge.dispatch("invoke", request);
        assertFalse(result.getAsJsonObject().get("ok").getAsBoolean());
        bridge.dispatch("setScreen", array("NULL")); assertTrue(recorder.actions.isEmpty());
        bridge.dispatch("setScreen", array("NULL")); assertEquals(List.of("close"), recorder.actions);
        assertEquals("Base", value.name);
    }

    private static MenuBridge bridge(WebWaypoints web, TestHost recorder) {
        MenuBridge.Host host = (MenuBridge.Host) java.lang.reflect.Proxy.newProxyInstance(MenuBridge.Host.class.getClassLoader(),
                new Class<?>[]{MenuBridge.Host.class}, (proxy, method, args) -> {
                    if (method.getName().equals("webResult")) return web.action((String) args[0], (String) args[1], (JsonArray) args[2]);
                    if (method.getName().equals("webPayload")) return web.payload((String) args[0], (String) args[1]);
                    return method.invoke(recorder, args);
                });
        return new MenuBridge(host);
    }
    @Test void originalPayloadHasRealEntriesGroupsPlayerAndNestedPickerOptions() {
        var host = new Host(); var web = new WebWaypoints(() -> host);
        Waypoint waypoint = host.local("Base"); host.manager.waypoints.add(waypoint);
        Waypoint.Group group = new Waypoint.Group(UUID.randomUUID(), System.currentTimeMillis());
        group.name = "Bases"; group.server = waypoint.server; group.renderConfig = new Waypoint.RenderConfig();
        host.manager.groups.add(group); waypoint.group = group;
        var payload = web.payload("waypoints", "").getAsJsonObject();
        JsonObject value = payload.getAsJsonObject("waypoints").getAsJsonObject(waypoint.server).getAsJsonObject(waypoint.world).getAsJsonObject("Base");
        assertEquals(group.id.toString(), value.get("groupId").getAsString());
        assertEquals("today", value.get("addedAt").getAsString());
        JsonObject color = value.getAsJsonObject("renderConfig").getAsJsonObject("color");
        assertEquals(40, color.getAsJsonObject("chroma").getAsJsonObject("chromaSpeed").get("value").getAsInt());
        assertEquals(2, color.getAsJsonObject("chroma").getAsJsonObject("chromaType").getAsJsonArray("choices").size());
        assertEquals("minecraft:overworld", web.payload("player", "").getAsJsonObject().get("dimensionKey").getAsString());
        value.addProperty("name", "Detached");
        assertEquals("Base", waypoint.name);
    }

    @Test void saveUsesCatalogDraftAndRetainsOriginalIdentityAndUnsupportedMetadata() {
        var host = new Host(); var web = new WebWaypoints(() -> host);
        Waypoint value = host.local("Base"); host.manager.waypoints.add(value);
        value.skyBlockWaypoint = true; value.skyBlockLocation = Waypoint.SkyBlock.GARDEN;
        value.renderConfig.icon("PI_DANGER_SKULL_SOLID");
        value.dimension = 77; value.customDimensionKey = "example:moon";
        JsonArray args = save(value, "Renamed"); args.set(4, json("77"));
        args.set(7, json(false)); args.set(8, json(false)); args.set(9, json(true)); args.set(10, json(false));
        assertTrue(web.action("waypoints", "addWaypoint", args).isJsonNull());
        assertSame(value, host.manager.waypoints.iterator().next());
        assertEquals("Renamed", value.name); assertEquals(12.25, value.location.x());
        assertEquals("example:moon", value.customDimensionKey); assertEquals(77, value.dimension);
        assertEquals(Waypoint.SkyBlock.GARDEN, value.skyBlockLocation); assertTrue(value.skyBlockWaypoint);
        assertEquals("PI_DANGER_SKULL_SOLID", value.renderConfig.icon());
        assertFalse(value.renderConfig.showText); assertFalse(value.renderConfig.showBeam);
        assertTrue(value.renderConfig.highlightBlock); assertFalse(value.renderConfig.showDistance);
        assertEquals(0xff00ff00, value.renderConfig.color.value); assertTrue(value.renderConfig.color.chroma);
        assertEquals(55, value.renderConfig.color.chromaSpeed); assertEquals(1, host.saves);
    }

    @Test void invalidAndServerControlledSavesLeaveLiveObjectsUnchanged() {
        var host = new Host(); var web = new WebWaypoints(() -> host);
        Waypoint value = host.local("Base"), duplicate = host.local("Taken");
        host.manager.waypoints.addAll(List.of(value, duplicate));
        assertThrows(IllegalArgumentException.class, () -> web.action("waypoints", "addWaypoint", save(value, "Taken")));
        assertEquals("Base", value.name); assertEquals(1, value.location.x()); assertEquals(0, host.saves);
        value.handledByServer = true;
        assertThrows(IllegalStateException.class, () -> web.action("waypoints", "addWaypoint", save(value, "Changed")));
        assertThrows(IllegalStateException.class, () -> web.action("waypoints", "deleteWaypoint", array(value.server, value.world, value.name)));
        assertThrows(IllegalStateException.class, () -> web.action("waypoints", "toggleVisibility", array(value.server, value.world, value.name)));
        assertEquals("Base", value.name); assertTrue(value.visible); assertTrue(host.manager.waypoints.contains(value));
    }

    @Test void canceledCatalogDraftNeverChangesManagerAndCreatingUsesRealHostAdd() {
        var host = new Host(); var model = new WaypointCatalogModel(host);
        Waypoint value = host.local("Base"); host.manager.waypoints.add(value);
        var draft = model.editor(value); draft.update("name", "Discarded"); draft.update("x", "900");
        assertEquals("Base", value.name); assertEquals(1, value.location.x());
        var web = new WebWaypoints(() -> host);
        JsonArray create = save(host.playerLocation(), "New"); create.set(0, json(""));
        web.action("waypoints", "addWaypoint", create);
        assertEquals(2, host.manager.waypoints.size()); assertEquals(1, host.adds); assertEquals(1, host.saves);
    }

    @Test void groupsKeepIdentityAndCanBeRemovedWithoutRemovingMembers() {
        var host = new Host(); var web = new WebWaypoints(() -> host);
        web.action("waypointGroup", "createWaypointGroup", array("Bases", "PI_DANGER_SKULL_SOLID", true, false, true, true, false, patch().toString()));
        Waypoint.Group group = host.manager.groups.iterator().next();
        assertEquals("PI_DANGER_SKULL_SOLID", group.renderConfig.icon()); assertFalse(group.renderConfig.showText);
        Waypoint value = host.local("Base"); host.manager.waypoints.add(value);
        web.action("waypointGroup", "setWaypointGroup", array(value.server, value.world, value.name, group.id.toString()));
        assertSame(group, value.group);
        web.action("waypointGroup", "updateWaypointGroup", array(group.id.toString(), "Renamed", "PI_MAP_PIN_SOLID", false, true, false, false, true, patch().toString()));
        assertSame(group, value.group); assertEquals("Renamed", group.name); assertFalse(group.renderOptionsOverrideMembers);
        web.action("waypointGroup", "deleteWaypointGroup", array(group.id.toString(), "false"));
        assertNull(value.group); assertTrue(host.manager.waypoints.contains(value)); assertTrue(host.manager.groups.isEmpty());
    }

    @Test void importPreviewIsDetachedAndSelectionRetainsGroupsDimensionsAndConnectionIdentity() {
        var host = new Host(); var web = new WebWaypoints(() -> host);
        Waypoint value = host.local("Imported"); value.dimension = 42; value.customDimensionKey = "example:moon";
        value.server = "mp:other.example:25565"; value.world = "opaque:world";
        Waypoint.Group group = new Waypoint.Group(UUID.randomUUID(), value.addedAtMs);
        group.name = "Remote"; group.server = value.server; group.renderConfig = new Waypoint.RenderConfig(); value.group = group;
        host.clipboard = Json.write(Json.map("version", WaypointManager.VERSION, "waypoints", host.manager.encode(List.of(value)),
                "groups", Json.map(group.id.toString(), group.save())));
        var preview = web.action("waypointImportExport", "importWaypointsFromClipboard", array()).getAsJsonObject();
        assertTrue(host.manager.waypoints.isEmpty()); assertTrue(host.manager.groups.isEmpty());
        var context = preview.getAsJsonObject("context").getAsJsonObject(value.server).getAsJsonObject(value.world).getAsJsonObject(value.name);
        assertEquals("example:moon", context.get("dimensionKey").getAsString());
        web.action("waypointImportExport", "saveImportedWaypoints", array(preview.getAsJsonObject("waypoints").toString()));
        Waypoint imported = host.manager.waypoints.iterator().next();
        assertEquals(value.server, imported.server); assertEquals(value.world, imported.world);
        assertEquals("example:moon", imported.customDimensionKey); assertEquals(group.id, imported.group.id);
        assertSame(host.manager.groups.iterator().next(), imported.group);
        web.action("waypointImportExport", "copyWaypoints", array(array(object("server", imported.server, "world", imported.world, "name", imported.name)).toString()));
        assertTrue(JsonParser.parseString(host.clipboard).getAsJsonObject().getAsJsonObject("groups").has(group.id.toString()));
    }

    static JsonArray save(Waypoint value, String name) {
        return array(value.name, name, object("x", 12.25, "y", 84.7, "z", -5.5, "world", object("name", value.world)).toString(),
                value.server, Integer.toString(value.dimension), "", value.renderConfig.iconOrdinal(), true, true, false, true, "NONE", patch().toString());
    }
    static JsonObject patch() { return object("hue", 1d / 3, "saturation", 1, "brightness", 1, "opacity", 1,
            "chroma", object("chroma", true, "chromaSpeed", 55, "chromaType", "WAVE")); }

    static final class Host implements WaypointCatalogModel.Host {
        final WaypointManager manager = new WaypointManager(new Services());
        final Waypoints.Settings settings = new Waypoints.Settings();
        int saves, adds, discoveries; String clipboard = "";
        Waypoint local(String name) {
            Waypoint value = new Waypoint(name, new Waypoint.Vec3(1, 70, 3), "world:opaque", "sp:save-path", System.currentTimeMillis());
            value.handledByServer = false; value.dimension = 0; value.customDimensionKey = "minecraft:overworld";
            value.renderConfig = new Waypoint.RenderConfig(); value.renderConfig.color.value = 0xff8be6d3; return value;
        }
        public WaypointManager manager() { return manager; } public Waypoints.Settings settings() { return settings; }
        public Waypoint playerLocation() { return local("Waypoint"); } public String currentServer() { return "sp:save-path"; }
        public void requireWritable() { } public boolean add(Waypoint value) { adds++; return manager.waypoints.add(value); }
        public void persistWaypoints() { saves++; } public void settingsChanged() { }
        public String clipboard() { return clipboard; } public void clipboard(String value) { clipboard = value; }
        public String read(String path) { throw new UnsupportedOperationException(); }
        public void export(String path, String value) { throw new UnsupportedOperationException(); }
        public List<Waypoint> external(WaypointImporters.Format format, String path, String context) {
            assertEquals("test-game-directory", path); discoveries++;
            return format == WaypointImporters.Format.JOURNEYMAP ? List.of(local("From JourneyMap")) : List.of();
        }
    }
    static final class Services implements WaypointManager.Services {
        public String read(String path) { throw new UnsupportedOperationException(); }
        public boolean exists(String path) { return false; } public boolean create(String path) { return false; }
        public void write(String path, String json) { throw new UnsupportedOperationException(); }
        public boolean saveBlocked() { return true; } public boolean worldMatches(String world) { return false; }
        public void publish(String property, Object value) { }
        public void failure(String operation, Exception failure) { throw new IllegalArgumentException(operation, failure); }
        public void openAddScreen(double x, double y, double z) { throw new UnsupportedOperationException(); }
        public String relativeDate(String key, long days) { return key; } public String dimensionName(String key) { return key; }
        public Clock clock() { return Clock.systemDefaultZone(); }
    }
}
