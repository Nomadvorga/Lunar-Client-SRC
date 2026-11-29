/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import mchorse.mclib.utils.Interpolations;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR() {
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
        return Interpolations.lerp(d, d2, d3);
    }
}

