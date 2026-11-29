package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private static final Logger CRIICORHRCOROHHOIRIOHHIRRRHIHC = Logger.getLogger(ORIRROORIIOOHHOHRIHCCRRHIORIOI.class.getName());
   @GuardedBy("this")
   @Nullable
   private ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ORROHRHOCORORICOHOOCCCCHRCHICO;
   @GuardedBy("this")
   private boolean executed;

   public void add(Runnable var1, Executor var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "Runnable was null."
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2, "Executor was null."
      );
      synchronized (this) {
         if (!this.executed) {
            this.ORROHRHOCORORICOHOOCCCCHRCHICO = new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, var2, this.ORROHRHOCORORICOHOOCCCCHRCHICO
            );
            return;
         }
      }

      executeListener(var1, var2);
   }

   public void execute() {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1;
      synchronized (this) {
         if (this.executed) {
            return;
         }

         this.executed = true;
         var1 = this.ORROHRHOCORORICOHOOCCCCHRCHICO;
         this.ORROHRHOCORORICOHOOCCCCHRCHICO = null;
      }

      ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = null;

      while (var1 != null) {
         ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = var1;
         var1 = var1.COCHRCOIRHIIHCHCCCIHHOCOHRHCRC;
         var3.COCHRCOIRHIIHCHCCCIHHOCOHRHCRC = var2;
         var2 = var3;
      }

      while (var2 != null) {
         executeListener(var2.COHHRCORHRCRHOROHROOCROROHROOI, var2.CIHROICOORRCORCHHROHIHOOHHHIIO);
         var2 = var2.COCHRCOIRHIIHCHCCCIHHOCOHRHCRC;
      }
   }

   private static void executeListener(Runnable var0, Executor var1) {
      try {
         var1.execute(var0);
      } catch (RuntimeException var3) {
         CRIICORHRCOROHHOIRIOHHIRRRHIHC.log(Level.SEVERE, "RuntimeException while executing runnable " + var0 + " with executor " + var1, (Throwable)var3);
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      final Runnable COHHRCORHRCRHOROHROOCROROHROOI;
      final Executor CIHROICOORRCORCHHROHIHOOHHHIIO;
      @Nullable
      ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR COCHRCOIRHIIHCHCCCIHHOCOHRHCRC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runnable var1, Executor var2, ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3) {
         this.COHHRCORHRCRHOROHROOCROROHROOI = var1;
         this.CIHROICOORRCORCHHROHIHOOHHHIIO = var2;
         this.COCHRCOIRHIIHCHCCCIHHOCOHRHCRC = var3;
      }
   }
}
