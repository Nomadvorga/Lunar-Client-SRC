package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.Thread.UncaughtExceptionHandler;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class IOIRHRCORCORHCHIIIOOCHIRICCCRC {
   private IOIRHRCORCORHCHIIIOOCHIRICCCRC() {
   }

   public static UncaughtExceptionHandler systemExit() {
      return new IOIRHRCORCORHCHIIIOOCHIRICCCRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runtime.getRuntime());
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements UncaughtExceptionHandler {
      private static final Logger CICROIOROCIROIHCRCOIIIRHCRHOIR = Logger.getLogger(
         IOIRHRCORCORHCHIIIOOCHIRICCCRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class.getName()
      );
      private final Runtime CIOIHHRRHCCRIOCRRIOCRCRHRORCRI;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runtime var1) {
         this.CIOIHHRRHCCRIOCRRIOCRCRHRORCRI = var1;
      }

      @Override
      public void uncaughtException(Thread var1, Throwable var2) {
         try {
            CICROIOROCIROIHCRCOIIIRHCRHOIR.log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", var1), var2);
         } catch (Throwable var7) {
            System.err.println(var2.getMessage());
            System.err.println(var7.getMessage());
         } finally {
            this.CIOIHHRRHCCRIOCRRIOCRCRHRORCRI.exit(1);
         }
      }
   }
}
