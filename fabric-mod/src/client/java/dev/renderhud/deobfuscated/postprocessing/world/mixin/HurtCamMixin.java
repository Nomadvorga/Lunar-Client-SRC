package dev.renderhud.deobfuscated.postprocessing.world.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.deobfuscated.postprocessing.world.RecoveredWorldModules;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
abstract class HurtCamMixin {
    @ModifyExpressionValue(method = "tiltViewWhenHurt", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;"))
    private Object renderhud$portableHurtStrength(Object value) {
        return RecoveredWorldModules.hurtStrength(value);
    }

    @ModifyExpressionValue(method = "tiltViewWhenHurt", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/LivingEntity;getDamageTiltYaw()F"))
    private float renderhud$portableDamageYaw(float yaw) { return RecoveredWorldModules.damageTiltYaw(yaw); }
}
