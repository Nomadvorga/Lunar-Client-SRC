package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.ichor.api.IchorAPI;
import net.minecraft.client.ClientBrandRetriever;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin({ClientBrandRetriever.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Overwrite
   public static String getClientModName() {
      com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var0 = (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI)IchorAPI.getPipeline(
            ClientBrandRetriever.class
         )
         .orElseThrow();
      String var1 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.getClientBrand();
      if (var0.hasModule("fabric")) {
         var1 = var1 + ",fabric";
      }

      return var1;
   }
}
