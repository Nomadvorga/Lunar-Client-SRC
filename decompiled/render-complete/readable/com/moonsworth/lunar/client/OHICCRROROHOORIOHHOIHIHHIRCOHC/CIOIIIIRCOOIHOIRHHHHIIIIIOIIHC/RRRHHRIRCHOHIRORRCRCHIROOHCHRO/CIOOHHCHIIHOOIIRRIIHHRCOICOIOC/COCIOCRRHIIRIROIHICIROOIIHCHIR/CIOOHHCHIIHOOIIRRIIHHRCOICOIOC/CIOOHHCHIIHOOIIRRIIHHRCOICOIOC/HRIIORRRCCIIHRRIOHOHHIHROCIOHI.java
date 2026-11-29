/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    LIGHT("defaultLight", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DEFAULT_LIGHT),
    DARK("defaultDark", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DEFAULT_DARK),
    BLUE("darkBlue", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DARK_BLUE);

    final private String translationKey;
    final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC theme;

    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string2, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.translationKey = string2;
        this.theme = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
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
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getTheme() {
        return this.theme;
    }

    static {
    }
}

