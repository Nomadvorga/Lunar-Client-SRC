package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<String> {
   private final ORICIOIIIIIORCHCICCRHRORRRCCHR HRIIOHORICRHCIHCIROICHHCORIHCR;
   private float width = -1.0F;

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1,
      Runnable var2
   ) {
      this(var1, (var1x, var2x, var3) -> {
         var2.run();
         return false;
      }, () -> false);
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1,
      float var2,
      Runnable var3
   ) {
      this(var1, (var1x, var2x, var3x) -> {
         var3.run();
         return false;
      }, () -> false);
      this.width = var2;
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1,
      ORICIOIIIIIORCHCICCRHRORRRCCHR var2
   ) {
      this(var1, var2, () -> false);
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1,
      float var2,
      ORICIOIIIIIORCHCICCRHRORRRCCHR var3
   ) {
      this(var1, var3, () -> false);
      this.width = var2;
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1,
      ORICIOIIIIIORCHCICCRHRORRRCCHR var2,
      BooleanSupplier var3
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.BUTTON,
         var1,
         var3
      );
      this.HRIIOHORICRHCIHCIROICHHCORIHCR = var2;
   }

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_BUTTONS
) String var1
   ) {
      this(var1, (var0, var1x, var2) -> false);
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return this.width == -1.0F
         ? new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            this, var1
         )
         : new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            this, var1, this.width
         );
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
   }

   @Override
   public void load(JsonObject var1) {
   }

   @Override
   public String getLanguagePath() {
      return super.getLanguagePath() + ".buttons";
   }

   @Generated
   public ORICIOIIIIIORCHCICCRHRORRRCCHR RHROOIIRCOCOOCIHOHHIHIOICIHCHR() {
      return this.HRIIOHORICRHCIHCIROICHHCORIHCR;
   }

   @Generated
   public float getWidth() {
      return this.width;
   }
}
