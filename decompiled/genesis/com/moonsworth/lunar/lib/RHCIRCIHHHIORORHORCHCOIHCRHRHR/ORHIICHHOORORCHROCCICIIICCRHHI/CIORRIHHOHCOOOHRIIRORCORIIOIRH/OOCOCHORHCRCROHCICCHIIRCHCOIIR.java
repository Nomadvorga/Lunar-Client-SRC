package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;

public class OOCOCHORHCRCROHCICCHIIRCHCOIIR implements Serializable {
   private static final long OCORRIHHCROIOCRRCICHCIHORCIHIR = 1L;
   protected static final OOCOCHORHCRCROHCICCHIIRCHCOIIR HOHIOCHRRHHOHCOOHICHHHOHOROIIC = new OOCOCHORHCRCROHCICCHIIRCHCOIIR();

   public boolean HOIIIRRIHOCORRICHCRCIHICRIHCCI(Class<?> var1) {
      return false;
   }

   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR CRRCORCHIOCRROCCCHRORCOORCCRCI(Class<?>[] var0) {
      if (var0 == null) {
         return HOHIOCHRRHHOHCOOHICHHHOHOROIIC;
      } else {
         switch (var0.length) {
            case 0:
               return HOHIOCHRRHHOHCOOHICHHHOHOROIIC;
            case 1:
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0[0]);
            default:
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
         }
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends OOCOCHORHCRCROHCICCHIIRCHCOIIR {
      private static final long COICOCICIOORHOCHHOICOHRIIHCOII = 1L;
      private final Class<?> IHRHORRCHROHRIORHCRCCCOOCHCICI;

      public OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var1) {
         this.IHRHORRCHROHRIORHCRCCCOOCHCICI = var1;
      }

      @Override
      public boolean HOIIIRRIHOCORRICHCRCIHICRIHCCI(Class<?> var1) {
         return var1 == this.IHRHORRCHROHRIORHCRCCCOOCHCICI || this.IHRHORRCHROHRIORHCRCCCOOCHCICI.isAssignableFrom(var1);
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OOCOCHORHCRCROHCICCHIIRCHCOIIR implements Serializable {
      private static final long CCROHOIIOCOHIHCCIIOROOCHORCIHI = 1L;
      private final Class<?>[] HIRIRRHHHOHOIIHCRHCOCICOOORIRC;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?>[] var1) {
         this.HIRIRRHHHOHOIIHCRHCOCICOOORIRC = var1;
      }

      @Override
      public boolean HOIIIRRIHOCORRICHCRCIHICRIHCCI(Class<?> var1) {
         int var2 = 0;

         for (int var3 = this.HIRIRRHHHOHOIIHCRHCOCICOOORIRC.length; var2 < var3; var2++) {
            Class var4 = this.HIRIRRHHHOHOIIHCRHCOCICOOORIRC[var2];
            if (var1 == var4 || var4.isAssignableFrom(var1)) {
               return true;
            }
         }

         return false;
      }
   }
}
