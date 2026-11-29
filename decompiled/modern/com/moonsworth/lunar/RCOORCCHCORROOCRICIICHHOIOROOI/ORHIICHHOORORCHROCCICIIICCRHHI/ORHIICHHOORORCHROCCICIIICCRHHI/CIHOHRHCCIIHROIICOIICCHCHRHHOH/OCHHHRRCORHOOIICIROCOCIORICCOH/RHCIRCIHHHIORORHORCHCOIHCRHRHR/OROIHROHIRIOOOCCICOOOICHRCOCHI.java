package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.HCOOROHOIIOIHHCIIHCICROROOOHRH;
import java.util.Arrays;
import java.util.Map;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LanguageManager.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public String currentCode;
   @Shadow
   public Map<String, LanguageInfo> languages;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void lunar$onConstruct(CallbackInfo var1) {
      this.lunar$handleLanguageUpdate();
   }

   @Inject(
      method = {"setSelected$v1_16_1", "setSelected$v1_19_4"},
      at = {@At("TAIL")}
   )
   private void lunar$setSelected$v1_16_1(CallbackInfo var1) {
      this.lunar$handleLanguageUpdate();
   }

   @Unique
   private void lunar$handleLanguageUpdate() {
      String var1 = this.lunar$normalizeCountryCode(this.currentCode);
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null
         && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().OICHORHOCRIRIORIHIOOIICIHRCROC() != null) {
         com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().OICHORHOCRIRIORIHIOOIICIHRCROC().setLanguage(var1);
      } else {
         HCOOROHOIIOIHHCIIHCICROROOOHRH.IOOIHCCCCIHRCRCOOCCCHOHHRCORHH = var1;
      }
   }

   @Unique
   private String lunar$normalizeCountryCode(String var1) {
      return Arrays.stream(var1.split("_")).reduce("", (var0, var1x) -> !var0.isEmpty() ? var0 + "_" + var1x.toUpperCase() : var1x);
   }

   @Inject(
      method = {"onResourceManagerReload"},
      at = {@At("TAIL")}
   )
   private void lunar$webosr$onResourceManagerReload(CallbackInfo var1) {
      if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null) {
         com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .OICHORHOCRIRIORIHIOOIICIHRCROC()
            .HHIRHCOOHHOIHRHOCCRCIIOCCRICOO();
      }
   }
}
