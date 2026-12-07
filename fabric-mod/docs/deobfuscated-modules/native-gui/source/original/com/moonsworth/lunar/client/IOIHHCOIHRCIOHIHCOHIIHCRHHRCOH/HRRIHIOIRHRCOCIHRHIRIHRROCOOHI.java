package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<T> extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
   private List<T> options;
   private Function<T, String> OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = null;
   private final Function<String, T> ICRICRRIHHIRRCCCOOCIOIHHRRCOHH;

   public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(
      @RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, T var2, @NotNull Codec<T> var3, List<T> var4, @NotNull Function<String, T> var5
   ) {
      super(
         var1, var3, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, (T)var2
      );
      this.options = var4;
      this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH = var5;
   }

   public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<T> COCIOCRRHIIRIROIHICIROOIIHCHIR(Function<T, String> var1) {
      this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = var1;
      return this;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      Object var2 = this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH.apply(var1);
      super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)(var2 == null ? this.getDefaultValue() : var2));
   }

   public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.of(this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH.apply(var1));
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new CORCRIRHROCICICHRHCIRCIHRHCIIO<>(this, var1, this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = super.provide().getAsJsonObject();
      if (this.getValue() != null) {
         JsonArray var2 = new JsonArray();

         for (Object var4 : this.options) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("id", var4.toString());
            var5.addProperty("name", this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR != null ? this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR.apply((T)var4) : var4.toString());
            var5.addProperty("description", "");
            var2.add(var5);
         }

         var1.add("choices", var2);
      }

      return var1;
   }

   @Generated
   public void HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(List<T> var1) {
      this.options = var1;
   }

   @Generated
   public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Function<T, String> var1) {
      this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = var1;
   }

   @Generated
   public List<T> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return this.options;
   }

   @Generated
   public Function<T, String> OIIHCICHOCHCCIOHRORCCROIOIOOHO() {
      return this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR;
   }

   @Generated
   public Function<String, T> RRHCIROOIOHCOHROHIRHIOHRCICRRC() {
      return this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH;
   }
}
