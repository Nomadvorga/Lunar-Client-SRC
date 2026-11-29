/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class HRHHIHCRCCIORIOOIIHROOIIRHIOHH {
    final static Class<?>[] CIHCRHHRCICHHIROCRRIRIOCHORIII = new Class[0];
    final String CHIIIRCHICCRIRICRRCROICCOHHOOC;
    final Class<?>[] CCOIHIRROIRCOIRRCHOCROICOCCHRH;

    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public HRHHIHCRCCIORIOOIIHROOIIRHIOHH(String string, Class<?>[] classArray) {
        super();
        this.CHIIIRCHICCRIRICRRCROICCOHHOOC = string;
        this.CCOIHIRROIRCOIRRCHOCROICOCCHRH = classArray == null ? CIHCRHHRCICHHIROCRRIRIOCHORIII : classArray;
    }

    public String getName() {
        return this.CHIIIRCHICCRIRICRRCROICCOHHOOC;
    }

    public int ORCRCHICOHOHOCICCIIICHCHHORROH() {
        return this.CCOIHIRROIRCOIRRCHOCROICOCCHRH.length;
    }

    public String toString() {
        return this.CHIIIRCHICCRIRICRRCROICCOHHOOC + "(" + this.CCOIHIRROIRCOIRRCHOCROICOCCHRH.length + "-args)";
    }

    public int hashCode() {
        return this.CHIIIRCHICCRIRICRRCROICCOHHOOC.hashCode() + this.CCOIHIRROIRCOIRRCHOCROICOCCHRH.length;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (object.getClass() != this.getClass()) {
            return false;
        }
        HRHHIHCRCCIORIOOIIHROOIIRHIOHH hRHHIHCRCCIORIOOIIHROOIIRHIOHH = (HRHHIHCRCCIORIOOIIHROOIIRHIOHH)object;
        if (!this.CHIIIRCHICCRIRICRRCROICCOHHOOC.equals(hRHHIHCRCCIORIOOIIHROOIIRHIOHH.CHIIIRCHICCRIRICRRCROICCOHHOOC)) {
            return false;
        }
        Class<?>[] classArray = hRHHIHCRCCIORIOOIIHROOIIRHIOHH.CCOIHIRROIRCOIRRCHOCROICOCCHRH;
        int n = this.CCOIHIRROIRCOIRRCHOCROICOCCHRH.length;
        if (classArray.length != n) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            Class<?> clazz = classArray[i];
            Class<?> clazz2 = this.CCOIHIRROIRCOIRRCHOCROICOCCHRH[i];
            if (clazz == clazz2) continue;
            return false;
        }
        return true;
    }

    static {
    }
}

