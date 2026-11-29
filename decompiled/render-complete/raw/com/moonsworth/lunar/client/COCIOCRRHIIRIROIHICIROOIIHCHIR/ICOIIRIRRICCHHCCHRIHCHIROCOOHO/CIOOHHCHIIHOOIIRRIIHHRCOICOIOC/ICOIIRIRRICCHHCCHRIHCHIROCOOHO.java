/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(long l) {
        super(l);
    }

    @Override
    protected float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
        float f = super.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
        return (double)f < 0.5 ? 2.0f * f * f : -1.0f + (4.0f - 2.0f * f) * f;
    }

    @Override
    protected long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float f) {
        return (long)((float)this.durationMs * f);
    }
}

