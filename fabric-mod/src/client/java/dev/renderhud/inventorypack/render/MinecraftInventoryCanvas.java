package dev.renderhud.inventorypack.render;

import dev.lunarmodules.modules.inventorymod.InventoryHud;
import dev.lunarmodules.modules.inventorymod.InventoryMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Direct native boundary for InventoryHud and slot locking/binding painters. */
public final class MinecraftInventoryCanvas extends PortableDrawContext
        implements InventoryHud.Canvas, InventoryMod.Canvas {
    public MinecraftInventoryCanvas(MinecraftClient client, DrawContext context) {
        super(client, context);
    }

    @Override
    public void texture(InventoryHud.TextureQuad quad) {
        // Keep the source UVs, tint, winding, z, and all four positions. There is
        // deliberately no conversion to a guessed inventory background region.
        texturedQuad(quad.texture(), quad.vertices().stream().map(v ->
                new TextureVertex(v.x(), v.y(), v.z(), v.u(), v.v(), v.argb())).toList());
    }

    @Override
    public void texture(String path, int x, int y, int width, int height, int argb) {
        super.texture(path, x, y, width, height, argb);
    }

    @Override
    public void item(InventoryMod.Item item, int x, int y, boolean effects) {
        // The source's combined item utility draws the model and decorations.
        super.item(item, x, y, effects);
    }

    @Override
    public void itemState(InventoryHud.ItemState state) {
        // DrawContext.drawItem owns lighting, depth and glint for each 1.21.4
        // model; RenderLayer owns blend/cull/shader state. Flush at each source
        // state boundary, without leaking obsolete fixed-function state into
        // the next vanilla HUD. This maps ordering, not the old GL state machine.
        flush();
    }
}
