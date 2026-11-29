/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Random;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public Random random = new Random();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray, String string) {
        super(cRRRHIIOROHIIOHRHHHRHOHIHCROHCArray, string);
    }

    @Override
    public double doubleValue() {
        double d;
        if (this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length >= 3) {
            this.random.setSeed((long)this.RHRHRRIORRIOHCHIRRCRORCCIRHRHO(2).doubleValue());
            d = this.random.nextDouble();
        } else {
            d = Math.random();
        }
        if (this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length >= 2) {
            double d2 = this.RHRHRRIORRIOHCHIRRCRORCCIRHRHO(0).doubleValue();
            double d3 = this.RHRHRRIORRIOHCHIRRCRORCCIRHRHO(1).doubleValue();
            double d4 = Math.min(d2, d3);
            double d5 = Math.max(d2, d3);
            d = d * (d5 - d4) + d4;
        } else if (this.ICOOIRHIOORCOCRICORCCHRRIOHCCI.length >= 1) {
            d *= this.RHRHRRIORRIOHCHIRRCRORCCIRHRHO(0).doubleValue();
        }
        return d;
    }
}

