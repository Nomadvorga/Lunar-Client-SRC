package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ShulkerNative;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = DrawContext.class, priority = 1200)
abstract class ShulkerDrawContextMixin {
    @Inject(method = "drawItemTooltip(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;II)V", at = @At("HEAD"), cancellable = true)
    private void model$preview(TextRenderer font, ItemStack stack, int x, int y, CallbackInfo ci) { if (ShulkerNative.preview((DrawContext) (Object) this, stack, x, y)) ci.cancel(); }
}
