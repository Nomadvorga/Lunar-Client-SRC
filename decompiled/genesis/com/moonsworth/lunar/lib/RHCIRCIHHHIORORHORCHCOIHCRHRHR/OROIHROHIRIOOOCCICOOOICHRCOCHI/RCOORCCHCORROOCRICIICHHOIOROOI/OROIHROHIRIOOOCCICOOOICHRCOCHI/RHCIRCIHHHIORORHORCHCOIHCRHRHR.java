package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   static final int OHCHCOHHIOHHCOOIIHORRIOCRHRCCR = 53;
   private static final int CHIHORIROOIOCHOIHHIHOIICICRCHC = 11;
   static final int CRHHCCIIOCHHHCHRIHCRRROOOICHOO = -1074;
   static final int ROROHCOHHCRICOCRRRROCOOIIRCROC = 971;
   static final int CHOCRIIICIIICCCIOCCHOIHHIRRCHC = -323;
   static final int CCIHICRIROIRHIORRRROHHIHHHHIOO = 309;
   static final long OOIRCHROOCIOCRIIHHRCCOCHRCOIOH = 3L;
   static final int OHROOICHCRHOCHCCIHIRRRRIRCOCCR = -324;
   static final int IRIIOICOHIOORIORHOICRICIHIOICR = 292;
   static final int ICIIIHHRHOIOOIRCRCORRHOCICHRRO = 17;
   private static final long OROORIIOIICIOOIOHICOOHROCCCOHC = 4503599627370496L;
   private static final int HHOHHHRIRRIHRCHIORCOOIIRICHCCR = 2047;
   private static final long OCRICHICHIHHICHIHOCIOIOCCORCOH = 4503599627370495L;
   private static final long RHOOORCRICHCOROOIHOIOORHHCHRHO = Long.MAX_VALUE;
   private static final int OROOIHCRROOHCCIHHHRHICCORORCRI = 268435455;
   private static final int CCHIHCOCIOOOIOCRCHOHCCROIHHIRR = 0;
   private static final int HORIOCOORRRRCIOHOIRIRIHCOROCIO = 1;
   private static final int OICOOCIORCHIOCHRRCCRCRCOIIIORO = 2;
   private static final int CHIOORROCCCIIRHORIOORCROCCRCHH = 3;
   private static final int IOOOOIOIIOROORIORRHCIOORRCOCRR = 4;
   private static final int RCRIICOIROHHHORORHCHOICIOCORHI = 5;
   public final int RHRHCICCHRCCCCCOOCIICCCOOHCCOC = 24;
   private final byte[] HHOHOIOCCIIHCCROICROOHRCCCOHIH = new byte[24];
   private int index;

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   public static String COCCCOIRCHCRIOIHRCOCCCHIIIRRIC(double var0) {
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR().HCHOHHHIOCHHRCRCHIROIHIIHICRRH(var0);
   }

   private String HCHOHHHIOCHHRCRCHIROIHIIHICRRH(double var1) {
      switch (this.IOOOCRCIIHOICIOORHRRICRHROICRC(var1)) {
         case 0:
            return this.IHRCORHHHIRHHCROCOCHHCHRIRCHHC();
         case 1:
            return "0.0";
         case 2:
            return "-0.0";
         case 3:
            return "Infinity";
         case 4:
            return "-Infinity";
         default:
            return "NaN";
      }
   }

   private int IOOOCRCIIHOICIOORHRRICRHROICRC(double var1) {
      long var3 = Double.doubleToRawLongBits(var1);
      long var5 = var3 & 4503599627370495L;
      int var7 = (int)(var3 >>> 52) & 2047;
      if (var7 < 2047) {
         this.index = -1;
         if (var3 < 0L) {
            this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(45);
         }

         if (var7 != 0) {
            int var8 = 1075 - var7;
            long var9 = 4503599627370496L | var5;
            if (0 < var8 & var8 < 53) {
               long var11 = var9 >> var8;
               if (var11 << var8 == var9) {
                  return this.RCOORCCHCORROOCRICIICHHOIOROOI(var11, 0);
               }
            }

            return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(-var8, var9, 0);
         } else if (var5 != 0L) {
            return var5 < 3L ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(-1074, 10L * var5, -1) : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(-1074, var5, 0);
         } else {
            return var3 == 0L ? 1 : 2;
         }
      } else if (var5 != 0L) {
         return 5;
      } else {
         return var3 > 0L ? 3 : 4;
      }
   }

   private int RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, long var2, int var4) {
      int var5 = (int)var2 & 1;
      long var6 = var2 << 2;
      long var8 = var6 + 2L;
      long var10;
      int var12;
      if (var2 != 4503599627370496L | var1 == -1074) {
         var10 = var6 - 2L;
         var12 = ORHIICHHOORORCHROCCICIIICCRHHI.HHOOCICCRHORHCCHHRHOCIOIHCOOHC(var1);
      } else {
         var10 = var6 - 1L;
         var12 = ORHIICHHOORORCHROCCICIIICCRHHI.IOIRRRRHHROCRCCROIIRCCCOROOCIO(var1);
      }

      int var13 = var1 + ORHIICHHOORORCHROCCICIIICCRHHI.ROHCOCHCICOIRIHCRHROROCCOICHRC(-var12) + 2;
      long var14 = ORHIICHHOORORCHROCCICIIICCRHHI.CIIHHCCHRROICRROORORCHRCOCCORC(var12);
      long var16 = ORHIICHHOORORCHROCCICIIICCRHHI.CHHOHIHRCRIHRIRRCIHIIRCOOOCOOO(var12);
      long var18 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var14, var16, var6 << var13);
      long var20 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var14, var16, var10 << var13);
      long var22 = CCCRIROROCORHRRIIOCIOHRCROIOHH(var14, var16, var8 << var13);
      long var24 = var18 >> 2;
      if (var24 >= 100L) {
         long var26 = 10L * ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var24, 1844674407370955168L);
         long var28 = var26 + 10L;
         boolean var30 = var20 + (long)var5 <= var26 << 2;
         boolean var31 = (var28 << 2) + (long)var5 <= var22;
         if (var30 != var31) {
            return this.RCOORCCHCORROOCRICIICHHOIOROOI(var30 ? var26 : var28, var12);
         }
      }

      long var32 = var24 + 1L;
      boolean var33 = var20 + (long)var5 <= var24 << 2;
      boolean var29 = (var32 << 2) + (long)var5 <= var22;
      if (var33 != var29) {
         return this.RCOORCCHCORROOCRICIICHHOIOROOI(var33 ? var24 : var32, var12 + var4);
      } else {
         long var34 = var18 - (var24 + var32 << 1);
         return this.RCOORCCHCORROOCRICIICHHOIOROOI(var34 >= 0L && (var34 != 0L || (var24 & 1L) != 0L) ? var32 : var24, var12 + var4);
      }
   }

   private static long CCCRIROROCORHRRIIOCIOHRCROIOHH(long var0, long var2, long var4) {
      long var6 = ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2, var4);
      long var8 = var0 * var4;
      long var10 = ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0, var4);
      long var12 = (var8 >>> 1) + var6;
      long var14 = var10 + (var12 >>> 63);
      return var14 | (var12 & Long.MAX_VALUE) + Long.MAX_VALUE >>> 63;
   }

   private int RCOORCCHCORROOCRICIICHHOIOROOI(long var1, int var3) {
      int var4 = ORHIICHHOORORCHROCCICIIICCRHHI.HHOOCICCRHORHCCHHRHOCIOIHCOOHC(64 - Long.numberOfLeadingZeros(var1));
      if (var1 >= ORHIICHHOORORCHROCCICIIICCRHHI.HHRHRIIHOHHCIRORHRCHICIICCIHOH(var4)) {
         var4++;
      }

      var1 *= ORHIICHHOORORCHROCCICIIICCRHHI.HHRHRIIHOHHCIRORHRCHICIICCIHOH(17 - var4);
      var3 += var4;
      long var5 = ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1, 193428131138340668L) >>> 20;
      int var7 = (int)(var1 - 100000000L * var5);
      int var8 = (int)(var5 * 1441151881L >>> 57);
      int var9 = (int)(var5 - (long)(100000000 * var8));
      if (0 < var3 && var3 <= 7) {
         return this.OOCOCHORHCRCROHCICCHIIRCHCOIIR(var8, var9, var7, var3);
      } else {
         return -3 < var3 && var3 <= 0
            ? this.HIRRCRHRCICRRCHRRIHROICHCCIRRH(var8, var9, var7, var3)
            : this.HICIOHHOROCHOCRHOHCCHHOCCIHOHO(var8, var9, var7, var3);
      }
   }

   private int OOCOCHORHCRCROHCICCHIIRCHCOIIR(int var1, int var2, int var3, int var4) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      int var5 = this.HIRHCOHRCCRCCRROIHRIIOIOHIHICR(var2);

      int var7;
      for (var7 = 1; var7 < var4; var7++) {
         int var6 = 10 * var5;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var6 >>> 28);
         var5 = var6 & 268435455;
      }

      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);

      while (var7 <= 8) {
         int var8 = 10 * var5;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var8 >>> 28);
         var5 = var8 & 268435455;
         var7++;
      }

      this.CROOHIRIIRRRICIOHOHRRICHCICICH(var3);
      return 0;
   }

   private int HIRRCRHRCICRRCHRRIHROICHCCIRRH(int var1, int var2, int var3, int var4) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(0);
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);

      while (var4 < 0) {
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(0);
         var4++;
      }

      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      this.OOHCORIRHHHHCOCCOHROCCCOOOCOHC(var2);
      this.CROOHIRIIRRRICIOHOHRRICHCICICH(var3);
      return 0;
   }

   private int HICIOHHOROCHOCRHOHCCHHOCCIHOHO(int var1, int var2, int var3, int var4) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);
      this.OOHCORIRHHHHCOCCOHROCCCOOOCOHC(var2);
      this.CROOHIRIIRRRICIOHOHRRICHCICICH(var3);
      this.IRCOHOROOOCCORCROCOOCHIHOIHRHI(var4 - 1);
      return 0;
   }

   private void CROOHIRIIRRRICIOHOHRRICHCICICH(int var1) {
      if (var1 != 0) {
         this.OOHCORIRHHHHCOCCOHROCCCOOOCOHC(var1);
      }

      this.CIOIIIRRCHHHIICOIHCRRRHCHCIIRH();
   }

   private void OOHCORIRHHHHCOCCOHROCCCOOOCOHC(int var1) {
      int var2 = this.HIRHCOHRCCRCCRROIHRIIOIOHIHICR(var1);

      for (int var3 = 0; var3 < 8; var3++) {
         int var4 = 10 * var2;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var4 >>> 28);
         var2 = var4 & 268435455;
      }
   }

   private void CIOIIIRRCHHHIICOIHCRRRHCHCIIRH() {
      while (this.HHOHOIOCCIIHCCROICROOHRCCCOHIH[this.index] == 48) {
         this.index--;
      }

      if (this.HHOHOIOCCIIHCCROICROOHRCCCOHIH[this.index] == 46) {
         this.index++;
      }
   }

   private int HIRHCOHRCCRCCRROIHRIIOIOHIHICR(int var1) {
      return (int)(ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI((long)(var1 + 1) << 28, 193428131138340668L) >>> 20) - 1;
   }

   private void IRCOHOROOOCCORCROCOOCHIHOIHRHI(int var1) {
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(69);
      if (var1 < 0) {
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(45);
         var1 = -var1;
      }

      if (var1 < 10) {
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      } else {
         if (var1 >= 100) {
            int var2 = var1 * 1311 >>> 17;
            this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var2);
            var1 -= 100 * var2;
         }

         int var3 = var1 * 103 >>> 10;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var3);
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1 - 10 * var3);
      }
   }

   private void ICRICIICOOIRCRCRCHIRRHIHROOHIR(int var1) {
      this.HHOHOIOCCIIHCCROICROOHRCCCOHIH[++this.index] = (byte)var1;
   }

   private void CCHHHCORIOCICHCHRORCHOCOIRROHI(int var1) {
      this.HHOHOIOCCIIHCCROICROOHRCCCOHIH[++this.index] = (byte)(48 + var1);
   }

   private String IHRCORHHHIRHHCROCOCHHCHRIRCHHC() {
      return new String(this.HHOHOIOCCIIHCCROICROOHRCCCOHIH, 0, 0, this.index + 1);
   }
}
