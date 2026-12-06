package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
abstract class AttackMixin {
    @Inject(method = "doAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;swingHand(Lnet/minecraft/util/Hand;)V"))
    private void renderhud$attack(CallbackInfoReturnable<Boolean> callback) { ServerFeatureModules.attack(); }
}
