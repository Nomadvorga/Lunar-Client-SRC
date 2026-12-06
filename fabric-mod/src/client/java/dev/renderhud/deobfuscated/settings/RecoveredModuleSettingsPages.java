package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.inventorypack.settings.InventoryModuleSettingsPages;
import dev.renderhud.inventorypack.settings.InventorySettingsLabels;
import dev.renderhud.menu.NativeModuleSettings;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Live Lunar pages; the registered source owners retain validation, callbacks and storage. */
public final class RecoveredModuleSettingsPages {
    private static final Set<String> MODEL_PAGES = Set.of("3d-skins", "one-seven-visuals", "overlay-mod", "shields");
    private static final Set<String> CODEC_PAGES = Set.of("3d-skins", "one-seven-visuals", "overlay-mod", "shields",
            "fov", "fog", "weather-changer", "2d-items", "item-physics", "hit-color", "glint-colorizer",
            "particle-changer", "mob-size", "item-customizer", "block-outline", "shiny-pots",
            "hurt-cam", "damage-tint", "chunk-borders", "hitbox");
    private RecoveredModuleSettingsPages() { }

    public static NativeModuleSettings.Page create(String id) {
        var inventory = InventoryModuleSettingsPages.create(id);
        if (inventory != null) return inventory;
        var bridge = PortableModuleRegistry.instance().find(id);
        return bridge == null ? null : new PortablePage(bridge);
    }

    private record Binding(NativeModuleSettings.Option option, Object value, Object defaults,
                           String path, boolean codec, Class<?> type) { }

    private static final class PortablePage implements NativeModuleSettings.Page {
        private final ModuleBridge bridge;
        private final Map<String, PortableSettings.Option> defaults = new LinkedHashMap<>();
        private final JsonObject codecDefaults;
        private List<Binding> cachedBindings;

        PortablePage(ModuleBridge bridge) {
            this.bridge = bridge;
            var registry = PortableModuleRegistry.instance();
            registry.defaultOptions(bridge.id()).forEach(option -> defaults.put(option.path(), option));
            codecDefaults = registry.defaults(bridge.id());
        }
        public String id() { return bridge.id(); }
        public String title() { return DeobfuscatedSettingsCatalog.moduleName(bridge); }
        public String description() {
            return InventorySettingsLabels.translate("features." + bridge.sourceId() + ".details.description", "");
        }

        private List<Binding> bindings() {
            if (cachedBindings != null) return cachedBindings;
            List<Binding> result = new ArrayList<>();
            if (CODEC_PAGES.contains(id())) {
                collectCodec(bridge.save(), codecDefaults, "", result);
            } else {
                for (var option : PortableSettings.options(bridge.settings())) {
                    var def = defaults.get(option.path());
                    result.add(new Binding(option(option.path(), option.type(), option.value(), option.choices()),
                            option.value(), def == null ? null : def.value(), option.path(), false, option.type()));
                }
                List<String> supplemental = switch (id()) {
                    case "hypixel-mod" -> List.of("levelHeadSource", "autoGGMessage");
                    case "hypixel-tps" -> List.of("window");
                    case "clock" -> List.of("militaryTime", "showAmPm");
                    case "cps" -> List.of("rightClick");
                    case "momentum" -> List.of("averagingPeriod");
                    case "zoom" -> List.of("zoomDivisor", "zoomScrollSpeed", "cameraSensitivity");
                    case "scrollable-tooltips" -> List.of("tooltipFreeScroll", "lineShiftMode");
                    default -> List.of();
                };
                if (!supplemental.isEmpty()) {
                    JsonObject extra = new JsonObject(), extraDefaults = new JsonObject(), current = bridge.save();
                    for (String key : supplemental) {
                        if (current.has(key)) extra.add(key, current.get(key));
                        if (codecDefaults.has(key)) extraDefaults.add(key, codecDefaults.get(key));
                    }
                    collectCodec(extra, extraDefaults, "", result);
                }
            }
            return cachedBindings = List.copyOf(result);
        }

        private void collectCodec(JsonObject object, JsonObject defaults, String prefix, List<Binding> result) {
            for (var entry : object.entrySet()) {
                String path = prefix + escape(entry.getKey());
                if (id().equals("one-seven-visuals") && (path.startsWith("legacyItems") || path.startsWith("legacyAnimations"))) continue;
                JsonElement value = entry.getValue(), def = defaults == null ? null : defaults.get(entry.getKey());
                if (value.isJsonObject()) collectCodec(value.getAsJsonObject(),
                        def != null && def.isJsonObject() ? def.getAsJsonObject() : null, path + ".", result);
                else if (value.isJsonPrimitive()) {
                    JsonPrimitive scalar = value.getAsJsonPrimitive();
                    boolean hex = unescape(path).endsWith(".hex");
                    Object defaultValue = def != null && def.isJsonPrimitive() ? codecScalar(def.getAsJsonPrimitive(), hex) : null;
                    Object decoded = defaultValue instanceof String ? scalar.getAsString() : codecScalar(scalar, hex);
                    Object shape = defaultValue == null ? decoded : defaultValue;
                    Class<?> type = shape instanceof Boolean ? boolean.class : shape instanceof BigDecimal number
                            ? number.scale() <= 0 ? long.class : Number.class : shape instanceof Number ? int.class : String.class;
                    String colorPath = unescape(path).replaceFirst("\\.hex$", "");
                    var option = hex ? NativeModuleSettings.Option.color(path, label(colorPath.substring(colorPath.lastIndexOf('.') + 1)))
                            : option(path, type, decoded, codecChoices(path, decoded));
                    result.add(new Binding(option, decoded, defaultValue, path, true, type));
                }
            }
        }

        public List<NativeModuleSettings.Option> options() { return bindings().stream().map(Binding::option).toList(); }
        public boolean structured() { return true; }
        public void tick() { cachedBindings = null; }
        public List<NativeModuleSettings.Node> nodes() {
            Tree tree = new Tree();
            for (var binding : bindings()) tree.add(unescape(binding.path()).split("\\."), 0,
                    new NativeModuleSettings.Item(binding.option()));
            List<NativeModuleSettings.Node> nodes = new ArrayList<>(tree.nodes(""));
            List<NativeModuleSettings.Node> actions = new ArrayList<>();
            // Full model codecs are already on this page, so their old editor action is redundant.
            if (!MODEL_PAGES.contains(id())) {
                var live = bridge.actions();
                for (int i = 0; i < live.size(); i++) actions.add(new NativeModuleSettings.Action("action:" + i, live.get(i).label()));
            }
            actions.add(new NativeModuleSettings.Action("save", "Save settings"));
            nodes.add(new NativeModuleSettings.Group("section:actions", "Actions", actions, true));
            return List.copyOf(nodes);
        }

        private Binding binding(String id) {
            return bindings().stream().filter(binding -> binding.option().id().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Setting is no longer available: " + id));
        }
        public Object value(String id) { return binding(id).value(); }
        public Object defaultValue(String id) { return binding(id).defaults(); }
        public boolean canReset(String id) { return binding(id).defaults() != null; }

        public void update(String id, String encoded) {
            Binding binding = binding(id);
            String value = binding.option().kind() == NativeModuleSettings.Kind.COLOR
                    ? Integer.toString(SettingsColorCodec.decode(((Number) binding.value()).intValue(), encoded)) : encoded;
            mutate(() -> {
                if (binding.codec()) {
                    JsonObject updated = bridge.save().deepCopy();
                    String[] path = binding.path().split("\\.");
                    JsonObject owner = updated;
                    for (int i = 0; i < path.length - 1; i++) owner = owner.getAsJsonObject(unescape(path[i]));
                    JsonPrimitive next = encode(binding, value);
                    owner.add(unescape(path[path.length - 1]), next);
                    if (id().equals("scrollable-tooltips") && next.isBoolean() && next.getAsBoolean()) {
                        // Loading both flags in source order must retain the setter's mutual exclusion.
                        if (binding.path().equals("tooltipFreeScroll")) updated.addProperty("lineShiftMode", false);
                        else if (binding.path().equals("lineShiftMode")) updated.addProperty("tooltipFreeScroll", false);
                    }
                    if (id().equals("block-outline") && value.equals("RAINBOW")) {
                        if (binding.path().equals("blockOutlineMode")) updated.addProperty("blockOutlineColor.chroma", true);
                        else if (binding.path().equals("blockOverlayMode")) updated.addProperty("blockOverlayColor.chroma", true);
                    }
                    bridge.load(updated);
                } else PortableSettings.change(bridge.settings(), binding.path(), value);
            });
        }

        private JsonPrimitive encode(Binding binding, String value) {
            if (unescape(binding.path()).endsWith(".hex"))
                return new JsonPrimitive(String.format(Locale.ROOT, "%08x", Integer.parseInt(value)));
            if (binding.value() instanceof Boolean) {
                if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("Boolean required");
                return new JsonPrimitive(Boolean.parseBoolean(value));
            }
            if (binding.value() instanceof Number) {
                BigDecimal number = new BigDecimal(value);
                if (!Double.isFinite(number.doubleValue()) || !Float.isFinite(number.floatValue()))
                    throw new IllegalArgumentException("Enter a finite number");
                if (binding.path().endsWith("sneakSpeed") && (number.doubleValue() < 0 || number.doubleValue() > 2))
                    throw new IllegalArgumentException("Sneak speed must be between 0 and 2");
                if (binding.type() == long.class) return new JsonPrimitive(number.longValueExact());
                if (binding.type() == int.class) return new JsonPrimitive(number.intValueExact());
                return new JsonPrimitive(number.scale() <= 0 ? number.setScale(1) : number);
            }
            if (!binding.option().choices().isEmpty() && !binding.option().choices().contains(value))
                throw new IllegalArgumentException("Unknown choice: " + value);
            return new JsonPrimitive(value);
        }

        private void mutate(Runnable mutation) {
            JsonObject before = bridge.save().deepCopy();
            JsonObject fields = PortableSettings.save(bridge.settings());
            try {
                mutation.run();
                PortableModuleRegistry.instance().save(bridge);
            }
            catch (java.io.UncheckedIOException failure) {
                // Retain a valid change after an unsuccessful disk write; Save settings retries it.
                throw failure;
            }
            catch (RuntimeException failure) {
                try { bridge.load(before); PortableSettings.load(bridge.settings(), fields); bridge.changed(); }
                catch (RuntimeException rollback) { failure.addSuppressed(rollback); }
                throw failure;
            }
            finally { cachedBindings = null; }
        }

        public void reset(String id) {
            var binding = binding(id);
            if (binding.defaults() == null) return;
            Object value = binding.defaults();
            update(id, binding.option().kind() == NativeModuleSettings.Kind.COLOR
                    ? String.format(Locale.ROOT, "%08X", ((Number) value).intValue())
                    : value instanceof Enum<?> choice ? choice.name() : String.valueOf(value));
        }
        public void resetAll() {
            boolean enabled = bridge.enabled();
            mutate(() -> { bridge.load(codecDefaults.deepCopy()); bridge.enabled(enabled); });
        }
        public void performAction(String id) {
            if (id.equals("save")) { PortableModuleRegistry.instance().save(bridge); return; }
            if (!id.startsWith("action:")) throw new IllegalArgumentException("Unknown action " + id);
            var actions = bridge.actions();
            int index = Integer.parseInt(id.substring(7));
            if (index < 0 || index >= actions.size()) throw new IllegalArgumentException("Action is no longer available");
            try {
                actions.get(index).run().run();
                PortableModuleRegistry.instance().save(bridge);
            } finally { cachedBindings = null; }
        }
    }

    private static Object scalar(JsonPrimitive value) {
        return value.isBoolean() ? value.getAsBoolean() : value.isNumber() ? value.getAsBigDecimal() : value.getAsString();
    }
    private static Object codecScalar(JsonPrimitive value, boolean hex) {
        if (hex) return SettingsColorCodec.decode(0, value.getAsString());
        String text = value.getAsString();
        if (value.isBoolean() || text.equals("true") || text.equals("false")) return Boolean.parseBoolean(text);
        if (value.isNumber() || text.matches("-?\\d+(?:\\.\\d+)?(?:[Ee][+-]?\\d+)?")) return new BigDecimal(text);
        return scalar(value);
    }
    private static NativeModuleSettings.Option option(String path, Class<?> type, Object value, List<String> choices) {
        String decodedPath = unescape(path);
        String label = label(decodedPath.substring(decodedPath.lastIndexOf('.') + 1));
        if (type == boolean.class || type == Boolean.class) return NativeModuleSettings.Option.toggle(path, label);
        if (!choices.isEmpty()) return NativeModuleSettings.Option.choice(path, label, choices);
        String leaf = path.substring(path.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        String parent = path.contains(".") ? unescape(path.substring(0, path.lastIndexOf('.'))).toLowerCase(Locale.ROOT) : "";
        if ((type == int.class || type == Integer.class || type == long.class || type == Number.class)
                && (leaf.matches(".*(?:color|colour)(?:end|start|[0-9]+)?|argb|rgb")
                    || leaf.equals("value") && parent.matches(".*(?:color|colour)")))
            return NativeModuleSettings.Option.color(path, label);
        if (value instanceof Number || type.isPrimitive() && type != boolean.class)
            return NativeModuleSettings.Option.number(path, label);
        return NativeModuleSettings.Option.text(path, label, Integer.MAX_VALUE);
    }
    private static List<String> codecChoices(String path, Object value) {
        path = unescape(path);
        if (path.equals("glint")) return List.of("all", "inventoryOnly", "none");
        if (path.equals("hideEndportals")) return List.of("Always", "Skyblock Only", "Never");
        if (path.equals("hitboxLinePattern")) return Arrays.stream(dev.lunarmodules.modules.hitbox.Hitbox.LinePattern.values())
                .map(Enum::name).toList();
        if (path.equals("glintShape")) return Arrays.stream(dev.lunarmodules.modules.shinypots.ShinyPotsModule.GlintShape.values())
                .map(dev.lunarmodules.modules.shinypots.ShinyPotsModule.GlintShape::id).toList();
        if (path.equals("blockOutlineMode")) return Arrays.stream(dev.lunarmodules.modules.blockoutline.BlockOutlineSettings.OutlineMode.values())
                .map(Enum::name).toList();
        if (path.equals("blockOverlayMode")) return Arrays.stream(dev.lunarmodules.modules.blockoutline.BlockOutlineSettings.OverlayMode.values())
                .map(Enum::name).toList();
        if (path.endsWith(".colorMode")) return Arrays.stream(dev.lunarmodules.modules.particlechanger.ParticleChanger.ColorMode.values())
                .map(choice -> choice.name().toLowerCase(Locale.ROOT)).toList();
        if (path.endsWith("chromaType")) return Arrays.stream(dev.lunarmodules.core.ChromaColor.Type.values())
                .map(choice -> value.toString().equals(value.toString().toLowerCase(Locale.ROOT))
                        ? choice.name().toLowerCase(Locale.ROOT) : choice.name()).toList();
        if (path.equals("weatherMode")) return Arrays.stream(dev.lunarmodules.modules.weatherchanger.WeatherChanger.Mode.values())
                .map(dev.lunarmodules.modules.weatherchanger.WeatherChanger.Mode::id).toList();
        if (path.equals("levelHeadSource")) return Arrays.stream(dev.lunarmodules.modules.hypixelmod.HypixelMod.Source.values()).map(Enum::name).toList();
        return List.of();
    }
    private static String escape(String value) { return value.replace("%", "%25").replace(".", "%2E"); }
    private static String unescape(String value) { return value.replace("%2E", ".").replace("%25", "%"); }
    private static String label(String key) {
        String decoded = unescape(key);
        String fallback = decoded.replace('_', ' ').replace('-', ' ').replaceAll("([a-z0-9])([A-Z])", "$1 $2");
        if (!fallback.isEmpty()) fallback = Character.toUpperCase(fallback.charAt(0)) + fallback.substring(1);
        return InventorySettingsLabels.translate("settings." + decoded + ".name",
                InventorySettingsLabels.translate("settings." + decoded,
                        InventorySettingsLabels.translate("settings.labels." + decoded,
                                InventorySettingsLabels.translate("features." + decoded + ".details.name", fallback))));
    }
    private static final class Tree {
        final Map<String, Tree> groups = new LinkedHashMap<>();
        final List<NativeModuleSettings.Node> items = new ArrayList<>();
        void add(String[] path, int depth, NativeModuleSettings.Node item) {
            if (depth == path.length - 1) items.add(item);
            else groups.computeIfAbsent(path[depth], ignored -> new Tree()).add(path, depth + 1, item);
        }
        List<NativeModuleSettings.Node> nodes(String prefix) {
            List<NativeModuleSettings.Node> result = new ArrayList<>(items);
            groups.forEach((name, child) -> result.add(new NativeModuleSettings.Group("group:" + prefix + name,
                    label(name), child.nodes(prefix + name + "."), false)));
            return result;
        }
    }
}
