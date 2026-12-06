package dev.renderhud.deobfuscated.model.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.OverlayNative;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.concurrent.CompletableFuture;

@Mixin(MinecraftClient.class)
abstract class ModelClientMixin {
    @Shadow public int attackCooldown;
    @Inject(method = "reloadResources(ZLnet/minecraft/client/MinecraftClient$LoadingContext;)Ljava/util/concurrent/CompletableFuture;", at = @At("RETURN"))
    private void model$reload(CallbackInfoReturnable<CompletableFuture<Void>> cir) { OverlayNative.reloaded(cir.getReturnValue()); }
    @Inject(method = "doAttack()Z", at = @At("HEAD"))
    private void model$alwaysSwing(CallbackInfoReturnable<Boolean> cir) {
        var c = (MinecraftClient) (Object) this;
        if (attackCooldown > 0 && ModelModules.VISUALS.alwaysSwing() && c.player != null) c.player.swingHand(Hand.MAIN_HAND, false);
    }
    @ModifyExpressionValue(method = "doItemUse()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;isBreakingBlock()Z"))
    private boolean model$useWhileDigging(boolean breaking) { return breaking && !ModelModules.VISUALS.useItemWhileDigging(); }
    @ModifyExpressionValue(method = "handleBlockBreaking(Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
    private boolean model$digWhileUsing(boolean using) { return using && !ModelModules.VISUALS.useItemWhileDigging(); }
}
