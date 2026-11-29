/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    NONE(0, "none"),
    THIRD_PERSON_LEFT_HAND(1, "thirdperson_lefthand"),
    THIRD_PERSON_RIGHT_HAND(2, "thirdperson_righthand"),
    FIRST_PERSON_LEFT_HAND(3, "firstperson_lefthand"),
    FIRST_PERSON_RIGHT_HAND(4, "firstperson_righthand"),
    HEAD(5, "head"),
    GUI(6, "gui"),
    GROUND(7, "ground"),
    FIXED(8, "fixed");

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] VALUES;
    private final byte id;
    private final String name;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2, String string2) {
        this.name = string2;
        this.id = (byte)n2;
    }

    public String getSerializedName() {
        return this.name;
    }

    public boolean firstPerson() {
        return this == FIRST_PERSON_LEFT_HAND || this == FIRST_PERSON_RIGHT_HAND;
    }

    @Generated
    public byte getId() {
        return this.id;
    }

    static {
        VALUES = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values();
    }
}

