package dev.renderhud.client;

import dev.renderhud.core.CoordinatesSettings;
import dev.renderhud.menu.NativeCoordinatesSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.io.UncheckedIOException;

/** Native Minecraft settings page for the recovered Coordinates option schema. */
final class CoordinatesSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    CoordinatesSettingsScreen(RenderHudClient hud) {
        this(hud, null);
    }

    CoordinatesSettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Coordinates HUD — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = width / 2 - 150;
        int top = 34;
        toggle("Enabled", "enabled", left, top);
        toggle("Text shadow", "textShadow", left, top + 23);
        toggle("Show while typing", "showWhileTyping", left, top + 46);
        toggle("Background", "background", left, top + 69);
        toggle("Border", "border", left, top + 92);
        toggle("Decimal coordinates", "decimalCoordinates", left, top + 115);
        toggle("Move children individually", "moveChildrenIndividually", left, top + 138);
        number("Scale", left + 156, top, true);
        number("Border thickness", left + 156, top + 46, false);
        addDrawableChild(ButtonWidget.builder(Text.literal("Background color: "
                        + hex(hud.coordinatesSettings().backgroundColor)), button -> cycleColor(true))
                .dimensions(left + 156, top + 92, 144, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Border color: "
                        + hex(hud.coordinatesSettings().borderColor)), button -> cycleColor(false))
                .dimensions(left + 156, top + 115, 144, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(new CoordinatesSettings());
            clearAndInit();
        }).dimensions(left, top + 174, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, top + 174, 200, 20).build());
        if (hud.coordinatesSettings().moveChildrenIndividually) {
            int moverTop = top + 205;
            var rows = dev.renderhud.core.CoordinatesHudLayout.Row.values();
            for (int index = 0; index < rows.length; index++) {
                var row = rows[index];
                int y = moverTop + index * 23;
                addDrawableChild(ButtonWidget.builder(Text.literal(row.name()), button -> { })
                        .dimensions(left, y, 60, 20).build());
                nudgeButton(row, "-X", -1.0f, 0.0f, left + 62, y);
                nudgeButton(row, "+X", 1.0f, 0.0f, left + 124, y);
                nudgeButton(row, "-Y", 0.0f, -1.0f, left + 186, y);
                nudgeButton(row, "+Y", 0.0f, 1.0f, left + 248, y);
                addDrawableChild(ButtonWidget.builder(Text.literal("reset"), button -> {
                            try {
                                hud.resetCoordinatesChild(row);
                            } catch (UncheckedIOException failure) {
                                failed = true;
                            }
                        }).dimensions(left + 310, y, 60, 20).build());
            }
        }
    }

    private void nudgeButton(dev.renderhud.core.CoordinatesHudLayout.Row row, String label,
                             float deltaX, float deltaY, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), button -> {
            try {
                hud.nudgeCoordinatesChild(row, deltaX, deltaY);
            } catch (UncheckedIOException failure) {
                failed = true;
            }
        }).dimensions(x, y, 60, 20).build());
    }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label + ": " + (toggleValue(id) ? "ON" : "OFF")), button -> {
            CoordinatesSettings next = NativeCoordinatesSettings.copy(hud.coordinatesSettings());
            switch (id) {
                case "enabled" -> next.enabled = !next.enabled;
                case "textShadow" -> next.textShadow = !next.textShadow;
                case "showWhileTyping" -> next.showWhileTyping = !next.showWhileTyping;
                case "background" -> next.background = !next.background;
                case "border" -> next.border = !next.border;
                case "decimalCoordinates" -> next.decimalCoordinates = !next.decimalCoordinates;
                case "moveChildrenIndividually" -> next.moveChildrenIndividually = !next.moveChildrenIndividually;
                default -> throw new IllegalArgumentException(id);
            }
            apply(next);
            button.setMessage(Text.literal(label + ": " + (toggleValue(id) ? "ON" : "OFF")));
        }).dimensions(x, y, 144, 20).build());
    }

    private void number(String label, int x, int y, boolean scale) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label + ": "
                        + String.format(java.util.Locale.ROOT, "%.2f", scale
                        ? hud.coordinatesSettings().scale : hud.coordinatesSettings().borderThickness)), button -> {
                    CoordinatesSettings next = NativeCoordinatesSettings.copy(hud.coordinatesSettings());
                    if (scale) next.scale += .05; else next.borderThickness += .5f;
                    apply(next);
                    button.setMessage(Text.literal(label + ": " + String.format(java.util.Locale.ROOT, "%.2f",
                            scale ? hud.coordinatesSettings().scale : hud.coordinatesSettings().borderThickness)));
                }).dimensions(x, y, 144, 20).build());
    }

    private void cycleColor(boolean background) {
        CoordinatesSettings next = NativeCoordinatesSettings.copy(hud.coordinatesSettings());
        int[] colors = {0x6F000000, 0xAA101820, 0xAA202010, 0xAA201020};
        int current = background ? next.backgroundColor : next.borderColor;
        int index = 0;
        for (int i = 0; i < colors.length; i++) if (colors[i] == current) index = i;
        if (background) next.backgroundColor = colors[(index + 1) % colors.length];
        else next.borderColor = colors[(index + 1) % colors.length];
        apply(next);
        clearAndInit();
    }

    private boolean toggleValue(String id) {
        return NativeCoordinatesSettings.toggleValue(hud.coordinatesSettings(), id);
    }

    private void apply(CoordinatesSettings next) {
        try {
            hud.applyCoordinatesAndSave(next);
            failed = false;
        } catch (UncheckedIOException failure) {
            failed = true;
        }
    }

    private static String hex(int color) {
        return String.format(java.util.Locale.ROOT, "#%08X", color);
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
                Text.literal("F7 opens this page; settings are saved immediately."), width / 2, 24, 0xBFFFFFFF);
        if (failed) context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("Could not save Coordinates settings"), width / 2, height - 24, 0xFFFF7777);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }
}
