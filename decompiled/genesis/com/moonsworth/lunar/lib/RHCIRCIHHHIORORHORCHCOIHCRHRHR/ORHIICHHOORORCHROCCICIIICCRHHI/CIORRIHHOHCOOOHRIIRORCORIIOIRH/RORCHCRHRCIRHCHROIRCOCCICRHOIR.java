package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class RORCHCRHRCIRHCHROIRCOCCICRHOIR implements Serializable {
   private static final long ORICIRIOIROHIHOCCROROHHOHIIHIC = 1L;
   protected final Class<Enum<?>> CRRHOIHOHCOOIRHOORRCRHRHCOOOHO;
   protected final Enum<?>[] CHOCCRHICHIIOOCOCCRIOIIICIRHRO;
   protected final HashMap<String, Enum<?>> IHIOHIHIOORIHOHROCIHCRHHCORHOO;
   protected final Enum<?> IRCOIRRCCCIIRICCICIRIOIOCHRIOR;
   protected final boolean OCOHRCRIOCORIIRHOROCRHOCRCIRCO;
   protected final boolean IIRCCCORCOOCCOCRIHOCIRIIIHCRRC;

   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR(Class<Enum<?>> var1, Enum<?>[] var2, HashMap<String, Enum<?>> var3, Enum<?> var4, boolean var5, boolean var6) {
      this.CRRHOIHOHCOOIRHOORRCRHRHCOOOHO = var1;
      this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO = var2;
      this.IHIOHIHIOORIHOHROCIHCRHHCORHOO = var3;
      this.IRCOIRRCCCIIRICCICIRIOIOCHRIOR = var4;
      this.OCOHRCRIOCORIIRHOROCRHOCRCIRCO = var5;
      this.IIRCCCORCOOCCOCRIHOCIRIIIHCRRC = var6;
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR CCCRIROROCORHRRIIOCIOHRCROIOHH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<?> var1
   ) {
      return RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1);
   }

   protected static RORCHCRHRCIRHCHROIRCOCCICRHOIR RCOORCCHCORROOCRICIICHHOIOROOI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<?> var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
      boolean var3 = var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ACCEPT_CASE_INSENSITIVE_ENUMS
      );
      Class var4 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var1);
      Enum[] var5 = OROOIOIOHIIHICHRCORORHRRIRRRRI(var1);
      String[] var6 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, new String[var5.length]);
      String[][] var7 = new String[var6.length][];
      var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var7);
      HashMap var8 = new HashMap();
      int var9 = 0;

      for (int var10 = var5.length; var9 < var10; var9++) {
         Enum var11 = var5[var9];
         String var12 = var6[var9];
         if (var12 == null) {
            var12 = var11.name();
         }

         var8.put(var12, var11);
         String[] var13 = var7[var9];
         if (var13 != null) {
            for (String var17 : var13) {
               var8.putIfAbsent(var17, var11);
            }
         }
      }

      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var4, var5, var8, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4), var3, false);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<?> var1
   ) {
      return CRROROCORRCIRRHIIORHICIRIHICIH(var0, var1);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR CRRCORCHIOCRROCCCHRORCOORCCRCI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<Enum<?>> var1
   ) {
      return OCHHHRRCORHOOIICIROCOCIORICCOH(var0, var1);
   }

   private static RORCHCRHRCIRHCHROIRCOCCICRHOIR OCHHHRRCORHOOIICIROCOCIORICCOH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<Enum<?>> var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
      boolean var3 = var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ACCEPT_CASE_INSENSITIVE_ENUMS
      );
      Class var4 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var1);
      Enum[] var5 = OROOIOIOHIIHICHRCORORHRRIRRRRI(var1);
      HashMap var6 = new HashMap();
      int var7 = var5.length;

      while (--var7 >= 0) {
         Enum var8 = var5[var7];
         var6.put(String.valueOf(var7), var8);
      }

      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var4, var5, var6, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4), var3, false);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0,
      Class<?> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2
   ) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2);
   }

   private static RORCHCRHRCIRHCHROIRCOCCICRHOIR OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0,
      Class<?> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
      boolean var4 = var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ACCEPT_CASE_INSENSITIVE_ENUMS
      );
      Class var5 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var1);
      Enum[] var6 = OROOIOIOHIIHICHRCORORHRRIRRRRI(var1);
      HashMap var7 = new HashMap();
      int var8 = var6.length;

      while (--var8 >= 0) {
         Enum var9 = var6[var8];
         String var10 = var2.ICRIHHIIIHRCHRRRCCORRRRRHROHHR(var9.name());
         var7.put(var10, var9);
      }

      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var5, var6, var7, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var5), var4, false);
   }

   protected static RORCHCRHRCIRHCHROIRCOCCICRHOIR CRROROCORRCIRRHIIORHICIRIHICIH(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0, Class<?> var1
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
      boolean var3 = var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ACCEPT_CASE_INSENSITIVE_ENUMS
      );
      Class var4 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var1);
      Enum[] var5 = OROOIOIOHIIHICHRCORORHRRIRRRRI(var1);
      HashMap var6 = new HashMap();
      String[][] var7 = new String[var5.length][];
      if (var2 != null) {
         var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var5, var7);
      }

      int var8 = var5.length;

      while (--var8 >= 0) {
         Enum var9 = var5[var8];
         var6.put(var9.toString(), var9);
         String[] var10 = var7[var8];
         if (var10 != null) {
            for (String var14 : var10) {
               var6.putIfAbsent(var14, var9);
            }
         }
      }

      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(var4, var5, var6, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var4), var3, false);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0,
      Class<?> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CRROROCORRCIRRHIIORHICIRIHICIH var2
   ) {
      return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2);
   }

   protected static RORCHCRHRCIRHCHROIRCOCCICRHOIR OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0,
      Class<?> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CRROROCORRCIRRHIIORHICIRIHICIH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO();
      boolean var4 = var0.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ACCEPT_CASE_INSENSITIVE_ENUMS
      );
      Class var5 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var1);
      Enum[] var6 = OROOIOIOHIIHICHRCORORHRRIRRRRI(var1);
      HashMap var7 = new HashMap();
      int var8 = var6.length;

      while (--var8 >= 0) {
         Enum var9 = var6[var8];

         try {
            Object var10 = var2.getValue(var9);
            if (var10 != null) {
               var7.put(var10.toString(), var9);
            }
         } catch (Exception var11) {
            throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + var9 + ": " + var11.getMessage());
         }
      }

      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(
         var5, var6, var7, RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var5), var4, OOOCOHIOIIOORHCCOHCRCHICCIRCIO(var2.getRawType())
      );
   }

   public OCHHHRRCORHOOIICIROCOCIORICCOH ICRRRHOOOICHHIOIHRRIOOCRORHIRO() {
      return OCHHHRRCORHOOIICIROCOCIORICCOH.HCICOOROOIHHHHOCICIHRORRHCIRHC(this.IHIOHIHIOORIHOHROCIHCRHHCORHOO);
   }

   protected static Class<Enum<?>> OHICICOIHOHHOIIHRHHRRCRORIICOI(Class<?> var0) {
      return var0;
   }

   protected static Enum<?>[] OROOIOIOHIIHICHRCORORHRRIRRRRI(Class<?> var0) {
      Enum[] var1 = OHICICOIHOHHOIIHRHHRRCRORIICOI(var0).getEnumConstants();
      if (var1 == null) {
         throw new IllegalArgumentException("No enum constants for class " + var0.getName());
      } else {
         return var1;
      }
   }

   protected static Enum<?> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var0, Class<?> var1
   ) {
      return var0 != null ? var0.HRRHIRHIICRICHHIORIORIORRRIHRC(OHICICOIHOHHOIIHRHHRRCRORIICOI(var1)) : null;
   }

   protected static boolean OOOCOHIOIIOORHCCOHCRCHICCIRCIO(Class<?> var0) {
      if (var0.isPrimitive()) {
         var0 = CRRCORCHIOCRROCCCHRORCOORCCRCI.RIORCICRCICRRIORHICHHHROHOCOCO(var0);
      }

      return var0 == Long.class || var0 == Integer.class || var0 == Short.class || var0 == Byte.class;
   }

   @Deprecated
   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR(Class<Enum<?>> var1, Enum<?>[] var2, HashMap<String, Enum<?>> var3, Enum<?> var4, boolean var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   public Enum<?> CRCORCIIRORCOHCIHCICROIOHIRCCH(String var1) {
      Enum var2 = this.IHIOHIHIOORIHOHROCIHCRHHCORHOO.get(var1);
      return var2 == null && this.OCOHRCRIOCORIIRHOROCRHOCRCIRCO ? this.HIHCCHHIHCCCRRIRICICCCHOHORRHO(var1) : var2;
   }

   protected Enum<?> HIHCCHHIHCCCRRIRICICCCHOHORRHO(String var1) {
      for (Entry var3 : this.IHIOHIHIOORIHOHROCIHCRHHCORHOO.entrySet()) {
         if (var1.equalsIgnoreCase((String)var3.getKey())) {
            return (Enum<?>)var3.getValue();
         }
      }

      return null;
   }

   public Enum<?> OHOHIOCCCOHRRHCIOHIOCRRRIOCIHC(int var1) {
      return var1 >= 0 && var1 < this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO.length ? this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO[var1] : null;
   }

   public Enum<?> CCRCCHROOROHICHORCCCHHCIIHCHHI() {
      return this.IRCOIRRCCCIIRICCICIRIOIOCHRIOR;
   }

   public Enum<?>[] HHIHCRHHCROCCIROIRCRHIHIIOOHOR() {
      return this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO;
   }

   public List<Enum<?>> CHICOOORRHIIHCICOOOIOCORCIOIIH() {
      ArrayList var1 = new ArrayList(this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO.length);

      for (Enum var5 : this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO) {
         var1.add(var5);
      }

      return var1;
   }

   public Collection<String> RIIOIIICROIHCHIIOCIROOOOOOIHHO() {
      return this.IHIOHIHIOORIHOHROCIHCRHHCORHOO.keySet();
   }

   public Class<Enum<?>> CIHHCRIRCOHIOHHOHCICHRIRIRCORO() {
      return this.CRRHOIHOHCOOIRHOORRCRHRHCOOOHO;
   }

   public int HCCOIOOORHCOIHOIRROOCOCCCRCCHH() {
      return this.CHOCCRHICHIIOOCOCCRIOIIICIRHRO.length - 1;
   }

   public boolean CHHCOHORCCRHIIHCHHICRCRORCIHII() {
      return this.IIRCCCORCOOCCOCRIHOCIRIIIHCRRC;
   }
}
