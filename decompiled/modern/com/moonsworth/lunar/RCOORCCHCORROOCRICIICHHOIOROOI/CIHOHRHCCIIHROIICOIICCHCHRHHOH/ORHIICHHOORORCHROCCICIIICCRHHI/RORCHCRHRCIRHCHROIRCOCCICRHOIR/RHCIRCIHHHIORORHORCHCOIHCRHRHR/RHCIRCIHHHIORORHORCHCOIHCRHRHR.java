package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.client.CIHCCCICCIHOORHHIIORCHICRIROCI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({LanguageManager.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Map<String, LanguageInfo> languages;

   @Shadow
   public abstract void setSelected$v1_16_1(LanguageInfo var1);

   @Shadow
   public abstract void setSelected$v1_19_4(String var1);

   @Shadow
   public abstract String getSelected$v1_19_4();

   @Unique
   private String lunar$normalizeCountryCode(String var1) {
      return Arrays.stream(var1.split("_")).reduce("", (var0, var1x) -> !var0.isEmpty() ? var0 + "_" + var1x.toUpperCase() : var1x);
   }

   public List<IIRRCOIICHHCIOHHOOIOHIHIHHCHCR> bridge$getLanguages() {
      return this.languages.entrySet().stream().map(var1 -> {
         String var2 = this.lunar$normalizeCountryCode(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? var1.getKey() : var1.getValue().code$v1_16_1);
         return new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var2, var1.getValue().region, var1.getValue().name, OROIHROHIRIOOOCCICOOOICHRCOCHI.isSupported(var2));
      }).collect(Collectors.toList());
   }

   public void bridge$setCurrentLanguage(String var1) {
      var1 = var1.toLowerCase();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         if (!var1.equals(this.getSelected$v1_19_4())) {
            this.setSelected$v1_19_4(var1);
            Minecraft.getInstance().options.languageCode = var1;
            Minecraft.getInstance().reloadResourcePacks();
            Minecraft.getInstance().options.save();
         }
      } else {
         this.setSelected$v1_16_1(this.languages.get(var1));
         Minecraft var2 = Minecraft.getInstance();
         LanguageInfo var3 = this.languages.get(var1);
         var2.options.languageCode = var3.code$v1_16_1;
         var2.reloadResourcePacks();
         var2.options.save();
      }
   }
}
