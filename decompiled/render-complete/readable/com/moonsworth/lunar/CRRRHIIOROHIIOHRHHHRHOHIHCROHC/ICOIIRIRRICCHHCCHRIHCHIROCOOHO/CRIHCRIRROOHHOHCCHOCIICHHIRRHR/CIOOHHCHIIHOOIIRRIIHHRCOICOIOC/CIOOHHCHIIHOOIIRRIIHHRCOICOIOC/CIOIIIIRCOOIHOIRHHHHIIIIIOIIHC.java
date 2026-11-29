/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    GL_FLAT(7424),
    GL_SMOOTH(7425);

    final private int id;

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC fromId(int n) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
            if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.id != n) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return null;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n2) {
        this.id = n2;
    }

    static {
    }
}

