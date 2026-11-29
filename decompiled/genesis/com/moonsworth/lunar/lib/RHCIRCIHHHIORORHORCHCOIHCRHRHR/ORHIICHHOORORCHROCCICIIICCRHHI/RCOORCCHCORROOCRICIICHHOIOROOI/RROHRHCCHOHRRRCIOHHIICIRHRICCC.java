package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class RROHRHCCHOHRRRCIOHHIICIRHRICCC {
   static final Class<?>[] HICIOOOHHHIIOROOCRCIOIICCRCRRR = new Class[0];
   final String OIORRHOOROROIHOHHCOCICHHOCIIOC;
   final Class<?>[] OCRICICHHCCICHOCORICICCOHCRCOR;

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC(Method var1) {
      this(var1.getName(), var1.getParameterTypes());
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC(Constructor<?> var1) {
      this("", var1.getParameterTypes());
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC(String var1, Class<?>[] var2) {
      this.OIORRHOOROROIHOHHCOCICHHOCIIOC = var1;
      this.OCRICICHHCCICHOCORICICCOHCRCOR = var2 == null ? HICIOOOHHHIIOROOCRCIOIICCRCRRR : var2;
   }

   public String getName() {
      return this.OIORRHOOROROIHOHHCOCICHHOCIIOC;
   }

   public int IRRRRCRHOHIRCRHOIIOIRIHIRICIHI() {
      return this.OCRICICHHCCICHOCORICICCOHCRCOR.length;
   }

   @Override
   public String toString() {
      return this.OIORRHOOROROIHOHHCOCICHHOCIIOC + "(" + this.OCRICICHHCCICHOCORICICCOHCRCOR.length + "-args)";
   }

   @Override
   public int hashCode() {
      return this.OIORRHOOROROIHOHHCOCICHHOCIIOC.hashCode() + this.OCRICICHHCCICHOCORICICCOHCRCOR.length;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (var1.getClass() != this.getClass()) {
         return false;
      } else {
         RROHRHCCHOHRRRCIOHHIICIRHRICCC var2 = (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1;
         if (!this.OIORRHOOROROIHOHHCOCICHHOCIIOC.equals(var2.OIORRHOOROROIHOHHCOCICHHOCIIOC)) {
            return false;
         } else {
            Class[] var3 = var2.OCRICICHHCCICHOCORICICCOHCRCOR;
            int var4 = this.OCRICICHHCCICHOCORICICCOHCRCOR.length;
            if (var3.length != var4) {
               return false;
            } else {
               for (int var5 = 0; var5 < var4; var5++) {
                  Class var6 = var3[var5];
                  Class var7 = this.OCRICICHHCCICHOCORICICCOHCRCOR[var5];
                  if (var6 != var7) {
                     return false;
                  }
               }

               return true;
            }
         }
      }
   }
}
