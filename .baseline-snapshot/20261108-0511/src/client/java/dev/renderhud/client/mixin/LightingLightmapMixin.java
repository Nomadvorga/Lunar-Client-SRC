package dev.renderhud.client.mixin;

import dev.renderhud.client.RenderHudClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Applies the isolated gamma bridge at the lightmap's gamma read only. */
@Mixin(LightmapTextureManager.class)
abstract class LightingLightmapMixin {
    @Redirect(method = "update", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;", ordinal = 1))
    private Object renderhud$gammaOverride(SimpleOption<?> option) {
        RenderHudClient mod = RenderHudClient.instance();
        if (mod == null || mod.lightingRuntime() == null) return option.getValue();
        Float override = mod.lightingRuntime().gammaBridge().gammaOverride();
        return override == null ? option.getValue() : (double) override;
    }
}
