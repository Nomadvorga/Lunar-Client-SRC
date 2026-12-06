package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.minimap.FullView;
import dev.lunarmodules.modules.minimap.MapDrawing;
import dev.lunarmodules.modules.minimap.MapMarkers;
import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

final class NavigationMapScreen extends Screen implements FullView.Actions {
    private final Screen parent;
    private final FullView view;
    NavigationMapScreen(Screen parent) {
        super(Text.literal("World map")); this.parent = parent;
        view = new FullView(NavigationModules.map.owner, this, new FullView.GuiFonts() {
            public float width(String font, String value) { return net.minecraft.client.MinecraftClient.getInstance().textRenderer.getWidth(value); }
            public int height(String font) { return net.minecraft.client.MinecraftClient.getInstance().textRenderer.fontHeight; }
            public float draw(MapDrawing.Canvas canvas, String font, String value, float x, float y, int color, boolean centered) {
                return canvas.text(value, centered ? x - canvas.textWidth(value) / 2 : x, y, color, false);
            }
        }, MinimapBridge::translate);
    }
    protected void init() {
        if (!NavigationModules.map.enabled()) { NavigationModules.map.enabled(true); PortableModuleRegistry.instance().save(NavigationModules.map); }
        view.initialize(width, height, client.options.getViewDistance().getValue(), (float) client.getWindow().getScaleFactor());
        int left = Math.max(4, width / 2 - 145);
        addDrawableChild(ButtonWidget.builder(Text.literal("Back"), b -> close()).dimensions(left, height - 26, 70, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Fit / full"), b -> view.toggle(client.options.getViewDistance().getValue())).dimensions(left + 74, height - 26, 80, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Add at center"), b -> view.addWaypoint(NavigationModules.map.frame(client, 1))).dimensions(left + 158, height - 26, 130, 20).build());
    }
    // render() supplies the backdrop; skip the late vanilla blur and darkening.
    @Override public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xff101720);
        if (client.world != null && client.player != null && NavigationModules.map.owner.enabled()) {
            try (var canvas = new NavigationMapCanvas(context)) {
                var frame = NavigationModules.map.frame(client, client.getRenderTickCounter().getTickDelta(false));
                view.renderMap(canvas, mouseX, mouseY, frame, NavigationModules.map.resolution(client), null, false);
            }
            context.drawCenteredTextWithShadow(textRenderer, "Drag to pan · scroll to zoom · right-drag waypoint to move", width / 2, 8, -1);
        } else context.drawCenteredTextWithShadow(textRenderer, "Join a world to view loaded terrain.", width / 2, height / 2, -1);
        super.render(context, mouseX, mouseY, delta);
    }
    public boolean mouseClicked(double x, double y, int button) {
        if (super.mouseClicked(x, y, button)) return true;
        boolean consumed = view.contextMenuDown((float) x, (float) y);
        view.pointerDown((float) x, (float) y, button, consumed); return true;
    }
    public boolean mouseReleased(double x, double y, int button) { view.pointerUp((float) x, (float) y, false); return true; }
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) { return view.wheel((int) Math.signum(vertical), client.options.getViewDistance().getValue()); }
    private Waypoint resolve(MapMarkers.Waypoint value) { return NavigationModules.waypoints.manager.find(value.server(), value.world(), value.name()).orElse(null); }
    public void edit(MapMarkers.Waypoint value) { var waypoint = resolve(value); if (waypoint != null) client.setScreen(new NavigationWaypointScreen(this, waypoint, value.x(), value.y(), value.z())); }
    public void remove(MapMarkers.Waypoint value) { var waypoint = resolve(value); if (waypoint != null) NavigationModules.waypoints.remove(waypoint); }
    public void move(MapMarkers.Waypoint value, FullView.Location location) {
        var waypoint = resolve(value);
        if (waypoint != null) { waypoint.location = new Waypoint.Vec3(location.x(), location.y(), location.z()); waypoint.distance = -1; }
    }
    public void persistWaypoints() { NavigationModules.waypoints.manager.publish(); NavigationModules.waypoints.manager.saveFile(); }
    public void add(FullView.Location location) { client.setScreen(new NavigationWaypointScreen(this, null, location.x(), location.y(), location.z())); }
    public void closeScreen() { close(); }
    public void close() { persistWaypoints(); if (client.world != null) view.close(NavigationModules.map.frame(client, 1).view); client.setScreen(parent); }
    public boolean shouldPause() { return false; }
}
