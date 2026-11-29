package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class OIICHOCICCIICIIOIHCCORIRCCRCHO {
   private final OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR HRIRRCROIOIIROIRRCHRHOCORHOHCR;
   @Nullable
   private volatile Object mutexDoNotUseDirectly;

   public static OIICHOCICCIICIIOIHCCORIRCCRCHO RIHIRIIHIOOROCRHOOCOOHHRRROROO(double var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROCRCIIRIOOCRCRRRRHHRIOOCIORRO());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static OIICHOCICCIICIIOIHCCORIRCCRCHO RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var0, OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
      OIOHOIHIOIHOOIRCICHCHROCIHIHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = new OIOHOIHIOIHOOIRCICHCHROCIHIHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, 1.0);
      var3.HORHHCHCCIHRCRHOICIHRHHRHORHOI(var0);
      return var3;
   }

   public static OIICHOCICCIICIIOIHCCORIRCCRCHO RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var0, Duration var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public static OIICHOCICCIICIIOIHCCORIRCCRCHO RHCIRCIHHHIORORHORCHCOIHCRHRHR(double var0, long var2, TimeUnit var4) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 >= 0L, "warmupPeriod must not be negative: %s", var2
      );
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var2, var4, 3.0, OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROCRCIIRIOOCRCRRRRHHRIOOCIORRO()
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static OIICHOCICCIICIIOIHCCORIRCCRCHO RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      double var0, long var2, TimeUnit var4, double var5, OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7
   ) {
      OIOHOIHIOIHOOIRCICHCHROCIHIHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = new OIOHOIHIOIHOOIRCICHCHROCIHIHCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var7, var2, var4, var5
      );
      var8.HORHHCHCCIHRCRHOICIHRHHRHORHOI(var0);
      return var8;
   }

   private Object mutex() {
      Object var1 = this.mutexDoNotUseDirectly;
      if (var1 == null) {
         synchronized (this) {
            var1 = this.mutexDoNotUseDirectly;
            if (var1 == null) {
               this.mutexDoNotUseDirectly = var1 = new Object();
            }
         }
      }

      return var1;
   }

   OIICHOCICCIICIIOIHCCORIRCCRCHO(OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.HRIRRCROIOIIROIRRCHRHOCORHOHCR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   public final void HORHHCHCCIHRCRHOICIHRHHRHORHOI(double var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 > 0.0 && !Double.isNaN(var1), "rate must be positive"
      );
      synchronized (this.mutex()) {
         this.doSetRate(var1, this.HRIRRCROIOIIROIRRCHRHOCORHOHCR.readMicros());
      }
   }

   abstract void doSetRate(double var1, long var3);

   public final double ORORRHRHOOIHICRHHRIIHOCIHOCCIR() {
      synchronized (this.mutex()) {
         return this.doGetRate();
      }
   }

   abstract double doGetRate();

   @CanIgnoreReturnValue
   public double acquire() {
      return this.acquire(1);
   }

   @CanIgnoreReturnValue
   public double acquire(int var1) {
      long var2 = this.HOCICHIRIHHHHCCCRIOCRCIHHOHIRI(var1);
      this.HRIRRCROIOIIROIRRCHRHOCORHOHCR.sleepMicrosUninterruptibly(var2);
      return 1.0 * (double)var2 / (double)TimeUnit.SECONDS.toMicros(1L);
   }

   final long HOCICHIRIHHHHCCCRIOCRCIHHOHIRI(int var1) {
      checkPermits(var1);
      synchronized (this.mutex()) {
         return this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1, this.HRIRRCROIOIIROIRRCHRHOCORHOHCR.readMicros());
      }
   }

   public boolean tryAcquire(Duration var1) {
      return this.tryAcquire(1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   public boolean tryAcquire(long var1, TimeUnit var3) {
      return this.tryAcquire(1, var1, var3);
   }

   public boolean tryAcquire(int var1) {
      return this.tryAcquire(var1, 0L, TimeUnit.MICROSECONDS);
   }

   public boolean tryAcquire() {
      return this.tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
   }

   public boolean tryAcquire(int var1, Duration var2) {
      return this.tryAcquire(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean tryAcquire(int var1, long var2, TimeUnit var4) {
      long var5 = Math.max(var4.toMicros(var2), 0L);
      checkPermits(var1);
      long var7;
      synchronized (this.mutex()) {
         long var10 = this.HRIRRCROIOIIROIRRCHRHOCORHOHCR.readMicros();
         if (!this.canAcquire(var10, var5)) {
            return false;
         }

         var7 = this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1, var10);
      }

      this.HRIRRCROIOIIROIRRCHRHOCORHOHCR.sleepMicrosUninterruptibly(var7);
      return true;
   }

   private boolean canAcquire(long var1, long var3) {
      return this.queryEarliestAvailable(var1) - var3 <= var1;
   }

   final long RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var1, long var2) {
      long var4 = this.reserveEarliestAvailable(var1, var2);
      return Math.max(var4 - var2, 0L);
   }

   abstract long queryEarliestAvailable(long var1);

   abstract long reserveEarliestAvailable(int var1, long var2);

   @Override
   public String toString() {
      return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", this.ORORRHRHOOIHICRHHRIIHOCIHOCCIR());
   }

   private static void checkPermits(int var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var0 > 0, "Requested permits (%s) must be positive", var0
      );
   }

   abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      protected abstract long readMicros();

      protected abstract void sleepMicrosUninterruptibly(long var1);

      public static OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR ROCRCIIRIOOCRCRRRRHHRIOOCIORRO() {
         return new OIICHOCICCIICIIOIHCCORIRCCRCHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
            final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HICIOHHOROCHOCRHOHCCHHOCCIHOHO RCORIOCIRCHCHCRIOOOHIHOIOCICOI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HICIOHHOROCHOCRHOHCCHHOCCIHOHO.CHCROICCRCIIHIRCHHIHRIHCRIRHRI();

            @Override
            protected long readMicros() {
               return this.RCORIOCIRCHCHCRIOOOHIHOIOCICOI.elapsed(TimeUnit.MICROSECONDS);
            }

            @Override
            protected void sleepMicrosUninterruptibly(long var1) {
               if (var1 > 0L) {
                  IHORIHCCRHIIROCRHRICIOCIROOOCC.sleepUninterruptibly(var1, TimeUnit.MICROSECONDS);
               }
            }
         };
      }
   }
}
