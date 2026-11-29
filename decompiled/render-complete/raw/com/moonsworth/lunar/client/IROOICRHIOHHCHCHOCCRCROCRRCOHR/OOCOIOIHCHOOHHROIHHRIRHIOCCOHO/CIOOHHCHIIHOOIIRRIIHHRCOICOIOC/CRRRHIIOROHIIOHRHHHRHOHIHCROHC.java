/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OIHOHIIHIRICCOIIHICHCHRRHRCIRR();
    }

    @Override
    public JsonPrimitive CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonPrimitive jsonPrimitive) {
        if (string.startsWith("chatOpacity")) {
            return new JsonPrimitive(Math.max(0.4, (double)jsonPrimitive.getAsFloat()));
        }
        if (string.startsWith("key_") && jsonPrimitive.isString()) {
            return new JsonPrimitive(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIOOCOOCOHHCIRIOHCHOHIIHORROOI(jsonPrimitive.getAsString()));
        }
        return jsonPrimitive;
    }
}

