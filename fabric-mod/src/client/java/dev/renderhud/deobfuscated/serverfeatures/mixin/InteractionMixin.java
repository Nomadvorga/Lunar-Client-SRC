package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
abstract class InteractionMixin {
    @Unique private ItemStack renderhud$used = ItemStack.EMPTY;
    @Inject(method = "interactItem", at = @At("HEAD"))
    private void renderhud$beforeUse(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> callback) {
        renderhud$used = player.getStackInHand(hand).copy();
    }
    @Inject(method = "interactItem", at = @At("RETURN"))
    private void renderhud$afterUse(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> callback) {
        ItemStack stack = renderhud$used; renderhud$used = ItemStack.EMPTY;
        if (callback.getReturnValue().isAccepted() && !stack.isEmpty()) ServerFeatureModules.used(player, stack);
    }
}
