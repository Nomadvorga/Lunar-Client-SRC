/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    OPAQUE("particles_opaque"),
    ALPHA("particles_alpha"),
    BLEND("particles_blend");

    public final String id;

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC fromString(String string) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
            if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.id.equals(string)) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return OPAQUE;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
        this.id = string2;
    }

    static {
    }
}

