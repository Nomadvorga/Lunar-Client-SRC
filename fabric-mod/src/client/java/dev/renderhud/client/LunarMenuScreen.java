package dev.renderhud.client;

import dev.renderhud.client.web.WebOsrBackend;
import net.minecraft.client.gui.CubeMapRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

/** Original HTML/CSS/JS composited over recovered Lunar panorama textures, not a drawn lookalike. */
public final class LunarMenuScreen extends Screen {
    private static final CubeMapRenderer CUBE = new CubeMapRenderer(Identifier.of("renderhud", "textures/menu/panorama"));
    private static final RotatingCubeMapRenderer PANORAMA = new RotatingCubeMapRenderer(CUBE);
    private final MenuController menus;
    private final boolean mainMenu;
    private final Screen parent;
    private final boolean language;

    LunarMenuScreen(MenuController menus, boolean mainMenu) {
        this(menus, mainMenu, null, false);
    }
    private LunarMenuScreen(MenuController menus, boolean mainMenu, Screen parent, boolean language) {
        super(Text.literal(language ? "Language" : mainMenu ? "Lunar Client" : "FPS HUD settings"));
        this.menus = menus;
        this.mainMenu = mainMenu;
        this.parent = parent;
        this.language = language;
    }

    /** Lunar's /language route replaces the vanilla language options screen. */
    static LunarMenuScreen language(MenuController menus, boolean mainMenu) {
        return new LunarMenuScreen(menus, mainMenu, null, true);
    }

    @Override protected void init() {
        menus.enter(mainMenu, language);
    }
    @Override public void tick() { menus.runActions(); }

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (client.world == null) {
            PANORAMA.render(context, width, height, 1, delta);
            context.fill(0, 0, width, height, 0x30000000);
        } else context.fill(0, 0, width, height, 0x66000000);
        if (menus.web() != null) menus.web().mouseMove(menus.x(mouseX, width), menus.y(mouseY, height), modifiers());
        menus.render(context, width, height);
        if (menus.error() != null) {
            context.fill(0, height / 2 - 30, width, height / 2 + 30, 0xDD101018);
            context.drawWrappedTextWithShadow(textRenderer, Text.literal(menus.error()), 12, height / 2 - 15, width - 24, 0xFFFFFFFF);
        }
        if (!mainMenu) context.drawTextWithShadow(textRenderer, "Esc: close  •  F9: HUD editor  •  F10: vanilla", 5, height - 12, 0xFFAAAAAA);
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
        if (menus.web() == null || button < 0 || button > 2) return false;
        var type = switch (button) { case 0 -> WebOsrBackend.MouseButton.LEFT; case 1 -> WebOsrBackend.MouseButton.RIGHT; default -> WebOsrBackend.MouseButton.MIDDLE; };
        menus.web().mouseButton(type, pressed, menus.x(x, width), menus.y(y, height), modifiers());
        return true;
    }
    @Override public void mouseMoved(double x, double y) {
        if (menus.web() != null) menus.web().mouseMove(menus.x(x, width), menus.y(y, height), modifiers());
    }
    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) { mouseMoved(x, y); return true; }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (menus.web() == null) return false;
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
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (!mainMenu) close(); else menus.bridge().showHome();
            return true;
        }
        if (menus.web() == null) return false;
        menus.web().key(key, scanCode, GLFW.GLFW_PRESS, modifiers);
        return true;
    }
    @Override public boolean keyReleased(int key, int scanCode, int modifiers) {
        if (menus.web() == null) return false;
        menus.web().key(key, scanCode, GLFW.GLFW_RELEASE, modifiers);
        return true;
    }
    @Override public boolean charTyped(char chr, int modifiers) {
        if (menus.web() == null || Character.isSurrogate(chr)) return false;
        menus.web().character(chr, modifiers);
        return true;
    }
    @Override public void removed() { menus.leave(); }
    @Override public void close() {
        if (parent != null) client.setScreen(parent);
        else if (client.world == null) menus.open(true); else client.setScreen(null);
    }
    @Override public boolean shouldPause() { return true; }
    @Override public void renderBackground(DrawContext context, int x, int y, float delta) { /* own composition */ }
}
