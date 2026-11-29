package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

public class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private static final RCIRIOHCCOHCHIHOHIORCIIRCCIIOH RCIOHRRCHRRIIOOIROOIOIRHCOHCCI = new RCIRIOHCCOHCHIHOHIORCIIRCCIIOH();
   private static final HRHRHOIHHCROROIOIRHOCRRIROCIRH RRORRIHCHCRRIHORROCRCIIIOORRHO = new HRHRHOIHHCROROIOIRHOCRRIROCIRH();
   private static final IIRRCOIICHHCIOHHOOIOHIHIHHCHCR ORHOOOHCORIIHCRHROCCHICIRIOOHC = new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR();

   private ORIRROORIIOOHHOHRIHCCRRHIORIOI() {
   }

   public static double parseDouble(CharSequence var0) {
      return parseDouble(var0, 0, var0.length());
   }

   public static double parseDouble(CharSequence var0, int var1, int var2) {
      long var3 = ORHOOOHCORIIHCRHROCCHICIRIOOHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2);
      return Double.longBitsToDouble(var3);
   }

   public static double parseDouble(byte[] var0) {
      return parseDouble(var0, 0, var0.length);
   }

   public static double parseDouble(byte[] var0, int var1, int var2) {
      long var3 = RCIOHRRCHRRIIOOIROOIOIRHCOHCCI.parseFloatingPointLiteral(var0, var1, var2);
      return Double.longBitsToDouble(var3);
   }

   public static double parseDouble(char[] var0) {
      return parseDouble(var0, 0, var0.length);
   }

   public static double parseDouble(char[] var0, int var1, int var2) {
      long var3 = RRORRIHCHCRRIHORROCRCIIIOORRHO.parseFloatingPointLiteral(var0, var1, var2);
      return Double.longBitsToDouble(var3);
   }
}
