package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
final class IICORCHRCRCHRIRHCRRORIIRORCHCC {
   private static final Logger COHRHCCHOCHRCHHCICIHCHOCCCRHCO = Logger.getLogger(IICORCHRCRCHRIRHCRRORIIRORCHCC.class.getName());
   private static final RROHRHCCHOHRRRCIOHHIICIRHRICCC RROCHIRHIIIHICOORHCCCHHCCOCCHC = HOHOCRCCOHIIOCHIRIOOOCCOHHHCOR();

   private IICORCHRCRCHRIRHCRRORIIRORCHCC() {
   }

   static long systemNanoTime() {
      return System.nanoTime();
   }

   static CCCRIROROCORHRRIIOCIOHRCROIOHH ORHIICHHOORORCHROCCICIIICCRHHI(CCCRIROROCORHRRIIOCIOHRCROIOHH var0) {
      return var0.RRCCOCRHHHHOCHIHOICHROICCROIHH();
   }

   static <T extends Enum<T>> CRORHCOICCROICICCIOHROHOCIROOR<T> CIHOHRHCCIIHROIICOIICCHCHRHHOH(Class<T> var0, String var1) {
      WeakReference var2 = RORCHCRHRCIRHCHROIRCOCCICRHOIR.getEnumConstants(var0).get(var1);
      return var2 == null
         ? CRORHCOICCROICICCIOHROHOCIROOR.COIOIICOHHRRROHORRRHOCIRRCRICI()
         : CRORHCOICCROICICCIOHROHOCIROOR.ICIOORHRIRIRORIRCCHCRRRRHCRRRI((T)var0.cast(var2.get()));
   }

   static String formatCompact4Digits(double var0) {
      return String.format(Locale.ROOT, "%.4g", var0);
   }

   static boolean stringIsNullOrEmpty(@Nullable String var0) {
      return var0 == null || var0.isEmpty();
   }

   static String nullToEmpty(@Nullable String var0) {
      return var0 == null ? "" : var0;
   }

   static String emptyToNull(@Nullable String var0) {
      return stringIsNullOrEmpty(var0) ? null : var0;
   }

   static CRRCORCHIOCRROCCCHRORCOORCCRCI CICRHHOOCIIOOIHIOICHHOIIRHORCC(String var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      return RROCHIRHIIIHICOORHCCCHHCCOCCHC.RIICHRCHOHHICRCRIRICHOHOOIOCHH(var0);
   }

   static boolean patternCompilerIsPcreLike() {
      return RROCHIRHIIIHICOORHCCCHHCCOCCHC.isPcreLike();
   }

   private static RROHRHCCHOHRRRCIOHHIICIRHRICCC HOHOCRCCOHIIOCHIRIOOOCCOHHHCOR() {
      return new IICORCHRCRCHRIRHCRRORIIRORCHCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
   }

   private static void logPatternCompilerError(ServiceConfigurationError var0) {
      COHRHCCHOCHRCHHCICIHCHOCCCRHCO.log(Level.WARNING, "Error loading regex compiler, falling back to next option", (Throwable)var0);
   }

   static void checkGwtRpcEnabled() {
      String var0 = "guava.gwt.emergency_reenable_rpc";
      if (!Boolean.parseBoolean(System.getProperty(var0, "false"))) {
         throw new UnsupportedOperationException(
            CHIOICCRIHCRHRHIOOCOHIOCCCHCRH.lenientFormat(
               "We are removing GWT-RPC support for Guava types. You can temporarily reenable support by setting the system property %s to true. For more about system properties, see %s. For more about Guava's GWT-RPC support, see %s.",
               var0,
               "https://stackoverflow.com/q/5189914/28465",
               "https://groups.google.com/d/msg/guava-announce/zHZTFg7YF3o/rQNnwdHeEwAJ"
            )
         );
      } else {
         COHRHCCHOCHRCHHCICIHCHOCCCRHCO.log(
            Level.WARNING,
            "Later in 2020, we will remove GWT-RPC support for Guava types. You are seeing this warning because you are sending a Guava type over GWT-RPC, which will break. You can identify which type by looking at the class name in the attached stack trace.",
            new Throwable()
         );
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements RROHRHCCHOHRRRCIOHHIICIRHRICCC {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      }

      @Override
      public CRRCORCHIOCRROCCCHRORCOORCCRCI RIICHRCHOHHICRCRIRICHOHOOIOCHH(String var1) {
         return new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(Pattern.compile(var1));
      }

      @Override
      public boolean isPcreLike() {
         return true;
      }
   }
}
