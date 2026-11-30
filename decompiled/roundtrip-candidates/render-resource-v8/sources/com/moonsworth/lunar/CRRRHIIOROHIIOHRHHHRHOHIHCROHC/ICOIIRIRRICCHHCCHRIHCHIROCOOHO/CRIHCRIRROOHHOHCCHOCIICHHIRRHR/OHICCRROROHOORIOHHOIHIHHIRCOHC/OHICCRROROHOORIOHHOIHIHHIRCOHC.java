/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    private final byte COCHOCROIRHRRCOIHCHOHOHOOORCCH = (byte)-1;
    private final ByteBuffer CCIICRHOIHHRCHOHCIIIOHCROCCOHC;
    private final int IRORIHCOOIIIHOOIRHIORCHRRIRIIO;
    private final int HHOORCIHRHIORIRIOCIRRCCRCOCROH;

    public OHICCRROROHOORIOHHOIHIHHIRCOHC(ByteBuffer byteBuffer, int n, int n2) {
        super();
        this.CCIICRHOIHHRCHOHCIIIOHCROCCOHC = byteBuffer;
        this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO = n;
        this.HHOORCIHRHIORIRIOCIRRCCRCOCROH = n2;
    }

    public static ByteBuffer COCIOCRRHIIRIROIHICIROOIIHCHIR(int n, int n2) {
        return ByteBuffer.allocateDirect(n * n2 * 4).order(ByteOrder.nativeOrder());
    }

    private byte HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(int n, int n2) {
        if (n < 0 || n2 < 0 || n >= this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO || n2 >= this.HHOORCIHRHIORIRIOCIRRCCRCOCROH) {
            throw new IllegalArgumentException("Image coordinates (" + n + ", " + n2 + ") out of bounds for image of dimensions " + this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO + "x" + this.HHOORCIHRHIORIRIOCIRRCCRCOCROH);
        }
        int n3 = (n + n2 * this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO) * 4 + 3;
        return this.CCIICRHOIHHRCHOHCIIIOHCROCCOHC.get(n3);
    }

    @Override
    public int bridge$getWidth() {
        return this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO;
    }

    @Override
    public int bridge$getHeight() {
        return this.HHOORCIHRHIORIRIOCIRRCCRCOCROH;
    }

    @Override
    public boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(int n, int n2) {
        return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(n, n2) != 0;
    }

    @Override
    public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int n, int n2) {
        return this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(n, n2) == -1;
    }

    @Override
    public void close() {
    }
}

