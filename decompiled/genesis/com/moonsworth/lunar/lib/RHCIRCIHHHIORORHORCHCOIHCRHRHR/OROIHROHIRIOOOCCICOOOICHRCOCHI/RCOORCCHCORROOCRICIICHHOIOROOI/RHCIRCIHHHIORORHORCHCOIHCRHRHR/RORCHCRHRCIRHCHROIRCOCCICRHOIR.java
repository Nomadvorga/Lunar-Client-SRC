package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.math.BigInteger;

class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   public static final double RCIIRCROHHCRHIICROCRRRHHHRRHOH = Math.cos(Math.PI / 4);
   public static final double IRHCCRRCOCOCOCORORRICHRRORCRRI = Math.sin(Math.PI / 4);
   private static final int CRCRHRICCHCCOCCRCRIOOIHIIRIRHI = 33220;
   private static final int HCHOHCCORHOIROCIHOIRCROICOHHIO = 67108864;
   private static final int HIHRIIRCRIRIRROIHIOOHHOOICRRIO = 20;
   private static final int ORIHOIIRIIIRORHIRRHHOCRHOHCRII = 20;
   private static final int CCHHRROCRHIHOHIOHIHHHOCIHCIRHR = 1920;
   private static volatile RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] IOCHCIIHOIRROROIOCRHHHICRCOOHH = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[20];
   private static volatile RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] IOCRROIOCRCRHIIOCOCICCRCHIRIII = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[20];

   static int bitsPerFftPoint(int var0) {
      if (var0 <= 9728) {
         return 19;
      } else if (var0 <= 18432) {
         return 18;
      } else if (var0 <= 69632) {
         return 17;
      } else if (var0 <= 262144) {
         return 16;
      } else if (var0 <= 983040) {
         return 15;
      } else if (var0 <= 3670016) {
         return 14;
      } else if (var0 <= 13631488) {
         return 13;
      } else if (var0 <= 25165824) {
         return 12;
      } else if (var0 <= 92274688) {
         return 11;
      } else if (var0 <= 335544320) {
         return 10;
      } else {
         return var0 <= 1207959552 ? 9 : 8;
      }
   }

   private static RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCIOIICOCROHOOHOIRRRIOIOHRCRCR(int var0) {
      if (var0 == 1) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(1);
         var11.real(0, 1.0);
         var11.imag(0, 0.0);
         return var11;
      } else {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
         var1.set(0, 1.0, 0.0);
         double var2 = RCIIRCROHHCRHIICROCRRRHHHRRHOH;
         double var4 = IRHCCRRCOCOCOCORORRICHRRORCRRI;
         var1.set(var0 / 2, var2, var4);
         double var6 = (Math.PI / 2) / (double)var0;

         for (int var8 = 1; var8 < var0 / 2; var8++) {
            double var9 = var6 * (double)var8;
            var2 = Math.cos(var9);
            var4 = Math.sin(var9);
            var1.set(var8, var2, var4);
            var1.set(var0 - var8, var4, var2);
         }

         return var1;
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1
   ) {
      int var2 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO;
      int var3 = 31 - Integer.numberOfLeadingZeros(var2);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      int var10;
      for (var10 = var3; var10 >= 2; var10 -= 2) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = var1[var10 - 2];
         int var12 = 1 << var10;

         for (int var13 = 0; var13 < var2; var13 += var12) {
            for (int var14 = 0; var14 < var12 / 4; var14++) {
               var8.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var11, var14);
               var8.CCCRIROROCORHRRIIOCIOHRCROIOHH(var9);
               int var15 = var13 + var14;
               int var16 = var13 + var14 + var12 / 4;
               int var17 = var13 + var14 + var12 / 2;
               int var18 = var13 + var14 + var12 * 3 / 4;
               var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var15, var0, var16, var4);
               var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var17);
               var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var18);
               var0.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var15, var0, var16, var5);
               var5.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var17);
               var5.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var18);
               var5.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var8);
               var0.ORHIICHHOORORCHROCCICIIICCRHHI(var15, var0, var16, var6);
               var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var17);
               var6.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var18);
               var6.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9);
               var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var15, var0, var16, var7);
               var7.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0, var17);
               var7.RCOORCCHCORROOCRICIICHHOIOROOI(var0, var18);
               var7.ORHIICHHOORORCHROCCICIIICCRHHI(var8);
               var4.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var15);
               var5.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var16);
               var6.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var17);
               var7.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var18);
            }
         }
      }

      if (var10 > 0) {
         for (byte var19 = 0; var19 < var2; var19 += 2) {
            var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var19, var4);
            var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var19 + 1, var5);
            var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var19, var5);
            var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var0, var19 + 1);
         }
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3,
      double var4
   ) {
      double var6 = (double)var3 * -0.5 * Math.sqrt(3.0);

      for (int var8 = 0; var8 < var0.RRHIROCRRHROCRORIIOHOOIROOOROO; var8++) {
         double var9 = var0.real(var8) + var1.real(var8) + var2.real(var8);
         double var11 = var0.imag(var8) + var1.imag(var8) + var2.imag(var8);
         double var13 = var6 * (var2.imag(var8) - var1.imag(var8));
         double var15 = var6 * (var1.real(var8) - var2.real(var8));
         double var17 = 0.5 * (var1.real(var8) + var2.real(var8));
         double var19 = 0.5 * (var1.imag(var8) + var2.imag(var8));
         double var21 = var0.real(var8) - var17 + var13;
         double var23 = var0.imag(var8) + var15 - var19;
         double var25 = var0.real(var8) - var17 - var13;
         double var27 = var0.imag(var8) - var15 - var19;
         var0.real(var8, var9 * var4);
         var0.imag(var8, var11 * var4);
         var1.real(var8, var21 * var4);
         var1.imag(var8, var23 * var4);
         var2.real(var8, var25 * var4);
         var2.imag(var8, var27 * var4);
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      int var3 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 3;
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, 0, var3);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var3, var3 * 2
      );
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var3 * 2, var0.RRHIROCRRHROCRORIIOHOOIROOOROO
      );
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var6, 1, 1.0);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      for (int var8 = 0; var8 < var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4; var8++) {
         var7.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var8);
         var5.CCCRIROROCORHRRIIOCIOHRCROIOHH(var8, var7);
         var6.CCCRIROROCORHRRIIOCIOHRCROIOHH(var8, var7);
         var6.CCCRIROROCORHRRIIOCIOHRCROIOHH(var8, var7);
      }

      for (int var9 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4; var9 < var3; var9++) {
         var7.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var9 - var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4);
         var5.RCOORCCHCORROOCRICIICHHOIOROOI(var9, var7);
         var6.RCOORCCHCORROOCRICIICHHOIOROOI(var9, var7);
         var6.RCOORCCHCORROOCRICIICHHOIOROOI(var9, var7);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var1);
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var1);
   }

   static BigInteger RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0, int var1, int var2) {
      assert var2 <= 25 : var2 + " does not fit into an int with slack";

      int var3 = (int)Math.min((long)var0.RRHIROCRRHROCRORIIOHOOIROOOROO, 2147483648L / (long)var2 + 1L);
      int var4 = (int)(8L * ((long)var3 * (long)var2 + 31L) / 32L);
      byte[] var5 = new byte[var4];
      int var6 = 1 << var2;
      int var7 = var6 - 1;
      int var8 = 32 - var2;
      long var9 = 0L;
      int var11 = var5.length * 8;
      int var12 = var11 - var2;
      int var13 = 0;
      int var14 = Math.min(Math.max(0, var12 >> 3), var5.length - 4);

      for (int var15 = 0; var15 <= 1; var15++) {
         for (int var16 = 0; var16 < var3; var16++) {
            long var17 = Math.round(var0.part(var16, var15)) + var9;
            var9 = var17 >> var2;
            int var19 = Math.min(Math.max(0, var12 >> 3), var5.length - 4);
            int var21 = var13 >>> (var14 - var19 << 3);
            int var20 = var8 - var12 + (var19 << 3);
            var13 = (int)((long)var21 | (var17 & (long)var7) << var20);
            CRRCORCHIOCRROCCCHRORCOORCCRCI.writeIntBE(var5, var19, var13);
            var14 = var19;
            var12 -= var2;
         }
      }

      return new BigInteger(var1, var5);
   }

   private static RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] OIOHROIRCOOICRHRCCICRICOOICHRR(int var0) {
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[var0 + 1];

      for (int var2 = var0; var2 >= 0; var2 -= 2) {
         if (var2 < 20) {
            if (IOCHCIIHOIRROROIOCRHHHICRCOOHH[var2] == null) {
               IOCHCIIHOIRROROIOCRHHHICRCOOHH[var2] = OCIOIICOCROHOOHOIRRRIOIOHRCRCR(1 << var2);
            }

            var1[var2] = IOCHCIIHOIRROROIOCRHHHICRCOOHH[var2];
         } else {
            var1[var2] = OCIOIICOCROHOOHOIRRRIOIOHRCRCR(1 << var2);
         }
      }

      return var1;
   }

   private static RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RCCHRHIIORRCROCIIHCCRHOCHRRIHI(int var0) {
      if (var0 < 20) {
         if (IOCRROIOCRCRHIIOCOCICCRCHIRIII[var0] == null) {
            IOCRROIOCRCRHIIOCOCICCRCHIRIII[var0] = OCIOIICOCROHOOHOIRRRIOIOHRCRCR(3 << var0);
         }

         return IOCRROIOCRCRHIIOCOCICCRCHIRIII[var0];
      } else {
         return OCIOIICOCROHOOHOIRRRIOIOHRCRCR(3 << var0);
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0, RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1
   ) {
      int var2 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO;
      int var3 = 31 - Integer.numberOfLeadingZeros(var2);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var11 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      int var12 = 1;
      if (var3 % 2 != 0) {
         for (byte var13 = 0; var13 < var2; var13 += 2) {
            var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var13 + 1, var6);
            var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var13, var4);
            var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var6);
            var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var0, var13 + 1);
         }

         var12++;
      }

      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var23 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      for (RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var14 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
         var12 <= var3;
         var12 += 2
      ) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var15 = var1[var12 - 1];
         int var16 = 1 << var12 + 1;

         for (int var17 = 0; var17 < var2; var17 += var16) {
            for (int var18 = 0; var18 < var16 / 4; var18++) {
               var23.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var15, var18);
               var23.CCCRIROROCORHRRIIOCIOHRCROIOHH(var14);
               int var19 = var17 + var18;
               int var20 = var17 + var18 + var16 / 4;
               int var21 = var17 + var18 + var16 / 2;
               int var22 = var17 + var18 + var16 * 3 / 4;
               var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var19, var4);
               var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var20, var23, var5);
               var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(var21, var14, var6);
               var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var22, var23, var7);
               var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var8);
               var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6);
               var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7);
               var4.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var9);
               var9.RCOORCCHCORROOCRICIICHHOIOROOI(var6);
               var9.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var7);
               var4.ORHIICHHOORORCHROCCICIIICCRHHI(var5, var10);
               var10.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6);
               var10.RCOORCCHCORROOCRICIICHHOIOROOI(var7);
               var4.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var5, var11);
               var11.RCOORCCHCORROOCRICIICHHOIOROOI(var6);
               var11.OROIHROHIRIOOOCCICOOOICHRCOCHI(var7);
               var8.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var19);
               var9.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var20);
               var10.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var21);
               var11.ORHIICHHOORORCHROCCICIIICCRHHI(var0, var22);
            }
         }
      }

      for (int var24 = 0; var24 < var2; var24++) {
         var0.timesTwoToThe(var24, -var3);
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var1,
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      int var3 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 3;
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, 0, var3);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var3, var3 * 2
      );
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var3 * 2, var0.RRHIROCRRHROCRORIIOHOOIROOOROO
      );
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var1);
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var1);
      OROIHROHIRIOOOCCICOOOICHRCOCHI(var6, var1);
      RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI();

      for (int var8 = 0; var8 < var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4; var8++) {
         var7.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var8);
         var5.ORHIICHHOORORCHROCCICIIICCRHHI(var8, var7);
         var6.ORHIICHHOORORCHROCCICIIICCRHHI(var8, var7);
         var6.ORHIICHHOORORCHROCCICIIICCRHHI(var8, var7);
      }

      for (int var9 = var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4; var9 < var3; var9++) {
         var7.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var9 - var0.RRHIROCRRHROCRORIIOHOOIROOOROO / 4);
         var5.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9, var7);
         var6.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9, var7);
         var6.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var9, var7);
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var6, -1, 0.3333333333333333);
   }

   static BigInteger multiply(BigInteger var0, BigInteger var1) {
      if (var1.signum() == 0 || var0.signum() == 0) {
         return BigInteger.ZERO;
      } else if (var1 == var0) {
         return square(var1);
      } else {
         int var2 = var0.bitLength();
         int var3 = var1.bitLength();
         if ((long)var2 + (long)var3 > 2147483648L) {
            throw new ArithmeticException("BigInteger would overflow supported range");
         } else {
            return var2 <= 1920 || var3 <= 1920 || var2 <= 33220 && var3 <= 33220 ? var0.multiply(var1) : multiplyFft(var0, var1);
         }
      }
   }

   static BigInteger multiplyFft(BigInteger var0, BigInteger var1) {
      int var2 = var0.signum() * var1.signum();
      byte[] var3 = (var0.signum() < 0 ? var0.negate() : var0).toByteArray();
      byte[] var4 = (var1.signum() < 0 ? var1.negate() : var1).toByteArray();
      int var5 = Math.max(var3.length, var4.length) * 8;
      int var6 = bitsPerFftPoint(var5);
      int var7 = (var5 + var6 - 1) / var6 + 1;
      int var8 = 32 - Integer.numberOfLeadingZeros(var7 - 1);
      int var9 = 1 << var8;
      int var10 = var9 * 3 / 4;
      if (var7 < var10 && var8 > 3) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var16 = OIOHROIRCOOICRHRCCICRICOOICHRR(var8 - 2);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var17 = RCCHRHIIORRCROCIIHCCRHOCHRRIHI(var8 - 2);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var18 = RCCHRHIIORRCROCIIHCCRHOCHRRIHI(var8 - 4);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var3, var10, var6);
         var14.OROIHROHIRIOOOCCICOOOICHRCOCHI(var17);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14, var16, var18);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var15 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var4, var10, var6);
         var15.OROIHROHIRIOOOCCICOOOICHRCOCHI(var17);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var15, var16, var18);
         var14.ORHIICHHOORORCHROCCICIIICCRHHI(var15);
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var14, var16, var18);
         var14.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var17);
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14, var2, var6);
      } else {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var11 = OIOHROIRCOOICRHRCCICRICOOICHRR(var8);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var3, var9, var6);
         var12.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11[var8]);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var11);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var13 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var4, var9, var6);
         var13.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11[var8]);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var13, var11);
         var12.ORHIICHHOORORCHROCCICIIICCRHHI(var13);
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var12, var11);
         var12.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11[var8]);
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var2, var6);
      }
   }

   static BigInteger square(BigInteger var0) {
      if (var0.signum() == 0) {
         return BigInteger.ZERO;
      } else {
         return var0.bitLength() < 33220 ? var0.multiply(var0) : squareFft(var0);
      }
   }

   static BigInteger squareFft(BigInteger var0) {
      byte[] var1 = var0.toByteArray();
      int var2 = var1.length * 8;
      int var3 = bitsPerFftPoint(var2);
      int var4 = (var2 + var3 - 1) / var3 + 1;
      int var5 = 32 - Integer.numberOfLeadingZeros(var4 - 1);
      int var6 = 1 << var5;
      int var7 = var6 * 3 / 4;
      if (var4 < var7) {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var12 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1, var7, var3);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var13 = OIOHROIRCOOICRHRCCICRICOOICHRR(var5 - 2);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var10 = RCCHRHIIORRCROCIIHCCRHOCHRRIHI(var5 - 2);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = RCCHRHIIORRCROCIIHCCRHOCHRRIHI(var5 - 4);
         var12.OROIHROHIRIOOOCCICOOOICHRCOCHI(var10);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var13, var11);
         var12.squarePointwise();
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var12, var13, var11);
         var12.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var10);
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, 1, var3);
      } else {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8 = IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1, var6, var3);
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var9 = OIOHROIRCOOICRHRCCICRICOOICHRR(var5);
         var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var9[var5]);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, var9);
         var8.squarePointwise();
         OROIHROHIRIOOOCCICOOOICHRCOCHI(var8, var9);
         var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var9[var5]);
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, 1, var3);
      }
   }

   static RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IHOIHCCHCHHOHRIIHHHIIRICOCICHO(byte[] var0, int var1, int var2) {
      assert var2 <= 25 : var2 + " does not fit into an int with slack";

      RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
      if (var0.length < 4) {
         byte[] var4 = new byte[4];
         System.arraycopy(var0, 0, var4, 4 - var0.length, var0.length);
         var0 = var4;
      }

      int var15 = 1 << var2;
      int var5 = var15 / 2;
      int var6 = var15 - 1;
      int var7 = 32 - var2;
      int var8 = var0.length * 8;
      int var9 = 0;
      int var10 = 0;

      for (int var11 = var8 - var2; var11 > -var2; var11 -= var2) {
         int var12 = Math.min(Math.max(0, var11 >> 3), var0.length - 4);
         int var13 = var7 - var11 + (var12 << 3);
         int var14 = CRRCORCHIOCRROCCCHRORCOORCCRCI.readIntBE(var0, var12) >>> var13 & var6;
         var14 += var9;
         var9 = var5 - var14 >>> 31;
         var14 -= var15 & -var9;
         var3.real(var10, (double)var14);
         var10++;
      }

      if (var9 > 0) {
         var3.real(var10, (double)var9);
      }

      return var3;
   }

   static final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      double real;
      double imag;

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         this.real = this.real + var1.real;
         this.imag = this.imag + var1.imag;
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         this.real = this.real + var1.real(var2);
         this.imag = this.imag + var1.imag(var2);
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
      ) {
         var2.real = this.real + var1.real;
         var2.imag = this.imag + var1.imag;
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         this.real = this.real - var1.imag;
         this.imag = this.imag + var1.real;
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         this.real = this.real - var1.imag(var2);
         this.imag = this.imag + var1.real(var2);
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
      ) {
         var2.real = this.real - var1.imag;
         var2.imag = this.imag + var1.real;
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         var1.real(var2, this.real);
         var1.imag(var2, this.imag);
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         double var2 = this.real;
         this.real = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var2, var1.real, -this.imag * var1.imag);
         this.imag = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var2, var1.imag, this.imag * var1.real);
      }

      void CIHOHRHCCIIHROIICOIICCHCHRHHOH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         double var2 = this.real;
         this.real = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var2, var1.real, this.imag * var1.imag);
         this.imag = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var2, var1.imag, this.imag * var1.real);
      }

      void CIHOHRHCCIIHROIICOIICCHCHRHHOH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         this.real = var1.real(var2);
         this.imag = var1.imag(var2);
      }

      void CCCRIROROCORHRRIIOCIOHRCROIOHH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         var1.real = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(this.real, this.real, -this.imag * this.imag);
         var1.imag = 2.0 * this.real * this.imag;
      }

      void RCOORCCHCORROOCRICIICHHOIOROOI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         this.real = this.real - var1.real;
         this.imag = this.imag - var1.imag;
      }

      void CCCRIROROCORHRRIIOCIOHRCROIOHH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         this.real = this.real - var1.real(var2);
         this.imag = this.imag - var1.imag(var2);
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
      ) {
         var2.real = this.real - var1.real;
         var2.imag = this.imag - var1.imag;
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2, int var3
      ) {
         var2.real(var3, this.real - var1.real);
         var2.imag(var3, this.imag - var1.imag);
      }

      void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
         this.real = this.real + var1.imag;
         this.imag = this.imag - var1.real;
      }

      void RCOORCCHCORROOCRICIICHHOIOROOI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
         this.real = this.real + var1.imag(var2);
         this.imag = this.imag - var1.real(var2);
      }

      void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
      ) {
         var2.real = this.real + var1.imag;
         var2.imag = this.imag - var1.real;
      }
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private static final int RICIROOCCICCCHRORRCORCRHIORCIR = 1;
      private static final int ORRHHCRCHCRHCOCRRHOORIRRCORORI = 1;
      private static final int OCHIRCROCHOIIIOOIHOOOIROIOHORC = 0;
      private final double[] ICHCRCCRIHCIHIICCCCIIOIOHCICOC;
      private final int RRHIROCRRHROCRORIIOHOOIROOOROO;
      private final int RORRICROIRHRIRRCOCIHCIRCHCHHHO;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1) {
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC = new double[var1 << 1];
         this.RRHIROCRRHROCRORIIOHOOIROOOROO = var1;
         this.RORRICROIRHRIRRCOCIHCIRCHCHHHO = 0;
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2, int var3) {
         this.RRHIROCRRHROCRORIIOHOOIROOOROO = var3 - var2;
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC = var1.ICHCRCCRIHCIHIICCCCIIOIOHCICOC;
         this.RORRICROIRHRIRRCOCIHCIRCHCHHHO = var2 << 1;
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)] += var2.real;
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)] += var2.imag;
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         int var1,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
         int var3,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         var4.real = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)] + var2.real(var3);
         var4.imag = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)] + var2.imag(var3);
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(
         int var1,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
         int var3,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         var4.real = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)] - var2.imag(var3);
         var4.imag = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)] + var2.real(var3);
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
         int var2 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO;
         int var3 = var1.RORRICROIRHRIRRCOCIHCIRCHCHHHO;
         double[] var4 = var1.ICHCRCCRIHCIHIICCCCIIOIOHCICOC;

         for (int var5 = 0; var5 < this.RRHIROCRRHROCRORIIOHOOIROOOROO; var5++) {
            double var6 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 0];
            double var8 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 1];
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var6, var4[var3 + 0], var8 * var4[var3 + 1]);
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 1] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var6, var4[var3 + 1], var8 * var4[var3 + 0]);
            var2 += 2;
            var3 += 2;
         }
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
         int var2 = var1.RORRICROIRHRIRRCOCIHCIRCHCHHHO;
         double[] var3 = var1.ICHCRCCRIHCIHIICCCCIIOIOHCICOC;
         int var4 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + this.RRHIROCRRHROCRORIIOHOOIROOOROO << 1;

         for (int var5 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO; var5 < var4; var5 += 2) {
            double var6 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 0];
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 0] = var6 * var3[var2 + 0];
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 1] = var6 * var3[var2 + 1];
            var2 += 2;
         }
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         var2.real = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)];
         var2.imag = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)];
      }

      double imag(int var1) {
         return this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[(var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + 1];
      }

      void imag(int var1, double var2) {
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[(var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + 1] = var2;
      }

      private int imagIdx(int var1) {
         return (var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + 1;
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         int var3 = this.realIdx(var1);
         int var4 = this.imagIdx(var1);
         double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3];
         double var7 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4];
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var5, var2.real, -var7 * var2.imag);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var5, var2.imag, var7 * var2.real);
      }

      void CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         int var3 = this.realIdx(var1);
         int var4 = this.imagIdx(var1);
         double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3];
         double var7 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4];
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var5, var2.imag, -var7 * var2.real);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var5, var2.real, -var7 * var2.imag);
      }

      void CCCRIROROCORHRRIIOCIOHRCROIOHH(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         int var3 = this.realIdx(var1);
         int var4 = this.imagIdx(var1);
         double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3];
         double var7 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4];
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var5, var2.real, var7 * var2.imag);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var5, var2.imag, var7 * var2.real);
      }

      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
      ) {
         double var4 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)];
         double var6 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)];
         var3.real = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var4, var2.real, var6 * var2.imag);
         var3.imag = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var4, var2.imag, var6 * var2.real);
      }

      void RCOORCCHCORROOCRICIICHHOIOROOI(int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
         int var3 = this.realIdx(var1);
         int var4 = this.imagIdx(var1);
         double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3];
         double var7 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4];
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var5, var2.imag, var7 * var2.real);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(-var5, var2.real, -var7 * var2.imag);
      }

      void OROIHROHIRIOOOCCICOOOICHRCOCHI(
         int var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2, RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3
      ) {
         double var4 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)];
         double var6 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)];
         var3.real = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var4, var2.real, -var6 * var2.imag);
         var3.imag = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var4, var2.imag, var6 * var2.real);
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
         int var2 = var1.RORRICROIRHRIRRCOCIHCIRCHCHHHO;
         double[] var3 = var1.ICHCRCCRIHCIHIICCCCIIOIOHCICOC;
         int var4 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + this.RRHIROCRRHROCRORIIOHOOIROOOROO << 1;

         for (int var5 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO; var5 < var4; var5 += 2) {
            double var6 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 0];
            double var8 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 1];
            double var10 = var3[var2 + 0];
            double var12 = var3[var2 + 1];
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 0] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var6, var10, -var8 * var12);
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var5 + 1] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var6, var12, var8 * var10);
            var2 += 2;
         }
      }

      double part(int var1, int var2) {
         return this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[(var1 << 1) + var2];
      }

      double real(int var1) {
         return this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[(var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO];
      }

      void real(int var1, double var2) {
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[(var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO] = var2;
      }

      private int realIdx(int var1) {
         return (var1 << 1) + this.RORRICROIRHRIRRCOCIHCIRCHCHHHO;
      }

      void set(int var1, double var2, double var4) {
         int var6 = this.realIdx(var1);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var6] = var2;
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var6 + 1] = var4;
      }

      void squarePointwise() {
         int var1 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO + this.RRHIROCRRHROCRORIIOHOOIROOOROO << 1;

         for (int var2 = this.RORRICROIRHRIRRCOCIHCIRCHCHHHO; var2 < var1; var2 += 2) {
            double var3 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 0];
            double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 1];
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 0] = CRRCORCHIOCRROCCCHRORCOORCCRCI.fma(var3, var3, -var5 * var5);
            this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var2 + 1] = 2.0 * var3 * var5;
         }
      }

      void ORHIICHHOORORCHROCCICIIICCRHHI(
         int var1,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
         int var3,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         var4.real = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)] - var2.real(var3);
         var4.imag = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)] - var2.imag(var3);
      }

      void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         int var1,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
         int var3,
         RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         var4.real = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.realIdx(var1)] + var2.imag(var3);
         var4.imag = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[this.imagIdx(var1)] - var2.real(var3);
      }

      void timesTwoToThe(int var1, int var2) {
         int var3 = this.realIdx(var1);
         int var4 = this.imagIdx(var1);
         double var5 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3];
         double var7 = this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4];
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var3] = Math.scalb(var5, var2);
         this.ICHCRCCRIHCIHIICCCCIIOIOHCICOC[var4] = Math.scalb(var7, var2);
      }
   }
}
