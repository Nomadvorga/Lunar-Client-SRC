package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType_v1_16_1;
import net.minecraft.client.particle.ParticleRenderType_v1_21_4;
import net.minecraft.core.Registry_v1_16_1;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {ParticleEngine.class},
   priority = 600
)
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public ClientLevel level;
   @Final
   @Shadow
   public Map<ParticleRenderType_v1_16_1, Queue<Particle>> particles$v1_16_1;
   @Final
   @Shadow
   public Map<ParticleRenderType_v1_21_4, Queue<Particle>> particles$v1_21_4;
   @Final
   @Shadow
   public Map<ParticleRenderType_v1_21_4, ParticleGroup<?>> particles$v1_21_9;

   @Shadow
   public abstract void add(Particle var1);

   @Shadow
   public abstract void createTrackingEmitter(Entity var1, ParticleOptions var2);

   @Shadow
   @Nullable
   public abstract <T extends ParticleOptions> Particle makeParticle(T var1, double var2, double var4, double var6, double var8, double var10, double var12);

   public void bridge$addEffect(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      this.add((Particle)var1);
   }

   public void bridge$emitParticleAtEntity(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      ParticleType var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var3 = (ParticleType)BuiltInRegistries.PARTICLE_TYPE.getValue$v1_21_2(Identifier.newInstance("minecraft", var2.getDataProvider().getName()));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var3 = (ParticleType)BuiltInRegistries.PARTICLE_TYPE.get$v1_19_3(Identifier.newInstance("minecraft", var2.getDataProvider().getName()));
      } else {
         var3 = (ParticleType)Registry_v1_16_1.PARTICLE_TYPE.get(Identifier.newInstance("minecraft", var2.getDataProvider().getName()));
      }

      this.createTrackingEmitter((Entity)var1, (SimpleParticleType)var3);
   }

   public int bridge$countParticles() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.particles$v1_21_9.values().stream().mapToInt(ParticleGroup::size).sum();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28
            ? this.particles$v1_21_4.values().stream().mapToInt(Collection::size).sum()
            : this.particles$v1_16_1.values().stream().mapToInt(Collection::size).sum();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"registerProviders$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$registerProviders(CallbackInfo var1) {
      for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.values()) {
         ParticleType var6 = null;

         for (String var10 : var5.getResourceLocations()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var6 = (ParticleType)BuiltInRegistries.PARTICLE_TYPE.getValue$v1_21_2(Identifier.newInstance("minecraft", var10));
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var6 = (ParticleType)BuiltInRegistries.PARTICLE_TYPE.get$v1_19_3(Identifier.newInstance("minecraft", var10));
            } else {
               var6 = (ParticleType)Registry_v1_16_1.PARTICLE_TYPE.get(Identifier.newInstance("minecraft", var10));
            }

            if (var6 != null) {
               break;
            }
         }

         if (var6 != null) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var11 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  BuiltInRegistries.PARTICLE_TYPE.getKey(var6).getPath(), BuiltInRegistries.PARTICLE_TYPE.getId(var6)
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               var11 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  BuiltInRegistries.PARTICLE_TYPE.getKey(var6).getPath(), BuiltInRegistries.PARTICLE_TYPE.getId(var6)
               );
            } else {
               var11 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  Registry_v1_16_1.PARTICLE_TYPE.getKey(var6).getPath(), Registry_v1_16_1.PARTICLE_TYPE.getId(var6)
               );
            }

            var5.setDataProvider(var11);
         }
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.populateRegistry();
   }

   @WrapOperation(
      method = {"createParticle"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/ParticleEngine;add(Lnet/minecraft/client/particle/Particle;)V"
      )}
   )
   private void lunar$spawnEffectParticle(
      ParticleEngine var1,
      Particle var2,
      Operation<Void> var3,
      @Local(argsOnly = true) ParticleOptions var4,
      @Local(argsOnly = true,ordinal = 0) double var5,
      @Local(argsOnly = true,ordinal = 1) double var7,
      @Local(argsOnly = true,ordinal = 2) double var9,
      @Local(argsOnly = true,ordinal = 3) double var11,
      @Local(argsOnly = true,ordinal = 4) double var13,
      @Local(argsOnly = true,ordinal = 5) double var15
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var17 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2;
      int var18;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var18 = BuiltInRegistries.PARTICLE_TYPE.getId(var4.getType());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         var18 = BuiltInRegistries.PARTICLE_TYPE.getId(var4.getType());
      } else {
         var18 = Registry_v1_16_1.PARTICLE_TYPE.getId(var4.getType());
      }

      var17.bridge$setParticleType(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getParticleFromId(
            var18
         )
      );
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIOHOIHIOIHOOIRCICHCHROCIHIHCR.ORHIICHHOORORCHROCCICIIICCRHHI var19 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IRICIHOORCHCCCIIROOHHHCCCHHIHR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var17.bridge$getParticleType());
      if (var19 != null && var19.isActive()) {
         ThreadLocalRandom var20 = ThreadLocalRandom.current();
         int var21 = var19.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var20);
         if (var21 != 0) {
            if (var21 == 1) {
               var3.call(new Object[]{var1, var2});
            } else {
               for (int var22 = 0; var22 < var21; var22++) {
                  double var23 = var19.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var20, var5);
                  double var25 = var19.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var20, var7);
                  double var27 = var19.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var20, var9);
                  double var29 = var19.OROIHROHIRIOOOCCICOOOICHRCOCHI(var20, var11);
                  double var31 = var19.OROIHROHIRIOOOCCICOOOICHRCOCHI(var20, var13);
                  double var33 = var19.OROIHROHIRIOOOCCICOOOICHRCOCHI(var20, var15);
                  Particle var35 = this.makeParticle(var4, var23, var25, var27, var29, var31, var33);
                  if (var35 != null) {
                     ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var35)
                        .bridge$setParticleType(
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getParticleFromId(
                              var18
                           )
                        );
                     this.add(var35);
                  }
               }

               var3.call(new Object[]{var1, var2});
            }
         }
      } else {
         var3.call(new Object[]{var1, var2});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 32
   )
   @WrapOperation(
      method = {"renderParticleType$v1_21_4"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/Particle;render$v1_16_1(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private static void lunar$renderVisibleParticle$v1_21_4(Particle var0, VertexConsumer var1, Camera var2, float var3, Operation<Void> var4) {
      lunar$renderVisibleParticle(var0, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 27
   )
   @WrapOperation(
      method = {"render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;Lnet/minecraft/client/renderer/LightTexture;Lnet/minecraft/client/Camera;FLnet/minecraft/client/renderer/culling/Frustum;)V", "render", "renderParticles"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/Particle;render$v1_16_1(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void lunar$renderVisibleParticle$v1_17_0(Particle var1, VertexConsumer var2, Camera var3, float var4, Operation<Void> var5) {
      lunar$renderVisibleParticle(var1, var2, var3, var4, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @WrapOperation(
      method = {"renderParticles", "render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/Particle;render$v1_16_1(Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/Camera;F)V"
      )}
   )
   private void lunar$renderVisibleParticle$v1_16_5(Particle var1, VertexConsumer var2, Camera var3, float var4, Operation<Void> var5) {
      lunar$renderVisibleParticle(var1, var2, var3, var4, var5);
   }

   @Unique
   private static void lunar$renderVisibleParticle(Particle var0, VertexConsumer var1, Camera var2, float var3, Operation<Void> var4) {
      if (!((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0)
         .IHHOHCHRORHCOOIOOHRIIRCOHIRRHR()) {
         var4.call(new Object[]{var0, var1, var2, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"crack$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$crack$head$v1_16_5(CallbackInfo var1) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.BLOCK
         .isHidden()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"destroy$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$destroy$head$v1_16_5(CallbackInfo var1) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.BLOCK
         .isHidden()) {
         var1.cancel();
      }
   }

   public void bridge$spawnBloodParticles(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, double var2, double var4, double var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIOHOIHIOIHOOIRCICHCHROCIHIHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IRICIHOORCHCCCIIROOHHHCCCHHIHR()
         .IIOHOOCOIIORIOCHROCOHORIROROHR();
      if (var8.isEnabled() && !var8.OHHCCIROHOCICOORCOHCRHHCORHRHH()) {
         BlockState var9 = Blocks.REDSTONE_BLOCK.defaultBlockState;
         ClientLevel var10 = (ClientLevel)var1;
         if (var8.RIOCCRRCHIIHOOIOCHOCIHHCIOCOIO()) {
            SoundType var11 = var9.getSoundType();
            var10.playLocalSound(var2, var4, var6, var11.getBreakSound(), SoundSource.BLOCKS, (var11.getVolume() + 1.0F) / 2.0F, var11.getPitch() * 0.8F, false);
         }

         ThreadLocalRandom var22 = ThreadLocalRandom.current();

         for (int var12 = 0; var12 < 27; var12++) {
            int var13 = var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var22);

            for (int var14 = 0; var14 < var13; var14++) {
               double var15 = (double)(var22.nextFloat() * 2.0F - 1.0F);
               double var17 = (double)(var22.nextFloat() * 2.0F - 1.0F);
               double var19 = (double)(var22.nextFloat() * 2.0F - 1.0F);
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var21 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var10, var2, var4, var6, var15, var17, var19, var9
               );
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
                  var21.init$v1_16_1();
               }

               Minecraft.getInstance().particleEngine.add(var21);
            }
         }
      }
   }
}
