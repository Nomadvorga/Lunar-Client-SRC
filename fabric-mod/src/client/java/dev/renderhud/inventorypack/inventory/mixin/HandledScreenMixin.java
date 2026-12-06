package dev.renderhud.inventorypack.inventory.mixin;

import dev.renderhud.inventorypack.inventory.InventoryHooks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
abstract class HandledScreenMixin {
    @Redirect(method = "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V"))
    private void inventorypack$click(ClientPlayerInteractionManager manager, int syncId, int slotId, int button,
                                     SlotActionType type, PlayerEntity player) {
        InventoryHooks.click((HandledScreen<?>) (Object) this, manager, syncId, slotId, button, type, player);
    }

    @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;pop()V"))
    private void inventorypack$slotOverlay(DrawContext context, Slot slot, CallbackInfo ci) {
        InventoryHooks.renderSlot(context, slot);
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("RETURN"))
    private void inventorypack$container(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        InventoryHooks.renderContainer((HandledScreen<?>) (Object) this, context, mouseX, mouseY);
    }

    @Inject(method = "removed()V", at = @At("HEAD"), cancellable = true)
    private void inventorypack$transfer(CallbackInfo ci) {
        if (InventoryHooks.transferring((HandledScreen<?>) (Object) this)) ci.cancel();
    }

    @Inject(method = "removed()V", at = @At("RETURN"))
    private void inventorypack$closed(CallbackInfo ci) {
        if (!InventoryHooks.transferring((HandledScreen<?>) (Object) this)) InventoryHooks.screenClosed();
    }
}
