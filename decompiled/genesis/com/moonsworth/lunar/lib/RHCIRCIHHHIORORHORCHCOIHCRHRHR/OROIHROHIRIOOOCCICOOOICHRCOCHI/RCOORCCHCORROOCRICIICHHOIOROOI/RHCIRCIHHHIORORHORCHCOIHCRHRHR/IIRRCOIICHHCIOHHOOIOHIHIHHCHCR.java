package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

final class IIRRCOIICHHCIOHHOOIOHIHIHHCHCR extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR() {
   }

   @Override
   long nan() {
      return Double.doubleToRawLongBits(Double.NaN);
   }

   @Override
   long negativeInfinity() {
      return Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY);
   }

   @Override
   long positiveInfinity() {
      return Double.doubleToRawLongBits(Double.POSITIVE_INFINITY);
   }

   @Override
   long valueOfFloatLiteral(CharSequence var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9) {
      double var10 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.tryDecFloatToDoubleTruncated(var4, var5, var7, var8, var9);
      return Double.doubleToRawLongBits(Double.isNaN(var10) ? Double.parseDouble(var1.subSequence(var2, var3).toString()) : var10);
   }

   @Override
   long valueOfHexLiteral(CharSequence var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9) {
      double var10 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.tryHexFloatToDoubleTruncated(var4, var5, (long)var7, var8, (long)var9);
      return Double.doubleToRawLongBits(Double.isNaN(var10) ? Double.parseDouble(var1.subSequence(var2, var3).toString()) : var10);
   }
}
