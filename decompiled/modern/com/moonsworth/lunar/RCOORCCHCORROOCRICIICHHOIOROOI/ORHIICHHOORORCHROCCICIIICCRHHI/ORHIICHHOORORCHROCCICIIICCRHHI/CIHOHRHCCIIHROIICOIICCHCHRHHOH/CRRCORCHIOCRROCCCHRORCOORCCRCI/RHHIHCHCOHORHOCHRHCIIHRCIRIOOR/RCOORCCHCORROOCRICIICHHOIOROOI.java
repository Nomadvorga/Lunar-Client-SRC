package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.state.HitboxRenderState;
import net.minecraft.client.renderer.entity.state.HitboxesRenderState;
import net.minecraft.client.renderer.feature.HitboxFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 34
)
@Mixin({HitboxFeatureRenderer.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Unique
   private static float LUNAR$ALPHA;

   @Inject(
      method = {"renderHitboxesAndViewVector"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShapeRenderer;renderVector$v1_21_2(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lorg/joml/Vector3f;Lnet/minecraft/world/phys/Vec3;I)V"
      )},
      cancellable = true
   )
   private static void lunar$renderVector(PoseStack var0, HitboxesRenderState var1, VertexConsumer var2, float var3, CallbackInfo var4) {
      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5
         && var5.lunar$getLunarHitboxRenderState() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIRRCOORIHCCRHHRCOHROOORHORCCO();
         if (var6.isEnabled()
            && !(Boolean)var6.RHCORRICRCCROICIRHOCRCOCRCRIRO(var5.lunar$getLunarHitboxRenderState().RRRHRIHRHRRIHCRRRRROCRHCHRHCCO())
               .OHHCCOCRRICRRCICRICOROCORRRHOI()
               .get()) {
            var4.cancel();
         }
      }
   }

   @WrapWithCondition(
      method = {"renderHitboxesAndViewVector"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/HitboxFeatureRenderer;renderHitbox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/client/renderer/entity/state/HitboxRenderState;)V"
      )}
   )
   private static boolean lunar$modifyHitboxColor(PoseStack var0, VertexConsumer var1, HitboxRenderState var2, @Local(argsOnly = true) HitboxesRenderState var3) {
      LUNAR$ALPHA = 1.0F;
      if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4
         && var4.lunar$getLunarHitboxRenderState() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIRRCOORIHCCRHHRCOHROOORHORCCO();
         if (!var5.isEnabled()) {
            return true;
         }

         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var6 = var4.lunar$getLunarHitboxRenderState();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = var5.RHCORRICRCCROICIRHOCRCOCRCRIRO(
            var6.RRRHRIHRHRRIHCRRRRROCRHCHRHCCO()
         );
         boolean var8 = Math.abs(Math.abs(var2.y1() - var2.y0()) - 0.02) < 1.0E-6;
         if (var8 && !(Boolean)var7.OHHCCOCRRICRRCICRICOROCORRRHOI().get()) {
            return false;
         }

         if (!var8) {
            int var9 = var7.CRORHCOICCROICICCIOHROHOCIROOR(var6.RIOHHROIIRIHOHORORRROROOCHCCCI()).HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F);
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
               .bridge$setRed(com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var9));
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
               .bridge$setGreen(com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var9));
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2)
               .bridge$setBlue(com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var9));
            LUNAR$ALPHA = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var9);
         }
      }

      return true;
   }

   @ModifyConstant(
      method = {"renderHitbox"},
      constant = {@Constant(
         floatValue = 1.0F
      )}
   )
   private static float lunar$modifyAlpha(float var0) {
      return LUNAR$ALPHA;
   }

   @Inject(
      method = {"renderHitboxesAndViewVector"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$hideHitbox(PoseStack var0, HitboxesRenderState var1, VertexConsumer var2, float var3, CallbackInfo var4) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RICHHCCOIHCROHROICHORIRIIHHCOI
         )
       {
         var4.cancel();
      }

      if (var1 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var6 = var5.lunar$getLunarHitboxRenderState();
         if (var6 != null) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.COCRRIIORICRHHIIIIORHRCHRIOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .RIRRCOORIHCCRHHRCOHROOORHORCCO();
            if (var7.isEnabled()
               && !var7.RHCORRICRCCROICIRHOCRCOCRCRIRO(var6.RRRHRIHRHRRIHCRRRRROCRHCHRHCCO())
                  .CRHHIICHIHHRROHRRHCORCOHRCHCIO(var6.RIOHHROIIRIHOHORORRROROOCHCCCI())) {
               var4.cancel();
            }
         }
      }
   }
}
