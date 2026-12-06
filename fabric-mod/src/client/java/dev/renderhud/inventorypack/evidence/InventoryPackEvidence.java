package dev.renderhud.inventorypack.evidence;

import dev.renderhud.deobfuscated.evidence.ModuleEvidence;
import net.minecraft.client.MinecraftClient;

/** Runtime owner startup hook; no-op unless renderhud.moduleEvidence or renderhud.inventoryPackEvidence is true. */
public final class InventoryPackEvidence {
    private InventoryPackEvidence() { }
    public static void install() { ModuleEvidence.install(); }
    public static void tick(MinecraftClient client) { ModuleEvidence.tick(client); }
}
