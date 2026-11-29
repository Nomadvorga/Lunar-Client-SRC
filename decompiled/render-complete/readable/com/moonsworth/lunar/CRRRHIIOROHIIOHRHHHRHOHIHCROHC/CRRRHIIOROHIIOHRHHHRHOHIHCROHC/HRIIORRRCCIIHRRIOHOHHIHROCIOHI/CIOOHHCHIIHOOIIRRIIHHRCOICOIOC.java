/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    RGBA8(4),
    RED8(1),
    DEPTH32(4);

    final private int pixelSize;

    public boolean hasColorAspect() {
        return this == RGBA8 || this == RED8;
    }

    public boolean hasDepthAspect() {
        return this == DEPTH32;
    }

    @Generated
    public int pixelSize() {
        return this.pixelSize;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
        this.pixelSize = n2;
    }

    static {
    }
}

