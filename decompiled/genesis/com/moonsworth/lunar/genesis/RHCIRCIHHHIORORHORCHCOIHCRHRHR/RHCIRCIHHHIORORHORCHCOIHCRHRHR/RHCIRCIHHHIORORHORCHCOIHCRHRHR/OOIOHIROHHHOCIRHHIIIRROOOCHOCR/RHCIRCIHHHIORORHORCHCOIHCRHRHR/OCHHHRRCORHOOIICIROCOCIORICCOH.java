package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.OverridingMethodsMustInvokeSuper;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCIOOCROCHIRCORROHHROCCIIOHOOI;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
abstract class OCHHHRRCORHOOIICIROCOCIORICCOH<InputT, OutputT>
   extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH<OutputT> {
   private static final Logger OOHRCICOOCCIRIIHRRHORCHICCCORR = Logger.getLogger(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.class
         .getName()
   );
   @Nullable
   private OCIOOCROCHIRCORROHHROCCIIOHOOI<? extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<? extends InputT>> HICCOCOORRCCIRHOOROIIRCRRRORRH;
   private final boolean RIRIHHRICIRHCIHOIIRORORCRHIRHR;
   private final boolean RRHOICIIIHIOOIHOHRCHICROHCIOOO;

   OCHHHRRCORHOOIICIROCOCIORICCOH(OCIOOCROCHIRCORROHHROCCIIOHOOI<? extends CICRCCRIICCIIOHIIOHOCRRIHCOCHI<? extends InputT>> var1, boolean var2, boolean var3) {
      super(var1.size());
      this.HICCOCOORRCCIRHOOROIIRCRRRORRH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.RIRIHHRICIRHCIHOIIRORORCRHIRHR = var2;
      this.RRHOICIIIHIOOIHOHRCHICROHCIOOO = var3;
   }

   @Override
   protected final void afterDone() {
      super.afterDone();
      OCIOOCROCHIRCORROHHROCCIIOHOOI var1 = this.HICCOCOORRCCIRHOOROIIRCRRRORRH;
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OUTPUT_FUTURE_DONE
      );
      if (this.isCancelled() & var1 != null) {
         boolean var2 = this.ICIHIOHIICRRHORRCOCOHICCIOCOIH();
         HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = var1.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

         while (var3.hasNext()) {
            Future var4 = (Future)var3.next();
            var4.cancel(var2);
         }
      }
   }

   @Override
   protected final String pendingToString() {
      OCIOOCROCHIRCORROHHROCCIIOHOOI var1 = this.HICCOCOORRCCIRHOOROIIRCRRRORRH;
      return var1 != null ? "futures=" + var1 : super.pendingToString();
   }

   final void HCIIRRCOCOICCHORCOCCOCHRCIORCI() {
      if (this.HICCOCOORRCCIRHOOROIIRCRRRORRH.isEmpty()) {
         this.handleAllCompleted();
      } else {
         if (this.RIRIHHRICIRHCIHOIIRORORCRHIRHR) {
            int var1 = 0;
            HIIRRCRRCIICRRIRICCOHRROHIOICO var2 = this.HICCOCOORRCCIRHOOROIIRCRRRORRH.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

            while (var2.hasNext()) {
               final CICRCCRIICCIIOHIIOHOCRRIHCOCHI var3 = (CICRCCRIICCIIOHIIOHOCRRIHCOCHI)var2.next();
               final int var4 = var1++;
               var3.addListener(new Runnable() {
                  @Override
                  public void run() {
                     try {
                        if (var3.isCancelled()) {
                           OCHHHRRCORHOOIICIROCOCIORICCOH.this.HICCOCOORRCCIRHOOROIIRCRRRORRH = null;
                           OCHHHRRCORHOOIICIROCOCIORICCOH.this.cancel(false);
                        } else {
                           OCHHHRRCORHOOIICIROCOCIORICCOH.this.collectValueFromNonCancelledFuture(var4, var3);
                        }
                     } finally {
                        OCHHHRRCORHOOIICIROCOCIORICCOH.this.OROIHROHIRIOOOCCICOOOICHRCOCHI(null);
                     }
                  }
               }, RIOIRIHCHROIIIOOROCHIHCCHIHIIC.directExecutor());
            }
         } else {
            final OCIOOCROCHIRCORROHHROCCIIOHOOI var5 = this.RRHOICIIIHIOOIHOHRCHICROHCIOOO ? this.HICCOCOORRCCIRHOOROIIRCRRRORRH : null;
            Runnable var6 = new Runnable() {
               @Override
               public void run() {
                  OCHHHRRCORHOOIICIROCOCIORICCOH.this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5);
               }
            };
            HIIRRCRRCIICRRIRICCOHRROHIOICO var7 = this.HICCOCOORRCCIRHOOROIIRCRRRORRH.COCHRCIRHHRCROOORIHRCIRHRHHCIH();

            while (var7.hasNext()) {
               CICRCCRIICCIIOHIIOHOCRRIHCOCHI var8 = (CICRCCRIICCIIOHIIOHOCRRIHCOCHI)var7.next();
               var8.addListener(var6, RIOIRIHCHROIIIOOROCHIHCCHIHIIC.directExecutor());
            }
         }
      }
   }

   private void handleException(Throwable var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (this.RIRIHHRICIRHCIHOIIRORORCRHIRHR) {
         boolean var2 = this.setException(var1);
         if (!var2) {
            boolean var3 = addCausalChain(this.CHIHOIIIRRRCCCHOOHRHCIIHICHOHR(), var1);
            if (var3) {
               log(var1);
               return;
            }
         }
      }

      if (var1 instanceof Error) {
         log(var1);
      }
   }

   private static void log(Throwable var0) {
      String var1 = var0 instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first";
      OOHRCICOOCCIRIIHRRHORCHICCCORR.log(Level.SEVERE, var1, var0);
   }

   @Override
   final void addInitialException(Set<Throwable> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (!this.isCancelled()) {
         boolean var2 = addCausalChain(var1, this.tryInternalFastPathGetFailure());
      }
   }

   private void collectValueFromNonCancelledFuture(int var1, Future<? extends InputT> var2) {
      try {
         this.collectOneValue(var1, HICIOHHOROCHOCRHOHCCHHOCCIHOHO.getDone(var2));
      } catch (ExecutionException var4) {
         this.handleException(var4.getCause());
      } catch (Throwable var5) {
         this.handleException(var5);
      }
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(@Nullable OCIOOCROCHIRCORROHHROCCIIOHOOI<? extends Future<? extends InputT>> var1) {
      int var2 = this.ORORHCHICHCCIIOHIIRCOCIROIHHRC();
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
         var2 >= 0, "Less than 0 remaining futures"
      );
      if (var2 == 0) {
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var1);
      }
   }

   private void ORHIICHHOORORCHROCCICIIICCRHHI(@Nullable OCIOOCROCHIRCORROHHROCCIIOHOOI<? extends Future<? extends InputT>> var1) {
      if (var1 != null) {
         int var2 = 0;

         for (HIIRRCRRCIICRRIRICCOHRROHIOICO var3 = var1.COCHRCIRHHRCROOORIHRCIRHRHHCIH(); var3.hasNext(); var2++) {
            Future var4 = (Future)var3.next();
            if (!var4.isCancelled()) {
               this.collectValueFromNonCancelledFuture(var2, var4);
            }
         }
      }

      this.IHIICCIRIICCIRHOHROORHOIRHRROI();
      this.handleAllCompleted();
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ALL_INPUT_FUTURES_PROCESSED
      );
   }

   @ForOverride
   @OverridingMethodsMustInvokeSuper
   void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      this.HICCOCOORRCCIRHOOROIIRCRRRORRH = null;
   }

   abstract void collectOneValue(int var1, @Nullable InputT var2);

   abstract void handleAllCompleted();

   private static boolean addCausalChain(Set<Throwable> var0, Throwable var1) {
      while (var1 != null) {
         boolean var2 = var0.add(var1);
         if (!var2) {
            return false;
         }

         var1 = var1.getCause();
      }

      return true;
   }

   static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      OUTPUT_FUTURE_DONE,
      ALL_INPUT_FUTURES_PROCESSED;
   }
}
