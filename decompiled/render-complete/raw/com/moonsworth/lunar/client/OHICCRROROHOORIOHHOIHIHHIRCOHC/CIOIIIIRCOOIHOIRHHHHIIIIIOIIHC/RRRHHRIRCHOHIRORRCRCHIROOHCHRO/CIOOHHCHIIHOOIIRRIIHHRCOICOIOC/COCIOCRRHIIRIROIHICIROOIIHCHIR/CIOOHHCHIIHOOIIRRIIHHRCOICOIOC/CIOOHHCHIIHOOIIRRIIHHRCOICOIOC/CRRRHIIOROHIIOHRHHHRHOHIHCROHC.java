/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    LOCKED("locked", true, true),
    VISUAL("visual", false, true),
    DISABLED("disabled", false, false);

    private final String translationKey;
    private final boolean isInteractionsLocked;
    private final boolean isVisible;

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string2, boolean bl, boolean bl2) {
        this.translationKey = string2;
        this.isInteractionsLocked = bl;
        this.isVisible = bl2;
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
    public boolean isInteractionsLocked() {
        return this.isInteractionsLocked;
    }

    @Generated
    public boolean isVisible() {
        return this.isVisible;
    }

    static {
    }
}

