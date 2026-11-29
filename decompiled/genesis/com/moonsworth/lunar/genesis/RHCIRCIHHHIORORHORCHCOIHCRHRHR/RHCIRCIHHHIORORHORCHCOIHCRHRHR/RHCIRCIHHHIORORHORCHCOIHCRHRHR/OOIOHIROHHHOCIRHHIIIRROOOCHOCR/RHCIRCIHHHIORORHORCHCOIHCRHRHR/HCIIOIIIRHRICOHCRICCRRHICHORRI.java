package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
final class HCIIOIIIRHRICOHCRICCRRHICHORRI<V> extends CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> {
   @Nullable
   private CICRCCRIICCIIOHIIOHOCRRIHCOCHI<V> OCOHRIHCOIHRRICOCCIHIHORHRHRRC;
   @Nullable
   private ScheduledFuture<?> timer;

   static <V> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<V> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI<V> var0, long var1, TimeUnit var3, ScheduledExecutorService var4
   ) {
      HCIIOIIIRHRICOHCRICCRRHICHORRI var5 = new HCIIOIIIRHRICOHCRICCRRHICHORRI(var0);
      HCIIOIIIRHRICOHCRICCRRHICHORRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = new HCIIOIIIRHRICOHCRICCRRHICHORRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5);
      var5.timer = var4.schedule(var6, var1, var3);
      var0.addListener(var6, RIOIRIHCHROIIIOOROCHIHCCHIHIIC.directExecutor());
      return var5;
   }

   private HCIIOIIIRHRICOHCRICCRRHICHORRI(CICRCCRIICCIIOHIIOHOCRRIHCOCHI<V> var1) {
      this.OCOHRIHCOIHRRICOCCIHIHORHRHRRC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   protected String pendingToString() {
      CICRCCRIICCIIOHIIOHOCRRIHCOCHI var1 = this.OCOHRIHCOIHRRICOCCIHIHORHRHRRC;
      ScheduledFuture var2 = this.timer;
      if (var1 != null) {
         String var3 = "inputFuture=[" + var1 + "]";
         if (var2 != null) {
            long var4 = var2.getDelay(TimeUnit.MILLISECONDS);
            if (var4 > 0L) {
               var3 = var3 + ", remaining delay=[" + var4 + " ms]";
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   @Override
   protected void afterDone() {
      this.ORHIICHHOORORCHROCCICIIICCRHHI(this.OCOHRIHCOIHRRICOCCIHIHORHRHRRC);
      ScheduledFuture var1 = this.timer;
      if (var1 != null) {
         var1.cancel(false);
      }

      this.OCOHRIHCOIHRRICOCCIHIHORHRHRRC = null;
      this.timer = null;
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends TimeoutException {
      private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1) {
         super(var1);
      }

      @Override
      public synchronized Throwable fillInStackTrace() {
         this.setStackTrace(new StackTraceElement[0]);
         return this;
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> implements Runnable {
      @Nullable
      HCIIOIIIRHRICOHCRICCRRHICHORRI<V> IIRHRIORCCHRRIRCRRCHRRRCCRIOHR;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(HCIIOIIIRHRICOHCRICCRRHICHORRI<V> var1) {
         this.IIRHRIORCCHRRIRCRRCHRRRCCRIOHR = var1;
      }

      @Override
      public void run() {
         HCIIOIIIRHRICOHCRICCRRHICHORRI var1 = this.IIRHRIORCCHRRIRCRRCHRRRCCRIOHR;
         if (var1 != null) {
            CICRCCRIICCIIOHIIOHOCRRIHCOCHI var2 = var1.OCOHRIHCOIHRRICOCCIHIHORHRHRRC;
            if (var2 != null) {
               this.IIRHRIORCCHRRIRCRRCHRRRCCRIOHR = null;
               if (var2.isDone()) {
                  var1.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2);
               } else {
                  try {
                     ScheduledFuture var3 = var1.timer;
                     var1.timer = null;
                     String var4 = "Timed out";

                     try {
                        if (var3 != null) {
                           long var5 = Math.abs(var3.getDelay(TimeUnit.MILLISECONDS));
                           if (var5 > 10L) {
                              var4 = var4 + " (timeout delayed by " + var5 + " ms after scheduled time)";
                           }
                        }

                        var4 = var4 + ": " + var2;
                     } finally {
                        var1.setException(new HCIIOIIIRHRICOHCRICCRRHICHORRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4));
                     }
                  } finally {
                     var2.cancel(true);
                  }
               }
            }
         }
      }
   }
}
