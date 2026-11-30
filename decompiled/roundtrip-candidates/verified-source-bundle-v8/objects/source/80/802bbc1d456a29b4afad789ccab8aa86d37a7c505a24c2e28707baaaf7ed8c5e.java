/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CCIHRCIHIIRIRCCRORROORHRRRICCC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    LEFT(-1, 0),
    UP(0, 1),
    RIGHT(1, 0),
    DOWN(0, -1);

    private final int i;
    private final int j;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getAdjacent() {
        return this == LEFT ? DOWN : CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()[this.ordinal() - 1];
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC getOpposite() {
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.values()[(this.ordinal() + 2) % 4];
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n2, int n3) {
        this.i = n2;
        this.j = n3;
    }

    @Generated
    public int getI() {
        return this.i;
    }

    @Generated
    public int getJ() {
        return this.j;
    }

    static {
    }
}

