/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.datafixers.util.Pair;
import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.DataResult;
import com.lunarclient.dfu.serialization.DynamicOps;
import com.lunarclient.dfu.serialization.Keyable;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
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
CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public String toString();

    public String id();

    default public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon() {
        return null;
    }

    default public String description() {
        return "";
    }

    @Override
    default public String getLanguagePath() {
        return "settings";
    }

    @Override
    default public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", this.id());
        jsonObject.addProperty("name", this.toString());
        jsonObject.addProperty("description", this.description());
        if (this.icon() != null) {
            jsonObject.addProperty("icon", this.icon().ordinal());
        }
        return jsonObject;
    }

    public static <E extends Enum<E>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E> IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(Supplier<E[]> supplier) {
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(supplier, (String string) -> string);
    }

    public static <E extends Enum<E>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Supplier<E[]> supplier, Function<String, String> function) {
        Enum[] enumArray = (Enum[])supplier.get();
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(enumArray, COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((COCIOCRRHIIRIROIHICIROOIIHCHIR[])enumArray, function));
    }

    public static <T extends COCIOCRRHIIRIROIHICIROOIIHCHIR> Codec<T> CROHOCIHCIORCIRRCHOHHRORIOHRHH(Supplier<T[]> supplier) {
        COCIOCRRHIIRIROIHICIROOIIHCHIR[] cOCIOCRRHIIRIROIHICIROOIIHCHIRArray = (COCIOCRRHIIRIROIHICIROOIIHCHIR[])supplier.get();
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cOCIOCRRHIIRIROIHICIROOIIHCHIRArray, COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((COCIOCRRHIIRIROIHICIROOIIHCHIR[])cOCIOCRRHIIRIROIHICIROOIIHCHIRArray, (T string) -> string), HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(cOCIOCRRHIIRIROIHICIROOIIHCHIRArray));
    }

    public static <T extends COCIOCRRHIIRIROIHICIROOIIHCHIR> Function<String, T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T[] TArray, Function<String, String> function) {
        if (TArray.length > 16) {
            Map<String, COCIOCRRHIIRIROIHICIROOIIHCHIR> map = Arrays.stream(TArray).collect(Collectors.toMap(cOCIOCRRHIIRIROIHICIROOIIHCHIR -> (String)function.apply(cOCIOCRRHIIRIROIHICIROOIIHCHIR.id()), cOCIOCRRHIIRIROIHICIROOIIHCHIR -> cOCIOCRRHIIRIROIHICIROOIIHCHIR));
            return string -> string == null ? null : (COCIOCRRHIIRIROIHICIROOIIHCHIR)map.get(string);
        }
        return string -> {
            for (COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR : TArray) {
                if (!((String)function.apply(cOCIOCRRHIIRIROIHICIROOIIHCHIR.id())).equals(string)) continue;
                return cOCIOCRRHIIRIROIHICIROOIIHCHIR;
            }
            return null;
        };
    }

    public static Keyable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final COCIOCRRHIIRIROIHICIROOIIHCHIR[] cOCIOCRRHIIRIROIHICIROOIIHCHIRArray) {
        return new Keyable(){

            @Override
            public <T> Stream<T> keys(DynamicOps<T> dynamicOps) {
                Objects.requireNonNull(dynamicOps);
                return Arrays.stream(cOCIOCRRHIIRIROIHICIROOIIHCHIRArray).map(COCIOCRRHIIRIROIHICIROOIIHCHIR::id).map(dynamicOps::createString);
            }
        };
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<E extends Enum<E>>
    extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<E> {
        private final Function<String, E> HROOHOIIICOHRICCRRIRHCOHHIORII;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(E[] EArray, Function<String, E> function) {
            super(EArray, function, object -> ((Enum)object).ordinal());
            this.HROOHOIIICOHRICCRRIRHCOHHIORII = function;
        }

        @Nullable
        public E IIICRHIOCIORIOHCCCHIROROHCHIHO(@Nullable String string) {
            return (E)((Enum)this.HROOHOIIICOHRICCRRIRHCOHHIORII.apply(string));
        }

        public E CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable String string, E e) {
            return (E)((Enum)Objects.requireNonNullElse(this.IIICRHIOCIORIOHCCCHIROROHCHIHO(string), e));
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<E extends COCIOCRRHIIRIROIHICIROOIIHCHIR>
    implements Codec<E> {
        private final Codec<E> ORHCRRRCORCHICHRORIICHOHCIHICI;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(E[] EArray, Function<String, E> function, ToIntFunction<E> toIntFunction) {
            super();
            this.ORHCRRRCORCHICHRORIICHOHCIHICI = com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Codec.stringResolver(COCIOCRRHIIRIROIHICIROOIIHCHIR::id, function), com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(toIntFunction, n -> n >= 0 && n < EArray.length ? EArray[n] : null, -1));
        }

        @Override
        public <T> DataResult<Pair<E, T>> decode(DynamicOps<T> dynamicOps, T t2) {
            return this.ORHCRRRCORCHICHRORIICHOHCIHICI.decode(dynamicOps, t2);
        }

        public <T> DataResult<T> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(E e, DynamicOps<T> dynamicOps, T t2) {
            return this.ORHCRRRCORCHICHRORIICHOHCIHICI.encode(e, dynamicOps, t2);
        }

        @Override
        public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((COCIOCRRHIIRIROIHICIROOIIHCHIR)object, dynamicOps, object2);
        }
    }
}

