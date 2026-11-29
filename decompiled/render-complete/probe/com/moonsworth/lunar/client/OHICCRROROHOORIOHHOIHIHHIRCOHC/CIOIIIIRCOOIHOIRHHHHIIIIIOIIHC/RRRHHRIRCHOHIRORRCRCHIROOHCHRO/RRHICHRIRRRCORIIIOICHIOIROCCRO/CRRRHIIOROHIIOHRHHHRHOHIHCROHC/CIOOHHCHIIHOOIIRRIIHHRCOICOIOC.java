/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.joml.Vector3i;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements JsonDeserializer<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        EnumMap<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<Vector3i>> enumMap = new EnumMap<CRRRHIIOROHIIOHRHHHRHOHIHCROHC, Set<Vector3i>>(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class);
        for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            try {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.valueOf(entry.getKey());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                continue;
            }
            HashSet<Vector3i> hashSet = new HashSet<Vector3i>();
            for (JsonElement jsonElement2 : entry.getValue().getAsJsonArray()) {
                JsonObject jsonObject = jsonElement2.getAsJsonObject();
                hashSet.add(new Vector3i(jsonObject.get("x").getAsInt(), jsonObject.get("y").getAsInt(), jsonObject.get("z").getAsInt()));
            }
            enumMap.put(cRRRHIIOROHIIOHRHHHRHOHIHCROHC, hashSet);
        }
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(enumMap);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonElement, type, jsonDeserializationContext);
    }
}

