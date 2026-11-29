package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.time.Duration;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI implements ICIRHCHCHORORCROCRHROHHCHHOCHR {
   private static final Logger IIORHCIHOIICHRHRCHHRHOICHRIIIC = Logger.getLogger(RCOORCCHCORROOCRICIICHHOIOROOI.class.getName());
   private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HOIIIOOIICRRHRRCOOIHHIIHHORCCO = new RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH();

   protected RCOORCCHCORROOCRICIICHHOIOROOI() {
   }

   protected abstract void runOneIteration();

   protected void startUp() {
   }

   protected void shutDown() {
   }

   protected abstract RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI RHCRHIOHORRCORRROIHRRCRCCCCCRR();

   protected ScheduledExecutorService executor() {
      class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ThreadFactory {
         @Override
         public Thread newThread(Runnable var1) {
            return RIOIRIHCHROIIIOOROCHIHCCHIHIIC.newThread(RCOORCCHCORROOCRICIICHHOIOROOI.this.serviceName(), var1);
         }
      }

      final ScheduledExecutorService var1 = Executors.newSingleThreadScheduledExecutor(new RHCIRCIHHHIORORHORCHCOIHCRHRHR());
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new ICIRHCHCHORORCROCRHROHHCHHOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         @Override
         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1x) {
            var1.shutdown();
         }

         @Override
         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1x, Throwable var2) {
            var1.shutdown();
         }
      }, RIOIRIHCHROIIIOOROCHIHCCHIHIIC.directExecutor());
      return var1;
   }

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   @Override
   public String toString() {
      return this.serviceName() + " [" + this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC() + "]";
   }

   @Override
   public final boolean isRunning() {
      return this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.isRunning();
   }

   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI OOHIIIOCOOHRCRCRORCRRHIHICOCHC() {
      return this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.OOHIIIOCOOHRCRCRORCRRHIHICOCHC();
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Executor var2) {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   @Override
   public final Throwable failureCause() {
      return this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.failureCause();
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR CCHHHRHCROCCOROOOOCOHCCRRCHIRO() {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.CCHHHRHCROCCOROOOOCOHCCRRCHIRO();
      return this;
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR RCHICOCRHRRIIOIIOCHOROHIRCCCRH() {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.RCHICOCRHRRIIOIIOCHOROHIRCCCRH();
      return this;
   }

   @Override
   public final void awaitRunning() {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.awaitRunning();
   }

   @Override
   public final void awaitRunning(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitRunning(var1);
   }

   @Override
   public final void awaitRunning(long var1, TimeUnit var3) {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.awaitRunning(var1, var3);
   }

   @Override
   public final void awaitTerminated() {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.awaitTerminated();
   }

   @Override
   public final void awaitTerminated(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitTerminated(var1);
   }

   @Override
   public final void awaitTerminated(long var1, TimeUnit var3) {
      this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO.awaitTerminated(var1, var3);
   }

   private final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      @Nullable
      private volatile Future<?> runningTask;
      @Nullable
      private volatile ScheduledExecutorService executorService;
      private final ReentrantLock HOIRCHCHOHCROCCOIOHIICOHIOOOHR = new ReentrantLock();
      private final Runnable RIOCIICOCHRORIHRIHIIHHICCOIIHI = new RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      }

      @Override
      protected final void doStart() {
         this.executorService = RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            RCOORCCHCORROOCRICIICHHOIOROOI.this.executor(),
            new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String>(
               
            ) {
               public String get() {
                  return RCOORCCHCORROOCRICIICHHOIOROOI.this.serviceName() + " " + CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC();
               }
            }
         );
         this.executorService
            .execute(
               new Runnable() {
                  @Override
                  public void run() {
                     CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.lock();

                     try {
                        RCOORCCHCORROOCRICIICHHOIOROOI.this.startUp();
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.runningTask = RCOORCCHCORROOCRICIICHHOIOROOI.this.RHCRHIOHORRCORRROIHRRCRCCCCCRR()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              RCOORCCHCORROOCRICIICHHOIOROOI.this.HOIIIOOIICRRHRRCOOIHHIIHHORCCO,
                              CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.executorService,
                              CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.RIOCIICOCHRORIHRIHIIHHICCOIIHI
                           );
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.IOHCRIHOOCCRRRRRHHOIRIRHROHCRO();
                     } catch (Throwable var5) {
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var5);
                        if (CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.runningTask != null) {
                           CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.runningTask.cancel(false);
                        }
                     } finally {
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.unlock();
                     }
                  }
               }
            );
      }

      @Override
      protected final void doStop() {
         this.runningTask.cancel(false);
         this.executorService
            .execute(
               new Runnable() {
                  @Override
                  public void run() {
                     try {
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.lock();

                        label42: {
                           try {
                              if (CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC()
                                 == ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.STOPPING) {
                                 RCOORCCHCORROOCRICIICHHOIOROOI.this.shutDown();
                                 break label42;
                              }
                           } finally {
                              CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.unlock();
                           }

                           return;
                        }

                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.RHOCOIIOROOCORHHROOHCIOIICRIOR();
                     } catch (Throwable var5) {
                        CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var5);
                     }
                  }
               }
            );
      }

      @Override
      public String toString() {
         return RCOORCCHCORROOCRICIICHHOIOROOI.this.toString();
      }

      class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Runnable {
         @Override
         public void run() {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.lock();

            try {
               if (!CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.runningTask.isCancelled()) {
                  RCOORCCHCORROOCRICIICHHOIOROOI.this.runOneIteration();
                  return;
               }
            } catch (Throwable var8) {
               try {
                  RCOORCCHCORROOCRICIICHHOIOROOI.this.shutDown();
               } catch (Exception var7) {
                  RCOORCCHCORROOCRICIICHHOIOROOI.IIORHCIHOIICHRHRCHHRHOICHRIIIC
                     .log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable)var7);
               }

               CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var8);
               CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.runningTask.cancel(false);
               return;
            } finally {
               CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.HOIRCHCHOHCROCCOIOHIICOHIOOOHR.unlock();
            }
         }
      }
   }

   public abstract static class ORHIICHHOORORCHROCCICIIICCRHHI {
      public static RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI OROIHROHIRIOOOCCICOOOICHRCOCHI(Duration var0, Duration var1) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var0), IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS
         );
      }

      public static RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         final long var0, final long var2, final TimeUnit var4
      ) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var4
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 > 0L, "delay must be > 0, found %s", var2
         );
         return new RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI() {
            @Override
            public Future<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, ScheduledExecutorService var2x, Runnable var3) {
               return var2x.scheduleWithFixedDelay(var3, var0, var2, var4);
            }
         };
      }

      public static RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI ORHIICHHOORORCHROCCICIIICCRHHI(Duration var0, Duration var1) {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI(
            IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var0), IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS
         );
      }

      public static RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
         final long var0, final long var2, final TimeUnit var4
      ) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var4
         );
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            var2 > 0L, "period must be > 0, found %s", var2
         );
         return new RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI() {
            @Override
            public Future<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, ScheduledExecutorService var2x, Runnable var3) {
               return var2x.scheduleAtFixedRate(var3, var0, var2, var4);
            }
         };
      }

      abstract Future<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, ScheduledExecutorService var2, Runnable var3);

      private ORHIICHHOORORCHROCCICIIICCRHHI() {
      }
   }

   public abstract static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI {
      @Override
      final Future<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, ScheduledExecutorService var2, Runnable var3) {
         RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = new RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, var2, var3
         );
         var4.reschedule();
         return var4;
      }

      protected abstract RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI HHIORIOCCOHHICRHIOHOCIORHHCHCO();

      protected static final class OROIHROHIRIOOOCCICOOOICHRCOCHI {
         private final long HOHRRRRORCOOOCCRHRHORHCHOIRRRC;
         private final TimeUnit CHHHCOOICOIIICCCCOIIIHOOCIOIRC;

         public OROIHROHIRIOOOCCICOOOICHRCOCHI(long var1, TimeUnit var3) {
            this.HOHRRRRORCOOOCCRHRHORHCHOIRRRC = var1;
            this.CHHHCOOICOIIICCCCOIIIHOOCIOIRC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var3
            );
         }
      }

      private class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<Void> implements Callable<Void> {
         private final Runnable OHOCIORICHCOOOORRHOHOHHHHHRROO;
         private final ScheduledExecutorService RICOHIICIOCCHICIHCORRIHRIRIRCC;
         private final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR IHOHCOCIIOOIOCHIHIOCRRRIHOCRHO;
         private final ReentrantLock HIIOOCCOCIHRIOCOOOIOIHCCORIHOO = new ReentrantLock();
         @GuardedBy("lock")
         @Nullable
         private Future<Void> currentFuture;

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2, ScheduledExecutorService var3, Runnable var4) {
            this.OHOCIORICHCOOOORRHOHOHHHHHRROO = var4;
            this.RICOHIICIOCCHICIHCORRIHRIRIRCC = var3;
            this.IHOHCOCIIOOIOCHIHIOCRRRIHOCRHO = var2;
         }

         public Void call() {
            this.OHOCIORICHCOOOORRHOHOHHHHHRROO.run();
            this.reschedule();
            return null;
         }

         public void reschedule() {
            RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1;
            try {
               var1 = OROIHROHIRIOOOCCICOOOICHRCOCHI.this.HHIORIOCCOHHICRHIOHOCIORHHCHCO();
            } catch (Throwable var8) {
               this.IHOHCOCIIOOIOCHIHIOCRRRIHOCRHO.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var8);
               return;
            }

            Throwable var2 = null;
            this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.lock();

            try {
               if (this.currentFuture == null || !this.currentFuture.isCancelled()) {
                  this.currentFuture = this.RICOHIICIOCCHICIHCORRIHRIRIRCC
                     .schedule(this, var1.HOHRRRRORCOOOCCRHRHORHCHOIRRRC, var1.CHHHCOOICOIIICCCCOIIIHOOCIOIRC);
               }
            } catch (Throwable var9) {
               var2 = var9;
            } finally {
               this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.unlock();
            }

            if (var2 != null) {
               this.IHOHCOCIIOOIOCHIHIOCRRRIHOCRHO.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var2);
            }
         }

         @Override
         public boolean cancel(boolean var1) {
            this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.lock();

            boolean var2;
            try {
               var2 = this.currentFuture.cancel(var1);
            } finally {
               this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.unlock();
            }

            return var2;
         }

         @Override
         public boolean isCancelled() {
            this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.lock();

            boolean var1;
            try {
               var1 = this.currentFuture.isCancelled();
            } finally {
               this.HIIOOCCOCIHRIOCOOOIOIHCCORIHOO.unlock();
            }

            return var1;
         }

         @Override
         protected Future<Void> delegate() {
            throw new UnsupportedOperationException("Only cancel and isCancelled is supported by this future");
         }
      }
   }
}
