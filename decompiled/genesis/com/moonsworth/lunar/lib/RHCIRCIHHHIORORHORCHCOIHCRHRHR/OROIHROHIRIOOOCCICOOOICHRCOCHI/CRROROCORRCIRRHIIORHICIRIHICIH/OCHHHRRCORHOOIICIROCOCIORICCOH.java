package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

public final class OCHHHRRCORHOOIICIROCOCIORICCOH<F extends CRRCORCHIOCRROCCCHRORCOORCCRCI> {
   protected int IRCIHIIIIRHRCRCHOICRRRHORRIIRO;

   protected OCHHHRRCORHOOIICIROCOCIORICCOH(int var1) {
      this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO = var1;
   }

   public static <F extends CRRCORCHIOCRROCCCHRORCOORCCRCI> OCHHHRRCORHOOIICIROCOCIORICCOH<F> RHCIRCIHHHIORORHORCHCOIHCRHRHR(F[] var0) {
      if (var0.length > 31) {
         String var6 = var0[0].getClass().getName();
         throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", var6, var0.length));
      } else {
         int var1 = 0;

         for (CRRCORCHIOCRROCCCHRORCOORCCRCI var5 : var0) {
            if (var5.enabledByDefault()) {
               var1 |= var5.getMask();
            }
         }

         return new OCHHHRRCORHOOIICIROCOCIORICCOH<>(var1);
      }
   }

   public static <F extends CRRCORCHIOCRROCCCHRORCOORCCRCI> OCHHHRRCORHOOIICIROCOCIORICCOH<F> ROIHRRIIOOICOOIICCRHHIOOHIOHOI(int var0) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH<>(var0);
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH<F> RHCIRCIHHHIORORHORCHCOIHCRHRHR(F var1) {
      int var2 = this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO | var1.getMask();
      return var2 == this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO ? this : new OCHHHRRCORHOOIICIROCOCIORICCOH<>(var2);
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH<F> OROIHROHIRIOOOCCICOOOICHRCOCHI(F var1) {
      int var2 = this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO & ~var1.getMask();
      return var2 == this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO ? this : new OCHHHRRCORHOOIICIROCOCIORICCOH<>(var2);
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(F var1) {
      return (var1.getMask() & this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO) != 0;
   }

   public int RRIHICIICIOIIRICHCRRRCROIRCCIR() {
      return this.IRCIHIIIIRHRCRCHOICRRRHORRIIRO;
   }
}
