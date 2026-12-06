package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ShulkerNative;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HandledScreen.class, priority = 1200)
abstract class ShulkerHandledScreenMixin {
    @Shadow protected Slot focusedSlot;
    @Shadow @Final protected ScreenHandler handler;
    @Inject(method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"), cancellable = true)
    private void model$preview(DrawContext context, int x, int y, CallbackInfo ci) {
        if (focusedSlot != null && focusedSlot.hasStack() && handler.getCursorStack().isEmpty() && ShulkerNative.preview(context, focusedSlot.getStack(), x, y)) ci.cancel();
    }
}
