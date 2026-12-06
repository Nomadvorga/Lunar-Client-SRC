package dev.renderhud.deobfuscated.communication.mixin;

import dev.renderhud.deobfuscated.communication.CommunicationHooks;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ProjectileEntity.class)
abstract class KillProjectileMixin {
    @Inject(method = "onEntityHit", at = @At("HEAD"))
    private void communication$hit(EntityHitResult hit, CallbackInfo ci) {
        CommunicationHooks.projectileHit((ProjectileEntity)(Object)this, hit.getEntity());
    }
}
