/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import lombok.Generated;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    public static final String CCRHHOROCIORHHHHCCOIIIIIIRICHR = "lunar-jit";

    public static boolean RCIHRICOHHRRCHICIICHOHCCIROROH(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        return hHHIHHHCCHIORIOORIHOICHOORCOOR != null && hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getDomain().equals("lunar-jit");
    }

    public static HHHIHHHCCHIORIOORIHOICHOORCOOR RHOIROOICIIRHHIHICCHOCCHIOHROO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR != null && !CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RCIHRICOHHRRCHICIICHOHCCIROROH(hHHIHHHCCHIORIOORIHOICHOORCOOR) && !hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath().contains("dev_cosmetics")) {
            return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar-jit", hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath());
        }
        return hHHIHHHCCHIORIOORIHOICHOORCOOR;
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, boolean bl) {
        Object object = hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath();
        if (bl) {
            object = (String)object + ".mcmeta";
        }
        return object;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

