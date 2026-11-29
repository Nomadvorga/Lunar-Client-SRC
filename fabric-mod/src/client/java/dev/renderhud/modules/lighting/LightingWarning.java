package dev.renderhud.modules.lighting;

import dev.renderhud.core.LunarTranslations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

/** Lunar's in-world lighting warnings ({@code gui.lightingMod.*}); shown on the action bar here. */
public final class LightingWarning {
    private LightingWarning() {
    }

    public static void fullBrightDisabled(MinecraftClient client) {
        notify(client, "disable_full_bright_in_world_warning");
    }

    public static void moduleDisabled(MinecraftClient client) {
        notify(client, "disable_in_world_warning");
    }

    private static void notify(MinecraftClient client, String key) {
        if (client.player != null && client.world != null) {
            client.player.sendMessage(Text.literal(LunarTranslations.translate("gui.lightingMod", key)), true);
        }
    }
}
