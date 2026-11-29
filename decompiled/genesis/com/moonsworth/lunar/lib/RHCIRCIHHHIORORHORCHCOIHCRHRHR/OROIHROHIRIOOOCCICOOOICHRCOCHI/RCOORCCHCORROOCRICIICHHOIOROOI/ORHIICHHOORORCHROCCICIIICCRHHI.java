package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.util.Arrays;

public final class ORHIICHHOORORCHROCCICIIICCRHHI {
   protected static final char[] RIOCHIRRCHIHOICOCRCIOIIOIRRIOH = "0123456789ABCDEF".toCharArray();
   protected static final char[] HOOOCHICCOHOOICHCROHCORCOIOCRO = "0123456789abcdef".toCharArray();
   protected static final byte[] CHHCHRIIOROIHOHICRIIIOROIRRHOO;
   protected static final byte[] ORICHRCRHOOORICIOHOCCRIRCIIRHC;
   protected static final int[] HROIHRROHRIHRHOCRHCOCHHROOHOHI;
   protected static final int[] CIIOROIOORHHHICHHHICHIRHCRHOCC;
   protected static final int[] CCCIRIRIIORIHCCRIHCRCRIHRHRIHR;
   protected static final int[] CIHHCOIIHOHRHHHHCRCRRIRORHORIR;
   protected static final int[] HHHOHOICOOIOCHCROROHOHICHCOCRI;
   protected static final int[] RRIROIOHROOICOOCRICIIHOIIHCOOR;
   protected static final int[] HHHCHIIHIIHCOIORCCCOCCIIICOOCH;
   protected static final int[] OCIRHRRRHHIHRIIRRRORHHCCCOCHOC;

   public static int[] OORCORCCIOICORCRIHRRIHICCRHICH() {
      return HROIHRROHRIHRHOCRHCOCHHROOHOHI;
   }

   public static int[] OCIHIHHOOOHOHOCRIHCCRRHHOIRIRI() {
      return CIIOROIOORHHHICHHHICHIRHCRHOCC;
   }

   public static int[] IHCCOICOOHHRCCHIRROHRIHCCHIIRO() {
      return CCCIRIRIIORIHCCRIHCRCRIHRHRIHR;
   }

   public static int[] CRHHCICIOOHICHRCIHOROOHCHHOOIR() {
      return CIHHCOIIHOHRHHHHCRCRRIRORHORIR;
   }

   public static int[] RCICRCRIHOHHOOIRHIHCOROCHIRHHI() {
      return HHHOHOICOOIOCHCROROHOHICHCOCRI;
   }

   public static int[] HRCCHCCOROCHCOOOIIRORHHRHIIRHR() {
      return RRIROIOHROOICOOCRICIIHOIIHCOOR;
   }

   public static int[] IIIHCCROICCIIRHCCCRRIHOOOROHRI() {
      return HHHCHIIHIIHCOIORCCCOCCIIICOOCH;
   }

   public static int[] RIHCCHOHICOCICCIORRRHRHHHCCCCI(int var0) {
      return var0 == 34
         ? HHHCHIIHIIHCOIORCCCOCCIIICOOCH
         : ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCRCRHRCOHCICCOOICOHHCICHRIRIR.CIIIHHIIOROIOCOHIRIOHCOOOIRIIR(var0);
   }

   public static int CIRIOOCHCORCOCRIORROCIICICRCRC(int var0) {
      return OCIRHRRRHHIHRIIRRRORHHCCCOCHOC[var0 & 0xFF];
   }

   public static char RIROHIIIHIORRCORRIRHCIIOIOCIIO(int var0) {
      return RIOCHIRRCHIHOICOCRCIOIIOIRRIOH[var0];
   }

   public static void ORHIICHHOORORCHROCCICIIICCRHHI(StringBuilder var0, String var1) {
      int[] var2 = HHHCHIIHIIHCOIORCCCOCCIIICOOCH;
      int var3 = var2.length;
      int var4 = 0;

      for (int var5 = var1.length(); var4 < var5; var4++) {
         char var6 = var1.charAt(var4);
         if (var6 < var3 && var2[var6] != 0) {
            var0.append('\\');
            int var7 = var2[var6];
            if (var7 < 0) {
               var0.append('u');
               var0.append('0');
               var0.append('0');
               var0.append(RIOCHIRRCHIHOICOCRCIOIIOIRRIOH[var6 >> 4]);
               var0.append(RIOCHIRRCHIHOICOCRCIOIIOIRRIOH[var6 & 15]);
            } else {
               var0.append((char)var7);
            }
         } else {
            var0.append(var6);
         }
      }
   }

   @Deprecated
   public static char[] HIIORORHIHIOCOORCCRHHIIIRCHHRO() {
      return IRRCHIHIHHICOCHHRRIHHIIHCCRRRH(true);
   }

   public static char[] IRRCHIHIHHICOCHHRRIHHIIHCCRRRH(boolean var0) {
      return var0 ? (char[])RIOCHIRRCHIHOICOCRCIOIIOIRRIOH.clone() : (char[])HOOOCHICCOHOOICHCROHCORCOIOCRO.clone();
   }

   @Deprecated
   public static byte[] OROCRRHHRCIROHCHRRROOHHOOHCHIC() {
      return CROIOCROORICCRHCIOCIICIRCRHIOI(true);
   }

   public static byte[] CROIOCROORICCRHCIOCIICIRCRHIOI(boolean var0) {
      return var0 ? (byte[])CHHCHRIIOROIHOHICRIIIOROIRRHOO.clone() : (byte[])ORICHRCRHOOORICIOHOCCRIRCIIRHC.clone();
   }

   static {
      int var0 = RIOCHIRRCHIHOICOCRCIOIIOIRRIOH.length;
      CHHCHRIIOROIHOHICRIIIOROIRRHOO = new byte[var0];
      ORICHRCRHOOORICIOHOCCRIRCIIRHC = new byte[var0];

      for (int var1 = 0; var1 < var0; var1++) {
         CHHCHRIIOROIHOHICRIIIOROIRRHOO[var1] = (byte)RIOCHIRRCHIHOICOCRCIOIIOIRRIOH[var1];
         ORICHRCRHOOORICIOHOCCRIRCIIRHC[var1] = (byte)HOOOCHICCOHOOICHCROHCORCOIOCRO[var1];
      }

      int[] var3 = new int[256];

      for (int var12 = 0; var12 < 32; var12++) {
         var3[var12] = -1;
      }

      var3[34] = 1;
      var3[92] = 1;
      HROIHRROHRIHRHOCRHCOCHHROOHOHI = var3;
      int[] var4 = new int[HROIHRROHRIHRHOCRHCOCHHROOHOHI.length];
      System.arraycopy(HROIHRROHRIHRHOCRHCOCHHROOHOHI, 0, var4, 0, var4.length);

      for (int var13 = 128; var13 < 256; var13++) {
         byte var2;
         if ((var13 & 224) == 192) {
            var2 = 2;
         } else if ((var13 & 240) == 224) {
            var2 = 3;
         } else if ((var13 & 248) == 240) {
            var2 = 4;
         } else {
            var2 = -1;
         }

         var4[var13] = var2;
      }

      CIIOROIOORHHHICHHHICHIRHCRHOCC = var4;
      int[] var5 = new int[256];
      Arrays.fill(var5, -1);

      for (int var14 = 33; var14 < 256; var14++) {
         if (Character.isJavaIdentifierPart((char)var14)) {
            var5[var14] = 0;
         }
      }

      var5[64] = 0;
      var5[35] = 0;
      var5[42] = 0;
      var5[45] = 0;
      var5[43] = 0;
      CCCIRIRIIORIHCCRIHCRCRIHRHRIHR = var5;
      int[] var6 = new int[256];
      System.arraycopy(CCCIRIRIIORIHCCRIHCRCRIHRHRIHR, 0, var6, 0, var6.length);
      Arrays.fill(var6, 128, 128, 0);
      CIHHCOIIHOHRHHHHCRCRRIRORHORIR = var6;
      int[] var7 = new int[256];
      System.arraycopy(CIIOROIOORHHHICHHHICHIRHCRHOCC, 128, var7, 128, 128);
      Arrays.fill(var7, 0, 32, -1);
      var7[9] = 0;
      var7[10] = 10;
      var7[13] = 13;
      var7[42] = 42;
      HHHOHOICOOIOCHCROROHOHICHCOCRI = var7;
      int[] var8 = new int[256];
      System.arraycopy(CIIOROIOORHHHICHHHICHIRHCRHOCC, 128, var8, 128, 128);
      Arrays.fill(var8, 0, 32, -1);
      var8[32] = 1;
      var8[9] = 1;
      var8[10] = 10;
      var8[13] = 13;
      var8[47] = 47;
      var8[35] = 35;
      RRIROIOHROOICOOCRICIIHOIIHCOOR = var8;
      int[] var9 = new int[128];

      for (int var15 = 0; var15 < 32; var15++) {
         var9[var15] = -1;
      }

      var9[34] = 34;
      var9[92] = 92;
      var9[8] = 98;
      var9[9] = 116;
      var9[12] = 102;
      var9[10] = 110;
      var9[13] = 114;
      HHHCHIIHIIHCOIORCCCOCCIIICOOCH = var9;
      OCIRHRRRHHIHRIIRRRORHHCCCOCHOC = new int[256];
      Arrays.fill(OCIRHRRRHHIHRIIRRRORHHCCCOCHOC, -1);
      var0 = 0;

      while (var0 < 10) {
         OCIRHRRRHHIHRIIRRRORHHCCCOCHOC[48 + var0] = var0++;
      }

      for (int var11 = 0; var11 < 6; var11++) {
         OCIRHRRRHHIHRIIRRRORHHCCCOCHOC[97 + var11] = 10 + var11;
         OCIRHRRRHHIHRIIRRRORHHCCCOCHOC[65 + var11] = 10 + var11;
      }
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      public static final ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCRCRHRCOHCICCOOICOHHCICHRIRIR = new ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
      private int[][] HCICCHOOIIROHHIIOCOCIRROCHOCCH = new int[128][];

      public int[] CIIIHHIIOROIOCOHIRIOHCOOOIRIIR(int var1) {
         int[] var2 = this.HCICCHOOIIROHHIIOCOCIRROCHOCCH[var1];
         if (var2 == null) {
            var2 = Arrays.copyOf(ORHIICHHOORORCHROCCICIIICCRHHI.HHHCHIIHIIHCOIORCCCOCCIIICOOCH, 128);
            if (var2[var1] == 0) {
               var2[var1] = -1;
            }

            this.HCICCHOOIIROHHIIOCOCIRROCHOCCH[var1] = var2;
         }

         return var2;
      }
   }
}
