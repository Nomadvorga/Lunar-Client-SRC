package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.time.Duration;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class IHORIHCCRHIIROCRHRICIOCIROOOCC {
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void awaitUninterruptibly(CountDownLatch var0) {
      boolean var1 = false;

      try {
         while (true) {
            try {
               var0.await();
               return;
            } catch (InterruptedException var6) {
               var1 = true;
            }
         }
      } finally {
         if (var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static boolean awaitUninterruptibly(CountDownLatch var0, Duration var1) {
      return awaitUninterruptibly(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean awaitUninterruptibly(CountDownLatch var0, long var1, TimeUnit var3) {
      boolean var4 = false;

      try {
         long var5 = var3.toNanos(var1);
         long var7 = System.nanoTime() + var5;

         while (true) {
            try {
               return var0.await(var5, TimeUnit.NANOSECONDS);
            } catch (InterruptedException var13) {
               var4 = true;
               var5 = var7 - System.nanoTime();
            }
         }
      } finally {
         if (var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static boolean awaitUninterruptibly(Condition var0, Duration var1) {
      return awaitUninterruptibly(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean awaitUninterruptibly(Condition var0, long var1, TimeUnit var3) {
      boolean var4 = false;

      try {
         long var5 = var3.toNanos(var1);
         long var7 = System.nanoTime() + var5;

         while (true) {
            try {
               return var0.await(var5, TimeUnit.NANOSECONDS);
            } catch (InterruptedException var13) {
               var4 = true;
               var5 = var7 - System.nanoTime();
            }
         }
      } finally {
         if (var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void joinUninterruptibly(Thread var0) {
      boolean var1 = false;

      try {
         while (true) {
            try {
               var0.join();
               return;
            } catch (InterruptedException var6) {
               var1 = true;
            }
         }
      } finally {
         if (var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static void joinUninterruptibly(Thread var0, Duration var1) {
      joinUninterruptibly(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void joinUninterruptibly(Thread var0, long var1, TimeUnit var3) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      boolean var4 = false;

      try {
         long var5 = var3.toNanos(var1);
         long var7 = System.nanoTime() + var5;

         while (true) {
            try {
               TimeUnit.NANOSECONDS.timedJoin(var0, var5);
               return;
            } catch (InterruptedException var13) {
               var4 = true;
               var5 = var7 - System.nanoTime();
            }
         }
      } finally {
         if (var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @CanIgnoreReturnValue
   public static <V> V getUninterruptibly(Future<V> var0) {
      boolean var1 = false;

      try {
         while (true) {
            try {
               return (V)var0.get();
            } catch (InterruptedException var6) {
               var1 = true;
            }
         }
      } finally {
         if (var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <V> V getUninterruptibly(Future<V> var0, Duration var1) {
      return getUninterruptibly(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @CanIgnoreReturnValue
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <V> V getUninterruptibly(Future<V> var0, long var1, TimeUnit var3) {
      boolean var4 = false;

      try {
         long var5 = var3.toNanos(var1);
         long var7 = System.nanoTime() + var5;

         while (true) {
            try {
               return (V)var0.get(var5, TimeUnit.NANOSECONDS);
            } catch (InterruptedException var13) {
               var4 = true;
               var5 = var7 - System.nanoTime();
            }
         }
      } finally {
         if (var4) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> E takeUninterruptibly(BlockingQueue<E> var0) {
      boolean var1 = false;

      try {
         while (true) {
            try {
               return (E)var0.take();
            } catch (InterruptedException var6) {
               var1 = true;
            }
         }
      } finally {
         if (var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static <E> void putUninterruptibly(BlockingQueue<E> var0, E var1) {
      boolean var2 = false;

      try {
         while (true) {
            try {
               var0.put(var1);
               return;
            } catch (InterruptedException var7) {
               var2 = true;
            }
         }
      } finally {
         if (var2) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static void sleepUninterruptibly(Duration var0) {
      sleepUninterruptibly(IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var0), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static void sleepUninterruptibly(long var0, TimeUnit var2) {
      boolean var3 = false;

      try {
         long var4 = var2.toNanos(var0);
         long var6 = System.nanoTime() + var4;

         while (true) {
            try {
               TimeUnit.NANOSECONDS.sleep(var4);
               return;
            } catch (InterruptedException var12) {
               var3 = true;
               var4 = var6 - System.nanoTime();
            }
         }
      } finally {
         if (var3) {
            Thread.currentThread().interrupt();
         }
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static boolean tryAcquireUninterruptibly(Semaphore var0, Duration var1) {
      return tryAcquireUninterruptibly(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean tryAcquireUninterruptibly(Semaphore var0, long var1, TimeUnit var3) {
      return tryAcquireUninterruptibly(var0, 1, var1, var3);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static boolean tryAcquireUninterruptibly(Semaphore var0, int var1, Duration var2) {
      return tryAcquireUninterruptibly(var0, var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static boolean tryAcquireUninterruptibly(Semaphore var0, int var1, long var2, TimeUnit var4) {
      boolean var5 = false;

      try {
         long var6 = var4.toNanos(var2);
         long var8 = System.nanoTime() + var6;

         while (true) {
            try {
               return var0.tryAcquire(var1, var6, TimeUnit.NANOSECONDS);
            } catch (InterruptedException var14) {
               var5 = true;
               var6 = var8 - System.nanoTime();
            }
         }
      } finally {
         if (var5) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private IHORIHCCRHIIROCRHRICIOCIROOOCC() {
   }
}
