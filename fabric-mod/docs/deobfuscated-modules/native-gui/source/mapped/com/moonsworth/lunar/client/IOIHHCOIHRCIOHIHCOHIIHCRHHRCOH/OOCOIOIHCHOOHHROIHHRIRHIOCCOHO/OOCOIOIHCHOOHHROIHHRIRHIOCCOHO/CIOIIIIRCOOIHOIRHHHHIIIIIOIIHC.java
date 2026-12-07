package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import it.unimi.dsi.fastutil.Pair;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.intellij.lang.annotations.Subst;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.options.Option;

public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Setting extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Setting>, Node extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Node>, Parent extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Setting, Parent>>
   extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, Parent> {
   Setting OHICCRROROHOORIOHHOIHIHHIRCOHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      Consumer<Parent> var2
   );

   Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      Consumer<Parent> var3
   );

   Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<String> var1, Consumer<Parent> var2);

   default Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, Consumer<Parent> var2
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1.getName(), var1.getIcon(), var2);
   }

   Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      @Subst("generalOptions") com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   );

   void CRHICOOOCRHRIIHHOHHCRHICHIHROC(Option<?> var1);

   void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Option<?> var1, Option<?>... var2);

   void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Option<?> var1, Option<?>... var2);

   Map<Option<?>, Node> ORICOCHHIOCOICHORCIOHRIICOCCRC();

   static <N extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Option<?>>, P> Set<Option<?>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Map<Option<?>, N> var0, Map<Option<?>, P> var1, Predicate<P> var2
   ) {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, var2x -> {
         Object var3 = var1.get(var2x);
         return var3 != null && var2.test(var3);
      });
   }

   static <N extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Option<?>>> Set<Option<?>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Map<Option<?>, N> var0, Predicate<Option<?>> var1
   ) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (Entry var4 : var0.entrySet()) {
         if (var1.test((Option)var4.getKey())) {
            var2.add((Option)var4.getKey());
         }
      }

      return var2;
   }

   static Set<Option<?>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Map<Option<?>, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var0,
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Option<?>>, ?> var1,
      boolean var2,
      @Nullable Consumer<Option<?>> var3
   ) {
      if (var2) {
         Pair var4 = var1.HHIICHROIRHHCIRCIIOCOOHICCRIOC(var0);
         var0 = (Map)var4.key();
         if (var3 != null) {
            for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var6 : (Collection)var4.value()) {
               var3.accept(var6.HHRHCOHCHCCOOCHCOIHORRICCRCCHR());
            }
         }
      }

      Map var7 = var1.CCIHRCIHIIRIRCCRORROORHRRRICCC(var0);

      for (Entry var9 : var7.entrySet()) {
         ((Option)var9.getKey())
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<?>)var9.getValue()
            );
      }

      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var7, var0, var0x -> var0x.RHCORROHCCICOHHCICRIOIRIICHOHI().isEmpty());
   }
}
