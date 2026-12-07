package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.Gson;
import dev.lunarmodules.modules.autotextactions.AutoTextActions;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.menu.NativeModuleSettings;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Constructor;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/** Adapter-level regression checks using fake owners; no Minecraft client or configuration files. */
public final class RecoveredModuleSettingsPagesTest {
    private static int assertions;

    public static void main(String[] args) throws Exception {
        materializesAndPersistsSparseCodecOptions();
        childResetIsScopedToItsLiveOwner();
        flattenedChildRoutesKeepPropertyKeysIntact();
        capturesNativeNumericKeyboardBindings();
        sparseActionRowsRetainTheirLiveIdentity();
        sparseHotkeyRowsRetainTheirBindingsAndResetSemantics();
        itemSelectionsAndHandEditsUseTheLiveOwner();
        System.out.println("RecoveredModuleSettingsPagesTest: " + assertions + " assertions passed");
    }

    private static void sparseActionRowsRetainTheirLiveIdentity() throws Exception {
        AutoTextActions owner = new AutoTextActions(new AutoTextActions.Effects() {
            public void pingSound(String resource) { }
            public void desktopInfo(String title, String message) { }
            public void ingameInfo(String title, String message) { }
            public void rebuildOptions() { }
            public void refreshScreen() { }
        });
        CollectionBridge bridge = new CollectionBridge("auto-text-actions", owner);
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page parent = page(bridge, bridge.save(), List.of(), saves);
        parent.performAction("native:addRow");
        AutoTextActions.Action first = owner.actions().getFirst();
        parent.performAction("native:addRow");
        AutoTextActions.Action second = owner.actions().get(1);
        second.triggerKey = "sibling";
        NativeModuleSettings.Page child = parent.childPage("child:actions.0");
        check(child != null && child.options().size() == 11, "empty serialized action rows expose every source setting");
        boolean rejected = false;
        try { child.update("actions.0.active", "invalid"); }
        catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected && owner.actions().getFirst() == first && saves.get() == 2,
                "invalid scalar input neither replaces a live row nor reaches persistence");
        child.update("actions.0.triggerKey", "true");
        check(owner.actions().getFirst() == first && first.triggerKey.equals("true"),
                "action text edits retain string type and live row identity");
        first.triggerKey = "KEY_A";
        child.tick();
        check(child.options().stream().anyMatch(option -> option.id().equals("actions.0.triggerKey")
                        && option.kind() == NativeModuleSettings.Kind.TEXT),
                "source text fields retain their control kind when the text resembles a key identity");
        child.update("actions.0.showTitleAction", "true");
        child.update("actions.0.titleText", "123");
        child.resetAll();
        check(owner.actions().getFirst() == first && first.triggerKey.isEmpty()
                        && first.titleText.isEmpty() && !first.showTitleAction,
                "row reset restores complete source defaults without replacing the action");
        check(owner.actions().get(1) == second && second.triggerKey.equals("sibling"),
                "row reset leaves the adjacent action unchanged");
        parent.performAction("native:removeRow:actions.0");
        check(owner.actions().size() == 1 && owner.actions().getFirst() == second,
                "collection removal calls the owner's row lifecycle");
        check(saves.get() == 7, "each successful collection mutation persists once");
        parent.performAction("native:cloneRow:actions.0");
        check(owner.actions().size() == 2 && owner.actions().get(1) != second
                        && owner.actions().get(1).triggerKey.equals("sibling"),
                "native clone uses the source owner's copy and lifecycle callbacks");
    }

    private static void sparseHotkeyRowsRetainTheirBindingsAndResetSemantics() throws Exception {
        AutoTextHotkey owner = new AutoTextHotkey(() -> 0, new AutoTextHotkey.BindingRegistry() {
            public void register(AutoTextHotkey.Entry entry) { }
            public void unregister(AutoTextHotkey.Entry entry) { }
        }, new AutoTextHotkey.Ui() {
            public void refresh(List<AutoTextHotkey.Entry> entries, boolean preserve, String removed) { }
            public void resetMinimumRow(String id) { }
            public void blockedPopup(String key) { }
            public void optionError(String id, Exception failure) { throw new AssertionError(failure); }
        });
        CollectionBridge bridge = new CollectionBridge("auto-text-hotkey", owner);
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page parent = page(bridge, bridge.save(), List.of(), saves);
        parent.performAction("native:addRow");
        AutoTextHotkey.Entry row = owner.entries().get(3);
        NativeModuleSettings.Page child = parent.childPage("child:options.4hotkey");
        check(child != null && child.options().stream().anyMatch(option ->
                        option.id().equals("options.4hotkey.4hotkey.value") && option.kind() == NativeModuleSettings.Kind.KEYBIND),
                "an added default-valued hotkey remains present despite its sparse save");
        row.binding = new AutoTextHotkey.Binding("KEY_A", true, true, false);
        child.update("options.4hotkey.value", "true");
        check(owner.entries().get(3) == row && row.text.equals("true") && row.binding.alt() && row.binding.shift(),
                "text edits preserve the registered hotkey identity and its binding modifiers");
        row.text = "KEY_A";
        child.tick();
        check(child.options().stream().anyMatch(option -> option.id().equals("options.4hotkey.value")
                        && option.kind() == NativeModuleSettings.Kind.TEXT),
                "hotkey message text cannot become a second binding control");
        check(child.value("options.4hotkey.4hotkey.value").equals("Alt + Shift + KEY_A"),
                "the binding control displays its stored modifiers");
        child.performAction("bind:options.4hotkey.4hotkey.value");
        check(child.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0) && row.binding.equals(AutoTextHotkey.Binding.none()),
                "Escape clears a hotkey and every stored modifier through its native capture route");
        child.resetAll();
        check(owner.entries().get(3) == row && row.text.equals("/Command"), "child reset retains the existing hotkey row");
        owner.notifyOnBlockedInput = false;
        owner.enabled = true;
        parent.resetAll();
        check(owner.entries().size() == 3 && !owner.notifyOnBlockedInput && owner.enabled,
                "root reset uses resetBindings and preserves source-exempt notification/enabled state");
    }

    private static void itemSelectionsAndHandEditsUseTheLiveOwner() throws Exception {
        ItemBridge bridge = itemBridge();
        ItemCustomizer owner = bridge.owner;
        JsonObject defaults = bridge.save();
        NativeModuleSettings.Page parent = page(bridge, defaults, List.of(), new AtomicInteger());
        NativeModuleSettings.Page held = parent.childPage("child:CUSTOM_HELD_ITEMS");
        NativeModuleSettings.Page selection = held.childPage("child:selectedItems");
        check(selection != null && owner.held.selectedItems.isEmpty(), "opening item selection has no mutation side effects");
        check(parent.childPage("child:selectedItems") == null && selection.childPage(null) == null,
                "item selection preserves null behavior outside its owning child route");
        String itemId = "example:literal.dot%key", encoded = RecoveredSettingsCodec.escape(itemId);
        selection.update(encoded, "true");
        ItemCustomizer.Config config = owner.held.individual.get(itemId);
        check(config != null && owner.held.selectedItems.contains(itemId), "selection creates the source-owned override");
        selection.update("minecraft:diamond", "true");
        ItemCustomizer.Config sibling = owner.held.individual.get("minecraft:diamond");
        sibling.right.x = .75f;
        owner.animations.heldItemSwingSpeed = 1.25f;
        held.tick();
        String prefix = "CUSTOM_HELD_ITEMS.individualConfigs." + encoded;
        NativeModuleSettings.Page child = held.childPage("child:" + prefix);
        check(child != null, "escaped item configuration IDs resolve to native child pages");
        child.update(prefix + ".rightHand.x", "0.25");
        child.update(prefix + ".splitHands", "true");
        child.update(prefix + ".leftHand.leftHand", "true");
        child.update(prefix + ".leftHand.scale", "0.8");
        child.update(prefix + ".leftHand.x", "0.5");
        child.performAction("native:copyHand:" + prefix + ".rightHand");
        check(owner.held.individual.get(itemId) == config && config.right.x == .5f && config.right.scale == .8f,
                "copy-hand edits the existing source configuration");
        check(owner.held.individual.get("minecraft:diamond") == sibling && sibling.right.x == .75f
                        && owner.animations.heldItemSwingSpeed == 1.25f && bridge.loads == 0,
                "hand edits and copy preserve adjacent configurations without loading the whole module");
        child.resetAll();
        check(owner.held.individual.get(itemId) == config && config.right.scale == 1 && config.right.x == 0
                        && config.right.enabled && !config.left.enabled && !config.splitHands,
                "configuration reset restores source defaults while retaining its identity");
        check(sibling.right.x == .75f && owner.animations.heldItemSwingSpeed == 1.25f,
                "configuration reset stays within its child scope");

        NativeModuleSettings.Page dropped = parent.childPage("child:CUSTOM_DROPPED_ITEMS");
        NativeModuleSettings.Page droppedSelection = dropped.childPage("child:selectedItems");
        String potion = "example:long_healing_splash";
        check(droppedSelection.options().stream().anyMatch(option -> option.id().equals(potion)),
                "item selection uses the owner's catalog including potion variants");
        droppedSelection.update(potion, "true");
        dropped.tick();
        String scale = "CUSTOM_DROPPED_ITEMS.options." + ItemCustomizer.Dropped.scaleKey(potion);
        check(dropped.canReset(scale) && ((Number) dropped.defaultValue(scale)).intValue() == 2,
                "a default-valued dropped scale exposes the recovered reset value");
        dropped.update(scale, "3.24");
        check(owner.dropped.scales.get(potion) == 3f, "dropped scale edits use the source half-step setter");
        dropped.reset(scale);
        check(owner.dropped.scales.get(potion) == 2f && bridge.loads == 0,
                "individual dropped reset updates its source-owned scale without reloading siblings");
        ItemBridge reloaded = itemBridge();
        reloaded.load(bridge.save());
        check(reloaded.owner.held.individual.size() == 2 && reloaded.owner.dropped.selectedItems.contains(potion)
                        && reloaded.owner.animations.heldItemSwingSpeed == 1.25f,
                "the owner codec persists item selections and sibling values across reload");
        droppedSelection.resetAll();
        check(owner.dropped.selectedItems.isEmpty() && owner.held.individual.size() == 2,
                "selection reset removes its own members through source callbacks");
        held.resetAll();
        check(owner.held.individual.isEmpty() && owner.animations.heldItemSwingSpeed == 1.25f,
                "held-page reset uses its owner lifecycle without resetting animations");
    }

    private static ItemBridge itemBridge() {
        List<ItemRegistry.ItemType> items = List.of(
                new ItemRegistry.ItemType("minecraft:diamond", new Object(), false, false),
                new ItemRegistry.ItemType("example:literal.dot%key", new Object(), false, false),
                new ItemRegistry.ItemType("minecraft:potion", new Object(), true, false),
                new ItemRegistry.ItemType("minecraft:splash_potion", new Object(), true, false),
                new ItemRegistry.ItemType("minecraft:lingering_potion", new Object(), true, false));
        ItemRegistry registry = new ItemRegistry(new ItemRegistry.NativeRegistry() {
            public List<ItemRegistry.ItemType> items() { return items; }
            public ItemRegistry.Stack defaultStack(String id) {
                return new ItemRegistry.Stack(items.stream().filter(item -> item.id().equals(id)).findFirst().orElseThrow(),
                        0, id, null, false);
            }
            public List<String> potionIds() { return List.of("example:long_healing"); }
            public ItemRegistry.Stack withPotion(ItemRegistry.Stack stack, String potion) {
                return new ItemRegistry.Stack(stack.item(), 0, "Healing", potion, false);
            }
        }, new ItemRegistry.Versions(true, false));
        return new ItemBridge(new ItemCustomizer(registry, 28, () -> 0, new ItemCustomizer.Changes() {
            public void rebuildOptionTree(String child) { }
            public void refreshOpenSettingsScreen() { }
            public void saveModuleManager() { }
            public void markEnableOptionAttention(String child) { }
            public void scheduleTicks(Runnable action, int ticks) { }
        }));
    }

    private static void capturesNativeNumericKeyboardBindings() throws Exception {
        FakeBridge bridge = new FakeBridge("chunk-borders", "CHUNK_BORDERS",
                json("{\"enabled\":true,\"toggleChunkBorders\":65,\"toggleShift\":false,"
                        + "\"toggleControl\":false,\"toggleAlt\":false}"));
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page page = page(bridge, bridge.save(), saves);

        check(page.options().stream().anyMatch(option -> option.id().equals("toggleChunkBorders")
                        && option.kind() == NativeModuleSettings.Kind.KEYBIND),
                "chunk-border key fields become native keybind controls");
        check(page.childPage("child:missing") == null, "unknown child action preserves null routing behavior");

        page.performAction("bind:toggleChunkBorders");
        check(page.keyPressed(GLFW.GLFW_KEY_B, 0, GLFW.GLFW_MOD_SHIFT)
                        && bridge.save().get("toggleChunkBorders").getAsInt() == GLFW.GLFW_KEY_B,
                "keyboard capture stores the selected native key code");
        check(bridge.save().get("toggleShift").getAsBoolean(), "keyboard capture retains the pressed modifier state");
        check(saves.get() == 1, "key assignment and modifier state persist atomically through the owner");
    }

    private static void flattenedChildRoutesKeepPropertyKeysIntact() throws Exception {
        JsonObject defaults = json("{\"enabled\":true,\"PARTICLE_CHANGER_FIRE_CHILD.enabled\":false,"
                + "\"PARTICLE_CHANGER_FIRE_CHILD.scale\":1,\"PARTICLE_CHANGER_WATER_CHILD.enabled\":false,"
                + "\"PARTICLE_CHANGER_WATER_CHILD.scale\":1}");
        JsonObject current = defaults.deepCopy();
        current.addProperty("PARTICLE_CHANGER_FIRE_CHILD.enabled", true);
        current.addProperty("PARTICLE_CHANGER_FIRE_CHILD.scale", 1.5);
        current.addProperty("PARTICLE_CHANGER_WATER_CHILD.enabled", true);
        FakeBridge bridge = new FakeBridge("particle-changer", "PARTICLE_CHANGER", current);
        NativeModuleSettings.Page parent = page(bridge, defaults, new AtomicInteger());
        NativeModuleSettings.Page fire = parent.childPage("child:PARTICLE_CHANGER_FIRE_CHILD");

        check(fire != null && fire.options().stream().anyMatch(option -> option.id().equals("PARTICLE_CHANGER_FIRE_CHILD%2Escale")),
                "flattened property child paths retain their literal separators when scoped");
        check(fire.options().stream().noneMatch(option -> option.id().startsWith("PARTICLE_CHANGER_WATER_CHILD")),
                "flattened child projection excludes sibling properties");
        fire.resetAll();
        check(!bridge.save().get("PARTICLE_CHANGER_FIRE_CHILD.enabled").getAsBoolean(),
                "flattened child reset restores its own default values");
        check(bridge.save().get("PARTICLE_CHANGER_WATER_CHILD.enabled").getAsBoolean(),
                "flattened child reset preserves the sibling child's live value");
    }

    private static void materializesAndPersistsSparseCodecOptions() throws Exception {
        FakeBridge bridge = new FakeBridge("fov", "FOV", json("{\"enabled\":true}"));
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page page = page(bridge, bridge.save(), saves);

        check(page.options().stream().anyMatch(option -> option.id().equals("defaultFov")),
                "default-valued FOV slider is present for sparse live codecs");
        check(page.options().stream().anyMatch(option -> option.id().equals("aimingMax")),
                "all adjustment controls are materialized");
        check(((Number) page.defaultValue("defaultFov")).intValue() == 70,
                "slider reset value comes from recovered source defaults");

        page.update("aimingModifier", "2.24");
        check(bridge.save().get("aimingModifier").getAsDouble() == 2,
                "adapter normalizes a discrete recovered float slider before owner load");
        check(saves.get() == 1, "successful update persists its live owner");

        page.update("defaultFov", "90");
        page.reset("defaultFov");
        check(bridge.save().get("defaultFov").getAsInt() == 70,
                "single-option reset uses source default metadata");
        check(bridge.save().get("aimingModifier").getAsDouble() == 2,
                "single-option reset leaves sibling codec values intact");

        page.resetAll();
        check(bridge.enabled, "reset all preserves the owner's enabled state");
        check(bridge.save().get("defaultFov").getAsInt() == 70
                && bridge.save().get("aimingModifier").getAsDouble() == 1,
                "reset all returns sparse FOV controls to their complete defaults");
    }

    private static void childResetIsScopedToItsLiveOwner() throws Exception {
        JsonObject defaults = json("{\"enabled\":false,"
                + "\"CUSTOM_HELD_ITEMS\":{\"enabled\":false,\"individualConfigs\":{\"global\":{\"enabled\":true}}},"
                + "\"HELD_ITEM_ANIMATIONS\":{\"enabled\":true,\"options\":{\"heldItemScaleSwing\":true,"
                + "\"customHeldItemSwingSpeed\":false,\"heldItemSwingSpeed\":0.5,\"heldItemIgnoreHaste\":false,"
                + "\"heldItemIgnoreMiningFatigue\":false,\"heldItemRotationlessDrink\":false,\"cancelReEquip\":false}},"
                + "\"CUSTOM_DROPPED_ITEMS\":{\"enabled\":false,\"options\":{\"selectedItems\":[]}}}");
        JsonObject current = defaults.deepCopy();
        current.getAsJsonObject("CUSTOM_HELD_ITEMS").addProperty("enabled", true);
        current.getAsJsonObject("HELD_ITEM_ANIMATIONS").getAsJsonObject("options").addProperty("heldItemSwingSpeed", 1.5);
        FakeBridge bridge = new FakeBridge("item-customizer", "ITEM_CUSTOMIZER", current);
        NativeModuleSettings.Page parent = page(bridge, defaults, new AtomicInteger());
        NativeModuleSettings.Page child = parent.childPage("child:HELD_ITEM_ANIMATIONS");

        check(child != null && child.id().endsWith(":HELD_ITEM_ANIMATIONS"), "native animation child route resolves on its owner");
        check(child.options().stream().anyMatch(option -> option.id().equals("HELD_ITEM_ANIMATIONS.enabled")),
                "scoped child exposes only its own controls");
        check(child.options().stream().noneMatch(option -> option.id().startsWith("CUSTOM_HELD_ITEMS.")),
                "scoped child does not leak sibling controls");
        child.resetAll();
        check(bridge.save().getAsJsonObject("HELD_ITEM_ANIMATIONS").getAsJsonObject("options")
                        .get("heldItemSwingSpeed").getAsDouble() == .5,
                "child reset restores its source-owned defaults");
        check(bridge.save().getAsJsonObject("CUSTOM_HELD_ITEMS").get("enabled").getAsBoolean(),
                "child reset preserves sibling child state on the same live owner");
    }

    private static NativeModuleSettings.Page page(FakeBridge bridge, JsonObject defaults, AtomicInteger saves) throws Exception {
        return page(bridge, defaults, List.of(), saves);
    }

    @SuppressWarnings("unchecked")
    private static NativeModuleSettings.Page page(ModuleBridge bridge, JsonObject defaults,
                                                  List<PortableSettings.Option> defaultsOptions,
                                                  AtomicInteger saves) throws Exception {
        Class<?> portablePage = java.util.Arrays.stream(RecoveredModuleSettingsPages.class.getDeclaredClasses())
                .filter(type -> type.getSimpleName().equals("PortablePage")).findFirst().orElseThrow();
        Constructor<?> constructor = portablePage
                .getDeclaredConstructor(ModuleBridge.class, JsonObject.class, List.class,
                        java.util.function.Consumer.class, String.class, String.class);
        constructor.setAccessible(true);
        return (NativeModuleSettings.Page) constructor.newInstance(bridge, defaults, defaultsOptions,
                (java.util.function.Consumer<ModuleBridge>) ignored -> saves.incrementAndGet(), "", "Test");
    }

    private static JsonObject json(String text) { return JsonParser.parseString(text).getAsJsonObject(); }

    private static final class FakeBridge implements ModuleBridge {
        private final String id, sourceId;
        private JsonObject values;
        private boolean enabled = true;
        FakeBridge(String id, String sourceId, JsonObject values) { this.id = id; this.sourceId = sourceId; this.values = values.deepCopy(); }
        public String id() { return id; }
        public String sourceId() { return sourceId; }
        public Object settings() { return new Object(); }
        public boolean enabled() { return enabled; }
        public void enabled(boolean value) { enabled = value; }
        public JsonObject save() { return values.deepCopy(); }
        public void load(JsonObject next) { values = next.deepCopy(); }
    }

    private static final class CollectionBridge implements ModuleBridge {
        private static final Gson JSON = new Gson();
        private final String id;
        private final Object owner;
        CollectionBridge(String id, Object owner) { this.id = id; this.owner = owner; }
        public String id() { return id; }
        public String sourceId() { return id.toUpperCase(java.util.Locale.ROOT).replace('-', '_'); }
        public Object settings() { return owner; }
        public boolean enabled() { return owner instanceof AutoTextActions actions ? actions.enabled : ((AutoTextHotkey) owner).enabled; }
        public void enabled(boolean value) {
            if (owner instanceof AutoTextActions actions) actions.enabled = value;
            else ((AutoTextHotkey) owner).enabled = value;
        }
        public JsonObject save() { return JSON.toJsonTree(owner instanceof AutoTextActions actions ? actions.save() : ((AutoTextHotkey) owner).save()).getAsJsonObject(); }
        @SuppressWarnings("unchecked") public void load(JsonObject values) {
            java.util.Map<String, Object> decoded = JSON.fromJson(values, java.util.Map.class);
            decoded.put("version", 26);
            if (owner instanceof AutoTextActions actions) actions.load(decoded);
            else ((AutoTextHotkey) owner).load(decoded);
        }
    }

    /** Mirrors VisualItems' complete live projection; the underlying source save is sparse. */
    private static final class ItemBridge implements ModuleBridge {
        private static final Gson JSON = new Gson();
        private final ItemCustomizer owner;
        private int loads;
        ItemBridge(ItemCustomizer owner) { this.owner = owner; }
        public String id() { return "item-customizer"; }
        public String sourceId() { return ItemCustomizer.ID; }
        public Object settings() { return owner; }
        public boolean enabled() { return owner.enabled; }
        public void enabled(boolean value) { owner.enabled = value; }
        public JsonObject save() {
            JsonObject result = JSON.toJsonTree(owner.save()).getAsJsonObject();
            result.addProperty("version", 28);
            JsonObject configs = result.getAsJsonObject("CUSTOM_HELD_ITEMS").getAsJsonObject("individualConfigs");
            owner.held.individual.forEach((id, config) -> configs.add(id, config(config)));
            configs.add("global", config(owner.held.global));
            configs.add("emptyArms", config(owner.held.emptyArms));
            JsonObject dropped = result.getAsJsonObject("CUSTOM_DROPPED_ITEMS").getAsJsonObject("options");
            owner.dropped.scales.forEach((id, value) -> dropped.addProperty(ItemCustomizer.Dropped.scaleKey(id), value));
            return result;
        }
        private static JsonObject config(ItemCustomizer.Config config) {
            JsonObject values = new JsonObject();
            values.addProperty("enabled", config.enabled);
            values.addProperty("splitHands", config.splitHands);
            values.add("rightHand", hand(config.right, "rightHand"));
            values.add("leftHand", hand(config.left, "leftHand"));
            return values;
        }
        private static JsonObject hand(ItemCustomizer.HandConfig hand, String key) {
            JsonObject values = JSON.toJsonTree(hand).getAsJsonObject();
            values.add(key, values.remove("enabled"));
            return values;
        }
        @SuppressWarnings("unchecked") public void load(JsonObject values) {
            loads++;
            owner.load(JSON.fromJson(values, java.util.Map.class));
        }
    }

    private static void check(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
