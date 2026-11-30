/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import java.nio.IntBuffer;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends AutoCloseable {
    public int bridge$getWidth();

    public int bridge$getHeight();

    public boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(int var1, int var2);

    public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int var1, int var2);

    @Override
    public void close();

    public static OOOIOHCCCRHHIIRHHIORRIOIRORICO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(final int n, final int n2, final IntBuffer intBuffer) {
        return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(){

            @Override
            public int bridge$getWidth() {
                return n;
            }

            @Override
            public int bridge$getHeight() {
                return n2;
            }

            @Override
            public boolean OHICCRROROHOORIOHHOIHIHHIRCOHC(int n4, int n22) {
                int n3 = n * n22 + n4;
                return (intBuffer.get(n3) & 0xFF) != 0;
            }

            @Override
            public boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int n4, int n22) {
                int n3 = n * n22 + n4;
                return (intBuffer.get(n3) & 0xFF) == 255;
            }

            @Override
            public void close() {
            }
        };
    }
}

