/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import java.util.function.BooleanSupplier;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
    private final Enum<T>[] OCRHHOIRCCCCOHHHIOHRHORICHOHII;
    private boolean OHRIRCRCCIICCCICCOCHHRHCIORHII = false;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2) {
        this(string, t2, (Enum[])t2.getClass().getEnumConstants());
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, BooleanSupplier booleanSupplier) {
        this(string, t2, booleanSupplier, (Enum[])t2.getClass().getEnumConstants());
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, Enum<T>[] enumArray) {
        super(string, COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(() -> (Enum[])t2.getClass().getEnumConstants()), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RADIO, t2);
        this.OCRHHOIRCCCCOHHHIOHRHORICHOHII = enumArray;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, T t2, BooleanSupplier booleanSupplier, Enum<T>[] enumArray) {
        super(string, COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(() -> (Enum[])t2.getClass().getEnumConstants()), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RADIO, t2, booleanSupplier);
        this.OCRHHOIRCCCCOHHHIOHRHORICHOHII = enumArray;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC<T> IRCCOICCRIHIIRCHOIHORHRIOOROCO() {
        this.OHRIRCRCCIICCCICCOCHHRHCIORHII = true;
        return this;
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        T t2 = this.HIHOROOIHRHOOOHORHHHORHHRHHIHO(string);
        if (t2 != null) {
            super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(t2);
        }
    }

    @Override
    public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.ofNullable(this.HIHOROOIHRHOOOHORHHHORHHRHHIHO(string));
    }

    private T HIHOROOIHRHOOOHORHHHORHHRHHIHO(String string) {
        Class<?> clazz = ((Enum)this.getValue()).getClass();
        for (Enum enum_ : (Enum[])clazz.getEnumConstants()) {
            if (!((COCIOCRRHIIRIROIHICIROOIIHCHIR)((Object)enum_)).id().equals(string)) continue;
            return (T)enum_;
        }
        return null;
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCIOCRRHIIRIROIHICIROOIIHCHIR<T>(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.OCRHHOIRCCCCOHHHIOHRHORICHOHII);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        jsonObject.addProperty("value", this.get() == null ? "" : ((COCIOCRRHIIRIROIHICIROOIIHCHIR)((Object)((Enum)this.get()))).id());
        jsonObject.addProperty("hideRecommended", this.OHRIRCRCCIICCCICCOCHHRHCIORHII);
        if (this.getValue() != null) {
            JsonArray jsonArray = new JsonArray();
            for (Enum enum_ : (Enum[])((Enum)this.getValue()).getClass().getEnumConstants()) {
                COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR = (COCIOCRRHIIRIROIHICIROOIIHCHIR)((Object)enum_);
                jsonArray.add(cOCIOCRRHIIRIROIHICIROOIIHCHIR.provide());
            }
            jsonObject.add("choices", jsonArray);
        }
        return jsonObject;
    }

    protected JsonPrimitive OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(T t2) {
        return new JsonPrimitive(t2 == null ? "null" : ((COCIOCRRHIIRIROIHICIROOIIHCHIR)t2).id());
    }

    @Override
    protected /* synthetic */ JsonPrimitive RCOROIRCCIOOIOHIOICHOHIHCRIRRO(Object object) {
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((Enum)object);
    }
}

