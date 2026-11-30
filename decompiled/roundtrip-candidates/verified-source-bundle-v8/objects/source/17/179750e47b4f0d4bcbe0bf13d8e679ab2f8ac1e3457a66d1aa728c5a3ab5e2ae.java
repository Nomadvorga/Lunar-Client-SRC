/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;

public class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super();
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(int n) {
        return n == 1;
    }

    @Override
    public boolean RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(int n) {
        return true;
    }

    @RRHICHRIRRRCORIIIOICHIOIROCCRO
    public static double call(double d) {
        if ((d = (d % 360.0 + 360.0) % 360.0) > 180.0) {
            d -= 360.0;
        }
        return d;
    }
}

