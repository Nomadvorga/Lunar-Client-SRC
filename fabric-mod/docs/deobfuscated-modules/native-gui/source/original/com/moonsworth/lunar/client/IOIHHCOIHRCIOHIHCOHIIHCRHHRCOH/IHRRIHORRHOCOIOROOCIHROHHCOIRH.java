package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRIRRICCOHORHCCCIIOHOOCOIIROHI;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import lombok.Generated;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH<T> extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
   private Function<String, T> ORRCIRHCOOOOCOICHOHCROICICRIOH;
   private List<T> options;

   public IHRRIHORRHOCOIOROOCIHROHHCOIRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      T var3
   ) {
      super(
         var1, var2, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, (T)var3
      );
      this.options = new ArrayList<>();
   }

   public IHRRIHORRHOCOIOROOCIHROHHCOIRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      List<T> var3
   ) {
      super(var1, var2, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, null);
      this.options = var3;
   }

   public IHRRIHORRHOCOIOROOCIHROHHCOIRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      T var3,
      List<T> var4
   ) {
      super(
         var1, var2, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, (T)var3
      );
      this.options = var4;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      this.CHCHHICOCCCOCHRIHRICCOIHOIOCIO(var1).ifPresent(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
   }

   public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return this.ORRCIRHCOOOOCOICHOHCROICICRIOH != null ? Optional.ofNullable(this.ORRCIRHCOOOOCOICHOHCROICICRIOH.apply(var1)) : Optional.empty();
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new IRIRRICCOHORHCCCIIOHOOCOIIROHI<>(this, var1);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      JsonArray var2 = new JsonArray();

      for (Object var4 : this.options) {
         var2.add(var4.toString());
      }

      var1.add("choices", var2);
      return var1;
   }

   @Generated
   public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Function<String, T> var1) {
      this.ORRCIRHCOOOOCOICHOHCROICICRIOH = var1;
   }

   @Generated
   public void HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(List<T> var1) {
      this.options = var1;
   }

   @Generated
   public Function<String, T> IIHCCOCOOOCIIIOIHCIOORICCCCOOO() {
      return this.ORRCIRHCOOOOCOICHOHCROICICRIOH;
   }

   @Generated
   public List<T> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return this.options;
   }
}
