/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import lombok.Generated;

public enum CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    ICE_FILL(-132, -492),
    ICE_PATH(-60, -276),
    BLAZE_LOWER(-96, -204),
    BLAZE_UPPER(-60, -204),
    TP_MAZE(-60, -456),
    THREE_WEIRDOS(-60, -96),
    WATER_BOARD(-60, -60),
    TIC_TAC_TOE(-96, -168),
    QUIZ(-60, -600),
    BOULDER(-60, -564),
    BOMB(-60, -636),
    CREEPER_BEAMS(-60, -528);

    final private int x;
    final private int y;

    public static CRIHCRIRROOHHOHCCHOCIICHHIRRHR getByCoords(int n, int n2) {
        for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR : CRIHCRIRROOHHOHCCHOCIICHHIRRHR.values()) {
            if (cRIHCRIRROOHHOHCCHOCIICHHIRRHR.x != n || cRIHCRIRROOHHOHCCHOCIICHHIRRHR.y != n2) continue;
            return cRIHCRIRROOHHOHCCHOCIICHHIRRHR;
        }
        return null;
    }

    @Generated
    public int getX() {
        return this.x;
    }

    @Generated
    public int getY() {
        return this.y;
    }

    @Generated
    private CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n2, int n3) {
        this.x = n2;
        this.y = n3;
    }

    static {
    }
}

