package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   targets = {"net.minecraft.locale.Language$1"}
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"has"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void impl$onFormat(String var0, CallbackInfoReturnable<Boolean> var1) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR();
      if (var2 != null && var2.OICHORHOCRIRIORIHIOOIICIHRCROC() != null) {
         String var3 = var2.OICHORHOCRIRIORIHIOOIICIHRCROC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, new String[0], false);
         if (var3 != null) {
            var1.setReturnValue(true);
         }
      }
   }
}
