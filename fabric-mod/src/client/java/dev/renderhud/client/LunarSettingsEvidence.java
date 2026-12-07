package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.client.mixin.TextFieldWidgetSettingsAccessor;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.menu.ModBrowserLayout;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettings.Kind;
import dev.renderhud.menu.NativeModuleSettings.Option;
import dev.renderhud.menu.NativeModuleSettings.Page;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

/** Dedicated, opt-in title-screen QA. All input is synthetic; PNGs come from the real framebuffer. */
public final class LunarSettingsEvidence {
    public static final String PROPERTY = "renderhud.lunarSettingsEvidence";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<String> CAPTURE_IDS = List.of("fps", "coordinates", "inventory-mod", "slot-binding",
            "inventory-hud", "inventory-search", "pack-organizer", "3d-skins", "one-seven-visuals",
            "chat", "radio", "minimap", "hitbox");
    private static boolean installed;
    private static LunarSettingsEvidence running;

    private final MinecraftClient client;
    private final Path output;
    private final long started = System.nanoTime();
    private final JsonArray assertions = new JsonArray(), pages = new JsonArray(), screenshots = new JsonArray();
    private final JsonArray interactions = new JsonArray(), failures = new JsonArray(), scenes = new JsonArray();
    private final List<String> ids = new ArrayList<>();
    private final Map<String, Page> catalog = new LinkedHashMap<>();
    private final List<Scenario> scenarios = new ArrayList<>();
    private final Set<Restorable> outstanding = new LinkedHashSet<>();
    private String artifactSha256 = "unavailable", location = "waiting-for-title";
    private boolean prepared, finishing, stopped, sceneEntered, pauseBefore;
    private int phase, pageIndex, sceneIndex, readyTicks, bridgeCount, nativeCount;
    private long sceneStarted, finishStarted;
    private LunarModsScreen screen;
    private Scenario active;
    private CompletableFuture<String> screenshotPending;
    private String screenshotName;
    private BridgeState nestedState;
    private JsonObject nestedCodec;

    private LunarSettingsEvidence(MinecraftClient client) {
        this.client = client;
        output = Path.of(System.getProperty(PROPERTY + ".output", client.runDirectory.toPath()
                .resolve("lunar-settings-evidence/" + Instant.now().toString().replace(':', '-') + "-"
                        + UUID.randomUUID().toString().substring(0, 8)).toString())).toAbsolutePath().normalize();
    }

    /** Idempotent; does not register a listener or access game state unless explicitly enabled. */
    public static synchronized void install() {
        if (installed || !Boolean.getBoolean(PROPERTY)) return;
        installed = true;
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (running == null) running = new LunarSettingsEvidence(client);
            running.tick();
        });
    }

    private void tick() {
        if (stopped) return;
        try {
            if (finishing) { finishWhenSaved(); return; }
            if (!prepared) prepare();
            if (System.nanoTime() - started > 120_000_000_000L) {
                fail("timeout", new IllegalStateException("120 second deadline at " + location));
                beginFinish(); return;
            }
            switch (phase) {
                case 0 -> {
                    if (!titleReady()) return;
                    require("title-with-resources", client.world == null && client.player == null,
                            "Started from " + client.currentScreen.getClass().getName() + "; no world fixture");
                    screen = new LunarModsScreen(client.currentScreen, () -> { });
                    client.setScreen(screen);
                    var registry = PortableModuleRegistry.instance().entries();
                    bridgeCount = registry.size();
                    nativeCount = DeobfuscatedSettingsCatalog.nativeIds().size();
                    Set<String> all = new LinkedHashSet<>();
                    registry.forEach(bridge -> all.add(bridge.id()));
                    DeobfuscatedSettingsCatalog.nativeIds().stream().sorted().forEach(all::add);
                    ids.addAll(all);
                    require("catalog-nonempty", !registry.isEmpty(), "Actual portable registry entries=" + bridgeCount);
                    for (String id : List.of("inventory-mod", "slot-locking", "slot-binding", "inventory-hud",
                            "inventory-search", "pack-organizer"))
                        require("native-registered:" + id, all.contains(id), "Expected Inventory/Pack route is registered");
                    phase = 1;
                }
                case 1 -> {
                    // One page per tick keeps large recovered option graphs from blocking rendering.
                    if (pageIndex < ids.size()) inspect(ids.get(pageIndex++));
                    else { plan(); phase = 2; writeResult(false); }
                }
                case 2 -> advanceScene();
                default -> throw new IllegalStateException("Unexpected phase " + phase);
            }
        } catch (Throwable failure) {
            fail(location, failure);
            beginFinish();
        }
    }

    private void prepare() throws Exception {
        pauseBefore = client.options.pauseOnLostFocus;
        if (Files.exists(output.resolve("result.json")))
            throw new IllegalStateException("Refusing to replace an earlier evidence result: " + output);
        Files.createDirectories(output);
        prepared = true;
        var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
        artifactSha256 = origins.size() == 1 && Files.isRegularFile(origins.getFirst())
                ? sha256(origins.getFirst()) : "development-directory";
        String expected = System.getProperty(PROPERTY + ".artifactSha256");
        require("artifact-origin", expected == null || expected.equals(artifactSha256),
                "Loaded renderhud origin SHA-256=" + artifactSha256);
        require("exclusive-runner", !Boolean.getBoolean("renderhud.gameSmoke")
                        && !Boolean.getBoolean("renderhud.moduleEvidence")
                        && !Boolean.getBoolean("renderhud.inventoryPackEvidence"),
                "Other evidence runners must be disabled because they also control screens and shutdown");
        client.options.pauseOnLostFocus = false;
        writeResult(false);
        System.out.println("LUNAR_SETTINGS_EVIDENCE_START " + output);
    }

    private boolean titleReady() {
        if (client.getOverlay() != null || client.currentScreen == null || client.textRenderer == null) return false;
        Screen current = client.currentScreen;
        boolean title = current instanceof TitleScreen || current instanceof LunarMenuScreen
                || current.getClass().getSimpleName().equals("LunarTitleScreen");
        return title && current.width > 0 && current.height > 0
                && client.getResourceManager().getResource(Identifier.of("renderhud",
                "lunar-ui/fonts/roboto-light.ttf")).isPresent();
    }

    private void inspect(String id) {
        location = "catalog:" + id;
        JsonObject receipt = new JsonObject(); receipt.addProperty("id", id);
        int before = assertions.size();
        try {
            Page page = RecoveredModuleSettingsPages.create(id);
            require(id + ":factory", page != null, "Factory returns a page for every registered id");
            catalog.put(id, page);
            page.tick();
            require(id + ":identity", id.equals(page.id()) && page.title() != null && !page.title().isBlank()
                    && page.description() != null, "Usable identity, title and description");
            List<Option> options = page.options();
            Map<String, Option> unique = new LinkedHashMap<>();
            for (Option option : options)
                require(id + ":unique:" + option.id(), !option.id().isBlank()
                        && unique.putIfAbsent(option.id(), option) == null, "Option ids are nonblank and unique");
            Set<String> represented = new HashSet<>(), groups = new HashSet<>();
            int[] counts = new int[3];
            inspectNodes(page, page.nodes(), unique, represented, groups, counts, 0);
            for (Option option : options) {
                require(id + ":node:" + option.id(), represented.contains(option.id()),
                        "Declared option is present in node tree, including hidden branches");
                Object value = page.value(option.id()), defaults = page.defaultValue(option.id());
                boolean available = page.enabled(option.id()), resettable = page.canReset(option.id());
                require(id + ":value-default:" + option.id(), finite(value) && finite(defaults),
                        "Live/default access succeeds; kind=" + option.kind() + ", available=" + available
                                + ", resettable=" + resettable + ", nullableDefault=" + (defaults == null));
            }
            var normal = detachedLayout(page, "", null, 0, Set.of());
            var expanded = detachedLayout(page, "", null, Double.MAX_VALUE, groups);
            require(id + ":layout", normal.scroll() == 0 && Double.isFinite(expanded.maxScroll())
                    && expanded.scroll() >= 0 && expanded.scroll() <= expanded.maxScroll(),
                    "Normal and fully expanded layouts construct and clamp scrolling");
            if (!options.isEmpty()) detachedLayout(page, options.getLast().id(), null, 0, Set.of());
            receipt.addProperty("passed", true); receipt.addProperty("options", options.size());
            receipt.addProperty("nodes", counts[0]); receipt.addProperty("hiddenNodes", counts[1]);
            receipt.addProperty("actions", counts[2]); receipt.addProperty("groups", groups.size());
            receipt.addProperty("visibleRows", normal.rows().size());
        } catch (Throwable failure) {
            receipt.addProperty("passed", false); receipt.addProperty("failure", failure.toString());
            fail(location, failure);
        }
        receipt.addProperty("assertions", assertions.size() - before); pages.add(receipt);
    }

    private void inspectNodes(Page page, List<NativeModuleSettings.Node> nodes, Map<String, Option> options,
                              Set<String> represented, Set<String> groups, int[] counts, int depth) {
        require(page.id() + ":tree-depth:" + depth, depth < 64, "Settings tree is finite");
        for (var node : nodes) {
            counts[0]++;
            if (!node.visible(page)) counts[1]++;
            if (node instanceof NativeModuleSettings.Item item) {
                require(page.id() + ":tree-item:" + node.id(), options.containsKey(node.id())
                        && options.get(node.id()).equals(item.option()), "Tree item refers to a declared option");
                represented.add(node.id());
            } else if (node instanceof NativeModuleSettings.Action) {
                counts[2]++; represented.add(node.id());
                Page child = page.childPage(node.id());
                if (child != null) {
                    child.tick();
                    Map<String, Option> childOptions = new LinkedHashMap<>();
                    for (Option option : child.options())
                        require(child.id() + ":unique:" + option.id(), !option.id().isBlank()
                                && childOptions.putIfAbsent(option.id(), option) == null, "Child option ids are nonblank and unique");
                    Set<String> childRepresented = new HashSet<>();
                    inspectNodes(child, child.nodes(), childOptions, childRepresented, groups, counts, depth + 1);
                    for (Option option : childOptions.values()) {
                        require(child.id() + ":node:" + option.id(), childRepresented.contains(option.id()),
                                "Declared child option is present in its own node tree");
                        require(child.id() + ":value-default:" + option.id(), finite(child.value(option.id()))
                                && finite(child.defaultValue(option.id())), "Child live/default access succeeds");
                    }
                    represented.addAll(childRepresented);
                }
            } else if (node instanceof NativeModuleSettings.Group group) {
                groups.add(group.id());
                inspectNodes(page, group.children(), options, represented, groups, counts, depth + 1);
            }
        }
    }

    private NativeModuleSettingsLayout detachedLayout(Page page, String query, String color,
                                                       double scroll, Set<String> expanded) {
        return new NativeModuleSettingsLayout(ModBrowserLayout.fit(screen.width, screen.height,
                2.0 / client.getWindow().getScaleFactor()), page, query, color, scroll, expanded,
                text -> client.textRenderer.getWidth(text));
    }

    private void plan() {
        scenarios.add(new Scenario("synthetic-fps-controls", () -> open("fps"), this::fpsControls, () -> { }, null));
        scenarios.add(new Scenario("synthetic-text-input", () -> open("chat"), this::textInput, () -> { }, null));
        scenarios.add(new Scenario("synthetic-codec-number", () -> open("3d-skins"), this::codecNumber, () -> { }, null));
        scenarios.add(new Scenario("synthetic-inventory-bindings", () -> open("slot-binding"), this::inventoryBindings, () -> { }, null));
        scenarios.add(new Scenario("synthetic-fog-color", () -> open("fog"), () -> codecColor("fog", false), () -> { }, null));
        scenarios.add(new Scenario("synthetic-weather-color", () -> open("weather-changer"),
                () -> codecColor("weather-changer", false), () -> { }, null));
        scenarios.add(new Scenario("synthetic-properties-color", () -> open(propertiesColorModule()),
                () -> codecColor(propertiesColorModule(), true), () -> { }, null));
        scenarios.add(new Scenario("synthetic-browser-state", () -> { }, this::browserState, () -> { }, null));
        for (String id : CAPTURE_IDS) scenarios.add(new Scenario("page-" + id, () -> open(id), () -> {
            require(id + ":rendered-page", client.currentScreen == screen && layout() != null,
                    "Real Lunar screen remained active for at least four ticks before framebuffer capture");
        }, () -> { }, id + ".png"));
        scenarios.add(new Scenario("nested-item-tracker-editor", this::openTrackerEditor, this::verifyTrackerEditor,
                this::closeTrackerEditor, "item-tracker-editor.png"));
    }

    private void advanceScene() throws Exception {
        if (sceneIndex == scenarios.size()) { beginFinish(); return; }
        active = scenarios.get(sceneIndex); location = active.id();
        if (!sceneEntered) {
            sceneEntered = true; readyTicks = 0; sceneStarted = System.nanoTime();
            try { active.enter().run(); }
            catch (Throwable failure) { completeScene(failure); }
            return;
        }
        if (screenshotPending != null) {
            if (!screenshotPending.isDone()) return;
            try { collectScreenshot(); completeScene(null); }
            catch (Throwable failure) { completeScene(failure); }
            return;
        }
        if (client.getOverlay() != null || ++readyTicks < 4 || System.nanoTime() - sceneStarted < 350_000_000L) return;
        try {
            active.verify().run();
            if (active.filename() != null) capture(active.filename());
            else completeScene(null);
        } catch (Throwable failure) { completeScene(failure); }
    }

    private void completeScene(Throwable failure) throws Exception {
        try { active.after().run(); }
        catch (Throwable cleanup) { if (failure == null) failure = cleanup; else failure.addSuppressed(cleanup); }
        JsonObject receipt = new JsonObject(); receipt.addProperty("id", active.id());
        receipt.addProperty("passed", failure == null);
        receipt.addProperty("inputProvenance", active.id().startsWith("synthetic-") || active.id().startsWith("nested-")
                ? "programmatic synthetic screen mouse/key/character events" : "programmatic page navigation");
        if (active.filename() != null) receipt.addProperty("file", "screenshots/" + active.filename());
        if (failure != null) { receipt.addProperty("failure", failure.toString()); fail(active.id(), failure); }
        scenes.add(receipt); sceneIndex++; sceneEntered = false; active = null;
        writeResult(false);
    }

    private void fpsControls() throws Exception {
        Page page = page("fps");
        try (var saved = new BridgeState("fps")) {
            Option toggle = option(page, Kind.TOGGLE, candidate -> candidate.id().equals("reverseOrder"));
            boolean before = Boolean.TRUE.equals(page.value(toggle.id()));
            reveal(toggle.id()); click(row(toggle.id()).control());
            require("toggle-click", Boolean.TRUE.equals(page.value(toggle.id())) != before, toggle.id());
            interaction(page, toggle, "mouseClicked/mouseReleased", "Boolean toggled through real screen handler");
            Option choice = option(page, Kind.CHOICE, candidate -> candidate.id().endsWith("textAlignment"));
            String original = encoded(page.value(choice.id()));
            reveal(choice.id()); click(row(choice.id()).choiceNext());
            require("choice-click", !original.equals(encoded(page.value(choice.id()))), choice.id());
            interaction(page, choice, "mouseClicked/mouseReleased", "Choice advanced through real screen handler");
            Option number = page.options().stream().filter(candidate -> candidate.id().endsWith("backgroundWidth")
                    && (candidate.kind() == Kind.NUMBER || candidate.kind() == Kind.SLIDER)).findFirst().orElseThrow();
            edit(number, "60");
            require("number-typed", number(page, number.id()) == 60, number.id());
            edit(number, "not-a-number");
            require("invalid-number-preserves-value", number(page, number.id()) == 60, number.id());
            screen.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0);
            interaction(page, number, "charTyped + Enter", "Valid NUMBER commits; invalid text leaves value unchanged");
            persistenceRoundtrip(page, saved);
            Option color = option(page, Kind.COLOR, candidate -> candidate.id().endsWith("textColor"));
            exerciseColor(page, color);
            nestedSearch(page("inventory-mod"));
            page.tick();
        }
        open("fps");
    }

    private void textInput() throws Exception {
        Page page = page("chat");
        try (var ignored = new BridgeState("chat")) {
            page.update("hoverImagePreview", "true");
            Option text = option(page, Kind.TEXT, candidate -> candidate.id().equals("customWhitelistedDomains"));
            String input = "qa-" + "a".repeat(320) + ".invalid";
            edit(text, input);
            require("text-over-32-characters", input.equals(page.value(text.id())),
                    "Long text reaches the owner without the old 32-character numeric limit");
            require("text-max-forwarded", maxLength(field("valueField", TextFieldWidget.class)) == 32,
                    "After commit the reusable editor restores its idle limit");
            interaction(page, text, "charTyped + Enter", "Long synthetic text; exact content restored in finally");
        }
    }

    private void codecNumber() throws Exception {
        Page page = page("3d-skins");
        try (var saved = new BridgeState("3d-skins")) {
            Option value = page.options().stream().filter(candidate -> candidate.id().equals("renderDistanceLod")
                    && (candidate.kind() == Kind.NUMBER || candidate.kind() == Kind.SLIDER)).findFirst().orElseThrow();
            edit(value, "23");
            require("codec-private-number", number(page, value.id()) == 23,
                    "Properties-backed private renderDistanceLod accepts typed input");
            persistenceRoundtrip(page, saved);
            interaction(page, value, "charTyped + Enter + bridge.load", "Private codec NUMBER persists and reloads");
        }
    }

    private void inventoryBindings() throws Exception {
        InventoryPackRuntime runtime = InventoryPackRuntime.instance();
        try (var saved = new InventoryState(runtime)) {
            Page parent = page("inventory-mod"); open("inventory-mod");
            Option child = option(parent, Kind.TOGGLE, candidate -> candidate.id().equals("SLOT_BINDING.enabled"));
            boolean before = Boolean.TRUE.equals(parent.value(child.id()));
            reveal(child.id()); click(row(child.id()).control());
            require("inventory-parent-child-switch", Boolean.TRUE.equals(parent.value(child.id())) != before,
                    "Parent page exposes the real SLOT_BINDING raw switch");
            open("slot-binding"); Page page = page("slot-binding");
            require("inventory-child-shared-state", Boolean.TRUE.equals(page.value("enabled")) != before,
                    "Child page reads the switch changed on the parent page");
            Option key = option(page, Kind.KEYBIND, candidate -> page.enabled(candidate.id()));
            reveal(key.id()); click(row(key.id()).control());
            require("inventory-key-capture", screen.keyPressed(GLFW.GLFW_KEY_F8, 0, 0), "Synthetic F8 handled by owning page");
            require("inventory-key-value", String.valueOf(page.value(key.id())).contains("F8"), key.id());
            // Discharge the synthetic captured-character event before another text search in this same tick.
            screen.charTyped('\0', 0);
            click(row(key.id()).control());
            Rect point = layout().transform().toViewport(row(key.id()).control());
            screen.mouseClicked(point.x() + point.width() / 2, point.y() + point.height() / 2, 4);
            String mouse = String.valueOf(page.value(key.id()));
            require("inventory-mouse-binding", !mouse.equals("?") && !mouse.contains("F8"),
                    "Synthetic mouse button 4 replaced F8: " + mouse);
            interaction(page, key, "mouseClicked + keyPressed(F8) + mouseClicked(button=4)",
                    "Keyboard and extra mouse binding capture; inventory profile restored in finally");
            runtime.flush();
            require("inventory-persistence", Files.isRegularFile(runtime.configurationPath()),
                    "Representative keybind changes reached the dedicated runtime config file");
        }
        open("slot-binding");
    }

    private String propertiesColorModule() {
        for (String id : List.of("damage-tint", "block-outline", "hit-color", "glint-colorizer", "fog")) {
            Page page = catalog.get(id);
            if (page != null) {
                page.tick();
                if (page.options().stream().anyMatch(option -> option.kind() == Kind.COLOR && option.id().contains("%2E"))) return id;
            }
        }
        throw new IllegalStateException("No registered escaped Properties COLOR option");
    }

    private void codecColor(String id, boolean properties) throws Exception {
        Page page = page(id);
        try (var saved = new BridgeState(id)) {
            if (id.equals("fog")) page.update("renderDistanceFogColorToggle", "true");
            if (id.equals("weather-changer")) page.update("weatherMode", "rain");
            Option color = option(page, Kind.COLOR, candidate -> properties ? candidate.id().contains("%2E")
                    : id.equals("weather-changer") ? candidate.id().equals("rainColor.value") : candidate.id().endsWith(".value"));
            exerciseColor(page, color);
            // Save a nondefault color and compare the actual owner codec after loading the disk payload.
            edit(color, "FF1234AB");
            persistenceRoundtrip(page, saved);
            require(id + ":codec-color-reload", ((Number) page.value(color.id())).intValue() == 0xFF1234AB,
                    "Actual " + (properties ? "escaped Properties" : "nested") + " color " + color.id() + " survives save/load");
        }
    }

    private void exerciseColor(Page page, Option color) throws Exception {
        edit(color, "801234AB");
        require(page.id() + ":hex-argb", ((Number) page.value(color.id())).intValue() == 0x801234AB,
                color.id() + " receives typed AARRGGBB");
        reveal(color.id()); click(row(color.id()).control());
        require(page.id() + ":picker-open", row(color.id()).expanded() != null, "Color swatch opens HSV controls");
        clickFraction(NativeModuleSettingsLayout.saturation(row(color.id())), .75, .25);
        int sv = ((Number) page.value(color.id())).intValue();
        float[] hsv = Color.RGBtoHSB(sv >>> 16 & 255, sv >>> 8 & 255, sv & 255, null);
        require(page.id() + ":sv-input", Math.abs(hsv[1] - .75) < .025 && Math.abs(hsv[2] - .75) < .025,
                "Saturation/value mouse input changes actual RGB components");
        clickFraction(NativeModuleSettingsLayout.hue(row(color.id())), .5, .5);
        int hue = ((Number) page.value(color.id())).intValue();
        hsv = Color.RGBtoHSB(hue >>> 16 & 255, hue >>> 8 & 255, hue & 255, null);
        require(page.id() + ":hue-input", Math.abs(hsv[0] - .5) < .025, "Hue midpoint produces cyan family");
        clickFraction(NativeModuleSettingsLayout.alpha(row(color.id())), .5, .25);
        int alpha = ((Number) page.value(color.id())).intValue() >>> 24;
        require(page.id() + ":alpha-input", Math.abs(alpha - 191) <= 1, "Opacity input writes 75% alpha");
        click(row(color.id()).reset());
        require(page.id() + ":color-reset", same(page.value(color.id()), page.defaultValue(color.id())),
                "Per-option reset restores the owner's constructed color default");
        interaction(page, color, "charTyped(hex) + mouseClicked(HSV/alpha/reset)",
                "Known ARGB, HSV component assertions and owner default reset");
    }

    private void nestedSearch(Page page) throws Exception {
        open(page.id());
        Map<String, List<String>> ancestors = new LinkedHashMap<>();
        collectAncestors(page.nodes(), List.of(), ancestors);
        String target = page.options().stream().filter(option -> !ancestors.getOrDefault(option.id(), List.of()).isEmpty())
                .map(Option::id).filter(id -> ancestors.get(id).stream()
                         .anyMatch(groupId -> layout().groups().stream().anyMatch(group -> group.id().equals(groupId)
                                && group.header().y() >= layout().viewport().y()
                                && group.header().bottom() <= layout().viewport().bottom()))).findFirst().orElseThrow();
        var ancestor = layout().groups().stream().filter(group -> ancestors.get(target).contains(group.id())
                && group.header().y() >= layout().viewport().y()
                && group.header().bottom() <= layout().viewport().bottom()).findFirst().orElseThrow();
        if (!ancestor.expanded()) click(ancestor.header());
        require("nested-expand-shows-option", layout().row(target).isPresent(), target);
        click(ancestor.header());
        require("nested-collapse-hides-option", layout().row(target).isEmpty(), target);
        reveal(target);
        require("nested-search-reveals-option", layout().row(target).isPresent(), target);
        for (String group : ancestors.get(target)) {
            var shown = layout().groups().stream().filter(candidate -> candidate.id().equals(group)).findFirst();
            if (shown.isPresent()) require("nested-search-expands:" + group, shown.get().expanded(), target);
        }
        require("search-missing-query", searchNoMatch(), "Unmatched search shows zero option rows");
        interaction(page, null, "search mouse click + charTyped", "Nested match auto-expands ancestor groups; unmatched query clears rows");
    }

    private boolean searchNoMatch() throws Exception {
        search("zz-no-such-recovered-setting-9f7a"); return layout().rows().isEmpty();
    }

    private void collectAncestors(List<NativeModuleSettings.Node> nodes, List<String> path, Map<String, List<String>> result) {
        for (var node : nodes) {
            if (node instanceof NativeModuleSettings.Group group) {
                var next = new ArrayList<>(path); next.add(group.id()); collectAncestors(group.children(), next, result);
            } else result.put(node.id(), path);
        }
    }

    private void browserState() throws Exception {
        if (layout() != null) click(layout().back());
        screen.keyPressed(GLFW.GLFW_KEY_TAB, 0, 0);
        replaceSearch("a");
        var transform = ModBrowserLayout.fit(screen.width, screen.height, 2.0 / client.getWindow().getScaleFactor());
        Rect viewport = transform.toViewport(ModBrowserLayout.CONTENT);
        screen.mouseScrolled(viewport.x() + viewport.width() / 2, viewport.y() + viewport.height() / 2, 0, -6);
        double before = screen.cardsScroll();
        require("browser-scroll", before > 0, "Filtered native module cards scroll");
        open("chat"); search("");
        require("settings-scrollable", layout().maxScroll() > 0, "Long Chat page has a real scroll range");
        scroll(-6);
        require("settings-scroll", layout().scroll() > 0, "Synthetic wheel scroll moves settings viewport");
        click(layout().back());
        require("browser-back-state", client.currentScreen == screen && layout() == null
                        && "a".equals(field("searchField", TextFieldWidget.class).getText())
                        && Math.abs(screen.cardsScroll() - before) < .001,
                "Back preserves browser identity, query and card scroll");
        screen.keyPressed(GLFW.GLFW_KEY_TAB, 0, 0); replaceSearch("");
        interaction(page("chat"), null, "mouseScrolled + back mouseClicked", "Browser query/scroll survive settings navigation");
    }

    private void openTrackerEditor() throws Exception {
        nestedState = new BridgeState("item-tracker");
        open("item-tracker"); reveal("action:0"); click(row("action:0").control());
        // Compare staged text against the state after the owning action has finished its setup.
        nestedCodec = nestedState.bridge.save().deepCopy();
        require("nested-editor-same-screen", client.currentScreen == screen, "Supplemental action stays in the same Lunar screen");
        require("nested-editor-wrapper", field("moduleSettingsPage", Page.class) instanceof LunarWidgetSettingsPage,
                "Recovered technical editor is represented by LunarWidgetSettingsPage");
    }

    private void verifyTrackerEditor() throws Exception {
        Page nested = field("moduleSettingsPage", Page.class);
        require("nested-editor-fields", nested.options().stream().anyMatch(option -> option.kind() == Kind.TEXT
                        && option.max() == 2048), "Recovered text widget maximum length is retained");
        Option text = option(nested, Kind.TEXT, candidate -> candidate.label().contains("Hidden item"));
        String value = "synthetic-" + "x".repeat(2080);
        edit(text, value);
        require("widget-max-length", String.valueOf(nested.value(text.id())).length() == 2048,
                "Real widget and Lunar input clamp to the recovered 2048-character limit");
        require("widget-staged-edit", nestedCodec.equals(nestedState.bridge.save()),
                "Technical editor text remains staged until its own Save button");
        interaction(nested, text, "charTyped + Enter", "Synthetic staged text at the actual recovered widget maximum; no Apply/Save invoked");
        // Restore widget text before the screenshot while keeping the technical editor open.
        edit(text, ""); search("");
    }

    private void closeTrackerEditor() throws Exception {
        try {
            if (client.currentScreen == screen && field("moduleSettingsPage", Page.class) instanceof LunarWidgetSettingsPage) {
                click(layout().back());
                require("nested-back-restores-parent", field("moduleSettingsPage", Page.class).id().equals("item-tracker")
                                && "action:0".equals(field("searchField", TextFieldWidget.class).getText()),
                        "Back restores the parent recovered page and its search query");
            }
        } finally { if (nestedState != null) { nestedState.close(); nestedState = null; } }
    }

    private void persistenceRoundtrip(Page page, BridgeState saved) throws Exception {
        saved.bridge.changed();
        PortableModuleRegistry.instance().save(saved.bridge);
        JsonObject expected = saved.bridge.save().deepCopy();
        JsonObject document = JsonParser.parseString(Files.readString(saved.file.path, StandardCharsets.UTF_8)).getAsJsonObject();
        require(page.id() + ":disk-envelope", document.get("schemaVersion").getAsInt() == 1
                && saved.bridge.sourceId().equals(document.get("sourceId").getAsString())
                && expected.equals(document.getAsJsonObject("settings")), "Registry persistence writes actual bridge.save payload");
        saved.bridge.load(saved.codec.deepCopy());
        PortableSettings.load(saved.bridge.settings(), saved.fields.deepCopy()); saved.bridge.changed(); page.tick();
        saved.bridge.load(document.getAsJsonObject("settings").deepCopy()); page.tick();
        require(page.id() + ":load-roundtrip", expected.equals(saved.bridge.save()),
                "Loading the disk payload after a different snapshot restores the full codec state");
    }

    private void open(String id) {
        Page page = page(id); page.tick();
        if (client.currentScreen != screen) client.setScreen(screen);
        screen.openModuleSettings(page);
        require("open:" + id, screen.moduleSettingsLayout() != null, "Public page route opens native module settings");
    }

    private Page page(String id) {
        Page page = catalog.get(id);
        if (page == null) throw new IllegalStateException("No successfully created registered page: " + id);
        return page;
    }

    private Option option(Page page, Kind kind, Predicate<Option> predicate) {
        page.tick();
        return page.options().stream().filter(option -> option.kind() == kind && predicate.test(option)).findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing representative " + kind + " on " + page.id()));
    }

    private NativeModuleSettingsLayout layout() { return screen.moduleSettingsLayout(); }
    private NativeModuleSettingsLayout.Row row(String id) { return layout().row(id).orElseThrow(() -> new IllegalStateException("Invisible row " + id)); }

    private void reveal(String id) throws Exception {
        search(id);
        require("search-reveals:" + id, layout().row(id).isPresent(), "Synthetic search locates the actual option/action id");
        var bounds = row(id).bounds();
        if (bounds.y() < layout().viewport().y() || bounds.bottom() > layout().viewport().bottom()) {
            scroll(-Math.ceil((bounds.y() - layout().viewport().y()) / 14));
            require("search-row-in-viewport:" + id, row(id).bounds().y() >= layout().viewport().y()
                    && row(id).bounds().bottom() <= layout().viewport().bottom(), "Searched control is clickable inside scissor viewport");
        }
    }

    private void search(String query) throws Exception { click(layout().search()); replaceSearch(query); }

    private void replaceSearch(String query) throws Exception {
        TextFieldWidget field = field("searchField", TextFieldWidget.class);
        screen.keyPressed(GLFW.GLFW_KEY_END, 0, 0);
        int length = field.getText().length();
        for (int i = 0; i < length; i++) screen.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
        for (char character : query.toCharArray()) screen.charTyped(character, 0);
        require("search-input", query.equals(field.getText()), "Synthetic character events produce the requested query");
    }

    private void edit(Option option, String text) throws Exception {
        reveal(option.id()); click(row(option.id()).value());
        TextFieldWidget field = field("valueField", TextFieldWidget.class);
        require("editor-max:" + option.id(), maxLength(field) == (option.kind() == Kind.TEXT ? (int) option.max() : 1024),
                "Editor uses recovered text maximum or numeric/color editing limit");
        // The normal VALUE click selects the current value; typing replaces that selection.
        for (char character : text.toCharArray()) screen.charTyped(character, 0);
        if (text.isEmpty()) screen.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
        screen.keyPressed(GLFW.GLFW_KEY_ENTER, 0, 0);
    }

    private void click(Rect rect) { clickFraction(rect, .5, .5); }

    private void clickFraction(Rect rect, double fx, double fy) {
        if (rect == null) throw new IllegalStateException("Missing clickable rectangle at " + location);
        Rect point = layout().transform().toViewport(rect);
        double x = point.x() + point.width() * fx, y = point.y() + point.height() * fy;
        screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
    }

    private void scroll(double amount) {
        Rect viewport = layout().transform().toViewport(layout().viewport());
        screen.mouseScrolled(viewport.x() + viewport.width() / 2, viewport.y() + viewport.height() / 2, 0, amount);
    }

    private <T> T field(String name, Class<T> type) throws ReflectiveOperationException {
        Field field = LunarModsScreen.class.getDeclaredField(name); field.setAccessible(true);
        return type.cast(field.get(screen));
    }

    private void capture(String name) {
        screenshotName = name; screenshotPending = new CompletableFuture<>();
        CompletableFuture<String> completion = screenshotPending;
        try {
            ScreenshotRecorder.saveScreenshot(output.toFile(), name, client.getFramebuffer(), message -> completion.complete(message.getString()));
        } catch (RuntimeException | Error failure) {
            screenshotPending = null; screenshotName = null; throw failure;
        }
    }

    private void collectScreenshot() throws Exception {
        String message = screenshotPending.join(), name = screenshotName;
        screenshotPending = null; screenshotName = null;
        Path file = output.resolve("screenshots").resolve(name);
        require("png-saved:" + name, Files.isRegularFile(file) && Files.size(file) > 0,
                "ScreenshotRecorder callback completed: " + message);
        var image = ImageIO.read(file.toFile());
        require("png-framebuffer-size:" + name, image != null && image.getWidth() >= 320 && image.getHeight() >= 200,
                "Saved PNG decodes at real framebuffer dimensions");
        Set<Integer> colors = new HashSet<>();
        for (int y = 0; y < image.getHeight(); y += Math.max(1, image.getHeight() / 35))
            for (int x = 0; x < image.getWidth(); x += Math.max(1, image.getWidth() / 50)) colors.add(image.getRGB(x, y));
        require("png-nonuniform:" + name, colors.size() >= 8, "Framebuffer sample contains " + colors.size() + " distinct colors");
        JsonObject shot = new JsonObject(); shot.addProperty("file", "screenshots/" + name);
        shot.addProperty("sha256", sha256(file)); shot.addProperty("width", image.getWidth()); shot.addProperty("height", image.getHeight());
        shot.addProperty("sampledColors", colors.size()); shot.addProperty("scene", location);
        shot.addProperty("source", "ScreenshotRecorder.saveScreenshot(output, filename, client.getFramebuffer(), callback)");
        shot.addProperty("syntheticNavigation", true); screenshots.add(shot);
    }

    private void require(String id, boolean passed, String detail) {
        JsonObject assertion = new JsonObject(); assertion.addProperty("id", id); assertion.addProperty("passed", passed);
        assertion.addProperty("location", location); assertion.addProperty("detail", detail); assertions.add(assertion);
        if (!passed) throw new AssertionError(id + ": " + detail);
    }

    private void interaction(Page page, Option option, String input, String detail) {
        JsonObject item = new JsonObject(); item.addProperty("module", page.id());
        if (option != null) { item.addProperty("option", option.id()); item.addProperty("kind", option.kind().name()); }
        item.addProperty("synthetic", true); item.addProperty("input", input); item.addProperty("detail", detail); interactions.add(item);
    }

    private void fail(String where, Throwable failure) {
        failure.printStackTrace(); JsonObject item = new JsonObject(); item.addProperty("location", where);
        item.addProperty("failure", failure.toString()); failures.add(item);
    }

    private void beginFinish() {
        if (finishing) return;
        finishing = true; finishStarted = System.nanoTime();
        // Mandatory restoration also runs after unexpected screen/input failures.
        try {
            for (Restorable state : List.copyOf(outstanding)) try { state.close(); }
            catch (Throwable failure) { fail("finally-restore", failure); }
        } finally { if (prepared) client.options.pauseOnLostFocus = pauseBefore; }
        finishWhenSaved();
    }

    private void finishWhenSaved() {
        if (stopped) return;
        if (screenshotPending != null) {
            if (!screenshotPending.isDone()) {
                // Never claim completion or stop while an ordinary asynchronous PNG write is pending.
                // A broken callback gets a bounded shutdown failure receipt after the overall deadline.
                if (System.nanoTime() - finishStarted < 15_000_000_000L) return;
                fail("screenshot-callback-timeout", new IllegalStateException("PNG callback did not complete within shutdown grace period"));
            } else try { collectScreenshot(); } catch (Throwable failure) { fail("final-screenshot", failure); }
        }
        stopped = true;
        try { if (prepared) writeResult(true); }
        catch (Throwable failure) { failure.printStackTrace(); }
        System.out.println("LUNAR_SETTINGS_EVIDENCE_FINISH " + output + " failures=" + failures.size()
                + " assertions=" + assertions.size() + " screenshots=" + screenshots.size());
        client.scheduleStop();
    }

    private void writeResult(boolean done) throws Exception {
        JsonObject result = new JsonObject();
        boolean checks = failures.isEmpty() && outstanding.isEmpty();
        int passedAssertions = 0;
        for (JsonElement assertion : assertions) if (assertion.getAsJsonObject().get("passed").getAsBoolean()) passedAssertions++;
        boolean complete = !ids.isEmpty() && pageIndex == ids.size() && sceneIndex == scenarios.size()
                && screenshots.size() == CAPTURE_IDS.size() + 1;
        result.addProperty("schemaVersion", 1); result.addProperty("finished", done);
        result.addProperty("passed", done && checks && complete && passedAssertions == assertions.size());
        result.addProperty("artifactSha256", artifactSha256); result.addProperty("output", output.toString());
        result.addProperty("gameDir", client.runDirectory.getAbsolutePath());
        result.addProperty("configDir", FabricLoader.getInstance().getConfigDir().toString());
        result.addProperty("minecraft", "1.21.4");
        result.addProperty("runtimeNamespace", FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace());
        result.addProperty("development", FabricLoader.getInstance().isDevelopmentEnvironment());
        result.addProperty("location", location); result.addProperty("elapsedMillis", (System.nanoTime() - started) / 1_000_000);
        result.addProperty("portableRegistryCount", bridgeCount); result.addProperty("nativeCatalogCount", nativeCount);
        result.addProperty("registeredUnionCount", ids.size()); result.addProperty("pagesInspected", pages.size());
        result.addProperty("assertionCount", assertions.size()); result.addProperty("assertionsPassed", passedAssertions);
        result.addProperty("assertionsFailed", assertions.size() - passedAssertions);
        result.addProperty("screenshotCount", screenshots.size()); result.addProperty("plannedScreenshotCount", CAPTURE_IDS.size() + 1);
        result.addProperty("pendingScreenshot", screenshotPending != null && !screenshotPending.isDone());
        result.addProperty("outstandingRestorations", outstanding.size());
        result.addProperty("syntheticInput", "Programmatic Screen.mouseClicked/mouseReleased/mouseScrolled/keyPressed/charTyped; no physical-input claim");
        result.addProperty("coverage", "All actual registry and native ids: factory, unique option ids, complete node membership including hidden options, value/default/availability/reset access, normal/expanded/search layouts. Representative real-screen edits and codec disk reloads only; catalog traversal does not save each option.");
        result.add("registeredIds", GSON.toJsonTree(ids)); result.add("pages", pages); result.add("scenes", scenes);
        result.add("assertions", assertions); result.add("screenshots", screenshots); result.add("interactions", interactions); result.add("failures", failures);
        result.add("apiAssumptions", GSON.toJsonTree(List.of("RecoveredModuleSettingsPages.create(id) covers PortableModuleRegistry.entries plus DeobfuscatedSettingsCatalog.nativeIds",
                "Page.tick invalidates cached bindings after external bridge.load", "LunarModsScreen.openModuleSettings(Page) and moduleSettingsLayout() are available in this package",
                "Read-only reflection: searchField/valueField for text state and moduleSettingsPage for exact nested-wrapper type assertion",
                "ScreenshotRecorder.saveScreenshot stores named PNGs under output/screenshots and invokes its callback after writing",
                "Dedicated isolated gameDir/configDir is supplied by the launcher; this hook does not redirect user configuration")));
        result.add("limitations", GSON.toJsonTree(List.of("No original-runtime pixel equivalence, physical input, gameplay/world rendering, network service or multiplayer claim",
                "Only representative controls are mutated; hidden values are read and traversed without forcing their predicates",
                "Screenshots prove framebuffer capture and nonuniform content; no OCR or automated visual fidelity comparison",
                "Supplemental technical-editor text is staged and cancelled, not submitted through its Save action",
                "A permanently missing screenshot callback fails after a 15 second shutdown grace period")));
        Path temporary = output.resolve("result.json.tmp"); Files.writeString(temporary, GSON.toJson(result) + "\n", StandardCharsets.UTF_8);
        Files.move(temporary, output.resolve("result.json"), StandardCopyOption.REPLACE_EXISTING);
    }

    private interface Restorable extends AutoCloseable { @Override void close() throws Exception; }
    @FunctionalInterface private interface Action { void run() throws Exception; }
    private record Scenario(String id, Action enter, Action verify, Action after, String filename) { }

    private final class BridgeState implements Restorable {
        final ModuleBridge bridge;
        final JsonObject codec, fields;
        final boolean enabled;
        final FileState file, staging;
        private boolean closed;

        BridgeState(String id) throws Exception {
            bridge = PortableModuleRegistry.instance().find(id);
            if (bridge == null) throw new IllegalStateException("Missing test bridge " + id);
            codec = bridge.save().deepCopy(); fields = PortableSettings.save(bridge.settings()).deepCopy(); enabled = bridge.enabled();
            Path path = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(id + ".json");
            file = new FileState(path); staging = new FileState(path.resolveSibling(path.getFileName() + ".tmp"));
            outstanding.add(this);
        }

        @Override public void close() throws Exception {
            if (closed) return;
            try {
                bridge.load(codec.deepCopy()); PortableSettings.load(bridge.settings(), fields.deepCopy());
                bridge.enabled(enabled); bridge.changed();
                Page page = catalog.get(bridge.id()); if (page != null) page.tick();
                require("restored-codec:" + bridge.id(), codec.equals(bridge.save())
                                && fields.equals(PortableSettings.save(bridge.settings())) && bridge.enabled() == enabled,
                        "Full codec/public setting snapshots and original enable state restored in finally");
            } finally { try { file.restore(); } finally { staging.restore(); } }
            require("restored-files:" + bridge.id(), file.matches() && staging.matches(), "Exact pre-test file bytes/existence restored");
            closed = true; outstanding.remove(this);
        }
    }

    private final class InventoryState implements Restorable {
        private final InventoryPackRuntime runtime;
        private final JsonObject profile;
        private final FileState file;
        private boolean closed;

        InventoryState(InventoryPackRuntime runtime) throws Exception {
            this.runtime = runtime; profile = GSON.toJsonTree(runtime.inventory().save()).getAsJsonObject();
            file = new FileState(runtime.configurationPath()); outstanding.add(this);
        }

        @Override public void close() throws Exception {
            if (closed) return;
            try {
                Map<String, Object> values = GSON.fromJson(profile.deepCopy(), new TypeToken<Map<String, Object>>() { }.getType());
                runtime.inventory().load(values); runtime.requestSave(); runtime.flush();
                for (String id : List.of("inventory-mod", "slot-binding", "slot-locking", "inventory-hud", "inventory-search"))
                    if (catalog.containsKey(id)) catalog.get(id).tick();
                require("restored-inventory-profile", profile.equals(GSON.toJsonTree(runtime.inventory().save())),
                        "Complete Inventory profile, switches, options and binding payload restored in finally");
            } finally { file.restore(); }
            require("restored-inventory-file", file.matches(), "Exact original Inventory/Pack config bytes/existence restored");
            closed = true; outstanding.remove(this);
        }
    }

    private static final class FileState {
        final Path path;
        private final byte[] bytes;
        FileState(Path path) throws Exception { this.path = path; bytes = Files.exists(path) ? Files.readAllBytes(path) : null; }
        void restore() throws Exception {
            if (bytes == null) Files.deleteIfExists(path);
            else { Files.createDirectories(path.getParent()); Files.write(path, bytes); }
        }
        boolean matches() throws Exception { return bytes == null ? !Files.exists(path) : Files.exists(path) && Arrays.equals(bytes, Files.readAllBytes(path)); }
    }

    private static int maxLength(TextFieldWidget field) { return ((TextFieldWidgetSettingsAccessor) field).renderhud$getMaxLength(); }
    private static boolean finite(Object value) { return !(value instanceof Number number) || Double.isFinite(number.doubleValue()); }
    private static double number(Page page, String id) { return ((Number) page.value(id)).doubleValue(); }
    private static String encoded(Object value) { return value instanceof Enum<?> enumeration ? enumeration.name() : String.valueOf(value); }
    private static boolean same(Object a, Object b) {
        return a instanceof Number x && b instanceof Number y ? Double.compare(x.doubleValue(), y.doubleValue()) == 0 : java.util.Objects.equals(a, b);
    }
    private static String sha256(Path path) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(path)));
    }
}
