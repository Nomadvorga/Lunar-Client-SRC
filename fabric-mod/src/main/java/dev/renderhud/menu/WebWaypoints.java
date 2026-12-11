package dev.renderhud.menu;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.waypoints.ColorOption;
import dev.lunarmodules.modules.waypoints.Json;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointImporters;
import dev.renderhud.deobfuscated.navigation.WaypointCatalogModel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

import static dev.renderhud.menu.BridgeJson.*;

/** Exact d2f97c Navigator transport over the existing catalog's draft/validation/persistence. */
public final class WebWaypoints {
    private static final Gson GSON = new Gson();
    private final Supplier<WaypointCatalogModel.Host> hosts;
    public interface Files {
        String importDocument();
        void exportDocument(String document);
        default String searchDirectory() { throw new UnsupportedOperationException("Waypoint discovery directory unavailable"); }
    }
    private final Files files;
    private Waypoint entry;

    public WebWaypoints(Supplier<WaypointCatalogModel.Host> hosts) { this(hosts, null); }
    public WebWaypoints(Supplier<WaypointCatalogModel.Host> hosts, Files files) { this.hosts = hosts; this.files = files; }
    private WaypointCatalogModel.Host host() { return hosts.get(); }
    private WaypointCatalogModel model() { return new WaypointCatalogModel(host()); }
    public void entry(Waypoint draft) { entry = draft; }
    public void leave() { entry = null; importGroups = null; }

    public JsonElement payload(String name, String argument) {
        if (!argument.isEmpty()) return null;
        if (name.equals("player")) {
            Waypoint player = host().playerLocation();
            return player == null ? JsonNull.INSTANCE : waypoint(player);
        }
        if (name.equals("waypointModImport")) {
            JsonArray formats = array();
            for (String format : WaypointImporters.NAMES) formats.add(object("name", format));
            return formats;
        }
        if (name.equals("waypointImportExport")) return object();
        if (!name.equals("waypoints")) return null;
        var host = host();
        JsonObject servers = object();
        host.manager().waypoints.stream().sorted(java.util.Comparator.comparing((Waypoint w) -> w.server)
                .thenComparing(w -> w.world).thenComparing(w -> w.name)).forEach(w -> {
            JsonObject worlds = nested(servers, w.server), names = nested(worlds, w.world);
            names.add(w.name, waypoint(w));
        });
        JsonArray groups = array();
        host.manager().groups.stream().sorted(java.util.Comparator.comparing(g -> g.id)).forEach(g -> {
            JsonObject value = GSON.toJsonTree(g.save()).getAsJsonObject();
            value.remove("addedAtMs"); value.addProperty("addedAt", relative(g.addedAtMs));
            value.add("renderConfig", render(g.renderConfig)); groups.add(value);
        });
        String server = entry == null ? host.currentServer() : entry.server;
        if (server.isEmpty()) server = host.manager().waypoints.stream().map(w -> w.server).sorted().findFirst().orElse("");
        return object("waypoints", servers, "groups", groups, "server", server,
                "loadedWorld", host.manager().loadedWorld == null ? "" : host.manager().loadedWorld,
                "knownDimensions", GSON.toJsonTree(dimensions()), "activeSortIndex", host.manager().sortIndex,
                "available", true);
    }

    /** Null means unhandled; JSON null is a handled void operation. */
    public JsonElement action(String provider, String operation, JsonArray args) {
        switch (provider) {
            case "waypointUtility" -> {
                if (!operation.equals("requestColor")) return null;
                arity(args, 0); return color(host().playerLocation() == null
                        ? new ColorOption(0xff5ed9cb) : host().playerLocation().renderConfig.color);
            }
            case "waypointMap" -> {
                if (!operation.equals("showMap")) return null;
                arity(args, 0); return json(false);
            }
            case "waypoints" -> {
                switch (operation) {
                    case "addWaypoint" -> save(args);
                    case "deleteWaypoint" -> {
                        Waypoint value = find(args); editable(value);
                        var page = model().editor(value);
                        var confirmation = page.childPage("delete");
                        if (confirmation == null) page.performAction("delete"); else confirmation.performAction("confirm");
                    }
                    case "toggleVisibility" -> {
                        Waypoint value = find(args); editable(value); value.visible = !value.visible; host().persistWaypoints();
                    }
                    case "setEnabled" -> {
                        arity(args, 0); host().settings().enabled = true; host().settingsChanged();
                    }
                    default -> { return null; }
                }
            }
            case "waypointGroup" -> group(operation, args);
            case "waypointSort" -> sort(operation, args);
            case "waypointImportExport" -> { return imports(operation, args); }
            case "waypointModImport" -> {
                if (operation.equals("searchForWaypoints")) {
                    arity(args, 0);
                    if (files == null) throw new UnsupportedOperationException("Waypoint discovery directory unavailable");
                    String directory = files.searchDirectory();
                    JsonArray results = array();
                    for (WaypointImporters.Format format : WaypointImporters.Format.values()) {
                        String name = WaypointImporters.NAMES.get(format.ordinal());
                        try {
                            var values = host().external(format, directory, "");
                            var groups = Json.map();
                            values.stream().map(w -> w.group).filter(java.util.Objects::nonNull).distinct()
                                    .forEach(g -> groups.put(g.id.toString(), g.save()));
                            JsonElement decoded = importPreview(Json.write(Json.map("waypoints", host().manager().encode(values), "groups", groups)));
                            results.add(object("name", name, "decoded", decoded));
                        } catch (RuntimeException failure) {
                            results.add(object("name", name, "decoded", null, "available", false));
                        }
                    }
                    return results;
                }
                return null;
            }
            default -> { return null; }
        }
        return JsonNull.INSTANCE;
    }

    private void save(JsonArray args) {
        arity(args, 13);
        String oldName = string(args, 0), name = string(args, 1), server = string(args, 3);
        JsonObject location = objectArg(args, 2);
        String world = location.getAsJsonObject("world").get("name").getAsString();
        Waypoint original = null;
        if (!oldName.isEmpty()) {
            if (entry != null && oldName.equals(entry.name))
                original = host().manager().find(entry.server, entry.world, oldName).orElseThrow(() -> invalid("Waypoint was removed"));
            else {
                original = host().manager().find(server, world, oldName).orElse(null);
                if (original == null) {
                    // Set to current can replace location.world in the original form. Keep the
                    // stored connection/world identity when that name resolves unambiguously.
                    var matches = host().manager().waypoints.stream().filter(w -> w.server.equals(server) && w.name.equals(oldName)).toList();
                    if (matches.size() != 1) throw invalid("Waypoint was removed or its identity is ambiguous");
                    original = matches.getFirst();
                }
            }
            editable(original);
        }
        NativeModuleSettings.Page page = model().editor(original);
        if (original == null) {
            // Native map/coordinate-command entries provide a draft; the form supplies its edits.
            page.update("server", server); page.update("world", world);
        }
        page.update("name", name);
        page.update("icon", iconName(args.get(6)));
        for (String axis : List.of("x", "y", "z")) page.update(axis, Double.toString(number(location.get(axis))));
        int dimension = integer(args.get(4));
        String key = dimensions().entrySet().stream().filter(e -> e.getValue() == dimension).map(Map.Entry::getKey)
                .findFirst().orElse("Dimension " + dimension);
        page.update("dimension", key);
        String group = string(args, 5);
        if (group.isEmpty()) page.update("group", "None");
        else {
            Waypoint.Group selected = host().manager().group(UUID.fromString(group)).orElseThrow(() -> invalid("Group was removed"));
            if (selected.server != null && !selected.server.equals(server)) throw invalid("Group belongs to another connection");
            // Catalog disambiguates duplicate names with connection and UUID labels.
            String label = page.options().stream().filter(o -> o.id().equals("group")).findFirst().orElseThrow().choices().stream()
                    .filter(value -> value.equals(selected.name) || value.endsWith("[" + selected.id.toString().substring(0, 8) + "]")
                            && value.startsWith(selected.name + " · ") || value.endsWith("[" + selected.id + "]"))
                    .findFirst().orElseThrow(() -> invalid("Group is unavailable"));
            page.update("group", label);
        }
        String[] toggles = {"showText", "showBeam", "highlightBlock", "showDistance"};
        for (int i = 0; i < toggles.length; i++) page.update(toggles[i], Boolean.toString(booleanArg(args.get(7 + i))));
        applyColor(page, objectArg(args, 12));
        // The original form forwards SkyBlock context but cannot establish its native identity.
        // Editor copies retain the source's SkyBlock metadata rather than substituting current context.
        page.performAction("save");
    }

    private void group(String operation, JsonArray args) {
        var catalog = model().catalog();
        if (operation.equals("setWaypointGroup")) {
            arity(args, 4);
            Waypoint value = host().manager().find(string(args, 0), string(args, 1), string(args, 2)).orElseThrow();
            editable(value); String id = string(args, 3);
            Waypoint.Group group = id.isEmpty() ? null : host().manager().group(UUID.fromString(id)).orElseThrow();
            if (group != null && group.server != null && !group.server.equals(value.server)) throw invalid("Group belongs to another connection");
            value.group = group; host().persistWaypoints(); return;
        }
        if (operation.equals("deleteWaypointGroup")) {
            arity(args, 2);
            var page = catalog.childPage("group:" + UUID.fromString(string(args, 0)));
            page.childPage(booleanArg(args.get(1)) ? "deleteMembers" : "delete").performAction("confirm"); return;
        }
        boolean update = operation.equals("updateWaypointGroup");
        if (!update && !operation.equals("createWaypointGroup")) throw new UnsupportedOperationException("Waypoint group operation unavailable");
        arity(args, update ? 9 : 8);
        int start = update ? 1 : 0;
        var page = catalog.childPage(update ? "group:" + UUID.fromString(string(args, 0)) : "group:new");
        if (!update && entry != null) page.update("server", entry.server);
        page.update("name", string(args, start));
        page.update("icon", iconName(args.get(start + 1)));
        page.update("override", Boolean.toString(booleanArg(args.get(start + 2))));
        String[] fields = {"showText", "showBeam", "highlightBlock", "showDistance"};
        for (int i = 0; i < fields.length; i++) page.update(fields[i], Boolean.toString(booleanArg(args.get(start + 3 + i))));
        String patch = string(args, start + 7);
        if (!patch.isEmpty()) applyColor(page, JsonParser.parseString(patch).getAsJsonObject());
        page.performAction("save");
    }

    private void sort(String operation, JsonArray args) {
        arity(args, 1); host().requireWritable();
        if (operation.equals("setActiveSortIndex")) {
            int index = integer(args.get(0)); if (index < 0 || index > 4) throw invalid("Invalid waypoint sort");
            host().manager().sort(index);
        } else if (operation.equals("updateWaypointSortIndexes")) {
            JsonArray order = parsed(args.get(0)).getAsJsonArray();
            var values = new ArrayList<Waypoint>();
            for (JsonElement item : order) {
                JsonObject ref = item.getAsJsonObject(); Waypoint value = reference(ref); editable(value);
                if (values.contains(value)) throw invalid("Duplicate waypoint in sort"); values.add(value);
            }
            for (int i = 0; i < values.size(); i++) values.get(i).sortIndex = i;
        } else throw new UnsupportedOperationException("Waypoint sort operation unavailable");
        host().persistWaypoints();
    }

    private JsonElement imports(String operation, JsonArray args) {
        if (operation.equals("copyWaypoints") || operation.equals("exportWaypoints")) {
            arity(args, 1); var values = new ArrayList<Waypoint>();
            for (JsonElement ref : parsed(args.get(0)).getAsJsonArray()) {
                Waypoint value = reference(ref.getAsJsonObject());
                if (value.handledByServer) throw invalid("Server-controlled waypoints cannot be exported"); values.add(value);
            }
            String document = model().exportDocument(values);
            if (operation.equals("copyWaypoints")) host().clipboard(document);
            else {
                if (files == null) throw new UnsupportedOperationException("Waypoint file chooser unavailable");
                files.exportDocument(document);
            }
            return JsonNull.INSTANCE;
        }
        if (operation.equals("importWaypointsFromClipboard")) {
            arity(args, 0); return importPreview(host().clipboard());
        }
        if (operation.equals("importWaypointsFromFile")) {
            arity(args, 0); if (files == null) throw new UnsupportedOperationException("Waypoint file chooser unavailable");
            String document = files.importDocument();
            return document == null ? JsonNull.INSTANCE : importPreview(document);
        }
        if (operation.equals("saveImportedWaypoints")) {
            arity(args, 1); JsonObject selected = objectArg(args, 0);
            // The original selection dialog strips groups from its save transport. Reattach groups
            // from the parsed document only; selection still owns exactly which waypoints are saved.
            if (importGroups != null) selected.add("groups", importGroups.deepCopy());
            var page = model().importDocument(selected.toString()); page.performAction("import");
            importGroups = null; return JsonNull.INSTANCE;
        }
        return null;
    }

    private JsonObject importGroups;
    private JsonElement importPreview(String document) {
        JsonObject encoded = JsonParser.parseString(document).getAsJsonObject();
        // Catalog decoding validates migrations, dimension mappings and imported records.
        model().importDocument(document);
        var context = object();
        // Use a detached manager's original decoder so preview data has the same original UI shape.
        var decoded = new dev.lunarmodules.modules.waypoints.WaypointManager(new PreviewServices());
        Map<String, Object> root = Json.object(Json.parse(document));
        if (root.containsKey("version")) decoded.migrate(root);
        if (root.containsKey("groups")) decoded.loadGroups(Json.object(root.get("groups")));
        for (Waypoint value : decoded.decode(root)) nested(nested(context, value.server), value.world).add(value.name, waypoint(value));
        importGroups = encoded.has("groups") ? encoded.getAsJsonObject("groups").deepCopy() : null;
        return object("context", context, "waypoints", GSON.toJsonTree(objectMap("waypoints", root.get("waypoints"))));
    }

    private static Map<String, Object> objectMap(String key, Object value) { return Map.of(key, value); }
    private Waypoint reference(JsonObject ref) { return host().manager().find(ref.get("server").getAsString(),
            ref.get("world").getAsString(), ref.get("name").getAsString()).orElseThrow(() -> invalid("Waypoint was removed")); }
    private Waypoint find(JsonArray args) { arity(args, 3); return host().manager().find(string(args, 0), string(args, 1), string(args, 2))
            .orElseThrow(() -> invalid("Waypoint was removed")); }
    private void editable(Waypoint value) { host().requireWritable();
        if (value.forced || value.handledByServer || !host().manager().waypoints.contains(value)) throw new IllegalStateException("Server-controlled or removed waypoint"); }
    private Map<String, Integer> dimensions() {
        var result = new LinkedHashMap<String, Integer>(); result.put("minecraft:overworld", 0);
        result.put("minecraft:the_nether", -1); result.put("minecraft:the_end", 1); result.putAll(host().manager().dimensions);
        for (Waypoint w : host().manager().waypoints) if (w.customDimensionKey != null) result.putIfAbsent(w.customDimensionKey, w.dimension);
        Waypoint player = host().playerLocation();
        if (player != null && player.customDimensionKey != null) result.putIfAbsent(player.customDimensionKey, player.dimension);
        if (entry != null && entry.customDimensionKey != null) result.putIfAbsent(entry.customDimensionKey, entry.dimension);
        return result;
    }
    private JsonObject waypoint(Waypoint value) {
        JsonObject result = GSON.toJsonTree(host().manager().ui(value)).getAsJsonObject();
        result.add("renderConfig", render(value.renderConfig));
        result.addProperty("isHandledByServer", value.handledByServer || value.forced);
        result.addProperty("addedAt", relative(value.addedAtMs));
        if (value.customDimensionKey != null) result.addProperty("dimensionKey", value.customDimensionKey);
        return result;
    }
    private static JsonObject render(Waypoint.RenderConfig config) {
        JsonObject result = GSON.toJsonTree(config.save()).getAsJsonObject();
        result.addProperty("icon", config.iconOrdinal()); result.add("color", color(config.color)); return result;
    }
    private static JsonObject color(ColorOption color) {
        JsonObject result = GSON.toJsonTree(color.ui()).getAsJsonObject();
        result.addProperty("id", "waypointColor");
        result.add("chroma", object("chroma", object("value", color.chroma),
                "chromaSpeed", object("value", color.chromaSpeed, "min", 1, "max", 100),
                "chromaType", object("value", color.chromaType.name(), "choices", array(
                        object("id", "WAVE", "name", "Wave"), object("id", "SHIFT", "name", "Shift")))));
        return result;
    }
    private static void applyColor(NativeModuleSettings.Page page, JsonObject patch) {
        JsonObject basic = patch.deepCopy(); JsonElement chroma = basic.remove("chroma");
        page.update("color", basic.toString());
        if (chroma != null) {
            JsonObject values = chroma.getAsJsonObject();
            page.update("chroma", Boolean.toString(booleanArg(values.get("chroma"))));
            page.update("chromaSpeed", Integer.toString(integer(values.get("chromaSpeed"))));
            page.update("chromaType", values.get("chromaType").getAsString());
        }
    }
    private static String relative(long millis) {
        long days = java.time.temporal.ChronoUnit.DAYS.between(java.time.Instant.ofEpochMilli(millis)
                .atZone(java.time.ZoneId.systemDefault()).toLocalDate(), java.time.LocalDate.now());
        return days == 0 ? "today" : days == 1 ? "yesterday" : days > 1 ? days + " days ago" : "in " + -days + " days";
    }
    private static JsonObject nested(JsonObject parent, String key) {
        if (!parent.has(key)) parent.add(key, object()); return parent.getAsJsonObject(key);
    }
    private static JsonElement parsed(JsonElement value) { return value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()
            ? JsonParser.parseString(value.getAsString()) : value; }
    private static JsonObject objectArg(JsonArray args, int index) { return parsed(args.get(index)).getAsJsonObject(); }
    private static int integer(JsonElement value) { return new java.math.BigDecimal(value.getAsString()).intValueExact(); }
    private static String iconName(JsonElement value) {
        String encoded = value.getAsString();
        if (!encoded.matches("[0-9]+")) return encoded;
        var config = new Waypoint.RenderConfig(); config.icon(integer(value)); return config.icon();
    }
    private static boolean booleanArg(JsonElement value) {
        String text = value.getAsString(); if (!text.equals("true") && !text.equals("false")) throw invalid("Boolean required");
        return Boolean.parseBoolean(text);
    }
    private static final class PreviewServices implements dev.lunarmodules.modules.waypoints.WaypointManager.Services {
        public String read(String path) { throw new UnsupportedOperationException(); }
        public boolean exists(String path) { return false; } public boolean create(String path) { return false; }
        public void write(String path, String json) { throw new UnsupportedOperationException(); }
        public boolean saveBlocked() { return true; } public boolean worldMatches(String world) { return false; }
        public void publish(String property, Object value) { }
        public void failure(String operation, Exception failure) { throw new IllegalArgumentException("Invalid waypoint import", failure); }
        public void openAddScreen(double x, double y, double z) { throw new UnsupportedOperationException(); }
        public String relativeDate(String key, long days) { return key; } public String dimensionName(String key) { return key; }
        public java.time.Clock clock() { return java.time.Clock.systemDefaultZone(); }
    }
}
