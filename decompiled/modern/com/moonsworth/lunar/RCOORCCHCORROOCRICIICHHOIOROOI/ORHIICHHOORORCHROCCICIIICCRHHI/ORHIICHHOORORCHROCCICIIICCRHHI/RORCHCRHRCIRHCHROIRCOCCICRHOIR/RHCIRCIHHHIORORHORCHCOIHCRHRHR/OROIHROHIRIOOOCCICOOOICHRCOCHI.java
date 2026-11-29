package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.locale.Language;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({TranslatableContents.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Redirect(
      method = {"decompose"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/locale/Language;getOrDefault(Ljava/lang/String;)Ljava/lang/String;"
      )}
   )
   private String impl$decompose(Language var1, String var2) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null
         && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().OICHORHOCRIRIORIHIOOIICIHRCROC() != null) {
         String var3 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .OICHORHOCRIRIORIHIOOIICIHRCROC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, new String[0], false);
         return var3 != null ? var3 : var1.getOrDefault(var2);
      } else {
         return var2;
      }
   }
}
