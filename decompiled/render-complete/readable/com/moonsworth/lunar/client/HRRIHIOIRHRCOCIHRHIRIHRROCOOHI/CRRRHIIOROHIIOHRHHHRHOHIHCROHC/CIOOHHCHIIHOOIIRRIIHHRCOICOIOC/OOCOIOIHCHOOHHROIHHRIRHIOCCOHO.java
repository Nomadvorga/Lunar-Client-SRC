/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    LINEAR("linear"),
    HERMITE("catmull_rom");

    final public String id;

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromString(String string) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.id.equals(string)) continue;
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        return LINEAR;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
        this.id = string2;
    }

    static {
    }
}

