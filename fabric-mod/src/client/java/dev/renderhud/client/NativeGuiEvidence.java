package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lunarmodules.modules.fps.FpsModule;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.lunarmodules.modules.waypoints.WaypointManager;
import dev.renderhud.core.HudPlacement;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.evidence.EvidenceWorld;
import dev.renderhud.deobfuscated.navigation.LunarWaypointPages;
import dev.renderhud.menu.LunarGlobalSettingsCatalog;
import dev.renderhud.menu.ModBrowserLayout;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.NativeModuleSettings.Page;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.WorldCreator;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.WorldSavePath;
import net.minecraft.world.Difficulty;
import net.minecraft.world.gen.WorldPresets;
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
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Opt-in native GUI recovery evidence. The root calls tick outside its menus != null branch. */
public final class NativeGuiEvidence {
    public static final String PROPERTY = "renderhud.nativeGuiEvidence";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static NativeGuiEvidence running;

    /** No listener, screen, filesystem or config access on an ordinary launch. */
    public static void tick(MinecraftClient client) {
        if (!Boolean.getBoolean(PROPERTY)) return;
        if (running == null) running = new NativeGuiEvidence(client);
        running.advance();
    }

    private final MinecraftClient client;
    private final Path game, config, output;
    private final String runId, worldName, fixtureName;
    private final long started = System.nanoTime();
    private final JsonArray assertions = new JsonArray(), failures = new JsonArray(), scenes = new JsonArray();
    private final JsonArray screenshots = new JsonArray(), states = new JsonArray(), interactions = new JsonArray();
    private final Map<Path, byte[]> originalFiles = new LinkedHashMap<>();
    private final Map<String, Object> originalGlobal = new LinkedHashMap<>();
    private final Map<KeyBinding, String> originalKeys = new LinkedHashMap<>();
    private final List<Scene> plan = new ArrayList<>();
    private final List<String> globalIds = List.of("rawMouseInput", "useMinecraftScale", "highDPIScale",
            "shouldLimitUnfocusedFps", "limitFps", "menuFpsLimit", "modMenu");
    private String artifactSha256 = "unverified", location = "prepare", connection, dimensionKey, editedWorld;
    private boolean guarded, prepared, ownersSaved, entered, verified, finishing, stopped, restored, pauseBefore;
    private int phase, sceneIndex, settledTicks;
    private long enteredAt, finishAt;
    private CompletableFuture<Void> fixture;
    private CompletableFuture<String> screenshotPending;
    private String screenshotName;
    private int captureWidth, captureHeight;
    private LunarModsScreen browser;
    private HudEditorScreen editor;
    private ModuleBridge fps, waypoints;
    private JsonObject fpsBefore, waypointSettingsBefore;
    private WaypointManager manager;
    private List<Waypoint> originalWaypoints;
    private List<Waypoint.Group> originalGroups;
    private Map<String, Integer> originalDimensions;
    private int originalSort, originalDeaths;
    private String originalLoadedWorld;
    private HudPlacement beforeDrawn;
    private JsonObject movedFps;
    private Waypoint created;
    private Page retainedCatalog, retainedGeneral, retainedEditor;
    private JsonObject beforeInvalidOwner;
    private byte[] beforeInvalidDisk;
    private int nestedColor;
    private boolean nestedBeam;

    private NativeGuiEvidence(MinecraftClient client) {
        this.client = client;
        game = client.runDirectory.toPath().toAbsolutePath().normalize();
        config = FabricLoader.getInstance().getConfigDir().toAbsolutePath().normalize();
        output = Path.of(System.getProperty(PROPERTY + ".output", game.resolve("native-gui-evidence").toString()))
                .toAbsolutePath().normalize();
        runId = System.getProperty(PROPERTY + ".runId", "");
        worldName = "NativeGuiEvidence-" + runId;
        fixtureName = "Synthetic GUI waypoint " + runId;
    }

    private void advance() {
        if (stopped) return;
        try {
            if (finishing) { finishWhenSaved(); return; }
            if (!prepared) prepare();
            if (System.nanoTime() - started > 240_000_000_000L)
                throw new IllegalStateException("240 second deadline at " + location);
            switch (phase) {
                case 0 -> {
                    if (client.getOverlay() != null || client.currentScreen == null) return;
                    require("fresh-title", client.world == null && client.player == null, "Dedicated launch starts outside a world");
                    CreateWorldScreen.show(client, new TitleScreen()); phase = 1; location = "create-synthetic-world";
                }
                case 1 -> {
                    if (!(client.currentScreen instanceof CreateWorldScreen screen)) return;
                    WorldCreator creator = screen.getWorldCreator();
                    creator.setWorldName(worldName); creator.setSeed("12142026");
                    creator.setGameMode(WorldCreator.Mode.CREATIVE); creator.setCheatsEnabled(true);
                    creator.setDifficulty(Difficulty.PEACEFUL); creator.setGenerateStructures(false);
                    creator.setBonusChestEnabled(false);
                    creator.setWorldType(creator.getNormalWorldTypes().stream().filter(type ->
                            type.preset().matchesKey(WorldPresets.FLAT)).findFirst().orElseThrow());
                    String caption = Text.translatable("selectWorld.create").getString();
                    screen.children().stream().filter(ButtonWidget.class::isInstance).map(ButtonWidget.class::cast)
                            .filter(button -> caption.equals(button.getMessage().getString())).findFirst().orElseThrow().onPress();
                    input("vanilla-create-world", "Synthetic WorldCreator values and vanilla Create button onPress"); phase = 2;
                }
                case 2 -> {
                    if (client.world == null || client.player == null || client.getServer() == null || client.currentScreen != null) return;
                    Path save = client.getServer().getSavePath(WorldSavePath.ROOT).toAbsolutePath().normalize();
                    require("isolated-world", save.startsWith(game.resolve("saves")), save.toString());
                    fixture = EvidenceWorld.commands(client, List.of("gamerule doDaylightCycle false",
                            "gamerule doWeatherCycle false", "gamerule doMobSpawning false", "time set 6000", "weather clear",
                            "fill -8 63 -8 8 63 8 minecraft:stone", "tp @p 0.5 64 0.5 0 10"));
                    phase = 3; location = "seed-synthetic-world";
                }
                case 3 -> {
                    if (!fixture.isDone()) return;
                    fixture.join();
                    if (client.player == null || client.player.getY() < 63 || client.currentScreen != null) return;
                    client.getToastManager().clear();
                    saveOwners(); planScenes(); phase = 4;
                }
                case 4 -> advanceScene();
                default -> throw new IllegalStateException("Unknown phase " + phase);
            }
        } catch (Throwable failure) { fail(location, failure); beginFinish(); }
    }

    private void prepare() throws Exception {
        require("run-id", runId.matches("[a-f0-9]{12}"), "Launcher supplies a unique 12 digit hex run id");
        Path expectedGame = Path.of(System.getProperty(PROPERTY + ".gameDir", "missing")).toAbsolutePath().normalize();
        require("isolated-game-dir", game.equals(expectedGame) && game.getFileName().toString().equals("game")
                && output.equals(game.getParent().resolve("evidence")) && config.equals(game.resolve("config")),
                "Expected dedicated run/game, run/evidence and game/config: " + game);
        JsonObject marker = json(game.resolve(".native-gui-evidence.json"));
        require("isolation-marker", marker.get("runId").getAsString().equals(runId)
                && Path.of(marker.get("gameDir").getAsString()).equals(game)
                && Path.of(marker.get("output").getAsString()).equals(output), "Launcher marker binds this run and output");
        Path saves = game.resolve("saves");
        boolean emptySaves;
        if (!Files.exists(saves)) emptySaves = true;
        else try (var worlds = Files.list(saves)) { emptySaves = worlds.findAny().isEmpty(); }
        require("fresh-evidence", !Files.exists(output.resolve("result.json")) && emptySaves,
                "No previous result or world may be reused");
        var origins = FabricLoader.getInstance().getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
        require("production-jar", origins.size() == 1 && Files.isRegularFile(origins.getFirst())
                && !FabricLoader.getInstance().isDevelopmentEnvironment(), "Packaged production artifact required");
        artifactSha256 = sha256(origins.getFirst());
        require("artifact-sha256", artifactSha256.equals(System.getProperty(PROPERTY + ".artifactSha256"))
                && artifactSha256.equals(marker.get("artifactSha256").getAsString()), "Loaded JAR SHA-256=" + artifactSha256);
        for (String other : List.of("renderhud.gameSmoke", "renderhud.moduleEvidence", "renderhud.inventoryPackEvidence", "renderhud.lunarSettingsEvidence"))
            require("exclusive:" + other, !Boolean.getBoolean(other), "Other screen-controlling runners are disabled");
        require("exclusive:web", System.getProperty("renderhud.webRestorationEvidenceOutput", "").isBlank(), "Web evidence disabled");
        Files.createDirectories(output); guarded = true;
        if (Files.exists(config)) try (var paths = Files.walk(config)) {
            for (Path path : paths.toList()) {
                if (Files.isSymbolicLink(path)) throw new IllegalStateException("Symlink in isolated config: " + path);
                if (Files.isRegularFile(path)) originalFiles.put(path, Files.readAllBytes(path));
            }
        }
        Path options = game.resolve("options.txt");
        originalFiles.put(options, Files.exists(options) ? Files.readAllBytes(options) : null);
        JsonArray files = new JsonArray();
        for (var entry : originalFiles.entrySet()) {
            Path path = entry.getKey(); byte[] bytes = entry.getValue();
            String relative = game.relativize(path).toString().replace('\\', '/');
            JsonObject item = new JsonObject(); item.addProperty("path", relative); item.addProperty("existed", bytes != null);
            if (bytes != null) {
                Path backup = output.resolve("originals").resolve(relative); Files.createDirectories(backup.getParent()); Files.write(backup, bytes);
                item.addProperty("backup", "originals/" + relative); item.addProperty("sha256", sha256(backup));
            }
            files.add(item);
        }
        JsonObject manifest = new JsonObject(); manifest.addProperty("runId", runId); manifest.addProperty("gameDir", game.toString());
        manifest.addProperty("artifactSha256", artifactSha256); manifest.add("files", files);
        write(output.resolve("restoration-manifest.json"), manifest);
        pauseBefore = client.options.pauseOnLostFocus; prepared = true; client.options.pauseOnLostFocus = false;
        writeResult(false);
        System.out.println("NATIVE_GUI_EVIDENCE_START " + output);
    }

    private void saveOwners() throws Exception {
        fps = PortableModuleRegistry.instance().find("fps"); waypoints = PortableModuleRegistry.instance().find("waypoints");
        require("live-owners", fps != null && fps.settings() instanceof FpsModule.Settings && waypoints != null,
                "Actual registered FPS and waypoint bridges");
        // Only read local application fields; Minecraft fields are accessed through their mapped API.
        manager = (WaypointManager) observe(waypoints, "manager");
        fpsBefore = fps.save().deepCopy(); waypointSettingsBefore = PortableSettings.save(waypoints.settings()).deepCopy();
        originalWaypoints = List.copyOf(manager.waypoints); originalGroups = List.copyOf(manager.groups);
        originalDimensions = new LinkedHashMap<>(manager.dimensions); originalSort = manager.sortIndex;
        originalDeaths = manager.totalDeaths.get(); originalLoadedWorld = manager.loadedWorld;
        for (String id : globalIds) originalGlobal.put(id, globalPage(id).value(id));
        for (KeyBinding key : client.options.allKeys) originalKeys.put(key, key.getBoundKeyTranslationKey());
        ownersSaved = true;
        require("clean-waypoint-fixture", originalWaypoints.isEmpty() && originalGroups.isEmpty(), "Fresh isolated profile contains no saved waypoints");
        connection = "sp:" + client.getServer().getSavePath(WorldSavePath.ROOT).toAbsolutePath().normalize();
        dimensionKey = client.world.getRegistryKey().getValue().toString();
        fps.enabled(true); PortableModuleRegistry.instance().save(fps);
        input("fixture-fps-enabled", "Synthetic fixture enables the actual FPS bridge; original state is restored");
    }

    private void planScenes() {
        scene("right-shift-dispatch", () -> {
            require("right-shift-world-ready", client.currentScreen == null && client.world != null, "World ready before queued dispatch");
            require("right-shift-bound", "key.keyboard.right.shift".equals(menuKey().getBoundKeyTranslationKey()), "Real menu key binding");
            KeyBinding.onKeyPressed(InputUtil.fromKeyCode(GLFW.GLFW_KEY_RIGHT_SHIFT, 0));
            input("right-shift-queue", "KeyBinding.onKeyPressed(InputUtil.fromKeyCode(GLFW_KEY_RIGHT_SHIFT, 0)); wait for root tick loop");
        }, () -> {
            require("right-shift-opens-hud-editor", client.currentScreen instanceof HudEditorScreen, screenName());
            editor = (HudEditorScreen) client.currentScreen;
            require("hud-logo-resource", client.getResourceManager().getResource(Identifier.of("renderhud",
                    "lunar-ui/animatedlogo/128/logo_128_no_stars.png")).isPresent(), "Real logo asset available; rendered center is in PNG");
            beforeDrawn = fpsElement().drawn(); verifyFpsPlacement();
        }, "01-hud-editor.png");
        scene("hud-move", this::moveHud, () -> {
            verifyFpsPlacement(); HudPlacement after = fpsElement().drawn();
            require("hud-rendered-moved", Math.hypot(after.screenX() - beforeDrawn.screenX(), after.screenY() - beforeDrawn.screenY()) > 4,
                    "Actual painter box moved after synthetic drag and release");
            verifyBridgeDisk(fps); movedFps = fps.save().deepCopy();
        }, "02-hud-moved.png");
        scene("mods-button", this::clickMods, () -> {
            require("mods-button-native-browser", client.currentScreen instanceof LunarModsScreen, screenName());
            browser = (LunarModsScreen) client.currentScreen;
            require("mods-default-tab", "MODS".equals(String.valueOf(observe(browser, "activeTab"))), "Actual native MODS tab");
            for (String id : List.of("armor-status", "coordinates", "inventory-mod", "item-counter", "waypoints"))
                for (var view : dev.renderhud.menu.ModBrowserLayout.View.values()) {
                    var icon = dev.renderhud.menu.ModBrowserMetadata.icon(id, view).orElseThrow();
                    require("mods-original-icon:" + id + ":" + view, client.getResourceManager().getResource(
                            Identifier.of("renderhud", "lunar-ui/" + icon.path())).isPresent(), icon.path());
                }
        }, "03-mods.png");
        scene("mods-module-navigation", () -> {
            searchInto(shell().search(), "FPS"); shellClick(shell().cardSettings(0));
        }, () -> {
            require("mods-card-settings", client.currentScreen == browser && page() != null && page().id().equals("fps"),
                    "Filtered FPS card opens actual recovered module settings in the native shell");
        }, "03b-mods-fps-settings.png");
        scene("mods-return-to-editor", () -> {
            back(); require("mods-settings-back", !browser.fpsSettingsOpen() && searchText().equals("FPS"), "Back retains native browser and its query");
            shellClick(ModBrowserLayout.EDIT_HUD);
        }, () -> {
            require("mods-return-parent", client.currentScreen == editor, "Edit HUD returns to the original editor instance");
            require("hud-remount-owner", movedFps.equals(fps.save()), "Owner placement retained through MODS round trip"); verifyFpsPlacement();
        }, "04-hud-return.png");
        scene("settings-root", () -> { clickMods(); browser = (LunarModsScreen) client.currentScreen; tab(1); }, () -> {
            require("settings-root-factory", page().id().equals(LunarGlobalSettingsPage.create().id()), "SETTINGS uses the global factory");
            for (String action : List.of("general", "performance", "controls"))
                require("global-child:" + action, page().childPage(action) != null, "Page.childPage exposes " + action);
        }, "05-global-settings.png");
        scene("global-general", () -> { action("general"); retainedGeneral = page(); toggle("rawMouseInput"); choiceRoundTrip("useMinecraftScale"); search(""); }, () -> {
            require("global-general-child", page().id().equals("global-settings:general"), page().id());
            require("global-live-toggle", !originalGlobal.get("rawMouseInput").equals(client.options.getRawMouseInput().getValue()), "Raw mouse owner changed");
            require("global-options-disk", Files.readString(game.resolve("options.txt")).contains("rawMouseInput:" + client.options.getRawMouseInput().getValue()), "Minecraft options.txt agrees");
            MinecraftHudScaleRuntime scale = (MinecraftHudScaleRuntime) observe(RenderHudClient.instance(), "scaleRuntime");
            require("global-scale-owner-disk", json(config.resolve("renderhud-scale.json")).get("mode").getAsString().equals(scale.settings().mode.name())
                    && page().value("useMinecraftScale").equals(scale.settings().mode.name()), "Scale choice persisted through the live scale runtime");
        }, "06-general.png");
        scene("global-performance", () -> { back(); action("performance"); toggle("shouldLimitUnfocusedFps"); slider("menuFpsLimit", .2, .6); search(""); }, () -> {
            require("global-performance-child", page().id().equals("global-settings:performance"), page().id());
            JsonObject disk = json(config.resolve("renderhud-global-settings.json"));
            for (String id : List.of("shouldLimitUnfocusedFps", "menuFpsLimit"))
                require("global-disk:" + id, GSON.toJsonTree(page().value(id)).equals(disk.get(id)), "Actual global owner matches JSON");
        }, "07-performance.png");
        scene("global-keybind", () -> { back(); action("controls"); keybind("modMenu", GLFW.GLFW_KEY_F6); }, () -> {
            require("global-key-owner", menuKey().getBoundKeyTranslationKey().equals("key.keyboard.f6"), "Real registered menu binding captured F6");
            require("global-key-disk", Files.readString(game.resolve("options.txt")).contains("key_key.renderhud.menu:key.keyboard.f6"), "Minecraft key persistence");
        }, "08-controls-keybind.png");
        scene("global-tab-state", () -> { tab(0); tab(1); }, () -> {
            require("global-tab-restores-child", page().id().equals("global-settings:controls") && searchText().equals("modMenu"), "Tab retains child and search");
            require("global-general-live-owner", retainedGeneral.value("rawMouseInput").equals(client.options.getRawMouseInput().getValue()), "Retained page reads live owner");
        }, null);
        scene("waypoint-catalog", () -> tab(2), () -> {
            require("waypoint-factory", page().id().equals(LunarWaypointPages.catalog().id()), "Native fallback uses live catalog factory; original web tab has separate waypoint-web evidence");
            require("waypoint-add-child", page().childPage("add") != null, "Real player supplies add draft through Page.childPage");
            retainedCatalog = page();
        }, "09-waypoints.png");
        scene("waypoint-settings-controls", () -> { toggle("waypointBeams"); slider("boxPadding", .2, .75); keybind("addWaypoint", GLFW.GLFW_KEY_F9); search(""); }, () -> {
            verifyBridgeDisk(waypoints);
            require("waypoint-key-value", page().value("addWaypoint").equals("F9"), "Owning catalog key capture");
        }, "10-waypoint-controls.png");
        scene("waypoint-create-draft", () -> { action("add"); edit("name", fixtureName); edit("x", "12.5"); edit("y", "65"); edit("z", "-7.25"); search(""); }, () -> {
            require("waypoint-draft-staged", manager.waypoints.isEmpty(), "Editor draft has not mutated the live manager");
            require("waypoint-draft-identity", page().value("server").equals(connection) && page().value("world").equals(connection)
                    && page().value("dimension").equals(dimensionKey), "Actual save path connection and dimension copied from player");
        }, "11-waypoint-draft.png");
        scene("nested-editor-controls", () -> { toggle("showBeam"); slider("chromaSpeed", .15, .7); choiceRoundTrip("chromaType"); color(); }, () -> {
            require("nested-controls-staged", manager.waypoints.isEmpty(), "Nested toggle, slider, arrows and HSV edits remain staged");
            require("nested-slider-owner", ((Number) page().value("chromaSpeed")).intValue() == 70, "Quantized nested slider value");
            nestedColor = ((Number) page().value("color")).intValue(); nestedBeam = Boolean.TRUE.equals(page().value("showBeam"));
        }, "12-waypoint-color.png");
        scene("waypoint-save", () -> action("save"), () -> {
            require("waypoint-created-once", manager.waypoints.size() == 1, "Save adds exactly one real manager entry");
            created = manager.find(connection, connection, fixtureName).orElseThrow();
            require("waypoint-coordinates", created.location.equals(new Waypoint.Vec3(12.5, 65, -7.25)), "Typed coordinates reached the live owner");
            require("nested-controls-saved", created.renderConfig.color.chromaSpeed == 70
                    && created.renderConfig.color.value == nestedColor && created.renderConfig.showBeam == nestedBeam,
                    "Nested controls reached actual saved waypoint render config");
            verifyWaypointsDisk("created");
        }, "13-waypoint-saved.png");
        scene("waypoint-visible-toggle", () -> { back(); toggle(entry("visible:")); }, () -> {
            require("waypoint-toggle-owner", !created.visible, "Catalog toggle changes real waypoint visibility"); verifyWaypointsDisk("toggled");
        }, "14-waypoint-toggle.png");
        scene("waypoint-invalid-number", () -> { action(entry("edit:")); retainedEditor = page(); rememberInvalid(); edit("x", "NaN"); }, () -> {
            require("waypoint-invalid-coordinate", ((Number) page().value("x")).doubleValue() == 12.5 && observe(browser, "notice") != null,
                    "Nonfinite typed coordinate rejected with visible notice"); assertInvalidUnchanged();
        }, "15-waypoint-invalid-number.png");
        scene("waypoint-invalid-name", () -> { browser.keyPressed(GLFW.GLFW_KEY_ESCAPE, 0, 0); edit("name", ""); action("save"); }, () -> {
            require("waypoint-invalid-name-notice", observe(browser, "notice") != null, "Empty name Save reports validation failure"); assertInvalidUnchanged();
        }, "16-waypoint-invalid-save.png");
        scene("waypoint-edit-save", () -> {
            edit("name", fixtureName + " edited"); edit("x", "31.75"); editedWorld = "Synthetic World : Mixed Case " + runId;
            edit("world", editedWorld); choiceRoundTrip("dimension"); action("save");
        }, () -> {
            require("waypoint-edit-object-identity", manager.waypoints.size() == 1 && manager.waypoints.contains(created), "Editing retains actual object identity");
            require("waypoint-edited-owner", created.name.equals(fixtureName + " edited") && created.location.x() == 31.75
                    && created.server.equals(connection) && created.world.equals(editedWorld) && created.customDimensionKey.equals(dimensionKey),
                    "Save retains exact connection/world/dimension identity, including mixed case and punctuation"); verifyWaypointsDisk("edited");
        }, "17-waypoint-edited.png");
        scene("waypoint-ui-remount", () -> {
            browser.close(); require("waypoint-close-parent", client.currentScreen == editor, "Close returns to movement editor");
            clickMods(); browser = (LunarModsScreen) client.currentScreen; tab(2);
        }, () -> {
            require("waypoint-new-catalog", page() != retainedCatalog && page().id().equals("waypoints.catalog"), "New shell and new catalog read same owner");
            action(entry("edit:"));
            require("waypoint-new-editor", page() != retainedEditor && page().value("name").equals(created.name)
                    && page().value("world").equals(editedWorld) && page().value("server").equals(connection), "Remounted draft reads saved live identity");
            verifyWaypointsDisk("remounted"); search("");
        }, "18-waypoint-remount.png");
        scene("waypoint-duplicate-rejected", () -> {
            back(); action("add"); edit("name", created.name); edit("world", editedWorld); rememberInvalid(); action("save");
        }, () -> {
            require("waypoint-duplicate-notice", observe(browser, "notice") != null, "Duplicate identity/name rejected at Save"); assertInvalidUnchanged();
        }, "19-waypoint-duplicate.png");
        scene("waypoint-delete-cancel", () -> { back(); ensureConfirmDelete(); action(entry("delete:")); back(); }, () -> {
            require("waypoint-delete-cancel-owner", manager.waypoints.contains(created) && page().id().equals("waypoints.catalog"), "Back cancels native confirmation");
        }, null);
        scene("waypoint-delete-confirm", () -> {
            action(entry("delete:")); require("waypoint-delete-child", page().id().equals("waypoints.confirm"), "Page.childPage opens native confirmation"); action("confirm");
        }, () -> {
            require("waypoint-deleted-owner", manager.waypoints.isEmpty(), "Confirm removes entry from live manager"); verifyWaypointsDisk("deleted");
        }, "20-waypoint-deleted.png");
        scene("waypoint-delete-remount", () -> { back(); browser.close(); clickMods(); browser = (LunarModsScreen) client.currentScreen; tab(2); }, () -> {
            require("waypoint-deleted-remount", page().options().stream().noneMatch(option -> option.id().startsWith("visible:")), "Fresh catalog has no deleted row");
            verifyWaypointsDisk("deleted-remounted");
        }, "21-waypoints-empty.png");
    }

    private void scene(String id, Work enter, Work verify, String png) { plan.add(new Scene(id, enter, verify, png)); }

    private void advanceScene() throws Exception {
        if (sceneIndex == plan.size()) { beginFinish(); return; }
        Scene scene = plan.get(sceneIndex); location = scene.id();
        if (!entered) { entered = true; verified = false; enteredAt = System.nanoTime(); settledTicks = 0; scene.enter().run(); return; }
        if (screenshotPending != null) {
            if (!screenshotPending.isDone()) return;
            collectScreenshot(); completeScene(scene); return;
        }
        if (client.getOverlay() != null || ++settledTicks < 5 || System.nanoTime() - enteredAt < 650_000_000L) return;
        if (!verified) {
            scene.verify().run(); snapshot(); verified = true;
            if (scene.png() == null) { completeScene(scene); return; }
            // A verification can navigate to a remounted editor. Capture only after its real frames.
            enteredAt = System.nanoTime(); settledTicks = 0; return;
        }
        capture(scene.png());
    }

    private void completeScene(Scene scene) throws Exception {
        JsonObject item = new JsonObject(); item.addProperty("id", scene.id()); item.addProperty("passed", true);
        item.addProperty("syntheticInput", true); if (scene.png() != null) item.addProperty("file", "screenshots/" + scene.png());
        scenes.add(item); sceneIndex++; entered = false; writeResult(false);
    }

    private void moveHud() throws Exception {
        HudPlacement p = fpsElement().drawn(); double x = p.screenX() + p.screenWidth() / 2, y = p.screenY() + p.screenHeight() / 2;
        editor.mouseClicked(x, y, 0); editor.mouseDragged(x + 27.75, y + 18.25, 0, 27.75, 18.25); editor.mouseReleased(x + 27.75, y + 18.25, 0);
        input("hud-drag", "Screen.mouseClicked + mouseDragged(+27.75,+18.25) + mouseReleased on actual painted FPS box");
    }

    private HudEditorElements.Element fpsElement() {
        require("editor-active", client.currentScreen == editor, screenName());
        return editor.smokeElements().stream().filter(element -> element.moduleId().equals("fps")).findFirst().orElseThrow();
    }

    private void verifyFpsPlacement() {
        var element = fpsElement(); var live = ((FpsModule.Settings) fps.settings()).hud;
        require("hud-live-binding", element.anchor().name().equals(live.anchor.name()) && near(element.offsets().x(), live.x)
                && near(element.offsets().y(), live.y) && near(element.scale(), live.scale), "Editor binding agrees with actual FpsModule.Settings.hud");
        HudPlacement expected = HudPlacement.calculate(element.anchor(), editor.width, editor.height, element.width(), element.height(), live.x, live.y, live.scale);
        require("hud-painter-placement", Math.abs(expected.screenX() - element.drawn().screenX()) <= live.scale + .02
                && Math.abs(expected.screenY() - element.drawn().screenY()) <= live.scale + .02, "Owner anchor/offset math agrees with last real rendered box within pixel alignment");
    }

    private void clickMods() {
        require("mods-click-editor", client.currentScreen instanceof HudEditorScreen, screenName());
        Screen current = client.currentScreen; double x = current.width / 2d, y = current.height / 2d;
        current.mouseClicked(x, y, 0); current.mouseReleased(x, y, 0);
        input("hud-mods-button", "Synthetic center MODS mouse click in HudEditorScreen");
    }

    private ModBrowserLayout shell() throws Exception { return (ModBrowserLayout) observe(browser, "layout"); }
    private void shellClick(Rect rect) throws Exception { clickViewport(shell().transform().toViewport(rect), .5, .5); }
    private void tab(int index) throws Exception {
        if (index == 2) {
            browser.openModuleSettings(LunarWaypointPages.catalog());
            input("waypoint-native-fallback", "Explicit native fallback catalog; original WAYPOINTS tab is exercised by waypoint-web scenes");
        } else {
            shellClick(shell().headerTabs().get(index)); input("shell-tab", "Synthetic tab click index=" + index);
        }
    }
    private Page page() throws Exception { return (Page) observe(browser, "moduleSettingsPage"); }
    private NativeModuleSettingsLayout layout() { return browser.moduleSettingsLayout(); }
    private NativeModuleSettingsLayout.Row row(String id) { return layout().row(id).orElseThrow(() -> new IllegalStateException("No visible row " + id)); }
    private void click(Rect rect) { clickFraction(rect, .5, .5); }
    private void clickFraction(Rect rect, double x, double y) { clickViewport(layout().transform().toViewport(rect), x, y); }
    private void clickViewport(Rect rect, double fx, double fy) {
        require("browser-active", client.currentScreen == browser, screenName());
        double x = rect.x() + rect.width() * fx, y = rect.y() + rect.height() * fy;
        browser.mouseClicked(x, y, 0); browser.mouseReleased(x, y, 0);
    }
    private String searchText() throws Exception { return ((TextFieldWidget) observe(browser, "searchField")).getText(); }
    private void search(String query) throws Exception {
        searchInto(layout().search(), query);
    }
    private void searchInto(Rect rect, String query) throws Exception {
        shellClick(rect); browser.keyPressed(GLFW.GLFW_KEY_END, 0, 0);
        int length = searchText().length();
        for (int i = 0; i < length; i++) browser.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
        for (char c : query.toCharArray()) browser.charTyped(c, 0);
        require("search-events", searchText().equals(query), "Synthetic search events: " + query);
    }
    private void reveal(String id) throws Exception {
        search(id); var bounds = row(id).bounds();
        if (bounds.y() < layout().viewport().y() || bounds.bottom() > layout().viewport().bottom()) {
            Rect vp = layout().transform().toViewport(layout().viewport());
            browser.mouseScrolled(vp.x() + 5, vp.y() + 5, 0, -Math.ceil((bounds.y() - layout().viewport().y()) / 14));
        }
        require("row-in-viewport", row(id).bounds().y() >= layout().viewport().y()
                && row(id).bounds().bottom() <= layout().viewport().bottom(), "Real scissored row " + id);
    }
    private void edit(String id, String text) throws Exception {
        reveal(id); click(row(id).value());
        for (char c : text.toCharArray()) browser.charTyped(c, 0);
        if (text.isEmpty()) browser.keyPressed(GLFW.GLFW_KEY_BACKSPACE, 0, 0);
        browser.keyPressed(GLFW.GLFW_KEY_ENTER, 0, 0); input("text:" + id, "Synthetic charTyped + Enter; value=" + text);
    }
    private void action(String id) throws Exception { reveal(id); click(row(id).control()); input("action:" + id, "Synthetic native action click; shell resolves Page.childPage first"); }
    private void back() { click(layout().back()); }
    private void toggle(String id) throws Exception {
        boolean before = Boolean.TRUE.equals(page().value(id)); reveal(id); click(row(id).control());
        require("toggle:" + id, Boolean.TRUE.equals(page().value(id)) != before, "Real page toggle"); input("toggle:" + id, "Synthetic native toggle click");
    }
    private void choiceRoundTrip(String id) throws Exception {
        Object before = page().value(id); reveal(id); click(row(id).choiceNext());
        require("choice-next:" + id, !before.equals(page().value(id)), "Next arrow changed owner/draft"); click(row(id).choicePrevious());
        require("choice-previous:" + id, before.equals(page().value(id)), "Previous arrow returned owner/draft"); input("choice:" + id, "Synthetic separate next and previous arrow clicks");
    }
    private void slider(String id, double start, double end) throws Exception {
        reveal(id); var option = row(id).option(); Rect track = layout().transform().toViewport(row(id).control());
        double y = track.y() + track.height() / 2, x1 = track.x() + track.width() * start, x2 = track.x() + track.width() * end;
        browser.mouseClicked(x1, y, 0); browser.mouseDragged(x2, y, 0, x2 - x1, 0); browser.mouseReleased(x2, y, 0);
        double expected = Math.min(option.max(), option.min() + Math.floor((option.max() - option.min()) * end / option.step() + .5) * option.step());
        require("slider:" + id, near(((Number) page().value(id)).doubleValue(), expected), "Click and drag write quantized owner value " + expected);
        input("slider:" + id, "Synthetic mouseClicked + mouseDragged + mouseReleased at track fractions " + start + "," + end);
    }
    private void keybind(String id, int key) throws Exception {
        reveal(id); click(row(id).control()); browser.keyPressed(key, 0, 0); browser.charTyped('\0', 0);
        input("keybind:" + id, "Synthetic native key capture keyCode=" + key);
    }
    private void color() throws Exception {
        edit("color", "801234AB"); require("color-hex", ((Number) page().value("color")).intValue() == 0x801234AB, "Known ARGB reaches draft");
        reveal("color"); click(row("color").control());
        clickFraction(NativeModuleSettingsLayout.saturation(row("color")), .75, .25);
        int rgb = ((Number) page().value("color")).intValue(); float[] hsv = Color.RGBtoHSB(rgb >>> 16 & 255, rgb >>> 8 & 255, rgb & 255, null);
        require("color-sv", Math.abs(hsv[1] - .75) < .025 && Math.abs(hsv[2] - .75) < .025, "Picker saturation and brightness");
        clickFraction(NativeModuleSettingsLayout.hue(row("color")), .5, .5);
        rgb = ((Number) page().value("color")).intValue(); hsv = Color.RGBtoHSB(rgb >>> 16 & 255, rgb >>> 8 & 255, rgb & 255, null);
        require("color-hue", Math.abs(hsv[0] - .5) < .025, "Picker hue");
        clickFraction(NativeModuleSettingsLayout.alpha(row("color")), .5, .25);
        require("color-alpha", Math.abs((((Number) page().value("color")).intValue() >>> 24) - 191) <= 1, "Picker opacity");
        input("color", "Synthetic hex, SV, hue and alpha controls on the actual nested waypoint draft");
    }
    private String entry(String prefix) throws Exception {
        return page().options().stream().filter(option -> option.id().startsWith("visible:")).findFirst()
                .map(option -> prefix + option.id().substring(8)).orElseThrow();
    }
    private void ensureConfirmDelete() throws Exception { if (!Boolean.TRUE.equals(page().value("confirmDelete"))) toggle("confirmDelete"); }
    private void rememberInvalid() throws Exception { beforeInvalidOwner = GSON.toJsonTree(manager.save()).getAsJsonObject(); beforeInvalidDisk = Files.readAllBytes(waypointFile()); }
    private void assertInvalidUnchanged() throws Exception {
        require("invalid-preserves-live-owner", beforeInvalidOwner.equals(GSON.toJsonTree(manager.save())), "Rejected edit leaves actual manager state unchanged");
        require("invalid-preserves-disk-bytes", Arrays.equals(beforeInvalidDisk, Files.readAllBytes(waypointFile())), "Rejected edit/save leaves exact saved JSON bytes unchanged");
    }
    private Path waypointFile() { return config.resolve("renderhud-portable/navigation/waypoints.json"); }
    private void verifyBridgeDisk(ModuleBridge bridge) throws Exception {
        JsonObject disk = json(config.resolve("renderhud-portable/" + bridge.id() + ".json"));
        require("bridge-disk:" + bridge.id(), disk.get("schemaVersion").getAsInt() == 1
                && disk.get("sourceId").getAsString().equals(bridge.sourceId()) && disk.get("settings").equals(bridge.save()), "Disk envelope agrees with actual bridge.save");
    }
    private void verifyWaypointsDisk(String stage) throws Exception {
        require("waypoint-owner-disk:" + stage, json(waypointFile()).equals(GSON.toJsonTree(manager.save())), "Full live manager codec equals saved JSON");
    }

    private Page globalPage(String id) {
        return LunarGlobalSettingsPage.create().childPage(LunarGlobalSettingsCatalog.setting(id).category());
    }
    private KeyBinding menuKey() { return Arrays.stream(client.options.allKeys).filter(key -> key.getTranslationKey().equals("key.renderhud.menu")).findFirst().orElseThrow(); }

    private void snapshot() throws Exception {
        JsonObject value = new JsonObject(); value.addProperty("scene", location); value.addProperty("screen", screenName());
        value.addProperty("syntheticFixture", true); value.addProperty("connection", connection); value.addProperty("dimensionKey", dimensionKey);
        value.add("fpsOwner", fps.save()); value.add("waypointSettingsOwner", PortableSettings.save(waypoints.settings()));
        value.add("waypointManagerOwner", GSON.toJsonTree(manager.save()));
        JsonObject global = new JsonObject();
        for (String id : globalIds) global.add(id, GSON.toJsonTree(globalPage(id).value(id)));
        value.add("globalOwner", global);
        JsonObject keys = new JsonObject();
        for (KeyBinding key : client.options.allKeys) keys.addProperty(key.getTranslationKey(), key.getBoundKeyTranslationKey());
        value.add("keyBindings", keys);
        JsonObject savedOptions = new JsonObject();
        for (String line : Files.readAllLines(game.resolve("options.txt"), StandardCharsets.UTF_8)) {
            for (String key : List.of("rawMouseInput", "key_key.renderhud.menu"))
                if (line.startsWith(key + ":")) savedOptions.addProperty(key, line.substring(key.length() + 1));
        }
        value.add("diskOptions", savedOptions);
        if (Files.isRegularFile(waypointFile())) value.addProperty("waypointDiskSha256", sha256(waypointFile()));
        for (String relative : List.of("renderhud-portable/fps.json", "renderhud-portable/waypoints.json", "renderhud-portable/navigation/waypoints.json", "renderhud-global-settings.json", "renderhud-scale.json")) {
            Path file = config.resolve(relative); if (Files.isRegularFile(file)) value.add("disk:" + relative, json(file));
        }
        if (client.currentScreen instanceof HudEditorScreen) value.add("renderedFpsBox", GSON.toJsonTree(fpsElement().drawn()));
        if (client.currentScreen == browser && page() != null) {
            value.addProperty("page", page().id()); JsonObject options = new JsonObject();
            for (var option : page().options()) options.add(option.id(), GSON.toJsonTree(page().value(option.id())));
            value.add("pageValues", options);
        }
        String relative = "states/" + String.format(java.util.Locale.ROOT, "%02d", sceneIndex) + "-" + location + ".json";
        Path file = output.resolve(relative); write(file, value);
        JsonObject receipt = new JsonObject(); receipt.addProperty("scene", location); receipt.addProperty("file", relative); receipt.addProperty("sha256", sha256(file)); states.add(receipt);
    }

    private void capture(String name) {
        screenshotName = name; screenshotPending = new CompletableFuture<>(); var completion = screenshotPending;
        captureWidth = client.getWindow().getFramebufferWidth(); captureHeight = client.getWindow().getFramebufferHeight();
        ScreenshotRecorder.saveScreenshot(output.toFile(), name, client.getFramebuffer(), text -> completion.complete(text.getString()));
    }
    private void collectScreenshot() throws Exception {
        String message = screenshotPending.join(), name = screenshotName; screenshotPending = null; screenshotName = null;
        Path file = output.resolve("screenshots/" + name); var image = ImageIO.read(file.toFile());
        require("png-framebuffer:" + name, image != null && image.getWidth() == captureWidth && image.getHeight() == captureHeight
                && captureWidth >= 640 && captureHeight >= 360, "Real framebuffer dimensions; callback=" + message);
        Set<Integer> colors = new HashSet<>();
        for (int y = 0; y < image.getHeight(); y += Math.max(1, image.getHeight() / 40))
            for (int x = 0; x < image.getWidth(); x += Math.max(1, image.getWidth() / 60)) colors.add(image.getRGB(x, y));
        require("png-nonuniform:" + name, colors.size() >= 12, "Sampled real framebuffer colors=" + colors.size());
        JsonObject shot = new JsonObject(); shot.addProperty("file", "screenshots/" + name); shot.addProperty("scene", location);
        shot.addProperty("sha256", sha256(file)); shot.addProperty("width", captureWidth); shot.addProperty("height", captureHeight);
        shot.addProperty("sampledColors", colors.size()); shot.addProperty("source", "Minecraft framebuffer / ScreenshotRecorder.saveScreenshot");
        shot.addProperty("syntheticInput", true); screenshots.add(shot);
    }

    private void beginFinish() {
        if (finishing) return;
        finishing = true; finishAt = System.nanoTime();
        // Closing first drains editor dirty callbacks; only then restore the live owners and files.
        try { if (client.currentScreen != null) client.currentScreen.close(); client.setScreen(null); }
        catch (Throwable failure) { fail("close-before-restore", failure); }
        if (ownersSaved) {
            for (String id : globalIds) try {
                globalPage(id).update(id, LunarGlobalSettingsCatalog.setting(id).encode(originalGlobal.get(id)));
                require("restore-global:" + id, globalPage(id).value(id).equals(originalGlobal.get(id)), "Original live global value restored");
            } catch (Throwable failure) { fail("restore-global:" + id, failure); }
            try {
                fps.load(fpsBefore.deepCopy());
                PortableSettings.load(waypoints.settings(), waypointSettingsBefore.deepCopy());
                manager.waypoints.clear(); manager.waypoints.addAll(originalWaypoints);
                manager.groups.clear(); manager.groups.addAll(originalGroups);
                manager.dimensions.clear(); manager.dimensions.putAll(originalDimensions);
                manager.sortIndex = originalSort; manager.totalDeaths.set(originalDeaths); manager.loadedWorld = originalLoadedWorld;
                PortableModuleRegistry.instance().save(waypoints);
                require("restore-fps-owner", fpsBefore.equals(fps.save()), "Original complete FPS codec restored");
                require("restore-waypoint-owner", waypointSettingsBefore.equals(PortableSettings.save(waypoints.settings()))
                        && manager.waypoints.equals(Set.copyOf(originalWaypoints)) && manager.groups.equals(Set.copyOf(originalGroups)), "Original settings and manager object identities restored");
            } catch (Throwable failure) { fail("restore-module-owners", failure); }
            try {
                for (var entry : originalKeys.entrySet()) entry.getKey().setBoundKey(InputUtil.fromTranslationKey(entry.getValue()));
                KeyBinding.updateKeysByCode();
                require("restore-key-bindings", originalKeys.entrySet().stream().allMatch(entry ->
                        entry.getKey().getBoundKeyTranslationKey().equals(entry.getValue())), "Actual registered menu and navigation bindings restored");
            } catch (Throwable failure) { fail("restore-key-bindings", failure); }
        }
        if (prepared) {
            client.options.pauseOnLostFocus = pauseBefore;
            try { restoreFiles(); restored = true; } catch (Throwable failure) { fail("restore-files", failure); }
        }
        finishWhenSaved();
    }
    private void restoreFiles() throws Exception {
        if (Files.exists(config)) try (var paths = Files.walk(config)) {
            for (Path path : paths.filter(Files::isRegularFile).toList()) if (!originalFiles.containsKey(path)) Files.delete(path);
        }
        for (var entry : originalFiles.entrySet()) {
            if (entry.getValue() == null) Files.deleteIfExists(entry.getKey());
            else { Files.createDirectories(entry.getKey().getParent()); Files.write(entry.getKey(), entry.getValue()); }
            require("restore-file:" + game.relativize(entry.getKey()), entry.getValue() == null ? !Files.exists(entry.getKey())
                    : Arrays.equals(entry.getValue(), Files.readAllBytes(entry.getKey())), "Exact original bytes/existence restored");
        }
    }
    private void finishWhenSaved() {
        if (screenshotPending != null) {
            if (!screenshotPending.isDone() && System.nanoTime() - finishAt < 15_000_000_000L) return;
            if (screenshotPending.isDone()) try { collectScreenshot(); } catch (Throwable failure) { fail("final-png", failure); }
            else { fail("png-callback-timeout", new IllegalStateException("15 second shutdown grace elapsed")); screenshotPending = null; }
        }
        stopped = true;
        try { if (guarded) writeResult(true); } catch (Throwable failure) { failure.printStackTrace(); }
        System.out.println("NATIVE_GUI_EVIDENCE_FINISH " + output + " failures=" + failures.size()); client.scheduleStop();
    }

    private void writeResult(boolean done) throws Exception {
        JsonObject report = new JsonObject();
        long plannedShots = plan.stream().filter(scene -> scene.png() != null).count();
        report.addProperty("schemaVersion", 1); report.addProperty("finished", done);
        report.addProperty("passed", done && failures.isEmpty() && restored && !plan.isEmpty() && sceneIndex == plan.size() && screenshots.size() == plannedShots);
        report.addProperty("runId", runId); report.addProperty("artifactSha256", artifactSha256);
        report.addProperty("gameDir", game.toString()); report.addProperty("configDir", config.toString()); report.addProperty("worldName", worldName);
        report.addProperty("minecraft", "1.21.4"); report.addProperty("createdAt", Instant.now().toString());
        report.addProperty("development", FabricLoader.getInstance().isDevelopmentEnvironment());
        report.addProperty("runtimeNamespace", FabricLoader.getInstance().getMappingResolver().getCurrentRuntimeNamespace());
        report.addProperty("location", location); report.addProperty("elapsedMillis", (System.nanoTime() - started) / 1_000_000);
        report.addProperty("plannedSceneCount", plan.size()); report.addProperty("plannedScreenshotCount", plannedShots);
        report.addProperty("restored", restored); report.addProperty("pendingScreenshot", screenshotPending != null);
        report.addProperty("restorationManifestSha256", Files.exists(output.resolve("restoration-manifest.json")) ? sha256(output.resolve("restoration-manifest.json")) : "unavailable");
        report.addProperty("syntheticInput", "Programmatic queued key-binding edge and Screen mouse/key/char handlers; no physical input claim");
        report.addProperty("syntheticFixture", "New isolated flat world; synthetic server commands, FPS enable state, waypoint names, positions and edited world identity");
        report.add("assertions", assertions); report.add("failures", failures); report.add("scenes", scenes);
        report.add("screenshots", screenshots); report.add("states", states); report.add("interactions", interactions);
        report.add("limitations", GSON.toJsonTree(List.of("No original-client pixel equivalence or physical keyboard/mouse claim",
                "UI remount creates fresh pages over the same live owner; no full process restart or multiplayer identity claim",
                "Representative bound global controls only; unavailable recovered owners remain disabled",
                "Framebuffer PNG decoding, dimensions, nonuniform samples and hashes are checked; no OCR or visual fidelity oracle",
                "Client restoration is followed by launcher restoration after shutdown callbacks; both receipts are required")));
        write(output.resolve("result.json"), report);
    }
    private void require(String id, boolean passed, String detail) {
        JsonObject item = new JsonObject(); item.addProperty("id", id); item.addProperty("passed", passed);
        item.addProperty("scene", location); item.addProperty("detail", detail); assertions.add(item);
        if (!passed) throw new AssertionError(id + ": " + detail);
    }
    private void fail(String where, Throwable failure) {
        failure.printStackTrace(); JsonObject item = new JsonObject(); item.addProperty("location", where); item.addProperty("failure", failure.toString()); failures.add(item);
    }
    private void input(String id, String description) {
        JsonObject item = new JsonObject(); item.addProperty("id", id); item.addProperty("scene", location);
        item.addProperty("synthetic", true); item.addProperty("description", description); interactions.add(item);
    }
    private String screenName() { return client.currentScreen == null ? "world" : client.currentScreen.getClass().getName(); }
    private static Object observe(Object owner, String name) throws Exception {
        Field field = owner.getClass().getDeclaredField(name); field.setAccessible(true); return field.get(owner);
    }
    private static boolean near(double a, double b) { return Math.abs(a - b) < .001; }
    private static JsonObject json(Path path) throws Exception { return JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject(); }
    private static void write(Path path, JsonElement data) throws Exception {
        Files.createDirectories(path.getParent()); Path staging = path.resolveSibling(path.getFileName() + ".tmp");
        Files.writeString(staging, GSON.toJson(data) + "\n", StandardCharsets.UTF_8); Files.move(staging, path, StandardCopyOption.REPLACE_EXISTING);
    }
    private static String sha256(Path path) throws Exception { return dev.renderhud.deobfuscated.evidence.EvidenceFileHash.sha256(path); }
    @FunctionalInterface private interface Work { void run() throws Exception; }
    private record Scene(String id, Work enter, Work verify, String png) { }
}
