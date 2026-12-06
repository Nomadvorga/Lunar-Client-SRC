package dev.renderhud.deobfuscated.communication;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

/** Native action pages; child modules keep their own portable settings/persistence policy. */
class CommunicationScreen extends Screen {
    protected final Screen parent;
    protected int row;
    protected String notice = "";
    private final List<ClickableWidget> scrolling = new ArrayList<>();
    private int scroll;
    CommunicationScreen(Screen parent) { this(parent, "Communication modules"); }
    CommunicationScreen(Screen parent, String title) { super(Text.literal(title)); this.parent = parent; }
    @Override protected void init() {
        begin();
        for (String id : new String[]{"audio-subtitles", "auto-text-actions", "auto-text-hotkey", "chat", "screenshot",
                "scrollable-tooltips", "sound-changer", "kill-sounds", "quickplay", "nick-hider", "radio"}) {
            button(id, () -> client.setScreen(CommunicationModules.screen(id, this)));
        }
        done();
    }
    protected void begin() { row = 34; scroll = 0; scrolling.clear(); }
    private void track(ClickableWidget widget) { scrolling.add(widget); updateVisibility(widget); }
    private void updateVisibility(ClickableWidget widget) { widget.visible = widget.getY() >= 32 && widget.getY() + widget.getHeight() < height - 47; }
    protected void button(String label, Runnable action) {
        track(addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
            try { action.run(); } catch (RuntimeException failure) { notice = failure.getMessage(); }
        }).dimensions(width / 2 - 150, row, 300, 20).build())); row += 23;
    }
    protected TextFieldWidget field(String label, String value) {
        label(label);
        TextFieldWidget field = addDrawableChild(new TextFieldWidget(textRenderer, width / 2 - 150, row, 300, 20, Text.literal(label)));
        field.setMaxLength(1000000); field.setText(value); track(field); row += 23; return field;
    }
    protected void label(String label) {
        var text = addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {})
                .dimensions(width / 2 - 150, row, 300, 20).build());
        text.active = false; track(text); row += 23;
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        int next = Math.clamp(scroll + (vertical > 0 ? -23 : vertical < 0 ? 23 : 0), 0, Math.max(0, row - height + 52));
        int delta = scroll - next; scroll = next;
        for (ClickableWidget widget : scrolling) { widget.setY(widget.getY() + delta); updateVisibility(widget); }
        return true;
    }
    protected void done() {
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), b -> close())
                .dimensions(width / 2 - 100, height - 25, 200, 20).build());
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override public void render(DrawContext draw, int x, int y, float delta) {
        draw.fill(0, 0, width, height, 0xf0151920);
        draw.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, -1);
        draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(notice == null ? "" : notice, width - 20), 10, height - 40, 0xffffcc88);
        super.render(draw, x, y, delta);
    }
    @Override public void close() { client.setScreen(parent); }
    @Override public boolean shouldPause() { return false; }
}
