package dev.renderhud.client;

import dev.renderhud.modules.zoom.ZoomSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for the source-derived Zoom runtime. */
final class ZoomSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    ZoomSettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Zoom — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 36;
        toggle("Enabled", "enabled", left, top);
        toggle("Toggle-key zoom", "toggleKeyZoom", left, top + 23);
        toggle("Smooth camera", "smoothCamera", left, top + 46);
        toggle("Smooth zoom", "smoothZoom", left, top + 69);
        toggle("Variable zoom", "variableZoom", left, top + 92);

        cycle("Zoom divisor", "zoomDivisor", left + 166, top);
        cycle("Scroll speed", "zoomScrollSpeed", left + 166, top + 23);
        cycle("Camera sensitivity", "cameraSensitivity", left + 166, top + 46);

        int buttonsY = Math.min(height - 38, top + 138);
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(new ZoomSettings());
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private ZoomSettings settings() { return hud.zoomSettings(); }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            ZoomSettings next = settings();
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void cycle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(cycleLabel(label, id)), clicked -> {
            ZoomSettings next = settings();
            cycleValue(next, id);
            apply(next);
            clicked.setMessage(Text.literal(cycleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String cycleLabel(String label, String id) {
        ZoomSettings value = settings();
        return switch (id) {
            case "zoomDivisor" -> label + ": " + value.zoomDivisor;
            case "zoomScrollSpeed" -> label + ": " + String.format(Locale.ROOT, "%.2f", value.zoomScrollSpeed);
            case "cameraSensitivity" -> label + ": " + String.format(Locale.ROOT, "%.2f", value.cameraSensitivity);
            default -> label;
        };
    }

    private static boolean toggleValue(ZoomSettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "toggleKeyZoom" -> settings.toggleKeyZoom;
            case "smoothCamera" -> settings.smoothCamera;
            case "smoothZoom" -> settings.smoothZoom;
            case "variableZoom" -> settings.variableZoom;
            default -> throw new IllegalArgumentException("Unknown Zoom toggle: " + id);
        };
    }

    private static void setToggle(ZoomSettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "toggleKeyZoom" -> settings.toggleKeyZoom = value;
            case "smoothCamera" -> settings.smoothCamera = value;
            case "smoothZoom" -> settings.smoothZoom = value;
            case "variableZoom" -> settings.variableZoom = value;
            default -> throw new IllegalArgumentException("Unknown Zoom toggle: " + id);
        }
    }

    private static void cycleValue(ZoomSettings settings, String id) {
        switch (id) {
            case "zoomDivisor" -> settings.zoomDivisor = settings.zoomDivisor >= ZoomSettings.DIVISOR_MAX
                    ? ZoomSettings.DIVISOR_MIN : settings.zoomDivisor + 1;
            case "zoomScrollSpeed" -> settings.zoomScrollSpeed = settings.zoomScrollSpeed >= ZoomSettings.SCROLL_SPEED_MAX
                    ? ZoomSettings.SCROLL_SPEED_MIN : Math.min(ZoomSettings.SCROLL_SPEED_MAX, settings.zoomScrollSpeed + .25f);
            case "cameraSensitivity" -> settings.cameraSensitivity = settings.cameraSensitivity >= ZoomSettings.SENSITIVITY_MAX
                    ? ZoomSettings.SENSITIVITY_MIN : Math.min(ZoomSettings.SENSITIVITY_MAX, settings.cameraSensitivity + .1f);
            default -> throw new IllegalArgumentException("Unknown Zoom cycle: " + id);
        }
    }

    private void apply(ZoomSettings next) {
        try {
            hud.applyZoomAndSave(next);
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
                Text.literal("Changes are saved immediately; C activates zoom."), width / 2, 24, 0xBFFFFFFF);
        if (failed) context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Could not save Zoom settings"), width / 2, height - 18, 0xFFFF7777);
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
