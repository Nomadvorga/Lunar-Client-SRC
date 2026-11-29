package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.j2objc.annotations.ReflectionSupport;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
@ReflectionSupport(ReflectionSupport.Level.FULL)
abstract class CIRIOCHRORICRCHOICCHCOICRCHIIR<T> extends AtomicReference<Runnable> implements Runnable {
   private static final Runnable HHHIIHIOIORRHOROCOOOHOCHCRHCIO = new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   private static final Runnable CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH = new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   private static final Runnable CRCOOCRRHCRCCIRCCRIHIOIIRROCCO = new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   private static final int RIIIHRHIHOHICRHRIOCOIHOHRIIOHC = 1000;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Thread var1 = Thread.currentThread();
      if (this.compareAndSet(null, var1)) {
         boolean var2 = !this.isDone();
         Object var3 = null;
         Throwable var4 = null;
         boolean var14 = false /* VF: Semaphore variable */;

         label314: {
            try {
               var14 = true;
               if (var2) {
                  var3 = this.runInterruptibly();
                  var14 = false;
               } else {
                  var14 = false;
               }
               break label314;
            } catch (Throwable var15) {
               var4 = var15;
               var14 = false;
            } finally {
               if (var14) {
                  if (!this.compareAndSet(var1, HHHIIHIOIORRHOROCOOOHOCHCRHCIO)) {
                     boolean var9 = false;
                     int var10 = 0;

                     for (Runnable var11 = this.get(); var11 == CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH || var11 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO; var11 = this.get()) {
                        if (++var10 > 1000) {
                           if (var11 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO || this.compareAndSet(CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH, CRCOOCRRHCRCCIRCCRIHIOIIRROCCO)) {
                              var9 = Thread.interrupted() || var9;
                              LockSupport.park(this);
                           }
                        } else {
                           Thread.yield();
                        }
                     }

                     if (var9) {
                        var1.interrupt();
                     }
                  }

                  if (var2) {
                     this.afterRanInterruptibly((T)var3, var4);
                  }
               }
            }

            if (!this.compareAndSet(var1, HHHIIHIOIORRHOROCOOOHOCHCRHCIO)) {
               boolean var5 = false;
               int var6 = 0;

               for (Runnable var7 = this.get(); var7 == CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH || var7 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO; var7 = this.get()) {
                  if (++var6 > 1000) {
                     if (var7 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO || this.compareAndSet(CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH, CRCOOCRRHCRCCIRCCRIHIOIIRROCCO)) {
                        var5 = Thread.interrupted() || var5;
                        LockSupport.park(this);
                     }
                  } else {
                     Thread.yield();
                  }
               }

               if (var5) {
                  var1.interrupt();
               }
            }

            if (var2) {
               this.afterRanInterruptibly((T)var3, var4);
            }

            return;
         }

         if (!this.compareAndSet(var1, HHHIIHIOIORRHOROCOOOHOCHCRHCIO)) {
            boolean var17 = false;
            int var18 = 0;

            for (Runnable var19 = this.get(); var19 == CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH || var19 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO; var19 = this.get()) {
               if (++var18 > 1000) {
                  if (var19 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO || this.compareAndSet(CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH, CRCOOCRRHCRCCIRCCRIHIOIIRROCCO)) {
                     var17 = Thread.interrupted() || var17;
                     LockSupport.park(this);
                  }
               } else {
                  Thread.yield();
               }
            }

            if (var17) {
               var1.interrupt();
            }
         }

         if (var2) {
            this.afterRanInterruptibly((T)var3, var4);
         }
      }
   }

   abstract boolean isDone();

   abstract T runInterruptibly();

   abstract void afterRanInterruptibly(@Nullable T var1, @Nullable Throwable var2);

   final void HRIIRCHHRROIOCCRCCHHCHHIHHCIHO() {
      Runnable var1 = this.get();
      if (var1 instanceof Thread && this.compareAndSet(var1, CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH)) {
         try {
            ((Thread)var1).interrupt();
         } finally {
            Runnable var4 = this.getAndSet(HHHIIHIOIORRHOROCOOOHOCHCRHCIO);
            if (var4 == CRCOOCRRHCRCCIRCCRIHIOIIRROCCO) {
               LockSupport.unpark((Thread)var1);
            }
         }
      }
   }

   @Override
   public final String toString() {
      Runnable var1 = this.get();
      String var2;
      if (var1 == HHHIIHIOIORRHOROCOOOHOCHCRHCIO) {
         var2 = "running=[DONE]";
      } else if (var1 == CHHOHIIHHOCHCHRHCOCOCCHOCCHIHH) {
         var2 = "running=[INTERRUPTED]";
      } else if (var1 instanceof Thread) {
         var2 = "running=[RUNNING ON " + ((Thread)var1).getName() + "]";
      } else {
         var2 = "running=[NOT STARTED YET]";
      }

      return var2 + ", " + this.toPendingString();
   }

   abstract String toPendingString();

   static {
      Class<LockSupport> var0 = LockSupport.class;
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Runnable {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public void run() {
      }
   }
}
