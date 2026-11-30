/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.lang.reflect.Type;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements JsonSerializer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public JsonElement CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("title", cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getTitle());
        Throwable throwable = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getCause();
        jsonObject.addProperty("message", throwable.getClass().getName() + ": " + throwable.getMessage());
        JsonArray jsonArray = new JsonArray();
        for (StackTraceElement stackTraceElement : throwable.getStackTrace()) {
            jsonArray.add(new JsonPrimitive(stackTraceElement.toString()));
        }
        jsonObject.add("stacktrace", jsonArray);
        return jsonObject;
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)object, type, jsonSerializationContext);
    }
}

