/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HHIICHROIRHHCIRCIIOCOOHICCRIOC
extends com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements Serializable {
    private static final Logger CCRIICIRHRROOOHHHOROCCCIRICICI = Logger.getLogger(HHIICHROIRHHCIRCIIOCOOHICCRIOC.class.getName());
    public static final Map<String, Class<?>> IHORIIIOCHRCRIROCRHCHCRHIRRIIO = new HashMap();

    public HHIICHROIRHHCIRCIIOCOOHICCRIOC() {
        super("oneOf", Boolean.FALSE);
    }

    public HHIICHROIRHHCIRCIIOCOOHICCRIOC(Object object) {
        super("oneOf", Boolean.FALSE);
        this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
    }

    @Override
    public Map<String, Class<?>> ICIRHCORRIORIIHIHICIIIHIOROHRC() {
        return IHORIIIOCHRCRIROCRHCHCRHIRRIIO;
    }

    @Override
    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object object) {
        if (object instanceof HRRIHIOIRHRCOCIHRHIRIHRROCOOHI) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof HRHHIHCRCCIORIOOIIHROOIIRHIOHH) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        if (object instanceof RCORHCHCCORHIOICHIHCOOHHHOOHHH) {
            super.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(object);
            return;
        }
        throw new RuntimeException("Invalid instance type. Must be GameRewindLayerAudio, GameRewindLayerEffect, GameRewindLayerGameplay");
    }

    @Override
    public Object CHROIIOOOOICOOOROICIRHHOOORHHR() {
        return super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI CIHCOHCHICIIRHIHRCCIRORRIOOHHO() {
        return (HRRIHIOIRHRCOCIHRHIRIHRROCOOHI)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH IIOCORIORHRIIHHRIOIIHHRIHOCRRC() {
        return (HRHHIHCRCCIORIOOIIHROOIIRHIOHH)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public RCORHCHCCORHIOICHIHCOOHHHOOHHH OCCHRIHOHCRHRROIRHOOCHICOHHRCR() {
        return (RCORHCHCCORHIOICHIHCOOHHHOOHHH)super.CHROIIOOOOICOOOROICIRHHOOORHHR();
    }

    public static void validateJsonElement(JsonElement jsonElement) {
        int n = 0;
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.validateJsonElement(jsonElement);
            ++n;
        }
        catch (Exception exception) {
            arrayList.add(String.format("Deserialization for GameRewindLayerAudio failed with `%s`.", exception.getMessage()));
        }
        try {
            HRHHIHCRCCIORIOOIIHROOIIRHIOHH.validateJsonElement(jsonElement);
            ++n;
        }
        catch (Exception exception) {
            arrayList.add(String.format("Deserialization for GameRewindLayerGameplay failed with `%s`.", exception.getMessage()));
        }
        try {
            RCORHCHCCORHIOICHIHCOOHHHOOHHH.validateJsonElement(jsonElement);
            ++n;
        }
        catch (Exception exception) {
            arrayList.add(String.format("Deserialization for GameRewindLayerEffect failed with `%s`.", exception.getMessage()));
        }
        if (n != 1) {
            throw new IOException(String.format("The JSON string is invalid for GameRewindLayer with oneOf schemas: GameRewindLayerAudio, GameRewindLayerEffect, GameRewindLayerGameplay. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", n, arrayList, jsonElement.toString()));
        }
    }

    public static HHIICHROIRHHCIRCIIOCOOHICCRIOC HCHIOORRIIOHRRCROIOHICRIOIROII(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, HHIICHROIRHHCIRCIIOCOOHICCRIOC.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        IHORIIIOCHRCRIROCRHCHCRHIRRIIO.put("GameRewindLayerAudio", HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.class);
        IHORIIIOCHRCRIROCRHCHCRHIRRIIO.put("GameRewindLayerGameplay", HRHHIHCRCCIORIOOIIHROOIIRHIOHH.class);
        IHORIIIOCHRCRIROCRHCHCRHIRRIIO.put("GameRewindLayerEffect", RCORHCHCCORHIOICHIHCOOHHHOOHHH.class);
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements TypeAdapterFactory {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (!HHIICHROIRHHCIRCIIOCOOHICCRIOC.class.isAssignableFrom(typeToken.getRawType())) {
                return null;
            }
            final TypeAdapter<JsonElement> typeAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<HRRIHIOIRHRCOCIHRHIRIHRROCOOHI> typeAdapter2 = gson.getDelegateAdapter(this, TypeToken.get(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.class));
            final TypeAdapter<HRHHIHCRCCIORIOOIIHROOIIRHIOHH> typeAdapter3 = gson.getDelegateAdapter(this, TypeToken.get(HRHHIHCRCCIORIOOIIHROOIIRHIOHH.class));
            final TypeAdapter<RCORHCHCCORHIOICHIHCOOHHHOOHHH> typeAdapter4 = gson.getDelegateAdapter(this, TypeToken.get(RCORHCHCCORHIOICHIHCOOHHHOOHHH.class));
            return new TypeAdapter<HHIICHROIRHHCIRCIIOCOOHICCRIOC>(){

                public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC) {
                    if (hHIICHROIRHHCIRCIIOCOOHICCRIOC == null || hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() == null) {
                        typeAdapter.write(jsonWriter, null);
                        return;
                    }
                    if (hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof HRRIHIOIRHRCOCIHRHIRIHRROCOOHI) {
                        JsonElement jsonElement = typeAdapter2.toJsonTree((HRRIHIOIRHRCOCIHRHIRIHRROCOOHI)hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof HRHHIHCRCCIORIOOIIHROOIIRHIOHH) {
                        JsonElement jsonElement = typeAdapter3.toJsonTree((HRHHIHCRCCIORIOOIIHROOIIRHIOHH)hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    if (hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR() instanceof RCORHCHCCORHIOICHIHCOOHHHOOHHH) {
                        JsonElement jsonElement = typeAdapter4.toJsonTree((RCORHCHCCORHIOICHIHCOOHHHOOHHH)hHIICHROIRHHCIRCIIOCOOHICCRIOC.CHROIIOOOOICOOOROICIRHHOOORHHR());
                        typeAdapter.write(jsonWriter, jsonElement);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: GameRewindLayerAudio, GameRewindLayerEffect, GameRewindLayerGameplay");
                }

                public HHIICHROIRHHCIRCIIOCOOHICCRIOC CORCRIRHROCICICHRHCIRCIHRHCIIO(JsonReader jsonReader) {
                    Object var2_2 = null;
                    JsonElement jsonElement = (JsonElement)typeAdapter.read(jsonReader);
                    int n = 0;
                    ArrayList<String> arrayList = new ArrayList<String>();
                    TypeAdapter typeAdapter5 = typeAdapter;
                    try {
                        HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.validateJsonElement(jsonElement);
                        typeAdapter5 = typeAdapter2;
                        ++n;
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data matches schema 'GameRewindLayerAudio'");
                    }
                    catch (Exception exception) {
                        arrayList.add(String.format("Deserialization for GameRewindLayerAudio failed with `%s`.", exception.getMessage()));
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data does not match schema 'GameRewindLayerAudio'", exception);
                    }
                    try {
                        HRHHIHCRCCIORIOOIIHROOIIRHIOHH.validateJsonElement(jsonElement);
                        typeAdapter5 = typeAdapter3;
                        ++n;
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data matches schema 'GameRewindLayerGameplay'");
                    }
                    catch (Exception exception) {
                        arrayList.add(String.format("Deserialization for GameRewindLayerGameplay failed with `%s`.", exception.getMessage()));
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data does not match schema 'GameRewindLayerGameplay'", exception);
                    }
                    try {
                        RCORHCHCCORHIOICHIHCOOHHHOOHHH.validateJsonElement(jsonElement);
                        typeAdapter5 = typeAdapter4;
                        ++n;
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data matches schema 'GameRewindLayerEffect'");
                    }
                    catch (Exception exception) {
                        arrayList.add(String.format("Deserialization for GameRewindLayerEffect failed with `%s`.", exception.getMessage()));
                        CCRIICIRHRROOOHHHOROCCCIRICICI.log(Level.FINER, "Input data does not match schema 'GameRewindLayerEffect'", exception);
                    }
                    if (n == 1) {
                        HHIICHROIRHHCIRCIIOCOOHICCRIOC hHIICHROIRHHCIRCIIOCOOHICCRIOC = new HHIICHROIRHHCIRCIIOCOOHICCRIOC();
                        hHIICHROIRHHCIRCIIOCOOHICCRIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(typeAdapter5.fromJsonTree(jsonElement));
                        return hHIICHROIRHHCIRCIIOCOOHICCRIOC;
                    }
                    throw new IOException(String.format("Failed deserialization for GameRewindLayer: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", n, arrayList, jsonElement.toString()));
                }

                @Override
                public /* synthetic */ Object read(JsonReader jsonReader) {
                    return this.CORCRIRHROCICICHRHCIRCIHRHCIIO(jsonReader);
                }

                @Override
                public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (HHIICHROIRHHCIRCIIOCOOHICCRIOC)object);
                }
            }.nullSafe();
        }
    }
}

