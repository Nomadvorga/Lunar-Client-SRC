package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.lang.reflect.InvocationTargetException;

public class CIICOCHROOOORCCICIOIOHIOCCROHR {
   private static final boolean ORHHCHIIHRICCRRRRCHORHCOCIHOOI = System.getProperty("org.graalvm.nativeimage.imagecode") != null;

   private CIICOCHROOOORCCICIOIOHIOCCROHR() {
   }

   private static boolean ICRHCHRIHOCRCCHIICIHIOOCCIIRIR() {
      return ORHHCHIIHRICCRRRRCHORHCOCIHOOI && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"));
   }

   public static boolean IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(Throwable var0) {
      if (!ICRHCHRIHOCRCCHIICIHIOOCCIIRIR()) {
         return false;
      } else {
         if (var0 instanceof InvocationTargetException) {
            var0 = var0.getCause();
         }

         return var0.getClass().getName().equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
      }
   }

   public static boolean ICIOHCIIOHROHIOHOHIHOOIRCHIHCO(Class<?> var0) {
      return !ICRHCHRIHOCRCCHIICIHIOOCCIIRIR()
         ? false
         : (var0.getDeclaredFields().length == 0 || CRRCORCHIOCRROCCCHRORCOORCCRCI.RRCCROIRHCOICCOCCHOIHHOOHHCRCO(var0))
            && var0.getDeclaredMethods().length == 0
            && var0.getDeclaredConstructors().length == 0;
   }
}
