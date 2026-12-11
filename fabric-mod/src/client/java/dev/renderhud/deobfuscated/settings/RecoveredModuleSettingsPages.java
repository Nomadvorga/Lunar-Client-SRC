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
import dev.renderhud.deobfuscated.movement.MovementKeys;
import dev.lunarmodules.modules.freelook.CameraInput;
import dev.lunarmodules.modules.autotextactions.AutoTextActions;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/** Live Lunar pages; the registered source owners retain validation, callbacks and storage. */
public final class RecoveredModuleSettingsPages {
    private static final Set<String> MODEL_PAGES = Set.of("3d-skins", "one-seven-visuals", "overlay-mod", "shields");
    private static final Set<String> CODEC_PAGES = Set.of("3d-skins", "one-seven-visuals", "overlay-mod", "shields",
            "fov", "fog", "weather-changer", "2d-items", "item-physics", "hit-color", "glint-colorizer",
            "particle-changer", "mob-size", "item-customizer", "block-outline", "shiny-pots",
            "hurt-cam", "damage-tint", "chunk-borders", "hitbox", "auto-text-actions", "auto-text-hotkey");
    private static final Set<String> NATIVE_COLLECTION_PAGES = Set.of("auto-text-actions", "auto-text-hotkey");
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
        private final String scope;
        private final String pageTitle;
        private final Consumer<ModuleBridge> persist;
        private String capturing;
        private List<Binding> cachedBindings;

        PortablePage(ModuleBridge bridge) {
            this(bridge, PortableModuleRegistry.instance().defaults(bridge.id()),
                    PortableModuleRegistry.instance().defaultOptions(bridge.id()), PortableModuleRegistry.instance()::save);
        }
        // Injectable storage keeps the adapter testable without Fabric or the user's configuration directory.
        PortablePage(ModuleBridge bridge, JsonObject codecDefaults, List<PortableSettings.Option> defaults,
                     Consumer<ModuleBridge> persist) {
            this(bridge, codecDefaults, defaults, persist, "", DeobfuscatedSettingsCatalog.moduleName(bridge));
        }
        private PortablePage(ModuleBridge bridge, JsonObject codecDefaults, List<PortableSettings.Option> defaults,
                             Consumer<ModuleBridge> persist, String scope, String title) {
            this.bridge = bridge;
            this.scope = scope;
            this.pageTitle = title;
            this.persist = persist;
            defaults.forEach(option -> this.defaults.put(option.path(), option));
            this.codecDefaults = RecoveredSettingsSchema.materialize(bridge.id(), codecDefaults, codecDefaults);
        }
        private String moduleId() { return bridge.id(); }
        public String id() { return moduleId() + (scope.isEmpty() ? "" : ":" + scope); }
        public String title() { return pageTitle; }
        public String description() {
            String description = InventorySettingsLabels.translate("features." + bridge.sourceId() + ".details.description", "");
            String unavailable = bindings().stream().filter(this::inScope)
                    .map(binding -> bridge.settingUnavailableReason(binding.path())).filter(reason -> !reason.isEmpty())
                    .distinct().collect(java.util.stream.Collectors.joining(" "));
            return unavailable.isEmpty() ? description : description.isEmpty() ? unavailable : unavailable + " " + description;
        }

        private List<Binding> bindings() {
            if (cachedBindings != null) return cachedBindings;
            List<Binding> result = new ArrayList<>();
            if (CODEC_PAGES.contains(moduleId())) {
                JsonObject current = ownerValues();
                collectCodec(current, codecDefaults, "", result);
            } else {
                for (var option : PortableSettings.options(bridge.settings())) {
                    if (!RecoveredSettingsSchema.userOption(moduleId(), option.path())) continue;
                    var def = defaults.get(option.path());
                    List<String> choices = bridge.settingChoices(option.path());
                    result.add(new Binding(availability(option(moduleId(), option.path(), option.type(), option.value(),
                                    choices.isEmpty() ? option.choices() : choices)),
                            option.value(), def == null ? null : def.value(), option.path(), false, option.type()));
                }
                // These private native options are deliberately published by the bridge codec.
                // Do not expose arbitrary persistence/runtime metadata as UI settings, or duplicate
                // reflected settings under a second (e.g. "options.*") transport path.
                List<String> supplemental = switch (moduleId()) {
                    case "hypixel-mod" -> List.of("levelHeadSource", "autoGGMessage");
                    case "hypixel-tps" -> List.of("window");
                    case "clock" -> List.of("militaryTime", "showAmPm");
                    case "cps" -> List.of("rightClick");
                    case "momentum" -> List.of("averagingPeriod");
                    case "zoom" -> List.of("zoomDivisor", "zoomScrollSpeed", "cameraSensitivity");
                    case "scrollable-tooltips" -> List.of("tooltipFreeScroll", "lineShiftMode");
                    case "radio" -> List.of("hud", "colors");
                    case "waila" -> List.of("options");
                    default -> List.of();
                };
                JsonObject current = ownerValues();
                for (String key : supplemental) if (current.has(key)
                        && result.stream().noneMatch(binding -> binding.path().equals(key))) {
                    List<Binding> published = new ArrayList<>();
                    collectCodecValue(current.get(key), codecDefaults.get(key), escape(key), published);
                    // Waila publishes functional colors alongside its already reflected options.
                    // Keep the existing live bindings (including enum choices) in source order.
                    for (Binding binding : published) if (result.stream().noneMatch(existing -> existing.path().equals(binding.path())))
                        result.add(binding);
                }
            }
            return cachedBindings = List.copyOf(result);
        }

        /** Some native collection owners omit unused rows from serialization. */
        private JsonObject ownerValues() {
            JsonObject current = bridge.save().deepCopy();
            if (moduleId().equals("auto-text-hotkey") && bridge.settings() instanceof AutoTextHotkey hotkeys) {
                JsonObject options = current.has("options") && current.get("options").isJsonObject()
                        ? current.getAsJsonObject("options") : new JsonObject();
                for (AutoTextHotkey.Entry entry : hotkeys.entries()) {
                    JsonObject row = RecoveredSettingsSchema.sourceDefault(moduleId(), "options." + entry.id()).getAsJsonObject();
                    options.add(entry.id(), RecoveredSettingsSchema.merge(row,
                            options.has(entry.id()) && options.get(entry.id()).isJsonObject()
                                    ? options.getAsJsonObject(entry.id()) : new JsonObject()));
                }
                current.add("options", options);
            }
            return RecoveredSettingsSchema.materialize(moduleId(), codecDefaults, current);
        }

        private void collectCodec(JsonObject object, JsonObject defaults, String prefix, List<Binding> result) {
            for (var entry : object.entrySet()) {
                String path = prefix + escape(entry.getKey());
                JsonElement value = entry.getValue(), def = defaults == null ? null : defaults.get(entry.getKey());
                collectCodecValue(value, def, path, result);
            }
        }

        private void collectCodecValue(JsonElement value, JsonElement def, String path, List<Binding> result) {
            if (value == null || value.isJsonNull()) return;
            if (!RecoveredSettingsSchema.userOption(moduleId(), path)) return;
            if (def == null) def = RecoveredSettingsSchema.sourceDefault(moduleId(), path);
            if (def == null && moduleId().equals("item-customizer") && path.startsWith("CUSTOM_HELD_ITEMS.individualConfigs.")) {
                String prefix = "CUSTOM_HELD_ITEMS.individualConfigs.";
                int separator = path.indexOf('.', prefix.length());
                if (separator > 0) def = RecoveredSettingsCodec.get(codecDefaults,
                        prefix + "global" + path.substring(separator));
            }
            if (value.isJsonObject()) collectCodec(value.getAsJsonObject(),
                    def != null && def.isJsonObject() ? def.getAsJsonObject() : null, path + ".", result);
            else if (value.isJsonArray()) {
                // Collection membership is changed by the owner's add/remove actions;
                // exposing each serialized array index as editable text would bypass them.
                if (unescape(path).endsWith(".selectedItems")) return;
                var array = value.getAsJsonArray();
                for (int i = 0; i < array.size(); i++) collectCodecValue(array.get(i),
                        def != null && def.isJsonArray() && i < def.getAsJsonArray().size() ? def.getAsJsonArray().get(i) : null,
                        path + "." + i, result);
            }
            else if (value.isJsonPrimitive()) {
                if (moduleId().equals("auto-text-hotkey") && hotkeyModifierPath(path)) return;
                JsonPrimitive scalar = value.getAsJsonPrimitive();
                boolean hex = unescape(path).endsWith(".hex");
                Object defaultValue = def != null && def.isJsonPrimitive() ? codecScalar(def.getAsJsonPrimitive(), hex) : null;
                Object decoded = defaultValue instanceof String ? scalar.getAsString() : codecScalar(scalar, hex);
                Object shape = defaultValue == null ? decoded : defaultValue;
                Class<?> type = shape instanceof Boolean ? boolean.class : shape instanceof BigDecimal number
                        ? number.scale() <= 0 ? long.class : Number.class : shape instanceof Number ? int.class : String.class;
                var range = RecoveredSettingsSchema.range(moduleId(), path);
                if (range != null && decoded instanceof Number) type = range.integral() ? long.class : Number.class;
                String colorPath = unescape(path).replaceFirst("\\.hex$", "");
                List<String> choices = bridge.settingChoices(path);
                var option = hex ? NativeModuleSettings.Option.color(path, label(colorPath.substring(colorPath.lastIndexOf('.') + 1)))
                        : option(moduleId(), path, type, decoded, choices.isEmpty() ? codecChoices(path, decoded) : choices);
                if (moduleId().equals("item-customizer") && path.startsWith("CUSTOM_DROPPED_ITEMS.options.")
                        && path.endsWith("Scale")) {
                    ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
                    if (owner != null) {
                        String key = unescape(path.substring("CUSTOM_DROPPED_ITEMS.options.".length()));
                        var entry = owner.dropped.selectedItems.stream().filter(id -> ItemCustomizer.Dropped.scaleKey(id).equals(key))
                                .map(owner::lookup).filter(java.util.Objects::nonNull).findFirst();
                        if (entry.isPresent()) option = new NativeModuleSettings.Option(option.id(), RecoveredItemSelectionPage.label(entry.get()),
                                option.kind(), option.min(), option.max(), option.step(), option.choices());
                    }
                }
                if (defaultValue == null && range != null && decoded instanceof Number)
                    defaultValue = BigDecimal.valueOf(range.defaults());
                result.add(new Binding(availability(option), decoded, defaultValue, path, true, type));
            }
        }

        private boolean inScope(Binding binding) {
            return scope.isEmpty() || pathInScope(moduleId(), binding.path(), scope);
        }
        private NativeModuleSettings.Option availability(NativeModuleSettings.Option option) {
            if (bridge.settingUnavailableReason(option.id()).isEmpty()) return option;
            return new NativeModuleSettings.Option(option.id(), option.label() + " (unavailable)",
                    option.kind(), option.min(), option.max(), option.step(), option.choices());
        }
        public List<NativeModuleSettings.Option> options() {
            return bindings().stream().filter(this::inScope).map(Binding::option).toList();
        }
        public boolean structured() { return true; }
        public void tick() { cachedBindings = null; }
        public List<NativeModuleSettings.Node> nodes() {
            var routes = childRoutes();
            List<NativeModuleSettings.Option> options = bindings().stream().filter(this::inScope)
                    .filter(binding -> routes.keySet().stream().noneMatch(child -> pathInScope(moduleId(), binding.path(), child)))
                    .map(Binding::option).toList();
            List<NativeModuleSettings.Node> nodes = new ArrayList<>(RecoveredSettingsSchema.nodes(moduleId(), options, RecoveredModuleSettingsPages::label));
            routes.forEach((prefix, title) -> nodes.add(new NativeModuleSettings.Action("child:" + prefix, title)));
            if (moduleId().equals("item-customizer") && (scope.equals("CUSTOM_HELD_ITEMS") || scope.equals("CUSTOM_DROPPED_ITEMS")))
                nodes.add(new NativeModuleSettings.Action("child:selectedItems", label("selectedItems")));
            List<NativeModuleSettings.Node> actions = new ArrayList<>();
            if (scope.isEmpty() && NATIVE_COLLECTION_PAGES.contains(moduleId()))
                actions.add(new NativeModuleSettings.Action("native:addRow", moduleId().equals("auto-text-actions") ? "Add action" : "Add hotkey"));
            if (scope.isEmpty() && NATIVE_COLLECTION_PAGES.contains(moduleId())) {
                for (var entry : routes.entrySet()) {
                    String row = entry.getKey();
                    String label = moduleId().equals("auto-text-actions")
                            ? "Remove action " + (Integer.parseInt(row.substring("actions.".length())) + 1)
                            : "Remove / reset hotkey " + row.substring("options.".length()).replace("hotkey", "");
                    actions.add(new NativeModuleSettings.Action("native:removeRow:" + row, label));
                    if (moduleId().equals("auto-text-actions"))
                        actions.add(new NativeModuleSettings.Action("native:cloneRow:" + row,
                                "Clone action " + (Integer.parseInt(row.substring("actions.".length())) + 1)));
                }
            }
            // Full model codecs are already on this page, so their old editor action is redundant.
            if (!MODEL_PAGES.contains(moduleId())
                    && (!NATIVE_COLLECTION_PAGES.contains(moduleId()) || scope.isEmpty())
                    && (!moduleId().equals("item-customizer") || scope.isEmpty())) {
                var live = bridge.actions();
                for (int i = 0; i < live.size(); i++) actions.add(new NativeModuleSettings.Action("action:" + i, live.get(i).label()));
            }
            actions.add(new NativeModuleSettings.Action("save", "Save settings"));
            nodes.add(new NativeModuleSettings.Group("section:actions", "Actions", actions, true));
            return List.copyOf(nodes);
        }

        private Map<String, String> childRoutes() {
            Map<String, String> routes = new LinkedHashMap<>();
            if (scope.isEmpty()) {
                if (moduleId().equals("one-seven-visuals")) {
                    routes.put("modernAnimations", label("ONE_SEVEN_ANIMATIONS_MODERN"));
                    routes.put("modernItems", label("ONE_SEVEN_ITEMS_MODERN"));
                } else if (moduleId().equals("item-customizer")) {
                    for (String child : List.of("CUSTOM_HELD_ITEMS", "HELD_ITEM_ANIMATIONS", "CUSTOM_DROPPED_ITEMS")) routes.put(child, label(child));
                } else if (moduleId().equals("auto-text-actions")) {
                    JsonElement value = ownerValues().get("actions");
                    if (value != null && value.isJsonArray()) for (int index = 0; index < value.getAsJsonArray().size(); index++) {
                        String scope = "actions." + index;
                        JsonElement trigger = RecoveredSettingsCodec.get(value, Integer.toString(index) + ".triggerKey");
                        String title = trigger == null || trigger.getAsString().isBlank()
                                ? "Action " + (index + 1) : trigger.getAsString();
                        routes.put(scope, title);
                    }
                } else if (moduleId().equals("auto-text-hotkey") && bridge.settings() instanceof AutoTextHotkey hotkeys) {
                    for (AutoTextHotkey.Entry entry : hotkeys.entries()) routes.put("options." + entry.id(), "Hotkey " + entry.index());
                } else if (moduleId().equals("particle-changer")) {
                    for (Binding binding : bindings()) {
                        String path = unescape(binding.path());
                        int dot = path.indexOf('.');
                        if (dot > 0 && path.startsWith("PARTICLE_CHANGER_")) {
                            String child = escape(path.substring(0, dot));
                            routes.putIfAbsent(child, label(child));
                        }
                    }
                }
            }
            if (moduleId().equals("item-customizer") && scope.equals("CUSTOM_HELD_ITEMS")) {
                String prefix = scope + ".individualConfigs.";
                ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
                for (Binding binding : bindings()) {
                    String path = binding.path();
                    if (path.startsWith(prefix)) {
                        int dot = path.indexOf('.', prefix.length());
                        if (dot > 0) {
                            String item = path.substring(prefix.length(), dot);
                            var entry = owner == null ? null : owner.lookup(unescape(item));
                            routes.putIfAbsent(path.substring(0, dot), entry == null ? label(item) : RecoveredItemSelectionPage.label(entry));
                        }
                    }
                }
            }
            return routes;
        }

        public NativeModuleSettings.Page childPage(String actionId) {
            if (actionId == null || !actionId.startsWith("child:")) return null;
            if (moduleId().equals("item-customizer") && actionId.equals("child:selectedItems")
                    && (scope.equals("CUSTOM_HELD_ITEMS") || scope.equals("CUSTOM_DROPPED_ITEMS"))) {
                ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
                return owner == null ? null : new RecoveredItemSelectionPage(bridge, owner, persist,
                        scope.equals("CUSTOM_DROPPED_ITEMS"));
            }
            String prefix = actionId.substring(6), title = childRoutes().get(prefix);
            return title == null ? null : new PortablePage(bridge, codecDefaults, List.copyOf(defaults.values()), persist, prefix, title);
        }

        private Binding binding(String id) {
            return bindings().stream().filter(binding -> binding.option().id().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Setting is no longer available: " + id));
        }
        public Object value(String id) {
            Binding binding = binding(id);
            if (moduleId().equals("auto-text-hotkey") && hotkeyBindingPath(binding.path())
                    && bridge.settings() instanceof AutoTextHotkey hotkeys) {
                String row = binding.path().split("\\.")[1];
                AutoTextHotkey.Binding key = hotkeys.entries().stream().filter(entry -> entry.id().equals(row))
                        .findFirst().orElseThrow().binding;
                return (key.control() ? "Ctrl + " : "") + (key.alt() ? "Alt + " : "")
                        + (key.shift() ? "Shift + " : "") + key.value();
            }
            return binding.value();
        }
        public Object defaultValue(String id) { return binding(id).defaults(); }
        public boolean canReset(String id) { return bridge.settingUnavailableReason(id).isEmpty() && binding(id).defaults() != null; }
        public boolean enabled(String id) {
            return bridge.settingUnavailableReason(id).isEmpty()
                    && (!id.equals("native:addRow") || !moduleId().equals("auto-text-hotkey")
                    || !(bridge.settings() instanceof AutoTextHotkey hotkeys) || hotkeys.entries().size() < AutoTextHotkey.MAXIMUM);
        }

        public void update(String id, String encoded) {
            String unavailable = bridge.settingUnavailableReason(id);
            if (!unavailable.isEmpty()) throw new IllegalArgumentException(unavailable);
            // Another page, a keybind, or a runtime callback may have changed the owner
            // since this page's last tick. Component patches must begin with that live value.
            cachedBindings = null;
            Binding binding = binding(id);
            String value = binding.option().kind() == NativeModuleSettings.Kind.COLOR
                    ? Integer.toString(SettingsColorCodec.decode(((Number) binding.value()).intValue(), encoded)) : encoded;
            var range = RecoveredSettingsSchema.range(moduleId(), binding.path());
            if (range != null && (binding.option().kind() == NativeModuleSettings.Kind.SLIDER
                    || binding.option().kind() == NativeModuleSettings.Kind.NUMBER)) value = range.normalize(value);
            final String committed = value;
            // Reject invalid scalar input before entering an owner transaction. Reloading a
            // collection solely to undo a conversion error would replace its live row objects.
            JsonPrimitive next = binding.codec() ? encode(binding, committed) : null;
            mutate(() -> {
                if (updateCollectionField(binding.path(), committed)) return;
                if (updateItemCustomizerField(binding.path(), committed)) return;
                if (binding.codec()) {
                    JsonObject updated = ownerValues();
                    RecoveredSettingsCodec.put(updated, binding.path(), next);
                    if (moduleId().equals("scrollable-tooltips") && next.isBoolean() && next.getAsBoolean()) {
                        // Loading both flags in source order must retain the setter's mutual exclusion.
                        if (binding.path().equals("tooltipFreeScroll")) updated.addProperty("lineShiftMode", false);
                        else if (binding.path().equals("lineShiftMode")) updated.addProperty("tooltipFreeScroll", false);
                    }
                    if (moduleId().equals("block-outline") && committed.equals("RAINBOW")) {
                        if (binding.path().equals("blockOutlineMode")) updated.addProperty("blockOutlineColor.chroma", true);
                        else if (binding.path().equals("blockOverlayMode")) updated.addProperty("blockOverlayColor.chroma", true);
                    }
                    bridge.load(updated);
                } else PortableSettings.change(bridge.settings(), binding.path(), committed);
            });
        }

        /** Apply item edits without reloading unrelated configurations or rebuilding selections. */
        private boolean updateItemCustomizerField(String path, String value) {
            if (!moduleId().equals("item-customizer")) return false;
            ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
            if (owner == null) return false;
            // VisualModules publishes a cached scalar projection through settings().
            bridge.enabled(bridge.enabled());
            if (path.equals("enabled")) { PortableSettings.change(owner, "enabled", value); return true; }
            String[] parts = path.split("\\.");
            if (path.startsWith("CUSTOM_HELD_ITEMS.individualConfigs.") && parts.length >= 4) {
                ItemCustomizer.Config config = heldConfig(owner, parts[2]);
                if (parts.length == 4 && parts[3].equals("splitHands")) {
                    if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("Boolean required");
                    config.splitHands(Boolean.parseBoolean(value));
                    return true;
                }
                if (parts.length == 4 && parts[3].equals("enabled")) {
                    PortableSettings.change(config, "enabled", value);
                    return true;
                }
                if (parts.length == 5 && (parts[3].equals("rightHand") || parts[3].equals("leftHand"))) {
                    ItemCustomizer.HandConfig hand = parts[3].equals("rightHand") ? config.right : config.left;
                    PortableSettings.change(hand, parts[4].equals(parts[3]) ? "enabled" : parts[4], value);
                    return true;
                }
            }
            if (path.equals("CUSTOM_HELD_ITEMS.enabled")) { PortableSettings.change(owner.held, "enabled", value); return true; }
            if (path.equals("HELD_ITEM_ANIMATIONS.enabled")) { PortableSettings.change(owner.animations, "enabled", value); return true; }
            if (parts.length == 3 && path.startsWith("HELD_ITEM_ANIMATIONS.options.")) {
                PortableSettings.change(owner.animations, parts[2], value);
                return true;
            }
            if (path.equals("CUSTOM_DROPPED_ITEMS.enabled")) { PortableSettings.change(owner.dropped, "enabled", value); return true; }
            if (parts.length == 3 && path.startsWith("CUSTOM_DROPPED_ITEMS.options.") && parts[2].endsWith("Scale")) {
                String key = unescape(parts[2]);
                float scale = Float.parseFloat(value);
                if (!Float.isFinite(scale)) throw new IllegalArgumentException("Enter a finite number");
                for (String item : List.copyOf(owner.dropped.scales.keySet()))
                    if (ItemCustomizer.Dropped.scaleKey(item).equals(key)) owner.dropped.scale(item, scale);
                return true;
            }
            return false;
        }

        private ItemCustomizer.Config heldConfig(ItemCustomizer owner, String encodedId) {
            String id = unescape(encodedId);
            ItemCustomizer.Config config = id.equals("global") ? owner.held.global
                    : id.equals("emptyArms") ? owner.held.emptyArms : owner.held.individual.get(id);
            if (config == null) throw new IllegalArgumentException("Item configuration is no longer available: " + id);
            return config;
        }

        /** Keep live row identities and the owner's registration/runtime state during edits. */
        private boolean updateCollectionField(String path, String value) {
            if (!NATIVE_COLLECTION_PAGES.contains(moduleId())) return false;
            if (path.equals("enabled")) {
                if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("Boolean required");
                bridge.enabled(Boolean.parseBoolean(value));
                return true;
            }
            String[] parts = path.split("\\.");
            if (moduleId().equals("auto-text-actions") && bridge.settings() instanceof AutoTextActions actions
                    && parts.length == 3 && parts[0].equals("actions")) {
                int index = Integer.parseInt(parts[1]);
                AutoTextActions.Action action = actions.actions().get(index);
                PortableSettings.change(action, parts[2], value);
                action.validate();
                return true;
            }
            if (moduleId().equals("auto-text-hotkey") && bridge.settings() instanceof AutoTextHotkey hotkeys) {
                if (path.equals("options.notifyOnBlockedInput")) {
                    if (!value.equals("true") && !value.equals("false")) throw new IllegalArgumentException("Boolean required");
                    hotkeys.notifyOnBlockedInput = Boolean.parseBoolean(value);
                    return true;
                }
                if (parts.length == 3 && parts[0].equals("options") && parts[2].equals("value")) {
                    hotkeys.entries().stream().filter(entry -> entry.id().equals(parts[1])).findFirst().orElseThrow().text = value;
                    return true;
                }
                if (hotkeyBindingPath(path)) {
                    AutoTextHotkey.Entry entry = hotkeys.entries().stream().filter(row -> row.id().equals(parts[1])).findFirst().orElseThrow();
                    AutoTextHotkey.Binding previous = entry.binding;
                    entry.binding = value.equals("KEY_NONE") ? AutoTextHotkey.Binding.none()
                            : new AutoTextHotkey.Binding(value, previous.alt(), previous.shift(), previous.control());
                    return true;
                }
            }
            return false;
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
                persist.accept(bridge);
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

        private void addCollectionRow() {
            if (moduleId().equals("auto-text-actions") && bridge.settings() instanceof AutoTextActions actions) {
                mutate(actions::add);
                return;
            }
            if (moduleId().equals("auto-text-hotkey") && bridge.settings() instanceof AutoTextHotkey hotkeys) {
                mutate(hotkeys::add);
                return;
            }
            throw new IllegalArgumentException("This page has no editable collection");
        }

        private void removeCollectionRow(String rowScope) {
            if (moduleId().equals("auto-text-actions") && bridge.settings() instanceof AutoTextActions actions
                    && rowScope.startsWith("actions.")) {
                int index = Integer.parseInt(rowScope.substring("actions.".length()));
                if (index >= 0 && index < actions.actions().size()) mutate(() -> actions.remove(actions.actions().get(index)));
                return;
            }
            if (moduleId().equals("auto-text-hotkey") && bridge.settings() instanceof AutoTextHotkey hotkeys
                    && rowScope.startsWith("options.")) {
                String id = rowScope.substring("options.".length());
                mutate(() -> hotkeys.remove(id));
                return;
            }
            throw new IllegalArgumentException("This page has no removable collection row");
        }

        private boolean hotkeyBindingPath(String path) {
            String[] parts = path.split("\\.");
            return parts.length == 4 && parts[0].equals("options") && parts[1].equals(parts[2])
                    && parts[1].endsWith("hotkey") && parts[3].equals("value");
        }

        private boolean hotkeyModifierPath(String path) {
            String[] parts = path.split("\\.");
            return parts.length == 4 && parts[0].equals("options") && parts[1].equals(parts[2])
                    && parts[1].endsWith("hotkey") && List.of("alt", "shift", "control").contains(parts[3]);
        }

        private void assignHotkey(String path, String key, int modifiers) {
            String[] parts = path.split("\\.");
            String id = parts[1];
            if (!(bridge.settings() instanceof AutoTextHotkey hotkeys)) return;
            AutoTextHotkey.Entry entry = hotkeys.entries().stream().filter(row -> row.id().equals(id)).findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Hotkey is no longer available: " + id));
            boolean clear = key.equals("KEY_NONE");
            mutate(() -> entry.binding = clear
                    ? AutoTextHotkey.Binding.none()
                    : new AutoTextHotkey.Binding(key, (modifiers & GLFW.GLFW_MOD_ALT) != 0,
                    (modifiers & GLFW.GLFW_MOD_SHIFT) != 0,
                    (modifiers & GLFW.GLFW_MOD_CONTROL) != 0
                            || net.minecraft.client.MinecraftClient.IS_SYSTEM_MAC && (modifiers & GLFW.GLFW_MOD_SUPER) != 0));
        }

        public void reset(String id) {
            var binding = binding(id);
            if (binding.defaults() == null) return;
            if (moduleId().equals("chunk-borders") && binding.path().equals("toggleChunkBorders")) {
                int modifiers = (codecDefaults.get("toggleShift").getAsBoolean() ? GLFW.GLFW_MOD_SHIFT : 0)
                        | (codecDefaults.get("toggleControl").getAsBoolean() ? GLFW.GLFW_MOD_CONTROL : 0)
                        | (codecDefaults.get("toggleAlt").getAsBoolean() ? GLFW.GLFW_MOD_ALT : 0);
                assignChunkKey(((Number) binding.defaults()).intValue(), modifiers);
                return;
            }
            if (moduleId().equals("auto-text-hotkey") && hotkeyBindingPath(binding.path())) {
                assignHotkey(binding.path(), "KEY_NONE", 0);
                return;
            }
            Object value = binding.defaults();
            update(id, binding.option().kind() == NativeModuleSettings.Kind.COLOR
                    ? String.format(Locale.ROOT, "%08X", ((Number) value).intValue())
                    : value instanceof Enum<?> choice ? choice.name() : String.valueOf(value));
        }
        public void resetAll() {
            boolean enabled = bridge.enabled();
            if (resetItemCustomizer()) return;
            if (bridge.settings() instanceof AutoTextActions actions && moduleId().equals("auto-text-actions")) {
                if (scope.isEmpty()) mutate(actions::reset);
                else mutate(() -> {
                    int index = Integer.parseInt(scope.substring("actions.".length()));
                    JsonObject defaults = RecoveredSettingsSchema.sourceDefault(moduleId(), scope).getAsJsonObject();
                    AutoTextActions.Action action = actions.actions().get(index);
                    PortableSettings.load(action, defaults);
                    action.validate();
                });
                return;
            }
            if (bridge.settings() instanceof AutoTextHotkey hotkeys && moduleId().equals("auto-text-hotkey")) {
                if (scope.isEmpty()) mutate(hotkeys::resetBindings);
                else mutate(() -> hotkeys.entries().stream().filter(entry -> scope.equals("options." + entry.id()))
                        .findFirst().orElseThrow().reset());
                return;
            }
            if (scope.isEmpty()) mutate(() -> { bridge.load(codecDefaults.deepCopy()); bridge.enabled(enabled); });
            else mutate(() -> {
                JsonObject updated = RecoveredSettingsCodec.resetScope(ownerValues(), codecDefaults, scope,
                        RecoveredSettingsSchema.sourceDefault(moduleId(), scope));
                bridge.load(updated); bridge.enabled(enabled);
            });
        }

        private boolean resetItemCustomizer() {
            if (!moduleId().equals("item-customizer")) return false;
            ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
            if (owner == null) return false;
            mutate(() -> {
                bridge.enabled(bridge.enabled());
                if (scope.isEmpty() || scope.equals("CUSTOM_HELD_ITEMS")) owner.held.reset();
                if (scope.isEmpty() || scope.equals("HELD_ITEM_ANIMATIONS")) owner.animations.load(Map.of());
                if (scope.isEmpty() || scope.equals("CUSTOM_DROPPED_ITEMS")) owner.dropped.reset();
                String prefix = "CUSTOM_HELD_ITEMS.individualConfigs.";
                if (scope.startsWith(prefix)) {
                    ItemCustomizer.Config config = heldConfig(owner, scope.substring(prefix.length()));
                    config.splitHands(false);
                    PortableSettings.load(config, PortableSettings.save(owner.new Config()));
                }
            });
            return true;
        }
        public void performAction(String id) {
            if (id.startsWith("native:copyHand:")) { copyHand(id.substring("native:copyHand:".length())); return; }
            if (id.equals("native:addRow")) {
                if (!scope.isEmpty()) throw new IllegalArgumentException("Rows can only be added from their collection page");
                addCollectionRow();
                return;
            }
            if (id.startsWith("native:cloneRow:") && scope.isEmpty() && moduleId().equals("auto-text-actions")
                    && bridge.settings() instanceof AutoTextActions actions) {
                String row = id.substring("native:cloneRow:".length());
                if (!childRoutes().containsKey(row)) throw new IllegalArgumentException("Collection row is no longer available");
                int index = Integer.parseInt(row.substring("actions.".length()));
                mutate(() -> actions.cloneAction(actions.actions().get(index)));
                return;
            }
            if (id.startsWith("native:removeRow:")) {
                if (!scope.isEmpty()) throw new IllegalArgumentException("Rows can only be removed from their collection page");
                String row = id.substring("native:removeRow:".length());
                if (!childRoutes().containsKey(row)) throw new IllegalArgumentException("Collection row is no longer available");
                removeCollectionRow(row);
                return;
            }
            if (id.startsWith("bind:")) { capturing = binding(id.substring(5)).path(); return; }
            if (bindings().stream().anyMatch(binding -> binding.path().equals(id)
                    && binding.option().kind() == NativeModuleSettings.Kind.KEYBIND)) { capturing = id; return; }
            if (id.equals("save")) { persist.accept(bridge); return; }
            if (!id.startsWith("action:")) throw new IllegalArgumentException("Unknown action " + id);
            var actions = bridge.actions();
            int index = Integer.parseInt(id.substring(7));
            if (index < 0 || index >= actions.size()) throw new IllegalArgumentException("Action is no longer available");
            try {
                actions.get(index).run().run();
                persist.accept(bridge);
            } finally { cachedBindings = null; }
        }

        private void copyHand(String target) {
            if (!moduleId().equals("item-customizer") || !scope.startsWith("CUSTOM_HELD_ITEMS.individualConfigs.")
                    || (!target.equals(scope + ".rightHand") && !target.equals(scope + ".leftHand")))
                throw new IllegalArgumentException("Unknown hand configuration");
            mutate(() -> {
                ItemCustomizer owner = RecoveredItemSelectionPage.owner(bridge);
                if (owner == null) throw new IllegalArgumentException("Installed ItemCustomizer owner is unavailable");
                String prefix = "CUSTOM_HELD_ITEMS.individualConfigs.";
                ItemCustomizer.Config config = heldConfig(owner, scope.substring(prefix.length()));
                bridge.enabled(bridge.enabled());
                config.copyFromOther(target.endsWith(".rightHand") ? ItemCustomizer.Hand.RIGHT : ItemCustomizer.Hand.LEFT);
            });
        }

        public boolean keyPressed(int key, int scanCode, int modifiers) {
            if (capturing == null) return false;
            if (moduleId().equals("auto-text-hotkey") && hotkeyBindingPath(capturing)) {
                String value;
                if (key == GLFW.GLFW_KEY_ESCAPE) value = "KEY_NONE";
                else {
                    var portable = MovementKeys.keyboard(key, scanCode);
                    if (portable == null) return true;
                    value = portable.name();
                }
                String target = capturing; capturing = null;
                assignHotkey(target, value, key == GLFW.GLFW_KEY_ESCAPE ? 0 : modifiers);
                return true;
            }
            if (key == GLFW.GLFW_KEY_ESCAPE) { capturing = null; return true; }
            var binding = binding(capturing);
            if (moduleId().equals("chunk-borders") && binding.path().equals("toggleChunkBorders")) {
                if (key < 0) return true;
                boolean clear = key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE;
                capturing = null;
                assignChunkKey(clear ? 0 : key, clear ? 0 : modifiers);
                return true;
            }
            String encoded;
            if (key == GLFW.GLFW_KEY_BACKSPACE || key == GLFW.GLFW_KEY_DELETE) encoded = binding.value() instanceof Number ? "0" : "KEY_NONE";
            else if (binding.value() instanceof Number) encoded = Integer.toString(key);
            else if (binding.option().choices().contains("KEY_NONE") || String.valueOf(binding.value()).startsWith("KEY_")) {
                var portable = MovementKeys.keyboard(key, scanCode);
                if (portable == null) return true;
                encoded = portable.name();
            } else encoded = InputUtil.fromKeyCode(key, scanCode).getTranslationKey();
            String target = capturing; capturing = null;
            update(target, encoded);
            return true;
        }

        private void assignChunkKey(int key, int modifiers) {
            mutate(() -> {
                JsonObject updated = ownerValues();
                updated.addProperty("toggleChunkBorders", key);
                updated.addProperty("toggleShift", (modifiers & GLFW.GLFW_MOD_SHIFT) != 0);
                updated.addProperty("toggleControl", (modifiers & GLFW.GLFW_MOD_CONTROL) != 0);
                updated.addProperty("toggleAlt", (modifiers & GLFW.GLFW_MOD_ALT) != 0);
                bridge.load(updated);
            });
        }

        public boolean mousePressed(int button) {
            if (capturing == null) return false;
            if (moduleId().equals("auto-text-hotkey") && hotkeyBindingPath(capturing)) {
                if (button < 0 || button >= 16) return true;
                String target = capturing; capturing = null;
                assignHotkey(target, "KEY_MOUSE" + (button + 1), mouseModifiers());
                return true;
            }
            Binding binding = binding(capturing);
            if (binding.value() instanceof Number || button < 0 || button >= 16) return true;
            String encoded = binding.option().choices().contains("KEY_NONE") || String.valueOf(binding.value()).startsWith("KEY_")
                    ? CameraInput.Key.fromMouse(button).name() : InputUtil.Type.MOUSE.createFromCode(button).getTranslationKey();
            String target = capturing; capturing = null; update(target, encoded); return true;
        }

        private int mouseModifiers() {
            long window = net.minecraft.client.MinecraftClient.getInstance().getWindow().getHandle();
            int modifiers = 0;
            if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
                    || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS) modifiers |= GLFW.GLFW_MOD_SHIFT;
            if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_ALT) == GLFW.GLFW_PRESS
                    || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_ALT) == GLFW.GLFW_PRESS) modifiers |= GLFW.GLFW_MOD_ALT;
            boolean control = net.minecraft.client.MinecraftClient.IS_SYSTEM_MAC
                    ? GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_SUPER) == GLFW.GLFW_PRESS
                        || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SUPER) == GLFW.GLFW_PRESS
                    : GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_CONTROL) == GLFW.GLFW_PRESS
                        || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_CONTROL) == GLFW.GLFW_PRESS;
            if (control) modifiers |= GLFW.GLFW_MOD_CONTROL;
            return modifiers;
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
    private static NativeModuleSettings.Option option(String module, String path, Class<?> type, Object value, List<String> choices) {
        String decodedPath = unescape(path);
        String label = module.equals("auto-text-hotkey") && decodedPath.matches("options\\.\\d+hotkey\\.\\d+hotkey\\.value")
                ? label("binding") : label(decodedPath.substring(decodedPath.lastIndexOf('.') + 1));
        if (type == boolean.class || type == Boolean.class) return NativeModuleSettings.Option.toggle(path, label);
        if (module.equals("auto-text-actions") && type == String.class)
            return NativeModuleSettings.Option.text(path, label, Integer.MAX_VALUE);
        if (module.equals("auto-text-hotkey") && type == String.class)
            return decodedPath.matches("options\\.\\d+hotkey\\.\\d+hotkey\\.value")
                    ? NativeModuleSettings.Option.keybind(path, label)
                    : NativeModuleSettings.Option.text(path, label, Integer.MAX_VALUE);
        if (RecoveredSettingsSchema.symbolicKey(type, value, choices) || module.equals("chunk-borders") && path.equals("toggleChunkBorders"))
            return new NativeModuleSettings.Option(path, label, NativeModuleSettings.Kind.KEYBIND, 0, 0, 1, choices);
        if (!choices.isEmpty()) return NativeModuleSettings.Option.choice(path, label, choices);
        String leaf = decodedPath.substring(decodedPath.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        String parent = decodedPath.contains(".") ? decodedPath.substring(0, decodedPath.lastIndexOf('.')).toLowerCase(Locale.ROOT) : "";
        if ((type == int.class || type == Integer.class || type == long.class || type == Number.class)
                && (leaf.matches(".*(?:color|colour)(?:end|start|[0-9]+)?|argb|rgb")
                    || leaf.equals("value") && parent.matches(".*(?:color|colour)")))
            return NativeModuleSettings.Option.color(path, label);
        var range = RecoveredSettingsSchema.range(module, path);
        if (range != null && value instanceof Number) {
            // The shared UI contract requires a positive slider step. Continuous source ranges
            // stay exact through numeric entry rather than being silently quantized or crashing
            // page construction; discrete source ranges retain slider interaction.
            if (range.step() > 0) return NativeModuleSettings.Option.slider(path, label, range.min(), range.max(), range.step());
            return new NativeModuleSettings.Option(path, label, NativeModuleSettings.Kind.NUMBER,
                    range.min(), range.max(), 1, List.of());
        }
        if (value instanceof Number || type.isPrimitive() && type != boolean.class)
            return NativeModuleSettings.Option.number(path, label);
        return NativeModuleSettings.Option.text(path, label, Integer.MAX_VALUE);
    }
    private static List<String> codecChoices(String path, Object value) {
        path = unescape(path);
        if (path.endsWith(".anchor")) return Arrays.stream(dev.lunarmodules.core.Anchor.values()).map(Enum::name).toList();
        if (path.endsWith(".textAlignment")) return Arrays.stream(dev.lunarmodules.core.TextAlignment.values()).map(Enum::name).toList();
        if (path.equals("renderingOptions")) return Arrays.stream(dev.lunarmodules.modules.twoditems.TwoDimensionalItems.RenderingOptions.values())
                .map(dev.lunarmodules.modules.twoditems.TwoDimensionalItems.RenderingOptions::id).toList();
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
    private static String escape(String value) { return RecoveredSettingsCodec.escape(value); }
    private static String unescape(String value) { return RecoveredSettingsCodec.unescape(value); }
    /** Match separators without decoding escaped literal dots inside a codec key. */
    private static boolean pathInScope(String module, String path, String scope) {
        if (path.equals(scope) || path.startsWith(scope + ".")) return true;
        // Particle properties are flat literal-dot keys in Properties, while their native
        // child pages group each escaped prefix. Do not decode dots before finding the group.
        return module.equals("particle-changer") && scope.startsWith("PARTICLE_CHANGER_")
                && path.startsWith(scope + "%2E");
    }
    private static String label(String key) {
        String decoded = unescape(key);
        String fallback = decoded.replace('_', ' ').replace('-', ' ').replaceAll("([a-z0-9])([A-Z])", "$1 $2");
        if (!fallback.isEmpty()) fallback = Character.toUpperCase(fallback.charAt(0)) + fallback.substring(1);
        return InventorySettingsLabels.translate("settings." + decoded + ".name",
                InventorySettingsLabels.translate("settings." + decoded,
                        InventorySettingsLabels.translate("settings.labels." + decoded,
                                InventorySettingsLabels.translate("features." + decoded + ".details.name", fallback))));
    }
}
