package com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ichor.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.util.ArrayList;
import java.util.List;

public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      super("lunar-platform");
   }

   @Override
   public List<RCOORCCHCORROOCRICIICHHOIOROOI> init(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      ArrayList var2 = new ArrayList();

      for (ORHIICHHOORORCHROCCICIIICCRHHI var6 : ORHIICHHOORORCHROCCICIIICCRHHI.values()) {
         if (var1.HOIRIICOCCIIHIHHRHHORRICCHHRCH().contains(var6)) {
            var2.add(var6);
         }
      }

      return var2;
   }
}
