package dev.renderhud.deobfuscated.visual.mixin;

import dev.renderhud.deobfuscated.visual.PotionObservation;
import net.minecraft.client.render.item.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderState.class)
abstract class PotionItemStateMixin implements PotionObservation {
    @Unique private boolean renderhud$potion;
    public boolean renderhud$potion() { return renderhud$potion; }
    public void renderhud$potion(boolean potion) { renderhud$potion = potion; }
    @Inject(method = "clear", at = @At("HEAD"))
    private void renderhud$clearPotion(CallbackInfo ci) { renderhud$potion = false; }
}
