package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import java.time.Duration;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

@DoNotMock("Create an AbstractIdleService")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public interface ICIRHCHCHORORCROCRHROHHCHHOCHR {
   @CanIgnoreReturnValue
   ICIRHCHCHORORCROCRHROHHCHHOCHR CCHHHRHCROCCOROOOOCOHCCRRCHIRO();

   boolean isRunning();

   ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI OOHIIIOCOOHRCRCRORCRRHIHICOCHC();

   @CanIgnoreReturnValue
   ICIRHCHCHORORCROCRHROHHCHHOCHR RCHICOCRHRRIIOIIOCHOROHIRCCCRH();

   void awaitRunning();

   default void awaitRunning(Duration var1) {
      this.awaitRunning(IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   void awaitRunning(long var1, TimeUnit var3);

   void awaitTerminated();

   default void awaitTerminated(Duration var1) {
      this.awaitTerminated(IOHOIRHOROHCIHROHHIIOROHCOHCCO.toNanosSaturated(var1), TimeUnit.NANOSECONDS);
   }

   void awaitTerminated(long var1, TimeUnit var3);

   Throwable failureCause();

   void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Executor var2);

   public static enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
      NEW {
         @Override
         boolean isTerminal() {
            return false;
         }
      },
      STARTING {
         @Override
         boolean isTerminal() {
            return false;
         }
      },
      RUNNING {
         @Override
         boolean isTerminal() {
            return false;
         }
      },
      STOPPING {
         @Override
         boolean isTerminal() {
            return false;
         }
      },
      TERMINATED {
         @Override
         boolean isTerminal() {
            return true;
         }
      },
      FAILED {
         @Override
         boolean isTerminal() {
            return true;
         }
      };

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      }

      abstract boolean isTerminal();
   }

   public abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      public void starting() {
      }

      public void running() {
      }

      public void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ICIRHCHCHORORCROCRHROHHCHHOCHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, Throwable var2) {
      }
   }
}
