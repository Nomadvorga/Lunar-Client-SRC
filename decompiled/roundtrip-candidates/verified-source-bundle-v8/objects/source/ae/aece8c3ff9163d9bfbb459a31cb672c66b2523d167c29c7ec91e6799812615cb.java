/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import lombok.Generated;

public enum RRHICHRIRRRCORIIIOICHIOIROCCRO {
    INFO("info"),
    SUCCESS("success"),
    WARNING("warning"),
    ERROR("error");

    private final HHHIHHHCCHIORIOORIHOICHOORCOOR icon;

    private RRHICHRIRRRCORIIIOICHIOIROCCRO(String string2) {
        this.icon = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/notifications/" + string2 + "-24x24.png");
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
        return this.icon;
    }

    static {
    }
}

