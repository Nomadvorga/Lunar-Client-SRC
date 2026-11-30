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
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRIRRICCOHORHCCCIIOHOOCOIIROHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import lombok.Generated;

public class IHRRIHORRHOCOIOROOCIHROHHCOIRH<T>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
    private Function<String, T> ORRCIRHCOOOOCOICHOHCROICICRIOH;
    private List<T> options;

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, T t2) {
        super(string, codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, t2);
        this.options = new ArrayList<T>();
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, List<T> list) {
        super(string, codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, null);
        this.options = list;
    }

    public IHRRIHORRHOCOIOROOCIHROHHCOIRH(@CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string, Codec<T> codec, T t2, List<T> list) {
        super(string, codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, t2);
        this.options = list;
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        this.CHCHHICOCCCOCHRIHRICCOIHOIOCIO(string).ifPresent(this::RCOOHCHOIROIOIOHIOHIHIOOIRHOOR);
    }

    @Override
    public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return this.ORRCIRHCOOOOCOICHOHCROICICRIOH != null ? Optional.ofNullable(this.ORRCIRHCOOOOCOICHOHCROICICRIOH.apply(string)) : Optional.empty();
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new IRIRRICCOHORHCCCIIOHOOCOIIROHI(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = (JsonObject)super.provide();
        JsonArray jsonArray = new JsonArray();
        for (T t2 : this.options) {
            jsonArray.add(t2.toString());
        }
        jsonObject.add("choices", jsonArray);
        return jsonObject;
    }

    @Generated
    public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(Function<String, T> function) {
        this.ORRCIRHCOOOOCOICHOHCROICICRIOH = function;
    }

    @Generated
    public void HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(List<T> list) {
        this.options = list;
    }

    @Generated
    public Function<String, T> IIHCCOCOOOCIIIOIHCIOORICCCCOOO() {
        return this.ORRCIRHCOOOOCOICHOHCROICICRIOH;
    }

    @Generated
    public List<T> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
        return this.options;
    }
}

