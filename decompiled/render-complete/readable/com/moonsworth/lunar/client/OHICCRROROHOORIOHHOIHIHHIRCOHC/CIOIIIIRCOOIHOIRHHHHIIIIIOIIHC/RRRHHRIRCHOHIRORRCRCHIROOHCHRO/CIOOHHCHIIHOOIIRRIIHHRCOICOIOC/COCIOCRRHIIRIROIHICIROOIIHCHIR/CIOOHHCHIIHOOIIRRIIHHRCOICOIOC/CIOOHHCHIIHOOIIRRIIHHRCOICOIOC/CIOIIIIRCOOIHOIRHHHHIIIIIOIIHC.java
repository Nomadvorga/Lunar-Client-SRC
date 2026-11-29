/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    FULLSCREEN("fullscreen"),
    FULLSCREEN_2("fullscreen2"),
    WINDOWED("window");

    final private String translationKey;

    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string2) {
        this.translationKey = string2;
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

