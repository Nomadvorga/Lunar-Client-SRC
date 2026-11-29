/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Map;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements JsonDeserializer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            JsonObject jsonObject2 = entry.getValue().getAsJsonObject();
            EnumSet<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> enumSet = EnumSet.noneOf(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class);
            for (JsonElement jsonElement2 : jsonObject2.getAsJsonArray("requirements")) {
                try {
                    enumSet.add(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf(jsonElement2.getAsString()));
                }
                catch (IllegalArgumentException illegalArgumentException) {}
            }
            arrayList.add(new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(entry.getKey(), jsonObject2.get("name").getAsString(), jsonObject2.get("spawnMessage").getAsString(), OOOIOHCCCRHHIIRHHIORRIOIRORICO.valueOf(jsonObject2.get("rarity").getAsString()), enumSet));
        }
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(arrayList);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(jsonElement, type, jsonDeserializationContext);
    }
}

