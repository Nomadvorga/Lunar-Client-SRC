package dev.renderhud.deobfuscated.interfacehud;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.function.BiConsumer;

/** Keyboard or mouse binding capture; Escape cancels and Backspace clears. */
final class BindingScreen extends Screen {
    private final Screen parent;
    private final BiConsumer<String, Integer> apply;
    BindingScreen(Screen parent, BiConsumer<String, Integer> apply) {
        super(Text.literal("Press a key or mouse button · Backspace clears · Escape cancels"));
        this.parent = parent; this.apply = apply;
    }
    @Override public boolean keyPressed(int key, int scan, int modifiers) {
        if (key != GLFW.GLFW_KEY_ESCAPE) apply.accept(key == GLFW.GLFW_KEY_BACKSPACE ? "KEY_NONE" : InputUtil.fromKeyCode(key, scan).getTranslationKey(), modifiers);
        close(); return true;
    }
    @Override public boolean mouseClicked(double x, double y, int button) { apply.accept("KEY_MOUSE" + (button + 1), 0); close(); return true; }
    @Override public void render(DrawContext context, int x, int y, float delta) { super.render(context, x, y, delta); context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2, -1); }
    @Override public void close() { client.setScreen(parent); }
}
