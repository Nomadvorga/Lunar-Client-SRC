/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHRCIIOCOOCHICHORRHRRORCHOIOH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import java.io.IOException;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    VERSION_1_12_0,
    VERSION_1_14_0,
    VERSION_1_21_20;


    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
    }

    @CCHRCIIOCOOCHICHORRHRRORCHOIOH
    public String toValue() {
        switch (this) {
            case VERSION_1_12_0: {
                return "1.12.0";
            }
            case VERSION_1_14_0: {
                return "1.14.0";
            }
            case VERSION_1_21_20: {
                return "1.21.20";
            }
        }
        return null;
    }

    @OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
    public static ICOIIRIRRICCHHCCHRIHCHIROCOOHO forValue(String string) {
        if (string.equals("1.12.0")) {
            return VERSION_1_12_0;
        }
        if (string.equals("1.14.0")) {
            return VERSION_1_14_0;
        }
        if (string.equals("1.21.20")) {
            return VERSION_1_21_20;
        }
        throw new IOException("Cannot deserialize FormatVersion");
    }

    static {
    }
}

