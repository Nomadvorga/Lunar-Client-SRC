package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IIIIOIRHHRIHHOOCRHOOOIRROHHRII;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRRROCIICIHHCCOHRCHCCOIHOHCHOH;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class RIOIRIHCHROIIIOOROCHIHCCHIHIIC {
   private RIOIRIHCHROIIIOOROCHIHCCHIHIIC() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ExecutorService getExitingExecutorService(ThreadPoolExecutor var0, Duration var1) {
      return getExitingExecutorService(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ExecutorService getExitingExecutorService(ThreadPoolExecutor var0, long var1, TimeUnit var3) {
      return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ExecutorService getExitingExecutorService(ThreadPoolExecutor var0) {
      return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var0, Duration var1) {
      return getExitingScheduledExecutorService(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var0, long var1, TimeUnit var3) {
      return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor var0) {
      return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void addDelayedShutdownHook(ExecutorService var0, Duration var1) {
      addDelayedShutdownHook(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void addDelayedShutdownHook(ExecutorService var0, long var1, TimeUnit var3) {
      new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static void useDaemonThreadFactory(ThreadPoolExecutor var0) {
      var0.setThreadFactory(
         new OOOIOHHCHOHCIROHHHOCRIIHHCCCRR().IRRCCROIICOIIOHIHHRHIHCIOIORRR(true).RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.getThreadFactory()).build()
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static CIRCCRICOROCCHOHRHCRRHOIIICIOH RHOCOOCICRCCRHIOOHHIIHOOCHIOHR() {
      return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.OROIHROHIRIOOOCCICOOOICHRCOCHI();
   }

   public static Executor directExecutor() {
      return HRHRHOIHHCROROIOIRHOCRRIROCIRH.INSTANCE;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static Executor newSequentialExecutor(Executor var0) {
      return new HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(var0);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static CIRCCRICOROCCHOHRHCRRHOIIICIOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(ExecutorService var0) {
      return (CIRCCRICOROCCHOHRHCRRHOIIICIOH)(var0 instanceof CIRCCRICOROCCHOHRHCRRHOIIICIOH
         ? (CIRCCRICOROCCHOHRHCRRHOIIICIOH)var0
         : (
            var0 instanceof ScheduledExecutorService
               ? new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH((ScheduledExecutorService)var0)
               : new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.ORHIICHHOORORCHROCCICIIICCRHHI(var0)
         ));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static IROIOHIOOCRRCROHIRIOHIRRRRHCRI RHCIRCIHHHIORORHORCHCOIHCRHRHR(ScheduledExecutorService var0) {
      return (IROIOHIOOCRRCROHIRIOHIRRRRHCRI)(var0 instanceof IROIOHIOOCRRCROHIRIOHIRRRRHCRI
         ? (IROIOHIOOCRRCROHIRIOHIRRRRHCRI)var0
         : new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIRCCRICOROCCHOHRHCRRHOIIICIOH var0, Collection<? extends Callable<T>> var1, boolean var2, Duration var3) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var3), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CIRCCRICOROCCHOHRHCRRHOIIICIOH var0, Collection<? extends Callable<T>> var1, boolean var2, long var3, TimeUnit var5
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var5
      );
      int var6 = var1.size();
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var6 > 0
      );
      ArrayList var7 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayListWithCapacity(var6);
      LinkedBlockingQueue var8 = IIIIOIRHHRIHHOOCRHOOOIRROHHRII.newLinkedBlockingQueue();
      long var9 = var5.toNanos(var3);

      try {
         ExecutionException var11 = null;
         long var12 = var2 ? System.nanoTime() : 0L;
         Iterator var14 = var1.iterator();
         var7.add(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, (Callable<T>)var14.next(), var8));
         var6--;
         int var15 = 1;

         while (true) {
            Future var16 = (Future)var8.poll();
            if (var16 == null) {
               if (var6 > 0) {
                  var6--;
                  var7.add(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, (Callable<T>)var14.next(), var8));
                  var15++;
               } else {
                  if (var15 == 0) {
                     if (var11 == null) {
                        var11 = new ExecutionException(null);
                     }

                     throw var11;
                  }

                  if (var2) {
                     var16 = (Future)var8.poll(var9, TimeUnit.NANOSECONDS);
                     if (var16 == null) {
                        throw new TimeoutException();
                     }

                     long var17 = System.nanoTime();
                     var9 -= var17 - var12;
                     var12 = var17;
                  } else {
                     var16 = (Future)var8.take();
                  }
               }
            }

            if (var16 != null) {
               var15--;

               try {
                  return (T)var16.get();
               } catch (ExecutionException var26) {
                  var11 = var26;
               } catch (RuntimeException var27) {
                  var11 = new ExecutionException(var27);
               }
            }
         }
      } finally {
         for (Future var22 : var7) {
            var22.cancel(true);
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static <T> CICRCCRIICCIIOHIIOHOCRRIHCOCHI<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CIRCCRICOROCCHOHRHCRRHOIIICIOH var0, Callable<T> var1, final BlockingQueue<Future<T>> var2
   ) {
      final CICRCCRIICCIIOHIIOHOCRRIHCOCHI var3 = var0.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      var3.addListener(new Runnable() {
         @Override
         public void run() {
            var2.add(var3);
         }
      }, directExecutor());
      return var3;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static ThreadFactory platformThreadFactory() {
      if (!isAppEngineWithApiClasses()) {
         return Executors.defaultThreadFactory();
      } else {
         try {
            return (ThreadFactory)Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory").invoke(null);
         } catch (IllegalAccessException var1) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var1);
         } catch (ClassNotFoundException var2) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var2);
         } catch (NoSuchMethodException var3) {
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", var3);
         } catch (InvocationTargetException var4) {
            throw com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHOIHCCHCHHOHRIIHHHIIRICOCICHO.propagate(
               var4.getCause()
            );
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static boolean isAppEngineWithApiClasses() {
      if (System.getProperty("com.google.appengine.runtime.environment") == null) {
         return false;
      } else {
         try {
            Class.forName("com.google.appengine.api.utils.SystemProperty");
         } catch (ClassNotFoundException var5) {
            return false;
         }

         try {
            return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment").invoke(null) != null;
         } catch (ClassNotFoundException var1) {
            return false;
         } catch (InvocationTargetException var2) {
            return false;
         } catch (IllegalAccessException var3) {
            return false;
         } catch (NoSuchMethodException var4) {
            return false;
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static Thread newThread(String var0, Runnable var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Thread var2 = platformThreadFactory().newThread(var1);

      try {
         var2.setName(var0);
      } catch (SecurityException var4) {
      }

      return var2;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static Executor RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final Executor var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new Executor() {
         @Override
         public void execute(Runnable var1x) {
            var0.execute(CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var1));
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static ExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ExecutorService var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new CRIRHRHCOICCOHCOHORIRRIHRHIIHO(var0) {
         @Override
         protected <T> Callable<T> wrapTask(Callable<T> var1x) {
            return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var1);
         }

         @Override
         protected Runnable wrapTask(Runnable var1x) {
            return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var1);
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   static ScheduledExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ScheduledExecutorService var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return new HHROIIORHHIIOIOIRCRRROCRHCHICH(var0) {
         @Override
         protected <T> Callable<T> wrapTask(Callable<T> var1x) {
            return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var1);
         }

         @Override
         protected Runnable wrapTask(Runnable var1x) {
            return CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var1);
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean shutdownAndAwaitTermination(ExecutorService var0, Duration var1) {
      return shutdownAndAwaitTermination(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean shutdownAndAwaitTermination(ExecutorService var0, long var1, TimeUnit var3) {
      long var4 = var3.toNanos(var1) / 2L;
      var0.shutdown();

      try {
         if (!var0.awaitTermination(var4, TimeUnit.NANOSECONDS)) {
            var0.shutdownNow();
            var0.awaitTermination(var4, TimeUnit.NANOSECONDS);
         }
      } catch (InterruptedException var7) {
         Thread.currentThread().interrupt();
         var0.shutdownNow();
      }

      return var0.isTerminated();
   }

   static Executor RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final Executor var0,
      final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI<?> var1
   ) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      return var0 == directExecutor() ? var0 : new Executor() {
         boolean thrownFromDelegate = true;

         @Override
         public void execute(final Runnable var1x) {
            try {
               var0.execute(new Runnable() {
                  @Override
                  public void run() {
                     thrownFromDelegate = false;
                     var1x.run();
                  }

                  @Override
                  public String toString() {
                     return var1x.toString();
                  }
               });
            } catch (RejectedExecutionException var3) {
               if (this.thrownFromDelegate) {
                  var1.setException(var3);
               }
            }
         }
      };
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH
      extends RIOIRIHCHROIIIOOROCHIHCCHIHIIC.ORHIICHHOORORCHROCCICIIICCRHHI
      implements IROIOHIOOCRRCROHIRIOHIRRRRHCRI {
      final ScheduledExecutorService HHIOIIOHHRCHCCHICICRIIOHIOIOOR;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(ScheduledExecutorService var1) {
         super(var1);
         this.HHIOIIOHHRCHCCHICICRIIOHIOIOOR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public IHHIHHCRHRRICOORHOOHRIHRHICRRH<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runnable var1, long var2, TimeUnit var4) {
         IORHHOIRIROCHCOHORCOIIHIHCICCR var5 = IORHHOIRIROCHCOHORCOIIHIHCICCR.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, null);
         ScheduledFuture var6 = this.HHIOIIOHHRCHCCHICICRIIOHIOIOOR.schedule(var5, var2, var4);
         return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var6);
      }

      @Override
      public <V> IHHIHHCRHRRICOORHOOHRIHRHICRRH<V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Callable<V> var1, long var2, TimeUnit var4) {
         IORHHOIRIROCHCOHORCOIIHIHCICCR var5 = IORHHOIRIROCHCOHORCOIIHIHCICCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
         ScheduledFuture var6 = this.HHIOIIOHHRCHCCHICICRIIOHIOIOOR.schedule(var5, var2, var4);
         return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var5, var6);
      }

      @Override
      public IHHIHHCRHRRICOORHOOHRIHRHICRRH<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runnable var1, long var2, long var4, TimeUnit var6) {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1
         );
         ScheduledFuture var8 = this.HHIOIIOHHRCHCCHICICRIIOHIOIOOR.scheduleAtFixedRate(var7, var2, var4, var6);
         return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var7, var8);
      }

      @Override
      public IHHIHHCRHRRICOORHOOHRIHRHICRRH<?> OROIHROHIRIOOOCCICOOOICHRCOCHI(Runnable var1, long var2, long var4, TimeUnit var6) {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1
         );
         ScheduledFuture var8 = this.HHIOIIOHHRCHCCHICICRIIOHIOIOOR.scheduleWithFixedDelay(var7, var2, var4, var6);
         return new RIOIRIHCHROIIIOOROCHIHCCHIHIIC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var7, var8);
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI
         extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH<Void>
         implements Runnable {
         private final Runnable IHHHIRICCRHCIHIICRIICCIOCIOIHC;

         public OROIHROHIRIOOOCCICOOOICHRCOCHI(Runnable var1) {
            this.IHHHIRICCRHCIHIICRIICCIOCIOIHC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            );
         }

         @Override
         public void run() {
            try {
               this.IHHHIRICCRHCIHIICRIICCIOCIOIHC.run();
            } catch (Throwable var2) {
               this.setException(var2);
               throw com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHOIHCCHCHHOHRIIHHHIIRICOCICHO.propagate(
                  var2
               );
            }
         }
      }

      private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>
         extends IIHCRRRORCCHCOCRHOIHICRHROHRHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR<V>
         implements IHHIHHCRHRRICOORHOOHRIHRHICRRH<V> {
         private final ScheduledFuture<?> CIHHOCHCRICIRHIOIIOCIORHHCHRRI;

         public RHCIRCIHHHIORORHORCHCOIHCRHRHR(CICRCCRIICCIIOHIIOHOCRRIHCOCHI<V> var1, ScheduledFuture<?> var2) {
            super(var1);
            this.CIHHOCHCRICIRHIOIIOCIORHHCHRRI = var2;
         }

         @Override
         public boolean cancel(boolean var1) {
            boolean var2 = super.cancel(var1);
            if (var2) {
               this.CIHHOCHCRICIRHIOIIOCIORHHCHRRI.cancel(var1);
            }

            return var2;
         }

         @Override
         public long getDelay(TimeUnit var1) {
            return this.CIHHOCHCRICIRHIOIIOCIORHHCHRRI.getDelay(var1);
         }

         public int compareTo(Delayed var1) {
            return this.CIHHOCHCRICIRHIOIIOCIORHHCHRRI.compareTo(var1);
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static class ORHIICHHOORORCHROCCICIIICCRHHI extends CCCRIROROCORHRRIIOCIOHRCROIOHH {
      private final ExecutorService ORCHHHOHHHHRIOHORRIICCCHCCIIIH;

      ORHIICHHOORORCHROCCICIIICCRHHI(ExecutorService var1) {
         this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public final boolean awaitTermination(long var1, TimeUnit var3) {
         return this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.awaitTermination(var1, var3);
      }

      @Override
      public final boolean isShutdown() {
         return this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.isShutdown();
      }

      @Override
      public final boolean isTerminated() {
         return this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.isTerminated();
      }

      @Override
      public final void shutdown() {
         this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.shutdown();
      }

      @Override
      public final List<Runnable> shutdownNow() {
         return this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.shutdownNow();
      }

      @Override
      public final void execute(Runnable var1) {
         this.ORCHHHOHHHHRIOHORRIICCCHCCIIIH.execute(var1);
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI extends CCCRIROROCORHRRIIOCIOHRCROIOHH {
      private final Object IHCCROCOIHIHORRRHHOHIRICHCIROC = new Object();
      @GuardedBy("lock")
      private int runningTasks = 0;
      @GuardedBy("lock")
      private boolean shutdown = false;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      @Override
      public void execute(Runnable var1) {
         this.startTask();

         try {
            var1.run();
         } finally {
            this.endTask();
         }
      }

      @Override
      public boolean isShutdown() {
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            return this.shutdown;
         }
      }

      @Override
      public void shutdown() {
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            this.shutdown = true;
            if (this.runningTasks == 0) {
               this.IHCCROCOIHIHORRRHHOHIRICHCIROC.notifyAll();
            }
         }
      }

      @Override
      public List<Runnable> shutdownNow() {
         this.shutdown();
         return Collections.emptyList();
      }

      @Override
      public boolean isTerminated() {
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            return this.shutdown && this.runningTasks == 0;
         }
      }

      @Override
      public boolean awaitTermination(long var1, TimeUnit var3) {
         long var4 = var3.toNanos(var1);
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            while (!this.shutdown || this.runningTasks != 0) {
               if (var4 <= 0L) {
                  return false;
               }

               long var7 = System.nanoTime();
               TimeUnit.NANOSECONDS.timedWait(this.IHCCROCOIHIHORRRHHOHIRICHCIROC, var4);
               var4 -= System.nanoTime() - var7;
            }

            return true;
         }
      }

      private void startTask() {
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            if (this.shutdown) {
               throw new RejectedExecutionException("Executor already shutdown");
            } else {
               this.runningTasks++;
            }
         }
      }

      private void endTask() {
         synchronized (this.IHCCROCOIHIHORRRHHOHIRICHCIROC) {
            int var2 = --this.runningTasks;
            if (var2 == 0) {
               this.IHCCROCOIHIHORRRHHOHIRICHCIROC.notifyAll();
            }
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      final ExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(ThreadPoolExecutor var1, long var2, TimeUnit var4) {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.useDaemonThreadFactory(var1);
         ExecutorService var5 = Executors.unconfigurableExecutorService(var1);
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((ExecutorService)var1, var2, var4);
         return var5;
      }

      final ExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(ThreadPoolExecutor var1) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, 120L, TimeUnit.SECONDS);
      }

      final ScheduledExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(ScheduledThreadPoolExecutor var1, long var2, TimeUnit var4) {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.useDaemonThreadFactory(var1);
         ScheduledExecutorService var5 = Executors.unconfigurableScheduledExecutorService(var1);
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((ExecutorService)var1, var2, var4);
         return var5;
      }

      final ScheduledExecutorService RHCIRCIHHHIORORHORCHCOIHCRHRHR(ScheduledThreadPoolExecutor var1) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, 120L, TimeUnit.SECONDS);
      }

      final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(final ExecutorService var1, final long var2, final TimeUnit var4) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var4
         );
         this.addShutdownHook(RIOIRIHCHROIIIOOROCHIHCCHIHIIC.newThread("DelayedShutdownHook-for-" + var1, new Runnable() {
            @Override
            public void run() {
               try {
                  var1.shutdown();
                  var1.awaitTermination(var2, var4);
               } catch (InterruptedException var2x) {
               }
            }
         }));
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
      void addShutdownHook(Thread var1) {
         Runtime.getRuntime().addShutdownHook(var1);
      }
   }
}
