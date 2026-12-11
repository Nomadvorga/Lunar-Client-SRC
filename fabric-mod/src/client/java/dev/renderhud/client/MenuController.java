package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.cosmetics.render.CosmeticRenderRuntime;
import dev.renderhud.menu.BundledWebRuntime;
import dev.renderhud.menu.MenuBridge;
import dev.renderhud.menu.WebFrameColors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;

/** One embedded renderer for the client lifetime. All calls are on the Minecraft render thread. */
public final class MenuController implements AutoCloseable {
    private static final Logger LOG = LoggerFactory.getLogger("renderhud-menu");
    private static final Identifier TEXTURE = Identifier.of("renderhud", "web-menu");
    private final MinecraftClient client = MinecraftClient.getInstance();
    private record Action(Screen source, long generation, Runnable task) {}
    private final ConcurrentLinkedQueue<Action> actions = new ConcurrentLinkedQueue<>();
    private final Map<Integer, Long> cursors = new HashMap<>();
    private final MenuBridge bridge;
    private final MinecraftMenuHost host;
    private final CosmeticRenderRuntime cosmetics;
    private final CosmeticRenderRuntime.TextureSink cosmeticTextures = new CosmeticRenderRuntime.TextureSink() {
        public void update(String id, int width, int height, java.nio.ByteBuffer bottomUpBgra) {
            web.updateImageSource(id, width, height, bottomUpBgra);
        }
        public void remove(String id) { if (web != null) web.removeImageSource(id); }
        public void event(String name, JsonObject value) {
            if (!name.equals("gameTexture")) throw new IllegalArgumentException("Unknown cosmetic texture event: " + name);
            bridge.gameTexture(value.get("id").getAsString(), value.get("ready").getAsBoolean());
        }
    };
    private final RenderHudClient hud;
    private WebOsrBackend web;
    private NativeImageBackedTexture texture;
    private CompletableFuture<String> polling;
    private CompletableFuture<String> escaping;
    private long lastSequence = -1;
    private long lastRefresh;
    private long generation;
    private dev.renderhud.menu.NativeModuleSettings.Page pendingWaypointPage;
    private long waypointResetAcknowledgements;
    private int browserWidth, browserHeight;
    private boolean focused;
    private boolean markerWheelActive, markerWheelUnmounting, pendingMarkerWheelOpen;
    private long markerWheelReleaseTime;
    private CompletableFuture<String> markerWheelUnmounted;
    private String cursor = "POINTER";
    private String themeId = "";
    private Identifier panorama = Identifier.of("renderhud", "textures/menu/panorama");
    private String error;
    private MenuSmoke smoke;
    private final FrameProfile profile = Boolean.getBoolean("renderhud.menuProfile") ? new FrameProfile() : null;

    MenuController(RenderHudClient hud) {
        this.hud = hud;
        host = new MinecraftMenuHost(this, hud);
        bridge = new MenuBridge(host);
        cosmetics = CosmeticRenderRuntime.create(host.wardrobe());
        LunarGlobalSettingsPage.bindCosmeticRuntime(cosmetics);
        if (Boolean.getBoolean("renderhud.gameSmoke")) {
            smoke = new MenuSmoke(this);
        }
    }

    public static boolean supported() {
        return !Boolean.getBoolean("renderhud.vanillaMenu")
                && System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("windows")
                && java.util.Set.of("amd64", "x86_64").contains(System.getProperty("os.arch", ""));
    }

    public void open(boolean mainMenu) {
        if (!mainMenu) {
            openModBrowser();
            return;
        }
        client.setScreen(new LunarMenuScreen(this, mainMenu));
    }

    /** The Lunar MODS cards and their settings keep the translucent native presentation. */
    void openModBrowser() {
        generation++;
        escaping = null;
        openNativeModBrowser(client.currentScreen);
    }

    /** Explicit adapter route for the opt-in web contract evidence runner. */
    void openWebModBrowser() {
        // A new destination also supersedes Escape callbacks within the shared web screen.
        // Screen identity alone cannot distinguish these navigations.
        generation++;
        escaping = null;
        if (!supported() || error != null) {
            openNativeModBrowser(client.currentScreen);
            return;
        }
        if (!(client.currentScreen instanceof LunarMenuScreen))
            client.setScreen(LunarMenuScreen.mods(this, client.currentScreen));
        if (error == null) bridge.showMods();
    }

    /** Preserve the caller so Escape returns to the world or the original web home. */
    void openNativeModBrowser(Screen parent) {
        LunarModsScreen[] screen = new LunarModsScreen[1];
        screen[0] = new LunarModsScreen(parent,
                () -> client.setScreen(parent instanceof HudEditorScreen
                        ? parent : new HudEditorScreen(RenderHudClient.instance(), screen[0])),
                id -> RenderHudClient.instance().openNativeModuleSettings(id, screen[0]));
        client.setScreen(screen[0]);
    }

    void openWebModuleSettings(String id) {
        openWebModBrowser();
        if (error == null) {
            try {
                bridge.showModuleSettings(id);
            } catch (IllegalArgumentException unavailable) {
                RenderHudClient.instance().openNativeModuleSettings(id, client.currentScreen);
            }
        }
    }

    void openWaypoints(Screen parent, dev.renderhud.menu.NativeModuleSettings.Page page) {
        generation++;
        escaping = null;
        host.waypointEntry(page instanceof dev.renderhud.deobfuscated.navigation.WaypointCatalogModel.EditorPage editor
                ? editor.snapshot() : null);
        client.setScreen(LunarMenuScreen.waypoints(this, parent, page));
    }
    void leaveWaypoints() { host.leaveWaypoints(); }

    void openMarkerWheel(Screen parent) {
        wheelTrace("open");
        if (markerWheelActive) return;
        generation++;
        escaping = null;
        markerWheelActive = true;
        markerWheelUnmounting = false;
        host.markerWheel.cancelled();
        client.setScreen(LunarMenuScreen.markerWheel(this, parent));
    }
    boolean markerWheelActive() { return markerWheelActive; }
    void markerWheelTick() {
        if (!markerWheelActive || pendingMarkerWheelOpen) return;
        if (!markerWheelUnmounting && !dev.renderhud.deobfuscated.navigation.NavigationModules.markerKeyDown())
            host.markerWheel.released(this::unmountMarkerWheel);
        // React has no mark callback over the empty center. Let its cleanup and the native
        // command queue drain after the router acknowledges the empty route before closing.
        if (markerWheelUnmounting && markerWheelUnmounted != null && markerWheelUnmounted.isDone()
                && "true".equals(markerWheelUnmounted.join())) finishMarkerWheel();
        if (markerWheelUnmounting && System.nanoTime() - markerWheelReleaseTime > 5_000_000_000L) finishMarkerWheel();
    }
    void unmountMarkerWheel() {
        if (!markerWheelActive || markerWheelUnmounting) return;
        markerWheelUnmounting = true;
        markerWheelReleaseTime = System.nanoTime();
        drainMarkerWheel();
    }
    private void drainMarkerWheel() {
        wheelTrace("drain");
        bridge.unmountStandaloneRoute();
        // A route acknowledgement can precede passive React cleanup, and navigating to
        // an already empty route produces no new acknowledgement. Observe the actual
        // component removal, then let its effects and native callbacks drain while
        // the previous session still owns them (or is inactive on re-entry).
        // The frozen React 18 scheduler defers passive cleanup. DOM removal alone
        // does not drain polling commands; wait for their native replies as well.
        markerWheelUnmounted = web == null ? CompletableFuture.completedFuture("true") : web.evaluate(
                "new Promise(resolve=>{function check(){if(document.querySelector('.segment-hover')){"
                        + "requestAnimationFrame(check);return;}requestAnimationFrame(()=>requestAnimationFrame("
                        + "()=>setTimeout(()=>setTimeout(()=>{if(document.querySelector('.segment-hover')"
                        + "||renderhudBridge.pendingCount){requestAnimationFrame(check);return;}resolve(true);},0),0)));}"
                        + "requestAnimationFrame(check);})");
    }
    void finishMarkerWheel() {
        wheelTrace("finish");
        if (!markerWheelActive) return;
        enqueue(() -> { if (client.currentScreen instanceof LunarMenuScreen screen) screen.close(); });
    }
    void cancelMarkerWheel() {
        wheelTrace("cancel");
        markerWheelActive = false;
        markerWheelUnmounting = false;
        pendingMarkerWheelOpen = false;
        markerWheelUnmounted = null;
        host.markerWheel.cancelled();
        bridge.unmountStandaloneRoute();
    }

    private void wheelTrace(String action) {
        if (Boolean.getBoolean("renderhud.evidence.wheelTrace")) System.out.println("WHEEL_MENU " + action
                + " active=" + markerWheelActive + " unmounting=" + markerWheelUnmounting + " pending=" + pendingMarkerWheelOpen
                + " generation=" + generation + " route=" + bridge.route() + " ack=" + bridge.acknowledgedRoute());
    }

    private void waypointRoute(dev.renderhud.menu.NativeModuleSettings.Page page) {
        if (page instanceof dev.renderhud.deobfuscated.navigation.WaypointCatalogModel.EditorPage editor) {
            var draft = editor.snapshot();
            JsonObject reference = null;
            if (editor.original() != null) {
                var original = editor.original(); reference = new JsonObject();
                reference.addProperty("server", original.server); reference.addProperty("world", original.world);
                reference.addProperty("name", original.name);
            }
            JsonObject location = new JsonObject();
            location.addProperty("x", draft.location.x()); location.addProperty("y", draft.location.y()); location.addProperty("z", draft.location.z());
            JsonObject world = new JsonObject(); world.addProperty("name", draft.world); location.add("world", world);
            bridge.showWaypoint(reference, location);
        } else bridge.showNavigator(dev.renderhud.deobfuscated.navigation.NavigationModules.waypointHost().settings().enabled);
    }

    void confirmWaypointDelete(JsonObject reference) {
        Screen source = client.currentScreen;
        enqueue(() -> {
            var args = new JsonArray();
            args.add(reference.get("server")); args.add(reference.get("world")); args.add(reference.get("name"));
            Runnable remove = () -> {
                host.webResult("waypoints", "deleteWaypoint", args);
                if (source instanceof LunarMenuScreen screen) screen.close();
            };
            if (!dev.renderhud.deobfuscated.navigation.NavigationModules.waypointHost().settings().confirmDelete) { remove.run(); return; }
            client.setScreen(new net.minecraft.client.gui.screen.ConfirmScreen(accepted -> {
                client.setScreen(source);
                if (accepted) {
                    try { remove.run(); }
                    catch (RuntimeException failure) { LOG.warn("Waypoint deletion failed", failure); }
                }
            }, net.minecraft.text.Text.literal("Delete Waypoint"), net.minecraft.text.Text.literal("Delete " + reference.get("name").getAsString() + "?")));
        });
    }

    void enter(boolean mainMenu, boolean language) {
        enter(mainMenu, language, null);
    }
    void enter(boolean mainMenu, boolean language, dev.renderhud.menu.NativeModuleSettings.Page waypointPage) {
        try {
            if (error != null) return;
            hud.setWebKeybindsAllowed(true);
            // Set the initial route before serializing bootstrap; subsequent re-entry only resumes.
            if (markerWheelActive) {
                // A previous wheel can still have a React cleanup callback in the shared
                // document. Drain its unmount while the native callback owner is inactive.
                if (web != null) {
                    pendingMarkerWheelOpen = true;
                    web.mouseMove(-100000, -100000, 0);
                    drainMarkerWheel();
                } else { host.markerWheel.opened(); bridge.showMarkerWheel(); }
            }
            else if (waypointPage != null && web != null && bridge.route().equals("/configure_waypoint")) {
                pendingWaypointPage = waypointPage;
                waypointResetAcknowledgements = bridge.routeAcknowledgements();
                bridge.resetWaypointRoute();
            } else if (waypointPage != null) waypointRoute(waypointPage);
            else if (language) bridge.showLanguage(); else if (mainMenu) bridge.showHome(); else bridge.showMods();
            updateTheme();
            if (web == null) {
                if (!supported()) throw new UnsupportedOperationException("WebOSR requires Windows x64");
                Path runtime;
                try (var in = getClass().getResourceAsStream("/assets/renderhud/web/runtime.zip")) {
                    runtime = BundledWebRuntime.install(in, FabricLoader.getInstance().getGameDir().resolve("renderhud-cache"));
                }
                cosmetics.uiRoot(runtime.resolve("ui"));
                size();
                String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";\n" + adapters();
                web = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, browserWidth, browserHeight,
                        new WebOsrBackend.MessageListener() {
                            public String onMessage(String name, java.util.List<String> arguments) { return bridge.dispatchNative(name, arguments); }
                            public void onLog(String level, String message) {
                                // No JS payloads or account state are written to logs.
                                if (level.equals("ERROR") || level.equals("Error")) LOG.warn("Web renderer: {}", message);
                            }
                            public void onCursor(String next) { cursor = next; if (focused) applyCursor(); }
                            public void onLoad(boolean ready, String url, String error) {
                                if (!ready) { cosmetics.clearModels(); polling = null; }
                            }
                            public String readClipboard() { return client.keyboard.getClipboard(); }
                            public void writeClipboard(String text) { client.keyboard.setClipboard(text); }
                        });
                LOG.info("Original WebOSR menu initialized, {}x{}", browserWidth, browserHeight);
            }
            resume();
        } catch (Exception | LinkageError failure) { fail(failure); }
    }

    /** Compatibility additions are separate resources; the frozen original bundle stays untouched. */
    private String adapters() throws IOException {
        StringBuilder javascript = new StringBuilder(resource("bridge.js", true));
        for (String name : new String[]{"settings-compat.js", "waypoints-compat.js", "presentation.js"}) {
            String script = resource(name, false);
            if (script != null) javascript.append("\n;\n").append(script);
        }
        String css = resource("presentation.css", false);
        if (css != null) javascript.append("\n;(function(){function install(){if(document.getElementById('renderhud-presentation'))return;"
                + "var style=document.createElement('style');style.id='renderhud-presentation';style.textContent=")
                .append(new JsonPrimitive(css)).append(";document.head.appendChild(style);}"
                        + "if(document.head)install();else document.addEventListener('DOMContentLoaded',install,{once:true});})();\n");
        return javascript.toString();
    }

    private String resource(String name, boolean required) throws IOException {
        try (var in = getClass().getResourceAsStream("/assets/renderhud/web/" + name)) {
            if (in != null) return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            if (required) throw new IOException("Missing game UI bridge: " + name);
            return null;
        }
    }

    void resume() {
        try {
            resize();
            syncFocus();
        } catch (Exception | LinkageError failure) { fail(failure); }
    }

    private void size() {
        // Lunar's web scale is independent from Minecraft's GUI scale. Keep native framebuffer pixels.
        browserWidth = Math.max(1, client.getWindow().getFramebufferWidth());
        browserHeight = Math.max(1, client.getWindow().getFramebufferHeight());
        double ratio = Math.min(1, Math.sqrt(8_294_400.0 / ((double) browserWidth * browserHeight)));
        browserWidth = Math.max(1, (int) (browserWidth * ratio));
        browserHeight = Math.max(1, (int) (browserHeight * ratio));
    }

    void resize() {
        int previousWidth = browserWidth, previousHeight = browserHeight;
        size();
        if (web != null && error == null && (browserWidth != previousWidth || browserHeight != previousHeight)) web.resize(browserWidth, browserHeight);
    }

    void syncFocus() {
        boolean next = client.currentScreen instanceof LunarMenuScreen && client.isWindowFocused();
        if (web != null && error == null && focused != next) {
            web.setFocus(next);
            focused = next;
            if (focused) applyCursor(); else resetCursor();
        }
    }

    void leave() {
        if (web != null && error == null) web.setFocus(false);
        focused = false;
        cosmetics.mouseButton(0, false, 0, 0);
        generation++;
        polling = null;
        escaping = null;
        pendingWaypointPage = null;
        hud.setWebKeybindsAllowed(true);
        resetCursor();
    }

    void enqueue(Runnable action) {
        Screen source = client.currentScreen instanceof LunarMenuScreen ? client.currentScreen : null;
        actions.add(new Action(source, generation, action));
    }

    void runActions() {
        // Only the current batch runs: a screen transition cannot recursively drain new navigation.
        int count = Math.min(64, actions.size());
        for (int i = 0; i < count; i++) {
            Action action = actions.poll();
            if (action == null) break;
            if (action.source != null && (client.currentScreen != action.source || action.generation != generation)) continue;
            try { action.task.run(); }
            catch (RuntimeException failure) { LOG.error("Deferred menu action failed", failure); }
        }
    }
    void smokeTick() { if (smoke != null) smoke.tick(); }

    void escape(LunarMenuScreen screen) {
        if (escaping != null && !escaping.isDone()) return;
        if (web == null || error != null || !web.isReady()) {
            if (!bridge.handleEscape()) screen.closeFromEscape();
            return;
        }
        // Feature detail and native JS popovers get first refusal; never block the render thread.
        long sourceGeneration = generation;
        escaping = web.evaluate("(function(){var c=window.renderhudSettingsCompat;"
                + "return c&&typeof c.handleEscape==='function'?c.handleEscape():false;})()");
        escaping.whenComplete((handled, failure) -> actions.add(new Action(screen, sourceGeneration, () -> {
            if (!"true".equals(handled) && !bridge.handleEscape()) screen.closeFromEscape();
        })));
    }

    void render(DrawContext context, int width, int height) {
        if (web == null || error != null) return;
        long started = profile == null ? 0 : System.nanoTime();
        try {
            if (profile != null) profile.begin(started);
            syncFocus();
            if (cosmetics.modelCount() > 0) {
                context.draw();
                cosmetics.renderPreviews(cosmeticTextures);
            }
            if (profile == null) web.update();
            else {
                WebOsrBackend.UpdateTiming timing = web.updateProfiled();
                profile.record(0, timing.nativeIterationNanos());
                profile.record(1, timing.callbackNanos());
                profile.callbacksDelivered += timing.callbacksDelivered();
            }
            if (web.loadError().isPresent()) throw new IllegalStateException("Web document failed to load");
            long bridgeStarted = profile == null ? 0 : System.nanoTime();
            if (web.isReady()) {
                pollCommands();
                if (pendingMarkerWheelOpen && markerWheelUnmounted != null && markerWheelUnmounted.isDone()
                        && "true".equals(markerWheelUnmounted.join())) {
                    wheelTrace("activate");
                    pendingMarkerWheelOpen = false;
                    markerWheelUnmounted = null;
                    host.markerWheel.opened();
                    bridge.showMarkerWheel();
                }
                if (pendingWaypointPage != null && bridge.routeAcknowledgements() > waypointResetAcknowledgements
                        && "/".equals(bridge.acknowledgedRoute())) {
                    var destination = pendingWaypointPage;
                    pendingWaypointPage = null;
                    waypointRoute(destination);
                }
                long now = System.nanoTime();
                if (now - lastRefresh > 100_000_000) {
                    bridge.refreshActive();
                    updateTheme();
                    lastRefresh = now;
                    if (profile != null) profile.record(3, System.nanoTime() - now);
                }
                JsonArray events = bridge.drainEvents();
                if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
            }
            if (profile != null) profile.record(2, System.nanoTime() - bridgeStarted);
            long transferStarted = profile == null ? 0 : System.nanoTime();
            web.visitFrame(lastSequence, frame -> { context.draw(); upload(frame); });
            if (profile != null) profile.record(4, System.nanoTime() - transferStarted);
            long drawStarted = profile == null ? 0 : System.nanoTime();
            if (texture != null) {
                // A resize can briefly retain the previous frame; use its actual UV extent.
                int frameWidth = texture.getImage().getWidth(), frameHeight = texture.getImage().getHeight();
                context.draw();
                context.drawTexture(RenderLayer::getGuiTextured, TEXTURE,
                        0, 0, 0, 0, width, height, frameWidth, frameHeight, frameWidth, frameHeight);
                context.draw();
            }
            if (profile != null) profile.record(7, System.nanoTime() - drawStarted);
            if (smoke != null) smoke.rendered(context);
        } catch (Exception | LinkageError failure) { fail(failure); }
        finally { if (profile != null) profile.finish(started, browserWidth, browserHeight); }
    }

    private void pollCommands() {
        if (polling != null && polling.isDone()) {
            String json = polling.join();
            polling = null;
            if (json != null) {
                JsonArray commands = JsonParser.parseString(json).getAsJsonArray();
                if (commands.size() > 4096) throw new IllegalStateException("Oversized UI command queue");
                for (JsonElement command : commands) {
                    var reply = bridge.dispatchCommand(command.getAsJsonObject());
                    web.evaluateNoResult("renderhudBridge.respond(" + reply + ");");
                }
            }
        }
        if (polling == null) polling = web.evaluate("renderhudBridge.drain()");
    }

    private void upload(WebOsrBackend.FrameView frame) {
        if (frame.sequence() == lastSequence) return;
        if (texture == null || texture.getImage().getWidth() != frame.width() || texture.getImage().getHeight() != frame.height()) {
            if (texture != null) client.getTextureManager().destroyTexture(TEXTURE);
            texture = new NativeImageBackedTexture(frame.width(), frame.height(), true);
            texture.setFilter(true, false);
            texture.setClamp(true);
            client.getTextureManager().registerTexture(TEXTURE, texture);
        }
        // Minecraft's GUI uses straight alpha; original WebOSR surfaces are premultiplied BGRA.
        // NativeImage.apply validates once and writes through its native IntBuffer in row order.
        long conversionStarted = profile == null ? 0 : System.nanoTime();
        texture.getImage().apply(WebFrameColors.argbPixels(frame.bgra(), frame.width(), frame.height(), frame.rowBytes()));
        if (profile != null) profile.record(5, System.nanoTime() - conversionStarted);
        // Use Minecraft's complete upload path: it configures unpack/skip state and GL bookkeeping.
        long uploadStarted = profile == null ? 0 : System.nanoTime();
        texture.upload();
        if (profile != null) profile.record(6, System.nanoTime() - uploadStarted);
        lastSequence = frame.sequence();
    }

    /** Call after warmup / scene setup to start a clean opt-in capture on the render thread. */
    void resetFrameProfile() { if (profile != null) profile.reset(); }

    /** Snapshot does not reset the capture and is intended to run after the measured frames. */
    JsonObject frameProfileSnapshot() {
        JsonObject result = profile == null ? new JsonObject() : profile.snapshot();
        result.addProperty("enabled", profile != null);
        result.addProperty("framebufferWidth", browserWidth);
        result.addProperty("framebufferHeight", browserHeight);
        result.addProperty("themeId", themeId);
        result.addProperty("route", bridge.route());
        result.addProperty("overlay", bridge.overlay());
        return result;
    }

    /** Opt-in CPU/driver timings. Percentiles are exact for captures up to 65,536 samples/stage. */
    static final class FrameProfile {
        private static final String[] STAGES = {"nativeIteration", "nativeCallbacks", "bridge", "refresh",
                "frameTransfer", "conversion", "textureUpload", "draw", "renderTotal", "frameInterval"};
        private final Samples[] samples = new Samples[STAGES.length];
        private long captureStarted = System.nanoTime();
        private long previousFrame;
        private long lastLog;
        private long callbacksDelivered;

        FrameProfile() { for (int i = 0; i < samples.length; i++) samples[i] = new Samples(); }

        void begin(long started) {
            if (previousFrame != 0) record(9, started - previousFrame);
            previousFrame = started;
        }

        void record(int stage, long nanos) { samples[stage].add(nanos); }

        void reset() {
            for (Samples stage : samples) stage.reset();
            callbacksDelivered = 0;
            previousFrame = 0;
            lastLog = captureStarted = System.nanoTime();
        }

        void finish(long started, int width, int height) {
            long now = System.nanoTime();
            record(8, now - started);
            if (lastLog == 0) lastLog = started;
            if (now - lastLog >= 5_000_000_000L) {
                // Keep the accumulated capture intact for the machine-readable evidence snapshot.
                LOG.info("Menu profile {}x{} frames={} CPU mean/max={} / {}ms frame interval mean={}ms; JSON via frameProfileSnapshot()",
                        width, height, samples[8].count, samples[8].meanMs(), samples[8].maximum / 1e6, samples[9].meanMs());
                lastLog = now;
            }
        }

        JsonObject snapshot() {
            JsonObject result = new JsonObject();
            result.addProperty("captureDurationMs", (System.nanoTime() - captureStarted) / 1e6);
            result.addProperty("renderedFrames", samples[8].count);
            result.addProperty("uploadedFrames", samples[6].count);
            result.addProperty("callbacksDelivered", callbacksDelivered);
            result.addProperty("meanFrameRate", samples[9].sum == 0 ? 0 : samples[9].count * 1e9 / samples[9].sum);
            result.addProperty("timingBoundary", "CPU/driver wall time; frameInterval is menu render start-to-start; GPU execution is not measured");
            result.addProperty("nativeIterationBoundary", "Original invokeIteration combines native update, software render and TextureHandler upload");
            result.addProperty("nestedStages", "refresh is within bridge; conversion and textureUpload are within frameTransfer; renderTotal includes all stages and the smoke hook");
            JsonObject stages = new JsonObject();
            for (int i = 0; i < STAGES.length; i++) stages.add(STAGES[i], samples[i].json());
            result.add("stages", stages);
            return result;
        }

        private static final class Samples {
            private static final int LIMIT = 65_536;
            private long[] values = new long[128];
            private int stored;
            private long count, sum, maximum, over16, over33;
            private long minimum = Long.MAX_VALUE;

            void add(long nanos) {
                if (stored < LIMIT) {
                    if (stored == values.length) values = java.util.Arrays.copyOf(values, Math.min(LIMIT, values.length * 2));
                    values[stored++] = nanos;
                }
                count++;
                sum += nanos;
                maximum = Math.max(maximum, nanos);
                minimum = Math.min(minimum, nanos);
                if (nanos > 16_666_667L) over16++;
                if (nanos > 33_333_333L) over33++;
            }

            void reset() {
                stored = 0;
                count = sum = maximum = over16 = over33 = 0;
                minimum = Long.MAX_VALUE;
            }

            double meanMs() { return count == 0 ? 0 : sum / (count * 1e6); }

            JsonObject json() {
                long[] sorted = java.util.Arrays.copyOf(values, stored);
                java.util.Arrays.sort(sorted);
                JsonObject result = new JsonObject();
                result.addProperty("count", count);
                result.addProperty("totalMs", sum / 1e6);
                result.addProperty("minMs", count == 0 ? 0 : minimum / 1e6);
                result.addProperty("meanMs", meanMs());
                result.addProperty("p50Ms", percentile(sorted, 0.50));
                result.addProperty("p95Ms", percentile(sorted, 0.95));
                result.addProperty("p99Ms", percentile(sorted, 0.99));
                result.addProperty("maxMs", maximum / 1e6);
                result.addProperty("over16_67Ms", over16);
                result.addProperty("over33_33Ms", over33);
                result.addProperty("percentileSamples", stored);
                result.addProperty("percentilesTruncated", count > stored);
                return result;
            }

            private static double percentile(long[] sorted, double fraction) {
                return sorted.length == 0 ? 0 : sorted[(int) Math.ceil(sorted.length * fraction) - 1] / 1e6;
            }
        }
    }

    public WebOsrBackend web() { return error == null ? web : null; }
    String themeId() { return themeId; }
    Identifier panorama() { return panorama; }
    int x(double mouseX, int screenWidth) { return (int) Math.floor(mouseX * browserWidth / Math.max(1, screenWidth)); }
    int y(double mouseY, int screenHeight) { return (int) Math.floor(mouseY * browserHeight / Math.max(1, screenHeight)); }
    public String error() { return error; }
    public MenuBridge bridge() { return bridge; }
    JsonElement cosmeticCommand(String method, JsonArray arguments) { return cosmetics.modelAction(method, arguments); }
    void previewMouseMove(double x, double y) { cosmetics.mouseMove(x, y); }
    void previewMouseButton(int button, boolean pressed, double x, double y) { cosmetics.mouseButton(button, pressed, x, y); }
    void previewScroll(double vertical) { cosmetics.scroll(vertical); }
    dev.renderhud.cosmetics.wardrobe.LocalWardrobe wardrobe() { return host.wardrobe(); }
    JsonObject cosmeticSnapshot() {
        var result = new JsonObject();
        result.addProperty("modelCount", cosmetics.modelCount());
        result.add("models", cosmetics.modelPayloads());
        result.add("equipped", host.wardrobe().equipped());
        var sources = new JsonArray();
        if (web != null) web.imageSourceIds().forEach(sources::add);
        result.add("imageSources", sources);
        var boundaries = new JsonObject();
        cosmetics.supportBoundaries().forEach((id, reason) -> boundaries.addProperty(Integer.toString(id), reason));
        result.add("supportBoundaries", boundaries);
        return result;
    }

    private void updateTheme() {
        JsonObject selected = bridge.homeTheme();
        themeId = selected.get("themeId").getAsString();
        JsonArray faces = selected.getAsJsonArray("panorama");
        String first = faces.get(0).getAsString();
        String root = "/backgrounds/", suffix = "_0.png";
        if (faces.size() != 6 || !first.startsWith(root) || !first.endsWith(suffix))
            throw new IllegalStateException("Invalid local panorama");
        String prefix = first.substring(root.length(), first.length() - suffix.length());
        if (!prefix.matches("(?:[a-z0-9_]+/)?panorama")) throw new IllegalStateException("Invalid local panorama prefix");
        for (int face = 0; face < 6; face++)
            if (!faces.get(face).getAsString().equals(root + prefix + "_" + face + ".png"))
                throw new IllegalStateException("Invalid local panorama face order");
        // Logical theme IDs and texture directories differ: original lunar uses the root faces.
        panorama = Identifier.of("renderhud", "textures/menu/" + prefix);
    }
    private void fail(Throwable failure) {
        if (web != null) {
            try { web.setFocus(false); }
            catch (RuntimeException | LinkageError blurFailure) { failure.addSuppressed(blurFailure); }
        }
        error = "Embedded menu could not start (" + failure.getClass().getSimpleName() + "). See the game log. F10: vanilla menu.";
        focused = false;
        hud.setWebKeybindsAllowed(true);
        resetCursor();
        LOG.error("Original embedded menu failed; vanilla escape remains available", failure);
    }

    private void applyCursor() {
        long window = client.getWindow().getHandle();
        if (cursor.equals("NONE")) {
            GLFW.glfwSetInputMode(window, GLFW.GLFW_CURSOR, GLFW.GLFW_CURSOR_HIDDEN);
            return;
        }
        int shape = switch (cursor) {
            case "HAND", "GRAB", "GRABBING" -> GLFW.GLFW_HAND_CURSOR;
            case "I_BEAM", "VERTICAL_TEXT" -> GLFW.GLFW_IBEAM_CURSOR;
            case "CROSS", "CELL" -> GLFW.GLFW_CROSSHAIR_CURSOR;
            case "NORTH_RESIZE", "SOUTH_RESIZE", "NORTH_SOUTH_RESIZE", "ROW_RESIZE" -> GLFW.GLFW_VRESIZE_CURSOR;
            case "EAST_RESIZE", "WEST_RESIZE", "EAST_WEST_RESIZE", "COLUMN_RESIZE" -> GLFW.GLFW_HRESIZE_CURSOR;
            default -> GLFW.GLFW_ARROW_CURSOR;
        };
        long handle = cursors.computeIfAbsent(shape, GLFW::glfwCreateStandardCursor);
        GLFW.glfwSetInputMode(window, GLFW.GLFW_CURSOR, GLFW.GLFW_CURSOR_NORMAL);
        GLFW.glfwSetCursor(window, handle);
    }

    private void resetCursor() {
        long window = client.getWindow().getHandle();
        GLFW.glfwSetCursor(window, 0);
        if (!client.mouse.isCursorLocked()) GLFW.glfwSetInputMode(window, GLFW.GLFW_CURSOR, GLFW.GLFW_CURSOR_NORMAL);
    }

    @Override public void close() {
        // This original native build can fail-fast while destroying a live page during Minecraft
        // shutdown. Its engine is process-lifetime; stop using it and let process exit reclaim JNI.
        // Never destroy/recreate it between screens.
        leave();
        cosmetics.close();
        if (texture != null) client.getTextureManager().destroyTexture(TEXTURE);
        texture = null;
        for (long handle : cursors.values()) if (handle != 0) GLFW.glfwDestroyCursor(handle);
        cursors.clear();
        actions.clear();
    }
}
