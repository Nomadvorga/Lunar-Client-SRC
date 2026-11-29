/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    COUNT_2(2),
    COUNT_3(3),
    COUNT_4(4),
    COUNT_5(5);

    private final int chestsPerRow;

    @Override
    public String id() {
        return "chestsPerRow" + this.chestsPerRow;
    }

    @Override
    public String toString() {
        return String.valueOf(this.chestsPerRow);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
        this.chestsPerRow = n2;
    }

    @Generated
    public int getChestsPerRow() {
        return this.chestsPerRow;
    }

    static {
    }
}

