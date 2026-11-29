/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    TINY("tiny"),
    SMALL("small"),
    MEDIUM("medium"),
    LARGE("large");

    private final String translationKey;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2) {
        this.translationKey = string2;
    }

    public int getHeight() {
        return 75 * (this.ordinal() + 2);
    }

    @Override
    public String id() {
        return this.translationKey;
    }

    @Override
    public String getLanguagePath() {
        return "features.STORAGE_OVERLAY.info";
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id(), new Object[0]);
    }

    @Generated
    public String getTranslationKey() {
        return this.translationKey;
    }

    static {
    }
}

