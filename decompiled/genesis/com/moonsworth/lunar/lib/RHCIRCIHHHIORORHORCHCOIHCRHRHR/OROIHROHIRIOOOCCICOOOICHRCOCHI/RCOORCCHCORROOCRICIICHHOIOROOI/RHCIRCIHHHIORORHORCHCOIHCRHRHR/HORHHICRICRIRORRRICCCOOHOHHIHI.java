package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

public class HORHHICRICRIRORRRICCCOOHOHHIHI {
   private static final CIICOCHROOOORCCICIOIOHIOCCROHR IIROICCRCCHIHIRORICIIHORCCIHII = new CIICOCHROOOORCCICIOIOHIOCCROHR();
   private static final CRHHIICHIHHRROHRRHCORCOHRCHCIO OOHIOIIRHRCORRROOIRHCOCHCHRRRH = new CRHHIICHIHHRROHRRHCORCOHRCHCIO();
   private static final CRORHCOICCROICICCIOHROHOCIROOR RIOICIIHCHOIOCIRRIIRCOOHRRHHRO = new CRORHCOICCROICICCIOHROHOCIROOR();

   private HORHHICRICRIRORRRICCCOOHOHHIHI() {
   }

   public static float parseFloat(CharSequence var0) {
      return parseFloat(var0, 0, var0.length());
   }

   public static float parseFloat(CharSequence var0, int var1, int var2) {
      long var3 = RIOICIIHCHOIOCIRRIIRCOOHRRHHRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2);
      return Float.intBitsToFloat((int)var3);
   }

   public static float parseFloat(byte[] var0) {
      return parseFloat(var0, 0, var0.length);
   }

   public static float parseFloat(byte[] var0, int var1, int var2) {
      long var3 = IIROICCRCCHIHIRORICIIHORCCIHII.parseFloatingPointLiteral(var0, var1, var2);
      return Float.intBitsToFloat((int)var3);
   }

   public static float parseFloat(char[] var0) {
      return parseFloat(var0, 0, var0.length);
   }

   public static float parseFloat(char[] var0, int var1, int var2) {
      long var3 = OOHIOIIRHRCORRROOIRHCOCHCHRRRH.parseFloatingPointLiteral(var0, var1, var2);
      return Float.intBitsToFloat((int)var3);
   }
}
