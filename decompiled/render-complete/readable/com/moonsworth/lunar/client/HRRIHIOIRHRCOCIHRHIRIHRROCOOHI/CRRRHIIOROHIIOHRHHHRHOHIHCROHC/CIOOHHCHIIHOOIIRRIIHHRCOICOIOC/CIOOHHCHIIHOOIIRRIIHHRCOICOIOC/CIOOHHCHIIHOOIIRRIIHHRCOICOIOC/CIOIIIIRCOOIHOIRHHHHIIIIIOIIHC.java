/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    ROTATE_XYZ("rotate_xyz"),
    ROTATE_Y("rotate_y"),
    LOOKAT_XYZ("lookat_xyz"),
    LOOKAT_Y("lookat_y"),
    DIRECTION_X("direction_x"),
    DIRECTION_Y("direction_y"),
    DIRECTION_Z("direction_z");

    final public String id;

    public static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC fromString(String string) {
        for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()) {
            if (!cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.id.equals(string)) continue;
            return cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
        return null;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
        this.id = string2;
    }

    static {
    }
}

