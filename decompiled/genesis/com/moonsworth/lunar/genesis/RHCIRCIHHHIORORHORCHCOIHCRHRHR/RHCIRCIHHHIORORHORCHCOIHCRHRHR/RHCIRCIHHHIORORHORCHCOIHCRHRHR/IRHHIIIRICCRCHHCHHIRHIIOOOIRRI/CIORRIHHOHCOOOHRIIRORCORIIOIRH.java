package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   private static final Map<Class<?>, Class<?>> ROIHRCHRIIHRIOHRRCHICIIRIRRHIC;
   private static final Map<Class<?>, Class<?>> COCIOOICHIHOIHHOCHIHHIRHCHIIOO;

   private CIORRIHHOHCOOOHRIIRORCORIIOIRH() {
   }

   private static void add(Map<Class<?>, Class<?>> var0, Map<Class<?>, Class<?>> var1, Class<?> var2, Class<?> var3) {
      var0.put(var2, var3);
      var1.put(var3, var2);
   }

   public static Set<Class<?>> allPrimitiveTypes() {
      return ROIHRCHRIIHRIOHRRCHICIIRIRRHIC.keySet();
   }

   public static Set<Class<?>> allWrapperTypes() {
      return COCIOOICHIHOIHHOCHIHHIRHCHIIOO.keySet();
   }

   public static boolean isWrapperType(Class<?> var0) {
      return COCIOOICHIHOIHHOCHIHHIRHCHIIOO.containsKey(COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0));
   }

   public static <T> Class<T> wrap(Class<T> var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      Class var1 = ROIHRCHRIIHRIOHRRCHICIIRIRRHIC.get(var0);
      return var1 == null ? var0 : var1;
   }

   public static <T> Class<T> unwrap(Class<T> var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      Class var1 = COCIOOICHIHOIHHOCHIHHIRHCHIIOO.get(var0);
      return var1 == null ? var0 : var1;
   }

   static {
      LinkedHashMap var0 = new LinkedHashMap(16);
      LinkedHashMap var1 = new LinkedHashMap(16);
      add(var0, var1, boolean.class, Boolean.class);
      add(var0, var1, byte.class, Byte.class);
      add(var0, var1, char.class, Character.class);
      add(var0, var1, double.class, Double.class);
      add(var0, var1, float.class, Float.class);
      add(var0, var1, int.class, Integer.class);
      add(var0, var1, long.class, Long.class);
      add(var0, var1, short.class, Short.class);
      add(var0, var1, void.class, Void.class);
      ROIHRCHRIIHRIOHRRCHICIIRIRRHIC = Collections.unmodifiableMap(var0);
      COCIOOICHIHOIHHOCHIHHIRHCHIIOO = Collections.unmodifiableMap(var1);
   }
}
