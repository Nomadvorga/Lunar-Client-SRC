package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ParticleEngine.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Invoker("makeParticle")
   @Nullable
   <T extends ParticleOptions> Particle bridge$makeParticle(T var1, double var2, double var4, double var6, double var8, double var10, double var12);
}
