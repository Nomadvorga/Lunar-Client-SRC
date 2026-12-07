package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import lombok.Generated;
import org.intellij.lang.annotations.Subst;
import org.jspecify.annotations.Nullable;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.options.Option;
import recovered.nativegui.options.OptionGroup;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Setting extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Setting>, Parent extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Setting, Parent>>
   implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<Setting, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Parent> {
   private final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Setting> IIIIHRICIRHRHRCOHRIHHRRRHRHHCO;
   private final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Setting, Parent> IIROIIHRRRHOCCRHCHOHCCIRHCHCCH;
   private final LinkedList<Setting> OROCRIOHRORHRCOOHCROIRRHHIORCO = new LinkedList<>();

   @Override
   public Setting OHICCRROROHOORIOHHOIHIHHIRCOHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      Consumer<Parent> var2
   ) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var2, null
      );
      if (var3 != null) {
         return (Setting)var3;
      }

      OptionGroup var4 = new OptionGroup(var1);
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var4, var2);
   }

   @Override
   public Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      Consumer<Parent> var3
   ) {
      if (var2.getType() != com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SOLID) {
         throw new IllegalArgumentException("Category icons must be of type 'solid'");
      }

      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var3, var1x -> var1x.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var2)
      );
      if (var4 != null) {
         return (Setting)var4;
      }

      Option var5 = new OptionGroup(var1).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var2);
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var3);
   }

   @Override
   public Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<String> var1, Consumer<Parent> var2) {
      OptionGroup var3 = new OptionGroup("dynamicCategory").IOOIRIRICCIHRCHRIRIROHIRHICROH(var1);
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var2);
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Consumer<HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, Parent>> var1, Consumer<Setting> var2) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<>(
         this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO, this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH
      );
      var1.accept(var3);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var2);
   }

   public Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Option<?> var1, Consumer<Parent> var2) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var1x -> var1x.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1));
   }

   public Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Option<?> var1, Consumer<Parent> var2, Consumer<Setting> var3) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(var1);
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var4);
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO var5 = this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH
         .apply(
            new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<>(
               this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO, this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH
            ),
            var4
         );
      var2.accept(var5);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var3);
      return (Setting)var4;
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, ?> var1, Consumer<Setting> var2) {
      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 : var1.HICIORRRCRCRHCRRIOIIOROCCROHII()) {
         if (var5 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6
            && var6.RHCORROHCCICOHHCICRIOIRIICHOHI().isEmpty()) {
            var2.accept(var5);
         }

         this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var5);
      }
   }

   public Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Option<?>... var1) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(var1);
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(0, (Setting)var2);
      return (Setting)var2;
   }

   public Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Option<?> var1, Option<?>... var2) {
      for (int var3 = 0; var3 < this.OROCRIOHRORHRCOOHCROIRRHHIORCO.size(); var3++) {
         com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.OROCRIOHRORHRCOOHCROIRRHHIORCO
            .get(var3);
         if (var4 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5
            )
          {
            List var6 = var5.ICHCCIHRRRICCCRIHCHIIRICHCIOOI();

            for (int var7 = 0; var7 < var6.size(); var7++) {
               if (((Option)var6.get(var7)).equals(var1)) {
                  if (var7 == 0) {
                     com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var10 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
                        .apply(var2);
                     this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3, (Setting)var10);
                     return (Setting)var10;
                  }

                  com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var8 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var5.IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(
                     var7
                  );
                  this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3 + 1, (Setting)var8);
                  com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var9 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
                     .apply(var2);
                  this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3 + 1, (Setting)var9);
                  return (Setting)var9;
               }
            }
         }
      }

      return null;
   }

   public Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Option<?> var1, Option<?>... var2) {
      for (int var3 = 0; var3 < this.OROCRIOHRORHRCOOHCROIRRHHIORCO.size(); var3++) {
         com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.OROCRIOHRORHRCOOHCROIRRHHIORCO
            .get(var3);
         if (var4 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5
            )
          {
            List var6 = var5.ICHCCIHRRRICCCRIHCHIIRICHCIOOI();

            for (int var7 = 0; var7 < var6.size(); var7++) {
               if (((Option)var6.get(var7)).equals(var1)) {
                  if (var7 == var6.size() - 1) {
                     com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var10 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
                        .apply(var2);
                     this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3 + 1, (Setting)var10);
                     return (Setting)var10;
                  }

                  com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var8 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var5.IHOIIRCOCCHIHOOOHOCOIRRHOIICRI(
                     var7 + 1
                  );
                  this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3 + 1, (Setting)var8);
                  com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var9 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
                     .apply(var2);
                  this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add(var3 + 1, (Setting)var9);
                  return (Setting)var9;
               }
            }
         }
      }

      return null;
   }

   public Setting CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Option<?>... var1) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(var1);
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var2);
      return (Setting)var2;
   }

   public Setting OHHOHHIRRROCOCORCOCHCCIOCOOROI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1
   ) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(new OptionGroup(var1).IHHHIRHHHORIOIRIRIRHORHRIOHOHO());
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var2);
      return (Setting)var2;
   }

   public Setting HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      int var2
   ) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(new OptionGroup(var1).IHHHIRHHHORIOIRIRIRHORHRIOHOHO().IRCCOOCOOCCCHIHOIHIIRIHOHCHCII(var2));
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var3);
      return (Setting)var3;
   }

   public Setting RRCIRCHOIRHHCORIOICOROIHOROCOO() {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(new OptionGroup());
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var1);
      return (Setting)var1;
   }

   public Setting OIHOICORIIRHIIRIOIIOOIRCCORRIR() {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(new OptionGroup().OHHCHCCHOCRCCICOIOCOIIOHORCOHC());
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var1);
      return (Setting)var1;
   }

   @Override
   public List<Setting> HICIORRRCRCRHCRRIOIIOROCCROHII() {
      return this.OROCRIOHRORHRCOOHCROIRRHHIORCO;
   }

   @Override
   public Setting OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      @Subst("generalOptions") com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 = var1.getIcon();
      if (var2.getType() != com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SOLID) {
         throw new IllegalArgumentException("Category icons must be of type 'solid'");
      } else {
         com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1.getName(), (Consumer<Parent>)null, var1x -> var1x.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var2)
         );
         if (var3 != null) {
            var3.IOCOIHCIHCHCIHOOICIHHHOCORHCOH(true);
            return (Setting)var3;
         } else {
            Option var4 = new OptionGroup(var1.getName()).OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var2);
            com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
               .apply(var4);
            this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var5);
            var5.IOCOIHCIHCHCIHOOICIHHHOCORHCOH(true);
            return (Setting)var5;
         }
      }
   }

   @Override
   public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(Option<?> var1) {
      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 : this.OROCRIOHRORHRCOOHCROIRRHHIORCO) {
         if (var3 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4
            )
          {
            var4.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().remove(var1);
            var4.RHCORROHCCICOHHCICRIOIRIICHOHI().remove(var1);
         }
      }
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Option<?> var1, Option<?>... var2) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(var2);
      var3.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1);
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var3);
   }

   @Override
   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Option<?> var1, Option<?>... var2) {
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO
         .apply(var1);
      var3.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var2);
      this.OROCRIOHRORHRCOOHCROIRRHHIORCO.add((Setting)var3);
   }

   private @Nullable Setting CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, @Nullable Consumer<Parent> var2, @Nullable Consumer<OptionGroup> var3) {
      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 : this.OROCRIOHRORHRCOOHCROIRRHHIORCO) {
         if (var5 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6
            && var6.RHCORROHCCICOHHCICRIOIRIICHOHI().isEmpty()) {
            for (Option var8 : var6.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
               if (var8 instanceof OptionGroup var9 && var9.getId().equals(var1)) {
                  if (var2 != null) {
                     ICOIIRIRRICCHHCCHRIHCHIROCOOHO var10 = this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH
                        .apply(
                           new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<>(
                              this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO, this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH
                           ),
                           var5
                        );
                     var2.accept(var10);
                     this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var10, var1x -> var1x.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var8));
                  }

                  if (var3 != null) {
                     var3.accept(var9);
                  }

                  return (Setting)var5;
               }
            }
         }
      }

      return null;
   }

   @Override
   public Map<Option<?>, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> ORICOCHHIOCOICHORCIOHRIICOCCRC() {
      LinkedHashMap var1 = new LinkedHashMap();

      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 : this.OROCRIOHRORHRCOOHCROIRRHHIORCO) {
         if (var3 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4
            )
          {
            ArrayList var5 = new ArrayList();
            List var6 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var4.ICHCCIHRRRICCCRIHCHIIRICHCIOOI());

            for (Option var8 : var4.RHCORROHCCICOHHCICRIOIRIICHOHI()) {
               com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var9 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var1.get(
                  var8
               );
               if (var9 == null) {
                  var9 = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
                     new ArrayList<>(), var8, new ArrayList<>(var6), null, false, false
                  );
                  var1.put(var8, var9);
                  var5.add(var9);
               } else {
                  var9.getChildren().addAll(var6);
                  var5.add(var9);
               }
            }

            for (Option var14 : var4.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
               com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var16 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var1.get(
                  var14
               );
               if (var16 == null) {
                  var1.put(
                     var14,
                     new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
                        new ArrayList<>(var5),
                        var14,
                        new ArrayList<>(),
                        var4.IIOHOIRHRHOOCCICHOCOOCRICIOICR(),
                        var4.HHCHHOROHHCOHHCHIROIRRHROICIOO(),
                        var4.OCCCCHHHHCOCIHOROCRCCHRRROHOCR()
                     )
                  );
               } else {
                  var16.RHCORROHCCICOHHCICRIOIRIICHOHI().addAll(var5);
                  BooleanSupplier var10 = var4.IIOHOIRHRHOOCCICHOCOOCRICIOICR();
                  if (var10 != null) {
                     BooleanSupplier var11 = var16.IIOHOIRHRHOOCCICHOCOOCRICIOICR();
                     if (var11 != null) {
                        var16.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(() -> var10.getAsBoolean() || var11.getAsBoolean());
                     } else {
                        var16.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var10);
                     }
                  }

                  var16.CIOOHROCRROCCORRIOOORORRCIRIOH(var16.HHCHHOROHHCOHHCHIROIRRHROICIOO() || var4.HHCHHOROHHCOHHCHIROIRRHROICIOO());
                  var16.ICOOIOIOOIHIRIICHRICCIHHRRHHCC(var4.OCCCCHHHHCOCIHOROCRCCHRRROHOCR());
               }
            }
         }
      }

      Iterator var12 = var1.values().iterator();

      while (var12.hasNext()) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var12.next(),
            var12
         );
      }

      return var1;
   }

   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      Iterator<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var2
   ) {
      if (var1.HHRHCOHCHCCOOCHCOIHORRICCRCCHR() instanceof OptionGroup var3 && !Objects.equals(var3.getId(), "")) {
         List var13 = var1.getChildren();
         if (!var1.HICOHICHCICICCIICOHICRRRIRHORO() && var13.isEmpty()) {
            var2.remove();
            return;
         }

         BooleanSupplier var5 = var1.IIOHOIRHRHOOCCICHOCOOCRICIOICR();
         boolean var6 = true;

         for (int var7 = 0; var7 < var13.size(); var7++) {
            com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var8 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var13.get(
               var7
            );
            if (var7 == 0 && var5 == null) {
               var5 = var8.IIOHOIRHRHOOCCICHOCOOCRICIOICR();
            } else if (var5 != null && !var5.equals(var8.IIOHOIRHRHOOCCICHOCOOCRICIOICR())) {
               var6 = false;
               break;
            }
         }

         if (var6) {
            var1.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var5);
         }

         if (!var1.RHCORROHCCICOHHCICRIOIRIICHOHI().isEmpty()) {
            BooleanSupplier var14 = null;
            Iterator var15 = var1.RHCORROHCCICOHHCICRIOIRIICHOHI().iterator();

            while (var15.hasNext()) {
               com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var9 = (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var15.next();
               Option var10 = var9.HHRHCOHCHCCOOCHCOIHORRICCRCCHR();
               if (var10 instanceof BooleanOption var11) {
                  if (var14 == null) {
                     var14 = () -> !var11.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() || var11.isHidden();
                  } else {
                     BooleanSupplier var12 = var14;
                     var14 = () -> (!var11.CRROCOHOCHOCHHCOCRCRHCOROOIIIR() || var11.isHidden()) && var12.getAsBoolean();
                  }
               } else if (var14 == null) {
                  var14 = var10::isHidden;
               } else {
                  BooleanSupplier var18 = var14;
                  var14 = () -> var10.isHidden() && var18.getAsBoolean();
               }

               var9.getChildren().remove(var1);
               var15.remove();
            }

            BooleanSupplier var16 = var1.IIOHOIRHRHOOCCICHOCOOCRICIOICR();
            if (var16 == null) {
               var1.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var14);
            } else if (var14 != null) {
               BooleanSupplier var17 = var14;
               var1.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(() -> var17.getAsBoolean() || var16.getAsBoolean());
            }
         }
      }
   }

   private List<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Map<Option<?>, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var1,
      List<Option<?>> var2
   ) {
      ArrayList var3 = new ArrayList();

      for (Option var5 : var2) {
         var3.add(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var5));
      }

      return var3;
   }

   private com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Map<Option<?>, com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var1,
      Option<?> var2
   ) {
      return var1.computeIfAbsent(
         var2,
         var0 -> new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            new ArrayList<>(), (Option<?>)var0, new ArrayList<>(), null, false, false
         )
      );
   }

   @Generated
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Setting> var1,
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Setting, Parent> var2
   ) {
      this.IIIIHRICIRHRHRCOHRIHHRRRHRHHCO = var1;
      this.IIROIIHRRRHOCCRHCHOHCCIRHCHCCH = var2;
   }

   @FunctionalInterface
   public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Setting extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Setting>, Parent extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO<Setting, Parent>> {
      Parent apply(
         HRIIORRRCCIIHRRIOHOHHIHROCIOHI<Setting, Parent> var1,
         com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<?> var2
      );
   }

   @FunctionalInterface
   public interface OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Builder extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC<Builder>>
      extends Function<Option<?>[], Builder> {
      Builder apply(Option<?>... var1);
   }
}
