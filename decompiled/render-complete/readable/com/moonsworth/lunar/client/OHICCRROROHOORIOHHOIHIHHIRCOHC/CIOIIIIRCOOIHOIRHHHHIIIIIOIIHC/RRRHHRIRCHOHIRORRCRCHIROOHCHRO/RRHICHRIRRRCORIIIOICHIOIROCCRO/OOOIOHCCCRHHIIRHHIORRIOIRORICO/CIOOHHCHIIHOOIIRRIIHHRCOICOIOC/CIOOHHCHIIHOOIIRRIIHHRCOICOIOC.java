/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    SQUARE("square", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("square"), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("square_border")),
    ROUNDED_SQUARE("roundedSquare", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("rounded_square"), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("rounded_square_border")),
    CIRCLE("circle", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("circle"), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getTexture("circle_border"));

    final private String id;
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR buttonTexture;
    final private HHHIHHHCCHIORIOORIHOICHOORCOOR borderTexture;

    private static HHHIHHHCCHIORIOORIHOICHOORCOOR getTexture(String string) {
        return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "skyblock/inventorybuttons/" + string + ".png");
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR2) {
        this.id = string2;
        this.buttonTexture = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.borderTexture = hHHIHHHCCHIORIOORIHOICHOORCOOR2;
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getButtonTexture() {
        return this.buttonTexture;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getBorderTexture() {
        return this.borderTexture;
    }

    static {
    }
}

