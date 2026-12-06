package dev.renderhud.deobfuscated.serverfeatures;

import dev.lunarmodules.modules.hypixelbedwars.Hud;
import dev.lunarmodules.modules.pvpinfo.PvpInfo;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

/** Shared native GUI primitives; portable modules retain their own layout and gates. */
final class ServerHudCanvas extends PortableDrawContext implements PvpInfo.Canvas, Hud.Canvas {
    ServerHudCanvas(DrawContext context) { super(context); }
    @Override public float hudDepth() { return 0; }
    @Override public void icon(PvpInfo.IconQuad command) {
        texturedQuad(command.resource(), command.vertices().stream().map(v ->
                new TextureVertex(v.x(), v.y(), v.z(), v.u(), v.v(), command.argb())).toList());
    }
    @Override public void matrixPush() { push(); }
    @Override public void rgba(float red, float green, float blue, float alpha) { flush(); }
    @Override public void state(Hud.State state) { flush(); }
    @Override public void item(String identity, int x, int y) {
        if (identity == null || identity.startsWith("@")) return;
        Identifier id = Identifier.tryParse(identity.contains(":") ? identity : "minecraft:" + identity);
        if (id != null && Registries.ITEM.containsId(id)) item(new ItemStack(Registries.ITEM.get(id)), x, y, false);
    }
    @Override public void skin(String resource, float x, float y, float u, float v, float width, float height,
                               float textureWidth, float textureHeight, int color) {
        textureRegion(resource, x, y, width, height, u / textureWidth, v / textureHeight,
                (u + width) / textureWidth, (v + height) / textureHeight, color);
    }
}
