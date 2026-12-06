package dev.renderhud.deobfuscated.interfacehud.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.renderhud.deobfuscated.interfacehud.InterfaceNameHooks;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Only admits the real local player in the explicitly synthetic Tier evidence fixture. */
@Mixin(LivingEntityRenderer.class)
abstract class EvidenceLivingLabelMixin {
    @ModifyReturnValue(method = "hasLabel(Lnet/minecraft/entity/LivingEntity;D)Z", at = @At("RETURN"))
    private boolean interfacehud$evidenceSelfLabel(boolean original, LivingEntity entity, double squaredDistance) {
        return original || InterfaceNameHooks.admitEvidenceSelfLabel(entity);
    }
}
