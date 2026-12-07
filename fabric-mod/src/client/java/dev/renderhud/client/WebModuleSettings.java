package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.deobfuscated.settings.SettingsColorCodec;
import dev.renderhud.menu.LocalModuleRegistry;
import dev.renderhud.menu.NativeModuleSettings;

import java.awt.Color;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/**
 * Original web provider models over the registered settings pages. Owners remain responsible for
 * validation, callbacks, defaults and persistence; this class never serializes settings back into an
 * owner directly. The native callback must enqueue the distinct native settings route on the client
 * thread, since opening the ordinary web route here would recurse.
 */
public final class WebModuleSettings {
    private static final long SNAPSHOT_NANOS = 250_000_000L;
    private static final Map<String, String> INVENTORY_FEATURES = Map.of(
            "inventory-mod", "INVENTORY_MOD", "slot-locking", "SLOT_LOCKING",
            "slot-binding", "SLOT_BINDING", "inventory-hud", "INVENTORY_HUD",
            "inventory-search", "INVENTORY_SEARCH", "pack-organizer", "PACK_ORGANIZER");
    private static final Set<String> INVENTORY_CHILDREN = Set.of(
            "slot-locking", "slot-binding", "inventory-hud", "inventory-search");

    /** Package-visible injection point permits contract checks without loading Minecraft. */
    record Module(String id, String featureId, String name, String description,
                  List<String> categories, List<String> aliases, String parent,
                  BooleanSupplier enabled, Consumer<Boolean> setEnabled,
                  Supplier<NativeModuleSettings.Page> page) {
        Module {
            Objects.requireNonNull(id); Objects.requireNonNull(featureId); Objects.requireNonNull(name);
            Objects.requireNonNull(description); Objects.requireNonNull(enabled);
            Objects.requireNonNull(setEnabled); Objects.requireNonNull(page);
            categories = List.copyOf(categories); aliases = List.copyOf(aliases);
        }
    }

    private final Consumer<String> openNativeSettings;
    private final Supplier<List<Module>> modules;
    private final LongSupplier clock;
    private final Map<String, Owner> owners = new LinkedHashMap<>();
    private final Map<String, Owner> features = new LinkedHashMap<>();
    private JsonObject settingsSnapshot;
    private long snapshotAt;

    public WebModuleSettings(Consumer<String> openNativeSettings) {
        this(new RegisteredModules(), openNativeSettings, System::nanoTime);
    }

    WebModuleSettings(Supplier<List<Module>> modules, Consumer<String> openNativeSettings, LongSupplier clock) {
        this.modules = Objects.requireNonNull(modules, "modules");
        this.openNativeSettings = Objects.requireNonNull(openNativeSettings, "openNativeSettings");
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Null means that this provider belongs to another host implementation. */
    public synchronized JsonElement payload(String name, String argument) {
        if (!("mods".equals(name) || "settings".equals(name))
                || argument != null && !argument.isEmpty()) return null;
        discover();
        if (name.equals("mods")) return mods();
        long now = clock.getAsLong();
        // Main-thread mutations invalidate immediately. External/native edits are observed within
        // 250 ms, avoiding ten complete reflective exports per second while the bridge polls.
        if (settingsSnapshot == null || now - snapshotAt >= SNAPSHOT_NANOS || now < snapshotAt) {
            settingsSnapshot = settings();
            snapshotAt = now;
        }
        return settingsSnapshot.deepCopy();
    }

    /** False means unhandled; malformed operations for a known owner throw a useful validation error. */
    public synchronized boolean action(String provider, String operation, JsonArray args) {
        Objects.requireNonNull(args, "args");
        if ("mods".equals(provider)) return modAction(operation, args);
        if (!"settings".equals(provider)) return false;
        if (operation.equals("stopEditingKeybind")) return true;
        if (!Set.of("update", "reset", "invokeAction", "setEditingKeybind").contains(operation)) return false;
        if (args.isEmpty() || !text(args, 0).equals("FEATURE")) return false;
        int featureIndex = operation.equals("update") ? 3 : 2;
        requireSize(args, featureIndex + 1);
        discover();
        Owner owner = owner(text(args, featureIndex));
        owner.refresh();
        String id = text(args, 1);
        try {
            switch (operation) {
                case "update" -> update(owner, id, encoded(args.get(2)));
                case "reset" -> reset(owner, id);
                case "invokeAction" -> invoke(owner, id);
                case "setEditingKeybind" -> {
                    var option = owner.option(id);
                    if (option.kind() != NativeModuleSettings.Kind.KEYBIND)
                        throw new IllegalArgumentException("This setting does not capture a key: " + id);
                    if (owner.page.enabled(id)) openNativeSettings.accept(owner.module.id());
                }
                default -> throw new IllegalStateException(operation);
            }
        } finally { settingsSnapshot = null; }
        return true;
    }

    private boolean modAction(String operation, JsonArray args) {
        // O70 in the frozen bundle has no enablement methods. These two compatibility operations
        // are used by the module navigator; they are deliberately not claimed as recovered opcodes.
        if (!Set.of("setEnabled", "toggle", "openSettings").contains(operation)) return false;
        requireSize(args, operation.equals("setEnabled") ? 2 : 1);
        discover();
        Owner owner = owner(text(args, 0));
        try {
            if (operation.equals("openSettings")) openNativeSettings.accept(owner.module.id());
            else owner.module.setEnabled().accept(operation.equals("toggle")
                    ? !owner.module.enabled().getAsBoolean() : bool(encoded(args.get(1))));
        } finally { settingsSnapshot = null; }
        return true;
    }

    private void discover() {
        List<Module> registered = modules.get();
        Set<String> seen = new HashSet<>();
        boolean changed = false;
        for (Module module : registered) {
            if (!seen.add(module.id())) throw new IllegalStateException("Duplicate live module " + module.id());
            Owner previous = owners.get(module.id());
            if (previous == null || previous.module != module) {
                owners.put(module.id(), new Owner(module));
                changed = true;
            }
        }
        changed |= owners.keySet().removeIf(id -> !seen.contains(id));
        if (changed) {
            features.clear();
            for (Owner owner : owners.values()) {
                if (features.putIfAbsent(owner.module.featureId(), owner) != null)
                    throw new IllegalStateException("Duplicate live feature key " + owner.module.featureId());
            }
            settingsSnapshot = null;
        }
    }

    private Owner owner(String id) {
        Owner result = features.get(id);
        if (result == null) result = owners.get(id);
        if (result == null) throw new IllegalArgumentException("Unknown registered feature: " + id);
        return result;
    }

    private JsonObject mods() {
        JsonArray details = new JsonArray();
        for (Owner owner : owners.values()) {
            String parent = owner.module.parent();
            if (parent == null || !owners.containsKey(parent)) details.add(detail(owner));
        }
        return object("details", details, "ownerCount", owners.size());
    }

    private JsonObject detail(Owner owner) {
        Module module = owner.module;
        JsonArray children = new JsonArray();
        for (Owner child : owners.values()) if (module.id().equals(child.module.parent())) children.add(detail(child));
        return object("id", module.id(), "featureId", module.featureId(), "sourceId", module.featureId(),
                "name", module.name(), "description", module.description(),
                "enabled", module.enabled().getAsBoolean(), "allowed", true, "rewind", false,
                "categories", array(module.categories()), "aliases", array(module.aliases()), "children", children);
    }

    private JsonObject settings() {
        JsonObject exported = new JsonObject();
        int optionCount = 0;
        for (Owner owner : owners.values()) {
            owner.refresh();
            exported.add(owner.module.featureId(), export(owner));
            optionCount += owner.options.size();
        }
        return object("general", new JsonArray(), "performance", new JsonArray(),
                "controls", new JsonArray(), "rewind", new JsonArray(), "features", exported,
                "ownerCount", owners.size(), "optionCount", optionCount);
    }

    private JsonArray export(Owner owner) {
        JsonArray categories = new JsonArray(), ungrouped = new JsonArray();
        Set<String> represented = new HashSet<>();
        int index = 0;
        for (NativeModuleSettings.Node node : owner.nodes) {
            JsonObject model = node(owner, node, true, Integer.toString(index++), represented);
            if (node instanceof NativeModuleSettings.Group) categories.add(model);
            else ungrouped.add(model);
        }
        // The contract normally guarantees coverage. Retain any declared option omitted by a
        // dynamically rebuilt node tree rather than silently losing it from the web provider.
        for (var option : owner.options.values()) {
            if (represented.add(option.id())) ungrouped.add(option(owner, option, true));
        }
        if (!ungrouped.isEmpty()) {
            JsonArray ordered = new JsonArray();
            ordered.add(category(owner.synthetic("general"), "General", ungrouped, false));
            ordered.addAll(categories);
            categories = ordered;
        }
        JsonArray actions = new JsonArray();
        actions.add(actionModel(owner.synthetic("native"), "Native settings", "Open supplemental settings and editors.",
                "Open", false));
        actions.add(actionModel(owner.synthetic("reset-all"), "Reset settings", "Restore default settings for this module.",
                "Reset", false));
        categories.add(category(owner.synthetic("page-actions"), "Page actions", actions, false));
        return categories;
    }

    private JsonObject node(Owner owner, NativeModuleSettings.Node node, boolean parentVisible,
                            String path, Set<String> represented) {
        boolean visible = parentVisible && node.visible(owner.page);
        if (node instanceof NativeModuleSettings.Group group) {
            JsonArray children = new JsonArray();
            for (int i = 0; i < group.children().size(); i++)
                children.add(node(owner, group.children().get(i), visible, path + "/" + i, represented));
            JsonObject result = category(owner.synthetic("group/" + path + "/" + encode(group.id())),
                    group.label(), children, !visible);
            result.addProperty("nativeId", group.id());
            result.addProperty("expandedByDefault", group.expandedByDefault());
            return result;
        }
        represented.add(node.id());
        if (node instanceof NativeModuleSettings.Action) {
            NativeModuleSettings.Option option = owner.options.get(node.id());
            return option == null ? actionModel(node.id(), node.label(), "Run this settings action.", node.label(), !visible)
                    : option(owner, option, visible);
        }
        return option(owner, ((NativeModuleSettings.Item) node).option(), visible);
    }

    private JsonObject option(Owner owner, NativeModuleSettings.Option option, boolean visible) {
        String id = option.id();
        if (option.kind() == NativeModuleSettings.Kind.ACTION) {
            JsonObject action = actionModel(id, option.label(), "Run this settings action.", option.label(), !visible);
            action.addProperty("nativeKind", option.kind().name());
            action.addProperty("nativeId", id);
            action.addProperty("enabled", owner.page.enabled(id));
            action.addProperty("canReset", owner.page.canReset(id));
            return action;
        }
        Object current = owner.page.value(id), defaults = owner.page.defaultValue(id);
        JsonElement value = scalar(current), defaultValue = scalar(defaults);
        String type = switch (option.kind()) {
            case TOGGLE -> "toggle";
            case SLIDER -> "slider";
            case CHOICE -> "dropdown";
            case COLOR -> "color_picker";
            case KEYBIND -> "keybind";
            case TEXT, NUMBER -> "text";
            case ACTION -> throw new IllegalStateException();
        };
        if (option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER) {
            value = stringValue(current); defaultValue = defaults == null ? JsonNull.INSTANCE : stringValue(defaults);
        }
        JsonObject result = model(id, option.label(), type, value, defaultValue, !visible);
        result.addProperty("nativeKind", option.kind().name());
        result.addProperty("nativeId", id);
        result.addProperty("enabled", owner.page.enabled(id));
        result.addProperty("canReset", owner.page.canReset(id));
        if (option.kind() == NativeModuleSettings.Kind.SLIDER || option.kind() == NativeModuleSettings.Kind.NUMBER) {
            boolean bounded = option.kind() == NativeModuleSettings.Kind.SLIDER || option.min() != option.max();
            result.addProperty("hasRange", bounded);
            // NUMBER's 0/0 is the page contract's unbounded sentinel, not a real range.
            if (bounded) {
                result.addProperty("min", option.min()); result.addProperty("max", option.max());
            }
            if (option.kind() == NativeModuleSettings.Kind.SLIDER) {
                result.addProperty("roundTo", option.step()); result.addProperty("step", option.step());
            }
            result.addProperty("inputType", "number");
        } else if (option.kind() == NativeModuleSettings.Kind.TEXT) result.addProperty("maxLength", option.max());
        else if (option.kind() == NativeModuleSettings.Kind.CHOICE) result.add("choices", choices(option.choices()));
        else if (option.kind() == NativeModuleSettings.Kind.KEYBIND) {
            result.add("clashesWith", new JsonArray());
            result.addProperty("ignoreClashing", false);
            result.addProperty("nativeSupplemental", true);
            result.addProperty("description", "Capture this binding in native settings.");
            result.add("actionButton", object("text", "Capture key"));
        } else if (option.kind() == NativeModuleSettings.Kind.COLOR) color(owner, option, result, current, defaults);
        return result;
    }

    private void color(Owner owner, NativeModuleSettings.Option option, JsonObject model,
                       Object current, Object defaults) {
        if (!(current instanceof Number number))
            throw new IllegalArgumentException("Color page value must be ARGB: " + option.id());
        int argb = number.intValue();
        float[] hsv = Color.RGBtoHSB(argb >>> 16 & 255, argb >>> 8 & 255, argb & 255, null);
        model.addProperty("value", cssColor(argb));
        model.add("default", defaults instanceof Number n ? new JsonPrimitive(cssColor(n.intValue())) : JsonNull.INSTANCE);
        model.addProperty("hex", String.format(Locale.ROOT, "%08x", argb));
        model.addProperty("hue", hsv[0]); model.addProperty("saturation", hsv[1]); model.addProperty("brightness", hsv[2]);
        model.addProperty("alpha", (argb >>> 24) / 255.0);
        String flag = owner.colorSibling(option.id(), "chroma"), speed = owner.colorSibling(option.id(), "chromaSpeed", "speed");
        String type = owner.colorSibling(option.id(), "chromaType", "type");
        boolean chromaAllowed = flag != null && permission(owner.page, option.id() + ".chromaAllowed", true);
        model.addProperty("alphaAllowed", permission(owner.page, option.id() + ".alphaAllowed", true));
        model.addProperty("chromaAllowed", chromaAllowed);
        model.add("chroma", object("available", chromaAllowed,
                "chroma", childModel(owner, flag, false),
                "chromaSpeed", childModel(owner, speed, 40),
                "chromaType", childModel(owner, type, "STATIC")));
        if (nativeColor(owner, option)) {
            // Ny always shows alpha and chroma, and requires bounded speed and choice models.
            // A native action preserves the actual editor instead of showing inert controls.
            model.addProperty("type", "button");
            model.addProperty("nativeSupplemental", true);
            model.addProperty("description", "Edit this color in native settings.");
            model.add("actionButton", object("text", "Edit color"));
        }
    }

    private static boolean nativeColor(Owner owner, NativeModuleSettings.Option option) {
        String id = option.id();
        if (!permission(owner.page, id + ".alphaAllowed", true)
                || !permission(owner.page, id + ".chromaAllowed", true)) return true;
        String flag = owner.colorSibling(id, "chroma"), speed = owner.colorSibling(id, "chromaSpeed", "speed");
        String type = owner.colorSibling(id, "chromaType", "type");
        if (flag == null || speed == null || type == null) return true;
        NativeModuleSettings.Option speedOption = owner.option(speed);
        return owner.option(flag).kind() != NativeModuleSettings.Kind.TOGGLE
                || !(speedOption.kind() == NativeModuleSettings.Kind.SLIDER || speedOption.kind() == NativeModuleSettings.Kind.NUMBER)
                || speedOption.min() >= speedOption.max()
                || owner.option(type).kind() != NativeModuleSettings.Kind.CHOICE;
    }

    private static JsonObject childModel(Owner owner, String id, Object fallback) {
        if (id == null) return object("value", scalar(fallback), "min", 1, "max", 100,
                "choices", choices(List.of("STATIC")), "available", false);
        NativeModuleSettings.Option option = owner.option(id);
        return object("id", id, "value", scalar(owner.page.value(id)), "default", scalar(owner.page.defaultValue(id)),
                "min", option.min(), "max", option.max(), "choices", choices(option.choices()), "available", true);
    }

    private static boolean permission(NativeModuleSettings.Page page, String key, boolean fallback) {
        try { Object value = page.value(key); return value instanceof Boolean bool ? bool : fallback; }
        catch (IllegalArgumentException absent) { return fallback; }
    }

    private void update(Owner owner, String id, String encoded) {
        NativeModuleSettings.Option option = owner.option(id);
        if (!owner.page.enabled(id)) throw new IllegalArgumentException("This setting is currently unavailable: " + id);
        if (option.kind() == NativeModuleSettings.Kind.KEYBIND
                || option.kind() == NativeModuleSettings.Kind.COLOR && nativeColor(owner, option)) {
            openNativeSettings.accept(owner.module.id());
            return;
        }
        if (option.kind() == NativeModuleSettings.Kind.COLOR) { updateColor(owner, option, encoded); return; }
        owner.page.update(id, validate(option, encoded));
    }

    private static String validate(NativeModuleSettings.Option option, String encoded) {
        switch (option.kind()) {
            case TOGGLE -> { return Boolean.toString(bool(encoded)); }
            case NUMBER, SLIDER -> {
                BigDecimal number;
                try { number = new BigDecimal(encoded.trim()); }
                catch (NumberFormatException invalid) { throw new IllegalArgumentException("Enter a finite number", invalid); }
                if (!Double.isFinite(number.doubleValue())) throw new IllegalArgumentException("Enter a finite number");
                if ((option.kind() == NativeModuleSettings.Kind.SLIDER || option.min() != option.max())
                        && (number.compareTo(BigDecimal.valueOf(option.min())) < 0
                        || number.compareTo(BigDecimal.valueOf(option.max())) > 0))
                    throw new IllegalArgumentException("Number must be between " + option.min() + " and " + option.max());
                return number.toString();
            }
            case CHOICE -> {
                if (!option.choices().contains(encoded)) throw new IllegalArgumentException("Unknown choice: " + encoded);
            }
            case TEXT -> {
                if (encoded.length() > option.max()) throw new IllegalArgumentException("Text is too long");
            }
            case KEYBIND, ACTION -> throw new IllegalArgumentException("Use the settings action for " + option.id());
            case COLOR -> throw new IllegalStateException("Color patch requires its owning page");
        }
        return encoded;
    }

    private void updateColor(Owner owner, NativeModuleSettings.Option option, String encoded) {
        int current = ((Number) owner.page.value(option.id())).intValue();
        if (!encoded.trim().startsWith("{")) {
            String hex = encoded.trim().startsWith("\"") ? JsonParser.parseString(encoded).getAsString() : encoded;
            owner.page.update(option.id(), hex(SettingsColorCodec.decode(current, hex)));
            return;
        }
        JsonObject patch = JsonParser.parseString(encoded).getAsJsonObject(), hsv = new JsonObject();
        List<Write> writes = new ArrayList<>();
        boolean changesColor = false;
        for (var entry : patch.entrySet()) {
            String key = entry.getKey();
            if (key.equals("hex")) {
                current = SettingsColorCodec.decode(current, entry.getValue().getAsString()); changesColor = true;
            } else if (Set.of("hue", "saturation", "brightness", "opacity").contains(key)) {
                hsv.add(key, entry.getValue()); changesColor = true;
            } else if (key.equals("chroma")) {
                if (!entry.getValue().isJsonObject()) throw new IllegalArgumentException("Chroma patch must be an object");
                for (var component : entry.getValue().getAsJsonObject().entrySet()) {
                    String target = switch (component.getKey()) {
                        case "chroma" -> owner.colorSibling(option.id(), "chroma");
                        case "chromaSpeed" -> owner.colorSibling(option.id(), "chromaSpeed", "speed");
                        case "chromaType" -> owner.colorSibling(option.id(), "chromaType", "type");
                        default -> throw new IllegalArgumentException("Unknown chroma field " + component.getKey());
                    };
                    if (target == null) {
                        boolean unchanged = switch (component.getKey()) {
                            case "chroma" -> !bool(encoded(component.getValue()));
                            case "chromaSpeed" -> encoded(component.getValue()).equals("40");
                            case "chromaType" -> encoded(component.getValue()).equals("STATIC");
                            default -> false;
                        };
                        if (!unchanged) throw new UnsupportedOperationException("This color has no " + component.getKey() + " setting");
                    } else {
                        if (!owner.page.enabled(target)) throw new IllegalArgumentException("Color setting is currently unavailable: " + target);
                        writes.add(new Write(target, validate(owner.option(target), encoded(component.getValue()))));
                    }
                }
            } else throw new IllegalArgumentException("Unknown color field " + key);
        }
        // Decode and validate every component before the first write. The actual page setters
        // retain source normalization, observers and their established persistence behavior.
        int next = hsv.isEmpty() ? current : SettingsColorCodec.decode(current, hsv.toString());
        if (changesColor) owner.page.update(option.id(), hex(next));
        for (Write write : writes) owner.page.update(write.id(), write.value());
    }

    private record Write(String id, String value) { }

    private void reset(Owner owner, String id) {
        if (id.equals(owner.synthetic("reset-all")) || id.isEmpty()) { owner.page.resetAll(); return; }
        owner.option(id);
        if (!owner.page.canReset(id)) throw new IllegalArgumentException("This setting has no available default: " + id);
        owner.page.reset(id);
    }

    private void invoke(Owner owner, String id) {
        if (id.equals(owner.synthetic("native"))) { openNativeSettings.accept(owner.module.id()); return; }
        if (id.equals(owner.synthetic("reset-all"))) { owner.page.resetAll(); return; }
        NativeModuleSettings.Option option = owner.options.get(id);
        if (option != null && (option.kind() == NativeModuleSettings.Kind.KEYBIND
                || option.kind() == NativeModuleSettings.Kind.COLOR)) {
            if (owner.page.enabled(id)) openNativeSettings.accept(owner.module.id());
            return;
        }
        if (!owner.actions.contains(id)) throw new IllegalArgumentException("Unknown settings action: " + id);
        owner.page.performAction(id);
    }

    private static final class Owner {
        final Module module;
        final NativeModuleSettings.Page page;
        final Map<String, NativeModuleSettings.Option> options = new LinkedHashMap<>();
        final Set<String> actions = new HashSet<>();
        List<NativeModuleSettings.Node> nodes = List.of();
        String reserved = "@web:";

        Owner(Module module) {
            this.module = module;
            this.page = Objects.requireNonNull(module.page().get(), "Registered module has no page: " + module.id());
        }

        void refresh() {
            page.tick();
            options.clear(); actions.clear();
            for (var option : page.options()) {
                if (options.putIfAbsent(option.id(), option) != null) throw new IllegalStateException("Duplicate option " + option.id());
                if (option.kind() == NativeModuleSettings.Kind.ACTION) actions.add(option.id());
            }
            nodes = List.copyOf(page.nodes());
            collectActions(nodes);
            reserved = "@web:";
            while (hasPrefix(options.keySet(), reserved) || hasPrefix(actions, reserved)) reserved = "@" + reserved;
        }

        private void collectActions(List<NativeModuleSettings.Node> nodes) {
            for (var node : nodes) {
                if (node instanceof NativeModuleSettings.Action) actions.add(node.id());
                else if (node instanceof NativeModuleSettings.Group group) collectActions(group.children());
            }
        }

        NativeModuleSettings.Option option(String id) {
            NativeModuleSettings.Option option = options.get(id);
            if (option == null) throw new IllegalArgumentException("Unknown setting: " + id);
            return option;
        }

        String synthetic(String kind) { return reserved + kind; }

        String colorSibling(String id, String... suffixes) {
            String base = id, separator = ".";
            for (String ending : List.of(".hex", ".value", ".argb", ".rgb", "%2Ehex", "%2Evalue", "%2Eargb", "%2Ergb")) {
                if (id.endsWith(ending)) {
                    base = id.substring(0, id.length() - ending.length());
                    separator = ending.startsWith("%") ? "%2E" : ".";
                    break;
                }
            }
            for (String suffix : suffixes) {
                String expected = base + separator + suffix;
                if (!expected.equals(id) && options.containsKey(expected)) return expected;
            }
            return null;
        }
    }

    /** Only discovery is cached: each exported snapshot asks the same page identities for live data. */
    private static final class RegisteredModules implements Supplier<List<Module>> {
        private final Map<String, Object> identities = new LinkedHashMap<>();
        private final Map<String, Module> known = new LinkedHashMap<>();

        @Override public List<Module> get() {
            var registry = PortableModuleRegistry.instance();
            List<ModuleBridge> bridges = registry.entries();
            Collection<DeobfuscatedSettingsCatalog.NativeModule> nativeModules = DeobfuscatedSettingsCatalog.nativeModules();
            Set<String> ids = new LinkedHashSet<>();
            for (ModuleBridge bridge : bridges) ids.add(bridge.id());
            for (var module : nativeModules) ids.add(module.id());
            Map<String, LocalModuleRegistry.Entry> metadata = null;
            for (ModuleBridge bridge : bridges) {
                if (identities.get(bridge.id()) == bridge) continue;
                if (metadata == null) {
                    metadata = new LinkedHashMap<>();
                    for (var entry : LocalModuleRegistry.installed(false, true, ids)) metadata.putIfAbsent(entry.id(), entry);
                }
                var entry = metadata.get(bridge.id());
                List<String> categories = entry == null ? List.of("mechanic")
                        : entry.categories().stream().map(category -> category.name().toLowerCase(Locale.ROOT)).sorted().toList();
                LinkedHashSet<String> aliases = new LinkedHashSet<>(entry == null ? List.of() : entry.keywords());
                aliases.add(bridge.id()); aliases.add(bridge.sourceId());
                String name = DeobfuscatedSettingsCatalog.moduleName(bridge);
                Module module = new Module(bridge.id(), bridge.sourceId(), name, "", categories, List.copyOf(aliases), null,
                        bridge::enabled, value -> { bridge.enabled(value); registry.save(bridge); },
                        () -> RecoveredModuleSettingsPages.create(bridge.id()));
                // Page descriptions use the recovered source translation and are safe to discover once.
                NativeModuleSettings.Page page = module.page().get();
                module = new Module(module.id(), module.featureId(), module.name(), page.description(), module.categories(),
                        module.aliases(), null, module.enabled(), module.setEnabled(), () -> page);
                identities.put(bridge.id(), bridge); known.put(bridge.id(), module);
            }
            for (var nativeModule : nativeModules) {
                if (identities.get(nativeModule.id()) == nativeModule) continue;
                String feature = INVENTORY_FEATURES.getOrDefault(nativeModule.id(), nativeModule.id().replace('-', '_').toUpperCase(Locale.ROOT));
                LinkedHashSet<String> aliases = new LinkedHashSet<>(nativeModule.keywords());
                aliases.add(nativeModule.id()); aliases.add(feature);
                Module module = new Module(nativeModule.id(), feature, nativeModule.name(), nativeModule.description(),
                        nativeModule.categories().stream().map(category -> category.name().toLowerCase(Locale.ROOT)).sorted().toList(),
                        List.copyOf(aliases), INVENTORY_CHILDREN.contains(nativeModule.id()) ? "inventory-mod" : null,
                        nativeModule.enabled(), nativeModule.setEnabled(), () -> RecoveredModuleSettingsPages.create(nativeModule.id()));
                identities.put(nativeModule.id(), nativeModule); known.put(nativeModule.id(), module);
            }
            known.keySet().removeIf(id -> !ids.contains(id));
            identities.keySet().removeIf(id -> !ids.contains(id));
            return List.copyOf(known.values());
        }
    }

    private static JsonObject category(String id, String name, JsonArray children, boolean hidden) {
        JsonObject model = model(id, name, "category", JsonNull.INSTANCE, JsonNull.INSTANCE, hidden);
        model.add("children", children); return model;
    }

    private static JsonObject actionModel(String id, String name, String description, String text, boolean hidden) {
        JsonObject model = model(id, name, "button", JsonNull.INSTANCE, JsonNull.INSTANCE, hidden);
        model.addProperty("description", description);
        model.add("actionButton", object("text", text));
        return model;
    }

    private static JsonObject model(String id, String name, String type, JsonElement value, JsonElement defaults, boolean hidden) {
        return object("id", id, "name", name, "type", type, "value", value, "default", defaults,
                "isDefault", value.equals(defaults), "isHidden", hidden, "children", new JsonArray(), "badges", new JsonArray());
    }

    private static JsonArray choices(List<String> choices) {
        JsonArray result = new JsonArray();
        for (String choice : choices) result.add(object("id", choice, "name", choice));
        return result;
    }

    private static JsonElement scalar(Object value) {
        if (value == null) return JsonNull.INSTANCE;
        if (value instanceof JsonElement json) return json.deepCopy();
        if (value instanceof Boolean bool) return new JsonPrimitive(bool);
        if (value instanceof Number number) {
            if (!Double.isFinite(number.doubleValue())) throw new IllegalArgumentException("Non-finite page value");
            return new JsonPrimitive(number);
        }
        if (value instanceof Enum<?> enumeration) return new JsonPrimitive(enumeration.name());
        if (value instanceof String text) return new JsonPrimitive(text);
        throw new IllegalArgumentException("Unsupported page value type: " + value.getClass().getName());
    }

    private static JsonPrimitive stringValue(Object value) {
        return new JsonPrimitive(value == null ? "" : value instanceof Enum<?> enumeration ? enumeration.name() : String.valueOf(value));
    }

    private static JsonArray array(Collection<String> values) {
        JsonArray result = new JsonArray(); values.forEach(result::add); return result;
    }

    private static JsonObject object(Object... values) {
        JsonObject result = new JsonObject();
        for (int i = 0; i < values.length; i += 2) result.add((String) values[i], scalar(values[i + 1]));
        return result;
    }

    private static void requireSize(JsonArray args, int count) {
        if (args.size() != count) throw new IllegalArgumentException("Expected " + count + " arguments");
    }

    private static String text(JsonArray args, int index) {
        if (index >= args.size() || !args.get(index).isJsonPrimitive()
                || !args.get(index).getAsJsonPrimitive().isString()) throw new IllegalArgumentException("Expected text argument " + index);
        return args.get(index).getAsString();
    }

    private static String encoded(JsonElement value) {
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) return value.getAsString();
        return value.toString();
    }

    private static boolean bool(String value) {
        if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("Boolean required");
        return Boolean.parseBoolean(value);
    }

    private static String cssColor(int argb) { return String.format(Locale.ROOT, "#%08x", Integer.rotateLeft(argb, 8)); }
    private static String hex(int argb) { return String.format(Locale.ROOT, "%08X", argb); }
    private static String encode(String id) { return Base64.getUrlEncoder().withoutPadding().encodeToString(id.getBytes(StandardCharsets.UTF_8)); }
    private static boolean hasPrefix(Collection<String> values, String prefix) { return values.stream().anyMatch(value -> value.startsWith(prefix)); }
}
