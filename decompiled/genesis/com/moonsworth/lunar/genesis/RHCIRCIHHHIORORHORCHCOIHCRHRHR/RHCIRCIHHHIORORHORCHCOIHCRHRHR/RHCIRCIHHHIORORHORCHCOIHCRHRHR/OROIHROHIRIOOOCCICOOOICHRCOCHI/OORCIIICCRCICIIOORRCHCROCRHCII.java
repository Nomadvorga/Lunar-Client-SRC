package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class OORCIIICCRCICIIOORRCHCROCRHCII {
   private OORCIIICCRCICIIOORRCHCROCRHCII() {
   }

   public static <F, T> HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, T> var0, HIRHRIOROIICIHRHHHOOHOIOICCCOI<F> var1
   ) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(var0, var1);
   }

   public static <T> HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> ORHIICHHOORORCHROCCICIIICCRHHI(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var0) {
      if (!(var0 instanceof OORCIIICCRCICIIOORRCHCROCRHCII.ORHIICHHOORORCHROCCICIIICCRHHI)
         && !(var0 instanceof OORCIIICCRCICIIOORRCHCROCRHCII.OROIHROHIRIOOOCCICOOOICHRCOCHI)) {
         return (HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>)(var0 instanceof Serializable
            ? new OORCIIICCRCICIIOORRCHCROCRHCII.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0)
            : new OORCIIICCRCICIIOORRCHCROCRHCII.ORHIICHHOORORCHROCCICIIICCRHHI<>(var0));
      } else {
         return var0;
      }
   }

   public static <T> HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var0, long var1, TimeUnit var3) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0, var1, var3);
   }

   public static <T> HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> RHROCRIRICCORHOOORCIROIHOORHCO(@Nullable T var0) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<>((T)var0);
   }

   public static <T> HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> CIHOHRHCCIIHROIICOIICCHCHRHHOH(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var0) {
      return new OORCIIICCRCICIIOORRCHCROCRHCII.CRRCORCHIOCRROCCCHRORCOORCCRCI<>(var0);
   }

   public static <T> HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, T> IIOIORRCIOHRIHCIHCHOOOOCHCIORR() {
      return OORCIIICCRCICIIOORRCHCROCRHCII.RCOORCCHCORROOCRICIICHHOIOROOI.INSTANCE;
   }

   private interface CCCRIROROCORHRRIIOCIOHRCROIOHH<T> extends HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, T> {
   }

   private static class CIHOHRHCCIIHROIICOIICCHCHRHHOH<F, T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, Serializable {
      final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, T> ORHOHHOIROORHCIRORRICHRHIOOCHH;
      final HIRHRIOROIICIHRHHHOOHOIOICCCOI<F> RROCHIHIHRCCCICORCOCRRRCHHCCRI;
      private static final long HCHOCRCOHICOCHCHCCRHHOCIHRRCHO = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super F, T> var1, HIRHRIOROIICIHRHHHOOHOIOICCCOI<F> var2) {
         this.ORHOHHOIROORHCIRORRICHRHIOOCHH = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.RROCHIHIHRCCCICORCOCRRRCHHCCRI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      @Override
      public T get() {
         return this.ORHOHHOIROORHCIRORRICHRHIOOCHH.apply(this.RROCHIHIHRCCCICORCOCRRRCHHCCRI.get());
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof OORCIIICCRCICIIOORRCHCROCRHCII.CIHOHRHCCIIHROIICOIICCHCHRHHOH)) {
            return false;
         } else {
            OORCIIICCRCICIIOORRCHCROCRHCII.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (OORCIIICCRCICIIOORRCHCROCRHCII.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
            return this.ORHOHHOIROORHCIRORRICHRHIOOCHH.equals(var2.ORHOHHOIROORHCIRORRICHRHIOOCHH)
               && this.RROCHIHIHRCCCICORCOCRRRCHHCCRI.equals(var2.RROCHIHIHRCCCICORCOCRRRCHHCCRI);
         }
      }

      @Override
      public int hashCode() {
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(this.ORHOHHOIROORHCIRORRICHRHIOOCHH, this.RROCHIHIHRCCCICORCOCRRRCHHCCRI);
      }

      @Override
      public String toString() {
         return "Suppliers.compose(" + this.ORHOHHOIROORHCIRORRICHRHIOOCHH + ", " + this.RROCHIHIHRCCCICORCOCRRRCHHCCRI + ")";
      }
   }

   private static class CRRCORCHIOCRROCCCHRORCOORCCRCI<T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, Serializable {
      final HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> IRCHCHOHOHHOHOOCHHOICOOHRIHOCH;
      private static final long OOOHRHOOCCRRIHICIOCROHIHRIOIIR = 0L;

      CRRCORCHIOCRROCCCHRORCOORCCRCI(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var1) {
         this.IRCHCHOHOHHOHOOCHHOICOOHRIHOCH = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public T get() {
         synchronized (this.IRCHCHOHOHHOHOOCHHOICOOHRIHOCH) {
            return this.IRCHCHOHOHHOHOOCHHOICOOHRIHOCH.get();
         }
      }

      @Override
      public String toString() {
         return "Suppliers.synchronizedSupplier(" + this.IRCHCHOHOHHOHOOCHHOICOOHRIHOCH + ")";
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class ORHIICHHOORORCHROCCICIIICCRHHI<T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> {
      volatile HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> HIROHHCIOOIRROIHCIRRHOHRCRICHI;
      volatile boolean initialized;
      @Nullable
      T value;

      ORHIICHHOORORCHROCCICIIICCRHHI(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var1) {
         this.HIROHHCIOOIRROIHCIRRHOHRCRICHI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public T get() {
         if (!this.initialized) {
            synchronized (this) {
               if (!this.initialized) {
                  Object var2 = this.HIROHHCIOOIRROIHCIRRHOHRCRICHI.get();
                  this.value = (T)var2;
                  this.initialized = true;
                  this.HIROHHCIOOIRROIHCIRRHOHRCRICHI = null;
                  return (T)var2;
               }
            }
         }

         return this.value;
      }

      @Override
      public String toString() {
         Object var1 = this.HIROHHCIOOIRROIHCIRRHOHRCRICHI;
         return "Suppliers.memoize(" + (var1 == null ? "<supplier that returned " + this.value + ">" : var1) + ")";
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class OROIHROHIRIOOOCCICOOOICHRCOCHI<T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, Serializable {
      final HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> RIRRORCOIOCOOORRRHCCIHCORCIHCR;
      transient volatile boolean initialized;
      @Nullable
      transient T value;
      private static final long CRHCOCICROCRRCROICHIHRICIHRRRI = 0L;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var1) {
         this.RIRRORCOIOCOOORRRHCCIHCORCIHCR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      }

      @Override
      public T get() {
         if (!this.initialized) {
            synchronized (this) {
               if (!this.initialized) {
                  Object var2 = this.RIRRORCOIOCOOORRRHCCIHCORCIHCR.get();
                  this.value = (T)var2;
                  this.initialized = true;
                  return (T)var2;
               }
            }
         }

         return this.value;
      }

      @Override
      public String toString() {
         return "Suppliers.memoize(" + (this.initialized ? "<supplier that returned " + this.value + ">" : this.RIRRORCOIOCOOORRRHCCIHCORCIHCR) + ")";
      }
   }

   private static enum RCOORCCHCORROOCRICIICHHOIOROOI implements OORCIIICCRCICIIOORRCHCROCRHCII.CCCRIROROCORHRRIIOCIOHRCROIOHH<Object> {
      INSTANCE;

      public Object apply(HIRHRIOROIICIHRHHHOOHOIOICCCOI<Object> var1) {
         return var1.get();
      }

      @Override
      public String toString() {
         return "Suppliers.supplierFunction()";
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, Serializable {
      final HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> HIROHHCIOOIRROIHCIRRHOHRCRICHI;
      final long RICIOHCIICCOOOCCHHROHHOCROCROI;
      @Nullable
      transient volatile T value;
      transient volatile long expirationNanos;
      private static final long CRHOROHOIHHHORHCICOOCOCCIIORHC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(HIRHRIOROIICIHRHHHOOHOIOICCCOI<T> var1, long var2, TimeUnit var4) {
         this.HIROHHCIOOIRROIHCIRRHOHRCRICHI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.RICIOHCIICCOOOCCHHROHHOCROCROI = var4.toNanos(var2);
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var2 > 0L, "duration (%s %s) must be > 0", var2, var4);
      }

      @Override
      public T get() {
         long var1 = this.expirationNanos;
         long var3 = IICORCHRCRCHRIRHCRRORIIRORCHCC.systemNanoTime();
         if (var1 == 0L || var3 - var1 >= 0L) {
            synchronized (this) {
               if (var1 == this.expirationNanos) {
                  Object var6 = this.HIROHHCIOOIRROIHCIRRHOHRCRICHI.get();
                  this.value = (T)var6;
                  var1 = var3 + this.RICIOHCIICCOOOCCHHROHHOCROCROI;
                  this.expirationNanos = var1 == 0L ? 1L : var1;
                  return (T)var6;
               }
            }
         }

         return this.value;
      }

      @Override
      public String toString() {
         return "Suppliers.memoizeWithExpiration(" + this.HIROHHCIOOIRROIHCIRRHOHRCRICHI + ", " + this.RICIOHCIICCOOOCCHHROHHOCROCROI + ", NANOS)";
      }
   }

   private static class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR<T> implements HIRHRIOROIICIHRHHHOOHOIOICCCOI<T>, Serializable {
      @Nullable
      final T IOCRHIORRRCRCIRCIIIROHCIOOOIOC;
      private static final long ROOIRHOHHRHHIIHIHIIHOCIRIRCOCH = 0L;

      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(@Nullable T var1) {
         this.IOCRHIORRRCRCIRCIIIROHCIOOOIOC = (T)var1;
      }

      @Override
      public T get() {
         return this.IOCRHIORRRCRCIRCIIIROHCIOOOIOC;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof OORCIIICCRCICIIOORRCHCROCRHCII.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR) {
            OORCIIICCRCICIIOORRCHCROCRHCII.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = (OORCIIICCRCICIIOORRCHCROCRHCII.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
            return CRHHIICHIHHRROHRRHCORCOHRCHCIO.equal(this.IOCRHIORRRCRCIRCIIIROHCIOOOIOC, var2.IOCRHIORRRCRCIRCIIIROHCIOOOIOC);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(this.IOCRHIORRRCRCIRCIIIROHCIOOOIOC);
      }

      @Override
      public String toString() {
         return "Suppliers.ofInstance(" + this.IOCRHIORRRCRCIRCIIIROHCIOOOIOC + ")";
      }
   }
}
