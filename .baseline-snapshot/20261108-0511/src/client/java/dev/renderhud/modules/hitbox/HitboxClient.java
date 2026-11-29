package dev.renderhud.modules.hitbox;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

/** Small client lifecycle bridge for dispatcher ownership; no shared registry/UI state. */
public final class HitboxClient {
    private static boolean initialized;

    private HitboxClient() { }

    public static void initialize() {
        if (initialized) return;
        initialized = true;
        ClientTickEvents.END_CLIENT_TICK.register(HitboxClient::tick);
    }

    public static void tick(MinecraftClient client) {
        HitboxSettings settings = HitboxRuntime.settings();
        settings.clamp();
        if (settings.enabled != HitboxRuntime.isActive()) {
            HitboxRuntime.setEnabled(client, settings.enabled);
        } else {
            HitboxRuntime.syncExternalFlag(client);
        }
    }
}
