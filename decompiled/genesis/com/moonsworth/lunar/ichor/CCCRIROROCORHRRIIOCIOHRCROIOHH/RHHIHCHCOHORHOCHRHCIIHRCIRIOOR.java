package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.Optional;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.ClassMapping;

public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private final MappingSet RIRIIRICHOCRCHICHIOHCORRCICRHC;

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(MappingSet var1) {
      this.RIRIIRICHOCRCHICHIOHCORRCICRHC = var1;
   }

   @Override
   public String remap(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         Optional var2 = this.RIRIIRICHOCRCHICHIOHCORRCICRHC.computeClassMapping(var1);
         if (var2.isPresent()) {
            var1 = ((ClassMapping)var2.get()).getFullDeobfuscatedName();
         }

         return var1;
      } else {
         return var1;
      }
   }

   @Override
   public String unmap(String var1) {
      return var1 != null && !var1.isEmpty() ? OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RIRIIRICHOCRCHICHIOHCORRCICRHC, var1) : var1;
   }
}
