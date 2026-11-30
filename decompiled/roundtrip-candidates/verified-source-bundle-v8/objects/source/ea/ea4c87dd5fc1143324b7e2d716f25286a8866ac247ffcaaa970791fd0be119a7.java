/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends InputStream {
    private final SeekableByteChannel IICCOHCIICROHIROOIHCRHCRCHOCHR;
    private final ByteBuffer RIHCRRHHRORRORIHCICOHCRRHHIHHI = ByteBuffer.allocate(1);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SeekableByteChannel seekableByteChannel) {
        super();
        this.IICCOHCIICROHIROOIHCRHCRCHOCHR = seekableByteChannel;
    }

    @Override
    public int available() {
        return (int)Math.min(this.IICCOHCIICROHIROOIHCRHCRCHOCHR.size() - this.IICCOHCIICROHIROOIHCRHCRCHOCHR.position(), Integer.MAX_VALUE);
    }

    @Override
    public int read() {
        this.RIHCRRHHRORRORIHCICOHCRRHHIHHI.clear();
        int n = this.IICCOHCIICROHIROOIHCRHCRCHOCHR.read(this.RIHCRRHHRORRORIHCICOHCRRHHIHHI);
        if (n == -1) {
            return -1;
        }
        this.RIHCRRHHRORRORIHCICOHCRRHHIHHI.flip();
        return this.RIHCRRHHRORRORIHCICOHCRRHHIHHI.get() & 0xFF;
    }

    @Override
    public int read(byte[] byArray, int n, int n2) {
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray, n, n2);
        return this.IICCOHCIICROHIROOIHCRHCRCHOCHR.read(byteBuffer);
    }

    @Override
    public void close() {
        this.IICCOHCIICROHIROOIHCRHCRCHOCHR.close();
    }
}

