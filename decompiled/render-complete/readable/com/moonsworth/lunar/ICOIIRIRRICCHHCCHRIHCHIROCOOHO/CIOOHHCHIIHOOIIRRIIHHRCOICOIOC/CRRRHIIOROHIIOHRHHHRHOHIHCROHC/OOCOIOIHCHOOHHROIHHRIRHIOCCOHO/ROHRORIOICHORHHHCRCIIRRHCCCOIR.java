/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

public enum ROHRORIOICHORHHHCRCIIRRHCCCOIR implements OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
{
    READ_ENUM_KEYS_USING_INDEX(false),
    WRITE_ENUMS_TO_LOWERCASE(false);

    private final static int FEATURE_INDEX = 0;
    private final boolean _enabledByDefault;
    private final int _mask;

    private ROHRORIOICHORHHHCRCIIRRHCCCOIR(boolean bl) {
        this._enabledByDefault = bl;
        this._mask = 1 << this.ordinal();
    }

    @Override
    public boolean enabledByDefault() {
        return this._enabledByDefault;
    }

    @Override
    public boolean enabledIn(int n) {
        return (n & this._mask) != 0;
    }

    @Override
    public int getMask() {
        return this._mask;
    }

    @Override
    public int featureIndex() {
        return 0;
    }

    static {
    }
}

