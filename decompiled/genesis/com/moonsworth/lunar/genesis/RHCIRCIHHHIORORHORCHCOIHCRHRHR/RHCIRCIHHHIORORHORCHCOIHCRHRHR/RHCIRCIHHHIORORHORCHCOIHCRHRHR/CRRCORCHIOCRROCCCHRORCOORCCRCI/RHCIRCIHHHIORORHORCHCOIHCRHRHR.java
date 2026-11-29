package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@CanIgnoreReturnValue
abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private final ByteBuffer HHHRIRHICCROOCICOHHICICCIIRRRR = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

   protected abstract void update(byte var1);

   protected void update(byte[] var1) {
      this.update(var1, 0, var1.length);
   }

   protected void update(byte[] var1, int var2, int var3) {
      for (int var4 = var2; var4 < var2 + var3; var4++) {
         this.update(var1[var4]);
      }
   }

   protected void update(ByteBuffer var1) {
      if (var1.hasArray()) {
         this.update(var1.array(), var1.arrayOffset() + var1.position(), var1.remaining());
         ((Buffer)var1).position(var1.limit());
      } else {
         for (int var2 = var1.remaining(); var2 > 0; var2--) {
            this.update(var1.get());
         }
      }
   }

   private CIORRIHHOHCOOOHRIIRORCORIIOIRH RCHROROCCRHCHOIHORROCCRRCRHCOH(int var1) {
      try {
         this.update(this.HHHRIRHICCROOCICOHHICICCIIRRRR.array(), 0, var1);
      } finally {
         ((Buffer)this.HHHRIRHICCROOCICOHHICICCIIRRRR).clear();
      }

      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(byte var1) {
      this.update(var1);
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH CHCRRRHICORRHCHROCHIOHRROIRCRR(byte[] var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.update(var1);
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH IICORCHRCRCHRIRHCRRORIIRORCHCC(byte[] var1, int var2, int var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var2, var2 + var3, var1.length
      );
      this.update(var1, var2, var3);
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH OOIOHIROHHHOCIRHHIIIRROOOCHOCR(ByteBuffer var1) {
      this.update(var1);
      return this;
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH CIHOHRHCCIIHROIICOIICCHCHRHHOH(short var1) {
      this.HHHRIRHICCROOCICOHHICICCIIRRRR.putShort(var1);
      return this.RCHROROCCRHCHOIHORROCCRRCRHCOH(2);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH OICCHHHCIRCOOIRHCHCORRCHHOIIRR(int var1) {
      this.HHHRIRHICCROOCICOHHICICCIIRRRR.putInt(var1);
      return this.RCHROROCCRHCHOIHORROCCRRCRHCOH(4);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH HIRCICHHOOHHOCOIHHHRIOIORIOCCH(long var1) {
      this.HHHRIRHICCROOCICOHHICICCIIRRRR.putLong(var1);
      return this.RCHROROCCRHCHOIHORROCCRRCRHCOH(8);
   }

   @Override
   public CIORRIHHOHCOOOHRIIRORCORIIOIRH RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(char var1) {
      this.HHHRIRHICCROOCICOHHICICCIIRRRR.putChar(var1);
      return this.RCHROROCCRHCHOIHORROCCRRCRHCOH(2);
   }
}
