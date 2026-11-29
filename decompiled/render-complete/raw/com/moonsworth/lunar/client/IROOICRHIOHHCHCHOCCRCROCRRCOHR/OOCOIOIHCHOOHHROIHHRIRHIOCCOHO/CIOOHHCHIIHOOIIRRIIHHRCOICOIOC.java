/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public int process(String string, int n) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new JsonPrimitive(n)).getAsInt();
    }

    public boolean process(String string, boolean bl) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new JsonPrimitive(bl)).getAsBoolean();
    }

    public String process(String string, String string2) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new JsonPrimitive(string2)).getAsString();
    }

    public double ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, double d) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new JsonPrimitive(d)).getAsDouble();
    }

    public float process(String string, float f) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, new JsonPrimitive(Float.valueOf(f))).getAsFloat();
    }
}

