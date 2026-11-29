package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BooleanSupplier;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class RIRRCOCOICORRICCOHICCIORRCHOCO {
   private final boolean IHRIICIICIRRIIRHCCHOHIHICRIORO;
   private final ReentrantLock RIOCIIHHHCICRHOHORCRCRROHCIIII;
   @GuardedBy("lock")
   private RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR RIOHOOICROHOHIHCCRIHCCCOORHCCC = null;

   public RIRRCOCOICORRICCOHICCIORRCHOCO() {
      this(false);
   }

   public RIRRCOCOICORRICCOHICCIORRCHOCO(boolean var1) {
      this.IHRIICIICIRRIIRHCCHOHIHICRIORO = var1;
      this.RIOCIIHHHCICRHOHORCRCRROHCIIII = new ReentrantLock(var1);
   }

   public RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(final BooleanSupplier var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "isSatisfied"
      );
      return new RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this) {
         @Override
         public boolean isSatisfied() {
            return var1.getAsBoolean();
         }
      };
   }

   public void enter() {
      this.RIOCIIHHHCICRHOHORCRCRROHCIIII.lock();
   }

   public boolean enter(Duration var1) {
      return this.enter(IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   public boolean enter(long var1, TimeUnit var3) {
      long var4 = toSafeNanos(var1, var3);
      ReentrantLock var6 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
      if (!this.IHRIICIICIRRIIRHCCHOHIHICRIORO && var6.tryLock()) {
         return true;
      } else {
         boolean var7 = Thread.interrupted();

         try {
            long var8 = System.nanoTime();
            long var10 = var4;

            while (true) {
               try {
                  return var6.tryLock(var10, TimeUnit.NANOSECONDS);
               } catch (InterruptedException var16) {
                  var7 = true;
                  var10 = remainingNanos(var8, var4);
               }
            }
         } finally {
            if (var7) {
               Thread.currentThread().interrupt();
            }
         }
      }
   }

   public void enterInterruptibly() {
      this.RIOCIIHHHCICRHOHORCRCRROHCIIII.lockInterruptibly();
   }

   public boolean enterInterruptibly(Duration var1) {
      return this.enterInterruptibly(IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   public boolean enterInterruptibly(long var1, TimeUnit var3) {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.tryLock(var1, var3);
   }

   public boolean tryEnter() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.tryLock();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var2 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         boolean var3 = var2.isHeldByCurrentThread();
         var2.lockInterruptibly();
         boolean var4 = false;

         try {
            if (!var1.isSatisfied()) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
            }

            var4 = true;
         } finally {
            if (!var4) {
               this.leave();
            }
         }
      }
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      long var5 = toSafeNanos(var2, var4);
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var7;
         boolean var8;
         long var9;
         label186: {
            var7 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
            var8 = var7.isHeldByCurrentThread();
            var9 = 0L;
            if (!this.IHRIICIICIRRIIRHCCHOHIHICRIORO) {
               if (Thread.interrupted()) {
                  throw new InterruptedException();
               }

               if (var7.tryLock()) {
                  break label186;
               }
            }

            var9 = initNanoTime(var5);
            if (!var7.tryLock(var2, var4)) {
               return false;
            }
         }

         boolean var11 = false;
         boolean var12 = true;

         boolean var13;
         try {
            var11 = var1.isSatisfied() || this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var9 == 0L ? var5 : remainingNanos(var9, var5), var8);
            var12 = false;
            var13 = var11;
         } finally {
            if (!var11) {
               try {
                  if (var12 && !var8) {
                     this.signalNextWaiter();
                  }
               } finally {
                  var7.unlock();
               }
            }
         }

         return var13;
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var2 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         boolean var3 = var2.isHeldByCurrentThread();
         var2.lock();
         boolean var4 = false;

         try {
            if (!var1.isSatisfied()) {
               this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var3);
            }

            var4 = true;
         } finally {
            if (!var4) {
               this.leave();
            }
         }
      }
   }

   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      long var5 = toSafeNanos(var2, var4);
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var7 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         long var8 = 0L;
         boolean var10 = var7.isHeldByCurrentThread();
         boolean var11 = Thread.interrupted();

         try {
            if (this.IHRIICIICIRRIIRHCCHOHIHICRIORO || !var7.tryLock()) {
               var8 = initNanoTime(var5);
               long var12 = var5;

               while (true) {
                  try {
                     if (!var7.tryLock(var12, TimeUnit.NANOSECONDS)) {
                        return false;
                     }
                     break;
                  } catch (InterruptedException var27) {
                     var11 = true;
                     var12 = remainingNanos(var8, var5);
                  }
               }
            }

            boolean var29 = false;

            try {
               while (true) {
                  try {
                     if (var1.isSatisfied()) {
                        var29 = true;
                     } else {
                        long var13;
                        if (var8 == 0L) {
                           var8 = initNanoTime(var5);
                           var13 = var5;
                        } else {
                           var13 = remainingNanos(var8, var5);
                        }

                        var29 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var13, var10);
                     }

                     return var29;
                  } catch (InterruptedException var25) {
                     var11 = true;
                     var10 = false;
                  }
               }
            } finally {
               if (!var29) {
                  var7.unlock();
               }
            }
         } finally {
            if (var11) {
               Thread.currentThread().interrupt();
            }
         }
      }
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var2 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         var2.lock();
         boolean var3 = false;

         boolean var4;
         try {
            var4 = var3 = var1.isSatisfied();
         } finally {
            if (!var3) {
               var2.unlock();
            }
         }

         return var4;
      }
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean ORHIICHHOORORCHROCCICIIICCRHHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else if (!this.enter(var2, var4)) {
         return false;
      } else {
         boolean var5 = false;

         boolean var6;
         try {
            var6 = var5 = var1.isSatisfied();
         } finally {
            if (!var5) {
               this.RIOCIIHHHCICRHOHORCRCRROHCIIII.unlock();
            }
         }

         return var6;
      }
   }

   public boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var2 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         var2.lockInterruptibly();
         boolean var3 = false;

         boolean var4;
         try {
            var4 = var3 = var1.isSatisfied();
         } finally {
            if (!var3) {
               var2.unlock();
            }
         }

         return var4;
      }
   }

   public boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean CIHOHRHCCIIHROIICOIICCHCHRHHOH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var5 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         if (!var5.tryLock(var2, var4)) {
            return false;
         } else {
            boolean var6 = false;

            boolean var7;
            try {
               var7 = var6 = var1.isSatisfied();
            } finally {
               if (!var6) {
                  var5.unlock();
               }
            }

            return var7;
         }
      }
   }

   public boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         ReentrantLock var2 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;
         if (!var2.tryLock()) {
            return false;
         } else {
            boolean var3 = false;

            boolean var4;
            try {
               var4 = var3 = var1.isSatisfied();
            } finally {
               if (!var3) {
                  var2.unlock();
               }
            }

            return var4;
         }
      }
   }

   public void RCOORCCHCORROOCRICIICHHOIOROOI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (!(var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO == this & this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isHeldByCurrentThread())) {
         throw new IllegalMonitorStateException();
      } else {
         if (!var1.isSatisfied()) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, true);
         }
      }
   }

   public boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean CCCRIROROCORHRRIIOCIOHRCROIOHH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      long var5 = toSafeNanos(var2, var4);
      if (!(var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO == this & this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isHeldByCurrentThread())) {
         throw new IllegalMonitorStateException();
      } else if (var1.isSatisfied()) {
         return true;
      } else if (Thread.interrupted()) {
         throw new InterruptedException();
      } else {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5, true);
      }
   }

   public void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (!(var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO == this & this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isHeldByCurrentThread())) {
         throw new IllegalMonitorStateException();
      } else {
         if (!var1.isSatisfied()) {
            this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, true);
         }
      }
   }

   public boolean RCOORCCHCORROOCRICIICHHOIOROOI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Duration var2) {
      return this.RCOORCCHCORROOCRICIICHHOIOROOI(var1, IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var2), TimeUnit.NANOSECONDS);
   }

   public boolean RCOORCCHCORROOCRICIICHHOIOROOI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, TimeUnit var4) {
      long var5 = toSafeNanos(var2, var4);
      if (!(var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO == this & this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isHeldByCurrentThread())) {
         throw new IllegalMonitorStateException();
      } else if (var1.isSatisfied()) {
         return true;
      } else {
         boolean var7 = true;
         long var8 = initNanoTime(var5);
         boolean var10 = Thread.interrupted();

         try {
            long var11 = var5;

            while (true) {
               try {
                  return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var11, var7);
               } catch (InterruptedException var18) {
                  var10 = true;
                  if (var1.isSatisfied()) {
                     return true;
                  }

                  var7 = false;
                  var11 = remainingNanos(var8, var5);
               }
            }
         } finally {
            if (var10) {
               Thread.currentThread().interrupt();
            }
         }
      }
   }

   public void leave() {
      ReentrantLock var1 = this.RIOCIIHHHCICRHOHORCRCRROHCIIII;

      try {
         if (var1.getHoldCount() == 1) {
            this.signalNextWaiter();
         }
      } finally {
         var1.unlock();
      }
   }

   public boolean isFair() {
      return this.IHRIICIICIRRIIRHCCHOHIHICRIORO;
   }

   public boolean isOccupied() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isLocked();
   }

   public boolean isOccupiedByCurrentThread() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.isHeldByCurrentThread();
   }

   public int getOccupiedDepth() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.getHoldCount();
   }

   public int getQueueLength() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.getQueueLength();
   }

   public boolean hasQueuedThreads() {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.hasQueuedThreads();
   }

   public boolean hasQueuedThread(Thread var1) {
      return this.RIOCIIHHHCICRHOHORCRCRROHCIIII.hasQueuedThread(var1);
   }

   public boolean CRRCORCHIOCRROCCCHRORCOORCCRCI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return this.OCHHHRRCORHOOIICIROCOCIORICCOH(var1) > 0;
   }

   public int OCHHHRRCORHOOIICIROCOCIORICCOH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (var1.HHOOHCIHICOHHRCIOICHRCOOHCORCO != this) {
         throw new IllegalMonitorStateException();
      } else {
         this.RIOCIIHHHCICRHOHORCRCRROHCIIII.lock();

         int var2;
         try {
            var2 = var1.waiterCount;
         } finally {
            this.RIOCIIHHHCICRHOHORCRCRROHCIIII.unlock();
         }

         return var2;
      }
   }

   private static long toSafeNanos(long var0, TimeUnit var2) {
      long var3 = var2.toNanos(var0);
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.constrainToRange(
         var3, 0L, 6917529027641081853L
      );
   }

   private static long initNanoTime(long var0) {
      if (var0 <= 0L) {
         return 0L;
      } else {
         long var2 = System.nanoTime();
         return var2 == 0L ? 1L : var2;
      }
   }

   private static long remainingNanos(long var0, long var2) {
      return var2 <= 0L ? 0L : var2 - (System.nanoTime() - var0);
   }

   @GuardedBy("lock")
   private void signalNextWaiter() {
      for (RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.RIOHOOICROHOHIHCCRIHCCCOORHCCC;
         var1 != null;
         var1 = var1.CCRIHCROOHRCOHOIHIRHIRIIHOIROO
      ) {
         if (this.CRROROCORRCIRRHIIORHICIRIHICIH(var1)) {
            var1.OIOICCOHCIOHHHOOHCOHIRICRRROOI.signal();
            break;
         }
      }
   }

   @GuardedBy("lock")
   private boolean CRROROCORRCIRRHIIORHICIRIHICIH(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      try {
         return var1.isSatisfied();
      } catch (Throwable var3) {
         this.signalAllWaiters();
         throw var3;
      }
   }

   @GuardedBy("lock")
   private void signalAllWaiters() {
      for (RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.RIOHOOICROHOHIHCCRIHCCCOORHCCC;
         var1 != null;
         var1 = var1.CCRIHCROOHRCOHOIHIRHIRIIHOIROO
      ) {
         var1.OIOICCOHCIOHHHOOHCOHIRICRRROOI.signalAll();
      }
   }

   @GuardedBy("lock")
   private void RORCHCRHRCIRHCHROIRCOCCICRHOIR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      int var2 = var1.waiterCount++;
      if (var2 == 0) {
         var1.CCRIHCROOHRCOHOIHIRHIRIIHOIROO = this.RIOHOOICROHOHIHCCRIHCCCOORHCCC;
         this.RIOHOOICROHOHIHCCRIHCCCOORHCCC = var1;
      }
   }

   @GuardedBy("lock")
   private void IHCOHCICCORIIRCIRIORIICICHOIRC(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      int var2 = --var1.waiterCount;
      if (var2 == 0) {
         RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.RIOHOOICROHOHIHCCRIHCCCOORHCCC;

         RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4;
         for (var4 = null; var3 != var1; var3 = var3.CCRIHCROOHRCOHOIHIRHIRIIHOIROO) {
            var4 = var3;
         }

         if (var4 == null) {
            this.RIOHOOICROHOHIHCCRIHCCCOORHCCC = var3.CCRIHCROOHRCOHOIHIRHIRIIHOIROO;
         } else {
            var4.CCRIHCROOHRCOHOIHIRHIRIIHOIROO = var3.CCRIHCROOHRCOHOIHIRHIRIIHOIROO;
         }

         var3.CCRIHCROOHRCOHOIHIRHIRIIHOIROO = null;
      }
   }

   @GuardedBy("lock")
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, boolean var2) {
      if (var2) {
         this.signalNextWaiter();
      }

      this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1);

      try {
         do {
            var1.OIOICCOHCIOHHHOOHCOHIRICRRROOI.await();
         } while (!var1.isSatisfied());
      } finally {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1);
      }
   }

   @GuardedBy("lock")
   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, boolean var2) {
      if (var2) {
         this.signalNextWaiter();
      }

      this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1);

      try {
         do {
            var1.OIOICCOHCIOHHHOOHCOHIRICRRROOI.awaitUninterruptibly();
         } while (!var1.isSatisfied());
      } finally {
         this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1);
      }
   }

   @GuardedBy("lock")
   private boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, long var2, boolean var4) {
      boolean var5 = true;

      boolean var10;
      try {
         while (var2 > 0L) {
            if (var5) {
               if (var4) {
                  this.signalNextWaiter();
               }

               this.RORCHCRHRCIRHCHROIRCOCCICRHOIR(var1);
               var5 = false;
            }

            var2 = var1.OIOICCOHCIOHHHOOHCOHIRICRRROOI.awaitNanos(var2);
            if (var1.isSatisfied()) {
               return true;
            }
         }

         var10 = false;
      } finally {
         if (!var5) {
            this.IHCOHCICCORIIRCIRIORIICICHOIRC(var1);
         }
      }

      return var10;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      @Weak
      final RIRRCOCOICORRICCOHICCIORRCHOCO HHOOHCIHICOHHRCIOICHRCOOHCORCO;
      final Condition OIOICCOHCIOHHHOOHCOHIRICRRROOI;
      @GuardedBy("monitor.lock")
      int waiterCount = 0;
      @GuardedBy("monitor.lock")
      @Nullable
      RIRRCOCOICORRICCOHICCIORRCHOCO.RHCIRCIHHHIORORHORCHCOIHCRHRHR CCRIHCROOHRCOHOIHIRHIRIIHOIROO;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIRRCOCOICORRICCOHICCIORRCHOCO var1) {
         this.HHOOHCIHICOHHRCIOICHRCOOHCORCO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1, "monitor"
         );
         this.OIOICCOHCIOHHHOOHCOHIRICRRROOI = var1.RIOCIIHHHCICRHOHORCRCRROHCIIII.newCondition();
      }

      public abstract boolean isSatisfied();
   }
}
