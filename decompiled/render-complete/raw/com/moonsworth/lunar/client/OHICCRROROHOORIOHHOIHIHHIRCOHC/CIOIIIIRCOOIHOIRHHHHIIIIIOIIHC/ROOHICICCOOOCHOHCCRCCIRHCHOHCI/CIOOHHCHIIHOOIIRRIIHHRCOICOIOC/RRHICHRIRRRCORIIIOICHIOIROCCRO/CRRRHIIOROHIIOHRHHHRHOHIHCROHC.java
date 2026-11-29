/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.client.util.HIHIOORROORIICRIHCRIIHRRHIRHOR;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HIHIOORROORIICRIHCRIIHRRHIRHOR hIHIOORROORIICRIHCRIIHRRHIRHOR, T t2, T t3, T t4, T t5, float f) {
        Class<?> clazz = t3.getClass();
        if (clazz == Double.class) {
            return (T)Double.valueOf(hIHIOORROORIICRIHCRIIHRRHIRHOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Double)t2, (Double)t3, (Double)t4, (Double)t5, (double)f));
        }
        if (clazz == Float.class) {
            return (T)Float.valueOf(hIHIOORROORIICRIHCRIIHRRHIRHOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(((Float)t2).floatValue(), ((Float)t3).floatValue(), ((Float)t4).floatValue(), ((Float)t5).floatValue(), f));
        }
        if (clazz == Integer.class) {
            return (T)Integer.valueOf((int)hIHIOORROORIICRIHCRIIHRRHIRHOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(((Integer)t2).intValue(), ((Integer)t3).intValue(), ((Integer)t4).intValue(), ((Integer)t5).intValue(), f));
        }
        if (clazz == Long.class) {
            return (T)Long.valueOf((long)hIHIOORROORIICRIHCRIIHRRHIRHOR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(((Long)t2).longValue(), ((Long)t3).longValue(), ((Long)t4).longValue(), ((Long)t5).longValue(), f));
        }
        throw new IllegalArgumentException("Unsupported number type: " + clazz.getSimpleName());
    }
}

