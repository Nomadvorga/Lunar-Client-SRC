package dev.renderhud.client;

import dev.renderhud.menu.NativeModuleSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

/** Shares the real Lunar shell with waypoint entry points outside the module browser. */
public final class LunarWaypointScreenOpener {
    private LunarWaypointScreenOpener() { }

    public static void open(Screen parent, NativeModuleSettings.Page page) {
        var client = MinecraftClient.getInstance();
        var hud = RenderHudClient.instance();
        LunarModsScreen[] browser = new LunarModsScreen[1];
        browser[0] = parent instanceof LunarModsScreen existing ? existing : new LunarModsScreen(parent,
                hud::openHudEditor, id -> hud.openNativeModuleSettings(id, browser[0]));
        if (client.currentScreen != browser[0]) client.setScreen(browser[0]);
        browser[0].openModuleSettings(page);
    }
}
