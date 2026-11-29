package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;

public final class IHCOHCICCORIIRCIRIORIICICHOIRC implements Serializable {
   private static final long IOROIICIOHIOHOROHOHIIRCIRHIHRR = 1L;
   private final Class<Enum<?>> OROORIIHORRROOCOCIRHICOIROIRHH;
   private final Enum<?>[] IOOHORCICHIOICHROCHRRRHRCCRCOI;
   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[] ICCIIRCROOHRHOCCHIRHOIRCRCIIHC;
   private transient EnumMap<?, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR> HIIOCCIRCIHRHICROHHCORRRICHHOO;

   private IHCOHCICCORIIRCIRIORIICICHOIRC(
      Class<Enum<?>> var1, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[] var2
   ) {
      this.OROORIIHORRROOCOCIRHICOIROIRHH = var1;
      this.IOOHORCICHIOICHROCHRRRHRCCRCOI = (Enum<?>[])var1.getEnumConstants();
      this.ICCIIRCROOHRHOCCHIRHOIRCRCIIHC = var2;
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO var0, Class<Enum<?>> var1
   ) {
      return var0.OCHHHRRCORHOOIICIROCOCIORICCOH(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.WRITE_ENUMS_USING_TO_STRING
         )
         ? RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var1)
         : RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1);
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC RCOORCCHCORROOCRICIICHHOIOROOI(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var0,
      Class<Enum<?>> var1
   ) {
      Class var2 = CRRCORCHIOCRROCCCHRORCOORCCRCI.ICCIOCIRCHHIIHHHOHIOROOHHROOHO(var1);
      Enum[] var3 = (Enum[])var2.getEnumConstants();
      if (var3 == null) {
         throw new IllegalArgumentException("Cannot determine enum constants for Class " + var1.getName());
      } else {
         String[] var4 = var0.HOCIIROOIOOOCRIOHCIHIRHHCIIIRO().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3, new String[var3.length]);
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[] var5 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[var3.length];
         int var6 = 0;

         for (int var7 = var3.length; var6 < var7; var6++) {
            Enum var8 = var3[var6];
            String var9 = var4[var6];
            if (var9 == null) {
               var9 = var8.name();
            }

            if (var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IROORICIORORHHCIRCHOCRHIOOCHHR.WRITE_ENUMS_TO_LOWERCASE
            )) {
               var9 = var9.toLowerCase();
            }

            var5[var8.ordinal()] = var0.OCOIRCHHRHOCHORICICIRICCHHHCRI(var9);
         }

         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5);
      }
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var0,
      Class<Enum<?>> var1
   ) {
      Class var2 = CRRCORCHIOCRROCCCHRORCOORCCRCI.ICCIOCIRCHHIIHHHOHIOROOHHROOHO(var1);
      Enum[] var3 = (Enum[])var2.getEnumConstants();
      if (var3 == null) {
         throw new IllegalArgumentException("Cannot determine enum constants for Class " + var1.getName());
      } else {
         ArrayList var4 = new ArrayList(var3.length);

         for (Enum var8 : var3) {
            var4.add(var8.toString());
         }

         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var4);
      }
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var0,
      Class<Enum<?>> var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR var2
   ) {
      Class var3 = CRRCORCHIOCRROCCCHRORCOORCCRCI.ICCIOCIRCHHIIHHHOHIOROOHHROOHO(var1);
      Enum[] var4 = (Enum[])var3.getEnumConstants();
      if (var4 == null) {
         throw new IllegalArgumentException("Cannot determine enum constants for Class " + var1.getName());
      } else {
         ArrayList var5 = new ArrayList(var4.length);

         for (Enum var9 : var4) {
            var5.add(var2.ICRIHHIIIHRCHRRRCCORRRRRHROHHR(var9.name()));
         }

         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var5);
      }
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> var0,
      Class<Enum<?>> var1,
      List<String> var2
   ) {
      int var3 = var2.size();
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[] var4 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = var0.OCOIRCHHRHOCHORICICIRICCHHHCRI((String)var2.get(var5));
      }

      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4);
   }

   public static IHCOHCICCORIIRCIRIORIICICHOIRC RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<Enum<?>> var0, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR[] var1
   ) {
      return new IHCOHCICCORIIRCIRIORIICICHOIRC(var0, var1);
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      Enum<?> var1
   ) {
      return this.ICCIIRCROOHRHOCCHIRHOIRCRCIIHC[var1.ordinal()];
   }

   public Collection<com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR> values() {
      return Arrays.asList(this.ICCIIRCROOHRHOCCHIRHOIRCRCIIHC);
   }

   public List<Enum<?>> IICOOOOCCIIOOIRCHICRHHRRIIHHHC() {
      return Arrays.asList(this.IOOHORCICHIOICHROCHRRRHRCCRCOI);
   }

   public EnumMap<?, com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR> IICOICROIICRRHOROOCHOOORROHCRO() {
      EnumMap var1 = this.HIIOCCIRCIHRHICROHHCORRRICHHOO;
      if (var1 == null) {
         LinkedHashMap var2 = new LinkedHashMap();

         for (Enum var6 : this.IOOHORCICHIOICHROCHRRRHRCCRCOI) {
            var2.put(var6, this.ICCIIRCROOHRHOCCHIRHOIRCRCIIHC[var6.ordinal()]);
         }

         var1 = new EnumMap(var2);
      }

      return var1;
   }

   public Class<Enum<?>> CIHHCRIRCOHIOHHOHCICHRIRIRCORO() {
      return this.OROORIIHORRROOCOCIRHICOIROIRHH;
   }
}
