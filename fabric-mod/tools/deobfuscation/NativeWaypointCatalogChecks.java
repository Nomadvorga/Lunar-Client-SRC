import dev.lunarmodules.modules.waypoints.Json;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointImporters;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.lunarmodules.modules.waypoints.Waypoints;
import dev.renderhud.deobfuscated.navigation.WaypointCatalogModel;
import dev.renderhud.deobfuscated.navigation.WaypointFileStore;
import dev.renderhud.menu.NativeModuleSettings;

import java.time.Clock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Offline acceptance checks: real portable codecs and live native page callbacks, no Minecraft/Gradle. */
public final class NativeWaypointCatalogChecks {
    private static int checks;
    public static void main(String[] args) throws Exception {
        titleAndDrafts(); renderAndIdentity(); groupsAndDeletion(); importExport(); invalidInputsAndForced(); filePreservation();
        System.out.println("NativeWaypointCatalogChecks: " + checks + " checks passed");
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void fails(Runnable action, String message) {
        checks++; try { action.run(); } catch (RuntimeException expected) { return; } throw new AssertionError(message);
    }
    private static Waypoint waypoint(String name, String server, String world) {
        var w = new Waypoint(name, new Waypoint.Vec3(12.125, 70.5, -19.25), world, server, 100);
        w.handledByServer = false; w.dimension = 0; w.customDimensionKey = "minecraft:overworld";
        w.renderConfig = new Waypoint.RenderConfig(); w.renderConfig.color.value = 0xff55cc99; return w;
    }
    private static long entries(NativeModuleSettings.Page page) {
        return page.nodes().stream().filter(n -> n.id().startsWith("waypoint:")).count();
    }
    private static void titleAndDrafts() {
        var h = new Host(); h.add(waypoint("Home", "sp:a", "a")); h.add(waypoint("Mine", "mp:b", "b"));
        var model = new WaypointCatalogModel(h); var list = model.catalog();
        check(entries(list) == 2, "Title screen lists all saved connections");
        check(!list.enabled("add"), "Title screen disables create at player location");
        list.update("waypointBeams", "false"); list.update("labelScale", "1.25");
        check(!h.settings.waypointBeams && h.settings.labelScale == 1.25f && h.settingsSaves == 2,
                "Native catalog switch and slider mutate and persist actual waypoint module settings");
        h.blocked = true; list.update("textShadow", "true");
        check(h.settings.textShadow && h.settingsSaves == 3, "Independent module settings remain editable when waypoint data is protected");
        h.blocked = false;
        list.performAction("addWaypoint"); check(String.valueOf(list.value("addWaypoint")).startsWith("Press a key"), "Keybind capture gives native-shell feedback");
        check(list.keyPressed(66, 0, 0), "Waypoint keybind captures a real keyboard edge");
        check(h.settings.addWaypoint.equals("B"), "Captured waypoint keybind is stored in module settings");
        list.performAction("toggleWaypoints"); check(list.mousePressed(4), "Waypoint keybind captures a real mouse edge");
        check(h.settings.toggleWaypoints.equals("MOUSE_4"), "Captured mouse keybind is stored in module settings");
        fails(() -> list.childPage("add"), "No synthetic player location");
        var original = h.manager.find("sp:a", "a", "Home").orElseThrow();
        var editor = model.editor(original); editor.update("name", "Base"); editor.update("x", "102.125");
        check(original.name.equals("Home") && original.location.x() == 12.125, "Cancel leaves live entry intact");
        editor.performAction("save");
        check(original.name.equals("Base") && original.location.x() == 102.125, "Save applies name and exact coordinates");
        check(h.disk.contains("Base"), "Save persists the updated record");
        h.player = waypoint("Waypoint", "mp:live", "live");
        var create = new WaypointCatalogModel(h).catalog().childPage("add"); create.update("name", "Live"); create.performAction("save");
        check(h.manager.find("mp:live", "live", "Live").isPresent(), "Create uses actual player identity");
        create.performAction("save");
        check(h.manager.waypoints.stream().filter(w -> w.name.equals("Live")).count() == 1, "Repeated save updates the same waypoint");
        var at = new WaypointCatalogModel(h).addAt(200.5, 80, -77); at.update("name", "Command"); at.performAction("save");
        check(h.manager.find("mp:live", "live", "Command").orElseThrow().location.x() == 200.5, "Coordinate command keeps supplied location");
    }
    private static void renderAndIdentity() {
        var h = new Host(); var a = waypoint("Same", "mp:a", "first"); var b = waypoint("Same", "mp:a", "second");
        h.add(a); h.add(b); var model = new WaypointCatalogModel(h); var editor = model.editor(b);
        editor.update("showBeam", "false"); editor.update("showText", "false"); editor.update("highlightBlock", "true");
        editor.update("showDistance", "false"); editor.update("color", "8044AA66");
        editor.update("chroma", "true"); editor.update("chromaSpeed", "65"); editor.update("chromaType", "SHIFT");
        editor.update("dimension", "minecraft:the_nether"); editor.update("sortIndex", "8"); editor.performAction("save");
        check(!b.renderConfig.showBeam && !b.renderConfig.showText && b.renderConfig.highlightBlock && !b.renderConfig.showDistance, "Render switches update real config");
        check(b.renderConfig.color.value == 0x8044aa66 && b.renderConfig.color.chroma && b.renderConfig.color.chromaSpeed == 65
                && b.renderConfig.color.chromaType.name().equals("SHIFT"), "Color, alpha and chroma choices persist");
        check(b.dimension == -1 && b.customDimensionKey.equals("minecraft:the_nether") && b.sortIndex == 8, "Dimension arrow and custom order apply");
        check(a.renderConfig.showBeam && a.renderConfig.color.value == 0xff55cc99, "Editing never mutates another entry's config");
        editor.update("world", "first"); fails(() -> editor.performAction("save"), "Offline identity move checks duplicate names");
        check(b.world.equals("second"), "Rejected identity move leaves stored identity intact");
        var wildcard = waypoint("Same", "mp:a", ""); check(WaypointCatalogModel.duplicate(h.manager.waypoints, wildcard, null), "Wildcard world conflicts");
        var otherServer = waypoint("Same", "mp:b", "first"); check(!WaypointCatalogModel.duplicate(h.manager.waypoints, otherServer, null), "Other server can reuse a name");
        editor.update("world", "second"); editor.update("color", "{\"opacity\":0.25,\"hue\":0.5}"); editor.performAction("save");
        check(b.renderConfig.color.value >>> 24 == 64, "Native color slider patch controls opacity");
        var list = model.catalog(); list.update("dimension", "Nether"); check(entries(list) == 1, "Dimension filter");
        list.update("dimension", "All dimensions"); list.update("server", "mp:a"); list.update("query", "second"); check(entries(list) == 1, "World text participates in search");
        list.update("sort", "Alphabetical (Z-A)"); check(h.manager.sortIndex == 3 && Json.object(Json.parse(h.disk)).get("sortIndex").equals(3L), "Recovered sort index is saved");
    }
    private static void groupsAndDeletion() {
        var h = new Host(); var w = waypoint("Home", "mp:a", "a"); h.add(w); h.player = waypoint("Waypoint", "mp:a", "a");
        var model = new WaypointCatalogModel(h); var group = model.catalog().childPage("group:new");
        group.update("name", "Bases"); group.update("override", "true"); group.update("color", "FF3366AA"); group.performAction("save");
        var saved = h.manager.groups.iterator().next();
        check(saved.renderOptionsOverrideMembers && saved.name.equals("Bases"), "Group CRUD uses live manager");
        group.update("name", "Unsaved"); check(saved.name.equals("Bases"), "Group draft remains independent after first save");
        var editor = model.editor(w); String choice = editor.options().stream().filter(o -> o.id().equals("group")).findFirst().orElseThrow().choices().get(1);
        editor.update("group", choice); editor.performAction("save");
        check(w.group == saved && w.effectiveConfig().color.value == 0xff3366aa, "Group assignment activates recovered overrides");
        group.update("server", "mp:other"); fails(() -> group.performAction("save"), "Group connection identity cannot strand assigned members");
        check(saved.server.equals("mp:a"), "Rejected group identity change leaves live group unchanged");
        group.update("server", "mp:a");
        w.handledByServer = true;
        fails(() -> group.performAction("save"), "A group with server-owned members cannot alter effective render state");
        fails(() -> group.childPage("delete").performAction("confirm"), "A group with server-owned members cannot detach or remove them");
        w.handledByServer = false;
        var export = model.catalog().childPage("export"); export.performAction("copy");
        check(Json.object(Json.object(Json.parse(h.clipboard)).get("groups")).containsKey(saved.id.toString()), "Exports carry referenced groups");
        var confirm = group.childPage("delete"); confirm.performAction("confirm");
        check(h.manager.groups.isEmpty() && h.manager.waypoints.contains(w) && w.group == null, "Delete group retains and detaches members");
        var delete = model.editor(w).childPage("delete"); check(h.manager.waypoints.contains(w), "Delete requires confirmation");
        delete.performAction("confirm"); check(h.manager.waypoints.isEmpty(), "Confirmed deletion persists");
        fails(() -> delete.performAction("confirm"), "Delete confirmation is single-use");
        var direct = waypoint("Direct", "mp:a", "a"); h.add(direct); h.settings.confirmDelete = false;
        var directList = model.catalog(); NativeModuleSettings.Action deleteRow = directList.nodes().stream().filter(NativeModuleSettings.Group.class::isInstance)
                .map(NativeModuleSettings.Group.class::cast).flatMap(g -> g.children().stream())
                .filter(NativeModuleSettings.Action.class::isInstance).map(NativeModuleSettings.Action.class::cast)
                .filter(a -> a.id().startsWith("delete:")).findFirst().orElseThrow();
        directList.performAction(deleteRow.id()); check(!h.manager.waypoints.contains(direct), "Disabled delete confirmation performs real immediate deletion");
    }
    private static void importExport() {
        var source = new Host(); var home = waypoint("Home", "mp:a:25565", "world:name"); source.add(home);
        var death = waypoint("Death 1", "mp:a:25565", "world:name"); death.deathWaypoint = true; source.add(death);
        var export = new WaypointCatalogModel(source).catalog().childPage("export"); export.performAction("copy");
        var target = new Host(); target.clipboard = source.clipboard;
        var importer = new WaypointCatalogModel(target).catalog().childPage("import"); var preview = importer.childPage("preview");
        check(target.manager.waypoints.isEmpty(), "Import preview never writes to live store"); preview.performAction("import");
        check(target.manager.waypoints.size() == 1, "Export omits death records by default");
        var imported = target.manager.waypoints.iterator().next();
        check(imported.server.equals(home.server) && imported.world.equals(home.world) && imported.location.equals(home.location), "Roundtrip preserves colon-bearing identities and precise coordinates");
        check(imported.renderConfig.color.value == home.renderConfig.color.value, "Roundtrip retains render config");
        var unversioned = new Host();
        unversioned.clipboard = Json.write(Json.map("waypoints", Json.object(Json.parse(source.clipboard)).get("waypoints")));
        new WaypointCatalogModel(unversioned).catalog().childPage("import").childPage("preview").performAction("import");
        check(unversioned.manager.waypoints.size() == 1, "Original Navigator's unversioned import envelope is accepted");
        var dimSource = new Host();
        var dimA = waypoint("Dim A", "mp:dim", "a"); dimA.dimension = 42; dimA.customDimensionKey = "example:first";
        var dimB = waypoint("Dim B", "mp:dim", "b"); dimB.dimension = 42; dimB.customDimensionKey = "example:second";
        dimSource.clipboard = Json.write(Json.map("waypoints", dimSource.manager.encode(List.of(dimA, dimB))));
        var dimTarget = new Host(); dimTarget.clipboard = dimSource.clipboard;
        var dimImport = new WaypointCatalogModel(dimTarget).catalog().childPage("import").childPage("preview");
        fails(() -> dimImport.performAction("import"), "Conflicting custom dimensions are rejected before a batch mutates storage");
        check(dimTarget.manager.waypoints.isEmpty() && dimTarget.manager.groups.isEmpty(), "Invalid dimension batch leaves no partial waypoint/group additions");
        var groupSource = new Host(); var wrongGroup = new Waypoint.Group(java.util.UUID.randomUUID(), 1);
        wrongGroup.name = "Wrong server"; wrongGroup.server = "mp:source";
        var grouped = waypoint("Grouped", "mp:target", "world"); grouped.group = wrongGroup;
        groupSource.clipboard = Json.write(Json.map("groups", Json.map(wrongGroup.id.toString(), wrongGroup.save()),
                "waypoints", groupSource.manager.encode(List.of(grouped))));
        var groupTarget = new Host(); groupTarget.clipboard = groupSource.clipboard;
        var groupImport = new WaypointCatalogModel(groupTarget).catalog().childPage("import").childPage("preview");
        fails(() -> groupImport.performAction("import"), "Cross-connection group assignment is rejected before import");
        check(groupTarget.manager.waypoints.isEmpty() && groupTarget.manager.groups.isEmpty(), "Rejected group import has no partial effects");
        var duplicate = importer.childPage("preview"); fails(() -> duplicate.performAction("import"), "All duplicate import is reported");
        check(target.manager.waypoints.size() == 1, "Duplicate import does not replace existing entries");
        export.update("deaths", "true"); export.performAction("copy"); target.clipboard = source.clipboard;
        var mixed = importer.childPage("preview"); mixed.performAction("import"); check(target.manager.waypoints.size() == 2, "Import adds distinct records and skips duplicates");
        target.manager.waypoints.clear(); target.manager.load(Json.object(Json.parse(target.disk)));
        check(target.manager.waypoints.size() == 2 && target.manager.waypoints.stream().anyMatch(w -> w.deathWaypoint), "Saved store reloads through portable codecs");
        source.exported = ""; export.performAction("export"); check(!source.exported.isEmpty(), "File export calls host with actual encoded data");
    }
    private static void invalidInputsAndForced() {
        var h = new Host(); var w = waypoint("Home", "mp:a", "a"); h.add(w); var model = new WaypointCatalogModel(h);
        var editor = model.editor(w); fails(() -> editor.update("x", "NaN"), "Reject nonfinite coordinates");
        fails(() -> editor.update("chromaSpeed", "101"), "Enforce actual chroma range");
        fails(() -> editor.update("dimension", "fake"), "Reject unknown dimension choice");
        editor.update("name", " "); fails(() -> editor.performAction("save"), "Reject blank names");
        w.forced = true; var forced = model.editor(w); check(!forced.enabled("name"), "Forced waypoint editor disabled");
        fails(() -> forced.update("name", "changed"), "Forced data cannot be changed");
        fails(() -> forced.childPage("delete"), "Forced waypoint cannot be deleted");
        w.forced = false; w.handledByServer = true; fails(() -> model.editor(w).update("visible", "false"), "Server-owned entry cannot be rewritten as local");
        w.handledByServer = false;
        var importer = model.catalog().childPage("import");
        for (String invalid : List.of("[]", "null", "{}", "{\"version\":27,\"waypoints\":{}}", "{\"version\":26,\"waypoints\":{\"bad\":42}}")) {
            h.clipboard = invalid; fails(() -> importer.childPage("preview"), "Reject corrupt or unsupported import");
        }
        check(h.manager.waypoints.size() == 1 && w.name.equals("Home"), "Bad import leaves existing store intact");
        h.blocked = true; fails(() -> model.editor(w).update("visible", "false"), "Preserved invalid store is write-blocked");
    }
    private static void filePreservation() throws Exception {
        java.nio.file.Path temporary = java.nio.file.Files.createTempDirectory(java.nio.file.Path.of("C:/Users/PC/AppData/Local/Temp/opencode"), "waypoint-store-check-");
        var storage = new WaypointFileStore(temporary);
        check(storage.create("waypoints.json") && !java.nio.file.Files.exists(temporary.resolve("waypoints.json")), "Create prepares directory without leaving an empty file");
        String valid = "{\"version\":26,\"waypoints\":{},\"groups\":{}}";
        storage.write("waypoints.json", valid); check(storage.read("waypoints.json").equals(valid), "Store writes and reads exact valid bytes");
        for (String invalid : List.of("[]", "null", "{\"version\":27,\"waypoints\":{}}", "{\"version\":26}", "{\"version\":26,\"waypoints\":{\"a\":42}}",
                "{\"version\":26,\"waypoints\":{\"a\":{\"b\":{\"x\":{\"location\":{\"x\":1e999,\"y\":0,\"z\":0}}}}}}")) {
            java.nio.file.Files.writeString(temporary.resolve("waypoints.json"), invalid);
            var guarded = new WaypointFileStore(temporary);
            fails(() -> { try { guarded.read("waypoints.json"); } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); } }, "Reject invalid persisted document");
            check(guarded.blocked(), "Invalid store latches write protection");
            fails(() -> { try { guarded.write("waypoints.json", valid); } catch (java.io.IOException e) { throw new java.io.UncheckedIOException(e); } }, "Save cannot overwrite invalid input");
            check(java.nio.file.Files.readString(temporary.resolve("waypoints.json")).equals(invalid), "Original invalid bytes remain intact");
        }
        var partial = new WaypointFileStore(temporary);
        partial.failure("load waypoint groups", new IllegalArgumentException("bad group")); check(partial.blocked(), "Partial codec failure also protects original store");
        var patterns = new WaypointFileStore(temporary);
        patterns.failure("load waypoint-patterns.json", new IllegalArgumentException("bad regex")); check(!patterns.blocked(), "Unrelated chat-pattern error does not block waypoint storage");
        var save = new WaypointFileStore(temporary); save.beginSave(); save.failure("save waypoints.json", new java.io.IOException("disk full"));
        fails(save::checkSave, "Actual disk error reaches the page instead of reporting success");
    }
    private static final class Host implements WaypointCatalogModel.Host, WaypointManager.Services {
        final WaypointManager manager = new WaypointManager(this);
        final Waypoints.Settings settings = new Waypoints.Settings();
        String clipboard = "", disk = "", exported = "", mutationWorld;
        Waypoint player; boolean blocked; int settingsSaves;
        public WaypointManager manager() { return manager; } public Waypoints.Settings settings() { return settings; }
        public Waypoint playerLocation() { return player == null ? null : waypoint(player.name, player.server, player.world); }
        public String currentServer() { return player == null ? "" : player.server; }
        public void requireWritable() { if (blocked) throw new IllegalStateException("Preserved invalid file"); }
        public boolean add(Waypoint w) { mutationWorld = w.world; try { return manager.add(w); } finally { mutationWorld = null; } }
        public void persistWaypoints() { requireWritable(); manager.saveFile(); manager.publish(); }
        public void settingsChanged() { settingsSaves++; }
        public String clipboard() { return clipboard; } public void clipboard(String text) { clipboard = text; }
        public String read(String path) { return disk; } public void export(String path, String text) { exported = text; }
        public List<Waypoint> external(WaypointImporters.Format f, String path, String context) { throw new UnsupportedOperationException(); }
        public boolean exists(String path) { return !disk.isEmpty(); } public boolean create(String path) { return true; }
        public void write(String path, String text) { disk = text; } public boolean saveBlocked() { return blocked; }
        public boolean worldMatches(String world) { return world.equals(mutationWorld); }
        public void publish(String property, Object value) { }
        public void failure(String operation, Exception failure) { throw new IllegalArgumentException(operation, failure); }
        public void openAddScreen(double x, double y, double z) { throw new UnsupportedOperationException(); }
        public String relativeDate(String key, long days) { return key; } public String dimensionName(String key) { return key; }
        public Clock clock() { return Clock.systemUTC(); }
    }
}
