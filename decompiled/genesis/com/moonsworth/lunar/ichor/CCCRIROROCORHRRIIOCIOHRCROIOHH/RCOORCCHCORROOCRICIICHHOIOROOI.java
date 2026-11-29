package com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.cadixdev.bombe.provider.ClassProvider;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.model.Mapping;

public interface RCOORCCHCORROOCRICIICHHOIOROOI {
   Map<String, String> COIIHHICRRRHRRCHHOIIORHHICIOOO();

   Map<String, String> IRRHCRICICCRRHCHHIOOICCHHCRRCI();

   default void RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var1, String var2, List<String> var3) {
      com.moonsworth.lunar.ichor.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var4 = var1.RCHHHHRIORHORIICHCCORHORROIIIH(var2);
      var4.handleFileConsumer(var1, var2, (var2x, var3x) -> {
         for (String var5 : var3) {
            if (var2x.startsWith(var5) && var2x.endsWith(".class")) {
               try {
                  this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var3x.get(), var2x);
                  break;
               } catch (Exception var7) {
                  throw new IllegalStateException("Failed to read inheritance map from file " + var2x, var7);
               }
            }
         }
      });
   }

   default void CIHOHRHCCIIHROIICOIICCHCHRHHOH(byte[] var1, String var2) {
      if (var1 != null) {
         String var3 = var2.substring(0, var2.indexOf(46));
         com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHRHORRHHRICOCIHCHORICOCRHRCCO(var1)
            .ifPresent(var2x -> this.COIIHHICRRRHRRCHHOIIORHHICIOOO().put(var3, var2x));
      }
   }

   default void RHCIRCIHHHIORORHORCHCOIHCRHRHR(MappingSet var1, ClassProvider var2) {
      for (Entry var4 : this.COIIHHICRRRHRRCHHOIIORHHICIOOO().entrySet()) {
         String var5 = (String)var4.getKey();
         String var6 = var1.getClassMapping((String)var4.getValue()).map(Mapping::getFullDeobfuscatedName).orElse((String)var4.getValue());
         this.IRRHCRICICCRRHCHHIOOICCHHCRRCI().put(var5, var6);
         Set var7 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var2);
         var7.forEach(
            var3 -> OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var3, var5, var1, var1, var1xx -> com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1xx, var2)
               )
         );
      }
   }

   default void OROIHROHIRIOOOCCICOOOICHRCOCHI(MappingSet var1) {
      HashMap var2 = new HashMap();
      this.COIIHHICRRRHRRCHHOIIORHHICIOOO().forEach((var2x, var3) -> {
         String var4 = var1.getClassMapping(var2x).map(Mapping::getFullDeobfuscatedName).orElse(var2x);
         String var5 = var1.getClassMapping(var3).map(Mapping::getFullDeobfuscatedName).orElse(var3);
         var2.put(var4, var5);
      });
      this.COIIHHICRRRHRRCHHOIIORHHICIOOO().clear();
      this.COIIHHICRRRHRRCHHOIIORHHICIOOO().putAll(var2);
   }
}
