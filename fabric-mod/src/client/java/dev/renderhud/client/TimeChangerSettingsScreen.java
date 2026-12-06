package dev.renderhud.client;

import dev.renderhud.modules.timechanger.TimeChangerMode;
import dev.renderhud.modules.timechanger.TimeChangerSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for the source-derived render-local Time Changer. */
final class TimeChangerSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    TimeChangerSettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Time Changer — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 38;
        toggle("Enabled", "enabled", left, top);
        toggle("Use real time", "useRealTime", left, top + 23);
        toggle("Time passage", "timePassage", left, top + 46);
        cycle("Fixed time", "timeChangerTime", left + 166, top);
        cycle("Horizon Y level", "horizonYLevel", left + 166, top + 23);
        cycle("Passage speed", "speed", left + 166, top + 46);
        addDrawableChild(ButtonWidget.builder(Text.literal("Mode: " + settings().mode()), button -> {
            TimeChangerSettings next = settings();
            next.useRealTime = false;
            next.timePassage = next.mode() == TimeChangerMode.FIXED;
            apply(next);
            button.setMessage(Text.literal("Mode: " + settings().mode()));
        }).dimensions(left, top + 69, 150, 20).build());

        int buttonsY = Math.min(height - 38, top + 115);
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(new TimeChangerSettings());
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private TimeChangerSettings settings() { return hud.timeChangerSettings(); }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            TimeChangerSettings next = settings();
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void cycle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(cycleLabel(label, id)), clicked -> {
            TimeChangerSettings next = settings();
            cycleValue(next, id);
            apply(next);
            clicked.setMessage(Text.literal(cycleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String cycleLabel(String label, String id) {
        TimeChangerSettings value = settings();
        return switch (id) {
            case "timeChangerTime" -> label + ": " + value.timeChangerTime;
            case "horizonYLevel" -> label + ": " + value.horizonYLevel;
            case "speed" -> label + ": " + String.format(Locale.ROOT, "%.0f", (double) value.speed);
            default -> label;
        };
    }

    private static boolean toggleValue(TimeChangerSettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "useRealTime" -> settings.useRealTime;
            case "timePassage" -> settings.timePassage;
            default -> throw new IllegalArgumentException("Unknown Time Changer toggle: " + id);
        };
    }

    private static void setToggle(TimeChangerSettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "useRealTime" -> settings.useRealTime = value;
            case "timePassage" -> settings.timePassage = value;
            default -> throw new IllegalArgumentException("Unknown Time Changer toggle: " + id);
        }
    }

    private static void cycleValue(TimeChangerSettings settings, String id) {
        switch (id) {
            case "timeChangerTime" -> settings.timeChangerTime = settings.timeChangerTime >= TimeChangerSettings.TIME_MAX
                    ? TimeChangerSettings.TIME_MIN : Math.min(TimeChangerSettings.TIME_MAX, settings.timeChangerTime + 1_000);
            case "horizonYLevel" -> settings.horizonYLevel = settings.horizonYLevel >= TimeChangerSettings.HORIZON_MAX
                    ? TimeChangerSettings.HORIZON_MIN : settings.horizonYLevel + 1;
            case "speed" -> settings.speed = settings.speed >= TimeChangerSettings.SPEED_MAX
                    ? TimeChangerSettings.SPEED_MIN : settings.speed + 1;
            default -> throw new IllegalArgumentException("Unknown Time Changer cycle: " + id);
        }
    }

    private void apply(TimeChangerSettings next) {
        try {
            hud.applyTimeChangerAndSave(next);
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
                Text.literal("Changes are saved immediately; values cycle on click."), width / 2, 24, 0xBFFFFFFF);
        if (failed) context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Could not save Time Changer settings"), width / 2, height - 18, 0xFFFF7777);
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
