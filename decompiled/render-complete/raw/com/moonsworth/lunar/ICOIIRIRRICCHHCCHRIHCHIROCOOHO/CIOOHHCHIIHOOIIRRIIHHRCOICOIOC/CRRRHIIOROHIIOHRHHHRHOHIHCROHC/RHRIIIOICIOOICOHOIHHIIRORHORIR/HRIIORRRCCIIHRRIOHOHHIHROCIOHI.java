/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.InputStream;
import java.nio.ByteBuffer;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends InputStream {
    protected final ByteBuffer OHCCOORRROHCICHCIHCOHCCOOOHHOR;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(ByteBuffer byteBuffer) {
        super();
        this.OHCCOORRROHCICHCIHCOHCCOOOHHOR = byteBuffer;
    }

    @Override
    public int available() {
        return this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.remaining();
    }

    @Override
    public int read() {
        return this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.hasRemaining() ? this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.get() & 0xFF : -1;
    }

    @Override
    public int read(byte[] byArray, int n, int n2) {
        if (!this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.hasRemaining()) {
            return -1;
        }
        n2 = Math.min(n2, this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.remaining());
        this.OHCCOORRROHCICHCIHCOHCCOOOHHOR.get(byArray, n, n2);
        return n2;
    }
}

