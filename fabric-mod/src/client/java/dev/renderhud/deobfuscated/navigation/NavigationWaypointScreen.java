package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.Waypoint;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.Locale;

final class NavigationWaypointScreen extends Screen {
    private final Screen parent;
    private final Waypoint original;
    private final double px, py, pz;
    private TextFieldWidget name, x, y, z, color;
    private String notice = "";
    NavigationWaypointScreen(Screen parent, Waypoint original, double x, double y, double z) {
        super(Text.literal(original == null ? "Add waypoint" : "Edit waypoint"));
        this.parent = parent; this.original = original; px = x; py = y; pz = z;
    }
    private TextFieldWidget field(int x, int y, int width, String label, String value) {
        var field = addDrawableChild(new TextFieldWidget(textRenderer, x, y, width, 20, Text.literal(label)));
        field.setMaxLength(128); field.setText(value); return field;
    }
    protected void init() {
        int span = Math.min(340, width - 24), left = (width - span) / 2, third = (span - 12) / 3;
        name = field(left, 48, span, "Name", name == null ? original == null ? "Waypoint" : original.name : name.getText());
        x = field(left, 90, third, "X", x == null ? number(px) : x.getText());
        y = field(left + third + 6, 90, third, "Y", y == null ? number(py) : y.getText());
        z = field(left + (third + 6) * 2, 90, third, "Z", z == null ? number(pz) : z.getText());
        color = field(left, 132, span, "RGB hex", color == null ? String.format(Locale.ROOT, "%06X", original == null ? 0x5ed9cb : original.renderConfig.color.value & 0xffffff) : color.getText());
        addDrawableChild(ButtonWidget.builder(Text.literal("Save"), b -> save()).dimensions(left, height - 32, span / 2 - 3, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Cancel"), b -> close()).dimensions(left + span / 2 + 3, height - 32, span / 2 - 3, 20).build());
        setInitialFocus(name);
    }
    private static String number(double value) { return String.format(Locale.ROOT, "%.2f", value); }
    private void save() {
        try {
            String label = name.getText().strip();
            double px = Double.parseDouble(x.getText()), py = Double.parseDouble(y.getText()), pz = Double.parseDouble(z.getText());
            if (label.isEmpty() || !Double.isFinite(px) || !Double.isFinite(py) || !Double.isFinite(pz)) throw new IllegalArgumentException();
            String hex = color.getText().replaceFirst("^#", "");
            if (!hex.matches("[0-9a-fA-F]{6}")) throw new IllegalArgumentException();
            int rgb = Integer.parseInt(hex, 16) | 0xff000000;
            var bridge = NavigationModules.waypoints;
            if (original == null) {
                if (!bridge.add(label, px, py, pz, rgb)) { notice = "That name already exists in this world."; return; }
            } else {
                if (bridge.manager.waypoints.stream().anyMatch(w -> w != original && w.server.equals(original.server) && w.world.equals(original.world) && w.name.equals(label))) {
                    notice = "That name already exists in this world."; return;
                }
                original.name = label; original.location = new Waypoint.Vec3(px, py, pz); original.distance = -1;
                if (original.renderConfig == Waypoint.RenderConfig.DEFAULT) { original.renderConfig = new Waypoint.RenderConfig(); }
                original.renderConfig.color.value = rgb; original.renderConfig.color.chroma = false;
                bridge.manager.saveFile(); bridge.manager.publish();
            }
            close();
        } catch (IllegalArgumentException failure) { notice = "Enter a name, finite coordinates and a six-digit RGB color."; }
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xf018202b);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 14, -1);
        int span = Math.min(340, width - 24), left = (width - span) / 2, third = (span - 12) / 3;
        context.drawTextWithShadow(textRenderer, "Name", left, 36, -1);
        context.drawTextWithShadow(textRenderer, "X", left, 78, -1); context.drawTextWithShadow(textRenderer, "Y", left + third + 6, 78, -1);
        context.drawTextWithShadow(textRenderer, "Z", left + (third + 6) * 2, 78, -1);
        context.drawTextWithShadow(textRenderer, "Color · RGB hex", left, 120, -1);
        context.drawCenteredTextWithShadow(textRenderer, textRenderer.trimToWidth(notice, width - 16), width / 2, 168, 0xffffba82);
        super.render(context, mouseX, mouseY, delta);
    }
    public void close() { client.setScreen(parent); }
    public boolean shouldPause() { return false; }
}
