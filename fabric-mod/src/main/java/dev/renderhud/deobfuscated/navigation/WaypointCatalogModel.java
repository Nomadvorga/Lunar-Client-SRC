package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.modules.waypoints.Json;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointImporters;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.lunarmodules.modules.waypoints.Waypoints;
import dev.renderhud.menu.NativeModuleSettings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Native Navigator data pages. C_02902 owns the codecs; these pages own editor drafts and selection. */
public final class WaypointCatalogModel {
    public interface Host {
        WaypointManager manager();
        Waypoints.Settings settings();
        /** A snapshot of an actual player's world and coordinates, or null outside a world. */
        Waypoint playerLocation();
        String currentServer();
        void requireWritable();
        boolean add(Waypoint value);
        void persistWaypoints();
        default void waypointRenamed(Waypoint original, String server, String world, String name) { }
        void settingsChanged();
        String clipboard();
        void clipboard(String text);
        String read(String path);
        void export(String path, String text);
        List<Waypoint> external(WaypointImporters.Format format, String path, String context);
    }

    private static final List<String> SORTS = List.of("Distance (Closest)", "Distance (Farthest)",
            "Alphabetical (A-Z)", "Alphabetical (Z-A)", "Custom Sort");
    private static final List<String> DIMENSIONS = List.of("All dimensions", "Overworld", "Nether", "End", "Custom dimensions");
    private final Host host;
    private final IdentityHashMap<Waypoint, String> ids = new IdentityHashMap<>();
    private String server, world = "", query = "", dimension = DIMENSIONS.getFirst(), type = "All waypoints", group = "All groups";
    private String status = "";
    private String capturingKey;

    public WaypointCatalogModel(Host host) {
        this.host = Objects.requireNonNull(host);
        server = host.playerLocation() == null ? "All connections" : host.currentServer();
    }

    public NativeModuleSettings.Page catalog() { return new Catalog(); }
    /** Carries the real draft across native entry points without inventing a second store. */
    public interface EditorPage extends NativeModuleSettings.Page {
        Waypoint original();
        Waypoint snapshot();
    }
    public NativeModuleSettings.Page importDocument(String document) { return new ImportSelection(decode(document)); }
    public String exportDocument(List<Waypoint> selected) { return new ExportPage(selected).document(); }
    public NativeModuleSettings.Page editor(Waypoint original) {
        if (original != null && !host.manager().waypoints.contains(original)) throw new IllegalStateException("Waypoint was removed");
        Waypoint source = original == null ? host.playerLocation() : original;
        if (source == null) throw new IllegalStateException("Join a world to create a waypoint at your location");
        return new Editor(original, source);
    }
    public NativeModuleSettings.Page addAt(double x, double y, double z) {
        Waypoint source = host.playerLocation();
        if (source == null) throw new IllegalStateException("Join a world to create a waypoint");
        source.location = new Waypoint.Vec3(x, y, z); validate(source); return new Editor(null, source);
    }

    private String id(Waypoint w) { return ids.computeIfAbsent(w, ignored -> UUID.randomUUID().toString()); }
    private static String name(String text) {
        String value = text.strip();
        if (value.isEmpty() || value.length() > 128 || value.chars().anyMatch(Character::isISOControl))
            throw new IllegalArgumentException("Use a name of 1–128 characters without control characters");
        return value;
    }
    private static double number(String encoded) {
        double value = Double.parseDouble(encoded);
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Enter a finite coordinate");
        return value;
    }
    private static int integer(String encoded) { return new java.math.BigDecimal(encoded).intValueExact(); }
    private static int boundedInteger(String encoded, int min, int max, String label) {
        int value = integer(encoded);
        if (value < min || value > max) throw new IllegalArgumentException(label + " must be between " + min + " and " + max);
        return value;
    }
    private static float boundedFloat(String encoded, float min, float max, String label) {
        float value = Float.parseFloat(encoded);
        if (!Float.isFinite(value) || value < min || value > max) throw new IllegalArgumentException(label + " must be between " + min + " and " + max);
        return value;
    }
    private static boolean bool(String encoded) {
        if (!encoded.equals("true") && !encoded.equals("false")) throw new IllegalArgumentException("Boolean required");
        return Boolean.parseBoolean(encoded);
    }
    private static String text(String encoded, int max) {
        if (encoded.length() > max || encoded.chars().anyMatch(Character::isISOControl))
            throw new IllegalArgumentException("Text is too long or contains control characters");
        return encoded;
    }
    private static Waypoint copy(Waypoint source) {
        Waypoint result = new Waypoint(source.name, source.location, source.world, source.server, source.addedAtMs);
        result.renderConfig = new Waypoint.RenderConfig();
        result.copyEditable(source);
        result.visible = source.visible; result.deathWaypoint = source.deathWaypoint;
        result.forced = source.forced; result.handledByServer = source.handledByServer;
        result.sortIndex = source.sortIndex; result.groupIndex = source.groupIndex;
        return result;
    }
    public static void validate(Waypoint w) {
        name(w.name);
        text(w.server, 512);
        text(w.world, 512);
        if (w.server.isBlank()) throw new IllegalArgumentException("A connection identity is required");
        if (!Double.isFinite(w.location.x()) || !Double.isFinite(w.location.y()) || !Double.isFinite(w.location.z()))
            throw new IllegalArgumentException("Coordinates must be finite");
        if (w.customDimensionKey != null && !w.customDimensionKey.isEmpty()
                && !w.customDimensionKey.matches("[a-z0-9_.-]+:[a-z0-9_./-]+"))
            throw new IllegalArgumentException("Dimension key must be a namespaced identifier");
    }
    public static void validateDimension(WaypointManager manager, Waypoint candidate, Waypoint excluded) {
        validateDimensions(manager, List.of(candidate), excluded);
    }
    public static void validateDimensions(WaypointManager manager, Iterable<Waypoint> candidates, Waypoint excluded) {
        var byKey = new LinkedHashMap<String, Integer>();
        var byValue = new LinkedHashMap<Integer, String>();
        manager.dimensions.forEach((key, value) -> registerDimension(byKey, byValue, key, value));
        for (Waypoint waypoint : manager.waypoints) if (waypoint != excluded)
            registerDimension(byKey, byValue, waypoint.customDimensionKey, waypoint.dimension);
        for (Waypoint candidate : candidates) registerDimension(byKey, byValue, candidate.customDimensionKey, candidate.dimension);
    }
    private static void registerDimension(Map<String, Integer> byKey, Map<Integer, String> byValue, String key, int value) {
        if (key == null || key.isEmpty()) return;
        Integer known = byKey.putIfAbsent(key, value);
        if (known != null && known != value)
            throw new IllegalArgumentException("Dimension key is already mapped to a different numeric dimension");
        String other = byValue.putIfAbsent(value, key);
        if (other != null && !other.equals(key))
            throw new IllegalArgumentException("Numeric dimension is already mapped to another dimension key");
    }
    /** Same-name entries conflict within a server when either world is a wildcard or the worlds match. */
    public static boolean duplicate(Iterable<Waypoint> values, Waypoint value, Waypoint original) {
        for (Waypoint existing : values) if (existing != original && existing.name.equals(value.name)
                && existing.server.equals(value.server) && (existing.world.isEmpty() || value.world.isEmpty()
                || existing.world.equals(value.world))) return true;
        return false;
    }
    private List<String> servers() {
        var out = new ArrayList<String>(); out.add("All connections");
        host.manager().waypoints.stream().map(w -> w.server).distinct().sorted().forEach(out::add);
        if (!host.currentServer().isEmpty() && !out.contains(host.currentServer())) out.add(host.currentServer());
        return out;
    }
    private Map<String, Waypoint.Group> namedGroups() {
        var out = new LinkedHashMap<String, Waypoint.Group>();
        var sorted = host.manager().groups.stream().sorted(Comparator.comparing((Waypoint.Group g) -> g.name).thenComparing(g -> g.id)).toList();
        for (Waypoint.Group g : sorted) {
            String label = g.name;
            if (List.of("All groups", "Ungrouped", "None").contains(label) || sorted.stream().filter(other -> other.name.equals(g.name)).count() > 1)
                label += " · " + (g.server == null ? "" : g.server) + " [" + g.id.toString().substring(0, 8) + "]";
            if (out.containsKey(label)) label += " [" + g.id + "]";
            out.put(label, g);
        }
        return out;
    }
    private List<Waypoint> filtered() {
        var values = new ArrayList<>(host.manager().waypoints.stream()
                .filter(w -> server.equals("All connections") || server.equals(w.server))
                .filter(w -> world.isEmpty() || world.equals(w.world))
                .filter(w -> switch (dimension) {
                    case "Overworld" -> w.dimension == 0; case "Nether" -> w.dimension == -1;
                    case "End" -> w.dimension == 1; case "Custom dimensions" -> w.dimension < -1 && w.dimension != -999 || w.dimension > 1;
                    default -> true;
                })
                .filter(w -> !type.equals("Death waypoints") || w.deathWaypoint)
                .filter(w -> !type.equals("Normal waypoints") || !w.deathWaypoint)
                .filter(w -> group.equals("All groups") || group.equals("Ungrouped") && w.group == null
                        || w.group != null && group.equals(w.group.id.toString()))
                .filter(w -> (w.name + " " + w.world).toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))).toList());
        Comparator<Waypoint> names = Comparator.comparing((Waypoint w) -> w.name, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(w -> w.server).thenComparing(w -> w.world);
        Waypoint player = host.playerLocation();
        Comparator<Waypoint> order = switch (host.manager().sortIndex) {
            case 0, 1 -> {
                if (player == null) yield names;
                Comparator<Waypoint> distance = Comparator.comparingDouble(w -> distance(w, player));
                yield (host.manager().sortIndex == 1 ? distance.reversed() : distance).thenComparing(names);
            }
            case 3 -> names.reversed();
            case 4 -> Comparator.comparing((Waypoint w) -> w.handledByServer)
                    .thenComparingInt(w -> w.sortIndex < 0 ? Integer.MAX_VALUE : w.sortIndex).thenComparing(names);
            default -> names;
        };
        values.sort(order); return values;
    }
    private static double distance(Waypoint w, Waypoint player) {
        double x = w.location.x() - player.location.x(), y = w.location.y() - player.location.y(), z = w.location.z() - player.location.z();
        return x * x + y * y + z * z;
    }

    private record Binding(NativeModuleSettings.Option option, Supplier<Object> get, Consumer<String> set, Object defaults) {}
    private abstract class Page implements NativeModuleSettings.Page {
        final Map<String, Binding> bindings = new LinkedHashMap<>();
        final List<NativeModuleSettings.Node> extra = new ArrayList<>();
        String notice = "";
        void bind(NativeModuleSettings.Option option, Supplier<Object> get, Consumer<String> set) {
            bindings.put(option.id(), new Binding(option, get, set, get.get()));
        }
        void toggle(String id, String label, Supplier<Object> get, Consumer<Boolean> set) {
            bind(NativeModuleSettings.Option.toggle(id, label), get, raw -> set.accept(bool(raw)));
        }
        void text(String id, String label, int max, Supplier<Object> get, Consumer<String> set) {
            bind(NativeModuleSettings.Option.text(id, label, max), get, raw -> set.accept(WaypointCatalogModel.text(raw, max)));
        }
        void numeric(String id, String label, Supplier<Object> get, Consumer<String> set) {
            bind(NativeModuleSettings.Option.number(id, label), get, set);
        }
        void choice(String id, String label, List<String> choices, Supplier<Object> get, Consumer<String> set) {
            bind(NativeModuleSettings.Option.choice(id, label, choices), get, raw -> {
                if (!choices.contains(raw)) throw new IllegalArgumentException("Unknown choice: " + raw);
                set.accept(raw);
            });
        }
        void action(String id, String label) { extra.add(new NativeModuleSettings.Action(id, label)); }
        public boolean structured() { return true; }
        public String description() { return notice; }
        public List<NativeModuleSettings.Option> options() { return bindings.values().stream().map(Binding::option).toList(); }
        public List<NativeModuleSettings.Node> nodes() {
            var nodes = new ArrayList<NativeModuleSettings.Node>();
            options().forEach(o -> nodes.add(new NativeModuleSettings.Item(o))); nodes.addAll(extra); return nodes;
        }
        private Binding binding(String id) {
            Binding b = bindings.get(id); if (b == null) throw new IllegalArgumentException("Unknown setting: " + id); return b;
        }
        public Object value(String id) { return binding(id).get.get(); }
        public Object defaultValue(String id) { return binding(id).defaults; }
        public void update(String id, String encoded) { binding(id).set.accept(encoded); }
        public boolean canReset(String id) { return false; }
        public void reset(String id) { throw new IllegalArgumentException("Saved waypoint data has no reset value"); }
        public void resetAll() { throw new IllegalArgumentException("Saved waypoint data has no reset value"); }
        public void performAction(String id) { throw new IllegalArgumentException("Unknown action: " + id); }
    }

    private final class Catalog extends Page {
        Catalog() {
            text("query", "Search names and worlds", 128, () -> query, value -> query = value);
            text("world", "World identity filter (empty = all)", 512, () -> world, value -> world = value);
            choice("dimension", "Dimension", DIMENSIONS, () -> dimension, value -> dimension = value);
            choice("type", "Waypoint type", List.of("All waypoints", "Normal waypoints", "Death waypoints"), () -> type, value -> type = value);
            action("add", "Create waypoint at player location"); action("group:new", "Create group");
            action("import", "Import waypoints"); action("export", "Export filtered waypoints");
            toggle("enabled", "Enabled", () -> host.settings().enabled, value -> host.settings().enabled = value);
            toggle("waypointBeams", "Waypoint beams", () -> host.settings().waypointBeams, value -> host.settings().waypointBeams = value);
            toggle("boxBorder", "Label box border", () -> host.settings().boxBorder, value -> host.settings().boxBorder = value);
            toggle("highlightWaypointBlock", "Highlight waypoint block", () -> host.settings().highlightWaypointBlock, value -> host.settings().highlightWaypointBlock = value);
            toggle("waypointShowDistance", "Show distance", () -> host.settings().waypointShowDistance, value -> host.settings().waypointShowDistance = value);
            toggle("textShadow", "Text shadow", () -> host.settings().textShadow, value -> host.settings().textShadow = value);
            toggle("deathWaypoint", "Create death waypoints", () -> host.settings().deathWaypoint, value -> host.settings().deathWaypoint = value);
            toggle("limitDeathWaypoints", "Limit saved death waypoints", () -> host.settings().limitDeathWaypoints, value -> host.settings().limitDeathWaypoints = value);
            toggle("addWaypointsFromChat", "Add waypoints from chat", () -> host.settings().addWaypointsFromChat, value -> host.settings().addWaypointsFromChat = value);
            toggle("confirmDelete", "Confirm deletion", () -> host.settings().confirmDelete, value -> host.settings().confirmDelete = value);
            toggle("onlyShowWhenLookingNear", "Only show labels when looking nearby", () -> host.settings().onlyShowWhenLookingNear, value -> host.settings().onlyShowWhenLookingNear = value);
            toggle("showIcons", "Show waypoint icons", () -> host.settings().showIcons, value -> host.settings().showIcons = value);
            bind(NativeModuleSettings.Option.slider("maxDeathWaypoints", "Maximum death waypoints", 1, 20, 1),
                    () -> host.settings().maxDeathWaypoints, value -> host.settings().maxDeathWaypoints = boundedInteger(value, 1, 20, "Maximum death waypoints"));
            bind(NativeModuleSettings.Option.slider("boxPadding", "Label padding", 1, 8, .5),
                    () -> host.settings().boxPadding, value -> host.settings().boxPadding = boundedFloat(value, 1, 8, "Label padding"));
            bind(NativeModuleSettings.Option.slider("highlightWaypointBlockLineWidth", "Block highlight line width", 1.5, 7.5, .5),
                    () -> host.settings().highlightWaypointBlockLineWidth, value -> host.settings().highlightWaypointBlockLineWidth = boundedFloat(value, 1.5f, 7.5f, "Line width"));
            bind(NativeModuleSettings.Option.slider("labelScale", "Waypoint label scale", .1, 2, .05),
                    () -> host.settings().labelScale, value -> host.settings().labelScale = boundedFloat(value, .1f, 2, "Label scale"));
            bind(NativeModuleSettings.Option.slider("iconScale", "Waypoint icon scale", .1, 3, .05),
                    () -> host.settings().iconScale, value -> host.settings().iconScale = boundedFloat(value, .1f, 3, "Icon scale"));
            bind(NativeModuleSettings.Option.keybind("addWaypoint", "Add waypoint key"),
                    () -> host.settings().addWaypoint, value -> host.settings().addWaypoint = value);
            bind(NativeModuleSettings.Option.keybind("toggleWaypoints", "Toggle waypoint labels key"),
                    () -> host.settings().toggleWaypoints, value -> host.settings().toggleWaypoints = value);
        }
        public String id() { return "waypoints.catalog"; }
        public String title() { return "Waypoints"; }
        public String description() { return (status.isEmpty() ? filtered().size() + " matching waypoints" : status); }
        public List<NativeModuleSettings.Option> options() {
            var options = new ArrayList<>(super.options());
            options.add(NativeModuleSettings.Option.choice("server", "Connection", servers()));
            options.add(NativeModuleSettings.Option.choice("sort", "Sort", SORTS));
            var groups = new ArrayList<>(List.of("All groups", "Ungrouped"));
            groups.addAll(namedGroups().keySet());
            options.add(NativeModuleSettings.Option.choice("group", "Group", groups));
            filtered().forEach(value -> options.add(NativeModuleSettings.Option.toggle("visible:" + WaypointCatalogModel.this.id(value), "Visible")));
            return options;
        }
        public Object value(String id) {
            return switch (id) {
                case "server" -> server; case "sort" -> SORTS.get(Math.clamp(host.manager().sortIndex, 0, SORTS.size() - 1));
                case "group" -> namedGroups().entrySet().stream().filter(e -> e.getValue().id.toString().equals(group)).map(Map.Entry::getKey).findFirst().orElse(group);
                default -> id.startsWith("visible:") ? find(id.substring(8)).visible
                        : id.equals(capturingKey) ? "Press a key or mouse button · Esc cancels" : super.value(id);
            };
        }
        public Object defaultValue(String id) { return value(id); }
        public void update(String id, String encoded) {
            switch (id) {
                case "server" -> { if (!servers().contains(encoded)) throw new IllegalArgumentException("Unknown connection"); server = encoded; }
                case "sort" -> { int index = SORTS.indexOf(encoded); if (index < 0) throw new IllegalArgumentException("Unknown sort");
                    host.requireWritable(); host.manager().sort(index); host.persistWaypoints(); }
                case "group" -> {
                    if (encoded.equals("All groups") || encoded.equals("Ungrouped")) group = encoded;
                    else { Waypoint.Group value = namedGroups().get(encoded); if (value == null) throw new IllegalArgumentException("Unknown group"); group = value.id.toString(); }
                }
                default -> {
                    if (id.startsWith("visible:")) {
                        host.requireWritable(); Waypoint value = find(id.substring(8));
                        if (value.forced || value.handledByServer) throw new IllegalStateException("Server-controlled waypoint cannot be toggled locally");
                        value.visible = bool(encoded); host.persistWaypoints();
                    } else if (List.of("query", "world", "dimension", "type").contains(id)) {
                        super.update(id, encoded);
                    } else {
                        super.update(id, encoded); host.settingsChanged();
                    }
                }
            }
        }
        public List<NativeModuleSettings.Node> nodes() {
            var nodes = new ArrayList<NativeModuleSettings.Node>();
            nodes.add(new NativeModuleSettings.Group("section:filters", "FILTERS", List.of(
                    new NativeModuleSettings.Item(bindings.get("query").option()),
                    new NativeModuleSettings.Item(bindings.get("world").option()),
                    new NativeModuleSettings.Item(bindings.get("dimension").option()),
                    new NativeModuleSettings.Item(bindings.get("type").option()),
                    new NativeModuleSettings.Item(NativeModuleSettings.Option.choice("server", "Connection", servers())),
                    new NativeModuleSettings.Item(NativeModuleSettings.Option.choice("group", "Group", options().stream().filter(o -> o.id().equals("group")).findFirst().orElseThrow().choices())),
                    new NativeModuleSettings.Item(NativeModuleSettings.Option.choice("sort", "Sort", SORTS))), true));
            nodes.add(new NativeModuleSettings.Group("section:render", "RENDER", List.of(
                    "enabled", "waypointBeams", "boxBorder", "highlightWaypointBlock", "waypointShowDistance", "textShadow", "onlyShowWhenLookingNear", "showIcons"
            ).stream().map(key -> (NativeModuleSettings.Node) new NativeModuleSettings.Item(bindings.get(key).option())).toList(), true));
            nodes.add(new NativeModuleSettings.Group("section:deaths", "DEATH WAYPOINTS", List.of(
                    "deathWaypoint", "limitDeathWaypoints", "maxDeathWaypoints", "confirmDelete", "addWaypointsFromChat"
            ).stream().map(key -> (NativeModuleSettings.Node) new NativeModuleSettings.Item(bindings.get(key).option())).toList(), false));
            nodes.add(new NativeModuleSettings.Group("section:style", "STYLE", List.of(
                    "boxPadding", "highlightWaypointBlockLineWidth", "labelScale", "iconScale", "addWaypoint", "toggleWaypoints"
            ).stream().map(key -> (NativeModuleSettings.Node) new NativeModuleSettings.Item(bindings.get(key).option())).toList(), false));
            nodes.addAll(extra);
            var groups = host.manager().groups.stream().sorted(Comparator.comparing(g -> g.name))
                    .map(g -> (NativeModuleSettings.Node) new NativeModuleSettings.Action("group:" + g.id, g.name)).toList();
            nodes.add(new NativeModuleSettings.Group("groups", "Groups", groups, false));
            for (Waypoint w : filtered()) {
                String key = WaypointCatalogModel.this.id(w);
                nodes.add(new NativeModuleSettings.Group("waypoint:" + key,
                        (w.visible ? "✓ " : "– ") + w.name + " · " + dimensionName(w) + " · " + w.server,
                        List.of(new NativeModuleSettings.Item(NativeModuleSettings.Option.toggle("visible:" + key, "Visible")),
                                new NativeModuleSettings.Action("edit:" + key, "Edit waypoint"),
                                new NativeModuleSettings.Action("delete:" + key, "Delete waypoint")), false));
            }
            return nodes;
        }
        private Waypoint find(String key) { return host.manager().waypoints.stream().filter(value -> WaypointCatalogModel.this.id(value).equals(key)).findFirst().orElseThrow(); }
        private static String keyName(int key) {
            if (key >= 65 && key <= 90) return Character.toString((char) key);
            if (key >= 48 && key <= 57) return Character.toString((char) key);
            return switch (key) {
                case 32 -> "SPACE"; case 256 -> "ESCAPE"; case 257 -> "ENTER"; case 258 -> "TAB";
                case 259 -> "BACKSPACE"; case 261 -> "DELETE"; case 290 -> "F1"; case 291 -> "F2";
                case 292 -> "F3"; case 293 -> "F4"; case 294 -> "F5"; case 295 -> "F6";
                case 296 -> "F7"; case 297 -> "F8"; case 298 -> "F9"; case 299 -> "F10";
                case 300 -> "F11"; case 301 -> "F12"; default -> "KEY_" + key;
            };
        }
        public boolean keyPressed(int key, int scanCode, int modifiers) {
            if (capturingKey == null) return false;
            if (key == 256) { capturingKey = null; return true; }
            host.requireWritable();
            update(capturingKey, keyName(key)); capturingKey = null; return true;
        }
        public boolean mousePressed(int button) {
            if (capturingKey == null) return false;
            if (button < 0 || button >= 16) return true;
            host.requireWritable(); update(capturingKey, "MOUSE_" + button); capturingKey = null; return true;
        }
        public boolean enabled(String id) {
            if (id.equals("add")) return host.playerLocation() != null;
            if (id.startsWith("visible:") || id.startsWith("edit:") || id.startsWith("delete:")) {
                Waypoint value = find(id.substring(id.indexOf(':') + 1)); return !value.forced && !value.handledByServer;
            }
            return true;
        }
        public void performAction(String action) {
            if (action.startsWith("delete:") && !host.settings().confirmDelete) {
                Waypoint value = find(action.substring(7));
                host.requireWritable();
                if (!host.manager().remove(value)) throw new IllegalStateException("Waypoint is forced or already removed");
                host.persistWaypoints(); status = "Deleted " + value.name; return;
            }
            if (action.equals("addWaypoint") || action.equals("toggleWaypoints")) { capturingKey = action; return; }
            super.performAction(action);
        }
        public NativeModuleSettings.Page childPage(String action) {
            if (action.equals("add")) {
                Waypoint position = host.playerLocation();
                if (position == null) throw new IllegalStateException("Join a world to create a waypoint at your location");
                return new Editor(null, position);
            }
            if (action.equals("group:new")) return new GroupEditor(null);
            if (action.equals("import")) return new ImportPage();
            if (action.equals("export")) return new ExportPage(filtered());
            if (action.startsWith("entry:") || action.startsWith("edit:") || action.startsWith("delete:")) {
                String key = action.substring(action.indexOf(':') + 1);
                Waypoint w = find(key);
                if (action.startsWith("delete:") && host.settings().confirmDelete) return new Confirmation("Delete " + w.name + "?", () -> {
                    host.requireWritable(); if (!host.manager().remove(w)) throw new IllegalStateException("Waypoint is forced or already removed"); host.persistWaypoints();
                });
                if (action.startsWith("delete:")) return null;
                return new Editor(w, w);
            }
            if (action.startsWith("group:")) return new GroupEditor(host.manager().group(UUID.fromString(action.substring(6))).orElseThrow());
            return null;
        }
    }
    private static String dimensionName(Waypoint w) {
        return switch (w.dimension) { case 0 -> "Overworld"; case -1 -> "Nether"; case 1 -> "End";
            case -999 -> "All dimensions"; default -> w.customDimensionKey == null ? Integer.toString(w.dimension) : w.customDimensionKey; };
    }

    private void renderBindings(Page page, Waypoint.RenderConfig config, boolean group) {
        page.toggle("showText", "Show text", () -> config.showText, v -> config.showText = v);
        page.text("icon", "Icon", 128, config::icon, config::icon);
        page.toggle("showBeam", "Show beam", () -> config.showBeam, v -> config.showBeam = v);
        page.toggle("highlightBlock", "Highlight block", () -> config.highlightBlock, v -> config.highlightBlock = v);
        page.toggle("showDistance", "Show distance", () -> config.showDistance, v -> config.showDistance = v);
        page.bind(NativeModuleSettings.Option.color("color", "Color"), () -> config.color.value,
                value -> config.color.value = color(config.color.value, value));
        page.toggle("chroma", "Chroma", () -> config.color.chroma, v -> config.color.chroma = v);
        page.bind(NativeModuleSettings.Option.slider("chromaSpeed", "Chroma speed", 1, 100, 1), () -> config.color.chromaSpeed,
                value -> { int speed = integer(value); if (speed < 1 || speed > 100) throw new IllegalArgumentException("Chroma speed must be 1–100"); config.color.chromaSpeed = speed; });
        page.choice("chromaType", "Chroma type", List.of("WAVE", "SHIFT"), () -> config.color.chromaType.name(),
                value -> config.color.chromaType = ChromaColor.Type.valueOf(value));
    }
    private static int color(int current, String encoded) {
        String raw = encoded.strip();
        if (!raw.startsWith("{")) {
            String hex = raw.replaceFirst("^(#|0[xX])", "");
            if (!hex.matches("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}")) throw new IllegalArgumentException("Use RRGGBB or AARRGGBB");
            return (int) (Long.parseLong(hex, 16) | (hex.length() == 6 ? 0xff000000L : 0));
        }
        float[] hsv = Color.RGBtoHSB(current >>> 16 & 255, current >>> 8 & 255, current & 255, null);
        double alpha = (current >>> 24) / 255d;
        for (var entry : Json.object(Json.parse(raw)).entrySet()) {
            double value = number(entry.getValue().toString());
            if (value < 0 || value > 1) throw new IllegalArgumentException("Color components must be 0–1");
            switch (entry.getKey()) {
                case "hue" -> hsv[0] = (float) value; case "saturation" -> hsv[1] = (float) value;
                case "brightness" -> hsv[2] = (float) value; case "opacity" -> alpha = value;
                default -> throw new IllegalArgumentException("Unknown color component");
            }
        }
        return (int) Math.round(alpha * 255) << 24 | Color.HSBtoRGB(hsv[0], hsv[1], hsv[2]) & 0xffffff;
    }

    private final class Editor extends Page implements EditorPage {
        private Waypoint original;
        private final Waypoint draft;
        Editor(Waypoint original, Waypoint source) {
            this.original = original; draft = copy(source);
            text("name", "Name", 128, () -> draft.name, value -> draft.name = value);
            text("server", "Connection identity", 512, () -> draft.server, value -> draft.server = value);
            text("world", "World identity (empty = any world)", 512, () -> draft.world, value -> draft.world = value);
            numeric("x", "X", () -> draft.location.x(), value -> draft.location = new Waypoint.Vec3(number(value), draft.location.y(), draft.location.z()));
            numeric("y", "Y", () -> draft.location.y(), value -> draft.location = new Waypoint.Vec3(draft.location.x(), number(value), draft.location.z()));
            numeric("z", "Z", () -> draft.location.z(), value -> draft.location = new Waypoint.Vec3(draft.location.x(), draft.location.y(), number(value)));
            var dimensions = new LinkedHashMap<String, Integer>();
            dimensions.put("minecraft:overworld", 0); dimensions.put("minecraft:the_nether", -1); dimensions.put("minecraft:the_end", 1);
            dimensions.putAll(host.manager().dimensions);
            for (Waypoint w : host.manager().waypoints) if (w.customDimensionKey != null && !w.customDimensionKey.isEmpty()) dimensions.putIfAbsent(w.customDimensionKey, w.dimension);
            if (draft.customDimensionKey != null && !draft.customDimensionKey.isEmpty()) dimensions.putIfAbsent(draft.customDimensionKey, draft.dimension);
            String current = dimensions.entrySet().stream().filter(e -> e.getValue() == draft.dimension).map(Map.Entry::getKey).findFirst().orElse("Dimension " + draft.dimension);
            dimensions.putIfAbsent(current, draft.dimension);
            choice("dimension", "Dimension", List.copyOf(dimensions.keySet()), () -> dimensions.entrySet().stream()
                    .filter(e -> e.getValue() == draft.dimension).map(Map.Entry::getKey).findFirst().orElse(current), value -> {
                draft.dimension = dimensions.get(value); draft.customDimensionKey = value.contains(":") ? value : null;
            });
            toggle("visible", "Visible", () -> draft.visible, value -> draft.visible = value);
            numeric("sortIndex", "Custom sort index (-1 = unset)", () -> draft.sortIndex, value -> {
                int index = integer(value); if (index < -1) throw new IllegalArgumentException("Sort index must be -1 or greater"); draft.sortIndex = index;
            });
            var groups = new LinkedHashMap<String, Waypoint.Group>(); groups.put("None", null);
            groups.putAll(namedGroups());
            choice("group", "Group", List.copyOf(groups.keySet()), () -> groups.entrySet().stream().filter(e -> e.getValue() == draft.group)
                    .map(Map.Entry::getKey).findFirst().orElse("None"), value -> draft.group = groups.get(value));
            renderBindings(this, draft.renderConfig, false);
            action("location", "Use current player location"); action("save", "Save waypoint");
            if (original != null) action("delete", "Delete waypoint");
            notice = "Edits apply when saved. Connection and world identities are retained exactly.";
        }
        public String id() { return "waypoints.editor." + (original == null ? "new" : WaypointCatalogModel.this.id(original)); }
        public String title() { return original == null ? "Create Waypoint" : "Edit Waypoint"; }
        public Waypoint original() { return original; }
        public Waypoint snapshot() { return copy(draft); }
        public boolean enabled(String id) {
            if (id.equals("location")) return host.playerLocation() != null;
            if (original == null) return true;
            if (original.forced || original.handledByServer) return false;
            return host.manager().waypoints.contains(original);
        }
        private void editable() {
            host.requireWritable();
            if (original != null && (original.forced || original.handledByServer || !host.manager().waypoints.contains(original)))
                throw new IllegalStateException("This waypoint is forced, controlled by a server, or was removed");
        }
        public void update(String id, String encoded) { editable(); super.update(id, encoded); }
        public void performAction(String action) {
            editable();
            if (action.equals("location")) {
                Waypoint player = host.playerLocation(); if (player == null) throw new IllegalStateException("Join a world first");
                draft.location = player.location; draft.world = player.world; draft.server = player.server;
                draft.dimension = player.dimension; draft.customDimensionKey = player.customDimensionKey;
                notice = "Player location copied into the draft"; return;
            }
            if (action.equals("save")) {
                draft.name = name(draft.name); validate(draft); validateDimension(host.manager(), draft, original);
                if (duplicate(host.manager().waypoints, draft, original)) throw new IllegalArgumentException("That name already exists in this connection and world");
                if (draft.group != null && !host.manager().groups.contains(draft.group)) throw new IllegalArgumentException("The selected group was removed");
                if (draft.group != null && draft.group.server != null && !draft.group.server.equals(draft.server))
                    throw new IllegalArgumentException("The selected group belongs to another connection");
                if (original == null) {
                    Waypoint value = copy(draft); if (!host.add(value)) throw new IllegalArgumentException("That name already exists in this connection and world"); original = value;
                } else {
                    host.waypointRenamed(original, draft.server, draft.world, draft.name);
                    if (original.renderConfig == Waypoint.RenderConfig.DEFAULT) original.renderConfig = new Waypoint.RenderConfig();
                    original.copyEditable(draft); original.server = draft.server; original.world = draft.world;
                    original.visible = draft.visible; original.sortIndex = draft.sortIndex; original.distance = -1;
                }
                host.persistWaypoints(); notice = "Waypoint saved"; status = notice; return;
            }
            if (action.equals("delete") && original != null) {
                if (!host.settings().confirmDelete) { delete(); return; }
                throw new IllegalStateException("Open Delete waypoint to confirm deletion");
            }
            super.performAction(action);
        }
        private void delete() {
            editable();
            if (!host.manager().remove(original)) throw new IllegalStateException("Waypoint could not be removed");
            host.persistWaypoints(); notice = "Waypoint deleted"; status = notice;
        }
        public NativeModuleSettings.Page childPage(String action) {
            if (!action.equals("delete") || original == null || !host.settings().confirmDelete) return null;
            editable(); return new Confirmation("Delete " + original.name + "?", this::delete);
        }
    }

    private final class Confirmation extends Page {
        private final String title;
        private final Runnable accept;
        private boolean done;
        Confirmation(String title, Runnable accept) { this.title = title; this.accept = accept; action("confirm", "Confirm deletion"); notice = "This removes the saved entry. Back cancels."; }
        public String id() { return "waypoints.confirm"; }
        public String title() { return title; }
        public boolean enabled(String id) { return !done; }
        public void performAction(String id) {
            if (!id.equals("confirm") || done) throw new IllegalStateException("Confirmation is no longer active");
            accept.run(); done = true; notice = "Deleted. Use Back to return to the list.";
        }
    }

    private final class GroupEditor extends Page {
        private Waypoint.Group original;
        private final Waypoint.Group draft;
        GroupEditor(Waypoint.Group original) {
            this.original = original; draft = new Waypoint.Group(original == null ? UUID.randomUUID() : original.id, original == null ? System.currentTimeMillis() : original.addedAtMs);
            draft.renderConfig = new Waypoint.RenderConfig();
            draft.name = original == null ? "New group" : original.name; draft.server = original == null ? host.currentServer() : original.server;
            if (original != null) { draft.renderConfig.copy(original.renderConfig); draft.renderOptionsOverrideMembers = original.renderOptionsOverrideMembers; }
            text("name", "Group name", 128, () -> draft.name, v -> draft.name = v);
            text("server", "Connection identity", 512, () -> draft.server == null ? "" : draft.server, v -> draft.server = v);
            toggle("override", "Override member render options", () -> draft.renderOptionsOverrideMembers, v -> draft.renderOptionsOverrideMembers = v);
            renderBindings(this, draft.renderConfig, true); action("save", "Save group");
            if (original != null) { action("delete", "Delete group, keep waypoints"); action("deleteMembers", "Delete group and its waypoints"); }
            notice = "Group beam, block, distance and color overrides follow the recovered renderer. Text eligibility remains per waypoint.";
        }
        public String id() { return "waypoints.group." + draft.id; }
        public String title() { return "Waypoint Group"; }
        public void performAction(String id) {
            if (!id.equals("save")) { super.performAction(id); return; }
            host.requireWritable(); draft.name = name(draft.name);
            if (draft.server == null || draft.server.isBlank()) throw new IllegalArgumentException("A connection identity is required");
            WaypointCatalogModel.text(draft.server, 512);
            if (original != null && host.manager().waypoints.stream().anyMatch(w -> w.group == original && (w.forced || w.handledByServer)))
                throw new IllegalStateException("This group contains forced or server-controlled waypoints and cannot be changed locally");
            if (original == null) {
                Waypoint.Group value = new Waypoint.Group(draft.id, draft.addedAtMs);
                value.name = draft.name; value.server = draft.server; value.renderOptionsOverrideMembers = draft.renderOptionsOverrideMembers;
                value.renderConfig = new Waypoint.RenderConfig(); value.renderConfig.copy(draft.renderConfig);
                if (!host.manager().addGroup(value)) throw new IllegalArgumentException("Group already exists"); original = value;
            } else {
                if (!host.manager().groups.contains(original)) throw new IllegalStateException("Group was removed");
                if (host.manager().waypoints.stream().anyMatch(w -> w.group == original && !w.server.equals(draft.server)))
                    throw new IllegalArgumentException("Move the group's waypoints to this connection before changing its identity");
                original.name = draft.name; original.server = draft.server; original.renderOptionsOverrideMembers = draft.renderOptionsOverrideMembers;
                if (original.renderConfig == Waypoint.RenderConfig.DEFAULT) original.renderConfig = new Waypoint.RenderConfig();
                original.renderConfig.copy(draft.renderConfig);
            }
            host.persistWaypoints(); notice = "Group saved";
        }
        public NativeModuleSettings.Page childPage(String action) {
            if ((!action.equals("delete") && !action.equals("deleteMembers")) || original == null) return null;
            return new Confirmation(action.equals("deleteMembers") ? "Delete group and all member waypoints?" : "Delete group and keep member waypoints?", () -> {
                host.requireWritable();
                if (host.manager().waypoints.stream().anyMatch(w -> w.group == original && (w.forced || w.handledByServer)))
                    throw new IllegalStateException("The group contains forced or server-controlled waypoints and cannot be changed locally");
                if (!host.manager().removeGroup(original.id, action.equals("deleteMembers"))) throw new IllegalStateException("Group was removed");
                host.persistWaypoints(); notice = "Group deleted";
            });
        }
    }

    private final class ExportPage extends Page {
        private final List<Waypoint> candidates;
        private final Map<String, Boolean> selected = new LinkedHashMap<>();
        private boolean deaths;
        private String path = "waypoints-export.json";
        ExportPage(List<Waypoint> values) {
            candidates = values.stream().filter(w -> !w.handledByServer).toList();
            text("path", "Export file (new file only)", 1024, () -> path, v -> path = v);
            toggle("deaths", "Include death waypoints", () -> deaths, v -> deaths = v);
            for (Waypoint w : candidates) { String id = "select:" + WaypointCatalogModel.this.id(w); selected.put(id, true);
                toggle(id, w.name + " · " + w.server + " · " + w.world, () -> selected.get(id), v -> selected.put(id, v)); }
            action("copy", "Copy selected waypoints"); action("export", "Export selected waypoints to file");
        }
        public String id() { return "waypoints.export"; }
        public String title() { return "Export Waypoints"; }
        public String description() { return notice.isEmpty() ? "Select local waypoints to export. Existing files are preserved." : notice; }
        private String document() {
            var values = candidates.stream().filter(w -> host.manager().waypoints.contains(w) && selected.get("select:" + WaypointCatalogModel.this.id(w)) && (deaths || !w.deathWaypoint)).toList();
            if (values.isEmpty()) throw new IllegalArgumentException("Select at least one waypoint");
            var groups = Json.map(); values.stream().map(w -> w.group).filter(Objects::nonNull).distinct().forEach(g -> groups.put(g.id.toString(), g.save()));
            return Json.write(Json.map("version", WaypointManager.VERSION, "groups", groups, "waypoints", host.manager().encode(values)));
        }
        public void performAction(String id) {
            String data = document();
            switch (id) { case "copy" -> host.clipboard(data); case "export" -> host.export(path, data); default -> { super.performAction(id); return; } }
            notice = id.equals("copy") ? "Selected waypoints copied" : "Exported to " + path;
        }
    }

    private final class ImportPage extends Page {
        private String path = "", context = "", format = "Lunar JSON";
        ImportPage() {
            var formats = new ArrayList<>(List.of("Lunar JSON")); formats.addAll(WaypointImporters.NAMES);
            choice("format", "Format", formats, () -> format, v -> format = v);
            text("path", "File or game directory (empty = clipboard)", 1024, () -> path, v -> path = v);
            text("context", "Source name (JourneyMap / Xaero / VoxelMap)", 512, () -> context, v -> context = v);
            action("preview", "Read and preview import");
            notice = "Lunar JSON accepts files or clipboard. Other formats use the recovered importers; use a game directory to discover stores.";
        }
        public String id() { return "waypoints.import"; }
        public String title() { return "Import Waypoints"; }
        public NativeModuleSettings.Page childPage(String action) {
            if (!action.equals("preview")) return null;
            host.requireWritable();
            if (format.equals("Lunar JSON")) return new ImportSelection(decode(path.isBlank() ? host.clipboard() : host.read(path)));
            WaypointImporters.Format external = WaypointImporters.Format.values()[WaypointImporters.NAMES.indexOf(format)];
            return new ImportSelection(host.external(external, path, context));
        }
    }
    private List<Waypoint> decode(String input) {
        var errors = new ArrayList<String>();
        var manager = new WaypointManager(new WaypointManager.Services() {
            public String read(String p) { throw new UnsupportedOperationException(); }
            public boolean exists(String p) { return false; } public boolean create(String p) { return false; }
            public void write(String p, String json) { throw new UnsupportedOperationException(); }
            public boolean saveBlocked() { return true; } public boolean worldMatches(String world) { return false; }
            public void publish(String p, Object value) { }
            public void failure(String op, Exception failure) { errors.add(op + ": " + failure.getMessage()); }
            public void openAddScreen(double x, double y, double z) { throw new UnsupportedOperationException(); }
            public String relativeDate(String key, long days) { return key; } public String dimensionName(String key) { return key; }
            public java.time.Clock clock() { return java.time.Clock.systemUTC(); }
        });
        Map<String, Object> root = Json.object(Json.parse(input));
        if (root.containsKey("version") && Json.number(root.get("version")) > WaypointManager.VERSION)
            throw new IllegalArgumentException("This file uses a newer waypoint version");
        if (!root.containsKey("waypoints")) throw new IllegalArgumentException("Expected a Lunar waypoint document");
        // Navigator's own import transport is {waypoints: ...} without a file version.
        // Only versioned files enter the file migration stages.
        if (root.containsKey("version")) manager.migrate(root);
        if (root.containsKey("groups")) manager.loadGroups(Json.object(root.get("groups")));
        List<Waypoint> values = manager.decode(root);
        if (!errors.isEmpty()) throw new IllegalArgumentException(String.join("; ", errors));
        values.forEach(WaypointCatalogModel::validate); return values;
    }
    private final class ImportSelection extends Page {
        private final List<Waypoint> values;
        private final Map<String, Boolean> selected = new LinkedHashMap<>();
        private boolean done;
        ImportSelection(List<Waypoint> imported) {
            values = imported.stream().map(WaypointCatalogModel::copy).toList();
            for (int i = 0; i < values.size(); i++) {
                Waypoint w = values.get(i); validate(w); String id = "select:" + i; selected.put(id, true);
                toggle(id, w.name + " · " + w.server + " · " + dimensionName(w), () -> selected.get(id), value -> selected.put(id, value));
            }
            action("import", "Import selected waypoints"); notice = values.size() + " parsed waypoints. Existing names are skipped; identities are retained.";
        }
        public String id() { return "waypoints.import.selection"; }
        public String title() { return "Select Waypoints to Import"; }
        public boolean enabled(String id) { return !done; }
        public void performAction(String id) {
            if (!id.equals("import")) { super.performAction(id); return; }
            if (done) throw new IllegalStateException("This import has already finished");
            host.requireWritable();
            var accepted = new ArrayList<Waypoint>(); int skipped = 0;
            for (int i = 0; i < values.size(); i++) if (selected.get("select:" + i)) {
                Waypoint w = values.get(i); validate(w);
                if (duplicate(host.manager().waypoints, w, null) || duplicate(accepted, w, null)) { skipped++; continue; }
                accepted.add(w);
            }
            if (accepted.isEmpty()) throw new IllegalArgumentException(skipped == 0 ? "Select at least one waypoint" : "All selected names already exist");
            validateDimensions(host.manager(), accepted, null);
            for (Waypoint w : accepted) {
                if (w.group != null && w.group.server != null && !w.group.server.equals(w.server))
                    throw new IllegalArgumentException("An imported group belongs to a different connection");
                Waypoint.Group existing = w.group == null ? null : host.manager().group(w.group.id).orElse(null);
                if (existing != null && existing.server != null && !existing.server.equals(w.server))
                    throw new IllegalArgumentException("An existing group belongs to a different connection");
            }
            // Resolve group IDs before adding members, retaining an existing group's identity.
            for (Waypoint w : accepted) if (w.group != null) {
                Waypoint.Group incoming = w.group;
                Waypoint.Group existing = host.manager().group(incoming.id).orElse(null);
                if (existing == null) { host.manager().addGroup(incoming); existing = incoming; }
                w.group = existing;
            }
            int added = 0;
            for (Waypoint w : accepted) if (host.add(w)) added++; else skipped++;
            host.persistWaypoints(); done = true; notice = "Imported " + added + " waypoints; skipped " + skipped + " duplicate names";
            if (accepted.stream().anyMatch(w -> w.skyBlockWaypoint)) notice += ". SkyBlock entries retain their location metadata; rendering requires the original SkyBlock identity integration.";
            status = notice;
        }
    }
}
