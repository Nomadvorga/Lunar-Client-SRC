package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public enum CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   LOWER_HYPHEN(CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI('-'), "-") {
      @Override
      String normalizeWord(String var1) {
         return ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var1);
      }

      @Override
      String convert(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, String var2) {
         if (var1 == LOWER_UNDERSCORE) {
            return var2.replace('-', '_');
         } else {
            return var1 == UPPER_UNDERSCORE ? ORHIICHHOORORCHROCCICIIICCRHHI.toUpperCase(var2.replace('-', '_')) : super.convert(var1, var2);
         }
      }
   },
   LOWER_UNDERSCORE(CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI('_'), "_") {
      @Override
      String normalizeWord(String var1) {
         return ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var1);
      }

      @Override
      String convert(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, String var2) {
         if (var1 == LOWER_HYPHEN) {
            return var2.replace('_', '-');
         } else {
            return var1 == UPPER_UNDERSCORE ? ORHIICHHOORORCHROCCICIIICCRHHI.toUpperCase(var2) : super.convert(var1, var2);
         }
      }
   },
   LOWER_CAMEL(CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR('A', 'Z'), "") {
      @Override
      String normalizeWord(String var1) {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH.firstCharOnlyToUpper(var1);
      }

      @Override
      String normalizeFirstWord(String var1) {
         return ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var1);
      }
   },
   UPPER_CAMEL(CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR('A', 'Z'), "") {
      @Override
      String normalizeWord(String var1) {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH.firstCharOnlyToUpper(var1);
      }
   },
   UPPER_UNDERSCORE(CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI('_'), "_") {
      @Override
      String normalizeWord(String var1) {
         return ORHIICHHOORORCHROCCICIIICCRHHI.toUpperCase(var1);
      }

      @Override
      String convert(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, String var2) {
         if (var1 == LOWER_HYPHEN) {
            return ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var2.replace('_', '-'));
         } else {
            return var1 == LOWER_UNDERSCORE ? ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var2) : super.convert(var1, var2);
         }
      }
   };

   private final CCCRIROROCORHRRIIOCIOHRCROIOHH wordBoundary;
   private final String wordSeparator;

   private CIHOHRHCCIIHROIICOIICCHCHRHHOH(CCCRIROROCORHRRIIOCIOHRCROIOHH var3, String var4) {
      this.wordBoundary = var3;
      this.wordSeparator = var4;
   }

   public final String to(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, String var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      return var1 == this ? var2 : this.convert(var1, var2);
   }

   String convert(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, String var2) {
      StringBuilder var3 = null;
      int var4 = 0;
      int var5 = -1;

      while (true) {
         var5++;
         if ((var5 = this.wordBoundary.indexIn(var2, var5)) == -1) {
            return var4 == 0 ? var1.normalizeFirstWord(var2) : var3.append(var1.normalizeWord(var2.substring(var4))).toString();
         }

         if (var4 == 0) {
            var3 = new StringBuilder(var2.length() + 4 * var1.wordSeparator.length());
            var3.append(var1.normalizeFirstWord(var2.substring(var4, var5)));
         } else {
            var3.append(var1.normalizeWord(var2.substring(var4, var5)));
         }

         var3.append(var1.wordSeparator);
         var4 = var5 + this.wordSeparator.length();
      }
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH<String, String> converterTo(CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   abstract String normalizeWord(String var1);

   String normalizeFirstWord(String var1) {
      return this.normalizeWord(var1);
   }

   private static String firstCharOnlyToUpper(String var0) {
      return var0.isEmpty() ? var0 : ORHIICHHOORORCHROCCICIIICCRHHI.toUpperCase(var0.charAt(0)) + ORHIICHHOORORCHROCCICIIICCRHHI.toLowerCase(var0.substring(1));
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends OCHHHRRCORHOOIICIROCOCIORICCOH<String, String> implements Serializable {
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH OIRRCIIRROOCIHOCHCRCIHCHHHCRRR;
      private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH HROROCROIOHROROICIOOIRCHHOHOCR;
      private static final long CHRIIIRRCCCRROIORRHHIHIOHIIHHR = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
      ) {
         this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.HROROCROIOHROROICIOOIRCHHOHOCR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      protected String doForward(String var1) {
         return this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR.to(this.HROROCROIOHROROICIOOIRCHHOHOCR, var1);
      }

      protected String doBackward(String var1) {
         return this.HROROCROIOHROROICIOOIRCHHOHOCR.to(this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR, var1);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(
            var1 instanceof com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
            return false;
         } else {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR.equals(var2.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR)
               && this.HROROCROIOHROROICIOOIRCHHOHOCR.equals(var2.HROROCROIOHROROICIOOIRCHHOHOCR);
         }
      }

      @Override
      public int hashCode() {
         return this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR.hashCode() ^ this.HROROCROIOHROROICIOOIRCHHOHOCR.hashCode();
      }

      @Override
      public String toString() {
         return this.OIRRCIIRROOCIHOCHCRCIHCHHHCRRR + ".converterTo(" + this.HROROCROIOHROROICIOOIRCHHOHOCR + ")";
      }
   }
}
