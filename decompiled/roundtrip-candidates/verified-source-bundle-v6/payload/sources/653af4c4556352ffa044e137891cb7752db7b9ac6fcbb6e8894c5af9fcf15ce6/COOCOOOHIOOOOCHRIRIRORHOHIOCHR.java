/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRORCOIORCORROCIRORIIOROOCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Object object, JsonObject jsonObject) {
        if (object instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
            if (jsonObject.has("enabled")) {
                return;
            }
            CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(jsonObject, "options").ifPresent(jsonObject2 -> {
                if (!jsonObject2.isEmpty()) {
                    jsonObject.add("enabled", new JsonPrimitive(true));
                }
            });
        }
    }
}

