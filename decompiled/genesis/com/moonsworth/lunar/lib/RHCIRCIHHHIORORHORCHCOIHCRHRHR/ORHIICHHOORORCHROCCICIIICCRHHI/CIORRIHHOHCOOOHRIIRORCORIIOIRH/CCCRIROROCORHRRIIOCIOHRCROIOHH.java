package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Deprecated
   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0,
      boolean var1
   ) {
      String var2 = var0.getName();
      String var3 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var2, var1);
      if (var3 == null) {
         var3 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var2, var1);
      }

      return var3;
   }

   @Deprecated
   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0,
      String var1,
      boolean var2
   ) {
      if (var1.startsWith("get")) {
         if ("getCallbacks".equals(var1)) {
            if (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0)) {
               return null;
            }
         } else if ("getMetaClass".equals(var1) && IROORICIORORHHCIRCHOCRHIOOCHHR(var0)) {
            return null;
         }

         return var2 ? RHRHOHOIRROICORHCRHHCOROCORIOO(var1, 3) : RIOIRIHCHROIIIOOROCHIHCCHIHIIC(var1, 3);
      } else {
         return null;
      }
   }

   @Deprecated
   public static String OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0,
      String var1,
      boolean var2
   ) {
      if (var1.startsWith("is")) {
         Class var3 = var0.getRawType();
         if (var3 == Boolean.class || var3 == boolean.class) {
            return var2 ? RHRHOHOIRROICORHCRHHCOROCORIOO(var1, 2) : RIOIRIHCHROIIIOOROCHIHCCHIHIIC(var1, 2);
         }
      }

      return null;
   }

   @Deprecated
   public static String OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0,
      boolean var1
   ) {
      return ORHIICHHOORORCHROCCICIIICCRHHI(var0, "set", var1);
   }

   @Deprecated
   public static String ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0,
      String var1,
      boolean var2
   ) {
      String var3 = var0.getName();
      if (var3.startsWith(var1)) {
         return var2 ? RHRHOHOIRROICORHCRHHCOROCORIOO(var3, var1.length()) : RIOIRIHCHROIIIOOROCHIHCCHIHIIC(var3, var1.length());
      } else {
         return null;
      }
   }

   public static Object RIOIRIHCHROIIIOOROCHIHCCHIHIIC(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0
   ) {
      Class var1 = var0.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
      Class var2 = CRRCORCHIOCRROCCCHRORCOORCCRCI.CCHRIRHIHICCROIHCIROCHHHIIOOOO(var1);
      if (var2 != null) {
         return CRRCORCHIOCRROCCCHRORCOORCCRCI.defaultValue(var2);
      } else if (var0.CICRHOCRHCIRORIHRRRROHCIIHOCHO() || var0.OHOIIRRICRRRIHRCOHIIIHCIROCROR()) {
         return com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.NON_EMPTY;
      } else if (var1 == String.class) {
         return "";
      } else if (var0.RRRHOHRCHOCHHCCIHCRRIOOHRICOCO(Date.class)) {
         return new Date(0L);
      } else if (var0.RRRHOHRCHOCHHCCIHCRRIOOHRICOCO(Calendar.class)) {
         GregorianCalendar var3 = new GregorianCalendar();
         var3.setTimeInMillis(0L);
         return var3;
      } else {
         return null;
      }
   }

   protected static boolean IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0
   ) {
      Class var1 = var0.getRawType();
      if (var1.isArray()) {
         Class var2 = var1.getComponentType();
         String var3 = var2.getName();
         if (var3.contains(".cglib")) {
            return var3.startsWith("net.sf.cglib") || var3.startsWith("org.hibernate.repackage.cglib") || var3.startsWith("org.springframework.cglib");
         }
      }

      return false;
   }

   protected static boolean IROORICIORORHHCIRCHOCRHIOOCHHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var0
   ) {
      return var0.getRawType().getName().startsWith("groovy.lang");
   }

   protected static String RIOIRIHCHROIIIOOROCHIHCCHIHIIC(String var0, int var1) {
      int var2 = var0.length();
      if (var2 == var1) {
         return null;
      } else {
         char var3 = var0.charAt(var1);
         char var4 = Character.toLowerCase(var3);
         if (var3 == var4) {
            return var0.substring(var1);
         } else {
            StringBuilder var5 = new StringBuilder(var2 - var1);
            var5.append(var4);

            for (int var6 = var1 + 1; var6 < var2; var6++) {
               var3 = var0.charAt(var6);
               var4 = Character.toLowerCase(var3);
               if (var3 == var4) {
                  var5.append(var0, var6, var2);
                  break;
               }

               var5.append(var4);
            }

            return var5.toString();
         }
      }
   }

   public static String RHRHOHOIRROICORHCRHHCOROCORIOO(String var0, int var1) {
      int var2 = var0.length();
      if (var2 == var1) {
         return null;
      } else {
         char var3 = var0.charAt(var1);
         char var4 = Character.toLowerCase(var3);
         if (var3 == var4) {
            return var0.substring(var1);
         } else if (var1 + 1 < var2 && Character.isUpperCase(var0.charAt(var1 + 1))) {
            return var0.substring(var1);
         } else {
            StringBuilder var5 = new StringBuilder(var2 - var1);
            var5.append(var4);
            var5.append(var0, var1 + 1, var2);
            return var5.toString();
         }
      }
   }

   public static String OIOHOIHIOIHOOIRCICHCHROCIHIHCR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0
   ) {
      String var1 = var0.OHCHHRHOCROIROIICIIHHRRHHCHCHC().getName();
      String var2;
      String var3;
      if (IIRRHOIROOIIRHHHHOHIHORRRIIOOR(var1)) {
         if (var1.indexOf(46, 10) >= 0) {
            return null;
         }

         var2 = "Java 8 date/time";
         var3 = "com.moonsworth.lunar.lib.jackson.datatype:jackson-datatype-jsr310";
      } else {
         if (!IHIRHRICOOICOCCOHIOIHIICHIRROI(var1)) {
            return null;
         }

         var2 = "Joda date/time";
         var3 = "com.moonsworth.lunar.lib.jackson.datatype:jackson-datatype-joda";
      }

      return String.format(
         "%s type %s not supported by default: add Module \"%s\" to enable handling",
         var2,
         CRRCORCHIOCRROCCCHRORCOORCCRCI.OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(var0),
         var3
      );
   }

   public static boolean HOHCICRCRCCOIHRHIRCRROIORCCHII(Class<?> var0) {
      return IIRRHOIROOIIRHHHHOHIHORRRIIOOR(var0.getName());
   }

   private static boolean IIRRHOIROOIIRHHHHOHIHORRRIIOOR(String var0) {
      return var0.startsWith("java.time.");
   }

   public static boolean OCRRCCIOIOHIIICHIHRCOOHRORHIOI(Class<?> var0) {
      return IHIRHRICOOICOCCOHIOIHIICHIRROI(var0.getName());
   }

   private static boolean IHIRHRICOOICOCCOHIOIHIICHIRROI(String var0) {
      return var0.startsWith("org.joda.time.");
   }
}
