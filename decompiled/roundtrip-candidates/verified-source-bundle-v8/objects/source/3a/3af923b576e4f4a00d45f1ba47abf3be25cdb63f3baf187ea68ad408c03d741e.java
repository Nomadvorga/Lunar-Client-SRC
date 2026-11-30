/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.concurrent.ThreadLocalRandom;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(int n) {
        return n == 2;
    }

    @Override
    public boolean RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(int n) {
        return true;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call(double d, double d2, double d3) {
        double d4 = 0.0;
        if (d > 0.0) {
            int n = 0;
            while ((double)n < d) {
                d4 += (double)Math.round(ThreadLocalRandom.current().nextDouble() * (d3 - d2) + d2);
                ++n;
            }
        }
        return d4;
    }
}

