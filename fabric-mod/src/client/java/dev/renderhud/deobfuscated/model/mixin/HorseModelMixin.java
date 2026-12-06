package dev.renderhud.deobfuscated.model.mixin;

import dev.renderhud.deobfuscated.model.HorseObservation;
import dev.renderhud.deobfuscated.model.ModelModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.AbstractHorseEntityModel;
import net.minecraft.client.render.entity.state.LivingHorseEntityRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractHorseEntityModel.class)
abstract class HorseModelMixin {
    @Shadow @Final protected ModelPart head;
    @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/LivingHorseEntityRenderState;)V", at = @At("TAIL"))
    private void model$head(LivingHorseEntityRenderState state, CallbackInfo ci) {
        int view = MinecraftClient.getInstance().options.getPerspective().isFirstPerson() ? 0 : 1;
        head.visible = !(((HorseObservation) state).model$riddenByLocal() && ModelModules.OVERLAY.headlessHorses(view));
    }
}
