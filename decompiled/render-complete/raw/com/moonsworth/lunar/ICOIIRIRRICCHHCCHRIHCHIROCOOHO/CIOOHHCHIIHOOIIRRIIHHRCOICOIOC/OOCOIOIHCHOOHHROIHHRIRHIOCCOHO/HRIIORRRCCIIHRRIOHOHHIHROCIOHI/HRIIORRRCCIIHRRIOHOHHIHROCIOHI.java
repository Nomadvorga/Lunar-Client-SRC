/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import java.io.DataOutput;
import java.io.OutputStream;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends OutputStream {
    protected final DataOutput HHOOOIHCHOORIIIORIIICICCIIOCOO;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(DataOutput dataOutput) {
        super();
        this.HHOOOIHCHOORIIIORIIICICCIIOCOO = dataOutput;
    }

    @Override
    public void write(int n) {
        this.HHOOOIHCHOORIIIORIIICICCIIOCOO.write(n);
    }

    @Override
    public void write(byte[] byArray) {
        this.HHOOOIHCHOORIIIORIIICICCIIOCOO.write(byArray, 0, byArray.length);
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        this.HHOOOIHCHOORIIIORIIICICCIIOCOO.write(byArray, n, n2);
    }
}

