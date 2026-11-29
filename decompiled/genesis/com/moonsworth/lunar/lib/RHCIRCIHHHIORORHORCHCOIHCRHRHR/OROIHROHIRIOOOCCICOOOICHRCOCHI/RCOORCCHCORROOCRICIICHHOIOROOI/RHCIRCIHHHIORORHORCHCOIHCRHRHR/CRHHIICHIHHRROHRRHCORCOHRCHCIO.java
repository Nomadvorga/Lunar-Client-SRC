package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

final class CRHHIICHIHHRROHRRHCORCOHRCHCIO extends ORHIICHHOORORCHROCCICIIICCRHHI {
   public CRHHIICHIHHRROHRRHCORCOHRCHCIO() {
   }

   @Override
   long nan() {
      return (long)Float.floatToRawIntBits(Float.NaN);
   }

   @Override
   long negativeInfinity() {
      return (long)Float.floatToRawIntBits(Float.NEGATIVE_INFINITY);
   }

   @Override
   long positiveInfinity() {
      return (long)Float.floatToRawIntBits(Float.POSITIVE_INFINITY);
   }

   @Override
   long valueOfFloatLiteral(char[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9) {
      float var10 = OCHHHRRCORHOOIICIROCOCIORICCOH.decFloatLiteralToFloat(var4, var5, var7, var8, var9);
      return Float.isNaN(var10) ? (long)Float.floatToRawIntBits(Float.parseFloat(new String(var1, var2, var3 - var2))) : (long)Float.floatToRawIntBits(var10);
   }

   @Override
   long valueOfHexLiteral(char[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9) {
      float var10 = OCHHHRRCORHOOIICIROCOCIORICCOH.hexFloatLiteralToFloat(var4, var5, var7, var8, var9);
      return (long)Float.floatToRawIntBits(Float.isNaN(var10) ? Float.parseFloat(new String(var1, var2, var3 - var2)) : var10);
   }
}
