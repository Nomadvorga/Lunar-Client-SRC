package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.PotionObservation;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.PotionItem;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelManager.class)
abstract class PotionModelManagerMixin {
    @Inject(method = "update(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ModelTransformationMode;ZLnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;I)V", at = @At("RETURN"))
    private void renderhud$observePotion(ItemRenderState state, ItemStack stack, ModelTransformationMode mode,
                                        boolean left, World world, LivingEntity entity, int seed, CallbackInfo ci) {
        ((PotionObservation) state).renderhud$potion(stack.getItem() instanceof PotionItem);
    }
}
