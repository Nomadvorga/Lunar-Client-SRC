package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.SlimeOuterLayer_v1_21_2;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({SlimeOuterLayer_v1_21_2.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 38
   )
   @ModifyExpressionValue(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/SlimeRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/SlimeRenderer_v1_21_2;SLIME_LOCATION:Lnet/minecraft/resources/Identifier;"
      )}
   )
   private Identifier lunar$changeToxicRainSlimeTexture$v1_21_9(Identifier var1, PoseStack var2, SubmitNodeCollector var3, int var4, SlimeRenderState var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC();
      IHCOHCICCORIIRCIRIORIICICHOIRC var7 = var6.ROCCORHIHCCRCCCOCCCHCIIHRRCIHC();
      if (!var6.isEnabled()
         || IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OCIHCOHIRIICORHOIRORRIHCCHHCRC()
            != com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.SPIDERS_DEN
         || !var7.isEnabled()
         || !var7.RHROIHRRROHIHIRROOCOIORRROICIO()) {
         return var1;
      } else {
         return var5.size > 8 ? (Identifier)IHCOHCICCORIIRCIRIORIICICHOIRC.OHOIOCCHOOHIOOIOHOCHOHOORIRCOH : var1;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @ModifyExpressionValue(
      method = {"submit$v1_21_9(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/SlimeRenderState;FF)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/entity/SlimeRenderer_v26_2;SLIME_LOCATION:Lnet/minecraft/resources/Identifier;"
      )}
   )
   private Identifier lunar$changeToxicRainSlimeTexture$v26_2(Identifier var1, PoseStack var2, SubmitNodeCollector var3, int var4, SlimeRenderState var5) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.ORHIICHHOORORCHROCCICIIICCRHHI var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC();
      IHCOHCICCORIIRCIRIORIICICHOIRC var7 = var6.ROCCORHIHCCRCCCOCCCHCIIHRRCIHC();
      if (!var6.isEnabled()
         || IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OCIHCOHIRIICORHOIRORRIHCCHHCRC()
            != com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.SPIDERS_DEN
         || !var7.isEnabled()
         || !var7.RHROIHRRROHIHIRROOCOIORRROICIO()) {
         return var1;
      } else {
         return var5.size > 8 ? (Identifier)IHCOHCICCORIIRCIRIORIICICHOIRC.OHOIOCCHOOHIOOIOHOCHOHOORIRCOH : var1;
      }
   }
}
