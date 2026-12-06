package dev.renderhud.inventorypack.settings;

import dev.lunarmodules.modules.inventorymod.Input;
import dev.lunarmodules.modules.inventorymod.InventoryLifecycle;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.lunarmodules.modules.inventorymod.InventoryScalarControls;
import dev.lunarmodules.modules.inventorymod.InventorySearch;
import dev.lunarmodules.modules.inventorymod.InventorySettings;
import dev.lunarmodules.modules.inventorymod.Options;
import dev.lunarmodules.modules.packorganizer.PackOrganizer;
import dev.lunarmodules.modules.packorganizer.Setting;
import dev.renderhud.deobfuscated.settings.SettingsColorCodec;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.inventory.InventoryNativeInput;
import dev.renderhud.inventorypack.pack.VanillaPackOrganizerAdapter;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Native page views over the client-lifetime Inventory and Pack setting identities. */
public final class InventoryModuleSettingsPages {
    private InventoryModuleSettingsPages() { }

    /** Unknown ids do not initialize or otherwise touch the Inventory/Pack runtime. */
    public static NativeModuleSettings.Page create(String id) {
        if (id == null) return null;
        String featureId = switch (id) {
            case "inventory-mod" -> InventoryMod.ID;
            case "slot-locking" -> InventoryMod.Locking.ID;
            case "slot-binding" -> InventoryMod.Binding.ID;
            case "inventory-hud" -> dev.lunarmodules.modules.inventorymod.InventoryHud.ID;
            case "inventory-search" -> InventorySearch.ID;
            case "pack-organizer" -> PackOrganizer.ID;
            default -> null;
        };
        if (featureId == null) return null;
        InventoryPackRuntime runtime = InventoryPackRuntime.instance();
        return PackOrganizer.ID.equals(featureId) ? new PackPage(id, runtime)
                : new InventoryPage(id, featureId, runtime);
    }

    private record Entry(NativeModuleSettings.Option option, Supplier<?> current, Supplier<?> defaults,
                         Consumer<String> write, Runnable reset, BooleanSupplier available) { }

    private abstract static class Page implements NativeModuleSettings.Page {
        final InventoryPackRuntime runtime;
        final InventorySettingsLabels labels = new InventorySettingsLabels();
        final Map<String, Entry> entries = new LinkedHashMap<>();
        final List<NativeModuleSettings.Node> hierarchy = new ArrayList<>();
        private final String id, featureId;

        Page(String id, String featureId, InventoryPackRuntime runtime) {
            this.id = id;
            this.featureId = featureId;
            this.runtime = runtime;
        }

        @Override public String id() { return id; }
        @Override public String title() { return labels.feature(featureId, "name"); }
        @Override public String description() { return labels.feature(featureId, "description"); }
        @Override public List<NativeModuleSettings.Option> options() {
            return entries.values().stream().map(Entry::option).toList();
        }
        @Override public List<NativeModuleSettings.Node> nodes() { return List.copyOf(hierarchy); }
        @Override public boolean structured() { return true; }
        @Override public Object value(String id) { return entry(id).current().get(); }
        @Override public Object defaultValue(String id) { return entry(id).defaults().get(); }
        @Override public boolean enabled(String id) {
            Entry entry = entries.get(id);
            return entry != null && entry.available().getAsBoolean();
        }
        @Override public boolean canReset(String id) {
            Entry entry = entries.get(id);
            return entry != null && entry.reset() != null && enabled(id);
        }

        final Entry entry(String id) {
            Entry entry = entries.get(id);
            if (entry == null) throw new IllegalArgumentException("Unknown Inventory/Pack setting: " + id);
            return entry;
        }

        final NativeModuleSettings.Item add(NativeModuleSettings.Option option, Supplier<?> current,
                                             Supplier<?> defaults, Consumer<String> write, Runnable reset,
                                             BooleanSupplier available) {
            Entry entry = new Entry(option, current, defaults, write, reset, available);
            if (entries.putIfAbsent(option.id(), entry) != null)
                throw new IllegalArgumentException("Duplicate Inventory/Pack setting: " + option.id());
            return new NativeModuleSettings.Item(option, ignored -> available.getAsBoolean());
        }

        final void mutate(Runnable change) {
            try { change.run(); }
            finally { runtime.requestSave(); }
        }

        @Override public void update(String id, String encoded) {
            Entry entry = entry(id);
            if (enabled(id)) mutate(() -> entry.write().accept(encoded));
        }

        @Override public void reset(String id) {
            Entry entry = entry(id);
            if (canReset(id)) resetSettings(entry.reset());
        }

        @Override public void resetAll() {
            resetSettings(() -> {
                // Include hidden options, just as the owner's settings reset does.
                // Feature switches and actions have no reset callback.
                for (Entry entry : entries.values()) if (entry.reset() != null) entry.reset().run();
            });
        }

        void resetSettings(Runnable reset) { mutate(reset); }
    }

    private static final class InventoryPage extends Page {
        private final InventoryLifecycle lifecycle;
        private final InventoryNativeInput physical;
        private final Map<String, Options.Setting> settings = new LinkedHashMap<>();
        private final Map<String, Options.Value<Input.Binding>> keys = new LinkedHashMap<>();
        private final Map<String, Supplier<Boolean>> colorFlags = new LinkedHashMap<>();
        private String capturing;
        private Input.Key pending;

        InventoryPage(String id, String featureId, InventoryPackRuntime runtime) {
            super(id, featureId, runtime);
            lifecycle = runtime.inventory().lifecycle();
            physical = new InventoryNativeInput(MinecraftClient.getInstance(), null);
            InventoryLifecycle.Node feature = InventoryMod.ID.equals(featureId)
                    ? lifecycle.root() : lifecycle.child(featureId);
            hierarchy.add(featureSwitch("enabled", feature));
            if (feature == lifecycle.root()) {
                // C_01981 prepends the uncategorized feature headers. Search is
                // placed in GENERAL after the owner's own option roots.
                for (InventoryLifecycle.Node child : feature.children())
                    if (!InventorySearch.ID.equals(child.id())) hierarchy.add(featureGroup(child));
                hierarchy.addAll(featureSettings(feature));
                for (InventoryLifecycle.Node child : feature.children()) {
                    if (InventorySearch.ID.equals(child.id())) {
                        hierarchy.add(new NativeModuleSettings.Group(
                                NativeModuleSettingsLayout.SECTION_PREFIX + "generalOptions",
                                labels.setting("labels.generalOptions"), List.of(featureGroup(child)), true));
                    }
                }
            } else hierarchy.addAll(featureSettings(feature));
        }

        private static boolean supported(InventoryLifecycle.Node feature) {
            return feature.criteria() == null || feature.criteria().available();
        }

        private NativeModuleSettings.Item featureSwitch(String id, InventoryLifecycle.Node feature) {
            return add(NativeModuleSettings.Option.toggle(id, labels.feature(feature.id(), "name")),
                    feature::rawSwitch, feature::defaultSwitch,
                    encoded -> feature.setSwitch(booleanValue(encoded)), null, () -> supported(feature));
        }

        private NativeModuleSettings.Group featureGroup(InventoryLifecycle.Node feature) {
            List<NativeModuleSettings.Node> children = new ArrayList<>();
            children.add(featureSwitch(feature.id() + ".enabled", feature));
            children.addAll(featureSettings(feature));
            return new NativeModuleSettings.Group("feature:" + feature.id(),
                    labels.feature(feature.id(), "name"), children, feature.expanded(), ignored -> supported(feature));
        }

        private List<NativeModuleSettings.Node> featureSettings(InventoryLifecycle.Node feature) {
            if (!feature.optionsPublished() || feature.settings() == null) return List.of();
            InventorySettings.Graph graph = feature.settings();
            List<NativeModuleSettings.Node> result = new ArrayList<>();
            for (Options.Setting setting : graph.roots())
                result.add(settingNode(setting, setting.id(), () -> supported(feature)));
            return result;
        }

        private NativeModuleSettings.Node settingNode(Options.Setting setting, String id,
                                                       BooleanSupplier parentVisible) {
            BooleanSupplier visible = () -> parentVisible.getAsBoolean() && !setting.hidden();
            String label = labels.setting(setting instanceof Options.Category ? "labels." + setting.id() : setting.id());
            List<NativeModuleSettings.Node> children = new ArrayList<>();
            if (!(setting instanceof Options.Category)) {
                Options.Setting previous = settings.putIfAbsent(id, setting);
                if (previous != null && previous != setting)
                    throw new IllegalArgumentException("Conflicting Inventory setting: " + id);
                NativeModuleSettings.Option option = option(setting, id, label);
                if (previous == null) {
                    children.add(add(option, () -> current(id, setting), () -> defaults(setting),
                            encoded -> write(setting, encoded), setting::reset, visible));
                } else children.add(new NativeModuleSettings.Item(entry(id).option(), ignored -> visible.getAsBoolean()));
            }
            // Traverse the published graph, including its dynamic hidden predicates.
            for (Options.Setting child : setting.children())
                children.add(settingNode(child, child.id(), visible));
            if (setting instanceof Options.ColorValue color) {
                // These live child Options are serialized inside their ColorValue;
                // they are deliberately absent from InventorySettings.Graph.all().
                colorFlags.put(id + ".alphaAllowed", color::alphaAllowed);
                colorFlags.put(id + ".chromaAllowed", color::chromaAllowed);
                BooleanSupplier chromaVisible = () -> visible.getAsBoolean() && color.chromaAllowed();
                children.add(settingNode(color.chroma, id + "." + color.chroma.id(), chromaVisible));
                children.add(settingNode(color.speed, id + "." + color.speed.id(), chromaVisible));
                children.add(settingNode(color.type, id + "." + color.type.id(), chromaVisible));
            }
            if (!(setting instanceof Options.Category) && children.size() == 1) return children.getFirst();
            boolean expanded = setting instanceof Options.Value<?> value ? value.expanded() : true;
            String groupId = setting instanceof Options.Category
                    ? NativeModuleSettingsLayout.SECTION_PREFIX + id : "group:" + id;
            return new NativeModuleSettings.Group(groupId, label, children, expanded, ignored -> visible.getAsBoolean());
        }

        @SuppressWarnings("unchecked")
        private NativeModuleSettings.Option option(Options.Setting setting, String id, String label) {
            if (setting instanceof Options.ColorValue) return NativeModuleSettings.Option.color(id, label);
            if (!(setting instanceof Options.Value<?> value))
                throw new IllegalArgumentException("Unsupported Inventory setting: " + setting.id());
            Object defaults = value.defaults();
            if (defaults instanceof Boolean) return NativeModuleSettings.Option.toggle(id, label);
            if (defaults instanceof Input.Binding) {
                keys.put(id, (Options.Value<Input.Binding>) value);
                return NativeModuleSettings.Option.keybind(id, label);
            }
            if (defaults instanceof Enum<?> enumeration) {
                List<String> choices = new ArrayList<>();
                for (Enum<?> constant : enumeration.getDeclaringClass().getEnumConstants()) choices.add(constant.name());
                return NativeModuleSettings.Option.choice(id, label, choices);
            }
            if (defaults instanceof Number) {
                Options.NumberRange range = value.range();
                if (range == null) return NativeModuleSettings.Option.number(id, label);
                double min = range.min().doubleValue(), max = range.max().doubleValue();
                if (value.integral()) return NativeModuleSettings.Option.slider(id, label, min, max, 1);
                if (range.subdivisions() > 0)
                    return NativeModuleSettings.Option.slider(id, label, min, max, 1.0 / range.subdivisions());
                // NUMBER retains recovered bounds without guessing a slider step.
                // The contract's required step field is unused for typed numbers.
                return new NativeModuleSettings.Option(id, label, NativeModuleSettings.Kind.NUMBER, min, max, 1, List.of());
            }
            throw new IllegalArgumentException("Unsupported Inventory value: " + setting.id());
        }

        private Object current(String id, Options.Setting setting) {
            if (id.equals(capturing)) return "?";
            return display(setting.effective());
        }

        private static Object defaults(Options.Setting setting) {
            if (setting instanceof Options.Value<?> value) return display(value.defaults());
            if (setting instanceof Options.ColorValue color) return color.defaults();
            throw new IllegalArgumentException("No value default for " + setting.id());
        }

        private static Object display(Object value) {
            if (value instanceof Input.Binding binding) return InventoryScalarControls.bindingText(binding);
            return value instanceof Enum<?> enumeration ? enumeration.name() : value;
        }

        /** Color permission metadata is read-only and does not create settings. */
        @Override public Object value(String id) {
            Supplier<Boolean> flag = colorFlags.get(id);
            return flag == null ? super.value(id) : flag.get();
        }
        @Override public Object defaultValue(String id) {
            Supplier<Boolean> flag = colorFlags.get(id);
            return flag == null ? super.defaultValue(id) : flag.get();
        }

        private static void write(Options.Setting setting, String encoded) {
            if (setting instanceof Options.ColorValue color) {
                // ColorValue.set enforces alphaAllowed, including HSV alpha patches.
                color.set(SettingsColorCodec.decode(color.get(), encoded));
                return;
            }
            if (!(setting instanceof Options.Value<?> value))
                throw new IllegalArgumentException("Not a value setting: " + setting.id());
            Object defaults = value.defaults();
            if (defaults instanceof Boolean) assign(value, booleanValue(encoded));
            else if (defaults instanceof Number) {
                double number;
                try { number = Double.parseDouble(encoded.trim()); }
                catch (NumberFormatException failure) { throw new IllegalArgumentException("Invalid number", failure); }
                if (!Double.isFinite(number)) throw new IllegalArgumentException("Number must be finite");
                Options.NumberRange range = value.range();
                if (range != null) number = Math.max(range.min().doubleValue(), Math.min(range.max().doubleValue(), number));
                value.setNumber(number);
            } else if (defaults instanceof Enum<?> enumeration) {
                for (Enum<?> constant : enumeration.getDeclaringClass().getEnumConstants()) {
                    if (constant.name().equalsIgnoreCase(encoded.trim())) { assign(value, constant); return; }
                }
                throw new IllegalArgumentException("Unknown " + setting.id() + " choice: " + encoded);
            } else throw new IllegalArgumentException("Use key capture for " + setting.id());
        }

        @SuppressWarnings({"rawtypes", "unchecked"})
        private static void assign(Options.Value<?> value, Object next) { ((Options.Value) value).set(next); }

        @Override void resetSettings(Runnable reset) {
            cancelCapture();
            // Resetting slotBindingLockBound can enable Locking through its actual
            // listener. Preserve all raw switches without bypassing that listener.
            Map<InventoryLifecycle.Node, Boolean> switches = new LinkedHashMap<>();
            switches.put(lifecycle.root(), lifecycle.root().rawSwitch());
            for (InventoryLifecycle.Node child : lifecycle.root().children()) switches.put(child, child.rawSwitch());
            mutate(() -> {
                try { reset.run(); }
                finally { switches.forEach(InventoryLifecycle.Node::setSwitch); }
            });
        }

        @Override public void performAction(String id) {
            entry(id);
            if (!keys.containsKey(id)) throw new UnsupportedOperationException("Unsupported Inventory action: " + id);
            if (!enabled(id)) return;
            boolean wasCapturing = id.equals(capturing);
            cancelCapture();
            if (!wasCapturing) capturing = id;
        }

        @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
            if (capturing == null) return false;
            if (!enabled(capturing)) { cancelCapture(); return true; }
            Input.Key mapped = InventoryNativeInput.key(key);
            // The existing native host consumes unmapped GLFW keys without
            // sending KEY_NONE into the portable capture control.
            if (mapped == Input.Key.KEY_NONE) return true;
            if (mapped == Input.Key.KEY_ESCAPE) capture(new Input.Binding(Input.Key.KEY_NONE));
            else if (mapped == Input.Key.KEY_LSHIFT || mapped == Input.Key.KEY_LCONTROL || mapped == Input.Key.KEY_LMENU)
                pending = mapped;
            else capture(new Input.Binding(captureDown(Input.Key.KEY_LMENU), captureDown(Input.Key.KEY_LSHIFT),
                    captureDown(Input.Key.KEY_LCONTROL), mapped));
            return true;
        }

        @Override public boolean mousePressed(int button) {
            if (capturing == null || button < 2 || button > 5) return false;
            capture(new Input.Binding(Input.Key.fromMouse(button)));
            return true;
        }

        /** Preserve C_02063's physical modifier priority, including its left-key rules. */
        private boolean captureDown(Input.Key key) {
            if (physical.down(Input.Key.KEY_LSHIFT)) return key == Input.Key.KEY_LSHIFT;
            if (physical.control()) return key == Input.Key.KEY_LCONTROL;
            return physical.down(Input.Key.KEY_LMENU) ? key == Input.Key.KEY_LMENU : physical.down(key);
        }

        @Override public void tick() {
            if (capturing == null) return;
            if (!enabled(capturing)) cancelCapture();
            else if (pending != null && !captureDown(pending)) capture(new Input.Binding(pending));
        }

        private void capture(Input.Binding binding) {
            Options.Value<Input.Binding> value = keys.get(capturing);
            cancelCapture();
            mutate(() -> value.set(binding));
        }

        private void cancelCapture() { capturing = null; pending = null; }
    }

    private static final class PackPage extends Page {
        private static final String RESOURCE_PACKS = "resourcePacks";
        private final PackOrganizer packs;

        PackPage(String id, InventoryPackRuntime runtime) {
            super(id, PackOrganizer.ID, runtime);
            packs = runtime.packs();
            hierarchy.add(add(NativeModuleSettings.Option.toggle("enabled", labels.feature(PackOrganizer.ID, "name")),
                    packs::rawEnabled, packs.enabledSetting::initial,
                    encoded -> packs.setEnabled(booleanValue(encoded)), null, () -> true));
            // The registry has already applied Pack's recovered minimum-version gate.
            for (Setting<?> setting : packs.settings.roots()) hierarchy.add(settingNode(setting, () -> true));
            String label = InventorySettingsLabels.translate("rewind.packs", "Resource Packs");
            add(NativeModuleSettings.Option.action(RESOURCE_PACKS, label), () -> "", () -> "",
                    ignored -> { throw new IllegalArgumentException("Resource packs is an action"); }, null, () -> true);
            hierarchy.add(new NativeModuleSettings.Action(RESOURCE_PACKS, label));
        }

        private NativeModuleSettings.Node settingNode(Setting<?> setting, BooleanSupplier parentVisible) {
            BooleanSupplier visible = () -> parentVisible.getAsBoolean() && !setting.hidden();
            if (setting != packs.showIncompatibleSetting)
                throw new IllegalArgumentException("Unsupported Pack setting: " + setting.id());
            NativeModuleSettings.Item item = add(NativeModuleSettings.Option.toggle(setting.id(), labels.setting(setting.id())),
                    packs::rawShowIncompatible, packs.showIncompatibleSetting::initial,
                    encoded -> packs.setShowIncompatible(booleanValue(encoded)), setting::reset, visible);
            if (setting.children().isEmpty()) return item;
            List<NativeModuleSettings.Node> children = new ArrayList<>(List.of(item));
            for (Setting<?> child : setting.children()) children.add(settingNode(child, visible));
            return new NativeModuleSettings.Group("group:" + setting.id(), labels.setting(setting.id()), children, false,
                    ignored -> visible.getAsBoolean());
        }

        @Override public void performAction(String id) {
            if (!RESOURCE_PACKS.equals(id)) throw new UnsupportedOperationException("Unsupported Pack action: " + id);
            runtime.requestSave();
            MinecraftClient client = MinecraftClient.getInstance();
            VanillaPackOrganizerAdapter.open(client.currentScreen);
        }
    }

    private static boolean booleanValue(String encoded) {
        String value = encoded.trim();
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false"))
            throw new IllegalArgumentException("Boolean must be true or false");
        return Boolean.parseBoolean(value);
    }
}
