package dev.renderhud.deobfuscated.model.mixin;

import net.minecraft.entity.projectile.PersistentProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PersistentProjectileEntity.class)
public interface ProjectileGroundAccess {
    @Invoker("isInGround") boolean model$inGround();
}
