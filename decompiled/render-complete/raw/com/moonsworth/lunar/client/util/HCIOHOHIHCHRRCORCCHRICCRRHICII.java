/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.collect.Lists;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public final class HCIOHOHIHCHRRCORCCHRICCRRHICII {
    private static final List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HCOHOHCIOCCCIHOHCCROROICOOHCOH = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
        ArrayList arrayList = Lists.newArrayList((Object[])oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray);
        arrayList.removeAll(HCOHOHCIOCCCIHOHCCROROICOOHCOH);
        arrayList.addAll(HCOHOHCIOCCCIHOHCCROROICOOHCOH);
        return arrayList.toArray(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[0]);
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        HCOHOHCIOCCCIHOHCCROROICOOHCOH.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    @Generated
    private HCIOHOHIHCHRRCORCCHRICCRRHICII() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

