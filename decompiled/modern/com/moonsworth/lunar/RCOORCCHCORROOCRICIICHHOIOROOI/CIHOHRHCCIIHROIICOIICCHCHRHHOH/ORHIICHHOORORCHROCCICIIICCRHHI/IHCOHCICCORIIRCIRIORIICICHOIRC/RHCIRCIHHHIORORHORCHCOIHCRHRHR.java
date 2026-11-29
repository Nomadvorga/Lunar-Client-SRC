package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import net.minecraft.client.Option;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({Option.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"lambda$static$39(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181,
         shift = Shift.AFTER
      )}
   )
   private static void lunar$postGammaChanged$v1_17(Options var0, Double var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"lambda$static$31(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181,
         shift = Shift.AFTER
      )}
   )
   private static void lunar$postGammaChanged$v1_16(Options var0, Double var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7,
      min = 7
   )
   @Inject(
      method = {"lambda$static$37(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181,
         shift = Shift.AFTER
      )}
   )
   private static void lunar$postGammaChanged$v1_16_5(Options var0, Double var1, CallbackInfo var2) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0
      );
   }
}
