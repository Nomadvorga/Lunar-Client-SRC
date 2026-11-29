package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH;

import net.minecraft.client.resources.language.I18n;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({I18n.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements com.moonsworth.lunar.client.CIHCCCICCIHOORHHIIORCHICRIROCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Inject(
      method = {"get"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void impl$onFormat(String var0, Object[] var1, CallbackInfoReturnable<String> var2) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR();
      if (var3 != null && var3.OICHORHOCRIRIORIHIOOIICIHRCROC() != null) {
         String var4 = var3.OICHORHOCRIRIORIHIOOIICIHRCROC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, false);
         if (var4 != null) {
            var2.setReturnValue(String.format(var4, var1));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Inject(
      method = {"exists$v1_16_1"},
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

   public String getLanguagePath() {
      return null;
   }
}
