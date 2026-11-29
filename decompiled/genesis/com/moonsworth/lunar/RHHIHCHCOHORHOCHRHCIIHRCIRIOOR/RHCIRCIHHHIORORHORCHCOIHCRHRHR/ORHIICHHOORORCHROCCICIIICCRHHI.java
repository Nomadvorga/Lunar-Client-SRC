package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class ORHIICHHOORORCHROCCICIIICCRHHI extends OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private final String RHORIHIOHHCHHCCCIROOCOCRRHORRC;

   public ORHIICHHOORORCHROCCICIIICCRHHI(String var1) {
      this.RHORIHIOHHCHHCCCIROOCOCRRHORRC = var1;
   }

   @Override
   public Collection<RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      return List.copyOf(var1.getData().values());
   }

   @Override
   public String getId() {
      return "freeze/" + Objects.hash(this.OOOHRIIHCOHOCIHROOOHHHCHOHHHCC());
   }

   @Override
   public String getNamespace() {
      return this.RHORIHIOHHCHHCCCIROOCOCRRHORRC;
   }

   public static ORHIICHHOORORCHROCCICIIICCRHHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var0, final CIHOHRHCCIIHROIICOIICCHCHRHHOH... var1) {
      return new ORHIICHHOORORCHROCCICIIICCRHHI(var0) {
         {
            HashSet var3 = new HashSet<>(Arrays.asList(var1));
            this.CHOOOCHOIOOCRHRHCOCOIORRIOROHR.addAll(var3);
            this.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var1xxx -> var3);
         }
      };
   }
}
