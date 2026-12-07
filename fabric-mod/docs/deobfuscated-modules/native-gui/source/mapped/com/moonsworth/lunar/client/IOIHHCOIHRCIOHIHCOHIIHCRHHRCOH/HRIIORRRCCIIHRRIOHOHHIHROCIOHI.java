package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.intellij.lang.annotations.Subst;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.Option;
import recovered.nativegui.widgets.OptionRow;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI extends Option<Boolean> {
   private final List<Option<?>> ICRRIORIIIIORCHHOCOHIICRCHCOOH;

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Option<?>... var2
   ) {
      super(
         var1,
         Codec.BOOL,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.UNKNOWN,
         false
      );
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH = new ArrayList<>(List.of(var2));
   }

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      List<Option<?>> var2
   ) {
      super(
         var1,
         Codec.BOOL,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.UNKNOWN,
         false
      );
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH = var2;
   }

   public Optional<Boolean> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this, var1);
   }

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Subst("optionId") String var1, String var2, final String var3, Option<?>... var4) {
      HRIIORRRCCIIHRRIOHOHHIHROCIOHI var5;
      if (this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.stream().anyMatch(var1x -> var1x instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI && var1x.getId().equals(var2))) {
         var5 = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.ICRRIORIIIIORCHHOCOHIICRCHCOOH
            .stream()
            .filter(var1x -> var1x instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI && var1x.getId().equals(var2))
            .findFirst()
            .get();
      } else {
         var5 = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.getId() + "." + var1, var4) {
            @Override
            public String getName() {
               return var3;
            }
         };
         var5.HIORHHOIOHCCIOCRRCCRRIHOOHICCR();
         this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var5);
      }

      this.CCOORIHORHOCIHRHIHCCCRCRIROCRR();
      return var5;
   }

   public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Option<?> var1) {
      if (!this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.contains(var1)) {
         this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.add(var1);
      }

      this.CCOORIHORHOCIHRHIHCCCRCRIROCRR();
   }

   public void CCOORIHORHOCIHRHIHCCCRCRIROCRR() {
      ArrayList var1 = new ArrayList<>(this.ICRRIORIIIIORCHHOCOHIICRCHCOOH);
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.clear();

      for (int var2 = var1.size() - 1; var2 >= 0; var2--) {
         Option var3 = (Option)var1.get(var2);
         if (var3 instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.add(var3);
            var1.remove(var2);
         }
      }

      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.sort(Comparator.comparing(Option::getId));
      var1.sort(Comparator.comparing(Option::getId));
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.addAll(var1);
   }

   public List<Option<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return Collections.unmodifiableList(this.ICRRIORIIIIORCHHOCOHIICRCHCOOH);
   }

   @Override
   public void reset() {
      super.reset();

      for (Option var2 : this.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
         var2.reset();
      }
   }

   @Override
   public boolean isDefault() {
      if (!super.isDefault()) {
         return false;
      }

      for (Option var2 : this.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
         if (!var2.isDefault()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public List<Option<?>> getChildren() {
      return this.ICRRIORIIIIORCHHOCOHIICRCHCOOH;
   }
}
