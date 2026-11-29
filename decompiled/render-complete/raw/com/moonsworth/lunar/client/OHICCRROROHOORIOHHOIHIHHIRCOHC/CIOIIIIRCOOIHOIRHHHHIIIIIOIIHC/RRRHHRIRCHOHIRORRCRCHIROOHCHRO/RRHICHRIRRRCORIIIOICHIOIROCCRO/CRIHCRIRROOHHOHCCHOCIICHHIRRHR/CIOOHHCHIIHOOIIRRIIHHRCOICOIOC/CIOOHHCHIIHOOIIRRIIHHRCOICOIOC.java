/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements JsonDeserializer<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRHICOOOCRHRIIHHOHHCRHICHIHROC(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("skyMart");
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject.getAsJsonObject("bits"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map2 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject2.getAsJsonObject("farmingEssentials"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map3 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject2.getAsJsonObject("farmingTools"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map4 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject2.getAsJsonObject("barnSkins"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map5 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject2.getAsJsonObject("greenhouseSkins"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map6 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject2.getAsJsonObject("pests"));
        Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> map7 = this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonObject.getAsJsonObject("chocolate"));
        return new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(map, map2, map3, map4, map5, map6, map7);
    }

    private Map<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> IHRRIHORRHOCOIOROOCIHROHHCOIRH(JsonObject jsonObject) {
        HashMap<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> hashMap = new HashMap<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            Object object;
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            String string = entry.getKey();
            JsonObject jsonObject2 = entry.getValue().getAsJsonObject();
            try {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(jsonObject2.get("type").getAsString());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ITEM;
            }
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = null;
            if (jsonObject2.has("skin")) {
                object = jsonObject2.getAsJsonObject("skin");
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(((JsonObject)object).get("id").getAsString(), ((JsonObject)object).get("texture").getAsString(), ((JsonObject)object).get("signature").getAsString());
            }
            object = new ArrayList();
            if (jsonObject2.has("requiredItems")) {
                for (JsonElement jsonElement : jsonObject2.getAsJsonArray("requiredItems")) {
                    JsonObject jsonObject3 = jsonElement.getAsJsonObject();
                    object.add(new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(jsonObject3.get("id").getAsString(), jsonObject3.has("amount") ? jsonObject3.get("amount").getAsInt() : 1));
                }
            }
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(string, jsonObject2.has("skyblockId") ? jsonObject2.get("skyblockId").getAsString() : string, jsonObject2.get("price").getAsDouble(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, jsonObject2.has("displayName") ? jsonObject2.get("displayName").getAsString() : null, this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(jsonObject2), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, (List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO>)object);
            hashMap.put(string, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
        return hashMap;
    }

    private String OICHIRCRICRRCCOCCIRIIOCOOHOHCR(JsonObject jsonObject) {
        if (jsonObject.has("itemModern")) {
            return jsonObject.get("itemModern").getAsString();
        }
        return null;
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(jsonElement, type, jsonDeserializationContext);
    }
}

