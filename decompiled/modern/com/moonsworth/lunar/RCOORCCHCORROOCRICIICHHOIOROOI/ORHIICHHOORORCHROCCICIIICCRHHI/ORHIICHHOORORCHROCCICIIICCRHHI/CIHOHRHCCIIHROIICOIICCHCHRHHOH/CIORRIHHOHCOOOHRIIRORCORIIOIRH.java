package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Util.class})
public class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @Inject(
      method = {"getMillis"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$overrideSystemTime(CallbackInfoReturnable<Long> var0) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var1 != null) {
         ORIRROORIIOOHHOHRIHCCRRHIORIOI var2 = var1.OIOCROCICCICIHRCCOOOIRICRHHCRO();
         if (var2 != null) {
            com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = var2.OCCIROIIRHHCICOOOIIHROHIHRCICI();
            if (var3.OCRCHIOHIOHRHOCHCHIRHHRHRICCRC()) {
               com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHROIIORHHIIOIOIRCRRROCRHCHICH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = var3.CIRCRIROCCCOORROOHCCCOIOCOICII()
                  .CHRHIIHRRRHOIHICIOICHCRIRRRHOR();
               var0.setReturnValue(var4.getTime());
            }
         }
      }
   }
}
