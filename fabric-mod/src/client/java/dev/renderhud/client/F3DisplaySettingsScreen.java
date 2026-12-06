package dev.renderhud.client;

import dev.renderhud.core.F3DisplaySettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for the source-derived F3 Display runtime. */
final class F3DisplaySettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    F3DisplaySettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("F3 Display — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 38;
        toggle("Enabled", "enabled", left, top);
        toggle("Background", "background", left, top + 23);
        toggle("Only while F3 is visible", "onlyMoversInF3", left, top + 46);
        toggle("Text shadow", "textShadow", left, top + 69);

        cycle("Enter animation", "enterAnimationDuration", left + 166, top);
        cycle("Exit animation", "exitAnimationDuration", left + 166, top + 23);
        color("Background color", "backgroundColor", left + 166, top + 46);
        color("Label color", "labelColor", left + 166, top + 69);
        color("Value color", "valueColor", left + 166, top + 92);

        int buttonsY = Math.min(height - 38, top + 138);
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(F3DisplaySettings.defaults());
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private F3DisplaySettings settings() {
        return hud.f3State().settings().copy();
    }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            F3DisplaySettings next = settings();
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void cycle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(cycleLabel(label, id)), clicked -> {
            F3DisplaySettings next = settings();
            setDuration(next, id, nextDuration(next, id));
            apply(next);
            clicked.setMessage(Text.literal(cycleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void color(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(colorLabel(label, id)), clicked -> {
            F3DisplaySettings next = settings();
            setColor(next, id, nextColor(colorValue(next, id)));
            apply(next);
            clicked.setMessage(Text.literal(colorLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String cycleLabel(String label, String id) {
        F3DisplaySettings value = settings();
        double duration = id.equals("enterAnimationDuration")
                ? value.enterAnimationDuration : value.exitAnimationDuration;
        return label + ": " + String.format(Locale.ROOT, "%.2f", duration);
    }

    private String colorLabel(String label, String id) {
        return label + ": " + String.format(Locale.ROOT, "#%08X", colorValue(settings(), id));
    }

    private static boolean toggleValue(F3DisplaySettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "background" -> settings.background;
            case "onlyMoversInF3" -> settings.onlyMoversInF3;
            case "textShadow" -> settings.textShadow;
            default -> throw new IllegalArgumentException("Unknown F3 toggle: " + id);
        };
    }

    private static void setToggle(F3DisplaySettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "background" -> settings.background = value;
            case "onlyMoversInF3" -> settings.onlyMoversInF3 = value;
            case "textShadow" -> settings.textShadow = value;
            default -> throw new IllegalArgumentException("Unknown F3 toggle: " + id);
        }
    }

    private static double nextDuration(F3DisplaySettings settings, String id) {
        double current = id.equals("enterAnimationDuration")
                ? settings.enterAnimationDuration : settings.exitAnimationDuration;
        return current >= F3DisplaySettings.ANIMATION_MAX ? F3DisplaySettings.ANIMATION_MIN
                : Math.min(F3DisplaySettings.ANIMATION_MAX, current + 0.05);
    }

    private static void setDuration(F3DisplaySettings settings, String id, double value) {
        if (id.equals("enterAnimationDuration")) settings.enterAnimationDuration = value;
        else if (id.equals("exitAnimationDuration")) settings.exitAnimationDuration = value;
        else throw new IllegalArgumentException("Unknown F3 duration: " + id);
    }

    private static int colorValue(F3DisplaySettings settings, String id) {
        return switch (id) {
            case "backgroundColor" -> settings.backgroundColor;
            case "labelColor" -> settings.labelColor;
            case "valueColor" -> settings.valueColor;
            default -> throw new IllegalArgumentException("Unknown F3 color: " + id);
        };
    }

    private static void setColor(F3DisplaySettings settings, String id, int value) {
        switch (id) {
            case "backgroundColor" -> settings.backgroundColor = value;
            case "labelColor" -> settings.labelColor = value;
            case "valueColor" -> settings.valueColor = value;
            default -> throw new IllegalArgumentException("Unknown F3 color: " + id);
        }
    }

    private static int nextColor(int current) {
        int[] colors = {0xFFFFFFFF, 0xFF000000, 0xFFFF0000, 0xFFFFFF00, 0xFF00FF00,
                0xFF00FFFF, 0xFF0000FF, 0xFFFF00FF, 0x55000000};
        for (int i = 0; i < colors.length; i++) if (colors[i] == current) return colors[(i + 1) % colors.length];
        return colors[0];
    }

    private void apply(F3DisplaySettings next) {
        try {
            hud.applyF3AndSave(next);
            failed = false;
        } catch (UncheckedIOException failure) {
            failed = true;
        }
    }

    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x99000000);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Changes are saved immediately; click values to cycle."), width / 2, 24, 0xBFFFFFFF);
        if (failed) context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Could not save F3 Display settings"), width / 2, height - 18, 0xFFFF7777);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) { close(); return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void close() { if (client != null) client.setScreen(parent); }
    @Override
    public boolean shouldPause() { return false; }
}
