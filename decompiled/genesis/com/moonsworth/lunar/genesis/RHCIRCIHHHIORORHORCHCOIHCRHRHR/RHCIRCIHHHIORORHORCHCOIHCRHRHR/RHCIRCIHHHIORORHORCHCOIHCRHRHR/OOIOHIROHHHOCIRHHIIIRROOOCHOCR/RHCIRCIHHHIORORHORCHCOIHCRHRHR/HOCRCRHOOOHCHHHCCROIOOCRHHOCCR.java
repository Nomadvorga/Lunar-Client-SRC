package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
final class HOCRCRHOOOHCHHHCCROIOOCRHHOCCR implements Executor {
   private static final Logger OCRCIOCIOCHOCCIRCROHCRIIHRIORC = Logger.getLogger(HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.class.getName());
   private final Executor IHCCCIOHIIRORRRHOICOCHOOCCCIOC;
   @GuardedBy("queue")
   private final Deque<Runnable> ROHRICIIHHRHRHCIIHOOIOCCCORROC = new ArrayDeque<>();
   @GuardedBy("queue")
   private HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IDLE;
   @GuardedBy("queue")
   private long workerRunCount = 0L;
   private final HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCHRRICHOOIHCROHIORICCOHOIOIIR = new HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      
   );

   HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(Executor var1) {
      this.IHCCCIOHIIRORRRHOICOCHOOCCCIOC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   public void execute(final Runnable var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      Runnable var2;
      long var3;
      synchronized (this.ROHRICIIHHRHRHCIIHOOIOCCCORROC) {
         if (this.IORCCRRHRICRRCHICICOIHCCROCOIR == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RUNNING
            || this.IORCCRRHRICRRCHICICOIHCCROCOIR == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUED) {
            this.ROHRICIIHHRHRHCIIHOOIOCCCORROC.add(var1);
            return;
         }

         var3 = this.workerRunCount;
         var2 = new Runnable() {
            @Override
            public void run() {
               var1.run();
            }
         };
         this.ROHRICIIHHRHRHCIIHOOIOCCCORROC.add(var2);
         this.IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUING;
      }

      try {
         this.IHCCCIOHIIRORRRHOICOCHOOCCCIOC.execute(this.HCHRRICHOOIHCROHIORICCOHOIOIIR);
      } catch (Error | RuntimeException var12) {
         RuntimeException var14 = var12;
         synchronized (this.ROHRICIIHHRHRHCIIHOOIOCCCORROC) {
            boolean var7 = (
                  this.IORCCRRHRICRRCHICICOIHCCROCOIR == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IDLE
                     || this.IORCCRRHRICRRCHICICOIHCCROCOIR == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUING
               )
               && this.ROHRICIIHHRHRHCIIHOOIOCCCORROC.removeLastOccurrence(var2);
            if (var14 instanceof RejectedExecutionException && !var7) {
               return;
            }

            throw var14;
         }
      }

      boolean var15 = this.IORCCRRHRICRRCHICICOIHCCROCOIR != HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUING;
      if (!var15) {
         synchronized (this.ROHRICIIHHRHRHCIIHOOIOCCCORROC) {
            if (this.workerRunCount == var3 && this.IORCCRRHRICRRCHICICOIHCCROCOIR == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUING) {
               this.IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.QUEUED;
            }
         }
      }
   }

   @Override
   public String toString() {
      return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.IHCCCIOHIIRORRRHOICOCHOOCCCIOC + "}";
   }

   static enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
      IDLE,
      QUEUING,
      QUEUED,
      RUNNING;
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements Runnable {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public void run() {
         try {
            this.workOnQueue();
         } catch (Error var5) {
            synchronized (HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.ROHRICIIHHRHRHCIIHOOIOCCCORROC) {
               HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IDLE;
            }

            throw var5;
         }
      }

      private void workOnQueue() {
         boolean var1 = false;
         boolean var2 = false;

         while (true) {
            try {
               Runnable var3;
               synchronized (HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.ROHRICIIHHRHRHCIIHOOIOCCCORROC) {
                  if (!var2) {
                     if (HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.IORCCRRHRICRRCHICICOIHCCROCOIR
                        == HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RUNNING) {
                        return;
                     }

                     HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.workerRunCount++;
                     HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RUNNING;
                     var2 = true;
                  }

                  var3 = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.ROHRICIIHHRHRHCIIHOOIOCCCORROC.poll();
                  if (var3 == null) {
                     HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.this.IORCCRRHRICRRCHICICOIHCCROCOIR = HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IDLE;
                     return;
                  }
               }

               var1 |= Thread.interrupted();

               try {
                  var3.run();
               } catch (RuntimeException var10) {
                  HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.OCRCIOCIOCHOCCIRCROHCRIIHRIORC
                     .log(Level.SEVERE, "Exception while executing runnable " + var3, (Throwable)var10);
               }
            } finally {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }
      }
   }
}
