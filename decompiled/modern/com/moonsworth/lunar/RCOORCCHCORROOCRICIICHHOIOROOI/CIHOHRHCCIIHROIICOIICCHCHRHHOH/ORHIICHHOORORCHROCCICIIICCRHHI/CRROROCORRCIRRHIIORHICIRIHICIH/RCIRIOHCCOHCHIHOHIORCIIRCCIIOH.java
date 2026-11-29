package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35,
   max = 39
)
@Mixin({OutputTarget.class})
public abstract class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @ModifyReturnValue(
      method = {"getRenderTarget"},
      at = {@At("RETURN")}
   )
   private RenderTarget lunar$resolveOutput$v1_21_11(RenderTarget var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         var1
      );
   }
}
