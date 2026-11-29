/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class RRHICHRIRRRCORIIIOICHIOIROCCRO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public RRHICHRIRRRCORIIIOICHIOIROCCRO(long l) {
        super(l, 1.0f);
    }

    public RRHICHRIRRRCORIIIOICHIOIROCCRO(long l, float f) {
        super(l, f);
    }

    @Override
    protected float RCCRRHCRCCORHRRORCRCROHOHCOOIO() {
        float f = (float)(this.durationMs - this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI()) / (float)this.durationMs;
        if (this.CCCCOHOOHHCHIOROOHHHHOIIRCIRIH()) {
            return 1.0f - f;
        }
        return f;
    }

    @Override
    protected long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float f) {
        return (long)((float)this.durationMs * f);
    }
}

