package dev.renderhud.deobfuscated.settings;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.Gson;
import dev.lunarmodules.modules.autotextactions.AutoTextActions;
import dev.lunarmodules.modules.autotexthotkey.AutoTextHotkey;
import dev.lunarmodules.modules.itemcustomizer.ItemCustomizer;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry;
import dev.lunarmodules.modules.blockoutline.BlockOutlineSettings;
import dev.lunarmodules.modules.coordinates.Coordinates;
import dev.lunarmodules.modules.fps.FpsModule;
import dev.lunarmodules.modules.packdisplay.PackDisplayModule;
import dev.lunarmodules.modules.waila.Waila;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.visual.CodecSettings;
import dev.renderhud.menu.NativeModuleSettings;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Constructor;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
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
        realOutlinePropertiesAndLiveColorPatches();
        wailaControlsReachThePainter();
        supplementalRadioColorsUseTheirPublishedCodec();
        typedCoordinatesRangesKeepTheRendererValid();
        commonHudThicknessUsesItsLivePainterOwner();
        packDisplayPublishesOnlyItsActualPainterControls();
        stopwatchAlignmentSurvivesItsDiskCodec();
        dev.renderhud.deobfuscated.navigation.WailaBridgeSettingsTest.main(args);
        dev.renderhud.deobfuscated.communication.RadioBridgeSettingsTest.main(args);
        System.out.println("RecoveredModuleSettingsPagesTest: " + assertions + " assertions passed");
    }

    private static void stopwatchAlignmentSurvivesItsDiskCodec() {
        var module = new dev.lunarmodules.modules.stopwatch.StopwatchModule();
        var timer = module.addTimer(1234L);
        var stopwatch = module.addStopwatch(5678L);
        for (var alignment : dev.lunarmodules.core.TextAlignment.values()) {
            timer.settings().hud.textAlignment = alignment;
            stopwatch.settings().hud.textAlignment = alignment;
            var saved = dev.renderhud.deobfuscated.hud.StopwatchSettingsCodec.save(module);
            var decoded = new dev.lunarmodules.modules.stopwatch.StopwatchModule();
            dev.renderhud.deobfuscated.hud.StopwatchSettingsCodec.load(decoded,
                    JsonParser.parseString(saved.toString()).getAsJsonObject());
            check(decoded.timers().get(timer.id()).settings().hud.textAlignment == alignment
                            && decoded.stopwatches().get(stopwatch.id()).settings().hud.textAlignment == alignment,
                    "Timer and stopwatch alignment " + alignment + " survives the actual serialized codec");
        }
        var legacy = new dev.lunarmodules.modules.stopwatch.StopwatchModule();
        legacy.load(module.save());
        check(legacy.timers().get(timer.id()).settings().hud.textAlignment == dev.lunarmodules.core.TextAlignment.CENTER,
                "Original stopwatch payloads retain their centered default");
    }

    private static void packDisplayPublishesOnlyItsActualPainterControls() throws Exception {
        var settings = new PackDisplayModule.Settings();
        ModuleBridge bridge = new ModuleBridge() {
            public String id() { return "pack-display"; }
            public String sourceId() { return PackDisplayModule.ID; }
            public Object settings() { return settings; }
            public boolean enabled() { return settings.hud.enabled; }
            public void enabled(boolean value) { settings.hud.enabled = value; }
        };
        var page = page(bridge, bridge.save(), PortableSettings.options(settings), new AtomicInteger());
        List<String> ids = page.options().stream().map(NativeModuleSettings.Option::id).toList();
        for (String key : List.of("hud.textColor", "hud.textAlignment", "hud.staticBackgroundWidth",
                "hud.staticBackgroundHeight", "hud.backgroundWidth", "reverseOrder", "hud.reverseOrder"))
            check(!ids.contains(key), "Pack Display does not publish inactive or nonexistent control " + key);
        check(ids.containsAll(List.of("hud.brackets", "hud.bracketColor", "hud.backgroundHeight", "hud.textShadow",
                        "hud.background", "hud.backgroundColor", "hud.border", "hud.borderColor", "hud.borderThickness",
                        "hud.x", "hud.y", "hud.anchor", "hud.scale", "packOrder", "textColor", "descriptionReplacementColor")),
                "the real Pack Display settings page retains source brackets, minimum height, colors, decoration and placement");
        var pack = new PackDisplayModule.Pack() {
            public String name() { return "Test.zip"; }
            public java.util.Optional<java.awt.image.BufferedImage> image() { return java.util.Optional.empty(); }
            public List<String> wrappedDescription(int width) { return List.of("Description"); }
        };
        var module = new PackDisplayModule(settings, new PackDisplayModule.Services() {
            public PackDisplayModule.Texture registerDynamicTexture(String name, java.awt.image.BufferedImage image) {
                throw new AssertionError("No icon requested");
            }
            public String translation(String key) { return key; }
            public void warning(String message) { }
        }, pack);
        module.refresh(pack, List.of(pack));
        page.update("packIcon", "false");
        page.update("packDescription", "true");
        page.update("titleReplacement", "FULL");
        page.update("descriptionReplacement", "FULL");
        page.update("textColor", "FF123456");
        page.update("descriptionReplacementColor", "FFABCDEF");
        page.update("hud.background", "false");
        page.update("hud.brackets", "true");
        page.update("hud.bracketColor", "FF778899");
        page.update("hud.backgroundHeight", "24");
        page.update("hud.textShadow", "false");
        List<String> text = new ArrayList<>();
        List<Integer> colors = new ArrayList<>(), fills = new ArrayList<>();
        List<Boolean> shadows = new ArrayList<>();
        var canvas = (PackDisplayModule.Canvas) Proxy.newProxyInstance(PackDisplayModule.Canvas.class.getClassLoader(),
                new Class<?>[]{PackDisplayModule.Canvas.class}, (proxy, method, args) -> {
                    if (method.getName().equals("legacyText")) {
                        text.add((String) args[0]); colors.add((Integer) args[3]); shadows.add((Boolean) args[4]);
                        return (Float) args[1] + ((String) args[0]).length() * 6f;
                    }
                    if (method.getName().equals("fill")) fills.add((Integer) args[4]);
                    if (method.getName().equals("textWidth")) return ((String) args[0]).length() * 6f;
                    if (method.getReturnType() == float.class) return method.getName().equals("fontHeight") ? 9f : 0f;
                    return null;
                });
        var layout = module.renderAt(canvas, 0, 0);
        check(text.equals(List.of("[", "Test", "]", "Description"))
                        && colors.equals(List.of(0xff778899, 0xff123456, 0xff778899, 0xffabcdef))
                        && shadows.stream().noneMatch(Boolean::booleanValue),
                "published bracket and replacement colors reach distinct real PackPainter text segments with shadow disabled");
        check(layout.height() == 28, "published backgroundHeight sets minimum content height even without a background");
        settings.hud.textColor = 0xff000001;
        settings.hud.textAlignment = dev.lunarmodules.core.TextAlignment.RIGHT;
        settings.hud.staticBackgroundWidth = !settings.hud.staticBackgroundWidth;
        settings.hud.staticBackgroundHeight = !settings.hud.staticBackgroundHeight;
        settings.hud.backgroundWidth = 999;
        text.clear(); colors.clear();
        check(module.renderAt(canvas, 0, 0).equals(layout) && colors.contains(0xff123456) && !colors.contains(0xff000001),
                "contrasting edits of all filtered HUD fields leave real layout and title color unchanged");
        page.update("hud.brackets", "false");
        page.update("hud.backgroundHeight", "40");
        text.clear();
        check(module.renderAt(canvas, 0, 0).height() == 44 && text.equals(List.of("Test", "Description")),
                "source bracket toggle and minimum-height edits both change the actual painter output");
        page.update("hud.background", "true");
        page.update("hud.border", "true");
        page.update("hud.borderColor", "FF445566");
        module.renderAt(canvas, 0, 0);
        check(fills.equals(List.of(0xff445566, 0xff445566, 0xff445566, 0xff445566)),
                "retained Pack Display border controls reach all four real border strips");
    }

    private static void typedCoordinatesRangesKeepTheRendererValid() throws Exception {
        CoordinatesBridge bridge = new CoordinatesBridge();
        AtomicInteger saves = new AtomicInteger();
        var page = page(bridge, bridge.save(), PortableSettings.options(bridge.settings()), saves);
        var thickness = page.options().stream().filter(option -> option.id().equals("borderThickness")).findFirst().orElseThrow();
        check(thickness.kind() == NativeModuleSettings.Kind.NUMBER && thickness.min() == .5 && thickness.max() == 3,
                "continuous typed thickness publishes its proven bounds without pretending to be an unbounded number");
        page.update("border", "true");
        page.update("borderThickness", "0");
        page.update("children.X.border", "true");
        page.update("children.X.borderThickness", "99");
        page.update("placement.scale", "0");
        page.update("children.X.placement.scale", "99");
        page.update("placement.x", "-320.5");
        var settings = bridge.owner.settings;
        var child = settings.children.get(Coordinates.Child.X);
        check(settings.borderThickness == .5f && child.borderThickness == 3
                        && settings.placement.scale == .25f && child.placement.scale == 5,
                "typed edits clamp root and child thickness and placement scale before touching the owner");
        check(settings.placement.x == -320.5f && page.options().stream().anyMatch(option ->
                        option.id().equals("placement.x") && option.min() == 0 && option.max() == 0),
                "unbounded placement offsets keep their signed values instead of treating zero metadata as a range");
        int saved = saves.get();
        rejects(() -> page.update("borderThickness", "NaN"), "non-finite typed thickness is rejected before owner mutation");
        rejects(() -> page.update("children.X.placement.scale", "1E9999"), "non-finite typed scale is rejected before owner mutation");
        check(settings.borderThickness == .5f && child.placement.scale == 5 && saves.get() == saved,
                "invalid typed values cannot persist or poison the next frame");
        var game = new Coordinates.GameProvider() {
            public Coordinates.Player player() { return new Coordinates.Player(10, 64, 64, 20, 0); }
            public Coordinates.Biome biome() { return new Coordinates.Biome("Plains", -1); }
            public String translateBiomeLabel() { return "Biome"; }
        };
        var canvas = (dev.lunarmodules.api.HudCanvas) Proxy.newProxyInstance(
                dev.lunarmodules.api.HudCanvas.class.getClassLoader(), new Class<?>[]{dev.lunarmodules.api.HudCanvas.class},
                (proxy, method, args) -> {
                    if (method.getReturnType() == float.class) return method.getName().equals("fontHeight") ? 9f : 0f;
                    return null;
                });
        check(bridge.owner.render(canvas, game, new Coordinates.Frame(800, 600, true, false)).size() == 1,
                "the real combined Coordinates painter accepts thickness after entering zero");
        page.update("moveChildrenIndividually", "true");
        check(bridge.owner.render(canvas, game, new Coordinates.Frame(800, 600, true, false)).size() == 6,
                "the real child Coordinates painters accept clamped thickness and placement scale");
        CoordinatesBridge reloaded = new CoordinatesBridge();
        reloaded.load(bridge.save());
        check(reloaded.owner.settings.borderThickness == .5f
                        && reloaded.owner.settings.children.get(Coordinates.Child.X).borderThickness == 3
                        && reloaded.owner.settings.placement.scale == .25f,
                "only renderer-valid thickness and placement values survive owner-codec reload");
    }

    private static void commonHudThicknessUsesItsLivePainterOwner() throws Exception {
        FpsBridge bridge = new FpsBridge();
        AtomicInteger saves = new AtomicInteger();
        var page = page(bridge, bridge.save(), PortableSettings.options(bridge.settings()), saves);
        var thickness = page.options().stream().filter(option -> option.id().equals("hud.borderThickness")).findFirst().orElseThrow();
        check(thickness.kind() == NativeModuleSettings.Kind.NUMBER && thickness.min() == .5 && thickness.max() == 3,
                "common HudSettings fields publish the same continuous bounds as specialized Coordinates fields");
        page.update("hud.border", "true");
        page.update("hud.borderThickness", "0");
        var hud = bridge.owner.settings().hud;
        check(hud.borderThickness == .5f, "zero thickness cannot reach a common HudSettings owner");
        List<Float> paintedHeights = new ArrayList<>();
        var canvas = (dev.lunarmodules.api.HudCanvas) Proxy.newProxyInstance(
                dev.lunarmodules.api.HudCanvas.class.getClassLoader(), new Class<?>[]{dev.lunarmodules.api.HudCanvas.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("fill")) paintedHeights.add((Float) args[3]);
                    if (method.getReturnType() == float.class) return method.getName().equals("fontHeight") ? 9f : 0f;
                    return null;
                });
        check(bridge.owner.render(canvas, new FpsModule.Inputs(60), 800, 600) != null
                        && paintedHeights.size() == 4 && paintedHeights.getFirst() == 1f,
                "the real FPS painter receives the clamped nested thickness and draws four valid border strips");
        page.update("hud.borderThickness", "1.375");
        FpsBridge reloaded = new FpsBridge();
        reloaded.load(bridge.save());
        check(reloaded.owner.settings().hud.borderThickness == 1.375f,
                "common HUD thickness retains continuous precision through its owner codec");
        int saved = saves.get();
        rejects(() -> page.update("hud.borderThickness", "Infinity"), "non-finite common HUD thickness is rejected");
        check(hud.borderThickness == 1.375f && saves.get() == saved,
                "rejected nested input preserves the live owner and never reaches storage");
    }

    private static void realOutlinePropertiesAndLiveColorPatches() throws Exception {
        OutlineBridge bridge = new OutlineBridge();
        JsonObject defaults = bridge.save();
        AtomicInteger saves = new AtomicInteger();
        NativeModuleSettings.Page page = page(bridge, defaults, List.of(), saves);
        page.options();
        bridge.settings(); // Seed the same cached scalar editor used by VisualModules.
        bridge.owner.blockOutlineColor.argb = 0xFF228833;
        page.update("blockOutlineColor", "{\"opacity\":0.5}");
        check(bridge.owner.blockOutlineColor.argb == 0x80228833,
                "a color patch uses the live owner's RGB even before the next page tick");
        check(saves.get() == 1 && bridge.editor == null,
                "persistence cannot replay the stale scalar editor over a codec edit");
        page.update("blockOutlineWidth", "3.375");
        page.update("blockOutlineMode", "RAINBOW");
        page.update("blockOutlineColor%2EchromaSpeed", "120");
        page.update("blockOutlineColor%2EchromaType", "SHIFT");
        check(bridge.owner.blockOutlineWidth() == 3.375f && bridge.owner.blockOutlineColor.chroma
                        && bridge.owner.blockOutlineColor.chromaSpeed() == 100,
                "width and flat chroma properties reach their source setters and mode callbacks");
        page.update("blockOutlineMode", "STATIC");
        check(bridge.owner.blockOutlineColor.chroma,
                "leaving rainbow preserves chroma according to the source mode callback");
        OutlineBridge reloaded = new OutlineBridge();
        reloaded.load(bridge.save());
        check(reloaded.owner.blockOutlineColor.argb == 0x80228833
                        && reloaded.owner.blockOutlineWidth() == 3.375f
                        && reloaded.owner.blockOutlineColor.chroma
                        && reloaded.owner.blockOutlineColor.chromaType == dev.lunarmodules.core.ChromaColor.Type.SHIFT,
                "the real Properties codec reloads packed alpha, fractional width, chroma and its type");
        bridge.enabled(true);
        page.resetAll();
        check(bridge.owner.enabled && bridge.owner.blockOutlineWidth() == 2
                        && bridge.owner.blockOutlineColor.argb == 0x66000000 && !bridge.owner.blockOutlineColor.chroma,
                "owner reset restores the complete source color and width while keeping module enablement");
    }

    private static void wailaControlsReachThePainter() throws Exception {
        WailaBridge bridge = new WailaBridge();
        JsonObject defaults = bridge.save();
        var page = page(bridge, defaults, PortableSettings.options(bridge.settings()), new AtomicInteger());
        check(page.options().stream().noneMatch(option -> option.id().startsWith("hud.")
                        && !List.of("hud.enabled", "hud.x", "hud.y", "hud.scale", "hud.anchor").contains(option.id())),
                "Waila publishes only active mover controls beside its real style owner");
        page.update("options.background", "false");
        page.update("options.textShadow", "false");
        page.update("options.border", "true");
        page.update("options.borderThickness", "1.75");
        List<Float> paintedHeights = new ArrayList<>();
        List<Boolean> shadows = new ArrayList<>();
        Waila.Canvas canvas = (Waila.Canvas) Proxy.newProxyInstance(Waila.Canvas.class.getClassLoader(),
                new Class<?>[]{Waila.Canvas.class}, (proxy, method, args) -> {
                    if (method.getName().equals("gradient")) paintedHeights.add((Float) args[3]);
                    if (method.getName().equals("vanilla")) shadows.add((Boolean) args[4]);
                    if (method.getReturnType() == float.class) return 0f;
                    if (method.getReturnType() == boolean.class) return false;
                    return null;
                });
        bridge.owner.publish(bridge.owner.new Layout(bridge.owner.new Row(bridge.owner.new Text("WAILA"))));
        bridge.owner.paint(canvas, 0, 0, 28, null);
        check(paintedHeights.size() == 4 && paintedHeights.getFirst() == 3.5f,
                "the source Waila painter reads the exposed border toggle and fractional thickness");
        check(shadows.equals(List.of(false)), "the source Waila painter reads the exposed text-shadow setting");
        WailaBridge reloaded = new WailaBridge();
        reloaded.load(bridge.save());
        check(!reloaded.owner.settings.background && !reloaded.owner.settings.textShadow
                        && reloaded.owner.settings.border && reloaded.owner.settings.borderThickness == 1.75f,
                "active Waila style controls survive bridge save/load");
    }

    private static void supplementalRadioColorsUseTheirPublishedCodec() throws Exception {
        FakeBridge bridge = new FakeBridge("radio", "RADIO", json("{\"settings\":{\"showCoverArt\":true},"
                + "\"hud\":{\"borderThickness\":0.5,\"textShadow\":true},\"colors\":{\"songNameTextColor\":-1},"
                + "\"stations\":[{\"name\":\"Saved station\",\"source\":\"user.wav\"}]}"));
        var page = page(bridge, bridge.save(), new AtomicInteger());
        check(page.options().stream().anyMatch(option -> option.id().equals("colors.songNameTextColor")
                        && option.kind() == NativeModuleSettings.Kind.COLOR)
                        && page.options().stream().noneMatch(option -> option.id().equals("hud.textShadow")
                        || option.id().startsWith("stations.")),
                "radio publishes its dedicated color codec without unrelated runtime or collection fields");
        page.update("colors.songNameTextColor", "80123456");
        page.update("hud.borderThickness", "1.75");
        check(bridge.save().getAsJsonObject("colors").get("songNameTextColor").getAsInt() == 0x80123456
                        && bridge.save().getAsJsonObject("hud").get("borderThickness").getAsFloat() == 1.75f
                        && bridge.save().getAsJsonArray("stations").size() == 1
                        && bridge.save().getAsJsonObject("settings").get("showCoverArt").getAsBoolean(),
                "supplemental edits retain the existing radio settings and saved station collection");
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
                (java.util.function.Consumer<ModuleBridge>) owner -> { owner.changed(); saves.incrementAndGet(); }, "", "Test");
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

    /** Uses the real flat Properties owner and the production bridge's scalar-editor invalidation contract. */
    private static final class OutlineBridge implements ModuleBridge {
        private final BlockOutlineSettings owner = new BlockOutlineSettings();
        private CodecSettings editor;
        public String id() { return "block-outline"; }
        public String sourceId() { return "BLOCK_OUTLINE"; }
        public Object settings() { if (editor == null) editor = new CodecSettings(save()); return editor.settings(); }
        public boolean enabled() { return owner.enabled; }
        public void enabled(boolean enabled) { owner.enabled = enabled; editor = null; }
        public JsonObject save() {
            JsonObject values = new JsonObject();
            Properties properties = owner.save();
            properties.stringPropertyNames().stream().sorted().forEach(key -> values.addProperty(key, properties.getProperty(key)));
            return values;
        }
        public void load(JsonObject values) {
            Properties properties = new Properties();
            values.entrySet().forEach(entry -> properties.setProperty(entry.getKey(), entry.getValue().getAsString()));
            owner.load(properties); editor = null;
        }
        public void changed() { if (editor != null) load(editor.values()); }
    }

    private static final class WailaBridge implements ModuleBridge {
        private final Waila owner = new Waila(new Waila.Metrics() {
            public float width(String text) { return text.length() * 6; }
            public float width(Waila.Component text) { return width(text.plainText()); }
            public int height() { return 9; }
        }, new Waila.Translations() {
            public String text(String group, String key, Object... args) { return key; }
            public Waila.Component baby(Waila.Component name, String key, String fallback) { return name; }
        });
        public String id() { return "waila"; }
        public String sourceId() { return Waila.ID; }
        public Object settings() { return Map.of("options", owner.settings, "hud", owner.hud); }
        public boolean enabled() { return owner.hud.enabled; }
        public void enabled(boolean enabled) { owner.hud.enabled = enabled; }
    }

    private static final class CoordinatesBridge implements ModuleBridge {
        private final Coordinates owner = new Coordinates();
        public String id() { return "coordinates"; }
        public String sourceId() { return Coordinates.ID; }
        public Object settings() { return owner.settings; }
        public boolean enabled() { return owner.settings.enabled; }
        public void enabled(boolean enabled) { owner.settings.enabled = enabled; }
    }

    private static final class FpsBridge implements ModuleBridge {
        private final FpsModule owner = new FpsModule((module, key, value) -> value + " FPS");
        public String id() { return "fps"; }
        public String sourceId() { return FpsModule.ID; }
        public Object settings() { return owner.settings(); }
        public boolean enabled() { return owner.settings().hud.enabled; }
        public void enabled(boolean enabled) { owner.settings().hud.enabled = enabled; }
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

    private static void rejects(Runnable action, String message) {
        try { action.run(); } catch (RuntimeException expected) { assertions++; return; }
        throw new AssertionError(message);
    }
}
