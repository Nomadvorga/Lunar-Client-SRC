package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC {
   private static final int CRIOIHIIROICCCORHRHCHCIHIRHCHH = 1;
   private static final int RRHOHIORRRHRRICOIRROHCHRROHCRO = 2;
   private static final int RORIHCHRRHRCRRHRRHCHHIRIIIHOHR = 3;
   private static final int CCCRRCHHRHIIHIRHICOHIHRHCCCRCH = 4;
   private static final int CORHICOHCRIHRIHHHOORHHRRRROHOI = 5;
   private static final int CIOCROICCOHRHOOORRRRIRRIHROOHO = 6;
   private static final int RHIHOCCIRRICRHCHHORRCIORCCORRO = 7;
   private static final int OCHHCOCORRHIRHIOCOHIHORICCOCCO = 8;
   private static final int HHCRRIIOHIICOCHCROCIRRCROICOIR = 9;
   private static final int OIRHRIROIRRRIOOOHCHCRHCOCOOHOI = 10;
   public static final int IOIIRHCICOICCOOHHHIRHOCRHRRCRO = 11;
   private static final String OOCRIOCIIOHCHOHRRCOOCRHOHOOHHR = "java.util.Collections$";
   private static final String CRCOORICRRCOOCCHORICHROIRRRCOR = "java.util.Arrays$";
   private static final String RRORIHHOCICROOHHRHHROOHRICCIRR = "java.util.ImmutableCollections$";

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> RCOORCCHCORROOCRICIICHHOIOROOI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      String var2 = var1.OHCHHRHOCROIROIICIIHHRRHHCHCHC().getName();
      if (!var2.startsWith("java.util.")) {
         return null;
      } else {
         String var3 = HHOICIRIICOHCRICHOOIHCHCHHRORO(var2);
         if (var3 != null) {
            IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = null;
            String var5;
            if ((var5 = ROIIHCOCICHHICHCHRROCHORRROROC(var3)) != null) {
               if (var5.endsWith("Set")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(4, var1, Set.class);
               } else if (var5.endsWith("List")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(5, var1, List.class);
               }
            } else if ((var5 = IOROHIHOOHHIHRROIOCIOIOHHIOCOH(var3)) != null) {
               if (var5.endsWith("Set")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(1, var1, Set.class);
               } else if (var5.endsWith("List")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(2, var1, List.class);
               }
            } else if ((var5 = HOOHRROROIHCHHOHCCROOCRRCIIHOC(var3)) != null) {
               if (var5.endsWith("Set")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(7, var1, Set.class);
               } else if (var5.endsWith("List")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(9, var1, List.class);
               } else if (var5.endsWith("Collection")) {
                  var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(8, var1, Collection.class);
               }
            }

            return var4 == null
               ? null
               : new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(
                  var4
               );
         } else if ((var3 = ORRICCIHICRIIOICCCCCRIOCCICHCI(var2)) != null) {
            return var3.contains("List")
               ? new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(
                  RHCIRCIHHHIORORHORCHCOIHCRHRHR(11, var1, List.class)
               )
               : null;
         } else if ((var3 = ROHROROCCORICRROIOOOCOROCCHOHC(var2)) != null) {
            if (var3.contains("List")) {
               return new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(
                  RHCIRCIHHHIORORHORCHCOIHCRHRHR(11, var1, List.class)
               );
            } else {
               return var3.contains("Set")
                  ? new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(
                     RHCIRCIHHHIORORHORCHCOIHCRHRHR(4, var1, Set.class)
                  )
                  : null;
            }
         } else {
            return null;
         }
      }
   }

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR<?> RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI var0,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      String var2 = var1.OHCHHRHOCROIROIICIIHHRRHHCHCHC().getName();
      IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = null;
      String var3;
      if ((var3 = HHOICIRIICOHCRICHOOIHCHCHHRORO(var2)) != null) {
         String var5;
         if ((var5 = ROIIHCOCICHHICHCHRROCHORRROROC(var3)) != null) {
            if (var5.contains("Map")) {
               var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(6, var1, Map.class);
            }
         } else if ((var5 = IOROHIHOOHHIHRROIOCIOIOHHIOCOH(var3)) != null) {
            if (var5.contains("Map")) {
               var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(3, var1, Map.class);
            }
         } else if ((var5 = HOOHRROROIHCHHOHCCROOCRRCIIHOC(var3)) != null && var5.contains("Map")) {
            var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(10, var1, Map.class);
         }
      } else if ((var3 = ROHROROCCORICRROIOOOCOROCCHOHC(var2)) != null && var3.contains("Map")) {
         var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(6, var1, Map.class);
      }

      return var4 == null
         ? null
         : new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC<>(
            var4
         );
   }

   static IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      int var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, Class<?> var2
   ) {
      return new IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1.ICRCIICHCHRORCHIHHCRCCICRIIOII(var2));
   }

   private static String ORRICCIHICRIIOICCCCCRIOCCICHCI(String var0) {
      return var0.startsWith("java.util.Arrays$") ? var0.substring("java.util.Arrays$".length()) : null;
   }

   private static String HHOICIRIICOHCRICHOOIHCHCHHRORO(String var0) {
      return var0.startsWith("java.util.Collections$") ? var0.substring("java.util.Collections$".length()) : null;
   }

   private static String ROHROROCCORICRROIOOOCOROCCHOHC(String var0) {
      return var0.startsWith("java.util.ImmutableCollections$") ? var0.substring("java.util.ImmutableCollections$".length()) : null;
   }

   private static String IOROHIHOOHHIHRROIOCIOIOHHIOCOH(String var0) {
      return var0.startsWith("Singleton") ? var0.substring(9) : null;
   }

   private static String HOOHRROROIHCHHOHCCROOCRRCIIHOC(String var0) {
      return var0.startsWith("Synchronized") ? var0.substring(12) : null;
   }

   private static String ROIIHCOCICHHICHCHRROCHORRROROC(String var0) {
      return var0.startsWith("Unmodifiable") ? var0.substring(12) : null;
   }

   private static class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CRROROCORRCIRRHIIORHICIRIHICIH<Object, Object> {
      private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CCHCIRHIIIRCRRHOORHIOHRHHHHHOR;
      private final int IIROCOOHRCCCOICOOOIHIIHHOIHORC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         int var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
      ) {
         this.CCHCIRHIIIRCRRHOORHIOHRHHHHHOR = var2;
         this.IIROCOOHRCCCOICOOOIHIIHHOIHORC = var1;
      }

      @Override
      public Object convert(Object var1) {
         if (var1 == null) {
            return null;
         } else {
            switch (this.IIROCOOHRCCCOICOOOIHIIHHOIHORC) {
               case 1:
                  Set var5 = (Set)var1;
                  this.CRICRRHICOCHRHCROOOHIHOICOOCCI(var5.size());
                  return Collections.singleton(var5.iterator().next());
               case 2:
                  List var4 = (List)var1;
                  this.CRICRRHICOCHRHCROOOHIHOICOOCCI(var4.size());
                  return Collections.singletonList(var4.get(0));
               case 3:
                  Map var2 = (Map)var1;
                  this.CRICRRHICOCHRHCROOOHIHOICOOCCI(var2.size());
                  Entry var3 = (Entry)var2.entrySet().iterator().next();
                  return Collections.singletonMap(var3.getKey(), var3.getValue());
               case 4:
                  return Collections.unmodifiableSet((Set)var1);
               case 5:
                  return Collections.unmodifiableList((List)var1);
               case 6:
                  return Collections.unmodifiableMap((Map)var1);
               case 7:
                  return Collections.synchronizedSet((Set)var1);
               case 8:
                  return Collections.synchronizedCollection((Collection)var1);
               case 9:
                  return Collections.synchronizedList((List)var1);
               case 10:
                  return Collections.synchronizedMap((Map)var1);
               case 11:
               default:
                  return var1;
            }
         }
      }

      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CCCRIROROCORHRRIIOCIOHRCROIOHH(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1
      ) {
         return this.CCHCIRHIIIRCRRHOORHIOHRHHHHHOR;
      }

      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RCOORCCHCORROOCRICIICHHOIOROOI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.CIORRIHHOHCOOOHRIIRORCORIIOIRH var1
      ) {
         return this.CCHCIRHIIIRCRRHOORHIOHRHHHHHOR;
      }

      private void CRICRRHICOCHRHCROOOHIHOICOOCCI(int var1) {
         if (var1 != 1) {
            throw new IllegalArgumentException("Can not deserialize Singleton container from " + var1 + " entries");
         }
      }
   }
}
