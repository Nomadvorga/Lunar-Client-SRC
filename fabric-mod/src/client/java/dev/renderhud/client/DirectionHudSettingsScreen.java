package dev.renderhud.client;

import dev.renderhud.core.DirectionHudSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for the source-derived Direction HUD runtime. */
final class DirectionHudSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    DirectionHudSettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Direction HUD — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 36;
        toggle("Enabled", "enabled", left, top);
        toggle("Background", "background", left, top + 23);
        toggle("Border", "border", left, top + 46);
        toggle("Show with Tab", "showWithTab", left, top + 69);
        toggle("Text shadow", "textShadow", left, top + 92);
        toggle("Bold directions", "boldDirections", left, top + 115);
        toggle("Show marker", "showMarker", left, top + 138);
        toggle("Show marker value", "showMarkerValue", left, top + 161);

        cycle("Style", "style", left + 166, top);
        cycle("Scale", "scale", left + 166, top + 23);
        cycle("Width", "width", left + 166, top + 46);
        cycle("Border thickness", "borderThickness", left + 166, top + 69);
        cycle("Teammate side", "teammates", left + 166, top + 92);
        cycle("Waypoint side", "waypoints", left + 166, top + 115);
        cycle("External side", "externalMarkers", left + 166, top + 138);

        int buttonsY = Math.min(height - 38, top + 184);
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(DirectionHudSettings.defaults());
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private DirectionHudSettings settings() {
        return hud.directionState().settings().copy();
    }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            DirectionHudSettings next = settings();
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void cycle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(cycleLabel(label, id)), clicked -> {
            DirectionHudSettings next = settings();
            cycleValue(next, id);
            apply(next);
            clicked.setMessage(Text.literal(cycleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String cycleLabel(String label, String id) {
        DirectionHudSettings value = settings();
        return switch (id) {
            case "style" -> label + ": " + value.style.id();
            case "scale" -> label + ": " + String.format(Locale.ROOT, "%.2f", value.scale);
            case "width" -> label + ": " + String.format(Locale.ROOT, "%.0f", value.width);
            case "borderThickness" -> label + ": " + String.format(Locale.ROOT, "%.2f", value.borderThickness);
            case "teammates" -> label + ": " + value.teammates;
            case "waypoints" -> label + ": " + value.waypoints;
            case "externalMarkers" -> label + ": " + value.externalMarkers;
            default -> label;
        };
    }

    private static boolean toggleValue(DirectionHudSettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "background" -> settings.background;
            case "border" -> settings.border;
            case "showWithTab" -> settings.showWithTab;
            case "textShadow" -> settings.textShadow;
            case "boldDirections" -> settings.boldDirections;
            case "showMarker" -> settings.showMarker;
            case "showMarkerValue" -> settings.showMarkerValue;
            default -> throw new IllegalArgumentException("Unknown Direction toggle: " + id);
        };
    }

    private static void setToggle(DirectionHudSettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "background" -> settings.background = value;
            case "border" -> settings.border = value;
            case "showWithTab" -> settings.showWithTab = value;
            case "textShadow" -> settings.textShadow = value;
            case "boldDirections" -> settings.boldDirections = value;
            case "showMarker" -> settings.showMarker = value;
            case "showMarkerValue" -> settings.showMarkerValue = value;
            default -> throw new IllegalArgumentException("Unknown Direction toggle: " + id);
        }
    }

    private static void cycleValue(DirectionHudSettings settings, String id) {
        switch (id) {
            case "style" -> settings.style = next(settings.style);
            case "scale" -> settings.scale = settings.scale >= 5.0 ? 0.25 : Math.min(5.0, settings.scale + 0.25);
            case "width" -> settings.width = settings.width >= DirectionHudSettings.WIDTH_MAX
                    ? DirectionHudSettings.WIDTH_MIN : Math.min(DirectionHudSettings.WIDTH_MAX, settings.width + 20.0f);
            case "borderThickness" -> settings.borderThickness = settings.borderThickness >= 3.0f
                    ? 0.5f : Math.min(3.0f, settings.borderThickness + 0.5f);
            case "teammates" -> settings.teammates = next(settings.teammates);
            case "waypoints" -> settings.waypoints = next(settings.waypoints);
            case "externalMarkers" -> settings.externalMarkers = next(settings.externalMarkers);
            default -> throw new IllegalArgumentException("Unknown Direction cycle: " + id);
        }
    }

    private static <E extends Enum<E>> E next(E value) {
        E[] values = value.getDeclaringClass().getEnumConstants();
        return values[(value.ordinal() + 1) % values.length];
    }

    private void apply(DirectionHudSettings next) {
        try {
            hud.applyDirectionAndSave(next);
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
                Text.literal("Could not save Direction HUD settings"), width / 2, height - 18, 0xFFFF7777);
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
