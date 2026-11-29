package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SingleQuadParticle.Layer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SingleQuadParticle.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   public float quadSize;
   @Shadow
   public float rCol$v1_21_9;
   @Shadow
   public float alpha$v1_21_9;
   @Shadow
   public float bCol$v1_21_9;
   @Shadow
   public float gCol$v1_21_9;
   @Unique
   private Vector4f lunar$colorBackup = null;
   @Unique
   private float lunar$scaleBackup = 1.0F;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"extract$v1_21_9", "extract$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideParticle$v1_21_9(CallbackInfo var1) {
      if (((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this)
         .IHHOHCHRORHCOOIOOHRIIRCOHIRRHR()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"render$v1_16_1", "extract$v1_21_9", "extract$v26_1"},
      at = {@At("HEAD")}
   )
   private void lunar$onRender(CallbackInfo var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this;
      if (!var2.bridge$isFirework()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var3 = var2.CHCCRHHOHOOHOICOCOROICOIRHORRR();
         if (var3 != null) {
            this.lunar$scaleBackup = this.quadSize;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
               Particle var4 = (Particle)this;
               this.lunar$colorBackup = new Vector4f(var4.rCol$v1_16_1, var4.gCol$v1_16_1, var4.bCol$v1_16_1, var4.alpha$v1_16_1);
            } else {
               this.lunar$colorBackup = new Vector4f(this.rCol$v1_21_9, this.gCol$v1_21_9, this.bCol$v1_21_9, this.alpha$v1_21_9);
            }

            float var9 = var3.RROHRHCCHOHRRRCIOHHIICIRHRICCC(this.lunar$colorBackup.x);
            float var5 = var3.IICORCHRCRCHRIRHCRRORIIRORCHCC(this.lunar$colorBackup.y);
            float var6 = var3.COCRRIIORICRHHIIIIORHRCHRIOCHR(this.lunar$colorBackup.z);
            float var7 = var3.HCCOHCHROCCHIOOHCORCHCOORICRIO(this.lunar$colorBackup.w);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
               Particle var8 = (Particle)this;
               var8.rCol$v1_16_1 = var9;
               var8.gCol$v1_16_1 = var5;
               var8.bCol$v1_16_1 = var6;
               var8.alpha$v1_16_1 = var7;
            } else {
               this.rCol$v1_21_9 = var9;
               this.gCol$v1_21_9 = var5;
               this.bCol$v1_21_9 = var6;
               this.alpha$v1_21_9 = var7;
            }

            this.quadSize = var3.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(this.quadSize);
            if (var7 < 1.0F && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
               RenderSystem.enableBlend$v1_16_1();
               RenderSystem.defaultBlendFunc$v1_16_1();
            }
         }
      }
   }

   @Inject(
      method = {"render$v1_16_1", "extract$v1_21_9", "extract$v26_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onRenderPost(CallbackInfo var1) {
      if (this.lunar$colorBackup != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
            Particle var2 = (Particle)this;
            var2.rCol$v1_16_1 = this.lunar$colorBackup.x;
            var2.gCol$v1_16_1 = this.lunar$colorBackup.y;
            var2.bCol$v1_16_1 = this.lunar$colorBackup.z;
            var2.alpha$v1_16_1 = this.lunar$colorBackup.w;
         } else {
            this.rCol$v1_21_9 = this.lunar$colorBackup.x;
            this.gCol$v1_21_9 = this.lunar$colorBackup.y;
            this.bCol$v1_21_9 = this.lunar$colorBackup.z;
            this.alpha$v1_21_9 = this.lunar$colorBackup.w;
         }

         this.quadSize = this.lunar$scaleBackup;
         this.lunar$colorBackup = null;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @ModifyExpressionValue(
      method = {"extractRotatedQuad$v1_21_9(Lnet/minecraft/client/renderer/state/QuadParticleRenderState;Lorg/joml/Quaternionf;FFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/SingleQuadParticle;getLayer$v1_21_9()Lnet/minecraft/client/particle/SingleQuadParticle$Layer;"
      )}
   )
   private Layer lunar$modifyLayer$v1_21_9(Layer var1) {
      return this.lunar$getLayer$v1_21_9(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyExpressionValue(
      method = {"extractRotatedQuad$v26_1(Lnet/minecraft/client/renderer/state/level/QuadParticleRenderState;Lorg/joml/Quaternionf;FFFF)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/particle/SingleQuadParticle;getLayer$v1_21_9()Lnet/minecraft/client/particle/SingleQuadParticle$Layer;"
      )}
   )
   private Layer lunar$modifyLayer$v26_1(Layer var1) {
      return this.lunar$getLayer$v1_21_9(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private Layer lunar$getLayer$v1_21_9(Layer var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var2 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this)
         .CHCCRHHOHOOHOICOCOROICOIRHORRR();
      if (var2 != null && var2.translucent()) {
         if (var1 == Layer.OPAQUE) {
            var1 = Layer.TRANSLUCENT;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            if (var1 == Layer.OPAQUE_TERRAIN$v26_1) {
               var1 = Layer.TRANSLUCENT_TERRAIN$v26_1;
            } else if (var1 == Layer.OPAQUE_ITEMS$v26_1) {
               var1 = Layer.TRANSLUCENT_ITEMS$v26_1;
            }
         }
      }

      return var1;
   }
}
