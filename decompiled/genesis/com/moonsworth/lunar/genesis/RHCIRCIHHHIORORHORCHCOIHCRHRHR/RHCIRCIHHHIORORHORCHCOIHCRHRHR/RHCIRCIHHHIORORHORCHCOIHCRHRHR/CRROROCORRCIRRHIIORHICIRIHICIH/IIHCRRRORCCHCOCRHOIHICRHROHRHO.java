package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRRROCIICIHHCCOHRCHCCOIHOHCHOH;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.List;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class IIHCRRRORCCHCOCRHOIHICRHROHRHO {
   private IIHCRRRORCCHCOCRHOIHICRHROHRHO() {
   }

   public static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR ORHIICHHOORORCHROCCICIIICCRHHI(URL var0) {
      return new IIHCRRRORCCHCOCRHOIHICRHROHRHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL var0, Charset var1) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0).RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
   }

   public static byte[] toByteArray(URL var0) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0).read();
   }

   public static String toString(URL var0, Charset var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1).read();
   }

   @CanIgnoreReturnValue
   public static <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL var0, Charset var1, ORIRROORIIOOHHOHRIHCCRRHIORIOI<T> var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1).RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
   }

   public static List<String> readLines(URL var0, Charset var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, new ORIRROORIIOOHHOHRIHCCRRHIORIOI<List<String>>() {
         final List<String> HCRHHIROHCOOHRICHCOCOOIOICICHH = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList();

         @Override
         public boolean processLine(String var1) {
            this.HCRHHIROHCOOHRICHCOCOOIOICICHH.add(var1);
            return true;
         }

         public List<String> getResult() {
            return this.HCRHHIROHCOOHRICHCOCOOIOICICHH;
         }
      });
   }

   public static void copy(URL var0, OutputStream var1) {
      ORHIICHHOORORCHROCCICIIICCRHHI(var0).copyTo(var1);
   }

   @CanIgnoreReturnValue
   public static URL getResource(String var0) {
      ClassLoader var1 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIICOCHROOOORCCICIOIOHIOCCROHR.firstNonNull(
         Thread.currentThread().getContextClassLoader(), IIHCRRRORCCHCOCRHOIHICRHROHRHO.class.getClassLoader()
      );
      URL var2 = var1.getResource(var0);
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 != null, "resource %s not found.", var0
      );
      return var2;
   }

   @CanIgnoreReturnValue
   public static URL getResource(Class<?> var0, String var1) {
      URL var2 = var0.getResource(var1);
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var2 != null, "resource %s relative to %s not found.", var1, var0.getName()
      );
      return var2;
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      private final URL CHICROHCIROHHCCORORHIOOOCOHICH;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(URL var1) {
         this.CHICROHCIROHHCCORORHIOOOCOHICH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public InputStream openStream() {
         return this.CHICROHCIROHHCCORORHIOOOCOHICH.openStream();
      }

      @Override
      public String toString() {
         return "Resources.asByteSource(" + this.CHICROHCIROHHCCORORHIOOOCOHICH + ")";
      }
   }
}
