package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

@CanIgnoreReturnValue
abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH HRHICORORIRHROOROOHHOCHRRIRRRI(boolean var1) {
      return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 ? 1 : 0));
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH IHRICOCOCCIRIRROROHOROOCRCCRCO(double var1) {
      return this.HIRCICHHOOHHOCOIHHHRIOIORIOCCH(Double.doubleToRawLongBits(var1));
   }

   @Override
   public final CIORRIHHOHCOOOHRIIRORCORIIOIRH RRCRRRIIORCCHCOHHCOCCORCCOIIIH(float var1) {
      return this.OICCHHHCIRCOOIRHCHCORRCHHOIIRR(Float.floatToRawIntBits(var1));
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH RCOORCCHCORROOCRICIICHHOIOROOI(CharSequence var1) {
      int var2 = 0;

      for (int var3 = var1.length(); var2 < var3; var2++) {
         this.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1.charAt(var2));
      }

      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(CharSequence var1, Charset var2) {
      return this.CHCRRRHICORRHCHROCHIOHRROIRCRR(var1.toString().getBytes(var2));
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH CHCRRRHICORRHCHROCHIOHRROIRCRR(byte[] var1) {
      return this.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1, 0, var1.length);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IICORCHRCRCHRIRHCRRORIIRORCHCC(byte[] var1, int var2, int var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var2, var2 + var3, var1.length
      );

      for (int var4 = 0; var4 < var3; var4++) {
         this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1[var2 + var4]);
      }

      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH OOIOHIROHHHOCIRHHIIIRROOOCHOCR(ByteBuffer var1) {
      if (var1.hasArray()) {
         this.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1.array(), var1.arrayOffset() + var1.position(), var1.remaining());
         ((Buffer)var1).position(var1.limit());
      } else {
         for (int var2 = var1.remaining(); var2 > 0; var2--) {
            this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1.get());
         }
      }

      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH CIHOHRHCCIIHROIICOIICCHCHRHHOH(short var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)var1);
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 >>> 8));
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH OICCHHHCIRCOOIRHCHCORRCHHOIIRR(int var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)var1);
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 >>> 8));
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 >>> 16));
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 >>> 24));
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH HIRCICHHOOHHOCOIHHHRIOIORIOCCH(long var1) {
      for (byte var3 = 0; var3 < 64; var3 += 8) {
         this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)((int)(var1 >>> var3)));
      }

      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(char var1) {
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)var1);
      this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR((byte)(var1 >>> '\b'));
      return this;
   }

   @Override
   public <T> CIORRIHHOHCOOOHRIIRORCORIIOIRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(T var1, IHCOHCICCORIIRCIRIORIICICHOIRC<? super T> var2) {
      var2.funnel(var1, this);
      return this;
   }
}
