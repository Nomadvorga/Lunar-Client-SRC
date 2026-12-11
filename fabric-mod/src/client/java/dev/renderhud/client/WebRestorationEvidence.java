package dev.renderhud.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.core.HudSettings;
import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.PortableSettings;
import dev.renderhud.deobfuscated.postprocessing.world.mixin.DebugRendererAccessor;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.menu.NativeFpsSettings;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.util.ScreenshotRecorder;
import org.lwjgl.glfw.GLFW;

import javax.imageio.ImageIO;
import java.io.InputStream;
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
import java.util.concurrent.CompletableFuture;
import java.util.zip.ZipInputStream;

/** Opt-in production UI evidence. The existing MenuController remains the only engine owner. */
public final class WebRestorationEvidence {
    public static final String OUTPUT_PROPERTY = "renderhud.webRestorationEvidenceOutput";
    private static final String PREFIX = "renderhud.webRestorationEvidence";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static WebRestorationEvidence running;

    private final MinecraftClient client;
    private final MenuController menus;
    private final Path output;
    private final long started = System.nanoTime();
    private final JsonArray scenes = new JsonArray(), assertions = new JsonArray(), failures = new JsonArray();
    private final JsonArray screenshots = new JsonArray(), originals = new JsonArray(), restoration = new JsonArray();
    private final List<ModuleState> modules = new ArrayList<>();
    private final Map<Path, byte[]> files = new LinkedHashMap<>();
    private final Map<String, Object> cosmeticSettingsBefore = new LinkedHashMap<>();
    private JsonObject wardrobeBefore;
    private JsonObject plan, current;
    private JsonArray steps;
    private HudSettings hudBefore;
    private Map<String, Object> inventoryBefore;
    private Screen screenBefore;
    private String languageBefore, themeBefore, themeSelectionBefore, jarHash = "unavailable", planHash = "unavailable";
    private boolean pauseBefore, unicodeBefore, prepared, stopped, finishing, stateSaved, outputOwned;
    private int guiScaleBefore, windowWidthBefore, windowHeightBefore, index;
    private long stepStarted, notBefore, finishStarted;
    private CompletableFuture<String> evaluation, screenshot;
    private String screenshotName;
    private JsonElement lastProbe;

    private WebRestorationEvidence(MinecraftClient client, MenuController menus, String directory) {
        this.client = client; this.menus = menus;
        output = Path.of(directory).toAbsolutePath().normalize();
    }

    /** Call from the existing END_CLIENT_TICK hook after menu actions. Inert without an output path. */
    public static void tick(MinecraftClient client, MenuController menus) {
        String directory = System.getProperty(OUTPUT_PROPERTY, "");
        if (directory.isBlank() || menus == null) return;
        if (running == null) running = new WebRestorationEvidence(client, menus, directory);
        running.advance();
    }

    private void advance() {
        if (stopped) return;
        try {
            if (finishing) { finishWhenSaved(); return; }
            if (!prepared) {
                if (client.getOverlay() != null || client.currentScreen == null || client.textRenderer == null) return;
                if (!(client.currentScreen instanceof TitleScreen) && !(client.currentScreen instanceof LunarMenuScreen)
                        && !client.currentScreen.getClass().getSimpleName().equals("LunarTitleScreen")) return;
                prepare();
            }
            if (System.nanoTime() - started > 300_000_000_000L) throw new IllegalStateException("300 second runner deadline");
            if (index == steps.size()) { beginFinish(); return; }
            if (current == null) {
                current = steps.get(index).getAsJsonObject(); stepStarted = System.nanoTime();
                notBefore = stepStarted + number(current, "settleMs", 0) * 1_000_000L;
                lastProbe = null;
            }
            if (System.nanoTime() - stepStarted > number(current, "timeoutMs", 25_000) * 1_000_000L)
                throw new IllegalStateException("Scene deadline: " + id());
            if (System.nanoTime() < notBefore || client.getOverlay() != null) return;
            if (screenshot != null) {
                if (!screenshot.isDone()) return;
                collectScreenshot(); completeScene(null); return;
            }
            if (evaluation != null) {
                if (!evaluation.isDone()) return;
                String result = evaluation.join(); evaluation = null;
                lastProbe = result == null ? com.google.gson.JsonNull.INSTANCE : JsonParser.parseString(result);
                String type = string(current, "type", "assert");
                if (type.equals("wait") && !truth(lastProbe)) { notBefore = System.nanoTime() + 100_000_000L; return; }
                if (type.equals("assert") || type.equals("wait"))
                    require(id(), truth(lastProbe), GSON.toJson(lastProbe));
                if (type.equals("click") || type.equals("text")) {
                    JsonObject point = lastProbe.getAsJsonObject();
                    int x = point.get("x").getAsInt(), y = point.get("y").getAsInt();
                    require(id() + ":pointer-target", x >= 0 && y >= 0, "Synthetic WebOSR mouse at DOM target " + x + "," + y);
                    var web = menus.web(); web.mouseMove(x, y, 0);
                    web.mouseButton(WebOsrBackend.MouseButton.LEFT, true, x, y, 0);
                    web.mouseButton(WebOsrBackend.MouseButton.LEFT, false, x, y, 0);
                    if (type.equals("text")) {
                        web.key(GLFW.GLFW_KEY_A, 0, GLFW.GLFW_PRESS, GLFW.GLFW_MOD_CONTROL);
                        web.key(GLFW.GLFW_KEY_A, 0, GLFW.GLFW_RELEASE, GLFW.GLFW_MOD_CONTROL);
                        string(current, "value", "").codePoints().forEach(value -> web.character(value, 0));
                    }
                    completeScene(null);
                } else if (type.equals("capture")) capture();
                else completeScene(null);
                return;
            }
            switch (string(current, "type", "assert")) {
                case "assert", "wait", "eval", "click", "text" -> evaluate(string(current, "js", "false"));
                case "cosmeticPixels" -> {
                    lastProbe = CosmeticPixelEvidence.capture(menus, output, id(), string(current, "source", ""));
                    require(id(), truth(lastProbe), GSON.toJson(lastProbe));
                    completeScene(null);
                }
                case "capture" -> {
                    if (current.has("js")) evaluate(current.get("js").getAsString());
                    else capture();
                }
                case "host" -> { host(); completeScene(null); }
                case "reloadPortable" -> { reloadPortable(); completeScene(null); }
                case "screen" -> {
                    String expected = string(current, "contains", "LunarMenuScreen");
                    boolean matches = expected.equals("OptionsScreen") ? client.currentScreen instanceof OptionsScreen
                            : client.currentScreen != null && client.currentScreen.getClass().getSimpleName().contains(expected);
                    if (!matches) return;
                    require(id(), true, "Actual Minecraft screen=" + client.currentScreen.getClass().getName());
                    completeScene(null);
                }
                case "resize" -> {
                    require(id() + ":windowed", !client.getWindow().isFullscreen(), "Dedicated evidence window must be windowed");
                    GLFW.glfwSetWindowSize(client.getWindow().getHandle(), (int) number(current, "width", 1440),
                            (int) number(current, "height", 900));
                    completeScene(null);
                }
                case "guiScale" -> {
                    client.options.getGuiScale().setValue((int) number(current, "value", 2));
                    client.onResolutionChanged(); completeScene(null);
                }
                case "key" -> {
                    int key = (int) number(current, "key", GLFW.GLFW_KEY_ESCAPE);
                    require(id() + ":screen", client.currentScreen != null, "Programmatic screen key input");
                    client.currentScreen.keyPressed(key, 0, 0);
                    if (client.currentScreen != null) client.currentScreen.keyReleased(key, 0, 0);
                    completeScene(null);
                }
                case "delay" -> completeScene(null);
                default -> throw new IllegalArgumentException("Unknown evidence scene type");
            }
        } catch (Throwable error) {
            if (!prepared || current == null) { fail("runner", error); beginFinish(); }
            else {
                boolean critical = current.has("critical") && current.get("critical").getAsBoolean();
                try { completeScene(error); } catch (Throwable writeFailure) { fail("scene-receipt", writeFailure); critical = true; }
                if (critical) beginFinish();
            }
        }
    }

    private void prepare() throws Exception {
        if (Files.exists(output.resolve("result.json"))) throw new IllegalStateException("Evidence result already exists");
        Files.createDirectories(output);
        outputOwned = true;
        Path planPath = Path.of(System.getProperty(PREFIX + "Plan", ""));
        if (!Files.isRegularFile(planPath)) throw new IllegalArgumentException("An explicit evidence plan is required");
        plan = JsonParser.parseString(Files.readString(planPath)).getAsJsonObject();
        steps = plan.getAsJsonArray("steps"); planHash = hash(planPath);
        require("plan-schema", plan.get("schemaVersion").getAsInt() == 1 && !steps.isEmpty(), "External, hashed scene plan v1");
        HashSet<String> ids = new HashSet<>();
        for (JsonElement step : steps) require("unique-scene-id", ids.add(step.getAsJsonObject().get("id").getAsString()), "Scene ids are unique");
        prepared = true;
        var loader = FabricLoader.getInstance();
        var origins = loader.getModContainer("renderhud").orElseThrow().getOrigin().getPaths();
        jarHash = origins.size() == 1 && Files.isRegularFile(origins.getFirst()) ? hash(origins.getFirst()) : "development-directory";
        require("installed-jar-hash", jarHash.matches("[a-f0-9]{64}")
                        && jarHash.equals(System.getProperty(PREFIX + "ArtifactSha256")), "Loaded origin SHA-256=" + jarHash);
        require("production-runtime", !loader.isDevelopmentEnvironment()
                        && loader.getMappingResolver().getCurrentRuntimeNamespace().equals("intermediary"), "Production Fabric intermediary runtime");
        require("no-world-fixture", client.world == null && client.player == null, "Title/menu UI only; no world or player");
        for (String property : List.of("renderhud.gameSmoke", "renderhud.moduleEvidence", "renderhud.inventoryPackEvidence", "renderhud.lunarSettingsEvidence"))
            require("exclusive:" + property, !Boolean.getBoolean(property), "Other screen-driving evidence runners are disabled");
        verifyOriginals();
        snapshot();
        Files.copy(planPath, output.resolve("plan.json"));
        client.options.pauseOnLostFocus = false;
        menus.open(true);
        write(false);
        System.out.println("WEB_RESTORATION_EVIDENCE_START " + output);
    }

    private void verifyOriginals() throws Exception {
        Path manifestPath = Path.of(System.getProperty(PREFIX + "OriginalManifest", ""));
        JsonObject manifest = JsonParser.parseString(Files.readString(manifestPath)).getAsJsonObject();
        Files.copy(manifestPath, output.resolve("source-originals.json"));
        Map<String, String> expected = new LinkedHashMap<>();
        for (JsonElement asset : manifest.getAsJsonArray("files")) {
            JsonObject item = asset.getAsJsonObject();
            String path = item.get("path").getAsString();
            require("original-manifest-path", !path.startsWith("/") && !path.contains("..") && !expected.containsKey(path), "Distinct relative frozen resource path");
            expected.put(path, item.get("sha256").getAsString());
        }
        require("source-original-manifest", expected.containsKey("ui/static/index.js") && expected.containsKey("ui/index.html")
                && expected.containsKey("ui/assets/curtains.png"), "Frozen original bundle, entry document and curtain are in the source manifest");
        try (InputStream resource = getClass().getResourceAsStream("/assets/renderhud/web/runtime.zip")) {
            if (resource == null) throw new IllegalStateException("Missing packaged original runtime");
            try (ZipInputStream zip = new ZipInputStream(resource)) {
                for (var entry = zip.getNextEntry(); entry != null; entry = zip.getNextEntry()) {
                    String sourceHash = expected.remove(entry.getName());
                    if (sourceHash == null) continue;
                    String packaged = digest(zip);
                    JsonObject item = new JsonObject(); item.addProperty("path", entry.getName());
                    item.addProperty("sourceSha256", sourceHash); item.addProperty("packagedSha256", packaged);
                    item.addProperty("identical", sourceHash.equals(packaged)); originals.add(item);
                    require("original:" + entry.getName(), sourceHash.equals(packaged), "Packaged bytes equal the frozen source");
                }
            }
        }
        require("all-originals-packaged", expected.isEmpty(), "Missing frozen assets=" + expected.keySet());
    }

    private void snapshot() throws Exception {
        screenBefore = client.currentScreen; languageBefore = client.options.language;
        unicodeBefore = client.options.getForceUnicodeFont().getValue(); guiScaleBefore = client.options.getGuiScale().getValue();
        pauseBefore = client.options.pauseOnLostFocus;
        int[] w = {0}, h = {0}; GLFW.glfwGetWindowSize(client.getWindow().getHandle(), w, h);
        windowWidthBefore = w[0]; windowHeightBefore = h[0];
        hudBefore = NativeFpsSettings.copy(RenderHudClient.instance().settings());
        wardrobeBefore = menus.wardrobe().state();
        var globals = LunarGlobalSettingsPage.create();
        for (String id : List.of("renderClothCloaks", "showCloakOnElytra", "renderCosmeticParticles", "cosmeticRenderMode"))
            cosmeticSettingsBefore.put(id, globals.value(id));
        JsonObject theme = payload("homeTheme");
        themeBefore = theme.get("themeId").getAsString();
        themeSelectionBefore = theme.has("selection") ? theme.get("selection").getAsString() : themeBefore;
        for (ModuleBridge bridge : PortableModuleRegistry.instance().entries())
            modules.add(new ModuleState(bridge, bridge.save().deepCopy(), PortableSettings.save(bridge.settings()).deepCopy(), bridge.enabled()));
        inventoryBefore = GSON.fromJson(GSON.toJsonTree(InventoryPackRuntime.instance().inventory().save()),
                new TypeToken<Map<String, Object>>() { }.getType());
        Path config = FabricLoader.getInstance().getConfigDir();
        if (Files.isDirectory(config)) try (var stream = Files.walk(config)) {
            for (Path file : stream.filter(Files::isRegularFile).toList()) saveFile(file);
        }
        saveFile(client.runDirectory.toPath().resolve("options.txt"));
        stateSaved = true;
    }

    private void saveFile(Path path) throws Exception {
        if (Files.isSymbolicLink(path)) throw new IllegalStateException("Evidence config must not contain symbolic links");
        if (Files.isRegularFile(path) && Files.size(path) > 16 * 1024 * 1024) throw new IllegalStateException("Oversized evidence config");
        files.put(path, Files.exists(path) ? Files.readAllBytes(path) : null);
    }

    private JsonObject payload(String name) {
        JsonArray args = new JsonArray(); args.add(name); args.add("");
        return JsonParser.parseString(menus.bridge().dispatch("requestPayload", args).getAsString()).getAsJsonObject();
    }

    private void host() throws Exception {
        switch (string(current, "action", "home")) {
            case "home" -> menus.open(true);
            case "webModsAdapter" -> menus.openWebModBrowser();
            case "webModuleAdapter" -> menus.openWebModuleSettings(string(current, "module", "fps"));
            case "mods" -> RenderHudClient.instance().openModBrowser();
            case "module" -> RenderHudClient.instance().openModuleSettings(string(current, "module", "fps"));
            case "language" -> menus.bridge().showLanguage();
            case "worldStartupSettings" -> worldStartupSettings();
            case "resetFrameProfile" -> menus.resetFrameProfile();
            case "frameProfile" -> lastProbe = menus.frameProfileSnapshot();
            default -> throw new IllegalArgumentException("Unknown host action");
        }
    }

    private void worldStartupSettings() throws Exception {
        var registry = PortableModuleRegistry.instance();
        JsonObject receipt = new JsonObject();
        for (String module : List.of("chunk-borders", "hitbox")) {
            ModuleBridge bridge = registry.find(module);
            require(id() + ":registered:" + module, bridge != null, "Restored world owner is registered");
            Path path = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(module + ".json");
            if (Files.isRegularFile(path)) {
                JsonObject disk = JsonParser.parseString(Files.readString(path)).getAsJsonObject().getAsJsonObject("settings");
                require(id() + ":saved:" + module, disk.equals(bridge.save()), "Startup loaded every saved setting; config SHA-256=" + hash(path));
            }
            receipt.addProperty(module + "Enabled", bridge.enabled());
        }
        require(id() + ":vanilla-chunks-disabled", client.debugRenderer != null
                        && !((DebugRendererAccessor) client.debugRenderer).renderhud$getChunkBorder(),
                "Deferred chunk-border callback ran after native debug renderer construction");
        require(id() + ":hitbox-native-state", client.getEntityRenderDispatcher() != null
                        && client.getEntityRenderDispatcher().shouldRenderHitboxes() == registry.find("hitbox").enabled(),
                "Native hitbox state matches the saved owner after client startup");
        lastProbe = receipt;
    }

    private void reloadPortable() throws Exception {
        String module = string(current, "module", "fps");
        var registry = PortableModuleRegistry.instance(); ModuleBridge bridge = registry.find(module);
        require(id() + ":registered", bridge != null, "Reload uses an actual registered bridge: " + module);
        Path path = FabricLoader.getInstance().getConfigDir().resolve("renderhud-portable").resolve(module + ".json");
        JsonObject disk = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
        JsonObject expected = disk.getAsJsonObject("settings").deepCopy();
        require(id() + ":disk-envelope", disk.get("schemaVersion").getAsInt() == 1
                        && disk.get("sourceId").getAsString().equals(bridge.sourceId()) && expected.equals(bridge.save()),
                "Web mutation already persisted the live owner codec; config SHA-256=" + hash(path));
        bridge.load(registry.defaults(module)); bridge.changed();
        bridge.load(expected.deepCopy()); bridge.changed(); menus.bridge().refresh();
        require(id() + ":roundtrip", expected.equals(bridge.save()), "Actual disk codec restored after loading constructed defaults");
        JsonObject receipt = new JsonObject(); receipt.addProperty("module", module); receipt.addProperty("configSha256", hash(path));
        receipt.addProperty("sourceId", bridge.sourceId()); receipt.addProperty("reload", "bridge.load(defaults), then bridge.load(disk.settings)");
        lastProbe = receipt;
    }

    private void evaluate(String expression) {
        WebOsrBackend web = menus.web();
        if (menus.error() != null) throw new IllegalStateException(menus.error());
        if (web == null || !web.isReady()) return;
        // WebOsrBackend awaits promises; polling never blocks the render/engine owner thread.
        evaluation = web.evaluate("(async()=>JSON.stringify(await (" + expression + ")))()");
    }

    private void capture() throws Exception {
        if (current.has("cosmeticSource")) {
            JsonObject probe = lastProbe != null && lastProbe.isJsonObject() ? lastProbe.getAsJsonObject().deepCopy() : new JsonObject();
            var nativePixels = CosmeticPixelEvidence.capture(menus, output, id(), current.get("cosmeticSource").getAsString());
            require(id() + ":native-frame", truth(nativePixels), GSON.toJson(nativePixels));
            probe.add("nativePixels", nativePixels); lastProbe = probe;
        }
        screenshotName = id() + ".png";
        if (!screenshotName.matches("[A-Za-z0-9_.-]+\\.png")) throw new IllegalArgumentException("Unsafe screenshot name");
        screenshot = new CompletableFuture<>();
        CompletableFuture<String> pending = screenshot;
        ScreenshotRecorder.saveScreenshot(output.toFile(), screenshotName, client.getFramebuffer(), text -> pending.complete(text.getString()));
    }

    private void collectScreenshot() throws Exception {
        String message = screenshot.join(); screenshot = null;
        Path path = output.resolve("screenshots").resolve(screenshotName);
        require(id() + ":png-written", Files.isRegularFile(path) && Files.size(path) > 0, message);
        var image = ImageIO.read(path.toFile());
        require(id() + ":png-framebuffer", image != null && image.getWidth() == client.getWindow().getFramebufferWidth()
                && image.getHeight() == client.getWindow().getFramebufferHeight(), "PNG dimensions match the actual Minecraft framebuffer");
        HashSet<Integer> colors = new HashSet<>();
        for (int y = 0; y < image.getHeight(); y += Math.max(1, image.getHeight() / 40))
            for (int x = 0; x < image.getWidth(); x += Math.max(1, image.getWidth() / 60)) colors.add(image.getRGB(x, y));
        require(id() + ":nonuniform", colors.size() >= 12, "Sampled framebuffer colors=" + colors.size());
        JsonObject item = new JsonObject(); item.addProperty("scene", id()); item.addProperty("file", "screenshots/" + screenshotName);
        item.addProperty("sha256", hash(path)); item.addProperty("width", image.getWidth()); item.addProperty("height", image.getHeight());
        item.addProperty("sampledColors", colors.size()); item.addProperty("source", "Minecraft ScreenshotRecorder + client.getFramebuffer()");
        item.addProperty("inputProvenance", "programmatic synthetic DOM/WebOSR/Screen input and host navigation");
        if (lastProbe != null) item.add("dom", lastProbe.deepCopy());
        screenshots.add(item); screenshotName = null;
        if (lastProbe != null && lastProbe.isJsonObject() && lastProbe.getAsJsonObject().has("passed"))
            require(id() + ":dom-scene", truth(lastProbe), GSON.toJson(lastProbe));
    }

    private void completeScene(Throwable error) throws Exception {
        JsonObject scene = new JsonObject(); scene.addProperty("id", id()); scene.addProperty("type", string(current, "type", "assert"));
        scene.addProperty("passed", error == null); scene.addProperty("elapsedMillis", (System.nanoTime() - stepStarted) / 1_000_000);
        scene.addProperty("inputProvenance", "programmatic; no physical-user-input claim");
        if (lastProbe != null) scene.add("result", lastProbe.deepCopy());
        if (error != null) { scene.addProperty("failure", error.toString()); fail(id(), error); }
        scenes.add(scene); current = null; evaluation = null; index++;
        System.out.println("WEB_RESTORATION_EVIDENCE_SCENE " + index + "/" + steps.size() + " " + scene.get("id").getAsString()
                + " passed=" + (error == null));
        // Pending screenshot writes are never detached from their callback. A capture timeout finishes the runner.
        if (screenshot != null) { fail("pending-screenshot", new IllegalStateException("Capture did not complete before scene failure")); beginFinish(); }
        write(false);
    }

    private void beginFinish() {
        if (finishing) return;
        finishing = true; finishStarted = System.nanoTime();
        if (stateSaved) restore();
        finishWhenSaved();
    }

    private void restore() {
        restoring("portable-module-values", () -> {
            List<String> errors = new ArrayList<>();
            for (ModuleState state : modules) {
                try {
                    // Loading an untouched owner can normalize its lazy runtime state. Only undo
                    // actual mutations, then compare every owner against both original snapshots.
                    if (!unchanged(state)) {
                        state.bridge.load(state.codec.deepCopy()); PortableSettings.load(state.bridge.settings(), state.fields.deepCopy());
                        state.bridge.enabled(state.enabled); state.bridge.changed();
                    }
                    if (!unchanged(state)) throw new IllegalStateException("Module restoration differs");
                } catch (Throwable failure) { errors.add(state.bridge.id() + ": " + failure); }
            }
            if (!errors.isEmpty()) throw new IllegalStateException("Restoration errors after attempting every owner: " + errors);
        });
        restoring("fps-runtime", () -> RenderHudClient.instance().applyAndSave(hudBefore));
        restoring("inventory-runtime", () -> {
            var runtime = InventoryPackRuntime.instance(); runtime.inventory().load(inventoryBefore); runtime.requestSave(); runtime.flush();
            if (!GSON.toJsonTree(inventoryBefore).equals(GSON.toJsonTree(runtime.inventory().save()))) throw new IllegalStateException("Inventory restoration differs");
        });
        restoring("theme-runtime", () -> {
            JsonArray args = new JsonArray(); args.add("selectTheme"); args.add(themeSelectionBefore);
            JsonElement response = menus.bridge().dispatch("homeTheme", args);
            if (response.isJsonObject() && response.getAsJsonObject().has("ok") && !response.getAsJsonObject().get("ok").getAsBoolean())
                throw new IllegalStateException("Theme restoration rejected");
            JsonObject restored = payload("homeTheme");
            if (!themeBefore.equals(restored.get("themeId").getAsString())
                    || restored.has("selection") && !themeSelectionBefore.equals(restored.get("selection").getAsString()))
                throw new IllegalStateException("Theme selection/automatic preference restoration differs");
        });
        restoring("language-options-window", () -> {
            boolean changedLanguage = !languageBefore.equals(client.options.language);
            client.options.language = languageBefore; client.getLanguageManager().setLanguage(languageBefore);
            client.options.getForceUnicodeFont().setValue(unicodeBefore); client.options.getGuiScale().setValue(guiScaleBefore);
            client.options.pauseOnLostFocus = pauseBefore;
            GLFW.glfwSetWindowSize(client.getWindow().getHandle(), windowWidthBefore, windowHeightBefore);
            client.onResolutionChanged(); menus.bridge().refresh();
            if (screenBefore != null) client.setScreen(screenBefore);
            if (changedLanguage) client.reloadResources();
        });
        restoring("exact-config-and-options-bytes", () -> {
            var globals = LunarGlobalSettingsPage.create();
            for (var setting : cosmeticSettingsBefore.entrySet()) if (!java.util.Objects.equals(setting.getValue(), globals.value(setting.getKey())))
                globals.update(setting.getKey(), dev.renderhud.menu.LunarGlobalSettingsCatalog.setting(setting.getKey()).encode(setting.getValue()));
            Path config = FabricLoader.getInstance().getConfigDir();
            if (Files.isDirectory(config)) try (var stream = Files.walk(config)) {
                for (Path file : stream.filter(Files::isRegularFile).toList()) if (!files.containsKey(file)) Files.delete(file);
            }
            for (var entry : files.entrySet()) {
                if (entry.getValue() == null) Files.deleteIfExists(entry.getKey());
                else { Files.createDirectories(entry.getKey().getParent()); Files.write(entry.getKey(), entry.getValue()); }
            }
            for (var entry : files.entrySet()) if (entry.getValue() == null ? Files.exists(entry.getKey())
                    : !Files.isRegularFile(entry.getKey()) || !Arrays.equals(entry.getValue(), Files.readAllBytes(entry.getKey())))
                throw new IllegalStateException("File restoration differs: " + entry.getKey().getFileName());
            menus.wardrobe().reload();
            if (!wardrobeBefore.equals(menus.wardrobe().state())) throw new IllegalStateException("Local wardrobe restoration differs");
        });
    }

    private static boolean unchanged(ModuleState state) {
        return state.codec.equals(state.bridge.save())
                && state.fields.equals(PortableSettings.save(state.bridge.settings()))
                && state.enabled == state.bridge.enabled();
    }

    private void restoring(String id, Checked action) {
        JsonObject item = new JsonObject(); item.addProperty("id", id);
        try { action.run(); item.addProperty("passed", true); }
        catch (Throwable error) { item.addProperty("passed", false); item.addProperty("failure", error.toString()); fail("restore:" + id, error); }
        restoration.add(item);
    }

    private void finishWhenSaved() {
        if (stopped) return;
        if (screenshot != null && !screenshot.isDone()) {
            if (System.nanoTime() - finishStarted < 15_000_000_000L) return;
            fail("screenshot-shutdown", new IllegalStateException("Screenshot callback did not finish within 15 seconds"));
        }
        stopped = true;
        try { if (outputOwned) write(true); } catch (Throwable error) { error.printStackTrace(); }
        System.out.println("WEB_RESTORATION_EVIDENCE_FINISH " + output + " failures=" + failures.size());
        if (!Boolean.getBoolean(PREFIX + "KeepOpen")) client.scheduleStop();
    }

    private void require(String id, boolean passed, String detail) {
        JsonObject item = new JsonObject(); item.addProperty("id", id); item.addProperty("scene", current == null ? "runner" : id());
        item.addProperty("passed", passed); item.addProperty("detail", detail); assertions.add(item);
        if (!passed) throw new AssertionError(id + ": " + detail);
    }

    private void fail(String location, Throwable error) {
        JsonObject item = new JsonObject(); item.addProperty("scene", location); item.addProperty("failure", error.toString()); failures.add(item);
        error.printStackTrace();
    }

    private void write(boolean finished) throws Exception {
        Files.createDirectories(output);
        JsonObject result = new JsonObject(); var loader = FabricLoader.getInstance();
        result.addProperty("schemaVersion", 1); result.addProperty("finished", finished);
        result.addProperty("passed", finished && prepared && stateSaved && steps != null && index == steps.size() && failures.isEmpty()
                && screenshots.size() >= number(plan, "minimumScreenshots", 1) && restoration.size() == 6);
        result.addProperty("artifactSha256", jarHash); result.addProperty("planSha256", planHash);
        result.addProperty("minecraft", loader.getModContainer("minecraft").map(mod -> mod.getMetadata().getVersion().getFriendlyString()).orElse("unknown"));
        result.addProperty("loader", loader.getModContainer("fabricloader").map(mod -> mod.getMetadata().getVersion().getFriendlyString()).orElse("unknown"));
        result.addProperty("runtimeNamespace", loader.getMappingResolver().getCurrentRuntimeNamespace());
        result.addProperty("development", loader.isDevelopmentEnvironment()); result.addProperty("java", System.getProperty("java.version"));
        result.addProperty("renderer", "existing MenuController WebOSR/Ultralight; no parallel engine");
        result.addProperty("output", output.toString()); result.addProperty("gameDir", client.runDirectory.getAbsolutePath());
        result.addProperty("started", Instant.now().minusMillis((System.nanoTime() - started) / 1_000_000).toString());
        result.addProperty("elapsedMillis", (System.nanoTime() - started) / 1_000_000); result.addProperty("completedScenes", index);
        result.addProperty("plannedScenes", steps == null ? 0 : steps.size()); result.addProperty("screenshotCount", screenshots.size());
        result.addProperty("syntheticInput", "Programmatic original DOM events, lunar bridge calls, WebOSR/Screen input and host navigation; no physical input");
        result.addProperty("pendingScreenshot", screenshot != null && !screenshot.isDone());
        result.add("scenes", scenes); result.add("assertions", assertions); result.add("failures", failures);
        result.add("screenshots", screenshots); result.add("sourceOriginals", originals); result.add("restoration", restoration);
        result.add("limitations", GSON.toJsonTree(List.of("UI evidence only: no full gameplay, multiplayer/authenticated services or original-runtime pixel parity claim",
                "PNG hash/dimensions/nonuniformity verify captured framebuffer bytes, not visual fidelity; evaluator must inspect screenshots",
                "Settings mutations are representative; accessible schema coverage is asserted separately from per-control rendering",
                "Exact config/options bytes and selected runtime values restored; transient original React UI/window sorting state lasts until process exit",
                "Resource reload completion is bounded by later plan waits; no physical mouse, keyboard or display capture claim")));
        Path temporary = output.resolve("result.json.tmp"); Files.writeString(temporary, GSON.toJson(result) + "\n", StandardCharsets.UTF_8);
        Files.move(temporary, output.resolve("result.json"), StandardCopyOption.REPLACE_EXISTING);
    }

    private String id() { return current == null ? "runner" : current.get("id").getAsString(); }
    private static boolean truth(JsonElement result) {
        if (result == null || result.isJsonNull()) return false;
        return result.isJsonPrimitive() && result.getAsJsonPrimitive().isBoolean() ? result.getAsBoolean()
                : result.isJsonObject() && result.getAsJsonObject().has("passed") && result.getAsJsonObject().get("passed").getAsBoolean();
    }
    private static long number(JsonObject object, String key, long fallback) { return object != null && object.has(key) ? object.get(key).getAsLong() : fallback; }
    private static String string(JsonObject object, String key, String fallback) { return object.has(key) ? object.get(key).getAsString() : fallback; }
    private static String hash(Path path) throws Exception { try (InputStream in = Files.newInputStream(path)) { return digest(in); } }
    private static String digest(InputStream in) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256"); byte[] buffer = new byte[65_536];
        for (int count; (count = in.read(buffer)) != -1;) sha.update(buffer, 0, count);
        return HexFormat.of().formatHex(sha.digest());
    }
    @FunctionalInterface private interface Checked { void run() throws Exception; }
    private record ModuleState(ModuleBridge bridge, JsonObject codec, JsonObject fields, boolean enabled) { }
}
