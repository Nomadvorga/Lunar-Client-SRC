/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final static long IIIRRRHRRIRHIRCROOIOCOHCRRHOHO = 0xFFFFFFFFL;
    private final int OCHRRCIICHHOIRHHCRCOIHIOOIICIH;
    private final int[] RRHIORIOICIHIHCOHHROOOCCOORIOC;
    private int firstNonZeroInt;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(long l) {
        super();
        if (l <= 0L || l >= Integer.MAX_VALUE) {
            throw new IllegalArgumentException("numBits=" + l);
        }
        int n = (int)(l + 63L >>> 6) + 1;
        this.OCHRRCIICHHOIRHHCRCOIHIOOIICIH = n << 1;
        this.RRHIORIOICIHIHCOHHROOOCCOORIOC = new int[this.OCHRRCIICHHOIRHHCRCOIHIOOIICIH];
        this.firstNonZeroInt = this.OCHRRCIICHHOIRHHCRCOIHIOOIICIH;
    }

    public void add(int n) {
        if (n == 0) {
            return;
        }
        long l = (long)n & 0xFFFFFFFFL;
        int n2 = this.OCHRRCIICHHOIRHHCRCOIHIOOIICIH - 1;
        while (l != 0L) {
            long l2 = ((long)this.x(n2) & 0xFFFFFFFFL) + l;
            this.x(n2, (int)l2);
            l = l2 >>> 32;
            --n2;
        }
        this.firstNonZeroInt = Math.min(this.firstNonZeroInt, n2 + 1);
    }

    public void fma(int n, int n2) {
        int n3;
        long l = (long)n & 0xFFFFFFFFL;
        long l2 = n2;
        for (n3 = this.OCHRRCIICHHOIRHHCRCOIHIOOIICIH - 1; n3 >= this.firstNonZeroInt; --n3) {
            long l3 = l * ((long)this.x(n3) & 0xFFFFFFFFL) + l2;
            this.x(n3, (int)l3);
            l2 = l3 >>> 32;
        }
        if (l2 != 0L) {
            this.x(n3, (int)l2);
            this.firstNonZeroInt = n3;
        }
    }

    public BigInteger toBigInteger() {
        byte[] byArray = new byte[this.RRHIORIOICIHIHCOHHROOOCCOORIOC.length << 2];
        IntBuffer intBuffer = ByteBuffer.wrap(byArray).asIntBuffer();
        for (int i = 0; i < this.RRHIORIOICIHIHCOHHROOOCCOORIOC.length; ++i) {
            intBuffer.put(i, this.RRHIORIOICIHIHCOHHROOOCCOORIOC[i]);
        }
        return new BigInteger(byArray);
    }

    private void x(int n, int n2) {
        this.RRHIORIOICIHIHCOHHROOOCCOORIOC[n] = n2;
    }

    private int x(int n) {
        return this.RRHIORIOICIHIHCOHHROOOCCOORIOC[n];
    }
}

