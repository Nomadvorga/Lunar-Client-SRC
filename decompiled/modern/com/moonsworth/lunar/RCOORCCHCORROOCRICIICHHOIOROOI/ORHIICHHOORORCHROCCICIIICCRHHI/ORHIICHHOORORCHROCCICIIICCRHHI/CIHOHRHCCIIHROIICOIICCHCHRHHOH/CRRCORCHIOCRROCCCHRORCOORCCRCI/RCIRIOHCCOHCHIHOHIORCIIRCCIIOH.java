package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({PostChain.class})
public class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @WrapOperation(
      method = {"updateOrthoMatrix$v1_16_1", "resize$v1_16_1"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/PostChain;screenTarget$v1_16_1:Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget lunar$rewindDimensions(PostChain var1, Operation<RenderTarget> var2) {
      RenderTarget var3 = (RenderTarget)var2.call(new Object[]{var1});
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CIRCRIROCCCOORROOHCCCOIOCOICII();
         return var4 != null && var3 == var4.IIOCIROHHOOIRIROHRORIHRCHOCCRO().HOHORIIROOOIHHHOORRIHOHRCROOCH()
            ? Minecraft.getInstance().getMainRenderTarget$v1_16_1()
            : var3;
      } else {
         return var3;
      }
   }
}
