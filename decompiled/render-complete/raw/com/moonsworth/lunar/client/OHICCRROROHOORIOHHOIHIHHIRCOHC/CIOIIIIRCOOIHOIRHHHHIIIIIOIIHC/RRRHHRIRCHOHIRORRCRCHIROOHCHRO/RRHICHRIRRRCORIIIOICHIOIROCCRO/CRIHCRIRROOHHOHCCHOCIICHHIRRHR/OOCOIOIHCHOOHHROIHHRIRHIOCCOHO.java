/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.lang.reflect.Type;
import java.util.HashSet;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements JsonDeserializer<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO COIRICIRIIORIRCORHOHICHOHHHRHO(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(jsonObject.getAsJsonObject("dungeons"));
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(jsonObject.getAsJsonObject("kuudra"));
        return new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC, cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2);
    }

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CRHICOOOCRHRIIHHOHHCRHICHIHROC(JsonObject jsonObject) {
        HashSet<String> hashSet = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonObject.getAsJsonArray("weapons"));
        HashSet<String> hashSet2 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonObject.getAsJsonArray("items"));
        HashSet<String> hashSet3 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonObject.getAsJsonArray("pets"));
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(hashSet, hashSet2, hashSet3);
    }

    private HashSet<String> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonArray jsonArray) {
        HashSet<String> hashSet = new HashSet<String>();
        for (JsonElement jsonElement : jsonArray) {
            hashSet.add(jsonElement.getAsString());
        }
        return hashSet;
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.COIRICIRIIORIRCORHOHICHOHHHRHO(jsonElement, type, jsonDeserializationContext);
    }
}

