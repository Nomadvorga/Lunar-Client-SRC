/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import java.util.HashMap;
import org.joml.Vector3i;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements JsonDeserializer<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        HashMap<String, HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>> hashMap = new HashMap<String, HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>>();
        for (String string : jsonObject.keySet()) {
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> hashMap2 = new HashMap<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            for (String string2 : jsonObject2.keySet()) {
                JsonObject jsonObject3 = jsonObject2.getAsJsonObject(string2);
                hashMap2.put(string2, new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IRIHCHCOHCRRCHIOORCHRORHOOHIRH(jsonObject3.get("pos").getAsString()), jsonObject3.get("message").getAsString()));
            }
            hashMap.put(string, hashMap2);
        }
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hashMap);
    }

    private Vector3i IRIHCHCOHCRRCHIOORCHRORHOOHIRH(String string) {
        String[] stringArray = string.split(",");
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray[1]);
        int n3 = Integer.parseInt(stringArray[2]);
        return new Vector3i(n, n2, n3);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(jsonElement, type, jsonDeserializationContext);
    }
}

