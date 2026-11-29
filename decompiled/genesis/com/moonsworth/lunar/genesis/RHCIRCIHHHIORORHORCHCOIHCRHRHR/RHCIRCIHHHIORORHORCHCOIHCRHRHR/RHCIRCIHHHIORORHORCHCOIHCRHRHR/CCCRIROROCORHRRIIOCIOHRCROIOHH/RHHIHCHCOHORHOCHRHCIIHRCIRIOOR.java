package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private static final RCOORCCHCORROOCRICIICHHOIOROOI HRRHRHORORCORIHHCCCROHICCHRHHH = new CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      @Override
      public String escape(String var1) {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      protected char[] escape(char var1) {
         return null;
      }
   };

   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
   }

   public static RCOORCCHCORROOCRICIICHHOIOROOI ICRORROIIHHICCIOHHOHIOCICIHHCI() {
      return HRRHRHORORCORIHHCCCROHICCHRHHH;
   }

   public static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HROCOCCOIRRCRHOCOCRIIIIROHRRHO() {
      return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   static OCHHHRRCORHOOIICIROCOCIORICCOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      if (var0 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH) {
         return (OCHHHRRCORHOOIICIROCOCIORICCOH)var0;
      } else if (var0 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0);
      } else {
         throw new IllegalArgumentException("Cannot create a UnicodeEscaper from: " + var0.getClass().getName());
      }
   }

   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var0, char var1) {
      return stringOrNull(var0.escape(var1));
   }

   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var0, int var1) {
      return stringOrNull(var0.escape(var1));
   }

   private static String stringOrNull(char[] var0) {
      return var0 == null ? null : new String(var0);
   }

   private static OCHHHRRCORHOOIICIROCOCIORICCOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(final CIHOHRHCCIIHROIICOIICCHCHRHHOH var0) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH() {
         @Override
         protected char[] escape(int var1) {
            if (var1 < 65536) {
               return var0.escape((char)var1);
            } else {
               char[] var2 = new char[2];
               Character.toChars(var1, var2, 0);
               char[] var3 = var0.escape(var2[0]);
               char[] var4 = var0.escape(var2[1]);
               if (var3 == null && var4 == null) {
                  return null;
               } else {
                  int var5 = var3 != null ? var3.length : 1;
                  int var6 = var4 != null ? var4.length : 1;
                  char[] var7 = new char[var5 + var6];
                  if (var3 != null) {
                     for (int var8 = 0; var8 < var3.length; var8++) {
                        var7[var8] = var3[var8];
                     }
                  } else {
                     var7[0] = var2[0];
                  }

                  if (var4 != null) {
                     for (int var9 = 0; var9 < var4.length; var9++) {
                        var7[var5 + var9] = var4[var9];
                     }
                  } else {
                     var7[var5] = var2[1];
                  }

                  return var7;
               }
            }
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final Map<Character, String> IRRIIHIIRIRRHIHOIHIRHHIIROHOCO = new HashMap<>();
      private char safeMin = 0;
      private char safeMax = '\uffff';
      private String unsafeReplacement = null;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @CanIgnoreReturnValue
      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORHIICHHOORORCHROCCICIIICCRHHI(char var1, char var2) {
         this.safeMin = var1;
         this.safeMax = var2;
         return this;
      }

      @CanIgnoreReturnValue
      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCRRIHHIIICIIHIHHOCHCORCHCRHCR(@Nullable String var1) {
         this.unsafeReplacement = var1;
         return this;
      }

      @CanIgnoreReturnValue
      public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OROIHROHIRIOOOCCICOOOICHRCOCHI(char var1, String var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
         this.IRRIIHIIRIRRHIHOIHIRHHIIROHOCO.put(var1, var2);
         return this;
      }

      public RCOORCCHCORROOCRICIICHHOIOROOI IHOHRCIRHORRIIRIRIHCHHCOOOORHH() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.IRRIIHIIRIRRHIHOIHIRHHIIROHOCO, this.safeMin, this.safeMax
         ) {
            private final char[] RCCCCHHHOIHICRHIHCOROIROCRHHII = RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.unsafeReplacement != null
               ? RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.unsafeReplacement.toCharArray()
               : null;

            @Override
            protected char[] escapeUnsafe(char var1) {
               return this.RCCCCHHHOIHICRHIHCOROIROCRHHII;
            }
         };
      }
   }
}
