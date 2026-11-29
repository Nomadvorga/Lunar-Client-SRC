/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRHIROCICOCCHRIIOHHIIIOIHIRRHC;

import java.io.ByteArrayInputStream;
import java.util.function.LongConsumer;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends ByteArrayInputStream {
    private long count;
    private LongConsumer OCIRROCRHOHCOORIOCOCOIHRIRRRRI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray) {
        super(byArray);
    }

    @Override
    public synchronized int read() {
        int n = super.read();
        if (n != -1) {
            ++this.count;
            if (this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI != null) {
                this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI.accept(this.count);
            }
        }
        return n;
    }

    @Override
    public int read(@NotNull byte[] byArray) {
        int n = super.read(byArray);
        if (n != -1) {
            this.count += (long)n;
            if (this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI != null) {
                this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI.accept(this.count);
            }
        }
        return n;
    }

    @Override
    public synchronized int read(byte[] byArray, int n, int n2) {
        int n3 = super.read(byArray, n, n2);
        if (n3 != -1) {
            this.count += (long)n3;
            if (this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI != null) {
                this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI.accept(this.count);
            }
        }
        return n3;
    }

    @Generated
    public long getCount() {
        return this.count;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(LongConsumer longConsumer) {
        this.OCIRROCRHOHCOORIOCOCOIHRIRRRRI = longConsumer;
    }
}

