package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.menu.NativeModuleSettings;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/** Standalone provider-boundary checks; run main with compiled client/main classes and Gson. */
public final class WebModuleSettingsContractTest {
    private static int assertions;

    public static void main(String[] args) {
        widgetsAndOriginalOperations();
        nativeColorFallbacks();
        cacheAndLiveDiscovery();
        preservesLargeHiddenTrees();
        System.out.println("WebModuleSettingsContractTest: " + assertions + " assertions passed");
    }

    private static void widgetsAndOriginalOperations() {
        TestPage page = new TestPage("inventory-mod", List.of(
                NativeModuleSettings.Option.toggle("enabled", "Enabled"),
                NativeModuleSettings.Option.slider("scale", "Scale", .25, 5, .05),
                NativeModuleSettings.Option.number("signed", "Signed value"),
                NativeModuleSettings.Option.text("text%2Ewith%25dots", "Text", 20),
                NativeModuleSettings.Option.choice("mode", "Mode", List.of("LEFT", "RIGHT")),
                NativeModuleSettings.Option.color("tint%2Ehex", "Tint"),
                NativeModuleSettings.Option.toggle("tint%2Echroma", "Chroma"),
                NativeModuleSettings.Option.slider("tint%2EchromaSpeed", "Chroma speed", 1, 100, 1),
                NativeModuleSettings.Option.choice("tint%2EchromaType", "Chroma type", List.of("STATIC", "WAVE")),
                NativeModuleSettings.Option.keybind("key", "Key"),
                NativeModuleSettings.Option.toggle("@web:native", "Source namespace collision")));
        page.put("enabled", true); page.put("scale", 1.0); page.put("signed", -12.5);
        page.put("text%2Ewith%25dots", "original"); page.put("mode", "LEFT"); page.put("tint%2Ehex", 0x80402010);
        page.put("tint%2Echroma", false); page.put("tint%2EchromaSpeed", 40); page.put("tint%2EchromaType", "STATIC");
        page.put("key", "CTRL + L"); page.put("@web:native", false);
        page.nodes = List.of(new NativeModuleSettings.Group("root", "Root", List.of(
                new NativeModuleSettings.Item(page.option("enabled")),
                new NativeModuleSettings.Group("hidden", "Hidden", List.of(
                        new NativeModuleSettings.Item(page.option("text%2Ewith%25dots"))), false, ignored -> false),
                new NativeModuleSettings.Action("save", "Save settings")), true));
        List<String> nativeRoutes = new ArrayList<>();
        AtomicBoolean enabled = new AtomicBoolean(true);
        WebModuleSettings.Module module = module(page, "INVENTORY_MOD", enabled, null);
        WebModuleSettings.Module child = module(new TestPage("inventory-hud", List.of()), "INVENTORY_HUD", new AtomicBoolean(), "inventory-mod");
        WebModuleSettings provider = new WebModuleSettings(() -> List.of(module, child), nativeRoutes::add, () -> 0L);
        check(provider.payload("other", "") == null && provider.payload("settings", "other") == null, "unhandled payloads");
        JsonObject data = provider.payload("settings", "").getAsJsonObject();
        JsonArray feature = data.getAsJsonObject("features").getAsJsonArray("INVENTORY_MOD");
        check(data.get("ownerCount").getAsInt() == 2 && data.get("optionCount").getAsInt() == page.options.size(), "all owners and declared options counted");
        check(find(feature, "text%2Ewith%25dots").get("isHidden").getAsBoolean(), "hidden descendant retained");
        check(find(feature, "scale").get("type").getAsString().equals("slider"), "original slider schema");
        check(find(feature, "signed").get("type").getAsString().equals("text") && find(feature, "signed").get("value").getAsString().equals("-12.5"), "signed number uses actual text widget");
        check(!find(feature, "signed").has("min") && !find(feature, "signed").has("max")
                && !find(feature, "signed").get("hasRange").getAsBoolean(), "unbounded number cannot be clamped to sentinel zero by compatibility adapter");
        check(find(feature, "key").getAsJsonArray("clashesWith").isEmpty(), "key widget has its required clash model");
        JsonObject color = find(feature, "tint%2Ehex");
        check(color.get("alpha").getAsDouble() == 128 / 255.0 && color.getAsJsonObject("chroma").getAsJsonObject("chromaType").getAsJsonArray("choices").size() == 2, "complete original color model");
        check(color.get("chromaAllowed").getAsBoolean(), "live sibling chroma supported");
        check(color.get("type").getAsString().equals("color_picker"), "fully representable color retains original widget");
        JsonObject mods = provider.payload("mods", "").getAsJsonObject();
        JsonObject root = mods.getAsJsonArray("details").get(0).getAsJsonObject();
        check(root.getAsJsonArray("children").size() == 1 && root.get("featureId").getAsString().equals("INVENTORY_MOD"), "module children and source feature key");
        check(provider.action("mods", "setEnabled", args("inventory-mod", "false")) && !enabled.get(), "module enable operation");
        check(provider.action("mods", "toggle", args("INVENTORY_MOD")) && enabled.get(), "module toggle accepts source key");
        check(!provider.action("mods", "invented", args()) && !provider.action("settings", "update", args("GENERAL", "unknown", "false", "")), "unhandled actions fall through");
        check(provider.action("settings", "update", args("FEATURE", "text%2Ewith%25dots", "\"literal\"", "INVENTORY_MOD")), "original feature operation signature");
        check(page.value("text%2Ewith%25dots").equals("\"literal\""), "raw text including quotes is preserved");
        provider.action("settings", "update", args("FEATURE", "signed", "-99.75", "INVENTORY_MOD"));
        check(page.value("signed").toString().equals("-99.75"), "signed numeric edit reaches page");
        int before = page.writes;
        rejects(() -> provider.action("settings", "update", args("FEATURE", "scale", "200", "INVENTORY_MOD")), "recovered range enforced");
        rejects(() -> provider.action("settings", "update", args("FEATURE", "signed", "NaN", "INVENTORY_MOD")), "non-finite number rejected");
        rejects(() -> provider.action("settings", "update", args("FEATURE", "enabled", "yes", "INVENTORY_MOD")), "invalid boolean rejected");
        rejects(() -> provider.action("settings", "update", args("FEATURE", "mode", "INVALID", "INVENTORY_MOD")), "unknown choice rejected");
        rejects(() -> provider.action("settings", "update", args("FEATURE", "text%2Ewith%25dots", "x".repeat(21), "INVENTORY_MOD")), "source text length enforced");
        check(page.writes == before, "validation fails before mutation");
        provider.action("settings", "update", args("FEATURE", "tint%2Ehex", "{\"hex\":\"#ff0000\",\"opacity\":0.25,\"chroma\":{\"chroma\":true,\"chromaSpeed\":12,\"chromaType\":\"WAVE\"}}", "INVENTORY_MOD"));
        check(((Number) page.value("tint%2Ehex")).intValue() == 0x40ff0000, "original hex/HSV color patch translated to page ARGB");
        check(page.value("tint%2Echroma").equals(true) && page.value("tint%2EchromaType").equals("WAVE"), "color chroma uses actual sibling setters");
        provider.action("settings", "reset", args("FEATURE", "signed", "INVENTORY_MOD"));
        check(page.value("signed").equals(-12.5) && page.resets == 1, "single reset delegates to captured page defaults");
        provider.action("settings", "invokeAction", args("FEATURE", "save", "INVENTORY_MOD"));
        check(page.action.equals("save"), "page action delegation");
        feature = provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").getAsJsonArray("INVENTORY_MOD");
        String nativeId = findByName(feature, "Native settings").get("id").getAsString();
        check(!nativeId.equals("@web:native"), "generated action avoids source option collision");
        provider.action("settings", "invokeAction", args("FEATURE", nativeId, "INVENTORY_MOD"));
        provider.action("settings", "setEditingKeybind", args("FEATURE", "key", "INVENTORY_MOD"));
        check(nativeRoutes.equals(List.of("inventory-mod", "inventory-mod")), "native supplemental callback receives browser page id");
        String resetId = findByName(feature, "Reset settings").get("id").getAsString();
        provider.action("settings", "invokeAction", args("FEATURE", resetId, "INVENTORY_MOD"));
        check(page.resetAll == 1 && page.value("tint%2Echroma").equals(false), "whole-page reset owns hidden/default behavior");
    }

    private static void nativeColorFallbacks() {
        TestPage page = new TestPage("colors", List.of(
                NativeModuleSettings.Option.color("plain", "Plain color"),
                NativeModuleSettings.Option.color("nested.hex", "Nested color"),
                NativeModuleSettings.Option.toggle("nested%2Echroma", "Literal dotted chroma"),
                NativeModuleSettings.Option.number("nested%2EchromaSpeed", "Literal dotted speed"),
                NativeModuleSettings.Option.choice("nested%2EchromaType", "Literal dotted type", List.of("WAVE", "SHIFT")),
                NativeModuleSettings.Option.color("restricted", "Restricted color"),
                NativeModuleSettings.Option.toggle("restricted.chroma", "Chroma"),
                NativeModuleSettings.Option.slider("restricted.chromaSpeed", "Speed", 1, 100, 1),
                NativeModuleSettings.Option.choice("restricted.chromaType", "Type", List.of("WAVE", "SHIFT")),
                NativeModuleSettings.Option.action("resourcePacks", "Resource packs")));
        page.put("plain", 0xff123456); page.put("nested.hex", 0xffabcdef);
        page.put("nested%2Echroma", false); page.put("nested%2EchromaSpeed", 40); page.put("nested%2EchromaType", "WAVE");
        page.put("restricted", 0xff102030); page.put("restricted.chroma", false);
        page.put("restricted.chromaSpeed", 40); page.put("restricted.chromaType", "WAVE");
        page.put("restricted.alphaAllowed", false);
        page.put("resourcePacks", "");
        List<String> nativeRoutes = new ArrayList<>();
        WebModuleSettings.Module module = module(page, "COLORS", new AtomicBoolean(), null);
        WebModuleSettings provider = new WebModuleSettings(() -> List.of(module), nativeRoutes::add, () -> 0L);
        JsonArray tree = provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").getAsJsonArray("COLORS");
        for (String id : List.of("plain", "nested.hex", "restricted")) {
            JsonObject option = find(tree, id);
            check(option.get("type").getAsString().equals("button") && option.get("nativeSupplemental").getAsBoolean(), "unrepresentable color uses original native action badge: " + id);
            provider.action("settings", "invokeAction", args("FEATURE", id, "COLORS"));
        }
        check(!find(tree, "nested.hex").get("chromaAllowed").getAsBoolean(), "literal dotted sibling never binds to nested codec path");
        check(find(tree, "resourcePacks").get("nativeKind").getAsString().equals("ACTION"), "declared action retains option metadata");
        provider.action("settings", "update", args("FEATURE", "plain", "{\"hex\":\"ffffff\"}", "COLORS"));
        check(page.writes == 0 && nativeRoutes.equals(List.of("colors", "colors", "colors", "colors")), "unsupported color updates open native route without inventing behavior");
    }

    private static void cacheAndLiveDiscovery() {
        TestPage page = new TestPage("fps", List.of(NativeModuleSettings.Option.toggle("enabled", "Enabled")));
        page.put("enabled", true);
        AtomicLong time = new AtomicLong();
        List<WebModuleSettings.Module> registered = new ArrayList<>();
        registered.add(module(page, "FPS", new AtomicBoolean(true), null));
        WebModuleSettings provider = new WebModuleSettings(() -> List.copyOf(registered), ignored -> {}, time::get);
        JsonObject first = provider.payload("settings", "").getAsJsonObject();
        first.getAsJsonObject("features").remove("FPS");
        check(provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").has("FPS"), "payload consumers cannot mutate cached model");
        check(page.ticks == 1, "polls reuse bounded snapshot and adapters");
        page.values.put("enabled", false);
        time.set(250_000_000L);
        JsonArray refreshed = provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").getAsJsonArray("FPS");
        check(!find(refreshed, "enabled").get("value").getAsBoolean() && page.ticks == 2, "external edits become live at expiry");
        provider.action("settings", "update", args("FEATURE", "enabled", "true", "FPS"));
        refreshed = provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").getAsJsonArray("FPS");
        check(find(refreshed, "enabled").get("value").getAsBoolean(), "mutation invalidates immediately");
        TestPage later = new TestPage("pack-organizer", List.of());
        registered.add(module(later, "PACK_ORGANIZER", new AtomicBoolean(), null));
        check(provider.payload("settings", "").getAsJsonObject().get("ownerCount").getAsInt() == 2, "late registrations invalidate discovery");
        registered.removeFirst();
        check(!provider.payload("settings", "").getAsJsonObject().getAsJsonObject("features").has("FPS"), "removed owner disappears");
    }

    private static void preservesLargeHiddenTrees() {
        List<WebModuleSettings.Module> modules = new ArrayList<>();
        for (int owner = 0; owner < 99; owner++) {
            int count = owner == 98 ? 45 : 39;
            List<NativeModuleSettings.Option> options = new ArrayList<>();
            for (int option = 0; option < count; option++) options.add(NativeModuleSettings.Option.number("field." + option, "Field " + option));
            TestPage page = new TestPage("module-" + owner, options);
            for (var option : options) page.put(option.id(), 0);
            List<NativeModuleSettings.Node> children = options.stream().map(NativeModuleSettings.Item::new).map(value -> (NativeModuleSettings.Node) value).toList();
            for (int depth = 0; depth < 40; depth++) children = List.of(new NativeModuleSettings.Group("depth-" + depth, "Depth " + depth, children, false, ignored -> false));
            page.nodes = children;
            modules.add(module(page, "SOURCE_" + owner, new AtomicBoolean(), null));
        }
        WebModuleSettings provider = new WebModuleSettings(() -> modules, ignored -> {}, () -> 0L);
        JsonObject settings = provider.payload("settings", "").getAsJsonObject();
        check(settings.get("ownerCount").getAsInt() == 99 && settings.get("optionCount").getAsInt() == 3867, "large contract fixture retains every owner/option");
        int represented = 0;
        for (JsonElement feature : settings.getAsJsonObject("features").asMap().values()) represented += countOptions(feature.getAsJsonArray());
        check(represented == 3867, "deep hidden descendants are never truncated");
    }

    private static int countOptions(JsonArray nodes) {
        int count = 0;
        for (JsonElement node : nodes) {
            JsonObject model = node.getAsJsonObject();
            if (model.has("nativeKind")) count++;
            count += countOptions(model.getAsJsonArray("children"));
        }
        return count;
    }

    private static WebModuleSettings.Module module(TestPage page, String feature, AtomicBoolean enabled, String parent) {
        return new WebModuleSettings.Module(page.id(), feature, page.title(), page.description(), List.of("hud"), List.of(page.id()),
                parent, enabled::get, enabled::set, () -> page);
    }

    private static JsonArray args(String... values) { JsonArray args = new JsonArray(); for (String value : values) args.add(value); return args; }

    private static JsonObject find(JsonArray nodes, String id) {
        for (JsonElement node : nodes) {
            JsonObject model = node.getAsJsonObject();
            if (model.get("id").getAsString().equals(id)) return model;
            JsonObject found = find(model.getAsJsonArray("children"), id);
            if (found != null) return found;
        }
        return null;
    }

    private static JsonObject findByName(JsonArray nodes, String name) {
        for (JsonElement node : nodes) {
            JsonObject model = node.getAsJsonObject();
            if (model.get("name").getAsString().equals(name)) return model;
            JsonObject found = findByName(model.getAsJsonArray("children"), name);
            if (found != null) return found;
        }
        return null;
    }

    private static void check(boolean value, String message) { assertions++; if (!value) throw new AssertionError(message); }
    private static void rejects(Runnable action, String message) {
        try { action.run(); } catch (IllegalArgumentException expected) { check(true, message); return; }
        throw new AssertionError(message);
    }

    private static final class TestPage implements NativeModuleSettings.Page {
        final String id;
        final List<NativeModuleSettings.Option> options;
        final Map<String, Object> values = new LinkedHashMap<>(), defaults = new LinkedHashMap<>();
        List<NativeModuleSettings.Node> nodes;
        int ticks, writes, resets, resetAll;
        String action;
        TestPage(String id, List<NativeModuleSettings.Option> options) { this.id = id; this.options = options; }
        void put(String id, Object value) { values.put(id, value); defaults.put(id, value); }
        NativeModuleSettings.Option option(String id) { return options.stream().filter(value -> value.id().equals(id)).findFirst().orElseThrow(); }
        public String id() { return id; }
        public String title() { return id; }
        public String description() { return "Settings for " + id; }
        public List<NativeModuleSettings.Option> options() { return options; }
        public List<NativeModuleSettings.Node> nodes() { return nodes == null ? NativeModuleSettings.Page.super.nodes() : nodes; }
        public Object value(String id) { if (!values.containsKey(id)) throw new IllegalArgumentException(id); return values.get(id); }
        public Object defaultValue(String id) { return defaults.get(id); }
        public void tick() { ticks++; }
        public void update(String id, String encoded) {
            writes++;
            Object value = switch (option(id).kind()) {
                case TOGGLE -> Boolean.parseBoolean(encoded);
                case SLIDER, NUMBER -> Double.parseDouble(encoded);
                case COLOR -> (int) Long.parseLong(encoded, 16);
                default -> encoded;
            };
            values.put(id, value);
        }
        public void reset(String id) { resets++; values.put(id, defaults.get(id)); }
        public void resetAll() { resetAll++; values.clear(); values.putAll(defaults); }
        public void performAction(String id) { action = id; }
    }
}
