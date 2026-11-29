package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements ICIRHCHCHORORCROCRHROHHCHHOCHR {
   private static final Logger RRHHROICCIHCOOHRCOCRICRICOHICI = Logger.getLogger(
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class
         .getName()
   );
   private final ICIRHCHCHORORCROCRHROHHCHHOCHR OIIIRHIRHHIRIOROOOCRHCRRIHRCRO = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR() {
      @Override
      protected final void doStart() {
         Executor var1 = RIOIRIHCHROIIIOOROCHIHCCHIHIIC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            OROIHROHIRIOOOCCICOOOICHRCOCHI.this.executor(),
            new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.HIRHRIOROIICIHRHHHOOHOIOICCCOI<String>(
               
            ) {
               public String get() {
                  return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.serviceName();
               }
            }
         );
         var1.execute(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     OROIHROHIRIOOOCCICOOOICHRCOCHI.this.startUp();
                     IOHCRIHOOCCRRRRRHHOIRIRHROHCRO();
                     if (isRunning()) {
                        try {
                           OROIHROHIRIOOOCCICOOOICHRCOCHI.this.run();
                        } catch (Throwable var4) {
                           try {
                              OROIHROHIRIOOOCCICOOOICHRCOCHI.this.shutDown();
                           } catch (Exception var3) {
                              com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RRHHROICCIHCOOHRCOCRICRICOHICI
                                 .log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable)var3);
                           }

                           CIORRIHHOHCOOOHRIIRORCORIIOIRH(var4);
                           return;
                        }
                     }

                     OROIHROHIRIOOOCCICOOOICHRCOCHI.this.shutDown();
                     RHOCOIIOROOCORHHROOHCIOIICRIOR();
                  } catch (Throwable var5) {
                     CIORRIHHOHCOOOHRIIRORCORIIOIRH(var5);
                  }
               }
            }
         );
      }

      @Override
      protected void doStop() {
         OROIHROHIRIOOOCCICOOOICHRCOCHI.this.triggerShutdown();
      }

      @Override
      public String toString() {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI.this.toString();
      }
   };

   protected OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   protected void startUp() {
   }

   protected abstract void run();

   protected void shutDown() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   protected void triggerShutdown() {
   }

   protected Executor executor() {
      return new Executor() {
         @Override
         public void execute(Runnable var1) {
            RIOIRIHCHROIIIOOROCHIHCCHIHIIC.newThread(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.serviceName(), var1).start();
         }
      };
   }

   @Override
   public String toString() {
      return this.serviceName() + " [" + this.OOHIIIOCOOHRCRCRORCRRHIHICOCHC() + "]";
   }

   @Override
   public final boolean isRunning() {
      return this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.isRunning();
   }

   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI OOHIIIOCOOHRCRCRORCRRHIHICOCHC() {
      return this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.OOHIIIOCOOHRCRCRORCRRHIHICOCHC();
   }

   @Override
   public final void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Executor var2) {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   @Override
   public final Throwable failureCause() {
      return this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.failureCause();
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR CCHHHRHCROCCOROOOOCOHCCRRCHIRO() {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.CCHHHRHCROCCOROOOOCOHCCRRCHIRO();
      return this;
   }

   @CanIgnoreReturnValue
   @Override
   public final ICIRHCHCHORORCROCRHROHHCHHOCHR RCHICOCRHRRIIOIIOCHOROHIRCCCRH() {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.RCHICOCRHRRIIOIIOCHOROHIRCCCRH();
      return this;
   }

   @Override
   public final void awaitRunning() {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.awaitRunning();
   }

   @Override
   public final void awaitRunning(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitRunning(var1);
   }

   @Override
   public final void awaitRunning(long var1, TimeUnit var3) {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.awaitRunning(var1, var3);
   }

   @Override
   public final void awaitTerminated() {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.awaitTerminated();
   }

   @Override
   public final void awaitTerminated(Duration var1) {
      ICIRHCHCHORORCROCRHROHHCHHOCHR.super.awaitTerminated(var1);
   }

   @Override
   public final void awaitTerminated(long var1, TimeUnit var3) {
      this.OIIIRHIRHHIRIOROOOCRHCRRIHRCRO.awaitTerminated(var1, var3);
   }

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }
}
