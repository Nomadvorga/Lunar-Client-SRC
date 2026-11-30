/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    GOLD("Gold", "skins/119ab896bb481ef96081065c7e3df8a04885b76b"),
    DIAMOND("Diamond", "skins/19d0bd2954efc6d7a291b04a286b19553c85aff5"),
    EMERALD("Emerald", "skins/68cce765761625513b8276bad8f1dd737cf80b5f"),
    LAPIS("Lapis", "skins/b5493f3915934034e1a34af62030aefd5bed9645");

    private final String id;
    private final String skinPath;

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getSkinPath() {
        return this.skinPath;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, String string3) {
        this.id = string2;
        this.skinPath = string3;
    }

    static {
    }
}

