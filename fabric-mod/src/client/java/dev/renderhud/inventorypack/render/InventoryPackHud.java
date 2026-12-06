package dev.renderhud.inventorypack.render;

import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import dev.renderhud.inventorypack.InventoryPackRuntime;
import dev.renderhud.inventorypack.inventory.InventoryMinecraftContext;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

/** Fabric entry delegates all Inventory HUD geometry and ordering to the portable painter. */
public final class InventoryPackHud {
    private static boolean installed;

    private InventoryPackHud() {}

    /** Optional convenience registration; runtime may register render directly instead. */
    public static void install() {
        if (installed) return;
        installed = true;
        HudRenderCallback.EVENT.register(InventoryPackHud::render);
    }

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        InventoryMod inventory = InventoryPackRuntime.instance().inventory();
        InventoryMod.Context observation = InventoryMinecraftContext.capture(client);
        if (!observation.playerPresent()) return;
        HudRenderGate.Frame frame = new HudRenderGate.Frame(false,
                client.getDebugHud().shouldShowDebugHud(), false, false, false,
                false, client.options.hudHidden, false, false, false);
        render(client, context, inventory, frame, false);
    }

    /** Explicit preview/evidence entry; the caller supplies and labels its own state. */
    public static HudPlacement render(MinecraftClient client, DrawContext context, InventoryMod inventory,
                                      HudRenderGate.Frame frame, boolean preview) {
        if (!HudRenderGate.frameAllowed(frame)) return null;
        int width = context.getScaledWindowWidth(), height = context.getScaledWindowHeight();
        InventoryMod.ColorContext colors = new InventoryMod.ColorContext(width, height, System::nanoTime);
        try (MinecraftInventoryCanvas canvas = new MinecraftInventoryCanvas(client, context)) {
            return inventory.hud.render(canvas, frame, preview, width, height, colors);
        }
    }
}
