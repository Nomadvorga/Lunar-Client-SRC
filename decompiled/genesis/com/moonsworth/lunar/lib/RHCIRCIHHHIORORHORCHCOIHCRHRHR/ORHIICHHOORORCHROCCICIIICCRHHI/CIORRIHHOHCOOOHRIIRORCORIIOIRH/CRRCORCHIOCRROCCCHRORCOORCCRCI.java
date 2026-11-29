package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   private static final Class<?> IOCOHCIRROOIOROOCHCRIRCOOOOCIC = Object.class;
   private static final Annotation[] RIOOCRCORIRRHHCIHCROOOCHROORRH = new Annotation[0];
   private static final CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] CCIROOROCIICRRIHRRICCHHRIRRHHC = new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[0];
   private static final Iterator<?> HIHHRRROHORRCOOICOIICIRORRCICH = Collections.emptyIterator();

   public static <T> Iterator<T> IOIRORRORHOROOIIOCIIHOIOIOOOOR() {
      return (Iterator<T>)HIHHRRROHORRCOOICOIICIRORRCICH;
   }

   public static List<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0, Class<?> var1, boolean var2
   ) {
      if (var0 != null && !var0.CICIRIHIHICHRCICCCHORCIHCORROO(var1) && !var0.CICIRIHIHICHRCICCCHORCIHCORROO(Object.class)) {
         ArrayList var3 = new ArrayList(8);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3, var2);
         return var3;
      } else {
         return Collections.emptyList();
      }
   }

   public static List<Class<?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, Class<?> var1, boolean var2) {
      if (var0 != null && var0 != var1 && var0 != Object.class) {
         ArrayList var3 = new ArrayList(8);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var3, var2);
         return var3;
      } else {
         return Collections.emptyList();
      }
   }

   public static List<Class<?>> OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var0, Class<?> var1, boolean var2) {
      ArrayList var3 = new ArrayList(8);
      if (var0 != null && var0 != var1) {
         if (var2) {
            var3.add(var0);
         }

         while ((var0 = var0.getSuperclass()) != null && var0 != var1) {
            var3.add(var0);
         }
      }

      return var3;
   }

   @Deprecated
   public static List<Class<?>> CIICOCHROOOORCCICIOIOHIOCCROHR(Class<?> var0, Class<?> var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, new ArrayList<>(8));
   }

   @Deprecated
   public static List<Class<?>> RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, Class<?> var1, List<Class<?>> var2) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, false);
      return var2;
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0,
      Class<?> var1,
      Collection<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var2,
      boolean var3
   ) {
      if (var0 != null) {
         Class var4 = var0.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
         if (var4 != var1 && var4 != Object.class) {
            if (var3) {
               if (var2.contains(var0)) {
                  return;
               }

               var2.add(var0);
            }

            for (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var6 : var0.getInterfaces()) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var1, var2, true);
            }

            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.OOCCOHCRRHIRCCHIIHRIIHCRORICRC(), var1, var2, true);
         }
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, Class<?> var1, Collection<Class<?>> var2, boolean var3) {
      if (var0 != var1 && var0 != null && var0 != Object.class) {
         if (var3) {
            if (var2.contains(var0)) {
               return;
            }

            var2.add(var0);
         }

         for (Class var7 : RIIRCCRRCRHOHIOOHIHCCCOHIRROCH(var0)) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var1, var2, true);
         }

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.getSuperclass(), var1, var2, true);
      }
   }

   public static String IRCOHIIOICOHHIRICHIOIICCCIHIRO(Class<?> var0) {
      if (var0.isAnnotation()) {
         return "annotation";
      } else if (var0.isArray()) {
         return "array";
      } else if (Enum.class.isAssignableFrom(var0)) {
         return "enum";
      } else {
         return var0.isPrimitive() ? "primitive" : null;
      }
   }

   public static String OROIHROHIRIOOOCCICOOOICHRCOCHI(Class<?> var0, boolean var1) {
      try {
         boolean var2 = Modifier.isStatic(var0.getModifiers());
         if (!var2 && HIHORHCOOHICHOIOORCRCIRRRRHIOI(var0)) {
            return "local/anonymous";
         }

         if (!var1 && !var2 && HIIOICRCCICCIHHCHIOIOCROHIRRRO(var0) != null) {
            return "non-static member class";
         }
      } catch (SecurityException var3) {
      } catch (NullPointerException var4) {
      }

      return null;
   }

   public static Class<?> IHHRCHCHIHOHRCHICRICRRIHHICOII(Class<?> var0) {
      if (!Modifier.isStatic(var0.getModifiers())) {
         try {
            if (HIHORHCOOHICHOIOORCRCIRRRRHIOI(var0)) {
               return null;
            }

            return HIIOICRCCICCIHHCHIOIOCROHIRRRO(var0);
         } catch (SecurityException var2) {
         }
      }

      return null;
   }

   public static boolean OORIRROCORORHCOOOOIRHHCHOHHICI(Class<?> var0) {
      String var1 = var0.getName();
      return var1.startsWith("net.sf.cglib.proxy.") || var1.startsWith("org.hibernate.proxy.");
   }

   public static boolean CCHHRCIHCOHRRRRHCHRCCCROHICHIR(Class<?> var0) {
      int var1 = var0.getModifiers();
      return (var1 & 1536) == 0;
   }

   public static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(Member var0) {
      int var1 = var0.getModifiers();
      return (var1 & 1536) == 0;
   }

   public static boolean HIHRHICCIIOCRRHOCIICOIHHRRCIRR(Class<?> var0) {
      if (var0.isArray()) {
         return true;
      } else {
         return Collection.class.isAssignableFrom(var0) ? true : Map.class.isAssignableFrom(var0);
      }
   }

   public static boolean CCRICORORHHCICOOOHOHCIORIOORHR(Class<?> var0) {
      return var0 == Void.class
         || var0 == void.class
         || var0
            == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.class;
   }

   public static boolean RRCCROIRHCOICCOCCHOIHHOOHHCRCO(Class<?> var0) {
      Class var1 = var0.getSuperclass();
      return var1 != null && "java.lang.Record".equals(var1.getName());
   }

   public static boolean CORIHOICIHRRCRRHHRROHCICCHRRCC(Class<?> var0) {
      return var0 == IOCOHCIRROOIOROOCHCRIRCOOOOCIC || var0.isPrimitive();
   }

   public static boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(Object var0, Class<?> var1) {
      return var0 != null && var0.getClass() == var1;
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, Object var1, String var2) {
      if (var1.getClass() != var0) {
         throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", var1.getClass().getName(), var0.getName(), var2));
      }
   }

   @Deprecated
   public static boolean RORCHCRHRCIRHCHROIRCOCCICRHOIR(Method var0) {
      if (Modifier.isStatic(var0.getModifiers())) {
         return false;
      } else {
         Class[] var1 = var0.getParameterTypes();
         return var1 != null && var1.length != 0 ? false : void.class != var0.getReturnType();
      }
   }

   public static Throwable IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(Throwable var0) {
      if (var0 instanceof Error) {
         throw (Error)var0;
      } else {
         return var0;
      }
   }

   public static Throwable ORIRROORIIOOHHOHRIHCCRRHIORIOI(Throwable var0) {
      if (var0 instanceof RuntimeException) {
         throw (RuntimeException)var0;
      } else {
         return var0;
      }
   }

   public static Throwable CIICOCHROOOORCCICIOIOHIOCCROHR(Throwable var0) {
      if (var0 instanceof IOException) {
         throw (IOException)var0;
      } else {
         return var0;
      }
   }

   public static Throwable getRootCause(Throwable var0) {
      while (var0.getCause() != null) {
         var0 = var0.getCause();
      }

      return var0;
   }

   public static Throwable CRHHIICHIHHRROHRRHCORCOHRCHCIO(Throwable var0) {
      return CIICOCHROOOORCCICIOIOHIOCCROHR(getRootCause(var0));
   }

   public static void CRORHCOICCROICICCIOHROHOCIROOR(Throwable var0) {
      ORHIICHHOORORCHROCCICIIICCRHHI(var0, var0.getMessage());
   }

   public static void ORHIICHHOORORCHROCCICIIICCRHHI(Throwable var0, String var1) {
      ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0);
      IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var0);
      throw new IllegalArgumentException(var1, var0);
   }

   public static <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var0, IOException var1
   ) {
      if (var1 instanceof com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR) {
         throw (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var1;
      } else {
         throw com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var0, var1.getMessage()
            )
            .RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var1);
      }
   }

   public static void HORHHICRICRIRORRRICCCOOHOHHIHI(Throwable var0) {
      CRORHCOICCROICICCIOHROHOCIROOR(getRootCause(var0));
   }

   public static void CIHOHRHCCIIHROIICOIICCHCHRHHOH(Throwable var0, String var1) {
      ORHIICHHOORORCHROCCICIIICCRHHI(getRootCause(var0), var1);
   }

   public static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var0, Exception var1
   ) {
      var0.CCCRIROROCORHRRIIOCIOHRCROIOHH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.AUTO_CLOSE_JSON_CONTENT
      );

      try {
         var0.close();
      } catch (Exception var3) {
         var1.addSuppressed(var3);
      }

      CIICOCHROOOORCCICIOIOHIOCCROHR(var1);
      ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1);
      throw new RuntimeException(var1);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var0,
      Closeable var1,
      Exception var2
   ) {
      if (var0 != null) {
         var0.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.AUTO_CLOSE_JSON_CONTENT
         );

         try {
            var0.close();
         } catch (Exception var5) {
            var2.addSuppressed(var5);
         }
      }

      if (var1 != null) {
         try {
            var1.close();
         } catch (Exception var4) {
            var2.addSuppressed(var4);
         }
      }

      CIICOCHROOOORCCICIOIOHIOCCROHR(var2);
      ORIRROORIIOOHHOHRIHCCRRHIORIOI(var2);
      throw new RuntimeException(var2);
   }

   public static <T> T ORHIICHHOORORCHROCCICIIICCRHHI(Class<T> var0, boolean var1) {
      Constructor var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1);
      if (var2 == null) {
         throw new IllegalArgumentException("Class " + var0.getName() + " has no default (no arg) constructor");
      } else {
         try {
            return (T)var2.newInstance();
         } catch (Exception var4) {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, "Failed to instantiate class " + var0.getName() + ", problem: " + var4.getMessage());
            return null;
         }
      }
   }

   public static <T> Constructor<T> CIHOHRHCCIIHROIICOIICCHCHRHHOH(Class<T> var0, boolean var1) {
      try {
         Constructor var2 = var0.getDeclaredConstructor();
         if (var1) {
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var1);
         } else if (!Modifier.isPublic(var2.getModifiers())) {
            throw new IllegalArgumentException(
               "Default constructor for "
                  + var0.getName()
                  + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type"
            );
         }

         return var2;
      } catch (NoSuchMethodException var3) {
      } catch (Exception var4) {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4, "Failed to find default constructor of class " + var0.getName() + ", problem: " + var4.getMessage());
      }

      return null;
   }

   public static Class<?> IHIIOORICRHCHCCRHIHICOHROHHCOI(Object var0) {
      return var0 == null ? null : var0.getClass();
   }

   public static Class<?> IHORCHICRROCRHOIHCOIRHCIHIHCII(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0
   ) {
      return var0 == null ? null : var0.OHCHHRHOCROIROIICIIHHRRHHCHCHC();
   }

   public static <T> T OHORHHIOCCIRHRCORCIRCIOCHICHRO(T var0, T var1) {
      return (T)(var0 == null ? var1 : var0);
   }

   public static String OIOOCCROIRROROHHOCOCHCRCCCROCI(Object var0) {
      return var0 == null ? null : var0.toString();
   }

   public static String CCOHHHHHRIHCOIHHHRRCCHCRIHHRII(String var0) {
      return var0 == null ? "" : var0;
   }

   public static String IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Object var0, String var1) {
      return var0 == null ? var1 : String.format("\"%s\"", var0);
   }

   public static String RIRHCHOHIRIHOORIORHIHORORORCCC(Object var0) {
      if (var0 == null) {
         return "unknown";
      } else {
         Class var1 = var0 instanceof Class ? (Class)var0 : var0.getClass();
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(var1);
      }
   }

   public static String OOOIOHHCHOHCIROHHHOCRIIHHCCCRR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var0
   ) {
      if (var0 == null) {
         return "[null]";
      } else {
         StringBuilder var1 = new StringBuilder(80).append('`');
         var1.append(var0.CRCRCRROOCIIRIICIRIICRORRCIRHO());
         return var1.append('`').toString();
      }
   }

   public static String IOHCHOCIRCHCHCOCCRCRCIROCOICII(Object var0) {
      if (var0 == null) {
         return "[null]";
      } else {
         Class var1 = var0 instanceof Class ? (Class)var0 : var0.getClass();
         return HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(var1);
      }
   }

   public static String HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(Class<?> var0) {
      if (var0 == null) {
         return "[null]";
      } else {
         int var1;
         for (var1 = 0; var0.isArray(); var0 = var0.getComponentType()) {
            var1++;
         }

         String var2 = var0.isPrimitive() ? var0.getSimpleName() : var0.getName();
         if (var1 > 0) {
            StringBuilder var3 = new StringBuilder(var2);

            do {
               var3.append("[]");
            } while (--var1 > 0);

            var2 = var3.toString();
         }

         return COHHOHCOIOOCIIHICHCIIOHIHCIIRI(var2);
      }
   }

   public static String RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI var0) {
      return var0 == null ? "[null]" : CHCOCCHOICRIIICIROIRCIORHROIIH(var0.getName());
   }

   public static String HCORORCHIIRRHHHCORHORHRIOIHCHC(String var0) {
      return var0 == null ? "[null]" : CHCOCCHOICRIIICIROIRCIORHROIIH(var0);
   }

   public static String IROORICIORORHHCIRCHOCRHIOOCHHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC var0
   ) {
      return var0 == null ? "[null]" : CHCOCCHOICRIIICIROIRCIORHROIIH(var0.getSimpleName());
   }

   public static String COHHOHCOIOOCIIHICHCIIOHIHCIIRI(String var0) {
      return var0 == null ? "[null]" : new StringBuilder(var0.length() + 2).append('`').append(var0).append('`').toString();
   }

   public static String CHCOCCHOICRIIICIROIRCIORHROIIH(String var0) {
      return var0 == null ? "[null]" : new StringBuilder(var0.length() + 2).append('\'').append(var0).append('\'').toString();
   }

   public static String RROHRHCCHOHRRRCIOHHIICIRHRICCC(Throwable var0) {
      if (var0 instanceof com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH) {
         return ((com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
            .getOriginalMessage();
      } else {
         return var0 instanceof InvocationTargetException && var0.getCause() != null ? var0.getCause().getMessage() : var0.getMessage();
      }
   }

   public static Object defaultValue(Class<?> var0) {
      if (var0 == int.class) {
         return 0;
      } else if (var0 == long.class) {
         return 0L;
      } else if (var0 == boolean.class) {
         return Boolean.FALSE;
      } else if (var0 == double.class) {
         return 0.0;
      } else if (var0 == float.class) {
         return 0.0F;
      } else if (var0 == byte.class) {
         return (byte)0;
      } else if (var0 == short.class) {
         return (short)0;
      } else if (var0 == char.class) {
         return '\u0000';
      } else {
         throw new IllegalArgumentException("Class " + var0.getName() + " is not a primitive type");
      }
   }

   public static Class<?> RIORCICRCICRRIORHICHHHROHOCOCO(Class<?> var0) {
      if (var0 == int.class) {
         return Integer.class;
      } else if (var0 == long.class) {
         return Long.class;
      } else if (var0 == boolean.class) {
         return Boolean.class;
      } else if (var0 == double.class) {
         return Double.class;
      } else if (var0 == float.class) {
         return Float.class;
      } else if (var0 == byte.class) {
         return Byte.class;
      } else if (var0 == short.class) {
         return Short.class;
      } else if (var0 == char.class) {
         return Character.class;
      } else {
         throw new IllegalArgumentException("Class " + var0.getName() + " is not a primitive type");
      }
   }

   public static Class<?> CCHRIRHIHICCROIHCIROCHHHIIOOOO(Class<?> var0) {
      if (var0.isPrimitive()) {
         return var0;
      } else if (var0 == Integer.class) {
         return int.class;
      } else if (var0 == Long.class) {
         return long.class;
      } else if (var0 == Boolean.class) {
         return boolean.class;
      } else if (var0 == Double.class) {
         return double.class;
      } else if (var0 == Float.class) {
         return float.class;
      } else if (var0 == Byte.class) {
         return byte.class;
      } else if (var0 == Short.class) {
         return short.class;
      } else {
         return var0 == Character.class ? char.class : null;
      }
   }

   @Deprecated
   public static void ORHIICHHOORORCHROCCICIIICCRHHI(Member var0) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, false);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Member var0, boolean var1) {
      AccessibleObject var2 = (AccessibleObject)var0;

      try {
         Class var3 = var0.getDeclaringClass();
         boolean var7 = Modifier.isPublic(var0.getModifiers()) && Modifier.isPublic(var3.getModifiers());
         if (!var7 || var1 && !IIHRORROCCCIOOHICIHRRROIIIOIOC(var3)) {
            var2.setAccessible(true);
         }
      } catch (SecurityException var5) {
         if (!var2.isAccessible()) {
            Class var4 = var0.getDeclaringClass();
            throw new IllegalArgumentException("Cannot access " + var0 + " (from class " + var4.getName() + "; failed to set access: " + var5.getMessage());
         }
      } catch (RuntimeException var6) {
         if ("InaccessibleObjectException".equals(var6.getClass().getSimpleName())) {
            throw new IllegalArgumentException(
               String.format(
                  "Failed to call `setAccess()` on %s '%s' (of class %s) due to `%s`, problem: %s",
                  var0.getClass().getSimpleName(),
                  var0.getName(),
                  HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(var0.getDeclaringClass()),
                  var6.getClass().getName(),
                  var6.getMessage()
               ),
               var6
            );
         }

         throw var6;
      }
   }

   public static boolean OOCCHCHCHICHHCOORHRCOIRIOIORHR(Class<?> var0) {
      return Enum.class.isAssignableFrom(var0);
   }

   public static Class<? extends Enum<?>> CIHOHRHCCIIHROIICOIICCHCHRHHOH(EnumSet<?> var0) {
      return !var0.isEmpty()
         ? ORHIICHHOORORCHROCCICIIICCRHHI((Enum<?>)var0.iterator().next())
         : CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCROHHOCIIIRIIIOHHIHRIICOCCOC.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0);
   }

   public static Class<? extends Enum<?>> CCCRIROROCORHRRIIOCIOHRCROIOHH(EnumMap<?, ?> var0) {
      return !var0.isEmpty()
         ? ORHIICHHOORORCHROCCICIIICCRHHI((Enum<?>)var0.keySet().iterator().next())
         : CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCROHHOCIIIRIIIOHHIHRIICOCCOC.RCOORCCHCORROOCRICIICHHOIOROOI(var0);
   }

   public static Class<? extends Enum<?>> ORHIICHHOORORCHROCCICIIICCRHHI(Enum<?> var0) {
      return (Class<? extends Enum<?>>)var0.getDeclaringClass();
   }

   public static Class<? extends Enum<?>> ICCIOCIRCHHIIHHHOHIOROOHHROOHO(Class<?> var0) {
      if (var0.getSuperclass() != Enum.class) {
         var0 = var0.getSuperclass();
      }

      return var0;
   }

   public static <T extends Annotation> Enum<?> CRHHIICHIHHRROHRRHCORCOHRCHCIO(Class<Enum<?>> var0, Class<T> var1) {
      Field[] var2 = var0.getDeclaredFields();

      for (Field var6 : var2) {
         if (var6.isEnumConstant()) {
            Annotation var7 = var6.getAnnotation(var1);
            if (var7 != null) {
               String var8 = var6.getName();

               for (Enum var12 : (Enum[])var0.getEnumConstants()) {
                  if (var8.equals(var12.name())) {
                     return var12;
                  }
               }
            }
         }
      }

      return null;
   }

   public static boolean OOHRRIRIOIIHORRCIOHRHCIOCIICCC(Object var0) {
      return var0 == null || OOHIHCORCHOOIHOOHOOHICIHORIRRC(var0.getClass());
   }

   public static boolean OOHIHCORCHOOIHOOHOOHICIHORIRRC(Class<?> var0) {
      return var0.getAnnotation(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class
         )
         != null;
   }

   public static boolean IIHRORROCCCIOOHICIHRRROIIIOIOC(Class<?> var0) {
      String var1 = var0.getName();
      return var1.startsWith("java.") || var1.startsWith("javax.");
   }

   public static boolean IIRIHOROHRORRIHHHICOCCOCCIIHCR() {
      try {
         return OHHIIRHOCORRIHCRCRHRCIOORCRCOI() >= 17;
      } catch (Throwable var1) {
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IICORCHRCRCHRIRHCRRORIIRORCHCC(var1);
         System.err.println("Failed to determine JDK major version, assuming pre-JDK-17; problem: " + var1);
         return false;
      }
   }

   public static int OHHIIRHOCORRIHCRCRHRCIOORCRCOI() {
      String var0;
      try {
         var0 = System.getProperty("java.version");
      } catch (SecurityException var5) {
         throw new IllegalStateException("Could not access 'java.version': cannot determine JDK major version");
      }

      if (var0.startsWith("1.")) {
         return 8;
      } else {
         int var1 = var0.indexOf(".");
         String var2 = var1 < 0 ? var0 : var0.substring(0, var1);

         try {
            return Integer.parseInt(var2);
         } catch (NumberFormatException var4) {
            throw new IllegalStateException("Invalid JDK version String '" + var0 + "' cannot determine JDK major version");
         }
      }
   }

   public static boolean RRCRRRIIORCCHCOHHCOCCORCCOIIIH(Class<?> var0) {
      return !Modifier.isStatic(var0.getModifiers()) && HIIOICRCCICCIHHCHIOIOCROHIRRRO(var0) != null;
   }

   @Deprecated
   public static String getPackageName(Class<?> var0) {
      Package var1 = var0.getPackage();
      return var1 == null ? null : var1.getName();
   }

   public static boolean HIHORHCOOHICHOIOORCRCIRRRRHIOI(Class<?> var0) {
      return !CORIHOICIHRRCRRHHRROHCICCHRRCC(var0) && var0.getEnclosingMethod() != null;
   }

   @Deprecated
   public static Field[] HOOIOIORCICCRRCIOCCRCIROIIHCIC(Class<?> var0) {
      return var0.getDeclaredFields();
   }

   @Deprecated
   public static Method[] getDeclaredMethods(Class<?> var0) {
      return var0.getDeclaredMethods();
   }

   public static Annotation[] ROOOOIRORIROCOHRHROOCCICIORCCO(Class<?> var0) {
      return CORIHOICIHRRCRRHHRROHCICCHRRCC(var0) ? RIOOCRCORIRRHHCIHCROOOCHROORRH : var0.getDeclaredAnnotations();
   }

   public static Method[] RHCOIROOROIIIORIOOIRRRRRHCIIHH(Class<?> var0) {
      try {
         return var0.getDeclaredMethods();
      } catch (NoClassDefFoundError var7) {
         ClassLoader var2 = Thread.currentThread().getContextClassLoader();
         if (var2 == null) {
            return ORHIICHHOORORCHROCCICIIICCRHHI(var0, var7);
         } else {
            Class var3;
            try {
               var3 = var2.loadClass(var0.getName());
            } catch (ClassNotFoundException var6) {
               var7.addSuppressed(var6);
               return ORHIICHHOORORCHROCCICIIICCRHHI(var0, var7);
            }

            try {
               return var3.getDeclaredMethods();
            } catch (Exception var5) {
               return ORHIICHHOORORCHROCCICIIICCRHHI(var0, var5);
            }
         }
      } catch (Exception var8) {
         return ORHIICHHOORORCHROCCICIIICCRHHI(var0, var8);
      }
   }

   private static Method[] ORHIICHHOORORCHROCCICIIICCRHHI(Class<?> var0, Throwable var1) {
      throw new IllegalArgumentException(
         String.format("Failed on call to `getDeclaredMethods()` on class `%s`, problem: (%s) %s", var0.getName(), var1.getClass().getName(), var1.getMessage()),
         var1
      );
   }

   public static CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] OOOCRHICIIHOIOOHRIHORRICHRHORO(Class<?> var0) {
      if (!var0.isInterface() && !CORIHOICIHRRCRRHHRROHCICCHRRCC(var0)) {
         Constructor[] var1 = var0.getDeclaredConstructors();
         int var2 = var1.length;
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var3 = new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR[var2];

         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1[var4]);
         }

         return var3;
      } else {
         return CCIROOROCIICRRIHRRICCHHRIRRHHC;
      }
   }

   public static Class<?> CROROCOICOOORCOOCROCCIOHICORHC(Class<?> var0) {
      return CORIHOICIHRRCRRHHRROHCICCHRRCC(var0) ? null : var0.getDeclaringClass();
   }

   public static Type HIIRRCRRCIICRRIRICCOHRROHIOICO(Class<?> var0) {
      return var0.getGenericSuperclass();
   }

   public static Type[] RCOICOIHROHHHRHRHHIHIHOHOCHIOH(Class<?> var0) {
      return var0.getGenericInterfaces();
   }

   public static Class<?> HIIOICRCCICCIHHCHIOIOCROHIRRRO(Class<?> var0) {
      return CORIHOICIHRRCRRHHRROHCICCHRRCC(var0) ? null : var0.getEnclosingClass();
   }

   private static Class<?>[] RIIRCCRRCRHOHIOOHIHCCCOHIRROCH(Class<?> var0) {
      return var0.getInterfaces();
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI {
      static final CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI CCCROHHOCIIIRIIIOHHIHRIICOCCOC = new CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI();
      private final Field IOIHOOHCHORRIOCOROCOCHCOORCROO;
      private final Field HHCRIRCHHCORHROCOHCCHCIOROROHC;
      private final String RRIICCHOHCCOCIIOOIRIRCIRCCRIHC;
      private final String CIROIIHRIORHHOCORRIHROORIIOOOR;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         Field var1 = null;
         String var2 = null;

         try {
            var1 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumSet.class, "elementType", Class.class);
         } catch (Exception var5) {
            var2 = var5.toString();
         }

         this.IOIHOOHCHORRIOCOROCOCHCOORCROO = var1;
         this.RRIICCHOHCCOCIIOOIRIRCIRCCRIHC = var2;
         var1 = null;
         var2 = null;

         try {
            var1 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(EnumMap.class, "keyType", Class.class);
         } catch (Exception var4) {
            var2 = var4.toString();
         }

         this.HHCRIRCHHCORHROCOHCCHCIOROROHC = var1;
         this.CIROIIHRIORHHOCORRIHROORIIOOOR = var2;
      }

      public Class<? extends Enum<?>> CCCRIROROCORHRRIIOCIOHRCROIOHH(EnumSet<?> var1) {
         if (this.IOIHOOHCHORRIOCOROCOCHCOORCROO != null) {
            return (Class<? extends Enum<?>>)this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.IOIHOOHCHORRIOCOROCOCHCOORCROO);
         } else {
            throw new IllegalStateException(
               "Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + this.RRIICCHOHCCOCIIOOIRIRCIRCCRIHC
            );
         }
      }

      public Class<? extends Enum<?>> RCOORCCHCORROOCRICIICHHOIOROOI(EnumMap<?, ?> var1) {
         if (this.HHCRIRCHHCORHROCOHCCHCIOROROHC != null) {
            return (Class<? extends Enum<?>>)this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.HHCRIRCHHCORHROCOHCCHCIOROROHC);
         } else {
            throw new IllegalStateException(
               "Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + this.CIROIIHRIORHHOCORRIHROORIIOOOR
            );
         }
      }

      private Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, Field var2) {
         try {
            return var2.get(var1);
         } catch (Exception var4) {
            throw new IllegalArgumentException(var4);
         }
      }

      private static Field RHCIRCIHHHIORORHORCHCOIHCRHRHR(Class<?> var0, String var1, Class<?> var2) {
         Field[] var3 = var0.getDeclaredFields();

         for (Field var7 : var3) {
            if (var1.equals(var7.getName()) && var7.getType() == var2) {
               var7.setAccessible(true);
               return var7;
            }
         }

         throw new IllegalStateException(String.format("No field named '%s' in class '%s'", var1, var0.getName()));
      }
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      public final Constructor<?> CCHCCCOOIOOORICROICHRICHROHIHC;
      private transient Annotation[] ORRCHRROHROOIHICOORICRICCOIHCC;
      private transient Annotation[][] IICHCCRROCCOOCIHICHCIOCIORCOIO;
      private int OIRRHORCOCCOHRCHOOCOCIOOORRIRR = -1;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Constructor<?> var1) {
         this.CCHCCCOOIOOORICROICHRICHROHIHC = var1;
      }

      public Constructor<?> RRCOCHHCCRRCRHCRIOCROHRCIHIRRC() {
         return this.CCHCCCOOIOOORICROICHRICHROHIHC;
      }

      public int CCCIOOHRCOIOCCIROIRCROCICOCCHH() {
         int var1 = this.OIRRHORCOCCOHRCHOOCOCIOOORRIRR;
         if (var1 < 0) {
            var1 = this.CCHCCCOOIOOORICROICHRICHROHIHC.getParameterCount();
            this.OIRRHORCOCCOHRCHOOCOCIOOORRIRR = var1;
         }

         return var1;
      }

      public Class<?> getDeclaringClass() {
         return this.CCHCCCOOIOOORICROICHRICHROHIHC.getDeclaringClass();
      }

      public Annotation[] getDeclaredAnnotations() {
         Annotation[] var1 = this.ORRCHRROHROOIHICOORICRICCOIHCC;
         if (var1 == null) {
            var1 = this.CCHCCCOOIOOORICROICHRICHROHIHC.getDeclaredAnnotations();
            this.ORRCHRROHROOIHICOORICRICCOIHCC = var1;
         }

         return var1;
      }

      public Annotation[][] getParameterAnnotations() {
         Annotation[][] var1 = this.IICHCCRROCCOOCIHICHCIOCIORCOIO;
         if (var1 == null) {
            var1 = this.CCHCCCOOIOOORICROICHRICHROHIHC.getParameterAnnotations();
            this.IICHCCRROCCOOCIHICHCIOCIORCOIO = var1;
         }

         return var1;
      }
   }
}
