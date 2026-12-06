package dev.renderhud.deobfuscated.visual.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemRenderState.LayerRenderState.class)
public interface ItemLayerTintAccessor {
    @Accessor("tints") int[] renderhud$tints();
}
