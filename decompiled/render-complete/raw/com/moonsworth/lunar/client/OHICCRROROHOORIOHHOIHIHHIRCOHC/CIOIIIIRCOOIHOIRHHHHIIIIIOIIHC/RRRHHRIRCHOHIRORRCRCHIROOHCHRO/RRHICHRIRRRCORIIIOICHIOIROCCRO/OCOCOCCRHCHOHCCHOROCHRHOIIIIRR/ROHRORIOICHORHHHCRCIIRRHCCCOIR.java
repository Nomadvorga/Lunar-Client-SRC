/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import java.lang.reflect.Type;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
implements JsonDeserializer<HRIOHIIRHHRHHCRORHHIIIICCRRICC> {
    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
    }

    public HRIOHIIRHHRHHCRORHHIIIICCRRICC CCIHRCIHIIRIRCCRORROORHRRRICCC(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonPrimitive()) {
            throw new JsonParseException("Expected a string");
        }
        JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
        if (!jsonPrimitive.isString()) {
            throw new JsonParseException("Expected a string");
        }
        String[] stringArray = jsonPrimitive.getAsString().split(",");
        if (stringArray.length != 3) {
            throw new JsonParseException("Expected 3 comma separated integers");
        }
        int n = Integer.parseInt(stringArray[0]);
        int n2 = Integer.parseInt(stringArray[1]);
        int n3 = Integer.parseInt(stringArray[2]);
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, n2, n3);
    }

    @Override
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.CCIHRCIHIIRIRCCRORROORHRRRICCC(jsonElement, type, jsonDeserializationContext);
    }
}

