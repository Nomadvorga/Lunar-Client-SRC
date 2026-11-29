/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.OutputStream;
import java.nio.ByteBuffer;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends OutputStream {
    protected final ByteBuffer OCOOOIHHRORRIOOIOHCCOIOIOICCRR;

    public OOOIOHCCCRHHIIRHHIORRIOIRORICO(ByteBuffer byteBuffer) {
        super();
        this.OCOOOIHHRORRIOOIOHCCOIOIOICCRR = byteBuffer;
    }

    @Override
    public void write(int n) {
        this.OCOOOIHHRORRIOOIOHCCOIOIOICCRR.put((byte)n);
    }

    @Override
    public void write(byte[] byArray, int n, int n2) {
        this.OCOOOIHHRORRIOOIOHCCOIOIOICCRR.put(byArray, n, n2);
    }
}

