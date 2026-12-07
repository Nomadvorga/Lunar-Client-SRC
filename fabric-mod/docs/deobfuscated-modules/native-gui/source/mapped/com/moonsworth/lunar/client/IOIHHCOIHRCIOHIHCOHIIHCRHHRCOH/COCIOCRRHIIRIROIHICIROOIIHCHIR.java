package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.datafixers.util.Pair;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.DataResult;
import com.lunarclient.dfu.serialization.DynamicOps;
import com.lunarclient.dfu.serialization.Keyable;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;

public interface COCIOCRRHIIRIROIHICIROOIIHCHIR
   extends OOOIOHCCCRHHIIRHHIORRIOIRORICO,
   com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   @Override
   String toString();

   String id();

   default com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon() {
      return null;
   }

   default String description() {
      return "";
   }

   default String getLanguagePath() {
      return "settings";
   }

   default JsonElement provide() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", this.id());
      var1.addProperty("name", this.toString());
      var1.addProperty("description", this.description());
      if (this.icon() != null) {
         var1.addProperty("icon", this.icon().ordinal());
      }

      return var1;
   }

   static <E extends Enum<E> & COCIOCRRHIIRIROIHICIROOIIHCHIR> COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E> IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(
      Supplier<E[]> var0
   ) {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, var0x -> var0x);
   }

   static <E extends Enum<E> & COCIOCRRHIIRIROIHICIROOIIHCHIR> COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Supplier<E[]> var0, Function<String, String> var1
   ) {
      Enum[] var2 = (Enum[])var0.get();
      return new COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<>((E[])var2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((E[])var2, var1));
   }

   static <T extends COCIOCRRHIIRIROIHICIROOIIHCHIR> Codec<T> CROHOCIHCIORCIRRCHOHHRORIOHRHH(Supplier<T[]> var0) {
      COCIOCRRHIIRIROIHICIROOIIHCHIR[] var1 = (COCIOCRRHIIRIROIHICIROOIIHCHIR[])var0.get();
      return new COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<>(
         (T[])var1, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((T[])var1, var0x -> var0x), HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1)
      );
   }

   static <T extends COCIOCRRHIIRIROIHICIROOIIHCHIR> Function<String, T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T[] var0, Function<String, String> var1) {
      if (var0.length > 16) {
         Map var2 = Arrays.stream(var0).collect(Collectors.toMap(var1x -> (String)var1.apply(var1x.id()), var0x -> (COCIOCRRHIIRIROIHICIROOIIHCHIR)var0x));
         return var1x -> (T)(var1x == null ? null : var2.get(var1x));
      } else {
         return var2x -> {
            for (COCIOCRRHIIRIROIHICIROOIIHCHIR var6 : var0) {
               if (((String)var1.apply(var6.id())).equals(var2x)) {
                  return (T)var6;
               }
            }

            return null;
         };
      }
   }

   static Keyable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final COCIOCRRHIIRIROIHICIROOIIHCHIR[] var0) {
      return new Keyable() {
         public <T> Stream<T> keys(DynamicOps<T> var1) {
            return Arrays.stream(var0).map(COCIOCRRHIIRIROIHICIROOIIHCHIR::id).map(var1::createString);
         }
      };
   }

   class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E extends Enum<E> & COCIOCRRHIIRIROIHICIROOIIHCHIR>
      extends COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<E> {
      private final Function<String, E> HROOHOIIICOHRICCRRIRHCOHHIORII;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(E[] var1, Function<String, E> var2) {
         super((E[])var1, var2, var0 -> var0.ordinal());
         this.HROOHOIIICOHRICCRRIRHCOHHIORII = var2;
      }

      @Nullable
      public E IIICRHIOCIORIOHCCCHIROROHCHIHO(@Nullable String var1) {
         return this.HROOHOIIICOHRICCRRIRHCOHHIORII.apply(var1);
      }

      public E CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable String var1, E var2) {
         return Objects.requireNonNullElse(this.IIICRHIOCIORIOHCCCHIROROHCHIHO(var1), (E)var2);
      }
   }

   class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<E extends COCIOCRRHIIRIROIHICIROOIIHCHIR> implements Codec<E> {
      private final Codec<E> ORHCRRRCORCHICHRORIICHOHCIHICI;

      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(E[] var1, Function<String, E> var2, ToIntFunction<E> var3) {
         this.ORHCRRRCORCHICHRORIICHOHCIHICI = com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            Codec.stringResolver(COCIOCRRHIIRIROIHICIROOIIHCHIR::id, var2),
            com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var3, var1x -> var1x >= 0 && var1x < var1.length ? var1[var1x] : null, -1
            )
         );
      }

      public <T> DataResult<Pair<E, T>> decode(DynamicOps<T> var1, T var2) {
         return this.ORHCRRRCORCHICHRORIICHOHCIHICI.decode(var1, var2);
      }

      public <T> DataResult<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(E var1, DynamicOps<T> var2, T var3) {
         return this.ORHCRRRCORCHICHRORIICHOHCIHICI.encode(var1, var2, var3);
      }
   }
}
