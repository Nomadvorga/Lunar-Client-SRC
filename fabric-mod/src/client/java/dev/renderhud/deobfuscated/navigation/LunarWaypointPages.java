package dev.renderhud.deobfuscated.navigation;

import dev.renderhud.menu.NativeModuleSettings;

/** Entry point embedded by the Lunar shell's WAYPOINTS tab. */
public final class LunarWaypointPages {
    private LunarWaypointPages() { }

    public static NativeModuleSettings.Page catalog() {
        if (NavigationModules.waypoints == null) NavigationModules.install();
        return new WaypointCatalogModel(NavigationModules.waypoints).catalog();
    }

    /** Full editor page used by the add key, map location action and coordinate command. */
    public static NativeModuleSettings.Page addAt(double x, double y, double z) {
        if (NavigationModules.waypoints == null) NavigationModules.install();
        return new WaypointCatalogModel(NavigationModules.waypoints).addAt(x, y, z);
    }

    public static NativeModuleSettings.Page addAtPlayer() {
        if (NavigationModules.waypoints == null) NavigationModules.install();
        return new WaypointCatalogModel(NavigationModules.waypoints).editor(null);
    }
}
