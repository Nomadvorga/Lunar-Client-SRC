/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    GL_NEVER(512),
    GL_LESS(513),
    GL_EQUAL(514),
    GL_LEQUAL(515),
    GL_GREATER(516),
    GL_NOTEQUAL(517),
    GL_GEQUAL(518),
    GL_ALWAYS(519);

    private final int id;

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromId(int n) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.id != n) continue;
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        return null;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2) {
        this.id = n2;
    }

    static {
    }
}

