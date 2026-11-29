package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.lang.reflect.Array;
import java.util.List;

public final class CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   private static final int RHIROROIIICIRRRCOCICCHCHIROCOH = 16384;
   private static final int HOHCCOHOOIRRCIORHCHOIOOIRHCRHH = 262144;
   private RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<Object[]> CHHRIHHCIHHHHIORHIRCHRIHIRIIRC;
   private RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<Object[]> CHCRCHCICHOCOHROROIORCCOHIRIOH;
   private int _size;
   private Object[] HHORHIRICOIIROHRIIOHICIROCRICH;

   public Object[] CRHICIRORORCIHOCIRCIROCHOHOHRH() {
      this.IIRHOICRCORIRCHCORHCHRCIHRORIH();
      return this.HHORHIRICOIIROHRIIOHICIROCRICH == null ? (this.HHORHIRICOIIROHRIIOHICIROCRICH = new Object[12]) : this.HHORHIRICOIIROHRIIOHICIROCRICH;
   }

   public Object[] ORHIICHHOORORCHROCCICIIICCRHHI(Object[] var1, int var2) {
      this.IIRHOICRCORIRCHCORHCHRCIHRORIH();
      if (this.HHORHIRICOIIROHRIIOHICIROCRICH == null || this.HHORHIRICOIIROHRIIOHICIROCRICH.length < var2) {
         this.HHORHIRICOIIROHRIIOHICIROCRICH = new Object[Math.max(12, var2)];
      }

      System.arraycopy(var1, 0, this.HHORHIRICOIIROHRIIOHICIROCRICH, 0, var2);
      return this.HHORHIRICOIIROHRIIOHICIROCRICH;
   }

   public Object[] HICIOHHOROCHOCRHOHCCHHOCCIHOHO(Object[] var1) {
      RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var2 = new RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<>(var1, null);
      if (this.CHHRIHHCIHHHHIORHIRCHRIHIRIIRC == null) {
         this.CHHRIHHCIHHHHIORHIRCHRIHIRIIRC = this.CHCRCHCICHOCOHROROIORCCOHIRIOH = var2;
      } else {
         this.CHCRCHCICHOCOHROROIORCCOHIRIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
         this.CHCRCHCICHOCOHROROIORCCOHIRIOH = var2;
      }

      int var3 = var1.length;
      this._size += var3;
      if (var3 < 16384) {
         var3 += var3;
      } else if (var3 < 262144) {
         var3 += var3 >> 2;
      }

      return new Object[var3];
   }

   public Object[] CIHOHRHCCIIHROIICOIICCHCHRHHOH(Object[] var1, int var2) {
      int var3 = var2 + this._size;
      Object[] var4 = new Object[var3];
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var3, var1, var2);
      this.IIRHOICRCORIRCHCORHCHRCIHRORIH();
      return var4;
   }

   public <T> T[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object[] var1, int var2, Class<T> var3) {
      int var4 = var2 + this._size;
      Object[] var5 = (Object[])Array.newInstance(var3, var4);
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4, var1, var2);
      this.IIRHOICRCORIRCHCORHCHRCIHRORIH();
      return (T[])var5;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object[] var1, int var2, List<Object> var3) {
      for (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var4 = this.CHHRIHHCIHHHHIORHIRCHRIHIRIIRC; var4 != null; var4 = var4.HRRHIRCHIIHOHRIOCRRCHOHIIIRHIC()) {
         Object[] var5 = (Object[])var4.value();
         int var6 = 0;

         for (int var7 = var5.length; var6 < var7; var6++) {
            var3.add(var5[var6]);
         }
      }

      for (int var8 = 0; var8 < var2; var8++) {
         var3.add(var1[var8]);
      }

      this.IIRHOICRCORIRCHCORHCHRCIHRORIH();
   }

   public int ICCCCCCCHIIICOCOOHIRROHRRCROHO() {
      return this.HHORHIRICOIIROHRIIOHICIROCRICH == null ? 0 : this.HHORHIRICOIIROHRIIOHICIROCRICH.length;
   }

   public int HOCHHRRHHIHHICHRHOIIROCHRRCOCH() {
      return this._size;
   }

   protected void IIRHOICRCORIRCHCORHCHRCIHRORIH() {
      if (this.CHCRCHCICHOCOHROROIORCCOHIRIOH != null) {
         this.HHORHIRICOIIROHRIIOHICIROCRICH = this.CHCRCHCICHOCOHROROIORCCOHIRIOH.value();
      }

      this.CHHRIHHCIHHHHIORHIRCHRIHIRIIRC = this.CHCRCHCICHOCOHROROIORCCOHIRIOH = null;
      this._size = 0;
   }

   protected final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, int var2, Object[] var3, int var4) {
      int var5 = 0;

      for (RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var6 = this.CHHRIHHCIHHHHIORHIRCHRIHIRIIRC; var6 != null; var6 = var6.HRRHIRCHIIHOHRIOCRRCHOHIIIRHIC()) {
         Object[] var7 = (Object[])var6.value();
         int var8 = var7.length;
         System.arraycopy(var7, 0, var1, var5, var8);
         var5 += var8;
      }

      System.arraycopy(var3, 0, var1, var5, var4);
      var5 += var4;
      if (var5 != var2) {
         throw new IllegalStateException("Should have gotten " + var2 + " entries, got " + var5);
      }
   }
}
