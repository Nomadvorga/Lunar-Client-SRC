/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.floats.FloatList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import it.unimi.dsi.fastutil.floats.FloatList;
import lombok.Generated;

public final class OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public static float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FloatList floatList) {
        float f = -1.0f;
        float f2 = 0.0f;
        int n = 0;
        for (Float f3 : floatList) {
            if (n >= 8) break;
            if (f != -1.0f) {
                f2 += f3.floatValue() - f;
                ++n;
            }
            f = f3.floatValue();
        }
        return f2 / (float)n;
    }

    @Generated
    private OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

