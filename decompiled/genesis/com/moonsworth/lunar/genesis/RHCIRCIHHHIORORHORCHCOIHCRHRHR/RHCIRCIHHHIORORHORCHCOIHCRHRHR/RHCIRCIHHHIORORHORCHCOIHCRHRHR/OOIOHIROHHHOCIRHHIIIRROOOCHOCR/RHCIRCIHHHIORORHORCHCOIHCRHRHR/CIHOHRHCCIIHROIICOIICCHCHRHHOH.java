package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements ICIRHCHCHORORCROCRHROHHCHHOCHR {
   private final com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String> CICHHRCHOCICRIHRCHOHRCHRIIHRIC = new CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      
   );
   private final ICIRHCHCHORORCROCRHROHHCHHOCHR CHOIRIOHCCCHOCICHHHRHOOOICCHIO = new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

   protected CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
   }

   protected abstract void startUp();

   protected abstract void shutDown();

   protected Executor executor() {
      return new Executor() {
         @Override
         public void execute(Runnable var1) {
            RIOIRIHCHROIIIOOROCHIHCCHIHIIC.newThread(CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CICHHRCHOCICRIHRCHOHRCHRIIHRIC.get(), var1).start();
         }
      };
   }

   @Override
   public String toString() {
      return this.serviceName() + " [" + this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC() + "]";
   }

   @Override
   public final boolean isRunning() {
      return this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.isRunning();
   }

   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI OOHIIIOCOOHRCRCRORCRRHIHICOCHC() {
      return this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.OOHIIIOCOOHRCRCRORCRRHIHICOCHC();
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Executor var2) {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   @Override
   public final Throwable failureCause() {
      return this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.failureCause();
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR CCHHHRHCROCCOROOOOCOHCCRRCHIRO() {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.CCHHHRHCROCCOROOOOCOHCCRRCHIRO();
      return this;
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR RCHICOCRHRRIIOIIOCHOROHIRCCCRH() {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.RCHICOCRHRRIIOIIOCHOROHIRCCCRH();
      return this;
   }

   @Override
   public final void awaitRunning() {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.awaitRunning();
   }

   @Override
   public final void awaitRunning(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitRunning(var1);
   }

   @Override
   public final void awaitRunning(long var1, TimeUnit var3) {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.awaitRunning(var1, var3);
   }

   @Override
   public final void awaitTerminated() {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.awaitTerminated();
   }

   @Override
   public final void awaitTerminated(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitTerminated(var1);
   }

   @Override
   public final void awaitTerminated(long var1, TimeUnit var3) {
      this.CHOIRIOHCCCHOCICHHHRHOOOICCHIO.awaitTerminated(var1, var3);
   }

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   private final class OROIHROHIRIOOOCCICOOOICHRCOCHI
      implements com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String> {
      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      public String get() {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.serviceName() + " " + CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC();
      }
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      protected final void doStart() {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.executor(), CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CICHHRCHOCICRIHRCHOHRCHRIIHRIC
            )
            .execute(new Runnable() {
               @Override
               public void run() {
                  try {
                     CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.startUp();
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.IOHCRIHOOCCRRRRRHHOIRIRHROHCRO();
                  } catch (Throwable var2) {
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var2);
                  }
               }
            });
      }

      @Override
      protected final void doStop() {
         RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.executor(), CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.CICHHRCHOCICRIHRCHOHRCHRIIHRIC
            )
            .execute(new Runnable() {
               @Override
               public void run() {
                  try {
                     CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.shutDown();
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RHOCOIIOROOCORHHROOHCIOIICRIOR();
                  } catch (Throwable var2) {
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var2);
                  }
               }
            });
      }

      @Override
      public String toString() {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH.this.toString();
      }
   }
}
