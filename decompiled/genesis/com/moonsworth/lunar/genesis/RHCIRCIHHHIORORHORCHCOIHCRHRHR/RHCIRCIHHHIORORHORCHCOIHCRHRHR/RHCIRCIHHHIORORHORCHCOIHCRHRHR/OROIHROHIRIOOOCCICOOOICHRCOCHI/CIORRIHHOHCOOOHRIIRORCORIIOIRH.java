package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public class CIORRIHHOHCOOOHRIIRORCORIIOIRH implements Closeable {
   private static final Logger ICCRCIIICIOOCIORCOCORHCHCHHHCH = Logger.getLogger(CIORRIHHOHCOOOHRIIRORCORIIOIRH.class.getName());
   private static final String IHRCOCCRHHHHRCHCROCHOIHOOIICOR = "com.moonsworth.lunar.genesis.lib.google.common.base.internal.Finalizer";
   private static final Method OIOICOOCCCROROOIHHCOORHIOROIHH;
   final ReferenceQueue<Object> CHHCIRHHHCRIRIHOIOHIHOHICRCIIO = new ReferenceQueue<>();
   final PhantomReference<Object> OCIRICHCHRHCRHROOOCIHOORHIHCRO = new PhantomReference<>(this, this.CHHCIRHHHCRIRIHOIOHIHOHICRCIIO);
   final boolean COHORHOOHRICICIOOIROHORHRHRICO;

   public CIORRIHHOHCOOOHRIIRORCORIIOIRH() {
      boolean var1 = false;

      try {
         OIOICOOCCCROROOIHHCOORHIOROIHH.invoke(
            null, OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class, this.CHHCIRHHHCRIRIHOIOHIHOHICRCIIO, this.OCIRICHCHRHCRHROOOCIHOORHIHCRO
         );
         var1 = true;
      } catch (IllegalAccessException var3) {
         throw new AssertionError(var3);
      } catch (Throwable var4) {
         ICCRCIIICIOOCIORCOCORHCHCHHHCH.log(
            Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", var4
         );
      }

      this.COHORHOOHRICICIOOIROHORHRHRICO = var1;
   }

   @Override
   public void close() {
      this.OCIRICHCHRHCRHROOOCIHOORHIHCRO.enqueue();
      this.cleanUp();
   }

   void cleanUp() {
      if (!this.COHORHOOHRICICIOOIROHORHRHRICO) {
         Reference var1;
         while ((var1 = this.CHHCIRHHHCRIRIHOIOHIHOHICRCIIO.poll()) != null) {
            var1.clear();

            try {
               ((OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var1).finalizeReferent();
            } catch (Throwable var3) {
               ICCRCIIICIOOCIORCOCORHCHCHHHCH.log(Level.SEVERE, "Error cleaning up after reference.", var3);
            }
         }
      }
   }

   private static Class<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI... var0) {
      for (CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI var4 : var0) {
         Class var5 = var4.loadFinalizer();
         if (var5 != null) {
            return var5;
         }
      }

      throw new AssertionError();
   }

   static Method getStartFinalizer(Class<?> var0) {
      try {
         return var0.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
      } catch (NoSuchMethodException var2) {
         throw new AssertionError(var2);
      }
   }

   static {
      Class var0 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(),
         new CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(),
         new CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI()
      );
      OIOICOOCCCROROOIHHCOORHIOROIHH = getStartFinalizer(var0);
   }

   static class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI {
      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
      static boolean disabled;

      @Nullable
      @Override
      public Class<?> loadFinalizer() {
         if (disabled) {
            return null;
         } else {
            ClassLoader var1;
            try {
               var1 = ClassLoader.getSystemClassLoader();
            } catch (SecurityException var4) {
               CIORRIHHOHCOOOHRIIRORCORIIOIRH.ICCRCIIICIOOCIORCOCORHCHCHHHCH.info("Not allowed to access system class loader.");
               return null;
            }

            if (var1 != null) {
               try {
                  return var1.loadClass("com.moonsworth.lunar.genesis.lib.google.common.base.internal.Finalizer");
               } catch (ClassNotFoundException var3) {
                  return null;
               }
            } else {
               return null;
            }
         }
      }
   }

   interface ORHIICHHOORORCHROCCICIIICCRHHI {
      @Nullable
      Class<?> loadFinalizer();
   }

   static class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI {
      @Override
      public Class<?> loadFinalizer() {
         try {
            return Class.forName(
               "com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR"
            );
         } catch (ClassNotFoundException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI {
      private static final String IOIROOIRHRHROHOHRHOCCHHIOOOHOO = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

      @Nullable
      @Override
      public Class<?> loadFinalizer() {
         try {
            URLClassLoader var1 = this.newLoader(this.getBaseUrl());
            return var1.loadClass("com.moonsworth.lunar.genesis.lib.google.common.base.internal.Finalizer");
         } catch (Exception var2) {
            CIORRIHHOHCOOOHRIIRORCORIIOIRH.ICCRCIIICIOOCIORCOCORHCHCHHHCH
               .log(
                  Level.WARNING,
                  "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.",
                  (Throwable)var2
               );
            return null;
         }
      }

      URL getBaseUrl() {
         String var1 = "com.moonsworth.lunar.genesis.lib.google.common.base.internal.Finalizer".replace('.', '/') + ".class";
         URL var2 = this.getClass().getClassLoader().getResource(var1);
         if (var2 == null) {
            throw new FileNotFoundException(var1);
         } else {
            String var3 = var2.toString();
            if (!var3.endsWith(var1)) {
               throw new IOException("Unsupported path style: " + var3);
            } else {
               var3 = var3.substring(0, var3.length() - var1.length());
               return new URL(var2, var3);
            }
         }
      }

      URLClassLoader newLoader(URL var1) {
         return new URLClassLoader(new URL[]{var1}, null);
      }
   }
}
