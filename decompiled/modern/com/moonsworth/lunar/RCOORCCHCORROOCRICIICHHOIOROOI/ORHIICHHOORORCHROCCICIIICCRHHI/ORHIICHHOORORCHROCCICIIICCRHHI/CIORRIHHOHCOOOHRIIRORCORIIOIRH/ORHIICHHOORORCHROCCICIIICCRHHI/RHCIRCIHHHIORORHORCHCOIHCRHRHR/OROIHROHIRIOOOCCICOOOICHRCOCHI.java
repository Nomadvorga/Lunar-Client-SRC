package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository_v1_16_5;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PackRepository_v1_16_5.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public Map<String, Pack> available;
   @Shadow
   public List<Pack> selected;

   @Inject(
      method = {"discoverAvailable"},
      at = {@At("HEAD")}
   )
   private void lunar$setupSelectiveDiscovery(CallbackInfoReturnable<Map<String, Pack>> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.RROOORCCHOCIOIOCHIICHRCOHORHOH()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$isRepositoryReloadManual()) {
         PackRepository_v1_16_5 var2 = (PackRepository_v1_16_5)this;
         if (Minecraft.getInstance().getResourcePackRepository$v1_16_5() == var2) {
            HashMap var3 = new HashMap();

            for (Pack var5 : this.selected) {
               if (var5 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
                  )
                {
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5;
                  if (var6.bridge$getParentDirPath() != null) {
                     var3.computeIfAbsent(var6.bridge$getParentDirPath(), var0 -> new ArrayList<>()).add(var5.getId());
                  }
               }
            }

            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOCHHRCHOOHOOIRCHRICCIOCRRRICO = var3;
         }
      }
   }

   @Inject(
      method = {"discoverAvailable"},
      at = {@At("RETURN")}
   )
   private void lunar$combineOldPacks(CallbackInfoReturnable<Map<String, Pack>> var1, @Local Map<String, Pack> var2) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOCHHRCHOOHOOIRCHRICCIOCRRRICO
         != null) {
         PackRepository_v1_16_5 var3 = (PackRepository_v1_16_5)this;
         if (Minecraft.getInstance().getResourcePackRepository$v1_16_5() == var3) {
            Map var4 = this.available
               .entrySet()
               .stream()
               .filter(
                  var0 -> {
                     if (var0.getValue() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1x
                        && var1x.bridge$getParentDirPath() != null) {
                        return true;
                     }

                     return false;
                  }
               )
               .collect(Collectors.toMap(Entry::getKey, Entry::getValue));

            for (Pack var6 : this.selected) {
               var4.remove(var6.getId());
            }

            var2.putAll(var4);
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOCHHRCHOOHOOIRCHRICCIOCRRRICO = null;
         }
      }
   }
}
