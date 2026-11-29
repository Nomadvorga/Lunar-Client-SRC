package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRORHCOICCROICICCIOHROHOCIROOR;
import net.minecraft.client.renderer.feature.TextFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.TextFeatureRenderer_v26_2.GlyphRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({TextFeatureRenderer_v26_2.class})
public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @WrapOperation(
      method = {"buildGroup"},
      at = {@At(
         value = "NEW",
         target = "(Lnet/minecraft/client/renderer/feature/TextFeatureRenderer_v26_2;)Lnet/minecraft/client/renderer/feature/TextFeatureRenderer_v26_2$GlyphRenderer;"
      )}
   )
   private GlyphRenderer lunar$overrideGlyphRenderer(TextFeatureRenderer_v26_2 var1, Operation<GlyphRenderer> var2) {
      return new CRORHCOICCROICICCIOHROHOCIROOR(var1);
   }
}
