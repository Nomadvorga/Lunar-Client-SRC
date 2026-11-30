/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    private final float exponent;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long l) {
        this(l, 2.0f);
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long l, float f) {
        super(l);
        this.exponent = f;
    }

    @Override
    public float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
        float f = super.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
        return (float)Math.pow(f, this.exponent);
    }
}

