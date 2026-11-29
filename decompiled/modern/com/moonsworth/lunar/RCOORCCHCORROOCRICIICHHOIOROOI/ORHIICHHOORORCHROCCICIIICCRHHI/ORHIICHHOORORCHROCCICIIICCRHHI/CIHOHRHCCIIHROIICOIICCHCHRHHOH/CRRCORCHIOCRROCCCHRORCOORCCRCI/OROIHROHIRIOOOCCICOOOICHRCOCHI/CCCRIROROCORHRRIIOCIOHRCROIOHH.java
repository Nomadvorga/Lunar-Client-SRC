package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.client.renderer.blockentity.SignRenderer_v1_17_0;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8,
   max = 27
)
@Mixin({SignRenderer_v1_17_0.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @Inject(
      method = {"isOutlineVisible$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$alwaysGlowWhileRecording$v1_17_0(SignBlockEntity var0, int var1, CallbackInfoReturnable<Boolean> var2) {
      if (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOORCOCIORCCIHCRICOOOROIICO()
         )
       {
         var2.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 27
   )
   @Inject(
      method = {"isOutlineVisible$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$alwaysGlowWhileRecording$v1_20_0(BlockPos var0, int var1, CallbackInfoReturnable<Boolean> var2) {
      if (com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOORCOCIORCCIHCRICOOOROIICO()
         )
       {
         var2.setReturnValue(true);
      }
   }
}
