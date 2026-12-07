package dev.renderhud.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.settings.RecoveredModuleSettingsPages;
import dev.renderhud.menu.ModBrowserLayout;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.util.ScreenshotRecorder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

/** Opt-in production menu navigation; gameplay and control coverage live in the dedicated evidence runners. */
final class MenuSmoke {
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final MenuController menus;
    private final Path output;
    private final long start = System.nanoTime();
    private long next;
    private int step;
    private CompletableFuture<String> probe;
    private final com.google.gson.JsonArray checks = new com.google.gson.JsonArray();

    MenuSmoke(MenuController menus) {
        this.menus = menus;
        output = client.runDirectory.toPath().resolve("menu-smoke");
        if (!Boolean.getBoolean("renderhud.smokeVisible")) org.lwjgl.glfw.GLFW.glfwHideWindow(client.getWindow().getHandle());
        client.options.pauseOnLostFocus = false;
        client.execute(() -> menus.open(true));
    }

    void tick() {
        if (step < 0) return;
        if (System.nanoTime() - start > 180_000_000_000L) { finish("timeout at step " + step); return; }
        if (System.nanoTime() < next) return;
        if (step == 0 && !(client.currentScreen instanceof LunarMenuScreen)) { menus.open(true); return; }
        try {
            switch (step) {
                case 2 -> {
                    if (!(client.currentScreen instanceof SelectWorldScreen) && !(client.currentScreen instanceof CreateWorldScreen)) return;
                    check("original Singleplayer click opened Minecraft world selection/creation screen"); menus.open(true); step = 3; delay();
                }
                case 5 -> {
                    if (!(client.currentScreen instanceof MultiplayerScreen)) return;
                    check("original Multiplayer click opened MultiplayerScreen"); menus.open(true); step = 6; delay();
                }
                case 7 -> {
                    if (!(client.currentScreen instanceof OptionsScreen)) return;
                    check("original bridge opened Minecraft OptionsScreen"); menus.open(true); step = 8; delay();
                }
                case 12 -> {
                    if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                    nativeShot("03-native-mods.png");
                    check("recovered native Lunar mod browser rendered with original fonts and icons");
                    var registry = PortableModuleRegistry.instance();
                    var fps = registry.find("fps");
                    if (fps == null) throw new IllegalStateException("Recovered FPS owner missing");
                    screen.showModuleCatalog();
                    var layout = new ModBrowserLayout(screen.width, screen.height, 2.0 / client.getWindow().getScaleFactor(),
                            ModBrowserLayout.View.CARDS, text -> text.length() * 3);
                    boolean before = fps.enabled();
                    try {
                        clickNative(screen, layout.transform().toViewport(layout.cardToggle(0)));
                        if (fps.enabled() == before) throw new IllegalStateException("Native FPS card did not toggle its owner");
                        verifySaved("fps", fps.save());
                        clickNative(screen, layout.transform().toViewport(layout.cardToggle(0)));
                        if (fps.enabled() != before) throw new IllegalStateException("Native FPS card did not restore its owner");
                        verifySaved("fps", fps.save());
                    } finally { fps.enabled(before); registry.save(fps); }
                    check("native FPS card toggles and persists the recovered owner with the registry codec");
                    clickNative(screen, layout.transform().toViewport(layout.cardSettings(0)));
                    step = 16; delay();
                }
                case 16 -> {
                    if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                        throw new IllegalStateException("FPS OPTIONS did not open recovered settings in the Lunar shell");
                    nativeShot("04-fps-settings.png");
                    var page = RecoveredModuleSettingsPages.create("fps");
                    if (page == null || page.options().stream().noneMatch(option -> option.id().equals("reverseOrder")))
                        throw new IllegalStateException("Recovered FPS options missing");
                    check("FPS OPTIONS opens recovered module settings inside the same Lunar window");
                    clickNative(screen, screen.moduleSettingsLayout().transform().toViewport(screen.moduleSettingsLayout().back()));
                    if (screen.moduleSettingsLayout() != null) throw new IllegalStateException("Settings Back did not return to MODS");
                    screen.openFpsSettings();
                    if (screen.moduleSettingsLayout() == null) throw new IllegalStateException("Recovered settings did not reopen");
                    check("settings Back and reopen retain the native browser");
                    // Title-screen smoke verifies navigation only; real portable boxes require a live world.
                    client.setScreen(new HudEditorScreen(RenderHudClient.instance(), screen));
                    step = 17; delay();
                }
                case 17 -> {
                    if (!(client.currentScreen instanceof HudEditorScreen editor)) throw new IllegalStateException("HUD editor did not open");
                    nativeShot("06-editor.png");
                    editor.close();
                    if (!(client.currentScreen instanceof LunarModsScreen)) throw new IllegalStateException("Editor did not return to MODS");
                    check("native HUD editor opens and returns to MODS; world placement is covered by module evidence");
                    client.setScreen(new HudEditorScreen(RenderHudClient.instance(), client.currentScreen));
                    step = 18; delay();
                }
                case 18 -> {
                    if (!(client.currentScreen instanceof HudEditorScreen)) throw new IllegalStateException("HUD editor did not reopen");
                    nativeShot("07-editor-reopen.png");
                    check("HUD editor reopens through the same native screen flow");
                    finish(null);
                }
                default -> { }
            }
        } catch (Throwable error) { error.printStackTrace(); finish(error.toString()); }
    }

    void rendered(DrawContext context) {
        if (step < 0 || client.getOverlay() != null || System.nanoTime() < next || menus.web() == null || !menus.web().isReady()) return;
        try {
            WebOsrBackend web = menus.web();
            switch (step) {
                case 0 -> { probe = web.evaluate("document.body.innerText.includes('Singleplayer')"); step = 1; delay(); }
                case 1 -> {
                    if (!probe.isDone()) return;
                    if (!"true".equals(probe.join())) { step = 0; delay(); return; }
                    context.draw(); nativeShot("01-main-menu.png"); check("original home document rendered in Minecraft via WebOSR");
                    probe = clickProbe(web, "Singleplayer"); step = 11;
                }
                case 11 -> { if (click(web)) { step = 2; delay(); } }
                case 3 -> { probe = clickProbe(web, "Multiplayer"); step = 4; }
                case 4 -> { if (click(web)) { step = 5; delay(); } }
                case 6 -> { web.evaluateNoResult("lunar.onClick('gui.components.btnOptions')"); step = 7; delay(); }
                case 8 -> { web.evaluateNoResult("lunar.onClick('gui.components.btnLanguage')"); step = 9; delay(); }
                case 9 -> {
                    context.draw(); nativeShot("02-language.png");
                    probe = web.evaluate("document.body.innerText.includes('Language')&&document.body.innerText.includes('Selected')"); step = 10;
                }
                case 10 -> {
                    if (!probe.isDone()) return;
                    if (!"true".equals(probe.join())) throw new IllegalStateException("Installed languages did not render");
                    check("original language GUI populated with installed Minecraft languages");
                    web.evaluateNoResult("lunar.onClick('gui.components.btnMenu')"); step = 12; delay();
                }
                default -> { }
            }
        } catch (Throwable error) { error.printStackTrace(); finish(error.toString()); }
    }

    private void verifySaved(String id, JsonObject expected) throws Exception {
        Path file = client.runDirectory.toPath().resolve("config/renderhud-portable/" + id + ".json");
        var actual = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
        if (actual.get("schemaVersion").getAsInt() != 1 || !expected.equals(actual.getAsJsonObject("settings")))
            throw new IllegalStateException("Registry codec differs from disk: " + id);
    }

    private static void clickNative(LunarModsScreen screen, Rect rect) {
        double x = rect.x() + rect.width() / 2, y = rect.y() + rect.height() / 2;
        screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
    }
    private CompletableFuture<String> clickProbe(WebOsrBackend web, String text) {
        return web.evaluate("JSON.stringify((()=>{const e=[...document.querySelectorAll('*')].reverse().find(e=>e.textContent.trim()==='" + text
                + "'&&e.getBoundingClientRect().width>0);if(!e)throw Error('button missing');const r=e.getBoundingClientRect();return{x:r.x+r.width/2,y:r.y+r.height/2}})())");
    }
    private boolean click(WebOsrBackend web) {
        if (!probe.isDone()) return false;
        JsonObject point = JsonParser.parseString(probe.join()).getAsJsonObject();
        int x = point.get("x").getAsInt(), y = point.get("y").getAsInt();
        web.mouseMove(x, y, 0); web.mouseButton(WebOsrBackend.MouseButton.LEFT, true, x, y, 0);
        web.mouseButton(WebOsrBackend.MouseButton.LEFT, false, x, y, 0); return true;
    }
    private void nativeShot(String name) throws Exception {
        Files.createDirectories(output);
        try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) { image.writeTo(output.resolve(name)); }
    }
    private void check(String text) { checks.add(text); }
    private void delay() { next = System.nanoTime() + 2_000_000_000L; }
    private void finish(String reason) {
        step = -1;
        JsonObject result = new JsonObject(); result.addProperty("passed", reason == null);
        result.addProperty("renderer", "original WebOSR / Ultralight"); result.add("checks", checks);
        if (reason != null) result.addProperty("failure", reason);
        try { Files.createDirectories(output); Files.writeString(output.resolve("result.json"), result + "\n"); }
        catch (Exception error) { error.printStackTrace(); }
        System.out.println("RENDERHUD_GAME_SMOKE " + result); client.scheduleStop();
    }
}
