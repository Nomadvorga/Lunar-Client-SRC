/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
{
    GL_POINT(6912, false),
    GL_LINE(6913, true),
    GL_FILL(6914, true);

    final private int glId;
    final private boolean supported;

    @Override
    @Generated
    public int getGlId() {
        return this.glId;
    }

    @Override
    @Generated
    public boolean isSupported() {
        return this.supported;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n2, boolean bl) {
        this.glId = n2;
        this.supported = bl;
    }

    static {
    }
}

