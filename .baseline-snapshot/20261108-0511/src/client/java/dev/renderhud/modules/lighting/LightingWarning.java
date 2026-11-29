package dev.renderhud.modules.lighting;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

/** Source-aligned in-world warnings used when full-bright is removed. */
public final class LightingWarning {
    private LightingWarning() {
    }

    public static void fullBrightDisabled(MinecraftClient client) {
        notify(client, "gui.renderhud.lightingFullBrightDisabled");
    }

    public static void moduleDisabled(MinecraftClient client) {
        notify(client, "gui.renderhud.lightingDisabledInWorld");
    }

    private static void notify(MinecraftClient client, String key) {
        if (client.player != null && client.world != null) {
            client.player.sendMessage(Text.translatable(key), true);
        }
    }
}
