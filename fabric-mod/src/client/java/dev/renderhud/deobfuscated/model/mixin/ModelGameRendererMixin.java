package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.OverlayNative;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class ModelGameRendererMixin {
    @Inject(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At("HEAD"), cancellable = true)
    private void model$bob(MatrixStack stack, float delta, CallbackInfo ci) { if (ModelModules.OVERLAY.minimalViewBobbing()) ci.cancel(); }
    @ModifyExpressionValue(method = "tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getDamageTiltYaw()F"))
    private float model$oldHurt(float yaw) { return ModelModules.VISUALS.hurtCameraShake(true) ? 0 : yaw; }
    @Inject(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"))
    private void model$boundary(net.minecraft.client.render.RenderTickCounter counter, CallbackInfo ci) { OverlayNative.boundary(); }
}
