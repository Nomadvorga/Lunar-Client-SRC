/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    SELF("SELF", null),
    ASTRONAUT("ASTRONAUT", "slim"),
    ASTRONAUT_DARK("ASTRONAUT_DARK", "slim"),
    WHITE("WHITE", "default");

    final String id;
    HHHIHHHCCHIORIOORIHOICHOORCOOR skinLocation;
    final String skinType;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2, String string3) {
        this.id = string2;
        this.skinType = string3;
    }

    public HHHIHHHCCHIORIOORIHOICHOORCOOR getSkinLocation() {
        if (this.skinLocation == null && this != SELF) {
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION == 0) {
                this.skinLocation = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "skins/" + this.id.toLowerCase() + "_1.7.png");
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$bindTexture(this.skinLocation);
            } else {
                this.skinLocation = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "skins/" + this.id.toLowerCase() + ".png");
            }
        }
        return this.skinLocation;
    }

    public String toString() {
        return this.id;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getSkinType() {
        return this.skinType;
    }

    static {
    }
}

