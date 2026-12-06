package dev.renderhud.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.menu.BundledWebRuntime;
import dev.renderhud.menu.MenuBridge;
import dev.renderhud.menu.WebFrameColors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

/** One embedded renderer for the client lifetime. All calls are on the Minecraft render thread. */
public final class MenuController implements AutoCloseable {
    private static final Logger LOG = LoggerFactory.getLogger("renderhud-menu");
    private static final Identifier TEXTURE = Identifier.of("renderhud", "web-menu");
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final ArrayDeque<Runnable> actions = new ArrayDeque<>();
    private final MenuBridge bridge;
    private WebOsrBackend web;
    private NativeImageBackedTexture texture;
    private CompletableFuture<String> polling;
    private long lastSequence = -1;
    private long lastRefresh;
    private int browserWidth, browserHeight;
    private boolean home = true;
    private String error;
    private MenuSmoke smoke;

    MenuController(RenderHudClient hud) {
        bridge = new MenuBridge(new MinecraftMenuHost(this, hud));
        if (Boolean.getBoolean("renderhud.gameSmoke")) {
            smoke = new MenuSmoke(this);
        }
    }

    public static boolean supported() {
        return !Boolean.getBoolean("renderhud.vanillaMenu")
                && System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("windows")
                && java.util.Set.of("amd64", "x86_64").contains(System.getProperty("os.arch", ""));
    }

    public void open(boolean mainMenu) { client.setScreen(new LunarMenuScreen(this, mainMenu)); }
    void openModBrowser() {
        var parent = client.currentScreen;
        LunarModsScreen[] screen = new LunarModsScreen[1];
        screen[0] = new LunarModsScreen(parent,
                () -> client.setScreen(new HudEditorScreen(RenderHudClient.instance(), screen[0])),
                id -> screen[0].openModuleSettings(
                        NativeModuleSettingsPages.create(id, RenderHudClient.instance())));
        client.setScreen(screen[0]);
    }

    /** Opens the browser and, when the module has a native page, its settings; otherwise the browser stays. */
    void openModuleSettings(String id) {
        if (dev.renderhud.deobfuscated.PortableModuleRegistry.instance().find(id) != null
                || dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog.nativeModule(id) != null) {
            RenderHudClient.instance().openModuleSettings(id, client.currentScreen);
            return;
        }
        openModBrowser();
        if (client.currentScreen instanceof LunarModsScreen screen) {
            try {
                screen.openModuleSettings(NativeModuleSettingsPages.create(id, RenderHudClient.instance()));
            } catch (IllegalArgumentException noNativePage) {
                LOG.debug("No native settings page for {}", id);
            }
        }
    }

    void enter(boolean mainMenu, boolean language) {
        home = mainMenu;
        try {
            if (error != null) return;
            if (web == null) {
                Path runtime;
                try (var in = getClass().getResourceAsStream("/assets/renderhud/web/runtime.zip")) {
                    runtime = BundledWebRuntime.install(in, FabricLoader.getInstance().getGameDir().resolve("renderhud-cache"));
                }
                String adapter;
                try (var in = getClass().getResourceAsStream("/assets/renderhud/web/bridge.js")) {
                    if (in == null) throw new IOException("Missing game UI bridge");
                    adapter = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                }
                size();
                String bootstrap = "window.renderhudBridgeBootstrap=" + bridge.bootstrap() + ";\n" + adapter;
                web = WebOsrBackend.initialize(runtime, runtime.resolve("ui"), bootstrap, browserWidth, browserHeight,
                        new WebOsrBackend.MessageListener() {
                            public String onMessage(String name, java.util.List<String> arguments) { return bridge.dispatchNative(name, arguments); }
                            public void onLog(String level, String message) {
                                // No JS payloads or account state are written to logs.
                                if (level.equals("ERROR") || level.equals("Error")) LOG.warn("Web renderer: {}", message);
                            }
                        });
                LOG.info("Original WebOSR menu initialized, {}x{}", browserWidth, browserHeight);
            } else resize();
            web.setFocus(true);
            if (language) bridge.showLanguage(); else if (home) bridge.showHome(); else bridge.showHudSettings();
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
        if (web != null && (browserWidth != previousWidth || browserHeight != previousHeight)) web.resize(browserWidth, browserHeight);
    }

    void leave() { if (web != null && error == null) web.setFocus(false); }
    void enqueue(Runnable action) { actions.add(action); }
    void runActions() {
        for (int i = 0; i < 64 && !actions.isEmpty(); i++) actions.remove().run();
    }
    void smokeTick() { if (smoke != null) smoke.tick(); }

    void render(DrawContext context, int width, int height) {
        if (web == null || error != null) return;
        try {
            web.update();
            if (web.loadError().isPresent()) throw new IllegalStateException("Web document failed to load");
            if (web.isReady()) {
                pollCommands();
                long now = System.nanoTime();
                if (now - lastRefresh > 100_000_000) { bridge.refresh(); lastRefresh = now; }
                JsonArray events = bridge.drainEvents();
                if (!events.isEmpty()) web.evaluateNoResult("renderhudBridge.acceptEvents(" + events + ");");
            }
            web.copyFrame().ifPresent(this::upload);
            if (texture != null) context.drawTexture(RenderLayer::getGuiTextured, TEXTURE,
                    0, 0, 0, 0, width, height, browserWidth, browserHeight, browserWidth, browserHeight);
            if (smoke != null) smoke.rendered(context);
        } catch (Exception | LinkageError failure) { fail(failure); }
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

    private void upload(WebOsrBackend.PixelFrame frame) {
        if (frame.sequence() == lastSequence) return;
        if (texture == null || texture.getImage().getWidth() != frame.width() || texture.getImage().getHeight() != frame.height()) {
            if (texture != null) client.getTextureManager().destroyTexture(TEXTURE);
            texture = new NativeImageBackedTexture(frame.width(), frame.height(), true);
            texture.setFilter(true, false);
            texture.setClamp(true);
            client.getTextureManager().registerTexture(TEXTURE, texture);
            texture.upload();
        }
        // Minecraft's GUI uses straight alpha; original WebOSR surfaces are premultiplied BGRA.
        ByteBuffer input = frame.bgra().order(ByteOrder.LITTLE_ENDIAN);
        for (int y = 0; y < frame.height(); y++) for (int x = 0; x < frame.width(); x++) {
            texture.getImage().setColorArgb(x, y, WebFrameColors.straightArgb(input.getInt(y * frame.rowBytes() + x * 4)));
        }
        // Use Minecraft's complete upload path: it configures unpack/skip state and GL bookkeeping.
        texture.upload();
        lastSequence = frame.sequence();
    }

    WebOsrBackend web() { return error == null ? web : null; }
    int x(double mouseX, int screenWidth) { return (int) (mouseX * browserWidth / screenWidth); }
    int y(double mouseY, int screenHeight) { return (int) (mouseY * browserHeight / screenHeight); }
    public String error() { return error; }
    MenuBridge bridge() { return bridge; }
    private void fail(Throwable failure) {
        error = "Embedded menu could not start (" + failure.getClass().getSimpleName() + "). See the game log. F10: vanilla menu.";
        LOG.error("Original embedded menu failed; vanilla escape remains available", failure);
    }

    @Override public void close() {
        // This original native build can fail-fast while destroying a live page during Minecraft
        // shutdown. Its engine is process-lifetime; stop using it and let process exit reclaim JNI.
        // Never destroy/recreate it between screens.
        if (web != null && error == null) web.setFocus(false);
        if (texture != null) client.getTextureManager().destroyTexture(TEXTURE);
    }
}
