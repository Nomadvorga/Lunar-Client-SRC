package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.renderer.blockentity.AbstractSignRenderer_v26_1;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({AbstractSignRenderer_v26_1.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Inject(
      method = {"isOutlineVisible"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$alwaysGlowWhileRecording(BlockPos var0, CallbackInfoReturnable<Boolean> var1) {
      if (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOORCOCIORCCIHCRICOOOROIICO()
         )
       {
         var1.setReturnValue(true);
      }
   }
}
