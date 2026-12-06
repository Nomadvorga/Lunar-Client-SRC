package dev.renderhud.modules.hitbox;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

/** Lunar's per-tick hitbox owner: the module follows vanilla's F3+B flag in both directions. */
public final class HitboxClient {
    private static boolean initialized;

    private HitboxClient() { }

    public static void initialize() {
        if (initialized) return;
        initialized = true;
        ClientTickEvents.END_CLIENT_TICK.register(HitboxClient::tick);
    }

    public static void tick(MinecraftClient client) {
        if (dev.renderhud.client.RenderHudClient.portableOwns("hitbox")) return;
        HitboxSettings settings = HitboxRuntime.settings();
        settings.clamp();
        if (settings.enabled != HitboxRuntime.isActive()) {
            HitboxRuntime.setEnabled(client, settings.enabled);
        } else {
            HitboxRuntime.syncExternalFlag(client);
        }
    }
}
