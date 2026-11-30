/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    @Override
    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH();
    }

    @Override
    public JsonPrimitive CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonPrimitive jsonPrimitive) {
        if (string.startsWith("maxFps") && jsonPrimitive.getAsString().equals("0")) {
            return new JsonPrimitive(60);
        }
        if (string.startsWith("chatOpacity")) {
            return new JsonPrimitive(Math.max(0.4, (double)jsonPrimitive.getAsFloat()));
        }
        if (string.startsWith("key_") && jsonPrimitive.isNumber()) {
            return new JsonPrimitive(com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CROICRIRIOIHIHOORRCIRCIRORORCH(jsonPrimitive.getAsInt()));
        }
        return jsonPrimitive;
    }
}

