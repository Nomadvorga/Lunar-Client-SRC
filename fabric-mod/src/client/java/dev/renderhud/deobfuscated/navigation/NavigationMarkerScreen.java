package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.markers.Markers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** Native flag picker replacing the unavailable WebOSR wheel. Explicit clicks place flags. */
final class NavigationMarkerScreen extends Screen {
    private final Screen parent;
    NavigationMarkerScreen(Screen parent) { super(Text.literal("Place a marker")); this.parent = parent; }
    protected void init() {
        for (int i = 0; i < Markers.Flag.values().length; i++) {
            var flag = Markers.Flag.values()[i];
            addDrawableChild(ButtonWidget.builder(Text.literal(flag.displayName()), b -> {
                close(); NavigationModules.markers.place(flag);
            }).dimensions(width / 2 - 70, height / 2 - 44 + i * 22, 140, 20).build());
        }
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xd018202b);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 65, -1);
        super.render(context, mouseX, mouseY, delta);
    }
    public void close() { client.setScreen(parent); }
    public boolean shouldPause() { return false; }
}
