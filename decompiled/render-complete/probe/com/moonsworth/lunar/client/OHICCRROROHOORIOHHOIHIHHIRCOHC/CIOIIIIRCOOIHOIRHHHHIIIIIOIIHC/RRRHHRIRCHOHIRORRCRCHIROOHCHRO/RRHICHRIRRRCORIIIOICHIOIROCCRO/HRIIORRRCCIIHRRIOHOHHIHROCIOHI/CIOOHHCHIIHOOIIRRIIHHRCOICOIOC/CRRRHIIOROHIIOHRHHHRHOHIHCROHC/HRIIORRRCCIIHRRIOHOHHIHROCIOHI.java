/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import lombok.Generated;
import org.apache.commons.lang3.text.WordUtils;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    BAT(false),
    CHEST(false),
    ITEM_DROP(false),
    ESSENCE(true),
    FAIRY_SOUL(true);

    private final boolean nonstandardShape;

    public String toString() {
        return WordUtils.capitalizeFully((String)this.name().replace('_', ' '), (char[])new char[]{' '});
    }

    @Generated
    public boolean isNonstandardShape() {
        return this.nonstandardShape;
    }

    @Generated
    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(boolean bl) {
        this.nonstandardShape = bl;
    }

    static {
    }
}

