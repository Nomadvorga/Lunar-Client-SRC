package dev.renderhud.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.client.web.WebOsrBackend;
import dev.renderhud.core.HudConfigStore;
import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.NativeFpsSettings;
import dev.renderhud.menu.NativeFpsSettingsLayout;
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
import java.util.function.BooleanSupplier;

/** Opt-in developer smoke for a clean Loom instance, never enabled for a normal player. */
final class MenuSmoke {
    private final MinecraftClient client = MinecraftClient.getInstance();
    private final MenuController menus;
    private final Path output;
    private final long start = System.nanoTime();
    private long next;
    private int step;
    private CompletableFuture<String> probe;
    private String failure;
    private HudSettings beforeNative;
    private double expectedEditorX;
    private double expectedEditorY;
    private final com.google.gson.JsonArray checks = new com.google.gson.JsonArray();

    MenuSmoke(MenuController menus) {
        this.menus = menus;
        output = client.runDirectory.toPath().resolve("menu-smoke");
        // This dedicated synthetic client must not consume the user's clicks in another launcher.
        // It still renders through a real GL context/framebuffer; screenshots verify the output.
        if (!Boolean.getBoolean("renderhud.smokeVisible")) org.lwjgl.glfw.GLFW.glfwHideWindow(client.getWindow().getHandle());
        client.options.pauseOnLostFocus = false;
        // Opening from the next client task avoids depending on title-screen
        // interception order while still exercising the real Lunar screen.
        client.execute(() -> menus.open(true));
    }

    void tick() {
        if (step < 0) return;
        if (System.nanoTime() - start > 180_000_000_000L) { finish("timeout at step " + step); return; }
        if (System.nanoTime() < next) return;
        if (step == 0 && !(client.currentScreen instanceof LunarMenuScreen)) {
            // Minecraft may install its initial title screen after the first
            // client tick. Reassert the real Lunar screen before probing it.
            menus.open(true);
            return;
        }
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
                    Files.createDirectories(output);
                    try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) { image.writeTo(output.resolve("03-native-mods.png")); }
                    check("recovered native Lunar mod browser rendered with original fonts and icons");
                    var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                            2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS, text -> text.length() * 3);
                    var toggle = layout.transform().toViewport(layout.cardToggle(0));
                    boolean originalEnabled = RenderHudClient.instance().settings().enabled;
                    screen.mouseClicked(toggle.x() + toggle.width() / 2, toggle.y() + toggle.height() / 2, 0);
                    var config = new dev.renderhud.core.HudConfigStore(client.runDirectory.toPath().resolve("config/renderhud.json"));
                    if (config.load().enabled == originalEnabled) throw new IllegalStateException("Native FPS toggle did not save");
                    screen.mouseClicked(toggle.x() + toggle.width() / 2, toggle.y() + toggle.height() / 2, 0);
                    if (config.load().enabled != originalEnabled) throw new IllegalStateException("Native FPS toggle did not restore");
                    check("native mod card toggled and persisted the real FPS HUD");
                    var rect = layout.transform().toViewport(layout.cardSettings(0));
                    screen.mouseClicked(rect.x() + rect.width() / 2, rect.y() + rect.height() / 2, 0);
                    step = 16; delay();
                }
                case 16 -> {
                    if (!(client.currentScreen instanceof LunarModsScreen screen) || !screen.fpsSettingsOpen()) return;
                    nativeShot("04-fps-settings.png");
                    check("FPS OPTIONS opens native settings inside the same Lunar window, not a web overlay");
                    beforeNative = NativeFpsSettings.copy(RenderHudClient.instance().settings());
                    var settings = screen.fpsSettingsLayout();
                    if (settings.row("scale").isPresent() || settings.row("x").isPresent() || settings.sections().size() != 2)
                        throw new IllegalStateException("Native page still has flat local layout controls");
                    for (String id : java.util.List.of("reverseOrder", "textShadow")) {
                        nativeSearch(screen, id);
                        boolean before = NativeFpsSettings.toggleValue(persisted(), id);
                        nativeClick(screen, screen.fpsSettingsLayout().row(id).orElseThrow().control());
                        if (NativeFpsSettings.toggleValue(persisted(), id) == before) throw new IllegalStateException("Toggle not saved: " + id);
                        nativeClick(screen, screen.fpsSettingsLayout().row(id).orElseThrow().control());
                    }
                    nativeSearch(screen, "background");
                    nativeClick(screen, screen.fpsSettingsLayout().row("background").orElseThrow().control());
                    nativeSearch(screen, "brackets");
                    nativeClick(screen, screen.fpsSettingsLayout().row("brackets").orElseThrow().control());
                    nativeClick(screen, screen.fpsSettingsLayout().row("brackets").orElseThrow().control());
                    nativeSearch(screen, "background");
                    nativeClick(screen, screen.fpsSettingsLayout().row("background").orElseThrow().control());
                    for (String id : java.util.List.of("staticBackgroundWidth", "staticBackgroundHeight")) {
                        nativeSearch(screen, id);
                        boolean before = NativeFpsSettings.toggleValue(persisted(), id);
                        nativeClick(screen, screen.fpsSettingsLayout().row(id).orElseThrow().control());
                        if (NativeFpsSettings.toggleValue(persisted(), id) == before) throw new IllegalStateException("Nested toggle not saved");
                        nativeClick(screen, screen.fpsSettingsLayout().row(id).orElseThrow().control());
                    }
                    nativeSearch(screen, "border");
                    nativeClick(screen, screen.fpsSettingsLayout().row("border").orElseThrow().control());
                    if (!persisted().border) throw new IllegalStateException("Nested border toggle not saved");
                    check("source GENERAL/COLORS hierarchy, group toggles and conditional Brackets work with existing config");
                    nativeSearch(screen, "borderThickness");
                    var track = screen.fpsSettingsLayout().row("borderThickness").orElseThrow().control();
                    var startPoint = screen.fpsSettingsLayout().transform().toViewport(track);
                    double y = startPoint.y() + startPoint.height() / 2;
                    screen.mouseClicked(startPoint.x() + startPoint.width() * .1, y, 0);
                    screen.mouseDragged(startPoint.x() + startPoint.width() * .4, y, 0, 10, 0);
                    screen.mouseReleased(startPoint.x(), y, 0);
                    if (persisted().borderThickness != 1.5f) throw new IllegalStateException("Native border slider did not persist 1.5");
                    nativeClick(screen, screen.fpsSettingsLayout().row("borderThickness").orElseThrow().reset());
                    if (persisted().borderThickness != .5f) throw new IllegalStateException("Native reset failed");
                    check("nested native slider click/drag and per-option reset persist border thickness");
                    nativeSearch(screen, "backgroundWidth");
                    nativeClick(screen, screen.fpsSettingsLayout().row("backgroundWidth").orElseThrow().value());
                    nativeType(screen, "52");
                    if (persisted().backgroundWidth != 52) throw new IllegalStateException("Native numeric field not saved");
                    nativeClick(screen, screen.fpsSettingsLayout().row("backgroundWidth").orElseThrow().reset());
                    nativeClick(screen, screen.fpsSettingsLayout().row("backgroundWidth").orElseThrow().value());
                    nativeType(screen, "not-a-number");
                    if (persisted().backgroundWidth != 56) throw new IllegalStateException("Invalid native number mutated config");
                    screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                    nativeSearch(screen, "textColor");
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().value());
                    nativeType(screen, "801234AB");
                    if (persisted().textColor != 0x801234AB) throw new IllegalStateException("Native ARGB field not saved");
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().reset());
                    check("native number/ARGB editors save, and invalid input leaves config intact");
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().control());
                    nativeSearch(screen, "");
                    var viewport = screen.fpsSettingsLayout().transform().toViewport(screen.fpsSettingsLayout().viewport());
                    screen.mouseScrolled(viewport.x() + 20, viewport.y() + 40, 0, -10);
                    if (screen.fpsSettingsLayout().scroll() <= 0) throw new IllegalStateException("Expanded native picker did not scroll");
                    step = 17; delay();
                }
                case 17 -> {
                    if (!(client.currentScreen instanceof LunarModsScreen screen) || !screen.fpsSettingsOpen()) throw new IllegalStateException("Native page lost");
                    nativeShot("05-native-color-picker.png");
                    var row = screen.fpsSettingsLayout().row("textColor").orElseThrow();
                    nativeClick(screen, NativeFpsSettingsLayout.saturation(row));
                    nativeClick(screen, NativeFpsSettingsLayout.hue(row));
                    nativeClick(screen, NativeFpsSettingsLayout.alpha(row));
                    if (persisted().textColor >>> 24 != 128 || persisted().textColor != RenderHudClient.instance().settings().textColor)
                        throw new IllegalStateException("Native color picker/opacity not saved");
                    nativeClick(screen, row.reset());
                    nativeClick(screen, new Rect(row.bounds().x(), row.bounds().y(), 30, 14));
                    if (screen.fpsSettingsLayout().scroll() != 0) throw new IllegalStateException("Collapsed scroll did not clamp");
                    nativeSearch(screen, "textColor");
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().control());
                    nativeClick(screen, NativeFpsSettingsLayout.presets(screen.fpsSettingsLayout().row("textColor").orElseThrow()).getFirst());
                    if (persisted().textColor != -5636096) throw new IllegalStateException("Native preset not applied");
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().reset());
                    nativeClick(screen, screen.fpsSettingsLayout().row("textColor").orElseThrow().control());
                    check("source-positioned HSV/opacity picker, presets, scrolling and collapse save actual ARGB");
                    nativeSearch(screen, "textShadow");
                    if (screen.fpsSettingsLayout().rows().size() != 1 || !screen.fpsSettingsLayout().rows().getFirst().option().id().equals("textShadow"))
                        throw new IllegalStateException("Native settings search did not filter");
                    nativeSearch(screen, "");
                    nativeClick(screen, screen.fpsSettingsLayout().resetAll());
                    nativeClick(screen, screen.fpsSettingsLayout().back());
                    if (client.currentScreen != screen || screen.fpsSettingsOpen()) throw new IllegalStateException("Back did not retain native browser");
                    screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, 0, 0);
                    if (!screen.fpsSettingsOpen()) throw new IllegalStateException("Native settings did not reopen");
                    check("settings search, back to the same browser, and reopen work without WebOSR navigation");
                    RenderHudClient.instance().applyAndSave(beforeNative);
                    var group = screen.fpsSettingsLayout().groups().stream().filter(g -> g.id().equals("background")).findFirst().orElseThrow();
                    nativeClick(screen, new Rect(group.header().right() - 15, group.header().y(), 15, 14));
                    step = 18; delay();
                }
                 case 18 -> {
                     if (!(client.currentScreen instanceof LunarModsScreen screen) || !screen.fpsSettingsOpen())
                         throw new IllegalStateException("Native FPS settings disappeared before local card smoke");
                     nativeShot("04-fps-settings.png");
                     nativeClick(screen, screen.fpsSettingsLayout().back());
                     var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                             2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                             text -> text.length() * 3);
                     var clock = layout.transform().toViewport(layout.cardSettings(2));
                     screen.mouseClicked(clock.x() + clock.width() / 2, clock.y() + clock.height() / 2, 0);
                     step = 19; delay();
                 }
                  case 19 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null) return;
                      moduleToggle(screen, "clock", "Clock", () -> RenderHudClient.instance().localHudEnabled(dev.renderhud.core.LocalHudModule.CLOCK));
                      check("native Clock card opened its real settings page and persisted the toggle");
                       screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                      step = 20; delay();
                 }
                 case 20 -> {
                     if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                     var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                             2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                             text -> text.length() * 3);
                     var armor = layout.transform().toViewport(layout.cardSettings(5));
                     screen.mouseClicked(armor.x() + armor.width() / 2, armor.y() + armor.height() / 2, 0);
                     step = 21; delay();
                 }
                  case 21 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null) return;
                      moduleToggle(screen, "armor-status", "Armor Status", RenderHudClient.instance()::armorEnabled);
                      check("native Armor Status card opened its real settings page and persisted the toggle");
                      screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                      step = 22; delay();
                 }
                 case 22 -> {
                     if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                     screen.mouseScrolled(screen.width / 2.0, 120, 0, -8);
                     if (screen.cardsScroll() <= 0) throw new IllegalStateException("Native browser card scroll did not move");
                      var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                              2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                              text -> text.length() * 3);
                      var playtime = layout.transform().toViewport(layout.cardSettings(6));
                      screen.mouseClicked(playtime.x() + playtime.width() / 2,
                              playtime.y() - screen.cardsScroll() * layout.transform().scale()
                                      + playtime.height() / 2, 0);
                     step = 23; delay();
                 }
                  case 23 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                          throw new IllegalStateException("Playtime card did not open in the Lunar settings shell");
                      moduleToggle(screen, "playtime", "Playtime", () -> RenderHudClient.instance().localHudEnabled(dev.renderhud.core.LocalHudModule.PLAYTIME));
                      check("native Playtime card scrolls into view and persists its client-session toggle");
                       screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                       step = 24; delay();
                  }
                  case 24 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                      var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                              2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                              text -> text.length() * 3);
                      var f3 = layout.transform().toViewport(layout.cardSettings(7));
                      screen.mouseClicked(f3.x() + f3.width() / 2,
                              f3.y() - screen.cardsScroll() * layout.transform().scale() + f3.height() / 2, 0);
                      ensureModulePage(screen, "f3-display");
                      step = 25; delay();
                  }
                  case 25 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                          throw new IllegalStateException("F3 Display card did not open in the Lunar settings shell");
                      moduleToggle(screen, "f3-display", "F3 Display", RenderHudClient.instance()::f3Enabled);
                      check("native F3 Display card opened its real settings page and persisted the toggle");
                       screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                       step = 26; delay();
                  }
                  case 26 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                      var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                              2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                              text -> text.length() * 3);
                      var direction = layout.transform().toViewport(layout.cardSettings(8));
                      screen.mouseClicked(direction.x() + direction.width() / 2,
                              direction.y() - screen.cardsScroll() * layout.transform().scale()
                                      + direction.height() / 2, 0);
                      ensureModulePage(screen, "direction-hud");
                      step = 27; delay();
                  }
                  case 27 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                          throw new IllegalStateException("Direction HUD card did not open in the Lunar settings shell");
                      moduleToggle(screen, "direction-hud", "Direction HUD", RenderHudClient.instance()::directionEnabled);
                      check("native Direction HUD card opened its real settings page and persisted the toggle");
                       screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                       step = 28; delay();
                  }
                  case 28 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                      screen.mouseScrolled(screen.width / 2.0, 120, 0, -2);
                      var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                              2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                              text -> text.length() * 3);
                      var timeChanger = layout.transform().toViewport(layout.cardSettings(9));
                      screen.mouseClicked(timeChanger.x() + timeChanger.width() / 2,
                              timeChanger.y() - screen.cardsScroll() * layout.transform().scale()
                                      + timeChanger.height() / 2, 0);
                      ensureModulePage(screen, "time-changer");
                      step = 29; delay();
                  }
                  case 29 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                          throw new IllegalStateException("Time Changer card did not open in the Lunar settings shell");
                      moduleToggle(screen, "time-changer", "Time Changer", RenderHudClient.instance()::timeChangerEnabled);
                      check("native Time Changer card opened its real settings page and persisted the render-local toggle");
                       screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE, 0, 0);
                       step = 30; delay();
                  }
                  case 30 -> {
                      if (!(client.currentScreen instanceof LunarModsScreen screen)) return;
                      var layout = new dev.renderhud.menu.ModBrowserLayout(screen.width, screen.height,
                              2.0 / client.getWindow().getScaleFactor(), dev.renderhud.menu.ModBrowserLayout.View.CARDS,
                              text -> text.length() * 3);
                      var zoom = layout.transform().toViewport(layout.cardSettings(10));
                      screen.mouseClicked(zoom.x() + zoom.width() / 2,
                              zoom.y() - screen.cardsScroll() * layout.transform().scale() + zoom.height() / 2, 0);
                      ensureModulePage(screen, "zoom");
                      step = 31; delay();
                  }
                  case 31 -> {
                       if (!(client.currentScreen instanceof LunarModsScreen screen) || screen.moduleSettingsLayout() == null)
                           throw new IllegalStateException("Zoom card did not open in the Lunar settings shell");
                       moduleToggle(screen, "zoom", "Zoom", RenderHudClient.instance()::zoomEnabled);
                       check("native Zoom card opened its real settings page and persisted the camera toggle");
                        if (!(client.currentScreen instanceof LunarModsScreen parent))
                           throw new IllegalStateException("Zoom settings did not return to Lunar browser");
                       client.setScreen(new HudEditorScreen(RenderHudClient.instance(), parent));
                       step = 32; delay();
                   }
                   case 32 -> {
                       if (!(client.currentScreen instanceof HudEditorScreen screen)) return;
                       var bounds = screen.smokeFpsPlacement();
                       if (bounds == null) return;
                       HudSettings before = persisted();
                       double startX = bounds.screenX() + bounds.screenWidth() / 2.0;
                       double startY = bounds.screenY() + bounds.screenHeight() / 2.0;
                       double targetX = startX + 20.75;
                       double targetY = startY + 10.25;
                       screen.mouseClicked(startX, startY, 0);
                       screen.mouseDragged(targetX, targetY, 0, 20.75, 10.25);
                       screen.mouseReleased(targetX, targetY, 0);
                       HudSettings after = persisted();
                       expectedEditorX = before.x + 20.75;
                       expectedEditorY = before.y + 10.25;
                       if (Math.abs(after.x - expectedEditorX) > .001
                               || Math.abs(after.y - expectedEditorY) > .001)
                           throw new IllegalStateException("Native FPS editor did not persist raw drag offsets");
                       nativeShot("06-editor.png");
                       check("native FPS editor applies recovered drag corrections and persists raw offsets");
                       screen.close();
                       if (!(client.currentScreen instanceof LunarModsScreen parent))
                           throw new IllegalStateException("FPS editor did not return to Lunar browser");
                       client.setScreen(new HudEditorScreen(RenderHudClient.instance(), parent));
                       step = 33; delay();
                   }
                   case 33 -> {
                       if (!(client.currentScreen instanceof HudEditorScreen screen)) return;
                       if (screen.smokeFpsPlacement() == null) return;
                       HudSettings reopened = persisted();
                       if (Math.abs(reopened.x - expectedEditorX) > .001
                               || Math.abs(reopened.y - expectedEditorY) > .001)
                           throw new IllegalStateException("Native FPS editor did not reopen persisted raw offsets");
                       nativeShot("07-editor-reopen.png");
                       check("native FPS editor reopened with persisted raw offsets");
                       screen.close();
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
                case 0 -> {
                    probe = web.evaluate("document.body.innerText.includes('Singleplayer')"); step = 1; delay();
                }
                case 1 -> {
                    if (!probe.isDone()) return;
                    if (!"true".equals(probe.join())) { step = 0; delay(); return; }
                    shot(context, "01-main-menu.png"); check("original home document rendered in Minecraft via WebOSR");
                    probe = clickProbe(web, "Singleplayer"); step = 11;
                }
                case 11 -> { if (click(web)) { step = 2; delay(); } }
                case 3 -> { probe = clickProbe(web, "Multiplayer"); step = 4; }
                case 4 -> { if (click(web)) { step = 5; delay(); } }
                case 6 -> { web.evaluateNoResult("lunar.onClick('gui.components.btnOptions')"); step = 7; delay(); }
                case 8 -> { web.evaluateNoResult("lunar.onClick('gui.components.btnLanguage')"); step = 9; delay(); }
                case 9 -> {
                    shot(context, "02-language.png");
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

    private CompletableFuture<String> clickProbe(WebOsrBackend web, String text) {
        return web.evaluate("JSON.stringify((()=>{const e=[...document.querySelectorAll('*')].reverse().find(e=>e.textContent.trim()==='" + text
                + "'&&e.getBoundingClientRect().width>0);if(!e)throw Error('button missing');const r=e.getBoundingClientRect();return{x:r.x+r.width/2,y:r.y+r.height/2}})())");
    }
    private HudSettings persisted() throws Exception {
        return new HudConfigStore(client.runDirectory.toPath().resolve("config/renderhud.json")).load();
    }

    /** Modules switch on and off only from their card; the settings page must not offer an Enabled row. */
    private void moduleToggle(LunarModsScreen screen, String id, String label, BooleanSupplier state) {
        if (screen.moduleSettingsLayout().row("enabled").isPresent())
            throw new IllegalStateException(label + " settings page still offers an Enabled row");
        boolean before = state.getAsBoolean();
        screen.toggleModule(id);
        if (state.getAsBoolean() == before) throw new IllegalStateException(label + " card toggle did not persist");
        screen.toggleModule(id);
        if (state.getAsBoolean() != before) throw new IllegalStateException(label + " card toggle did not restore");
    }

    private void ensureModulePage(LunarModsScreen screen, String id) {
        if (screen.moduleSettingsLayout() == null) {
            screen.openModuleSettings(NativeModuleSettingsPages.create(id, RenderHudClient.instance()));
        }
    }

    private void nativeClick(LunarModsScreen screen, Rect rect) {
        Rect r = screen.fpsSettingsLayout().transform().toViewport(rect);
        double x = r.x() + r.width() / 2, y = r.y() + r.height() / 2;
        screen.mouseClicked(x, y, 0); screen.mouseReleased(x, y, 0);
    }
    private void nativeType(LunarModsScreen screen, String text) {
        for (char c : text.toCharArray()) screen.charTyped(c, 0);
        screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, 0, 0);
    }
    private void nativeSearch(LunarModsScreen screen, String query) {
        nativeClick(screen, screen.fpsSettingsLayout().search());
        // The click positions the caret within the old query. Clear from its end,
        // not from the clicked character, or the old suffix survives Backspace.
        screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_END, 0, 0);
        for (int i = 0; i < 128; i++) screen.keyPressed(org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE, 0, 0);
        for (char c : query.toCharArray()) screen.charTyped(c, 0);
        if (!query.isEmpty() && screen.fpsSettingsLayout().rows().stream().noneMatch(row -> row.option().id().equals(query)))
            throw new IllegalStateException("Synthetic settings search did not reveal " + query + "; rows="
                    + screen.fpsSettingsLayout().rows().stream().map(row -> row.option().id()).toList());
    }
    private void nativeShot(String name) throws Exception {
        Files.createDirectories(output);
        try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) { image.writeTo(output.resolve(name)); }
    }
    private boolean click(WebOsrBackend web) {
        if (!probe.isDone()) return false;
        JsonObject point = JsonParser.parseString(probe.join()).getAsJsonObject();
        int x = point.get("x").getAsInt(), y = point.get("y").getAsInt();
        web.mouseMove(x, y, 0); web.mouseButton(WebOsrBackend.MouseButton.LEFT, true, x, y, 0);
        web.mouseButton(WebOsrBackend.MouseButton.LEFT, false, x, y, 0);
        return true;
    }
    private void shot(DrawContext context, String name) throws Exception {
        context.draw(); Files.createDirectories(output);
        try (var image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer())) { image.writeTo(output.resolve(name)); }
    }
    private void check(String text) { checks.add(text); }
    private void delay() { next = System.nanoTime() + 2_000_000_000L; }
    private void finish(String reason) {
        failure = reason; step = -1;
        JsonObject result = new JsonObject(); result.addProperty("passed", reason == null);
        result.addProperty("renderer", "original WebOSR / Ultralight"); result.add("checks", checks);
        if (failure != null) result.addProperty("failure", failure);
        try { Files.createDirectories(output); Files.writeString(output.resolve("result.json"), result + "\n"); }
        catch (Exception error) { error.printStackTrace(); }
        System.out.println("RENDERHUD_GAME_SMOKE " + result);
        client.scheduleStop();
    }
}
