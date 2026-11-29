package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class ORHIICHHOORORCHROCCICIIICCRHHI {
   public static final byte HHOIRRICOCOIOOOOIOHCCHOIHHIIIC = 0;
   public static final byte OIIHIRHOHORHOCIHOCOCROCROOHICI = 1;
   public static final byte HOCORHCRCHOCRCIOOHRCHRHOCIHCCC = 2;
   public static final byte OROOCRCOOORRHRIROCRCIOCORIOCOC = 3;
   public static final byte IROIIHHRRIOHRICROHHOCOOHHHCOHR = 4;
   public static final byte IHRCOOOIIOOIICHIIHRORCIROCRIHO = 5;
   public static final byte HHRIROHCCHRHCCHCCCCCOHCIIIOOIH = 6;
   public static final byte IICRCIHROHIICRCHOICCCHIRRORHIO = 7;
   public static final byte CRROHCIOICHCRCCCHRHCHHRCRHHROO = 8;
   public static final byte OHCOIRIOOCHIICCHRHCOIHIRCOOOOC = 9;
   public static final byte CCRIIHOCRCHCHOHCHHCIHIOHIHRROH = 10;
   public static final byte OHOIOORCCRCOHIOCOCOICCRHCHRRRH = 10;
   public static final byte HCRHHIOHOORORCHOOOIIICIOHCIIIR = 11;
   public static final byte ROORIHRRIIORRHOIOCRIOICOCIIROR = 12;
   public static final byte RHOROOCHOHROCHIRHIOOIHCCCCIOIC = 13;
   public static final byte ORIHIHRCCIRIRCCRIHCCICHOHCOIIH = 14;
   public static final byte RCCRCHCHCOOHOOCIIIHIRRCRRRIHCR = 15;
   public static final byte OOICIIIROOCOOCHHCIRIRRCORRCORO = 16;
   public static final byte RCCOCIROHRROIRHHOIOHHOHCORHOCI = 17;
   public static final byte HCHRRRCOORHOIOROOOHCOCRIHHCHIO = 17;
   public static final byte CICOIICRIRROHCHIRCCOOHICCIHCCR = 18;
   public static final byte OCIRRHRIROCIICRIHRCIHCCICCIHOR = 19;
   public static final byte CHRRCRRROORIOORRHIROIRORCICCHC = 19;
   public static final byte ROHOROHHRORIIROHRHIHHHIRCIIRCC = 20;
   public static final byte OIIHIHCOOHOHIIORHHORIRRCIIRRRR = 21;
   public static final byte OHIHRRIIOCCROOIHCOROOCHOICCIHR = 22;
   public static final byte IRIHIHCHRRRCIHCCIORROCOIIHHOIR = 23;
   public static final byte IRIIORCCROCCHROHRCCCIIICICHIHC = 24;
   public static final byte HRCORRRRRHHRIOHIOIHCHCCHIHRRII = 25;
   public static final byte CCRRROCOIHIIROIHRROOHRRHOORHII = 26;
   public static final byte OOICROIIHCRHRCHRRRICCRRHROHOIO = 27;
   public static final byte HORCOCCOIOHCCHRCOCHCOICOOHCOHR = 28;
   public static final byte HHOCRHROOCHIHHRHCCIOIHRORORHHC = 29;
   public static final byte IIOOICRORORCHIRICCHHROHCCCRHCH = 30;
   public static final byte IRHOOICHRCROIIOHOORRRHICROHIRO = 31;
   public static final byte CRHCCCCHOCCOHCIOHHORICRIROIIIH = 32;
   public static final byte CIRCRIRRRRRICIOOCCHOCRRCHCORCH = 32;
   public static final byte IHCHHHIIOICOCORIIIHIIHRCHCCCRH = 127;
   public static final char CIHROOIOHHOIOROORCCCHORICRRROO = '\u0000';
   public static final char COCIIOCHHRROCRIHRCIIOORIOCRCIR = '\u007f';
   private static final char OROORIOCHOIOIIOCIORHIHOIHOHICC = ' ';

   private ORHIICHHOORORCHROCCICIIICCRHHI() {
   }

   public static String toLowerCase(String var0) {
      int var1 = var0.length();

      for (int var2 = 0; var2 < var1; var2++) {
         if (isUpperCase(var0.charAt(var2))) {
            char[] var3;
            for (var3 = var0.toCharArray(); var2 < var1; var2++) {
               char var4 = var3[var2];
               if (isUpperCase(var4)) {
                  var3[var2] = (char)(var4 ^ ' ');
               }
            }

            return String.valueOf(var3);
         }
      }

      return var0;
   }

   public static String toLowerCase(CharSequence var0) {
      if (var0 instanceof String) {
         return toLowerCase((String)var0);
      } else {
         char[] var1 = new char[var0.length()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = toLowerCase(var0.charAt(var2));
         }

         return String.valueOf(var1);
      }
   }

   public static char toLowerCase(char var0) {
      return isUpperCase(var0) ? (char)(var0 ^ ' ') : var0;
   }

   public static String toUpperCase(String var0) {
      int var1 = var0.length();

      for (int var2 = 0; var2 < var1; var2++) {
         if (isLowerCase(var0.charAt(var2))) {
            char[] var3;
            for (var3 = var0.toCharArray(); var2 < var1; var2++) {
               char var4 = var3[var2];
               if (isLowerCase(var4)) {
                  var3[var2] = (char)(var4 ^ ' ');
               }
            }

            return String.valueOf(var3);
         }
      }

      return var0;
   }

   public static String toUpperCase(CharSequence var0) {
      if (var0 instanceof String) {
         return toUpperCase((String)var0);
      } else {
         char[] var1 = new char[var0.length()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = toUpperCase(var0.charAt(var2));
         }

         return String.valueOf(var1);
      }
   }

   public static char toUpperCase(char var0) {
      return isLowerCase(var0) ? (char)(var0 ^ ' ') : var0;
   }

   public static boolean isLowerCase(char var0) {
      return var0 >= 'a' && var0 <= 'z';
   }

   public static boolean isUpperCase(char var0) {
      return var0 >= 'A' && var0 <= 'Z';
   }

   public static String truncate(CharSequence var0, int var1, String var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      int var3 = var1 - var2.length();
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var3 >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", var1, var2.length());
      if (var0.length() <= var1) {
         String var4 = var0.toString();
         if (var4.length() <= var1) {
            return var4;
         }

         var0 = var4;
      }

      return new StringBuilder(var1).append((CharSequence)var0, 0, var3).append(var2).toString();
   }

   public static boolean equalsIgnoreCase(CharSequence var0, CharSequence var1) {
      int var2 = var0.length();
      if (var0 == var1) {
         return true;
      } else if (var2 != var1.length()) {
         return false;
      } else {
         for (int var3 = 0; var3 < var2; var3++) {
            char var4 = var0.charAt(var3);
            char var5 = var1.charAt(var3);
            if (var4 != var5) {
               int var6 = getAlphaIndex(var4);
               if (var6 >= 26 || var6 != getAlphaIndex(var5)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private static int getAlphaIndex(char var0) {
      return (char)((var0 | 32) - 97);
   }
}
