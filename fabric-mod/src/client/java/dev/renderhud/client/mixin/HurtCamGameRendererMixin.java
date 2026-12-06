package dev.renderhud.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.client.SimpleModules;
import dev.renderhud.modules.hurtcam.HurtCamSettings;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
abstract class HurtCamGameRendererMixin {
    @ModifyExpressionValue(method = "tiltViewWhenHurt", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;"))
    private Object renderhud$hurtShake(Object strength) {
        if (dev.renderhud.client.RenderHudClient.portableOwns("hurt-cam")) return strength;
        float multiplier = SimpleModules.settings(HurtCamSettings.class).shakeMultiplier();
        return strength instanceof Double value && multiplier != 1.0f ? value * multiplier : strength;
    }

    @ModifyExpressionValue(method = "tiltViewWhenHurt", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/LivingEntity;getDamageTiltYaw()F"))
    private float renderhud$oldCameraTilt(float yaw) {
        if (dev.renderhud.client.RenderHudClient.portableOwns("hurt-cam")) return yaw;
        HurtCamSettings settings = SimpleModules.settings(HurtCamSettings.class);
        return settings.enabled && settings.oldCameraTilt ? 0.0f : yaw;
    }
}
