package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleRenderType_v1_21_4;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {ParticleEngine.class},
   priority = 600
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"createParticle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onAddParticle(
      ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<Particle> var14
   ) {
      Particle[] var15 = new Particle[1];
      ORIRROORIIOOHHOHRIHCCRRHIORIOI var16 = (ORIRROORIIOOHHOHRIHCCRRHIORIOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            ORIRROORIIOOHHOHRIHCCRRHIORIOI.class,
            () -> {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14x = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO())
                  .particleEngine;
               Particle var15x = var14x.bridge$makeParticle(var1, var2, var4, var6, var8, var10, var12);
               if (var15x == null) {
                  return null;
               } else {
                  var15[0] = var15x;
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var16x = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var15x;
                  int var17 = BuiltInRegistries.PARTICLE_TYPE.getId(var1.getType());
                  var16x.bridge$setParticleType(
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getParticleFromId(
                        var17
                     )
                  );
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var18 = var16x.bridge$getParticleType();
                  return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var18,
                     var2,
                     var4,
                     var6,
                     (float)var8,
                     (float)var10,
                     (float)var12,
                     var16x.bridge$getRed(),
                     var16x.bridge$getGreen(),
                     var16x.bridge$getBlue(),
                     0.0F
                  );
               }
            }
         );
      if (var16 != null && var16.isCancelled()) {
         var14.setReturnValue(var15[0]);
      }
   }

   @Inject(
      method = {"add"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindPreventSpawnUselessParticles(Particle var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(
            var1x -> var1x.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > (long)(var1.lifetime - var1.age)
         )) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"render$v1_16_1", "render$v1_20_5", "render$v1_21_4", "extract$v1_21_9", "extract$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindRenderParticles$v1_16_1(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI();
      if (var2.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
         IROORICIORORHHCIRCHOCRHIOOCHHR var3 = var2.CIRCRIROCCCOORROOHCCCOIOCOICII().OHRCHIOICIIHRHCOOICIOHOOOIIHHH();
         if ((Boolean)var3.ORCIIHRCIRICIICHHCCHCIIHHRIOII().get() && !(Boolean)var3.HRCOIORRHICCOIROORIHICRHHCHHHR().get()) {
            var1.cancel();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28,
      max = 32
   )
   @WrapOperation(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/Particle;getRenderType$v1_21_4()Lnet/minecraft/client/particle/ParticleRenderType_v1_21_4;"
      )}
   )
   private ParticleRenderType_v1_21_4 lunar$modifyRenderType$v1_21_4(Particle var1, Operation<ParticleRenderType_v1_21_4> var2) {
      ParticleRenderType_v1_21_4 var3 = (ParticleRenderType_v1_21_4)var2.call(new Object[]{var1});
      if (var3 == ParticleRenderType_v1_21_4.PARTICLE_SHEET_OPAQUE$v1_21_4) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1)
            .CHCCRHHOHOOHOICOCOROICOIRHORRR();
         if (var4 != null && var4.translucent()) {
            var3 = ParticleRenderType_v1_21_4.PARTICLE_SHEET_TRANSLUCENT$v1_21_4;
         }
      }

      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"destroy$v1_16_1", "crack$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelDigParticles(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IRICIHOORCHCCCIIROOHHHCCCHHIHR()
         .OHRRICROICCCRHHHIHRCRRCICOHHCH()) {
         var1.cancel();
      }
   }
}
