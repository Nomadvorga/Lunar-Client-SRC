package dev.renderhud.inventorypack.inventory.mixin;

import dev.renderhud.inventorypack.inventory.InventoryHooks;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
abstract class ClientPlayerEntityMixin {
    @Inject(method = "dropSelectedItem(Z)Z", at = @At("HEAD"), cancellable = true)
    private void inventorypack$drop(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
        if (InventoryHooks.cancelSelectedDrop()) cir.setReturnValue(false);
    }
}
