package dev.renderhud.deobfuscated.navigation;

import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.lunarmodules.modules.waypoints.Waypoint;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.Comparator;
import java.util.List;

final class NavigationScreen extends Screen {
    private final Screen parent;
    private int page;
    NavigationScreen(Screen parent) { super(Text.literal("Navigation")); this.parent = parent; }
    private int capacity() { return Math.max(1, (height - 216) / 22); }
    private void button(String label, int x, int y, int width, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run()).dimensions(x, y, width, 20).build());
    }
    protected void init() {
        clearChildren();
        int left = Math.max(8, (width - 440) / 2), span = width - left * 2, half = (span - 6) / 2;
        List<NavigationBridge> modules = List.of(NavigationModules.map, NavigationModules.waypoints, NavigationModules.markers,
                NavigationModules.cui, NavigationModules.waila, NavigationModules.tracker, NavigationModules.tnt);
        for (int i = 0; i < modules.size(); i++) {
            var bridge = modules.get(i);
            var button = addDrawableChild(ButtonWidget.builder(Text.literal(bridge.id() + ": " + (bridge.enabled() ? "ON" : "OFF")), b -> {
                bridge.enabled(!bridge.enabled()); PortableModuleRegistry.instance().save(bridge); init();
            }).dimensions(left + i % 2 * (half + 6), 30 + i / 2 * 22, half, 20).build());
            button.setTooltip(Tooltip.of(Text.literal(bridge.limitations())));
        }
        button("Open map", left, 122, half, () -> NavigationModules.openMap(this));
        button("Add waypoint", left + half + 6, 122, half, () -> NavigationModules.openWaypoint(this));
        var manager = NavigationModules.waypoints.manager;
        var identity = NavigationIdentity.server(client);
        List<Waypoint> values = manager.waypoints.stream().filter(w -> w.server.equals(identity)).sorted(Comparator.comparing(w -> w.name)).toList();
        page = Math.clamp(page, 0, Math.max(0, (values.size() - 1) / capacity()));
        for (int n = 0, i = page * capacity(); i < values.size() && n < capacity(); n++, i++) {
            Waypoint value = values.get(i); int y = 162 + n * 22;
            String name = textRenderer.trimToWidth(value.name, Math.max(25, span - 132));
            button((value.visible ? "✓ " : "– ") + name, left, y, span - 112, () -> {
                value.visible = !value.visible; manager.saveFile(); init();
            });
            button("Edit", left + span - 108, y, 50, () -> client.setScreen(new NavigationWaypointScreen(this, value,
                    value.location.x(), value.location.y(), value.location.z())));
            button("Delete", left + span - 54, y, 54, () -> {
                if (!NavigationModules.waypoints.owner.settings.confirmDelete) { NavigationModules.waypoints.remove(value); init(); }
                else client.setScreen(new ConfirmScreen(confirmed -> {
                    if (confirmed) NavigationModules.waypoints.remove(value); client.setScreen(this);
                }, Text.literal("Delete waypoint?"), Text.literal(value.name)));
            });
        }
        button("←", left, height - 28, 35, () -> { page--; init(); });
        button("→", left + 40, height - 28, 35, () -> { if ((page + 1) * capacity() < values.size()) page++; init(); });
        button("Done", left + span - 80, height - 28, 80, this::close);
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xf018202b);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, -1);
        context.drawTextWithShadow(textRenderer, "Waypoints · this connection · page " + (page + 1), Math.max(8, (width - 440) / 2), 150, 0xffa6bdd5);
        super.render(context, mouseX, mouseY, delta);
    }
    public void close() { client.setScreen(parent); }
    public boolean shouldPause() { return false; }
}
