package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIHROICRRHCROCIIIOOHIIHICORIH;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import lombok.Generated;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC<T extends Number & Comparable<T>> extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
   private T min;
   private T max;
   private boolean HICRRRHIOOOIIIRHOCHHCHHROCCCHI = true;
   private boolean IORHHIHIOHHOCIIRRRCRRHHOHHCROC = true;
   private final int CHOOHHCICICHIHOHROOHHOCROHCORR;

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      T var3,
      T var4
   ) {
      this(
         var1,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER,
         (T)var2,
         (T)var3,
         (T)var4
      );
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2,
      T var3,
      T var4,
      T var5
   ) {
      this(var1, var2, (T)var3, (T)var4, (T)var5, 0);
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      T var3,
      T var4,
      int var5
   ) {
      this(
         var1,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER,
         (T)var2,
         (T)var3,
         (T)var4,
         var5
      );
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2,
      T var3,
      T var4,
      T var5,
      int var6
   ) {
      this(var1, var2, (T)var3, (T)var4, (T)var5, var6, () -> false);
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      T var3,
      T var4,
      int var5,
      BooleanSupplier var6
   ) {
      this(
         var1,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER,
         (T)var2,
         (T)var3,
         (T)var4,
         var5,
         var6
      );
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2,
      T var3,
      T var4,
      T var5,
      int var6,
      BooleanSupplier var7
   ) {
      this(var1, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((T)var3, (T)var4, (T)var5), var2, (T)var3, (T)var4, (T)var5, var6, var7);
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      T var3,
      T var4,
      T var5,
      int var6,
      BooleanSupplier var7
   ) {
      this(
         var1,
         var2,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.SLIDER,
         (T)var3,
         (T)var4,
         (T)var5,
         var6,
         var7
      );
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var3,
      T var4,
      T var5,
      T var6,
      int var7,
      BooleanSupplier var8
   ) {
      super(var1, var2, var3, (T)var4, var8);
      if (((Comparable)var5).compareTo(var6) > 0) {
         throw new IllegalArgumentException("Min cannot be more than Max!");
      }

      this.min = (T)var5;
      this.max = (T)var6;
      this.CHOOHHCICICHIHOHROOHHOCROHCORR = var7;
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC<T> RRIOICOHOICCOHCIIORRHRIIHIOHRH(boolean var1) {
      this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI = var1;
      return this;
   }

   public CCIHRCIHIIRIRCCRORROORHRRRICCC<T> OCHOHCIHCCICROHHRRHCCOCIIRHRHI(boolean var1) {
      this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC = var1;
      return this;
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T var1, T var2) {
      this.min = (T)var1;
      this.max = (T)var2;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(var1)));
   }

   public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.of(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(var1)));
   }

   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Double var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1));
   }

   public boolean HHIHCCRCORRHOHIRHCCOHOHHRHCCHR() {
      Number var1 = this.get();
      return this.CHOOHHCICICHIHOHROOHHOCROHCORR == 1
         || this.CHOOHHCICICHIHOHROOHHOCROHCORR < 1 && (var1 instanceof Integer || var1 instanceof Byte || var1 instanceof Short || var1 instanceof Long);
   }

   public String getValueAsString() {
      Number var1 = this.get();
      return this.HHIHCCRCORRHOHIRHCCOHOHHRHCCHR() ? Math.round(var1.floatValue()) + "" : String.format("%.2f", var1.floatValue());
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T var1) {
      if (this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI && ((Comparable)var1).compareTo(this.min) < 0) {
         var1 = this.min;
      }

      if (this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC && ((Comparable)var1).compareTo(this.max) > 0) {
         var1 = this.max;
      }

      if (this.CHOOHHCICICHIHOHROOHHOCROHCORR != 0 && var1 instanceof Float) {
         float var4 = (float)Math.round(var1.floatValue() * this.CHOOHHCICICHIHOHROOHHOCROHCORR) / this.CHOOHHCICICHIHOHROOHHOCROHCORR;
         super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var4);
      } else if (this.CHOOHHCICICHIHOHROOHHOCROHCORR != 0 && var1 instanceof Double) {
         double var2 = (double)Math.round(var1.doubleValue() * this.CHOOHHCICICHIHOHROOHHOCROHCORR) / this.CHOOHHCICICHIHOHROOHHOCROHCORR;
         super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var2);
      } else {
         super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var1);
      }
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CCIHRCIHIIRIRCCRORROORHRRRICCC<?> var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
            COCOIIIHIRCIHIRRROHHRIRIHHOOCR.HHHIHHHCCHIORIOORIHOICHOORCOOR(
               ((Number)var1.get()).doubleValue(), this.getMin().doubleValue(), this.getMax().doubleValue()
            )
         )
      );
   }

   private <K extends Number> K OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double var1) {
      Class var2 = this.getValue().getClass();
      Number var3;
      if (var2 == Integer.class) {
         var3 = (int)Math.round(var1);
      } else if (var2 == Float.class) {
         var3 = var1.floatValue();
      } else if (var2 == Byte.class) {
         var3 = (byte)Math.round(var1);
      } else if (var2 == Long.class) {
         var3 = Math.round(var1);
      } else if (var2 == Short.class) {
         var3 = (short)Math.round(var1);
      } else {
         var3 = var1;
      }

      return (K)var3;
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new IHIHROICRRHCROCIIIOOHIIHICORIH<>(this, var1);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.addProperty("min", this.min);
      var1.addProperty("max", this.max);
      var1.addProperty("forceMin", this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI);
      var1.addProperty("forceMax", this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC);
      var1.addProperty("value_type", this.min.getClass().getSimpleName());
      var1.addProperty("roundTo", this.HHIHCCRCORRHOHIRHCCOHOHHRHCCHR() ? 1 : this.CHOOHHCICICHIHOHROOHHOCROHCORR);
      return var1;
   }

   private static <T> Codec<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T var0, T var1, T var2) {
      Class var3 = var0.getClass();
      if (var3 == Integer.class) {
         return Codec.intRange((Integer)var1, (Integer)var2);
      } else if (var3 == Float.class) {
         return Codec.floatRange((Float)var1, (Float)var2);
      } else if (var3 == Byte.class) {
         return com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (Byte)var1, (Byte)var2
         );
      } else if (var3 == Long.class) {
         return com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            (Long)var1, (Long)var2
         );
      } else {
         return var3 == Short.class
            ? com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               (Short)var1, (Short)var2
            )
            : Codec.doubleRange((Double)var1, (Double)var2);
      }
   }

   @Generated
   public T getMin() {
      return this.min;
   }

   @Generated
   public T getMax() {
      return this.max;
   }

   @Generated
   public boolean IOIROOCCORORHCCIIHOIOHICHCIICC() {
      return this.HICRRRHIOOOIIIRHOCHHCHHROCCCHI;
   }

   @Generated
   public boolean IROHHCCICCOCICCHOCCHIOOCROOOIH() {
      return this.IORHHIHIOHHOCIIRRRCRRHHOHHCROC;
   }

   @Generated
   public int IRIOCHHHOOORCORCOHICOHHIHORORI() {
      return this.CHOOHHCICICHIHOHROOHHOCROHCORR;
   }

   @Generated
   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(T var1) {
      this.min = (T)var1;
   }

   @Generated
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(T var1) {
      this.max = (T)var1;
   }
}
