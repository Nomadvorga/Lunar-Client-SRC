/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> expressions = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        super(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
    }

    @Override
    public double get() {
        double d = 0.0;
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.expressions) {
            d = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.get();
        }
        return d;
    }

    public String toString() {
        StringJoiner stringJoiner = new StringJoiner("; ");
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.expressions) {
            stringJoiner.add(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.toString());
        }
        return stringJoiner.toString();
    }
}

