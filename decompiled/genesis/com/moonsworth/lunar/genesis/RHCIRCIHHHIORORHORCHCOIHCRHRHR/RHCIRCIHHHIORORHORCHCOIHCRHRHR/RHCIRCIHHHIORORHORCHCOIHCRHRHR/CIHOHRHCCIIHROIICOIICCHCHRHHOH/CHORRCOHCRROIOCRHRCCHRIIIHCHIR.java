package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class CHORRCOHCRROIOCRHRCCHRIIIHCHIR {
   private CHORRCOHCRROIOCRHRCCHRIIIHCHIR() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <T> T[] newArray(Class<T> var0, int var1) {
      return (T[])((Object[])Array.newInstance(var0, var1));
   }

   public static <T> T[] newArray(T[] var0, int var1) {
      return (T[])OCHCHIHOCCCCOHOCCCOHOIHICOCOCO.newArray(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <T> T[] concat(T[] var0, T[] var1, Class<T> var2) {
      Object[] var3 = newArray(var2, var0.length + var1.length);
      System.arraycopy(var0, 0, var3, 0, var0.length);
      System.arraycopy(var1, 0, var3, var0.length, var1.length);
      return (T[])var3;
   }

   public static <T> T[] concat(@Nullable T var0, T[] var1) {
      Object[] var2 = newArray(var1, var1.length + 1);
      var2[0] = var0;
      System.arraycopy(var1, 0, var2, 1, var1.length);
      return (T[])var2;
   }

   public static <T> T[] concat(T[] var0, @Nullable T var1) {
      Object[] var2 = Arrays.copyOf(var0, var0.length + 1);
      var2[var0.length] = var1;
      return (T[])var2;
   }

   static <T> T[] toArrayImpl(Collection<?> var0, T[] var1) {
      int var2 = var0.size();
      if (var1.length < var2) {
         var1 = newArray(var1, var2);
      }

      fillArray(var0, var1);
      if (var1.length > var2) {
         var1[var2] = null;
      }

      return (T[])var1;
   }

   static <T> T[] toArrayImpl(Object[] var0, int var1, int var2, T[] var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var1, var1 + var2, var0.length
      );
      if (var3.length < var2) {
         var3 = newArray(var3, var2);
      } else if (var3.length > var2) {
         var3[var2] = null;
      }

      System.arraycopy(var0, var1, var3, 0, var2);
      return (T[])var3;
   }

   static Object[] toArrayImpl(Collection<?> var0) {
      return fillArray(var0, new Object[var0.size()]);
   }

   static Object[] copyAsObjectArray(Object[] var0, int var1, int var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkPositionIndexes(
         var1, var1 + var2, var0.length
      );
      if (var2 == 0) {
         return new Object[0];
      } else {
         Object[] var3 = new Object[var2];
         System.arraycopy(var0, var1, var3, 0, var2);
         return var3;
      }
   }

   @CanIgnoreReturnValue
   private static Object[] fillArray(Iterable<?> var0, Object[] var1) {
      int var2 = 0;

      for (Object var4 : var0) {
         var1[var2++] = var4;
      }

      return var1;
   }

   static void swap(Object[] var0, int var1, int var2) {
      Object var3 = var0[var1];
      var0[var1] = var0[var2];
      var0[var2] = var3;
   }

   @CanIgnoreReturnValue
   static Object[] checkElementsNotNull(Object... var0) {
      return checkElementsNotNull(var0, var0.length);
   }

   @CanIgnoreReturnValue
   static Object[] checkElementsNotNull(Object[] var0, int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         checkElementNotNull(var0[var2], var2);
      }

      return var0;
   }

   @CanIgnoreReturnValue
   static Object checkElementNotNull(Object var0, int var1) {
      if (var0 == null) {
         throw new NullPointerException("at index " + var1);
      } else {
         return var0;
      }
   }
}
