package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   static final int HHHCOIHCRCRRCIHOIICOHHCOCICHRH = 24;
   private static final int HHCRHRHOCCCOHRHOCROORRCROOCORO = 8;
   static final int RHIOHOOOOHICOIHORORHROICICICOR = -149;
   static final int CIOOIRHRROCCHORICCROOHCCICIRHI = 104;
   static final int IOHHHRHCCHOIHOOOICRIHRRIRICRCO = -44;
   static final int OCHORROHICRHOOCOHIRRHHRHCCCOIO = 39;
   static final int CCOHHIHICHRROORCCCHIOIROHHRIOC = 8;
   static final int CCRCRIHCCHCOOCCHHHCOHRIIRRHOHO = -45;
   static final int IHIOIIIHOOIOCCHOIRRORIHICHCIHI = 31;
   static final int OCICRCRROCOHRRIIIHRCHCRHIIIORR = 9;
   private static final int HHCHOOHHROIOHOOCIHHORHIORIOOCC = 8388608;
   private static final int CORIOOOHCHORHOHOOIOOOOHOIIOOCI = 255;
   private static final int HHOHRCICOHHHOCCIHOHROORRHCOCCO = 8388607;
   private static final long CCOICRRHRCCIOICOOIICICRHOHIHRI = 4294967295L;
   private static final int CCOIIIOCICHROOIIHHHHHCHOHOCHIH = 268435455;
   private static final int RCHICHCIOHOORIOHOOCRCRHICHIOOR = 0;
   private static final int RHCRHHHRRRICRRRIHCHCHIHCIROOCC = 1;
   private static final int OCIOHOCOROORCCHCICRRHHCOCHCHOI = 2;
   private static final int CCOHRHROIROIROHHCOOHHRCRIIRCCO = 3;
   private static final int HOHOCCOOIIRIRICIOOOCHRRCHHCRRI = 4;
   private static final int CCCOIOHHCIIROCCIIHCOHHHRHROOIH = 5;
   public final int RHCICIHIHHCIOOOCIRIOHHCCRRHICR = 15;
   private final byte[] RCIIIIIOIRIRRCOOHCCOHRCHRRORRC = new byte[15];
   private int index;

   private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   public static String OOOCRHICIIHOIOOHRIHORRICHRHORO(float var0) {
      return new OROIHROHIRIOOOCCICOOOICHRCOCHI().HIIRRCRRCIICRRIRICCOHRROHIOICO(var0);
   }

   private String HIIRRCRRCIICRRIRICCOHRROHIOICO(float var1) {
      switch (this.RCOICOIHROHHHRHRHHIHIHOHOCHIOH(var1)) {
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

   private int RCOICOIHROHHHRHRHHIHIHOHOCHIOH(float var1) {
      int var2 = Float.floatToRawIntBits(var1);
      int var3 = var2 & 8388607;
      int var4 = var2 >>> 23 & 0xFF;
      if (var4 < 255) {
         this.index = -1;
         if (var2 < 0) {
            this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(45);
         }

         if (var4 != 0) {
            int var5 = 150 - var4;
            int var6 = 8388608 | var3;
            if (0 < var5 & var5 < 24) {
               int var7 = var6 >> var5;
               if (var7 << var5 == var6) {
                  return this.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var7, 0);
               }
            }

            return this.HCCOOCCICRRRICHIIIRRCOROCORIHR(-var5, var6, 0);
         } else if (var3 != 0) {
            return var3 < 8 ? this.HCCOOCCICRRRICHIIIRRCOROCORIHR(-149, 10 * var3, -1) : this.HCCOOCCICRRRICHIIIRRCOROCORIHR(-149, var3, 0);
         } else {
            return var2 == 0 ? 1 : 2;
         }
      } else if (var3 != 0) {
         return 5;
      } else {
         return var2 > 0 ? 3 : 4;
      }
   }

   private int HCCOOCCICRRRICHIIIRRCOROCORIHR(int var1, int var2, int var3) {
      int var4 = var2 & 1;
      long var5 = (long)(var2 << 2);
      long var7 = var5 + 2L;
      long var9;
      int var11;
      if (var2 != 8388608 | var1 == -149) {
         var9 = var5 - 2L;
         var11 = ORHIICHHOORORCHROCCICIIICCRHHI.HHOOCICCRHORHCCHHRHOCIOIHCOOHC(var1);
      } else {
         var9 = var5 - 1L;
         var11 = ORHIICHHOORORCHROCCICIIICCRHHI.IOIRRRRHHROCRCCROIIRCCCOROOCIO(var1);
      }

      int var12 = var1 + ORHIICHHOORORCHROCCICIIICCRHHI.ROHCOCHCICOIRIHCRHROROCCOICHRC(-var11) + 33;
      long var13 = ORHIICHHOORORCHROCCICIIICCRHHI.CIIHHCCHRROICRROORORCHRCOCCORC(var11) + 1L;
      int var15 = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var13, var5 << var12);
      int var16 = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var13, var9 << var12);
      int var17 = IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var13, var7 << var12);
      int var18 = var15 >> 2;
      if (var18 >= 100) {
         int var19 = 10 * (int)((long)var18 * 1717986919L >>> 34);
         int var20 = var19 + 10;
         boolean var21 = var16 + var4 <= var19 << 2;
         boolean var22 = (var20 << 2) + var4 <= var17;
         if (var21 != var22) {
            return this.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var21 ? var19 : var20, var11);
         }
      }

      int var23 = var18 + 1;
      boolean var24 = var16 + var4 <= var18 << 2;
      boolean var25 = (var23 << 2) + var4 <= var17;
      if (var24 != var25) {
         return this.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var24 ? var18 : var23, var11 + var3);
      } else {
         int var26 = var15 - (var18 + var23 << 1);
         return this.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var26 >= 0 && (var26 != 0 || (var18 & 1) != 0) ? var23 : var18, var11 + var3);
      }
   }

   private static int IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(long var0, long var2) {
      long var4 = ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0, var2);
      long var6 = var4 >>> 31;
      return (int)(var6 | (var4 & 4294967295L) + 4294967295L >>> 32);
   }

   private int IORCHCCOCCCRIIIRCCIOIHRCCIROIC(int var1, int var2) {
      int var3 = ORHIICHHOORORCHROCCICIIICCRHHI.HHOOCICCRHORHCCHHRHOCIOIHCOOHC(32 - Integer.numberOfLeadingZeros(var1));
      if ((long)var1 >= ORHIICHHOORORCHROCCICIIICCRHHI.HHRHRIIHOHHCIRORHRCHICIICCIHOH(var3)) {
         var3++;
      }

      var1 = (int)((long)var1 * ORHIICHHOORORCHROCCICIIICCRHHI.HHRHRIIHOHHCIRORHRCHICIICCIHOH(9 - var3));
      var2 += var3;
      int var4 = (int)((long)var1 * 1441151881L >>> 57);
      int var5 = var1 - 100000000 * var4;
      if (0 < var2 && var2 <= 7) {
         return this.OHRHORRHHRICOCIHCHORICOCRHRCCO(var4, var5, var2);
      } else {
         return -3 < var2 && var2 <= 0 ? this.IIORCRCOIOOCCOHHOOIHOOOROOCHRH(var4, var5, var2) : this.ROHCICOOOIRIROCCCORIROIOOORRCH(var4, var5, var2);
      }
   }

   private int OHRHORRHHRICOCIHCHORICOCRHRCCO(int var1, int var2, int var3) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      int var4 = this.HIRHCOHRCCRCCRROIHRIIOIOHIHICR(var2);

      int var6;
      for (var6 = 1; var6 < var3; var6++) {
         int var5 = 10 * var4;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var5 >>> 28);
         var4 = var5 & 268435455;
      }

      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);

      while (var6 <= 8) {
         int var7 = 10 * var4;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var7 >>> 28);
         var4 = var7 & 268435455;
         var6++;
      }

      this.CIOIIIRRCHHHIICOIHCRRRHCHCIIRH();
      return 0;
   }

   private int IIORCRCOIOOCCOHHOOIHOOOROOCHRH(int var1, int var2, int var3) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(0);
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);

      while (var3 < 0) {
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(0);
         var3++;
      }

      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      this.OOHCORIRHHHHCOCCOHROCCCOOOCOHC(var2);
      this.CIOIIIRRCHHHIICOIHCRRRHCHCIIRH();
      return 0;
   }

   private int ROHCICOOOIRIROCCCORIROIOOORRCH(int var1, int var2, int var3) {
      this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1);
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(46);
      this.OOHCORIRHHHHCOCCOHROCCCOOOCOHC(var2);
      this.CIOIIIRRCHHHIICOIHCRRRHCHCIIRH();
      this.IRCOHOROOOCCORCROCOOCHIHOIHRHI(var3 - 1);
      return 0;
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
      while (this.RCIIIIIOIRIRRCOOHCCOHRCHRRORRC[this.index] == 48) {
         this.index--;
      }

      if (this.RCIIIIIOIRIRRCOOHCCOHRCHRRORRC[this.index] == 46) {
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
         int var2 = var1 * 103 >>> 10;
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var2);
         this.CCHHHCORIOCICHCHRORCHOCOIRROHI(var1 - 10 * var2);
      }
   }

   private void ICRICIICOOIRCRCRCHIRRHIHROOHIR(int var1) {
      this.RCIIIIIOIRIRRCOOHCCOHRCHRRORRC[++this.index] = (byte)var1;
   }

   private void CCHHHCORIOCICHCHRORCHOCOIRROHI(int var1) {
      this.RCIIIIIOIRIRRCOOHCCOHRCHRRORRC[++this.index] = (byte)(48 + var1);
   }

   private String IHRCORHHHIRHHCROCOCHHCHRIRCHHC() {
      return new String(this.RCIIIIIOIRIRRCOOHCCOHRCHRRORRC, 0, 0, this.index + 1);
   }
}
