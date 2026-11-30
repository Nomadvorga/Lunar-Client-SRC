/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.eliotlash.molang.utils.Interpolations;
import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;

public class RHRIIIOICIOOICOHOIHHIIRORHORIR
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(int n) {
        return n == 3;
    }

    @Override
    public boolean RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(int n) {
        return true;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call(double d, double d2, double d3) {
        return Interpolations.lerpYaw(d, d2, d3);
    }
}

