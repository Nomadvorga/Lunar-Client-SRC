/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import lombok.Generated;

public enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
{
    GENERAL("general", "general-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.GENERAL),
    PERFORMANCE("performance", "performance-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.PERFORMANCE),
    CONTROLS("controls", "controls-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.CONTROLS);

    private final String category;
    private final HHHIHHHCCHIORIOORIHOICHOORCOOR resource;
    private final HRCICCIHHCRCROOIHHCIIHRHOIHOOI scope;

    private ICOIIRIRRICCHHCCHRIHCHIROCOOHO(@com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO=com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String string2, String string3, HRCICCIHHCRCROOIHHCIIHRHOIHOOI hRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
        this.category = string2;
        this.resource = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "ui/setting/" + string3 + ".png");
        this.scope = hRCICCIHHCRCROOIHHCIIHRHOIHOOI;
    }

    public String toString() {
        return this.category;
    }

    @Override
    public String getLanguagePath() {
        return "gui.settings";
    }

    @Generated
    public HHHIHHHCCHIORIOORIHOICHOORCOOR getResource() {
        return this.resource;
    }

    @Generated
    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI getScope() {
        return this.scope;
    }

    static {
    }
}

