package dev.renderhud.client;

import dev.renderhud.core.ArmorStatusSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.UncheckedIOException;
import java.util.Locale;

/** Native settings page for the local Minecraft-backed Armor Status HUD. */
final class ArmorStatusSettingsScreen extends Screen {
    private final RenderHudClient hud;
    private final Screen parent;
    private boolean failed;

    ArmorStatusSettingsScreen(RenderHudClient hud, Screen parent) {
        super(Text.literal("Armor Status HUD — native settings"));
        this.hud = hud;
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = Math.max(12, width / 2 - 160);
        int top = 36;
        toggle("Enabled", "enabled", left, top);
        toggle("Show while typing", "showWhileTyping", left, top + 23);
        toggle("Move armor individually", "moveArmorIndividually", left, top + 46);
        toggle("Text shadow", "textShadow", left, top + 69);
        toggle("Damage overlay", "damageOverlay", left, top + 92);
        toggle("Item damage", "itemDamage", left, top + 115);
        toggle("Armor damage", "armorDamage", left, top + 138);
        toggle("Max damage", "maxDamage", left, top + 161);
        toggle("Item name", "itemName", left, top + 184);
        toggle("Item count", "itemCount", left, top + 207);

        cycle("Scale", "scale", left + 166, top);
        cycle("Durability position", "durabilityPosition", left + 166, top + 23);
        cycle("List mode", "listMode", left + 166, top + 46);
        cycle("Damage display", "damageDisplay", left + 166, top + 69);
        cycle("Damage threshold", "damageThreshold", left + 166, top + 92);
        toggle("Static damage colors", "staticDamageColors", left + 166, top + 115);
        color("Name color", "nameTextColor", left + 166, top + 138);
        color("Lowest color", "lowestColor", left + 166, top + 161);
        color("Low color", "lowColor", left + 166, top + 184);
        color("Medium color", "mediumColor", left + 166, top + 207);
        color("High color", "highColor", left + 166, top + 230);
        color("Highest color", "highestColor", left + 166, top + 253);

        int buttonsY = Math.min(height - 38, top + 278);
        addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), button -> {
            apply(ArmorStatusSettings.defaults());
            clearAndInit();
        }).dimensions(left, buttonsY, 94, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(left + 100, buttonsY, 200, 20).build());
    }

    private ArmorStatusSettings settings() {
        return hud.armorState().settings().copy();
    }

    private void toggle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(toggleLabel(label, id)), clicked -> {
            ArmorStatusSettings next = settings();
            setToggle(next, id, !toggleValue(next, id));
            apply(next);
            clicked.setMessage(Text.literal(toggleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void cycle(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(cycleLabel(label, id)), clicked -> {
            ArmorStatusSettings next = settings();
            cycleValue(next, id);
            apply(next);
            clicked.setMessage(Text.literal(cycleLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private void color(String label, String id, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(colorLabel(label, id)), clicked -> {
            ArmorStatusSettings next = settings();
            setColor(next, id, nextColor(colorValue(next, id)));
            apply(next);
            clicked.setMessage(Text.literal(colorLabel(label, id)));
        }).dimensions(x, y, 150, 20).build());
    }

    private String toggleLabel(String label, String id) {
        return label + ": " + (toggleValue(settings(), id) ? "ON" : "OFF");
    }

    private String cycleLabel(String label, String id) {
        ArmorStatusSettings settings = settings();
        return switch (id) {
            case "scale" -> label + ": " + String.format(Locale.ROOT, "%.2f", settings.scale);
            case "durabilityPosition" -> label + ": " + settings.durabilityPosition;
            case "listMode" -> label + ": " + settings.listMode;
            case "damageDisplay" -> label + ": " + settings.damageDisplay;
            case "damageThreshold" -> label + ": " + settings.damageThreshold;
            default -> label;
        };
    }

    private String colorLabel(String label, String id) {
        return label + ": " + String.format(Locale.ROOT, "#%08X", colorValue(settings(), id));
    }

    private static boolean toggleValue(ArmorStatusSettings settings, String id) {
        return switch (id) {
            case "enabled" -> settings.enabled;
            case "showWhileTyping" -> settings.showWhileTyping;
            case "moveArmorIndividually" -> settings.moveArmorIndividually;
            case "textShadow" -> settings.textShadow;
            case "damageOverlay" -> settings.damageOverlay;
            case "itemDamage" -> settings.itemDamage;
            case "armorDamage" -> settings.armorDamage;
            case "maxDamage" -> settings.maxDamage;
            case "itemName" -> settings.itemName;
            case "itemCount" -> settings.itemCount;
            case "staticDamageColors" -> settings.staticDamageColors;
            default -> throw new IllegalArgumentException("Unknown Armor toggle: " + id);
        };
    }

    private static void setToggle(ArmorStatusSettings settings, String id, boolean value) {
        switch (id) {
            case "enabled" -> settings.enabled = value;
            case "showWhileTyping" -> settings.showWhileTyping = value;
            case "moveArmorIndividually" -> settings.moveArmorIndividually = value;
            case "textShadow" -> settings.textShadow = value;
            case "damageOverlay" -> settings.damageOverlay = value;
            case "itemDamage" -> settings.itemDamage = value;
            case "armorDamage" -> settings.armorDamage = value;
            case "maxDamage" -> settings.maxDamage = value;
            case "itemName" -> settings.itemName = value;
            case "itemCount" -> settings.itemCount = value;
            case "staticDamageColors" -> settings.staticDamageColors = value;
            default -> throw new IllegalArgumentException("Unknown Armor toggle: " + id);
        }
    }

    private static void cycleValue(ArmorStatusSettings settings, String id) {
        switch (id) {
            case "scale" -> settings.scale = settings.scale >= 5 ? .25 : Math.min(5, settings.scale + .5);
            case "durabilityPosition" -> settings.durabilityPosition = next(settings.durabilityPosition);
            case "listMode" -> settings.listMode = next(settings.listMode);
            case "damageDisplay" -> settings.damageDisplay = next(settings.damageDisplay);
            case "damageThreshold" -> settings.damageThreshold = next(settings.damageThreshold);
            default -> throw new IllegalArgumentException("Unknown Armor cycle: " + id);
        }
    }

    private static <E extends Enum<E>> E next(E value) {
        E[] values = value.getDeclaringClass().getEnumConstants();
        return values[(value.ordinal() + 1) % values.length];
    }

    private static int colorValue(ArmorStatusSettings settings, String id) {
        return switch (id) {
            case "nameTextColor" -> settings.nameTextColor;
            case "lowestColor" -> settings.lowestColor;
            case "lowColor" -> settings.lowColor;
            case "mediumLowColor" -> settings.mediumLowColor;
            case "mediumColor" -> settings.mediumColor;
            case "highColor" -> settings.highColor;
            case "highestColor" -> settings.highestColor;
            default -> throw new IllegalArgumentException("Unknown Armor color: " + id);
        };
    }

    private static void setColor(ArmorStatusSettings settings, String id, int value) {
        switch (id) {
            case "nameTextColor" -> settings.nameTextColor = value;
            case "lowestColor" -> settings.lowestColor = value;
            case "lowColor" -> settings.lowColor = value;
            case "mediumLowColor" -> settings.mediumLowColor = value;
            case "mediumColor" -> settings.mediumColor = value;
            case "highColor" -> settings.highColor = value;
            case "highestColor" -> settings.highestColor = value;
            default -> throw new IllegalArgumentException("Unknown Armor color: " + id);
        }
    }

    private static int nextColor(int current) {
        int[] colors = {0xFFFFFFFF, 0xFF000000, 0xFFFF0000, 0xFFFFFF00, 0xFF00FF00, 0xFF0000FF,
                0xFFFF00FF, 0xFF808080};
        for (int i = 0; i < colors.length; i++) if (colors[i] == current) return colors[(i + 1) % colors.length];
        return colors[0];
    }

    private void apply(ArmorStatusSettings next) {
        try {
            hud.applyArmorAndSave(next);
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
                Text.literal("Could not save Armor Status settings"), width / 2, height - 18, 0xFFFF7777);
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
