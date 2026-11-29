/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;

import java.util.Collection;
import java.util.Map;

public enum OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    Array,
    Collection,
    Map,
    POJO,
    Untyped,
    Integer,
    Float,
    Boolean,
    Enum,
    Textual,
    Binary,
    DateTime,
    OtherScalar;


    private OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
    }

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO fromClass(Class<?> clazz, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        if (clazz.isEnum()) {
            return Enum;
        }
        if (clazz.isArray()) {
            if (clazz == byte[].class) {
                return Binary;
            }
            return Array;
        }
        if (Collection.class.isAssignableFrom(clazz)) {
            return Collection;
        }
        if (Map.class.isAssignableFrom(clazz)) {
            return Map;
        }
        if (clazz == String.class) {
            return Textual;
        }
        return oOOIOHCCCRHHIIRHHIORRIOIRORICO;
    }

    static {
    }
}

