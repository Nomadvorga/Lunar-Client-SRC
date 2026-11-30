/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.Locale;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    HATS,
    BODYWEAR;

    private final HHHIHHHCCHIORIOORIHOICHOORCOOR location = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "cosmetics/indexes/" + this.name().toLowerCase(Locale.ROOT) + ".json");

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getLocation() {
        return this.location;
    }

    static {
    }
}

