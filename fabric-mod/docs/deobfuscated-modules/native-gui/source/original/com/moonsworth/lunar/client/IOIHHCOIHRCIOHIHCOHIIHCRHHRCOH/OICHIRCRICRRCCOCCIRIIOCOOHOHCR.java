package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BooleanSupplier;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T extends Number & Comparable<T>> extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> {
   private List<String> OCIROOOHRICCCIIRIICIIIRHROICIR;

   public OICHIRCRICRRCCOCCIRIIOCOOHOHCR(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, Codec<T> var2, List<T> var3) {
      super(
         var1,
         var2.listOf(),
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MULTI_NUMBER,
         var3
      );
   }

   public OICHIRCRICRRCCOCCIRIIOCOOHOHCR(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1, Codec<T> var2, List<T> var3, BooleanSupplier var4) {
      super(
         var1,
         var2.listOf(),
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MULTI_NUMBER,
         var3,
         var4
      );
   }

   public OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T> HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO(List<String> var1) {
      this.OCIROOOHRICCCIIRIICIIIRHROICIR = var1;
      return this;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      if (var1.startsWith("[") && var1.endsWith("]")) {
         var1 = var1.substring(1, var1.length() - 1);
      }

      String[] var2 = var1.contains(",") ? var1.split(",") : new String[]{var1};
      ArrayList var3 = new ArrayList();

      for (String var7 : var2) {
         var3.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(var7)));
      }

      this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var3);
   }

   public void IROHHIRHRCOOHRHIOOCRHCHHIIRRII(List<Double> var1) {
      ArrayList var2 = new ArrayList();

      for (Double var4 : var1) {
         var2.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var4));
      }

      this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var2);
   }

   public Optional<List<T>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      String[] var2 = var1.substring(1, var1.length() - 1).split(",");
      ArrayList var3 = new ArrayList();

      for (String var7 : var2) {
         var3.add(this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double.parseDouble(var7)));
      }

      return Optional.of(var3);
   }

   public String OHRRICRIICRHOHORRHRRRCCOHHROIH(int var1) {
      Number var2 = this.get().get(var1);
      return String.format("%.2f", var2.floatValue());
   }

   private <K extends Number> K OOOIOHCCCRHHIIRHHIORRIOIRORICO(Double var1) {
      Class var2 = this.getValue().get(0).getClass();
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
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRCICCIHHCRCROOIHHCIIHRHOIHOOI<>(
         this, var1
      );
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = super.provide().getAsJsonObject();
      if (this.OCIROOOHRICCCIIRIICIIIRHROICIR != null) {
         JsonArray var2 = new JsonArray();

         for (String var4 : this.OCIROOOHRICCCIIRIICIIIRHROICIR) {
            var2.add(var4);
         }

         var1.add("names", var2);
      }

      var1.addProperty("integer", !this.getValue().isEmpty() && this.getValue().get(0) instanceof Integer);
      return var1;
   }
}
