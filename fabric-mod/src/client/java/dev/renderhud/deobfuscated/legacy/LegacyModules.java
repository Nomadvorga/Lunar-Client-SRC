package dev.renderhud.deobfuscated.legacy;

import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.util.ActionResult;

import java.util.LinkedHashMap;
import java.util.Map;

/** Root calls install once; its existing registry dispatcher owns tick/render/disconnect. */
public final class LegacyModules {
    public static final int VERSION = 28; // 1.21.4: decompiled/genesis/versions.conf:3308-3311
    private static final Map<String, ModuleBridge> INSTALLED = new LinkedHashMap<>();
    private static boolean installed;
    private LegacyModules() {}

    public static void install() {
        if (installed) return;
        LegacyHudModules.install();
        LegacyCameraModules.install();
        LegacyDisplayModules.install();
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (world.isClient()) LegacyHudModules.preAttack(player, entity);
            return ActionResult.PASS;
        });
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> LegacyHudModules.joined(client));
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            LegacyHudModules.close();
            LegacyCameraModules.close();
        });
        LegacyEvidence.install();
        installed = true;
    }

    static void register(ModuleBridge bridge) {
        if (INSTALLED.containsKey(bridge.id())) return;
        PortableModuleRegistry.instance().register(bridge);
        INSTALLED.put(bridge.id(), bridge);
    }

    /** Ownership, independent of enabled state: disabling a replacement must not revive the old module. */
    public static boolean replaces(String id) {
        if ("armorstatus".equals(id)) id = "armor-status";
        ModuleBridge bridge = INSTALLED.get(id);
        return bridge != null && PortableModuleRegistry.instance().find(id) == bridge;
    }
}
