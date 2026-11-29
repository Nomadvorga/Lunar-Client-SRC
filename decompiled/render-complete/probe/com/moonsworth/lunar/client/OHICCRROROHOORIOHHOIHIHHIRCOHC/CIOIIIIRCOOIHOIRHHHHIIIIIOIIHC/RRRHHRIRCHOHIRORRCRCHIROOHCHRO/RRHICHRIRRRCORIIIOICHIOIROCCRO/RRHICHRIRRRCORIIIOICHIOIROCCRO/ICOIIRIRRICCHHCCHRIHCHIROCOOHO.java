/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
implements JsonDeserializer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OICHIRCRICRRCCOCCIRIIOCOOHOHCR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!(jsonElement instanceof JsonObject)) {
            throw new JsonParseException(jsonElement.toString());
        }
        JsonObject jsonObject = (JsonObject)jsonElement;
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new EnumMap<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Set<Vector3ic>>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class));
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
            JsonElement jsonElement2 = jsonObject.get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getId());
            if (jsonElement2 == null) {
                throw new JsonParseException(jsonElement.toString());
            }
            if (!(jsonElement2 instanceof JsonArray)) {
                throw new JsonParseException(jsonElement.toString());
            }
            JsonArray jsonArray = (JsonArray)jsonElement2;
            for (JsonElement jsonElement3 : jsonArray) {
                if (!(jsonElement3 instanceof JsonObject)) {
                    throw new JsonParseException(jsonElement.toString());
                }
                JsonObject jsonObject2 = (JsonObject)jsonElement3;
                JsonElement jsonElement4 = jsonObject2.get("x");
                JsonElement jsonElement5 = jsonObject2.get("y");
                JsonElement jsonElement6 = jsonObject2.get("z");
                if (jsonElement4 == null || jsonElement5 == null || jsonElement6 == null) {
                    throw new JsonParseException(jsonElement.toString());
                }
                if (!(jsonElement4.isJsonPrimitive() && jsonElement5.isJsonPrimitive() && jsonElement6.isJsonPrimitive())) {
                    throw new JsonParseException(jsonElement.toString());
                }
                Vector3i vector3i = new Vector3i(jsonElement4.getAsInt(), jsonElement5.getAsInt(), jsonElement6.getAsInt());
                hashSet.add(vector3i);
            }
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CROIROHHOROCRCIORHHRHIOOICOCOC().put(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, hashSet);
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(jsonElement, type, jsonDeserializationContext);
    }
}

