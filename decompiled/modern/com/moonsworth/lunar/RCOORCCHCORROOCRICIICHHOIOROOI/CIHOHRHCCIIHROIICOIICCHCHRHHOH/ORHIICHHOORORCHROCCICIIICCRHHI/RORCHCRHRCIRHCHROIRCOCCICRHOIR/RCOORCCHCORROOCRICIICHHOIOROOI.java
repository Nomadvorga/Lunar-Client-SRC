package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository_v1_16_1;
import net.minecraft.server.packs.repository.PackRepository_v1_16_5;
import net.minecraft.server.packs.repository.Pack.Position;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin({PackRepository_v1_16_1.class, PackRepository_v1_16_5.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @ModifyReturnValue(
      method = {"rebuildSelected"},
      at = {@At("RETURN")}
   )
   private List<Pack> lunar$keepLunarPacksAtBottom(List<Pack> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList(var1.size());

      for (Pack var5 : var1) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var5
            )) {
            var2.add(var5);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
            && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var5
            )) {
            var2.add(var5);
         } else {
            var3.add(var5);
         }
      }

      if (var2.isEmpty()) {
         return var1;
      } else {
         int var6 = 0;

         while (var6 < var3.size() && ((Pack)var3.get(var6)).isFixedPosition() && ((Pack)var3.get(var6)).getDefaultPosition() == Position.BOTTOM) {
            var6++;
         }

         var3.addAll(var6, var2);
         return var3;
      }
   }
}
