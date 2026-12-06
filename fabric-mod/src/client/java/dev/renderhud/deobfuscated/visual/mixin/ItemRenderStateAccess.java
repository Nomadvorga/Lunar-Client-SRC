package dev.renderhud.deobfuscated.visual.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ModelTransformationMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemRenderState.class)
public interface ItemRenderStateAccess {
    @Accessor("layers") ItemRenderState.LayerRenderState[] renderhud$layers();
    @Accessor("layerCount") int renderhud$layerCount();
    @Accessor("modelTransformationMode") ModelTransformationMode renderhud$mode();
}
