package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.regex.Pattern;

public class HHCOIIRRIHCRORHHOIOOCHHHCHCCRH {
   private static final Pattern IIIHIICCICHCCORRCHIOIHROCCRHHI = Pattern.compile("[-_./;:]");

   protected HHCOIIRRIHCRORHHOIOOCHHHCHCCRH() {
   }

   @Deprecated
   public IOCOIHRIHHRHORIIHRHHRRHRRIIOOI version() {
      return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.HCCOCHHORIIRICIHIROHCCCHCHHROC();
   }

   public static IOCOIHRIHHRHORIIHRHHRRHRRIIOOI CCHOOORCCOCHOHRRHORCCROCOIOICI(Class<?> var0) {
      IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var1 = null;

      try {
         String var2 = var0.getPackage().getName() + ".PackageVersion";
         Class var3 = Class.forName(var2, true, var0.getClassLoader());

         try {
            var1 = ((IIHCRRRORCCHCOCRHOIHICRHROHRHO)var3.getDeclaredConstructor().newInstance()).version();
         } catch (Exception var5) {
            throw new IllegalArgumentException("Failed to get Versioned out of " + var3);
         }
      } catch (Exception var6) {
      }

      return var1 == null ? IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.HCCOCHHORIIRICIHIROHCCCHCHHROC() : var1;
   }

   @Deprecated
   public static IOCOIHRIHHRHORIIHRHHRRHRRIIOOI RCOCICIRRIRHHCRHCIORHIROIOOCCI(Class<?> var0) {
      return CCHOOORCCOCHOHRRHORCCROCOIOICI(var0);
   }

   @Deprecated
   public static IOCOIHRIHHRHORIIHRHHRRHRRIIOOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassLoader var0, String var1, String var2) {
      InputStream var3 = var0.getResourceAsStream("META-INF/maven/" + var1.replaceAll("\\.", "/") + "/" + var2 + "/pom.properties");
      if (var3 != null) {
         IOCOIHRIHHRHORIIHRHHRRHRRIIOOI var8;
         try {
            Properties var4 = new Properties();
            var4.load(var3);
            String var5 = var4.getProperty("version");
            String var6 = var4.getProperty("artifactId");
            String var7 = var4.getProperty("groupId");
            var8 = OHOICORIHCIHIRCCHHCIRHIIICOOIH(var5, var7, var6);
         } catch (IOException var12) {
            return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.HCCOCHHORIIRICIHIROHCCCHCHHROC();
         } finally {
            ORHIICHHOORORCHROCCICIIICCRHHI(var3);
         }

         return var8;
      } else {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.HCCOCHHORIIRICIHIROHCCCHCHHROC();
      }
   }

   public static IOCOIHRIHHRHORIIHRHHRRHRRIIOOI OHOICORIHCIHIRCCHHCIRHIIICOOIH(String var0, String var1, String var2) {
      if (var0 != null && (var0 = var0.trim()).length() > 0) {
         String[] var3 = IIIHIICCICHCCORRCHIOIHROCCRHHI.split(var0);
         return new IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(
            OCRROCCIIORHIRICROIIHICOIICOIC(var3[0]),
            var3.length > 1 ? OCRROCCIIORHIRICROIIHICOIICOIC(var3[1]) : 0,
            var3.length > 2 ? OCRROCCIIORHIRICROIIHICOIICOIC(var3[2]) : 0,
            var3.length > 3 ? var3[3] : null,
            var1,
            var2
         );
      } else {
         return IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.HCCOCHHORIIRICIHIROHCCCHCHHROC();
      }
   }

   protected static int OCRROCCIIORHIRICROIIHICOIICOIC(String var0) {
      int var1 = 0;
      int var2 = 0;

      for (int var3 = var0.length(); var2 < var3; var2++) {
         char var4 = var0.charAt(var2);
         if (var4 > '9' || var4 < '0') {
            break;
         }

         var1 = var1 * 10 + (var4 - '0');
      }

      return var1;
   }

   private static final void ORHIICHHOORORCHROCCICIIICCRHHI(Closeable var0) {
      try {
         var0.close();
      } catch (IOException var2) {
      }
   }

   public static final void RIRROCOHHRHRCIHOHHRORROIIROCOH() {
      throw new RuntimeException("Internal error: this code path should never get executed");
   }
}
