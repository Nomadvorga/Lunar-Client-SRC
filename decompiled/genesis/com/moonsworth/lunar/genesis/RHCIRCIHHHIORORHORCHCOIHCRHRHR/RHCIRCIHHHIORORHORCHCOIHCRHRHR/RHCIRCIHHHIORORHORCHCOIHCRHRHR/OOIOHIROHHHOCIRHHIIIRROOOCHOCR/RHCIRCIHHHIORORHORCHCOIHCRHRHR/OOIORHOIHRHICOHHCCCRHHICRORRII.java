package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IIIIOIRHHRIHHOOCRHOOOIRROHHRII;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
final class OOIORHOIHRHICOHHCCCRHHICRORRII<L> {
   private static final Logger RRHHHOCCOCICOOOCCIORIIOIHOOCIC = Logger.getLogger(OOIORHOIHRHICOHHCCCRHHICRORRII.class.getName());
   private final List<OOIORHOIHRHICOHHCCCRHHICRORRII.OROIHROHIRIOOOCCICOOOICHRCOCHI<L>> OHOIRCHORIIICCRCRRHCCOCOOIHCCI = Collections.synchronizedList(
      new ArrayList<>()
   );

   public void addListener(L var1, Executor var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "listener"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2, "executor"
      );
      this.OHOIRCHORIIICCRCRRHCCOCOOIHCCI.add(new OOIORHOIHRHICOHHCCCRHHICRORRII.OROIHROHIRIOOOCCICOOOICHRCOCHI<>((L)var1, var2));
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<L> var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var1);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<L> var1, String var2) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, (Object)var2);
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<L> var1, Object var2) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1, "event"
      );
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var2, "label"
      );
      synchronized (this.OHOIRCHORIIICCRCRRHCCOCOOIHCCI) {
         for (OOIORHOIHRHICOHHCCCRHHICRORRII.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 : this.OHOIRCHORIIICCRCRRHCCOCOOIHCCI) {
            var5.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2);
         }
      }
   }

   public void dispatch() {
      for (int var1 = 0; var1 < this.OHOIRCHORIIICCRCRRHCCOCOOIHCCI.size(); var1++) {
         this.OHOIRCHORIIICCRCRRHCCOCOOIHCCI.get(var1).dispatch();
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<L> implements Runnable {
      final L HRIRHRCCIIOIIIIRHOIHOIHICHCHCC;
      final Executor IHOHOOHRRCHCOIIOHHRHIHHOROOHRO;
      @GuardedBy("this")
      final Queue<OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<L>> OHRORRHHOICIOCIRRCHOCHRRCRCHCI = IIIIOIRHHRIHHOOCRHOOOIRROHHRII.newArrayDeque();
      @GuardedBy("this")
      final Queue<Object> IROCIICCICRCHIHHRRRIRHRRORHCCR = IIIIOIRHHRIHHOOCRHOOOIRROHHRII.newArrayDeque();
      @GuardedBy("this")
      boolean isThreadScheduled;

      OROIHROHIRIOOOCCICOOOICHRCOCHI(L var1, Executor var2) {
         this.HRIRHRCCIIOIIIIRHOIHOIHICHCHCC = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            (L)var1
         );
         this.IHOHOOHRRCHCOIIOHHRHIHHOROOHRO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      synchronized void OROIHROHIRIOOOCCICOOOICHRCOCHI(OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR<L> var1, Object var2) {
         this.OHRORRHHOICIOCIRRCHOCHRRCRCHCI.add(var1);
         this.IROCIICCICRCHIHHRRRIRHRRORHCCR.add(var2);
      }

      void dispatch() {
         boolean var1 = false;
         synchronized (this) {
            if (!this.isThreadScheduled) {
               this.isThreadScheduled = true;
               var1 = true;
            }
         }

         if (var1) {
            try {
               this.IHOHOOHRRCHCOIIOHHRHIHHOROOHRO.execute(this);
            } catch (RuntimeException var6) {
               synchronized (this) {
                  this.isThreadScheduled = false;
               }

               OOIORHOIHRHICOHHCCCRHHICRORRII.RRHHHOCCOCICOOOCCIORIIOIHOOCIC
                  .log(
                     Level.SEVERE,
                     "Exception while running callbacks for " + this.HRIRHRCCIIOIIIIRHOIHOIHICHCHCC + " on " + this.IHOHOOHRRCHCOIIOHHRHIHHOROOHRO,
                     (Throwable)var6
                  );
               throw var6;
            }
         }
      }

      @Override
      public void run() {
         boolean var1 = true;

         try {
            while (true) {
               OOIORHOIHRHICOHHCCCRHHICRORRII.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2;
               Object var3;
               synchronized (this) {
                  com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(
                     this.isThreadScheduled
                  );
                  var2 = this.OHRORRHHOICIOCIRRCHOCHRRCRCHCI.poll();
                  var3 = this.IROCIICCICRCHIHHRRRIRHRRORHCCR.poll();
                  if (var2 == null) {
                     this.isThreadScheduled = false;
                     var1 = false;
                     return;
                  }
               }

               try {
                  var2.call(this.HRIRHRCCIIOIIIIRHOIHOIHICHCHCC);
               } catch (RuntimeException var16) {
                  OOIORHOIHRHICOHHCCCRHHICRORRII.RRHHHOCCOCICOOOCCIORIIOIHOOCIC
                     .log(Level.SEVERE, "Exception while executing callback: " + this.HRIRHRCCIIOIIIIRHOIHOIHICHCHCC + " " + var3, (Throwable)var16);
               }
            }
         } finally {
            if (var1) {
               synchronized (this) {
                  this.isThreadScheduled = false;
               }
            }
         }
      }
   }

   interface RHCIRCIHHHIORORHORCHCOIHCRHRHR<L> {
      void call(L var1);
   }
}
