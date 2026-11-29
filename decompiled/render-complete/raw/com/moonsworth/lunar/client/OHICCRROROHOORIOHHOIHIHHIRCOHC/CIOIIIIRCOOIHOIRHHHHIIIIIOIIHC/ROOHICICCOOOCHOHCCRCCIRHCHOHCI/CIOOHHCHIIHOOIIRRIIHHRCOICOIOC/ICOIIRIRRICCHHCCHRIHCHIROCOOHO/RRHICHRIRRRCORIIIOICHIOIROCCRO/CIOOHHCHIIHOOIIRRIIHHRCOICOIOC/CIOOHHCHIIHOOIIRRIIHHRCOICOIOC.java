/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    HORIZONTAL("horizontal"),
    VERTICAL("vertical");

    private final String id;

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
        this.id = string2;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    static {
    }
}

