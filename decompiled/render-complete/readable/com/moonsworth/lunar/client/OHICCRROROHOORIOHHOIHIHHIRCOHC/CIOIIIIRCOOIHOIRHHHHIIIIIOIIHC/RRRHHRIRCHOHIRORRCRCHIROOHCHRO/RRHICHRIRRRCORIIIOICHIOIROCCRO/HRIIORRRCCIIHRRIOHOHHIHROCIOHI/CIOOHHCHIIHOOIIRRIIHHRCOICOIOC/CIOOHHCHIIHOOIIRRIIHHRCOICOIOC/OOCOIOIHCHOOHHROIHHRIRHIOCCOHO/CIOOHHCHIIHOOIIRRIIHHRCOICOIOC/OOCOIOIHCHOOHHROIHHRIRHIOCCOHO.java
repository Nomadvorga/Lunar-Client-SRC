/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    PRIMARY(0, "primary"),
    SECONDARY(2, "secondary"),
    SPIRIT_LEAP(1, "spiritLeap");

    final private int id;
    final private String optionPrefix;

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, String string2) {
        this.id = n2;
        this.optionPrefix = string2;
    }

    @Generated
    public int getId() {
        return this.id;
    }

    @Generated
    public String getOptionPrefix() {
        return this.optionPrefix;
    }

    static {
    }
}

