package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

class RCOORCCHCORROOCRICIICHHOIOROOI {
   private static final long ROCHOHHORCIROOOOOHICHOHIOOIIHI = 4294967295L;
   private final int HOIRCHHRCHOROOIHOCRICICORHRCHR;
   private final int[] ICHIIHCCIHCIHCOIHHCCRCRRHORCOI;
   private int firstNonZeroInt;

   public RCOORCCHCORROOCRICIICHHOIOROOI(long var1) {
      if (var1 > 0L && var1 < 2147483647L) {
         int var3 = (int)(var1 + 63L >>> 6) + 1;
         this.HOIRCHHRCHOROOIHOCRICICORHRCHR = var3 << 1;
         this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI = new int[this.HOIRCHHRCHOROOIHOCRICICORHRCHR];
         this.firstNonZeroInt = this.HOIRCHHRCHOROOIHOCRICICORHRCHR;
      } else {
         throw new IllegalArgumentException("numBits=" + var1);
      }
   }

   public void add(int var1) {
      if (var1 != 0) {
         long var2 = (long)var1 & 4294967295L;

         int var4;
         for (var4 = this.HOIRCHHRCHOROOIHOCRICICORHRCHR - 1; var2 != 0L; var4--) {
            long var5 = ((long)this.x(var4) & 4294967295L) + var2;
            this.x(var4, (int)var5);
            var2 = var5 >>> 32;
         }

         this.firstNonZeroInt = Math.min(this.firstNonZeroInt, var4 + 1);
      }
   }

   public void fma(int var1, int var2) {
      long var3 = (long)var1 & 4294967295L;
      long var5 = (long)var2;

      int var7;
      for (var7 = this.HOIRCHHRCHOROOIHOCRICICORHRCHR - 1; var7 >= this.firstNonZeroInt; var7--) {
         long var8 = var3 * ((long)this.x(var7) & 4294967295L) + var5;
         this.x(var7, (int)var8);
         var5 = var8 >>> 32;
      }

      if (var5 != 0L) {
         this.x(var7, (int)var5);
         this.firstNonZeroInt = var7;
      }
   }

   public BigInteger toBigInteger() {
      byte[] var1 = new byte[this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI.length << 2];
      IntBuffer var2 = ByteBuffer.wrap(var1).asIntBuffer();

      for (int var3 = 0; var3 < this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI.length; var3++) {
         var2.put(var3, this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI[var3]);
      }

      return new BigInteger(var1);
   }

   private void x(int var1, int var2) {
      this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI[var1] = var2;
   }

   private int x(int var1) {
      return this.ICHIIHCCIHCIHCOIHHCCRCRRHORCOI[var1];
   }
}
