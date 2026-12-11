package dev.renderhud.client;

import net.minecraft.client.gui.screen.Screen;

/** Reuses the bundled original marker-wheel route and its original icons/CSS. */
public final class LunarMarkerScreenOpener {
    private LunarMarkerScreenOpener() {}
    public static boolean open(Screen parent) {
        if (!MenuController.supported()) return false;
        var shell = (LunarMenuScreen) RenderHudClient.instance().newMainMenu();
        if (shell.controller().error() != null) return false;
        shell.controller().openMarkerWheel(parent);
        return true;
    }
}
