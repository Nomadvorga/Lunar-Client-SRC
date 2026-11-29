/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public enum HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    UTF8("UTF-8", false, 8),
    UTF16_BE("UTF-16BE", true, 16),
    UTF16_LE("UTF-16LE", false, 16),
    UTF32_BE("UTF-32BE", true, 32),
    UTF32_LE("UTF-32LE", false, 32);

    private final String _javaName;
    private final boolean _bigEndian;
    private final int _bits;

    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string2, boolean bl, int n2) {
        this._javaName = string2;
        this._bigEndian = bl;
        this._bits = n2;
    }

    public String getJavaName() {
        return this._javaName;
    }

    public boolean isBigEndian() {
        return this._bigEndian;
    }

    public int bits() {
        return this._bits;
    }

    static {
    }
}

