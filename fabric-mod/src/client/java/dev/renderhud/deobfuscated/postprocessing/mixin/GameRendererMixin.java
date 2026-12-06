package dev.renderhud.deobfuscated.postprocessing.mixin;

import dev.renderhud.deobfuscated.postprocessing.PostProcessingModules;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void renderhud$beginFrame(RenderTickCounter counter, boolean tick, CallbackInfo ci) {
        PostProcessingModules.beginFrame();
    }

    @Inject(method = "render", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gl/Framebuffer;beginWrite(Z)V", shift = At.Shift.AFTER))
    private void renderhud$worldPostEffects(RenderTickCounter counter, boolean tick, CallbackInfo ci) {
        PostProcessingModules.afterWorld(counter);
    }
}
