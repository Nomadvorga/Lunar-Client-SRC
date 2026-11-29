/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    GLACITE("Glacite", -8013569),
    TUNGSTEN("Tungsten", -8357518),
    UMBER("Umber", -2397184),
    CITRINE("Citrine", -5223168),
    AQUAMARINE("Aquamarine", -13324112),
    PERIDOT("Peridot", -16751078),
    ONYX("Onyx", -16777216);

    final private String id;
    final private int color;

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO fromId(String string) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getId().equals(string)) continue;
            return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        }
        return null;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, int n2) {
        this.id = string2;
        this.color = n2;
    }

    static {
    }
}

