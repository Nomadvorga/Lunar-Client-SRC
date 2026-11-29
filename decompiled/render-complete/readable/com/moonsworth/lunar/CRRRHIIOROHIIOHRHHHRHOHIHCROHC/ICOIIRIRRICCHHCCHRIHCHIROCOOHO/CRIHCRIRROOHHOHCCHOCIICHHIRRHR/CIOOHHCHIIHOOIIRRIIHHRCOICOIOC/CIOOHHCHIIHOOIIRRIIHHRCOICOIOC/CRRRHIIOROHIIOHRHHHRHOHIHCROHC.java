/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    GL_MODELVIEW(5888),
    GL_PROJECTION(5889),
    GL_TEXTURE(5890),
    GL_COLOR(6144);

    final private int id;

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC fromId(int n) {
        for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC : CRRRHIIOROHIIOHRHHHRHOHIHCROHC.values()) {
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.id != n) continue;
            return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        }
        return null;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2) {
        this.id = n2;
    }

    static {
    }
}

