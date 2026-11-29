/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

public enum HHIICHROIRHHCIRCIIOCOOHICCRIOC implements CRIHCRIRROOHHOHCCHOCIICHHIRRHR
{
    DUPLICATE_PROPERTIES(false),
    SCALARS_AS_OBJECTS(false),
    UNTYPED_SCALARS(false),
    EXACT_FLOATS(false);

    private final boolean _defaultState;
    private final int _mask;

    private HHIICHROIRHHCIRCIIOCOOHICCRIOC(boolean bl) {
        this._defaultState = bl;
        this._mask = 1 << this.ordinal();
    }

    @Override
    public boolean enabledByDefault() {
        return this._defaultState;
    }

    @Override
    public boolean enabledIn(int n) {
        return (n & this._mask) != 0;
    }

    @Override
    public int getMask() {
        return this._mask;
    }

    static {
    }
}

