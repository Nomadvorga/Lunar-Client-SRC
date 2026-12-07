package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> {
   protected Consumer<T> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = null;

   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Codec<T> var2,
      List<T> var3
   ) {
      super(
         var1,
         var2.listOf(),
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MODIFIABLE_LIST,
         var3
      );
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
   }

   public void HRRIRIIHRHHHCHCRIHCRROCOOCOICI(List<T> var1) {
      super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)(new ArrayList(var1)));
   }

   public Optional<List<T>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   public boolean add(T var1) {
      try {
         ArrayList var2 = new ArrayList<>(this.get());
         boolean var3 = var2.add(var1);
         if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept((T)var1);
         }

         this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean remove(T var1) {
      try {
         ArrayList var2 = new ArrayList<>(this.get());
         boolean var3 = var2.remove(var1);
         if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept((T)var1);
         }

         this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean contains(T var1) {
      try {
         return this.get().contains(var1);
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   @Override
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this, var1);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.add("value", this.HRORHRCOCCRRRCOOCICOOIIHHOIORO(true));
      return var1;
   }

   @Nullable
   @Override
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   private JsonArray HRORHRCOCCRRRCOOCICOOIIHHOIORO(boolean var1) {
      JsonArray var2 = new JsonArray();

      for (Object var4 : this.getValue()) {
         if (var1) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("name", this.CROHIIIHCIROOIIIRHORHOIIHOICHO((T)var4));
            var5.addProperty("value", var4.toString());
            var2.add(var5);
         } else {
            var2.add(var4.toString());
         }
      }

      return var2;
   }

   protected String CROHIIIHCIROOIIIRHORHOIIHOICHO(T var1) {
      return var1.toString();
   }

   @Override
   public HHIICHROIRHHCIRCIIOCOOHICCRIOC<List<T>> IOOROROCOIIIHHHIIRCORRHRORORRO() {
      HHIICHROIRHHCIRCIIOCOOHICCRIOC var1 = super.IOOROROCOIIIHHHIIRCORRHRORORRO();
      var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new ArrayList<>(this.get()));
      return var1;
   }

   @Generated
   public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<T> var1) {
      this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = var1;
   }
}
