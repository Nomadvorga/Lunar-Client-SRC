package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import lombok.Generated;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.FormattedCharSequence;

public final class RCOORCCHCORROOCRICIICHHOIOROOI {
   public static FormattedCharSequence OROIHROHIRIOOOCCICOOOICHRCOCHI(FormattedCharSequence var0) {
      return com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IOHOIIOROOHOHRCHHIHRIOCOICHHOI()
         ? var1 -> var0.accept((var1x, var2, var3) -> var1.accept(var1x, ORHIICHHOORORCHROCCICIIICCRHHI(var2), var3))
         : var0;
   }

   private static Style ORHIICHHOORORCHROCCICIIICCRHHI(Style var0) {
      TextColor var1 = var0.getColor();
      if (var1 == null) {
         return var0;
      } else {
         int var2 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ROCCCRCCICIHCICHCIROHOCCICCHCI(
            var1.value & 16777215
         );
         return var2 == -1 ? var0 : var0.withColor(TextColor.fromRgb(var2));
      }
   }

   @Generated
   private RCOORCCHCORROOCRICIICHHOIOROOI() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
