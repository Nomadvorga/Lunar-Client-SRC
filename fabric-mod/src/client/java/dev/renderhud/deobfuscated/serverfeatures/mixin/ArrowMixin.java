package dev.renderhud.deobfuscated.serverfeatures.mixin;

import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentProjectileEntity.class)
abstract class ArrowMixin {
    @Inject(method = "onBlockHit", at = @At("HEAD"))
    private void renderhud$blockHit(BlockHitResult hit, CallbackInfo callback) { ServerFeatureModules.arrowBlock((PersistentProjectileEntity)(Object)this); }
}
