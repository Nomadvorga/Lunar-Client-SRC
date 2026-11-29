package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final Map<Class<? extends Enum<?>>, Map<String, WeakReference<? extends Enum<?>>>> OORIIOHIOHRHHRORHCHOHICORHROII = new WeakHashMap<>();

   private RORCHCRHRCIRHCHROIRCOCCICRHOIR() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static Field getField(Enum<?> var0) {
      Class var1 = var0.getDeclaringClass();

      try {
         return var1.getDeclaredField(var0.name());
      } catch (NoSuchFieldException var3) {
         throw new AssertionError(var3);
      }
   }

   public static <T extends Enum<T>> CRORHCOICCROICICCIOHROHOCIROOR<T> ORHIICHHOORORCHROCCICIIICCRHHI(Class<T> var0, String var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return IICORCHRCRCHRIRHCRRORIIRORCHCC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> populateCache(Class<T> var0) {
      HashMap var1 = new HashMap();

      for (Enum var3 : EnumSet.allOf(var0)) {
         var1.put(var3.name(), new WeakReference<>(var3));
      }

      OORIIOHIOHRHHRORHCHOHICORHROII.put(var0, var1);
      return var1;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static <T extends Enum<T>> Map<String, WeakReference<? extends Enum<?>>> getEnumConstants(Class<T> var0) {
      synchronized (OORIIOHIOHRHHRORHCHOHICORHROII) {
         Map var2 = OORIIOHIOHRHHRORHCHOHICORHROII.get(var0);
         if (var2 == null) {
            var2 = populateCache(var0);
         }

         return var2;
      }
   }

   public static <T extends Enum<T>> OCHHHRRCORHOOIICIROCOCIORICCOH<String, T> RRIICOOICHCROIHHHOHROHOIOROORH(Class<T> var0) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T extends Enum<T>> extends OCHHHRRCORHOOIICIROCOCIORICCOH<String, T> implements Serializable {
      private final Class<T> RROHRROHOHHOOHHROCICCCHCIIIRCH;
      private static final long ICRRRRICCOOCRCICOOHOCHCCHHHHHO = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<T> var1) {
         this.RROHRROHOHHOOHHROCICCCHCIIIRCH = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      protected T doForward(String var1) {
         return Enum.valueOf(this.RROHRROHOHHOOHHROCICCCHCIIIRCH, var1);
      }

      protected String doBackward(T var1) {
         return var1.name();
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.RROHRROHOHHOOHHROCICCCHCIIIRCH.equals(var2.RROHRROHOHHOOHHROCICCCHCIIIRCH);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.RROHRROHOHHOOHHROCICCCHCIIIRCH.hashCode();
      }

      @Override
      public String toString() {
         return "Enums.stringConverter(" + this.RROHRROHOHHOOHHROCICCCHCIIIRCH.getName() + ".class)";
      }
   }
}
