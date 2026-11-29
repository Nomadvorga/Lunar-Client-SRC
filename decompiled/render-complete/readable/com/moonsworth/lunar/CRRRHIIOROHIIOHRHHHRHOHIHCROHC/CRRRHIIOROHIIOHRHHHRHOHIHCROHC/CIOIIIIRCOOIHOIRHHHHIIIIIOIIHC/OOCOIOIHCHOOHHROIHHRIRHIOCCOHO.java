/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
{
    LESS_DEPTH_TEST(513, true),
    EQUAL_DEPTH_TEST(514, true),
    LEQUAL_DEPTH_TEST(515, true),
    GREATER_DEPTH_TEST(516, true),
    NO_DEPTH_TEST(519, true),
    NEVER_DEPTH_TEST(512, true),
    NOTEQUAL_DEPTH_TEST(517, true),
    GEQUAL_DEPTH_TEST(518, true);

    final private int glId;
    final private boolean supported;

    @Override
    public boolean isSupported() {
        return this.supported;
    }

    @Override
    @Generated
    public int getGlId() {
        return this.glId;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, boolean bl) {
        this.glId = n2;
        this.supported = bl;
    }

    static {
    }
}

