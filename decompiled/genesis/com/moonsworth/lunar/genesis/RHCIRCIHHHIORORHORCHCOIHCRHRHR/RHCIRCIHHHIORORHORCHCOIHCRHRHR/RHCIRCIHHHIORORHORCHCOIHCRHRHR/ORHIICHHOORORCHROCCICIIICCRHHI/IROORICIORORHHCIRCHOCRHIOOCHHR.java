package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
final class IROORICIORORHHCIRCHOCRHIOOCHHR extends RCIRIOHCCOHCHIHOHIORCIIRCCIIOH implements IHCOHCICCORIIRCIRIORIICICHOIRC, Serializable {
   private static final long ICRHOOORHRCHHRHRHCCOHORRHCOICO = 7249069246863182397L;

   @Override
   final long fn(long var1, long var3) {
      return var1 + var3;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR() {
   }

   @Override
   public void add(long var1) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var3 = this.OIRICOOOHRCIRCHIRIRHOCRCCORHCH;
      if (this.OIRICOOOHRCIRCHIRIRHOCRCCORHCH == null) {
         long var4 = this.base;
         if (this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.base, var4 + var1)) {
            return;
         }
      }

      boolean var11 = true;
      int[] var8;
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9;
      int var10;
      if ((var8 = CRCHRICHHIOHIHCIIRHCORCHRHIRCR.get()) != null && var3 != null && (var10 = var3.length) >= 1 && (var9 = var3[var10 - 1 & var8[0]]) != null) {
         long var6 = var9.value;
         if (var11 = var9.IHCOHCICCORIIRCIRIORIICICHOIRC(var9.value, var6 + var1)) {
            return;
         }
      }

      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var8, var11);
   }

   @Override
   public void increment() {
      this.add(1L);
   }

   public void decrement() {
      this.add(-1L);
   }

   @Override
   public long sum() {
      long var1 = this.base;
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var3 = this.OIRICOOOHRCIRCHIRIRHOCRCCORHCH;
      if (var3 != null) {
         for (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var3) {
            if (var6 != null) {
               var1 += var6.value;
            }
         }
      }

      return var1;
   }

   public void reset() {
      this.CCIORHHIIICOIHCICHROIRCIRICCHC(0L);
   }

   public long sumThenReset() {
      long var1 = this.base;
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var3 = this.OIRICOOOHRCIRCHIRIRHOCRCCORHCH;
      this.base = 0L;
      if (var3 != null) {
         for (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var3) {
            if (var6 != null) {
               var1 += var6.value;
               var6.value = 0L;
            }
         }
      }

      return var1;
   }

   @Override
   public String toString() {
      return Long.toString(this.sum());
   }

   @Override
   public long longValue() {
      return this.sum();
   }

   @Override
   public int intValue() {
      return (int)this.sum();
   }

   @Override
   public float floatValue() {
      return (float)this.sum();
   }

   @Override
   public double doubleValue() {
      return (double)this.sum();
   }

   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeLong(this.sum());
   }

   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      this.busy = 0;
      this.OIRICOOOHRCIRCHIRIRHOCRCCORHCH = null;
      this.base = var1.readLong();
   }
}
