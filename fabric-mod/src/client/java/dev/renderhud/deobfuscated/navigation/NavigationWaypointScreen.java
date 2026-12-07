package dev.renderhud.deobfuscated.navigation;

import dev.lunarmodules.modules.waypoints.Waypoint;
import dev.renderhud.client.LunarWaypointScreenOpener;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** Preserves existing add-key/map/command call sites while opening the full editor in the Lunar shell. */
final class NavigationWaypointScreen extends Screen {
    private final Screen parent;
    private final Waypoint original;
    private final double x, y, z;

    NavigationWaypointScreen(Screen parent, Waypoint original, double x, double y, double z) {
        super(Text.literal(original == null ? "Create Waypoint" : "Edit Waypoint"));
        this.parent = parent; this.original = original; this.x = x; this.y = y; this.z = z;
    }

    @Override protected void init() {
        var model = new WaypointCatalogModel(NavigationModules.waypoints);
        var page = original == null ? model.addAt(x, y, z) : model.editor(original);
        LunarWaypointScreenOpener.open(parent, page);
    }

    @Override public boolean shouldPause() { return false; }
    @Override public void close() { client.setScreen(parent); }
}
