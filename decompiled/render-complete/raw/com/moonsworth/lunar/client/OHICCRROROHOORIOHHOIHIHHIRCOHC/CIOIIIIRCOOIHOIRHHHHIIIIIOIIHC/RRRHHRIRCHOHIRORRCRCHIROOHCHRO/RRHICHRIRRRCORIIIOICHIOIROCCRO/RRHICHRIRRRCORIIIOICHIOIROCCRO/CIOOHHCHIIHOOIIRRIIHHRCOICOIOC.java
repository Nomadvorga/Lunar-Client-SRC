/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.HashMap;
import toxi.util.datatypes.UndirectedGraph;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements JsonDeserializer<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHRRIHORRHOCOIOROOCIHROHHCOIRH(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        UndirectedGraph<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> undirectedGraph = new UndirectedGraph<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
        if (!(jsonElement instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject = (JsonObject)jsonElement;
        JsonElement jsonElement2 = jsonObject.get("nodes");
        if (!(jsonElement2 instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject2 = (JsonObject)jsonElement2;
        HashMap<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC> hashMap = new HashMap<String, CRRRHIIOROHIIOHRHHHRHOHIHCROHC>();
        for (String object2 : jsonObject2.keySet()) {
            JsonElement jsonElement3 = jsonObject2.get(object2);
            if (!(jsonElement3 instanceof JsonObject)) {
                throw new JsonParseException(jsonElement.toString());
            }
            JsonObject jsonObject3 = (JsonObject)jsonElement3;
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI(jsonObject3);
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                throw new JsonParseException(jsonElement.toString());
            }
            hashMap.put(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getUuid(), cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
            undirectedGraph.add(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
        JsonElement jsonElement4 = jsonObject.get("links");
        if (!(jsonElement4 instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject4 = (JsonObject)jsonElement4;
        for (String string : jsonObject4.keySet()) {
            if (!hashMap.containsKey(string)) {
                throw new JsonParseException(jsonElement.toString());
            }
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)hashMap.get(string);
            JsonElement jsonElement5 = jsonObject4.get(string);
            if (!(jsonElement5 instanceof JsonArray)) {
                throw new JsonParseException(jsonElement.toString());
            }
            JsonArray jsonArray = (JsonArray)jsonElement5;
            for (JsonElement jsonElement6 : jsonArray) {
                if (!(jsonElement6 instanceof JsonPrimitive)) {
                    throw new JsonParseException(jsonElement.toString());
                }
                JsonPrimitive jsonPrimitive = (JsonPrimitive)jsonElement6;
                if (!jsonPrimitive.isString()) {
                    throw new JsonParseException(jsonElement.toString());
                }
                String string2 = jsonPrimitive.getAsString();
                if (!hashMap.containsKey(string2)) {
                    throw new JsonParseException(jsonElement.toString());
                }
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC2 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)hashMap.get(string2);
                undirectedGraph.connect(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, cRRRHIIOROHIIOHRHHHRHOHIHCROHC2);
            }
        }
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(undirectedGraph);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(jsonElement, type, jsonDeserializationContext);
    }
}

