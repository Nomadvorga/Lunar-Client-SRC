package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.intellij.lang.annotations.Subst;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<Boolean> {
   private final List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> ICRRIORIIIIORCHHOCOHIICRCHCOOH;

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>... var2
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
      List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var2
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
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
         this, var1
      );
   }

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      @Subst("optionId") String var1, String var2, final String var3, HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>... var4
   ) {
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

   public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1) {
      if (!this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.contains(var1)) {
         this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.add(var1);
      }

      this.CCOORIHORHOCIHRHIHCCCRCRIROCRR();
   }

   public void CCOORIHORHOCIHRHIHCCCRCRIROCRR() {
      ArrayList var1 = new ArrayList<>(this.ICRRIORIIIIORCHHOCOHIICRCHCOOH);
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.clear();

      for (int var2 = var1.size() - 1; var2 >= 0; var2--) {
         HHIICHROIRHHCIRCIIOCOOHICCRIOC var3 = (HHIICHROIRHHCIRCIIOCOOHICCRIOC)var1.get(var2);
         if (var3 instanceof HRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.add(var3);
            var1.remove(var2);
         }
      }

      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.sort(Comparator.comparing(HHIICHROIRHHCIRCIIOCOOHICCRIOC::getId));
      var1.sort(Comparator.comparing(HHIICHROIRHHCIRCIIOCOOHICCRIOC::getId));
      this.ICRRIORIIIIORCHHOCOHIICRCHCOOH.addAll(var1);
   }

   public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return Collections.unmodifiableList(this.ICRRIORIIIIORCHHOCOHIICRCHCOOH);
   }

   @Override
   public void reset() {
      super.reset();

      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var2 : this.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
         var2.reset();
      }
   }

   @Override
   public boolean isDefault() {
      if (!super.isDefault()) {
         return false;
      }

      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var2 : this.ICHCCIHRRRICCCRIHCHIIRICHCIOOI()) {
         if (!var2.isDefault()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public List<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> getChildren() {
      return this.ICRRIORIIIIORCHHOCOHIICRCHCOOH;
   }
}
