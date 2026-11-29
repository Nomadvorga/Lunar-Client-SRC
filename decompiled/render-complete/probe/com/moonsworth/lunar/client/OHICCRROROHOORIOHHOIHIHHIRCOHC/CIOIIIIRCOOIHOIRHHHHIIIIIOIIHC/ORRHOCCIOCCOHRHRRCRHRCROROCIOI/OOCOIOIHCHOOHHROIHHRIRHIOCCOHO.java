/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements JsonDeserializer<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            String[] stringArray = new String[]{};
            HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> hashMap = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                if (entry.getValue().isJsonArray() && entry.getKey().equals("__values__")) {
                    stringArray = (String[])jsonDeserializationContext.deserialize(entry.getValue(), (Type)((Object)String[].class));
                    continue;
                }
                if (!entry.getValue().isJsonObject()) continue;
                CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)jsonDeserializationContext.deserialize(entry.getValue(), (Type)((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class));
                for (String string : entry.getKey().split("\\|")) {
                    hashMap.put(string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                }
            }
            return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(stringArray, hashMap);
        }
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[0], new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>());
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonElement, type, jsonDeserializationContext);
    }
}

