package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.itemtracker.ItemTracker;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/** Edits the portable accessors that the root public-field settings editor cannot expose. */
final class NavigationTrackerScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget duration, blacklist, ignored;
    private String notice = "";
    NavigationTrackerScreen(Screen parent) { super(Text.literal("Item tracker filters")); this.parent = parent; }
    private TextFieldWidget field(int y, String label, String value) {
        int span = Math.min(450, width - 24);
        var field = addDrawableChild(new TextFieldWidget(textRenderer, (width - span) / 2, y, span, 20, Text.literal(label)));
        field.setMaxLength(2048); field.setText(value); return field;
    }
    protected void init() {
        var state = NavigationModules.tracker.owner.save();
        duration = field(46, "Popup seconds", duration == null ? Float.toString(state.popupDurationSec()) : duration.getText());
        blacklist = field(88, "Hidden item names", blacklist == null ? String.join(", ", state.itemBlacklist()) : blacklist.getText());
        ignored = field(130, "Ignored slots", ignored == null ? String.join(", ", state.ignoreSlots()) : ignored.getText());
        addDrawableChild(ButtonWidget.builder(Text.literal("Save"), b -> save()).dimensions(width / 2 - 104, height - 30, 100, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Cancel"), b -> close()).dimensions(width / 2 + 4, height - 30, 100, 20).build());
    }
    private static List<String> split(String input) { return Arrays.stream(input.split(",")).map(String::strip).filter(s -> !s.isEmpty()).toList(); }
    private void save() {
        try {
            float seconds = Float.parseFloat(duration.getText());
            if (!Float.isFinite(seconds) || seconds < .1f || seconds > 30) throw new IllegalArgumentException();
            var slots = split(ignored.getText());
            for (String slot : slots) if (ItemTracker.parseSlot(slot) < 1 || ItemTracker.parseSlot(slot) > 41) throw new IllegalArgumentException();
            var bridge = NavigationModules.tracker; var s = bridge.owner.save();
            bridge.owner.load(new ItemTracker.State(s.enabled(), s.textShadow(), s.skyblockOnly(), seconds,
                    split(blacklist.getText()).stream().map(value -> value.toLowerCase(Locale.ROOT)).toList(), slots, s.position(), s.scale()));
            PortableModuleRegistry.instance().save(bridge); close();
        } catch (IllegalArgumentException invalid) { notice = "Use 0.1–30 seconds and valid slot names."; }
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xf018202b);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, -1);
        int left = (width - Math.min(450, width - 24)) / 2;
        context.drawTextWithShadow(textRenderer, "Popup seconds (0.1–30)", left, 34, -1);
        context.drawTextWithShadow(textRenderer, "Hidden names · comma separated", left, 76, -1);
        context.drawTextWithShadow(textRenderer, "Ignored slots · hotbar:1, offhand, boots, helmet", left, 118, -1);
        context.drawCenteredTextWithShadow(textRenderer, textRenderer.trimToWidth(notice, width - 16), width / 2, 164, 0xffffba82);
        super.render(context, mouseX, mouseY, delta);
    }
    public void close() { client.setScreen(parent); }
    public boolean shouldPause() { return false; }
}
