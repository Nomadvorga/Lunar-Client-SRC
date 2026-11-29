/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import lombok.Generated;

public enum OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    DAY("\u2600"),
    NIGHT("\u263d"),
    RAIN("\u2614"),
    THUNDER("\u26a1");

    private final String icon;

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO getFromIcon(String string) {
        for (OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO : OOOIOHCCCRHHIIRHHIORRIOIRORICO.values()) {
            if (!oOOIOHCCCRHHIIRHHIORRIOIRORICO.getIcon().equals(string)) continue;
            return oOOIOHCCCRHHIIRHHIORRIOIRORICO;
        }
        return null;
    }

    @Generated
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string2) {
        this.icon = string2;
    }

    @Generated
    public String getIcon() {
        return this.icon;
    }

    static {
    }
}

