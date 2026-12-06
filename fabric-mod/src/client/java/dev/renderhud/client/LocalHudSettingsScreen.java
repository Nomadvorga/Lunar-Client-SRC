package dev.renderhud.client;

import dev.renderhud.core.LocalHudModule;
import dev.renderhud.core.LocalHudSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for a locally complete scalar HUD module. */
final class LocalHudSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final LocalHudModule module;
    private final Screen parent;
    private boolean failed;

    LocalHudSettingsScreen(RenderHudClient hud, LocalHudModule module, Screen parent) {
        super(Text.literal(module.displayName() + " HUD — native settings"));
        this.hud = hud;
        this.module = module;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 38;
        addToggle("Enabled", "enabled", left, top);
        addToggle("Text shadow", "textShadow", left, top + 23);
        addToggle("Brackets", "brackets", left, top + 46);
        addToggle("Background", "background", left, top + 69);
        addToggle("Static background width", "staticBackgroundWidth", left, top + 92);
        addToggle("Static background height", "staticBackgroundHeight", left, top + 115);
        addToggle("Border", "border", left, top + 138);

        addNumber("Scale", "scale", left + 166, top);
        addNumber("Background width", "backgroundWidth", left + 166, top + 23);
        addNumber("Background height", "backgroundHeight", left + 166, top + 46);
        addNumber("Border thickness", "borderThickness", left + 166, top + 69);
        addColor("Background color", "backgroundColor", left + 166, top + 92);
        addColor("Border color", "borderColor", left + 166, top + 115);
        addColor("Text color", "textColor", left + 166, top + 138);
        addColor("Bracket color", "bracketColor", left + 166, top + 161);

        int extra = top + 184;
        switch (module) {
            case CLOCK -> {
                addToggle("Military time", "militaryTime", left, extra);
                addToggle("Show AM/PM", "showAmPm", left, extra + 23);
            }
            case MEMORY -> {
                addToggle("Color based on usage", "colorBasedOnUsage", left, extra);
                addColor("Low memory color", "lowMemoryColor", left + 166, extra);
                addColor("Medium memory color", "mediumMemoryColor", left + 166, extra + 23);
                addColor("High memory color", "highMemoryColor", left + 166, extra + 46);
                addToggle("Display mode: " + settings().memoryDisplayMode.id(), "memoryDisplayMode", left, extra + 23);
            }
            case DAY_COUNTER -> addToggle("Use world time", "useWorldType", left, extra);
            case PLAYTIME -> addToggle("Display format: " + settings().playtimeDisplayOption,
                    "playtimeDisplayOption", left, extra);
        }

        int buttonsY = Math.min(height - 38, extra + (module == LocalHudModule.MEMORY ? 82 : 52));
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(LocalHudSettings.defaults(module));
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private LocalHudSettings settings() {
        return hud.localHudState(module).settings().copy();
    }

    private void addToggle(String label, String id, int x, int y) {
        ButtonWidget button = ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            LocalHudSettings next = settings();
            if (id.equals("memoryDisplayMode") || id.equals("playtimeDisplayOption")) {
                if (id.equals("memoryDisplayMode")) next.memoryDisplayMode = nextMemoryMode(next.memoryDisplayMode);
                else next.playtimeDisplayOption = nextPlaytimeOption(next.playtimeDisplayOption);
                apply(next);
                clearAndInit();
                return;
            }
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build();
        addDrawableChild(button);
    }

    private void addNumber(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(numberLabel(label, id)), clicked -> {
            LocalHudSettings next = settings();
            setNumber(next, id, increment(id, numberValue(next, id)));
            apply(next);
            clicked.setMessage(Text.literal(numberLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void addColor(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(colorLabel(label, id)), clicked -> {
            LocalHudSettings next = settings();
            setColor(next, id, nextColor(colorValue(next, id)));
            apply(next);
            clicked.setMessage(Text.literal(colorLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        if (id.equals("memoryDisplayMode") || id.equals("playtimeDisplayOption")) return label;
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String numberLabel(String label, String id) {
        return label + ": " + String.format(Locale.ROOT, "%.2f", numberValue(settings(), id));
    }

    private String colorLabel(String label, String id) {
        return label + ": " + String.format(Locale.ROOT, "#%08X", colorValue(settings(), id));
    }

    private static boolean toggleValue(LocalHudSettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "textShadow" -> settings.textShadow;
            case "brackets" -> settings.brackets;
            case "background" -> settings.background;
            case "staticBackgroundWidth" -> settings.staticBackgroundWidth;
            case "staticBackgroundHeight" -> settings.staticBackgroundHeight;
            case "border" -> settings.border;
            case "militaryTime" -> settings.militaryTime;
            case "showAmPm" -> settings.showAmPm;
            case "useWorldType" -> settings.useWorldType;
            case "colorBasedOnUsage" -> settings.colorBasedOnUsage;
            default -> throw new IllegalArgumentException("Unknown local HUD toggle: " + id);
        };
    }

    private static void setToggle(LocalHudSettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "textShadow" -> settings.textShadow = value;
            case "brackets" -> settings.brackets = value;
            case "background" -> settings.background = value;
            case "staticBackgroundWidth" -> settings.staticBackgroundWidth = value;
            case "staticBackgroundHeight" -> settings.staticBackgroundHeight = value;
            case "border" -> settings.border = value;
            case "militaryTime" -> settings.militaryTime = value;
            case "showAmPm" -> settings.showAmPm = value;
            case "useWorldType" -> settings.useWorldType = value;
            case "colorBasedOnUsage" -> settings.colorBasedOnUsage = value;
            default -> throw new IllegalArgumentException("Unknown local HUD toggle: " + id);
        }
    }

    private static double numberValue(LocalHudSettings settings, String id) {
        return switch (id) {
            case "scale" -> settings.scale;
            case "backgroundWidth" -> settings.backgroundWidth;
            case "backgroundHeight" -> settings.backgroundHeight;
            case "borderThickness" -> settings.borderThickness;
            default -> throw new IllegalArgumentException("Unknown local HUD number: " + id);
        };
    }

    private static void setNumber(LocalHudSettings settings, String id, double value) {
        switch (id) {
            case "scale" -> settings.scale = value;
            case "backgroundWidth" -> settings.backgroundWidth = (int) Math.round(value);
            case "backgroundHeight" -> settings.backgroundHeight = (int) Math.round(value);
            case "borderThickness" -> settings.borderThickness = (float) value;
            default -> throw new IllegalArgumentException("Unknown local HUD number: " + id);
        }
    }

    private double increment(String id, double value) {
        double step = id.equals("scale") || id.equals("borderThickness") ? 0.5 : 1;
        double max = switch (id) {
            case "scale" -> 5;
            case "backgroundWidth" -> module.maxBackgroundWidth();
            case "backgroundHeight" -> 22;
            case "borderThickness" -> 3;
            default -> value;
        };
        double min = switch (id) {
            case "scale" -> 0.25;
            case "backgroundWidth" -> module.minBackgroundWidth();
            case "backgroundHeight" -> 10;
            case "borderThickness" -> 0.5;
            default -> value;
        };
        double next = value + step;
        return next > max ? min : next;
    }

    private static int colorValue(LocalHudSettings settings, String id) {
        return switch (id) {
            case "backgroundColor" -> settings.backgroundColor;
            case "borderColor" -> settings.borderColor;
            case "textColor" -> settings.textColor;
            case "bracketColor" -> settings.bracketColor;
            case "lowMemoryColor" -> settings.lowMemoryColor;
            case "mediumMemoryColor" -> settings.mediumMemoryColor;
            case "highMemoryColor" -> settings.highMemoryColor;
            default -> throw new IllegalArgumentException("Unknown local HUD color: " + id);
        };
    }

    private static void setColor(LocalHudSettings settings, String id, int value) {
        switch (id) {
            case "backgroundColor" -> settings.backgroundColor = value;
            case "borderColor" -> settings.borderColor = value;
            case "textColor" -> settings.textColor = value;
            case "bracketColor" -> settings.bracketColor = value;
            case "lowMemoryColor" -> settings.lowMemoryColor = value;
            case "mediumMemoryColor" -> settings.mediumMemoryColor = value;
            case "highMemoryColor" -> settings.highMemoryColor = value;
            default -> throw new IllegalArgumentException("Unknown local HUD color: " + id);
        }
    }

    private static int nextColor(int current) {
        int[] colors = {0xFFFFFFFF, 0xFF000000, 0xFFFF0000, 0xFFFFFF00, 0xFF00FF00, 0xFF00FFFF,
                0xFF0000FF, 0xFFFF00FF, 0x6F000000, 0x9F000000};
        for (int i = 0; i < colors.length; i++) if (colors[i] == current) return colors[(i + 1) % colors.length];
        return colors[0];
    }

    private static LocalHudSettings.MemoryDisplayMode nextMemoryMode(LocalHudSettings.MemoryDisplayMode current) {
        LocalHudSettings.MemoryDisplayMode[] values = LocalHudSettings.MemoryDisplayMode.values();
        return values[(current.ordinal() + 1) % values.length];
    }

    private static LocalHudSettings.PlaytimeDisplayOption nextPlaytimeOption(
            LocalHudSettings.PlaytimeDisplayOption current) {
        LocalHudSettings.PlaytimeDisplayOption[] values = LocalHudSettings.PlaytimeDisplayOption.values();
        return values[(current.ordinal() + 1) % values.length];
    }

    private void apply(LocalHudSettings next) {
        try {
            hud.applyLocalHudAndSave(module, next);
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
                Text.literal("Could not save " + module.displayName() + " settings"), width / 2, height - 18, 0xFFFF7777);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
