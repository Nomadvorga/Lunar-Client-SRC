package com.moonsworth.lunar.ichor.api;

import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.util.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import java.util.Optional;
import java.util.ServiceLoader;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

@CRRCORCHIOCRROCCCHRORCOORCCRCI
public class IchorAPI {
   private static boolean canCacheClasses = Boolean.parseBoolean(System.getProperty("ichor.prebakeClasses", "true"));
   private static OCHHHRRCORHOOIICIROCOCIORICCOH classCacheLevel = null;

   public static Optional<com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI> getPipeline(@Nullable Object var0) {
      com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var1 = null;
      if (var0 instanceof ClassLoader var2) {
         var1 = findPipeline(var2);
      }

      if (var1 == null && var0 != null) {
         if (var0 instanceof Class var3) {
            var1 = findPipeline(var3.getClassLoader());
         } else {
            var1 = findPipeline(var0.getClass().getClassLoader());
         }
      }

      if (var1 == null) {
         var1 = findPipeline(Thread.currentThread().getContextClassLoader());
      }

      if (var1 == null) {
         var1 = findPipeline(IchorAPI.class.getClassLoader());
      }

      return Optional.ofNullable(var1);
   }

   private static com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI findPipeline(ClassLoader var0) {
      while (var0 != null) {
         if (var0 instanceof OROIHROHIRIOOOCCICOOOICHRCOCHI var7) {
            return var7.CIICOCHROOOORCCICIOIOHIOCCROHR();
         }

         Class[] var1 = var0.getClass().getInterfaces();

         for (Class var5 : var1) {
            if (var5.getName().equals(OROIHROHIRIOOOCCICOOOICHRCOCHI.class.getName())) {
               OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = (OROIHROHIRIOOOCCICOOOICHRCOCHI)var0;
               return var6.CIICOCHROOOORCCICIOIOHIOCCROHR();
            }
         }

         var0 = var0.getParent();
      }

      return null;
   }

   public static boolean canCacheClasses() {
      return canCacheClasses;
   }

   public static void doNotCacheClasses() {
      canCacheClasses = false;
   }

   public static Class<?> forName(String var0, Class<?> var1) {
      try {
         if (var1.getClassLoader() instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var5) {
            return var5.loadClass(var0);
         } else {
            Optional var2 = getPipeline(var1.getClassLoader());
            if (var2.isPresent()) {
               ClassLoader var6 = ((com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI)var2.get()).RCCRRRROCHIOIOHCORIORCHCHOIHHR();
               return Class.forName(var0.replace('/', '.'), true, var6);
            } else {
               return Class.forName(var0);
            }
         }
      } catch (Throwable var4) {
         throw var4;
      }
   }

   public static Class<?> forName(String var0, boolean var1, ClassLoader var2) {
      try {
         if (var2 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var6) {
            return var6.loadClass(var0);
         } else {
            Optional var3 = getPipeline(var2);
            if (var3.isPresent()) {
               ClassLoader var4 = ((com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI)var3.get()).RCCRRRROCHIOIOHCORIORCHCHOIHHR();
               return Class.forName(var0.replace('/', '.'), var1, var4);
            } else {
               return Class.forName(var0.replace('/', '.'), var1, var2);
            }
         }
      } catch (Throwable var5) {
         throw var5;
      }
   }

   public static String getCommonSuperClass(String var0, String var1) {
      return getPipeline(null)
         .orElseThrow(() -> new IllegalStateException("No IchorPipeline available"))
         .RCHRRRCHHRCHHIICHHCOHICCOIIOIH()
         .getCommonSuperClass(var0, var1);
   }

   public static ServiceLoader<?> loadService(Class<?> var0, Class<?> var1) {
      if (var1.getClassLoader() instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var4) {
         return ServiceLoader.load(var0, var4);
      } else {
         Optional var2 = getPipeline(var1.getClassLoader());
         if (var2.isPresent()) {
            ClassLoader var5 = ((com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI)var2.get()).RCCRRRROCHIOIOHCORIORCHCHOIHHR();
            return ServiceLoader.load(var0, var5);
         } else {
            return ServiceLoader.load(var0);
         }
      }
   }

   @Generated
   public static OCHHHRRCORHOOIICIROCOCIORICCOH getClassCacheLevel() {
      return classCacheLevel;
   }

   @Generated
   public static void setClassCacheLevel(OCHHHRRCORHOOIICIROCOCIORICCOH var0) {
      classCacheLevel = var0;
   }
}
