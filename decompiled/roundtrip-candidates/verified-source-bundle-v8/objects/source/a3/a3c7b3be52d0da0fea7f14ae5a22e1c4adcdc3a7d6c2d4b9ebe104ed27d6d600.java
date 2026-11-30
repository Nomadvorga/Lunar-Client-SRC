/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHRCIIOCOOCHICHORRHRRORCHOIOH;
import java.io.IOException;

public enum OCOCOCCRHCHOHCCHOROCHRHOIIIIRR {
    QUAD_LIST,
    TRI_LIST;


    private OCOCOCCRHCHOHCCHOROCHRHOIIIIRR() {
    }

    @CCHRCIIOCOOCHICHORRHRRORCHOIOH
    public String toValue() {
        switch (this) {
            case QUAD_LIST: {
                return "quad_list";
            }
            case TRI_LIST: {
                return "tri_list";
            }
        }
        return null;
    }

    @com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
    public static OCOCOCCRHCHOHCCHOROCHRHOIIIIRR forValue(String string) {
        if (string.equals("quad_list")) {
            return QUAD_LIST;
        }
        if (string.equals("tri_list")) {
            return TRI_LIST;
        }
        throw new IOException("Cannot deserialize PolysEnum");
    }

    static {
    }
}

