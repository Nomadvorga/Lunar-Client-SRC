package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

public final class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   private static int OOIHRHRIIRCHRCHIROCRIHCIHHICHC = 1000000;
   private static int HCORHHRHOIRIICROIOOIHOOIHRRHCH = 1000000000;
   private static long RHHRROIOHCIROIRCHRCHHOHRCOICIR = 1000000000L;
   private static long HHRRHCOOHRHHIOHHOOORORIIIOOCRH = -2147483648L;
   private static long CHRHROHOCIRRRCIICRORCRIRCIROOH = 2147483647L;
   static final String HHCOICCRCHCCCHRCIHHCOCRIOOOCRH = String.valueOf(Integer.MIN_VALUE);
   static final String OHICIRCICIHOCHHHHCOOOCIRCOCHHR = String.valueOf(Long.MIN_VALUE);
   private static final int[] OCROHIRHHHOCCOHRHOHCROOIHCHHII = new int[1000];
   private static final String[] OOCICHOCCHOCHOCHHCOCCRRRCCCHIC;
   private static final String[] RICCHROCIRICHIROOOCHOCOOOIOIIC;

   public static int OROIHROHIRIOOOCCICOOOICHRCOCHI(int var0, char[] var1, int var2) {
      if (var0 < 0) {
         if (var0 == Integer.MIN_VALUE) {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, var2);
         }

         var1[var2++] = '-';
         var0 = -var0;
      }

      if (var0 < OOIHRHRIIRCHRCHIROCRIHCIHHICHC) {
         if (var0 < 1000) {
            if (var0 < 10) {
               var1[var2] = (char)(48 + var0);
               return var2 + 1;
            } else {
               return CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1, var2);
            }
         } else {
            int var14 = var0 / 1000;
            var0 -= var14 * 1000;
            var2 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var14, var1, var2);
            return RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var2);
         }
      } else if (var0 >= HCORHHRHOIRIICROIOOIHOOIHRRHCH) {
         var0 -= HCORHHRHOIRIICROIOOIHOOIHRRHCH;
         if (var0 >= HCORHHRHOIRIICROIOOIHOOIHRRHCH) {
            var0 -= HCORHHRHOIRIICROIOOIHOOIHRRHCH;
            var1[var2++] = '2';
         } else {
            var1[var2++] = '1';
         }

         return CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1, var2);
      } else {
         int var3 = var0 / 1000;
         int var4 = var0 - var3 * 1000;
         int var13 = var3 / 1000;
         int var5 = var3 - var13 * 1000;
         var2 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var13, var1, var2);
         var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var5, var1, var2);
         return RCOORCCHCORROOCRICIICHHOIOROOI(var4, var1, var2);
      }
   }

   public static int ORHIICHHOORORCHROCCICIIICCRHHI(int var0, byte[] var1, int var2) {
      if (var0 < 0) {
         if (var0 == Integer.MIN_VALUE) {
            return RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1, var2);
         }

         var1[var2++] = 45;
         var0 = -var0;
      }

      if (var0 < OOIHRHRIIRCHRCHIROCRIHCIHHICHC) {
         if (var0 < 1000) {
            if (var0 < 10) {
               var1[var2++] = (byte)(48 + var0);
            } else {
               var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var2);
            }
         } else {
            int var15 = var0 / 1000;
            var0 -= var15 * 1000;
            var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var15, var1, var2);
            var2 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var1, var2);
         }

         return var2;
      } else if (var0 >= HCORHHRHOIRIICROIOOIHOOIHRRHCH) {
         var0 -= HCORHHRHOIRIICROIOOIHOOIHRRHCH;
         if (var0 >= HCORHHRHOIRIICROIOOIHOOIHRRHCH) {
            var0 -= HCORHHRHOIRIICROIOOIHOOIHRRHCH;
            var1[var2++] = 50;
         } else {
            var1[var2++] = 49;
         }

         return CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1, var2);
      } else {
         int var3 = var0 / 1000;
         int var4 = var0 - var3 * 1000;
         int var14 = var3 / 1000;
         int var5 = var3 - var14 * 1000;
         var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var14, var1, var2);
         var2 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var5, var1, var2);
         return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var4, var1, var2);
      }
   }

   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var0, char[] var2, int var3) {
      if (var0 < 0L) {
         if (var0 > HHRRHCOOHRHHIOHHOOORORIIIOOCRH) {
            return OROIHROHIRIOOOCCICOOOICHRCOCHI((int)var0, var2, var3);
         }

         if (var0 == Long.MIN_VALUE) {
            return CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
         }

         var2[var3++] = '-';
         var0 = -var0;
      } else if (var0 <= CHRHROHOCIRRRCIICRORCRIRCIROOH) {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI((int)var0, var2, var3);
      }

      long var4 = var0 / RHHRROIOHCIROIRCHRCHHOHRCOICIR;
      var0 -= var4 * RHHRROIOHCIROIRCHRCHHOHRCOICIR;
      if (var4 < RHHRROIOHCIROIRCHRCHHOHRCOICIR) {
         var3 = ORHIICHHOORORCHROCCICIIICCRHHI((int)var4, var2, var3);
      } else {
         long var6 = var4 / RHHRROIOHCIROIRCHRCHHOHRCOICIR;
         var4 -= var6 * RHHRROIOHCIROIRCHRCHHOHRCOICIR;
         var3 = CCCRIROROCORHRRIIOCIOHRCROIOHH((int)var6, var2, var3);
         var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH((int)var4, var2, var3);
      }

      return CIHOHRHCCIIHROIICOIICCHCHRHHOH((int)var0, var2, var3);
   }

   public static int ORHIICHHOORORCHROCCICIIICCRHHI(long var0, byte[] var2, int var3) {
      if (var0 < 0L) {
         if (var0 > HHRRHCOOHRHHIOHHOOORORIIIOOCRH) {
            return ORHIICHHOORORCHROCCICIIICCRHHI((int)var0, var2, var3);
         }

         if (var0 == Long.MIN_VALUE) {
            return HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var2, var3);
         }

         var2[var3++] = 45;
         var0 = -var0;
      } else if (var0 <= CHRHROHOCIRRRCIICRORCRIRCIROOH) {
         return ORHIICHHOORORCHROCCICIIICCRHHI((int)var0, var2, var3);
      }

      long var4 = var0 / RHHRROIOHCIROIRCHRCHHOHRCOICIR;
      var0 -= var4 * RHHRROIOHCIROIRCHRCHHOHRCOICIR;
      if (var4 < RHHRROIOHCIROIRCHRCHHOHRCOICIR) {
         var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH((int)var4, var2, var3);
      } else {
         long var6 = var4 / RHHRROIOHCIROIRCHRCHHOHRCOICIR;
         var4 -= var6 * RHHRROIOHCIROIRCHRCHHOHRCOICIR;
         var3 = RCOORCCHCORROOCRICIICHHOIOROOI((int)var6, var2, var3);
         var3 = CCCRIROROCORHRRIIOCIOHRCROIOHH((int)var4, var2, var3);
      }

      return CCCRIROROCORHRRIIOCIOHRCROIOHH((int)var0, var2, var3);
   }

   public static String toString(int var0) {
      if (var0 < OOCICHOCCHOCHOCHHCOCCRRRCCCHIC.length) {
         if (var0 >= 0) {
            return OOCICHOCCHOCHOCHHCOCCRRRCCCHIC[var0];
         }

         int var1 = -var0 - 1;
         if (var1 < RICCHROCIRICHIROOOCHOCOOOIOIIC.length) {
            return RICCHROCIRICHIROOOCHOCOOOIOIIC[var1];
         }
      }

      return Integer.toString(var0);
   }

   public static String toString(long var0) {
      return var0 <= 2147483647L && var0 >= -2147483648L ? toString((int)var0) : Long.toString(var0);
   }

   public static String COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(double var0) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, false);
   }

   public static String OROIHROHIRIOOOCCICOOOICHRCOCHI(double var0, boolean var2) {
      return var2
         ? com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(
            var0
         )
         : Double.toString(var0);
   }

   public static String OOOCRHICIIHOIOOHRIHORRICHRHORO(float var0) {
      return RCOORCCHCORROOCRICIICHHOIOROOI(var0, false);
   }

   public static String RCOORCCHCORROOCRICIICHHOIOROOI(float var0, boolean var1) {
      return var1
         ? com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOOCRHICIIHOIOOHRIHORRICHRHORO(
            var0
         )
         : Float.toString(var0);
   }

   public static boolean ROOCIRHOHIOCIHIHHHORIIHOCIOROH(double var0) {
      return !Double.isFinite(var0);
   }

   public static boolean CROROCOICOOORCOOCROCCIOHICORHC(float var0) {
      return !Float.isFinite(var0);
   }

   private static int ORHIICHHOORORCHROCCICIIICCRHHI(int var0, char[] var1, int var2) {
      if (var0 < OOIHRHRIIRCHRCHIROCRIHCIHHICHC) {
         if (var0 < 1000) {
            return CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var1, var2);
         } else {
            int var15 = var0 / 1000;
            int var16 = var0 - var15 * 1000;
            return OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var15, var16);
         }
      } else {
         int var3 = var0 / 1000;
         int var4 = var0 - var3 * 1000;
         int var5 = var3 / 1000;
         var3 -= var5 * 1000;
         var2 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var5, var1, var2);
         int var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
         var1[var2++] = (char)(var6 >> 16);
         var1[var2++] = (char)(var6 >> 8 & 127);
         var1[var2++] = (char)(var6 & 127);
         var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var4];
         var1[var2++] = (char)(var6 >> 16);
         var1[var2++] = (char)(var6 >> 8 & 127);
         var1[var2++] = (char)(var6 & 127);
         return var2;
      }
   }

   private static int CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var0, char[] var1, int var2) {
      int var3 = var0 / 1000;
      int var4 = var0 - var3 * 1000;
      int var5 = var3 / 1000;
      int var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var5];
      var1[var2++] = (char)(var6 >> 16);
      var1[var2++] = (char)(var6 >> 8 & 127);
      var1[var2++] = (char)(var6 & 127);
      var3 -= var5 * 1000;
      var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
      var1[var2++] = (char)(var6 >> 16);
      var1[var2++] = (char)(var6 >> 8 & 127);
      var1[var2++] = (char)(var6 & 127);
      var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var4];
      var1[var2++] = (char)(var6 >> 16);
      var1[var2++] = (char)(var6 >> 8 & 127);
      var1[var2++] = (char)(var6 & 127);
      return var2;
   }

   private static int CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var0, byte[] var1, int var2) {
      if (var0 < OOIHRHRIIRCHRCHIROCRIHCIHHICHC) {
         if (var0 < 1000) {
            return RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var2);
         } else {
            int var15 = var0 / 1000;
            int var16 = var0 - var15 * 1000;
            return CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2, var15, var16);
         }
      } else {
         int var3 = var0 / 1000;
         int var4 = var0 - var3 * 1000;
         int var5 = var3 / 1000;
         var3 -= var5 * 1000;
         var2 = RCOORCCHCORROOCRICIICHHOIOROOI(var5, var1, var2);
         int var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
         var1[var2++] = (byte)(var6 >> 16);
         var1[var2++] = (byte)(var6 >> 8);
         var1[var2++] = (byte)var6;
         var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var4];
         var1[var2++] = (byte)(var6 >> 16);
         var1[var2++] = (byte)(var6 >> 8);
         var1[var2++] = (byte)var6;
         return var2;
      }
   }

   private static int CCCRIROROCORHRRIIOCIOHRCROIOHH(int var0, byte[] var1, int var2) {
      int var3 = var0 / 1000;
      int var4 = var0 - var3 * 1000;
      int var5 = var3 / 1000;
      var3 -= var5 * 1000;
      int var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var5];
      var1[var2++] = (byte)(var6 >> 16);
      var1[var2++] = (byte)(var6 >> 8);
      var1[var2++] = (byte)var6;
      var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
      var1[var2++] = (byte)(var6 >> 16);
      var1[var2++] = (byte)(var6 >> 8);
      var1[var2++] = (byte)var6;
      var6 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var4];
      var1[var2++] = (byte)(var6 >> 16);
      var1[var2++] = (byte)(var6 >> 8);
      var1[var2++] = (byte)var6;
      return var2;
   }

   private static int OROIHROHIRIOOOCCICOOOICHRCOCHI(char[] var0, int var1, int var2, int var3) {
      int var4 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var2];
      if (var2 > 9) {
         if (var2 > 99) {
            var0[var1++] = (char)(var4 >> 16);
         }

         var0[var1++] = (char)(var4 >> 8 & 127);
      }

      var0[var1++] = (char)(var4 & 127);
      var4 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
      var0[var1++] = (char)(var4 >> 16);
      var0[var1++] = (char)(var4 >> 8 & 127);
      var0[var1++] = (char)(var4 & 127);
      return var1;
   }

   private static int CIHOHRHCCIIHROIICOIICCHCHRHHOH(byte[] var0, int var1, int var2, int var3) {
      int var4 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var2];
      if (var2 > 9) {
         if (var2 > 99) {
            var0[var1++] = (byte)(var4 >> 16);
         }

         var0[var1++] = (byte)(var4 >> 8);
      }

      var0[var1++] = (byte)var4;
      var4 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var3];
      var0[var1++] = (byte)(var4 >> 16);
      var0[var1++] = (byte)(var4 >> 8);
      var0[var1++] = (byte)var4;
      return var1;
   }

   private static int CCCRIROROCORHRRIIOCIOHRCROIOHH(int var0, char[] var1, int var2) {
      int var3 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var0];
      if (var0 > 9) {
         if (var0 > 99) {
            var1[var2++] = (char)(var3 >> 16);
         }

         var1[var2++] = (char)(var3 >> 8 & 127);
      }

      var1[var2++] = (char)(var3 & 127);
      return var2;
   }

   private static int RCOORCCHCORROOCRICIICHHOIOROOI(int var0, byte[] var1, int var2) {
      int var3 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var0];
      if (var0 > 9) {
         if (var0 > 99) {
            var1[var2++] = (byte)(var3 >> 16);
         }

         var1[var2++] = (byte)(var3 >> 8);
      }

      var1[var2++] = (byte)var3;
      return var2;
   }

   private static int RCOORCCHCORROOCRICIICHHOIOROOI(int var0, char[] var1, int var2) {
      int var3 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var0];
      var1[var2++] = (char)(var3 >> 16);
      var1[var2++] = (char)(var3 >> 8 & 127);
      var1[var2++] = (char)(var3 & 127);
      return var2;
   }

   private static int RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var0, byte[] var1, int var2) {
      int var3 = OCROHIRHHHOCCOHRHOHCROOIHCHHII[var0];
      var1[var2++] = (byte)(var3 >> 16);
      var1[var2++] = (byte)(var3 >> 8);
      var1[var2++] = (byte)var3;
      return var2;
   }

   private static int CIHOHRHCCIIHROIICOIICCHCHRHHOH(char[] var0, int var1) {
      int var2 = OHICIRCICIHOCHHHHCOOOCIRCOCHHR.length();
      OHICIRCICIHOCHHHHCOOOCIRCOCHHR.getChars(0, var2, var0, var1);
      return var1 + var2;
   }

   private static int HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(byte[] var0, int var1) {
      int var2 = OHICIRCICIHOCHHHHCOOOCIRCOCHHR.length();

      for (int var3 = 0; var3 < var2; var3++) {
         var0[var1++] = (byte)OHICIRCICIHOCHHHHCOOOCIRCOCHHR.charAt(var3);
      }

      return var1;
   }

   private static int CCCRIROROCORHRRIIOCIOHRCROIOHH(char[] var0, int var1) {
      int var2 = HHCOICCRCHCCCHRCIHHCOCRIOOOCRH.length();
      HHCOICCRCHCCCHRCIHHCOCRIOOOCRH.getChars(0, var2, var0, var1);
      return var1 + var2;
   }

   private static int RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(byte[] var0, int var1) {
      int var2 = HHCOICCRCHCCCHRCIHHCOCRIOOOCRH.length();

      for (int var3 = 0; var3 < var2; var3++) {
         var0[var1++] = (byte)HHCOICCRCHCCCHRCIHHCOCRIOOOCRH.charAt(var3);
      }

      return var1;
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 10; var1++) {
         for (int var2 = 0; var2 < 10; var2++) {
            for (int var3 = 0; var3 < 10; var3++) {
               int var4 = var1 + 48 << 16 | var2 + 48 << 8 | var3 + 48;
               OCROHIRHHHOCCOHRHOHCROOIHCHHII[var0++] = var4;
            }
         }
      }

      OOCICHOCCHOCHOCHHCOCCRRRCCCHIC = new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
      RICCHROCIRICHIROOOCHOCOOOIOIIC = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
   }
}
