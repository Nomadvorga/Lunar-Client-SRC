package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH extends Suggestion {
   private final String CIOIIOCHCOCOHOHCOOHHHOORCCIRIR;

   public CCCRIROROCORHRRIIOCIOHRCROIOHH(StringRange var1, String var2, String var3) {
      super(var1, var2 + " " + var3);
      this.CIOIIOCHCOCOHOHCOOHHHOORCCIRIR = var3;
   }

   public String apply(String var1) {
      return var1.substring(0, this.getRange().getStart()) + this.CIOIIOCHCOCOHOHCOOHHHOORCCIRIR + var1.substring(this.getRange().getEnd());
   }

   public int OOIOHCIRICRHICOROCIORRCOIOCOIR() {
      return this.getRange().getStart() + this.CIOIIOCHCOCOHOHCOOHHHOORCCIRIR.length();
   }
}
