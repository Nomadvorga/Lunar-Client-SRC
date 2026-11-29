/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import java.io.IOException;
import java.io.Serializable;

public class COOCOOOHIOOOOCHRIRIRORHOHIOCHR
implements Serializable {
    private final static long IHHIRCOOCHIIHIRCHRRCHOHHROHCRR = 1L;
    protected byte[] RRROOOORIRICIORRIOHICICHOIIROH;
    protected CharSequence HOCHIHIOOCRRIHOCRIICCORHOHHRRI;
    protected String CCRIICHRORHIROICOCORHCIICCRHIH;

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(byte[] byArray, String string) {
        super();
        if (byArray == null) {
            throw new IllegalArgumentException();
        }
        this.RRROOOORIRICIORRIOHICICHOIIROH = byArray;
        this.CCRIICHRORHIROICOCORHCIICCRHIH = string == null || string.isEmpty() ? "UTF-8" : string;
    }

    public COOCOOOHIOOOOCHRIRIRORHOHIOCHR(CharSequence charSequence) {
        super();
        if (charSequence == null) {
            throw new IllegalArgumentException();
        }
        this.HOCHIHIOOCRRIHOCRIICCORHOHHRRI = charSequence;
    }

    public Object HCICCIRRIRCHHOHHCRORROIIIRCIOR() {
        if (this.RRROOOORIRICIORRIOHICICHOIIROH != null) {
            return this.RRROOOORIRICIORRIOHICICHOIIROH;
        }
        return this.HOCHIHIOOCRRIHOCRIICCORHOHHRRI;
    }

    public String toString() {
        if (this.RRROOOORIRICIORRIOHICICHOIIROH != null) {
            try {
                return new String(this.RRROOOORIRICIORRIOHICICHOIIROH, this.CCRIICHRORHIROICOCORHCIICCRHIH);
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        }
        return this.HOCHIHIOOCRRIHOCRIICCORHOHHRRI.toString();
    }
}

