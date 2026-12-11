package dev.renderhud.cosmetics.render.mixin;

import dev.renderhud.cosmetics.render.CosmeticRenderRuntime;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Changes only the selected texture; vanilla equipment, model pose, UVs and glint remain authoritative. */
@Mixin(ElytraFeatureRenderer.class)
public abstract class CloakElytraFeatureMixin {
    @Inject(method = "getTexture", at = @At("RETURN"), cancellable = true)
    private static void renderhud$cloakTexture(BipedEntityRenderState state, CallbackInfoReturnable<Identifier> callback) {
        if (state instanceof PlayerEntityRenderState player)
            callback.setReturnValue(CosmeticRenderRuntime.elytraTexture(player, callback.getReturnValue()));
    }
}
