/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    LEFT("leftHand", false),
    RIGHT("rightHand", true);

    public final String id;
    public final boolean enabledByDefault;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO opposite() {
        return this == LEFT ? RIGHT : LEFT;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, boolean bl) {
        this.id = string2;
        this.enabledByDefault = bl;
    }

    static {
    }
}

