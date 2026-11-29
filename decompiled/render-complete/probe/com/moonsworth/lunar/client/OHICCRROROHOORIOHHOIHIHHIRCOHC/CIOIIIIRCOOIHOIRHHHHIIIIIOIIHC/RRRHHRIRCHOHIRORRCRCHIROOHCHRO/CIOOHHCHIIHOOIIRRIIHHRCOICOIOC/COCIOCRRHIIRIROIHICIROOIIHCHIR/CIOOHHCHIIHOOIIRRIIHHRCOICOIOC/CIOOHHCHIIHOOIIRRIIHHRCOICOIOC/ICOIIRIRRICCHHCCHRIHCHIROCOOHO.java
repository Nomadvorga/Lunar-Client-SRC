/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    DEFAULT("default", 0),
    SMALL("small", 1),
    NORMAL("normal", 2),
    LARGE("large", 3);

    private final String translationKey;
    private final int scale;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string2, int n2) {
        this.translationKey = string2;
        this.scale = n2;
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

    @Generated
    public int getScale() {
        return this.scale;
    }

    static {
    }
}

