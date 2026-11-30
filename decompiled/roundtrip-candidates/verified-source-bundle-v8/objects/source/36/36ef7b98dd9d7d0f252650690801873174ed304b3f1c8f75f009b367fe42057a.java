/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    IN_WORLD(false, false),
    IN_WORLD_PLAYER_MODEL(true, false),
    IN_COSMETIC_PLAYER_MODEL(true, false),
    IN_COSMETIC_PLAYER_GUI_MODEL(true, true),
    IN_COSMETIC_PLAYER_GUI(false, true);

    private final boolean usesPlayer;
    private final boolean inGui;

    @Generated
    public boolean isUsesPlayer() {
        return this.usesPlayer;
    }

    @Generated
    public boolean isInGui() {
        return this.inGui;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(boolean bl, boolean bl2) {
        this.usesPlayer = bl;
        this.inGui = bl2;
    }

    static {
    }
}

