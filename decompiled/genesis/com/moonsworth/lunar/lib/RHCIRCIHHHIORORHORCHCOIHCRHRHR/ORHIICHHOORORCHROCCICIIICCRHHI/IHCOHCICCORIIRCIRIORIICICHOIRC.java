package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC {
   public abstract Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2, CIHOHRHCCIIHROIICOIICCHCHRHHOH var3, Object var4);

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IHCOHCICCORIIRCIRIORIICICHOIRC implements Serializable {
      private static final long RRHHRIHRROHOOCHHORHROCIRCIIHRH = 1L;
      protected final Map<String, Object> OOOHHIHOCROCIOHHHCRHIHHCCCOCHC;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         this(new HashMap<>());
      }

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Map<String, Object> var1) {
         this.OOOHHIHOCROCIOHHHCRHIHHCCCOCHC = var1;
      }

      public IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR CRHHIICHIHHRROHRRHCORCOHRCHCIO(String var1, Object var2) {
         this.OOOHHIHOCROCIOHHHCRHIHHCCCOCHC.put(var1, var2);
         return this;
      }

      public IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Class<?> var1, Object var2) {
         this.OOOHHIHOCROCIOHHHCRHIHHCCCOCHC.put(var1.getName(), var2);
         return this;
      }

      @Override
      public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2, CIHOHRHCCIIHROIICOIICCHCHRHHOH var3, Object var4) {
         if (!(var1 instanceof String)) {
            var2.RCOORCCHCORROOCRICIICHHOIOROOI(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IHIIOORICRHCHCCRHIHICOHROHHCOI(
                  var1
               ),
               String.format(
                  "Unrecognized inject value id type (%s), expecting String",
                  com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IOHCHOCIRCHCHCOCCRCRCIROCOICII(
                     var1
                  )
               )
            );
         }

         String var5 = (String)var1;
         Object var6 = this.OOOHHIHOCROCIOHHHCRHIHHCCCOCHC.get(var5);
         if (var6 == null && !this.OOOHHIHOCROCIOHHHCRHIHHCCCOCHC.containsKey(var5)) {
            throw new IllegalArgumentException("No injectable id with value '" + var5 + "' found (for property '" + var3.getName() + "')");
         } else {
            return var6;
         }
      }
   }
}
