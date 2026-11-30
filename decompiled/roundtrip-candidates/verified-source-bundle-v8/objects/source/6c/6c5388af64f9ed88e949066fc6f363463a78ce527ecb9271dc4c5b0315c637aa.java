/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Doubles
 *  com.google.common.primitives.Floats
 *  com.google.common.primitives.Ints
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.primitives.Ints;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    @Override
    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return true;
    }

    @Override
    public JsonPrimitive CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, JsonPrimitive jsonPrimitive) {
        String string2 = jsonPrimitive.getAsString();
        if (string2.equals("true") || string2.equals("false")) {
            return new JsonPrimitive(Boolean.parseBoolean(string2));
        }
        Integer n = Ints.tryParse((String)string2);
        if (n != null) {
            return new JsonPrimitive(n);
        }
        Float f = Floats.tryParse((String)string2);
        if (f != null) {
            return new JsonPrimitive(f);
        }
        Double d = Doubles.tryParse((String)string2);
        if (d != null) {
            return new JsonPrimitive(d);
        }
        return jsonPrimitive;
    }
}

