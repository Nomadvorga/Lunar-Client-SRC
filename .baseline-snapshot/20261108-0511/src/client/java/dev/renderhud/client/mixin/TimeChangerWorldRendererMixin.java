package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Installs and clears the Time Changer override around one world render. */
@Mixin(WorldRenderer.class)
abstract class TimeChangerWorldRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void renderhud$beginTimeChangerRender(CallbackInfo callback) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null) mod.beginTimeChangerRender();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void renderhud$endTimeChangerRender(CallbackInfo callback) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod != null) mod.endTimeChangerRender();
    }
}
