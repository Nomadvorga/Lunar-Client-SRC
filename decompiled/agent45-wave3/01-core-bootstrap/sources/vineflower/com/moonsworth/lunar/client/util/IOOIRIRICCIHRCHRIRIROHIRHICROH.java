package com.moonsworth.lunar.client.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import lombok.Generated;

public final class IOOIRIRICCIHRCHRIRIROHIRHICROH {
   private static final ScheduledExecutorService CCCHROHROCCHRCROIOCIROCOCOOIIC = IOIOICICIOHIHOIHRIHICCORHOIOCC();
   private static final ThreadPoolExecutor HIIIHOIORCRHCIHCROCRIHHIHRIOIH = COCIRCOHCRCOIOHOOHRICOIIOICRRO();
   private static final Executor OROHORRRRHHCHCCCHICOOORHRRRRRR = var0 -> {};
   private static final Executor ROROCCCHRROOIIHHROOIRIICHCOICI = Runnable::run;
   private static final Queue<IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCHCOHOICROOCIRCCHOHIHOIHHOORO = new ConcurrentLinkedDeque<>();

   private static ScheduledExecutorService IOIOICICIOHIHOIHRIHICCORHOIOCC() {
      ThreadFactory var0 = new ThreadFactoryBuilder().setNameFormat("lunar-background-scheduler-task-%d").build();
      return new ScheduledThreadPoolExecutor(4, var0);
   }

   private static ThreadPoolExecutor COCIRCOHCRCOIOHOOHRICOIIOICRRO() {
      ThreadFactory var0 = new ThreadFactoryBuilder().setNameFormat("lunar-background-task-%d").build();
      return new ThreadPoolExecutor(4, HICOHOOHHOCICHIRROIROIROOICRRC(4), 5L, TimeUnit.MINUTES, new LinkedBlockingQueue<>(), var0);
   }

   private static int HICOHOOHHOCICHIRROIROIROOICRRC(int var0) {
      int var1 = Runtime.getRuntime().availableProcessors();
      return Math.max(var0, var1 / 2);
   }

   public static void tick() {
      Iterator var0 = OCHCOHOICROOCIRCCHOHIHOIHHOORO.iterator();

      while (var0.hasNext()) {
         IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1 = (IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var0.next();
         if (var1.OCHCRORRCIRIOHIORIIIHHCCOORROR.isCancelled()) {
            var0.remove();
         } else {
            if (var1.counter <= 0) {
               var1.ROOHHHRCHOHCORCROCCRCRHOIRCHRH.run();
               var1.counter = var1.ICRCOICIOIRHHRCICOIHCIOHHICRCI;
            }

            if (var1.counter <= 0) {
               var1.OCHCRORRCIRIOHIORIIIHHCCOORROR.complete(null);
               var0.remove();
            } else {
               var1.counter--;
            }
         }
      }
   }

   public static void shutdown() {
      CCCHROHROCCHRCROIOCIROCOCOOIIC.shutdown();
      if (!CCCHROHROCCHRCROIOCIROCOCOOIIC.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            "Took longer than 100ms to shut down background scheduler!", new Object[0]
         );
      }

      HIIIHOIORCRHCIHCROCRIHHIHRIOIH.shutdown();
      if (!HIIIHOIORCRHCIHCROCRIHHIHRIOIH.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            "Took longer than 100ms to shut down background executor!", new Object[0]
         );
      }
   }

   public static void ORHHHIOORROROCCHCIRHHCIHHHIHRC(Runnable var0) {
      HIIIHOIORCRHCIHCROCRIHHIHRIOIH.execute(var0);
   }

   public static ScheduledExecutorService HRCICHRCOCCRCOIHIHHCRHRRIOCRHH() {
      return CCCHROHROCCHRCROIOCIROCOCOOIIC;
   }

   public static ThreadPoolExecutor COIRRRROHOIIRRIRCCRHIOIOCOHIHR() {
      return HIIIHOIORCRHCIHCROCRIHHIHRIOIH;
   }

   public static void COCRHOOHOCCIIRORRHHCRCHOHHCHCI(Runnable var0) {
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(var0);
   }

   public static Executor OHIHHHHHHCHIOHCRHIIICORHHICOOI() {
      return IOOIRIRICCIHRCHRIRIROHIRHICROH::COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
   }

   public static Executor OIHRCRHROHCOHOHHRIOIHOCIOOCRIC(int var0) {
      return var1 -> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var0);
   }

   public static Executor HRIIOROOCHRHROOIRCRCIICCHROHHH() {
      return OROHORRRRHHCHCCCHICOOORHRRRRRR;
   }

   public static Executor directExecutor() {
      return ROROCCCHRROOIIHHROOIRIICHCOICI;
   }

   public static Future<Void> HRIOHIIRHHRHHCRORHHIIIICCRRICC(Runnable var0) {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, 0);
   }

   public static Future<Void> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable var0, int var1) {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, var1, 0);
   }

   public static Future<Void> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable var0, int var1, int var2) {
      IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 = new IOOIRIRICCIHRCHRIRIROHIRHICROH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, var1, var2);
      OCHCOHOICROOCIRCCHOHIHOIHHOORO.add(var3);
      return var3.OCHCRORRCIRIOHIORIIIHHCCOORROR;
   }

   public static boolean HHOROIOROHOCRHCRCCCHORRCIORIRI(Runnable var0) {
      if (!OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().OIHRCRHROHCOHOHHRIOIHOCIOOCRIC()) {
         OHIHHHHHHCHIOHCRHIIICORHHICOOI().execute(var0);
         return false;
      } else {
         return true;
      }
   }

   @Generated
   private IOOIRIRICCIHRCHRIRIROHIRHICROH() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      private final CompletableFuture<Void> OCHCRORRCIRIOHIORIIIHHCCOORROR = new CompletableFuture<>();
      private final Runnable ROOHHHRCHOHCORCROCCRCRHOIRCHRH;
      private final int ICRCOICIOIRHHRCICOIHCIOHHICRCI;
      private int counter;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Runnable var1, int var2, int var3) {
         this.ROOHHHRCHOHCORCROCCRCRHOIRCHRH = var1;
         this.ICRCOICIOIRHHRCICOIHCIOHHICRCI = var3;
         this.counter = var2;
      }
   }
}
