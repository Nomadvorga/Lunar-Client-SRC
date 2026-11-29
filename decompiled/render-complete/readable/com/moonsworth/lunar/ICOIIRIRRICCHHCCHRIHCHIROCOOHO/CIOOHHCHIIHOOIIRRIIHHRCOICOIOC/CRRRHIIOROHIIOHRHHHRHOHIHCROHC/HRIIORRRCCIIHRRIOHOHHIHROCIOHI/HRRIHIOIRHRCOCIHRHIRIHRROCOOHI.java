/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

public class HRRIHIOIRHRCOCIHRHIRIHRROCOOHI {
    private HRRIHIOIRHRCOCIHRHIRIHRROCOOHI() {
        super();
    }

    public static OCOCOCCRHCHOHCCHOROCHRHOIIIIRR OHICCRROROHOORIOHHOIHIHHIRCOHC(Object object, boolean bl) {
        if (object == null) {
            return null;
        }
        if (object instanceof OCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
            return (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)object;
        }
        if (!(object instanceof Class)) {
            throw new IllegalArgumentException(String.format("AnnotationIntrospector returned EnumNamingStrategy definition of type %s; expected type `Class<EnumNamingStrategy>` instead", CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR(object)));
        }
        Class clazz = (Class)object;
        if (clazz == OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class) {
            return null;
        }
        if (!OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.class.isAssignableFrom(clazz)) {
            throw new IllegalArgumentException(String.format("Problem with AnnotationIntrospector returned Class %s; expected `Class<EnumNamingStrategy>`", CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OIHOHIIHIRICCOIIHICHCHRRHRCIRR(clazz)));
        }
        return (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(clazz, bl);
    }
}

