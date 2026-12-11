package dev.renderhud.client;

import dev.renderhud.client.web.WebOsrBackend;
import net.minecraft.client.gui.CubeMapRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;

/** Original HTML/CSS/JS composited over recovered Lunar panorama textures, not a drawn lookalike. */
public final class LunarMenuScreen extends Screen {
    private static final Map<Identifier, CubeMapRenderer> PANORAMAS = new HashMap<>();
    private static float rotation;
    private final MenuController menus;
    private final boolean mainMenu;
    private final Screen parent;
    private final boolean language;
    private dev.renderhud.menu.NativeModuleSettings.Page waypointPage;
    private boolean entered;
    private boolean fallback;
    private boolean f9InWeb;
    private boolean markerWheel;
    private boolean wheelPointerMoved;

    LunarMenuScreen(MenuController menus, boolean mainMenu) {
        this(menus, mainMenu, null, false);
    }
    private LunarMenuScreen(MenuController menus, boolean mainMenu, Screen parent, boolean language) {
        super(Text.literal(language ? "Language" : "Lunar Client"));
        this.menus = menus;
        this.mainMenu = mainMenu;
        this.parent = parent;
        this.language = language;
    }

    /** Lunar's /language route replaces the vanilla language options screen. */
    static LunarMenuScreen language(MenuController menus, boolean mainMenu) {
        return new LunarMenuScreen(menus, mainMenu, null, true);
    }

    static LunarMenuScreen mods(MenuController menus, Screen parent) {
        return new LunarMenuScreen(menus, false, parent, false);
    }
    static LunarMenuScreen waypoints(MenuController menus, Screen parent, dev.renderhud.menu.NativeModuleSettings.Page page) {
        LunarMenuScreen screen = new LunarMenuScreen(menus, false, parent, false);
        screen.waypointPage = page;
        return screen;
    }
    public MenuController controller() { return menus; }
    static LunarMenuScreen markerWheel(MenuController menus, Screen parent) {
        var screen = new LunarMenuScreen(menus, false, parent, false);
        screen.markerWheel = true;
        return screen;
    }

    @Override protected void init() {
        if (!entered) {
            entered = true;
            menus.enter(mainMenu, language, waypointPage);
        } else menus.resume();
    }

    @Override protected void refreshWidgetPositions() { menus.resume(); }

    @Override public void tick() {
        menus.runActions();
        if (client.currentScreen != this) return;
        if (markerWheel) menus.markerWheelTick();
        if (menus.error() != null && (!mainMenu || menus.bridge().overlay().equals("lockerSettings")) && !fallback) {
            fallback = true;
            if (markerWheel) { close(); return; }
            if (waypointPage != null) {
                LunarWaypointScreenOpener.openNative(parent, waypointPage);
                return;
            }
            menus.openNativeModBrowser(parent);
        }
    }

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (client.world == null) {
            CubeMapRenderer panorama = PANORAMAS.computeIfAbsent(menus.panorama(), CubeMapRenderer::new);
            rotation = (rotation + client.getRenderTickCounter().getLastDuration()
                    * client.options.getPanoramaSpeed().getValue().floatValue() * .1f) % 360;
            context.draw();
            panorama.draw(client, 10, -rotation, 1);
            context.draw();
        }
        if (!markerWheel && menus.web() != null && client.isWindowFocused()) {
            menus.previewMouseMove(menus.x(mouseX, width), menus.y(mouseY, height));
            menus.web().mouseMove(menus.x(mouseX, width), menus.y(mouseY, height), modifiers());
        }
        menus.render(context, width, height);
        if (menus.error() != null) {
            context.fill(0, height / 2 - 30, width, height / 2 + 30, 0xDD101018);
            context.drawWrappedTextWithShadow(textRenderer, Text.literal(menus.error()), 12, height / 2 - 15, width - 24, 0xFFFFFFFF);
        }
    }

    private int modifiers() {
        int modifiers = 0;
        if (hasShiftDown()) modifiers |= GLFW.GLFW_MOD_SHIFT;
        if (hasControlDown()) modifiers |= GLFW.GLFW_MOD_CONTROL;
        if (hasAltDown()) modifiers |= GLFW.GLFW_MOD_ALT;
        return modifiers;
    }

    @Override public boolean mouseClicked(double x, double y, int button) { return mouse(x, y, button, true); }
    @Override public boolean mouseReleased(double x, double y, int button) { return mouse(x, y, button, false); }
    private boolean mouse(double x, double y, int button, boolean pressed) {
        if (markerWheel && dev.renderhud.deobfuscated.navigation.MarkerWheelRuntimeEvidence.ownsPointerInput()) return true;
        if (menus.web() == null || !client.isWindowFocused() || button < 0 || button > 2) return false;
        var type = switch (button) { case 0 -> WebOsrBackend.MouseButton.LEFT; case 1 -> WebOsrBackend.MouseButton.RIGHT; default -> WebOsrBackend.MouseButton.MIDDLE; };
        menus.previewMouseButton(button, pressed, menus.x(x, width), menus.y(y, height));
        menus.web().mouseButton(type, pressed, menus.x(x, width), menus.y(y, height), modifiers());
        return true;
    }
    @Override public void mouseMoved(double x, double y) {
        if (markerWheel && Boolean.getBoolean("renderhud.evidence.wheelTrace")) System.out.println("WHEEL_POINTER desktop x=" + x + " y=" + y);
        if (markerWheel && dev.renderhud.deobfuscated.navigation.MarkerWheelRuntimeEvidence.ownsPointerInput()) return;
        // Opening unlocks/centers the native cursor. The original wheel keeps
        // its selection unset until the user moves away from that center.
        if (markerWheel && !wheelPointerMoved) {
            if (Math.abs(x - width / 2.0) < 1 && Math.abs(y - height / 2.0) < 1) return;
            wheelPointerMoved = true;
        }
        if (menus.web() != null && client.isWindowFocused()) {
            menus.previewMouseMove(menus.x(x, width), menus.y(y, height));
            menus.web().mouseMove(menus.x(x, width), menus.y(y, height), modifiers());
        }
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) { mouseMoved(x, y); return true; }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (menus.web() == null) return false;
        menus.previewScroll(vertical);
        menus.web().mouseWheel((int) (horizontal * 45), (int) (vertical * 45), menus.x(x, width), menus.y(y, height), modifiers());
        return true;
    }
    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_F10) {
            // Explicit escape hatch; modifier mixin sees the flag and leaves vanilla title alone.
            System.setProperty("renderhud.vanillaMenu", "true");
            client.setScreen(client.world == null ? new TitleScreen() : null);
            return true;
        }
        if (key == GLFW.GLFW_KEY_F9 && RenderHudClient.instance().webKeybindsAllowed()) {
            client.setScreen(new HudEditorScreen(RenderHudClient.instance(), this));
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (markerWheel) close(); else menus.escape(this);
            return true;
        }
        if (menus.web() == null) return false;
        if (key == GLFW.GLFW_KEY_F9) f9InWeb = true;
        menus.web().key(key, scanCode, GLFW.GLFW_PRESS, modifiers);
        return true;
    }
    @Override public boolean keyReleased(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_F10) return true;
        if (key == GLFW.GLFW_KEY_F9) {
            if (!f9InWeb) return true;
            f9InWeb = false;
        }
        if (menus.web() == null) return false;
        menus.web().key(key, scanCode, GLFW.GLFW_RELEASE, modifiers);
        return true;
    }
    @Override public boolean charTyped(char chr, int modifiers) {
        if (menus.web() == null || Character.isSurrogate(chr)) return false;
        menus.web().character(chr, modifiers);
        return true;
    }
    @Override public void removed() { f9InWeb = false; if (markerWheel) menus.cancelMarkerWheel(); menus.leave(); }
    @Override public void close() {
        if (waypointPage != null) menus.leaveWaypoints();
        if (parent != null) client.setScreen(parent);
        else if (client.world == null) menus.bridge().showHome(); else client.setScreen(null);
    }
    void closeFromEscape() { if (client.world != null || parent != null) close(); }
    @Override public boolean shouldCloseOnEsc() { return false; }
    @Override public boolean shouldPause() { return !markerWheel; }
    @Override public void renderBackground(DrawContext context, int x, int y, float delta) { /* own composition */ }
}
