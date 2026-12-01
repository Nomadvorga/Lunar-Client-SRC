/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import lombok.Generated;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<String> {
    private final Callable<List<String>> HIROORIHCHHOIOCOCOOOCHCIIOROII;
    private Function<String, String> ORIROORHIIOORROCHRCHIHRRIRCOHC;

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, String string2, Callable<List<String>> callable) {
        super(string, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, string2);
        this.HIROORIHCHHOIOCOCOOOCHCIIOROII = callable;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, String string2, Callable<List<String>> callable, BooleanSupplier booleanSupplier) {
        super(string, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, string2, booleanSupplier);
        this.HIROORIHCHHOIOCOCOOOCHCIIOROII = callable;
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO OHICCRROROHOORIOHHOIHIHHIRCOHC(Function<String, String> function) {
        this.ORIROORHIIOORROCHRCHIHRRIRCOHC = function;
        return this;
    }

    @Override
    public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.of(string);
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(this, null);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        jsonObject.addProperty("value", (String)this.get());
        JsonArray jsonArray = new JsonArray();
        try {
            for (String string : this.HIROORIHCHHOIOCOCOOOCHCIIOROII.call()) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("id", string);
                jsonObject2.addProperty("name", this.ORIROORHIIOORROCHRCHIHRRIRCOHC != null ? this.ORIROORHIIOORROCHRCHIHRRIRCOHC.apply(string) : string);
                jsonArray.add(jsonObject2);
            }
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        jsonObject.add("choices", jsonArray);
        return jsonObject;
    }

    @Generated
    public Callable<List<String>> IHRRICHHHICOOCIOHICRROOHIROHIR() {
        return this.HIROORIHCHHOIOCOCOOOCHCIIOROII;
    }

    @Generated
    public Function<String, String> CRCOROOOROOHHHCOCCORICIRHIOOOI() {
        return this.ORIROORHIIOORROCHRCHIHRRIRCOHC;
    }

    @Override
    public /* synthetic */ void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(string);
    }
}

