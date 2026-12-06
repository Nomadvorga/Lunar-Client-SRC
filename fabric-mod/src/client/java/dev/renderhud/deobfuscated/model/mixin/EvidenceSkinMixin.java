package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.ModelEvidence;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Returns an override only during the opt-in, explicitly labeled skin fixture. */
@Mixin(AbstractClientPlayerEntity.class)
abstract class EvidenceSkinMixin {
    @Inject(method = "getSkinTextures()Lnet/minecraft/client/util/SkinTextures;", at = @At("RETURN"), cancellable = true)
    private void model$fixture(CallbackInfoReturnable<SkinTextures> cir) {
        SkinTextures fixture = ModelEvidence.skin((AbstractClientPlayerEntity) (Object) this);
        if (fixture != null) cir.setReturnValue(fixture);
    }
}
