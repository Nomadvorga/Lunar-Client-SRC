/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;
import org.joml.Vector3d;

public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private HHHIHHHCCHIORIOORIHOICHOORCOOR CCHCIOOHRROHCHIHIORHIOCCHHCOOH;
    private String category;
    private boolean ORRCOIIOOHIHHRIHCHCHIHHICCHICI;
    float volume;
    float pitch;
    float OICOOOCCHCCOICCHOIIIRCIORRIHII;
    float IIRHRRCCHORRCHOIHCCRHOOOCCCRCH;
    float ICCOCRHCOIRCRHHOIHOOHRHCHICIHR;

    public Vector3d IOIRCCHIOIIHCCCOROHIIHRICIOOHR() {
        return new Vector3d((double)this.OICOOOCCHCCOICCHOIIIRCIORRIHII, (double)this.IIRHRRCCHORRCHOIHCCRHOOOCCCRCH, (double)this.ICCOCRHCOIRCRHHOIHOOHRHCHICIHR);
    }

    public String getPath() {
        return this.CCHCIOOHRROHCHIHIORHIOCCHHCOOH.bridge$getPath();
    }

    public boolean RIOOOCICOOICIOCHCRHIICOOIRHHHI(String string) {
        return this.getPath().equals(string);
    }

    @Generated
    public ROHRORIOICHORHHHCRCIIRRHCCCOIR(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, String string, boolean bl, float f, float f2, float f3, float f4, float f5) {
        super();
        this.CCHCIOOHRROHCHIHIORHIOCCHHCOOH = hHHIHHHCCHIORIOORIHOICHOORCOOR;
        this.category = string;
        this.ORRCOIIOOHIHHRIHCHCHIHHICCHICI = bl;
        this.volume = f;
        this.pitch = f2;
        this.OICOOOCCHCCOICCHOIIIRCIORRIHII = f3;
        this.IIRHRRCCHORRCHOIHCCRHOOOCCCRCH = f4;
        this.ICCOCRHCOIRCRHHOIHOOHRHCHICIHR = f5;
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR HCHHCIOIIIOHOOOROIROOHCCHRCICH() {
        return this.CCHCIOOHRROHCHIHIORHIOCCHHCOOH;
    }

    @Generated
    public String getCategory() {
        return this.category;
    }

    @Generated
    public boolean RHHCOOCORHROHOHCOCHOIOROHICRCI() {
        return this.ORRCOIIOOHIHHRIHCHCHIHHICCHICI;
    }

    @Generated
    public float getVolume() {
        return this.volume;
    }

    @Generated
    public float getPitch() {
        return this.pitch;
    }

    @Generated
    public float CHIICRORICRHROCOHCOHCCCIOIOOOH() {
        return this.OICOOOCCHCCOICCHOIIIRCIORRIHII;
    }

    @Generated
    public float ICIICRCCHRRIOROOHIIOHHHORIHORC() {
        return this.IIRHRRCCHORRCHOIHCCRHOOOCCCRCH;
    }

    @Generated
    public float OCHHCOHRCCORRIOIHHCOIRCIIOOOCR() {
        return this.ICCOCRHCOIRCRHHOIHOOHRHCHICIHR;
    }
}

