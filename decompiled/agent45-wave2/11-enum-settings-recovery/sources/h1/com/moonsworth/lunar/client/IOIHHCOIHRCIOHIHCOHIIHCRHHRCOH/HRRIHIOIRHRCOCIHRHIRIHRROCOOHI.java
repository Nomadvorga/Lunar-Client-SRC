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
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<T>
extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<T> {
    private List<T> options;
    private Function<T, String> OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = null;
    private final Function<String, T> ICRICRRIHHIRRCCCOOCIOIHHRRCOHH;

    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String string, T t2, @NotNull Codec<T> codec, List<T> list, @NotNull Function<String, T> function) {
        super(string, codec, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, t2);
        this.options = list;
        this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH = function;
    }

    public HRRIHIOIRHRCOCIHRHIRIHRROCOOHI<T> COCIOCRRHIIRIROIHICIROOIIHCHIR(Function<T, String> function) {
        this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = function;
        return this;
    }

    @Override
    public void RROROORHOCIHOHRICIOICCHICCRORH(String string) {
        T t2 = this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH.apply(string);
        super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(t2 == null ? this.getDefaultValue() : t2);
    }

    @Override
    public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String string) {
        return Optional.of(this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH.apply(string));
    }

    @Override
    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return new CORCRIRHROCICICHRHCIRCIHRHCIIO<T>(this, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR);
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = super.provide().getAsJsonObject();
        if (this.getValue() != null) {
            JsonArray jsonArray = new JsonArray();
            for (T t2 : this.options) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("id", t2.toString());
                jsonObject2.addProperty("name", this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR != null ? this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR.apply(t2) : t2.toString());
                jsonObject2.addProperty("description", "");
                jsonArray.add(jsonObject2);
            }
            jsonObject.add("choices", jsonArray);
        }
        return jsonObject;
    }

    @Generated
    public void HCCHCOOHHRCRCCOROCHHCHRIIRCIRR(List<T> list) {
        this.options = list;
    }

    @Generated
    public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Function<T, String> function) {
        this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = function;
    }

    @Generated
    public List<T> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
        return this.options;
    }

    @Generated
    public Function<T, String> OIIHCICHOCHCCIOHRORCCROIOIOOHO() {
        return this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR;
    }

    @Generated
    public Function<String, T> RRHCIROOIOHCOHROHIRHIOHRCICRRC() {
        return this.ICRICRRIHHIRRCCCOOCIOIHHRRCOHH;
    }
}

