/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.util.Objects;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements SeekableByteChannel {
    private final FileChannel IIRCIROHOOHIRHHHIRCCIIOOOIROHC;
    private final long HRIICCRCHROHOCIIIRCIRRIICHOOHC;
    private final long size;
    private long position;
    private boolean open = true;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FileChannel fileChannel, long l, long l2) {
        super();
        this.IIRCIROHOOHIRHHHIRCCIIOOOIROHC = Objects.requireNonNull(fileChannel);
        this.HRIICCRCHROHOCIIIRCIRRIICHOOHC = l;
        this.size = l2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int read(ByteBuffer byteBuffer) {
        this.ensureOpen();
        if (this.position >= this.size) {
            return -1;
        }
        long l = this.size - this.position;
        int n = byteBuffer.limit();
        if ((long)byteBuffer.remaining() > l) {
            byteBuffer.limit(byteBuffer.position() + (int)l);
        }
        try {
            int n2 = this.IIRCIROHOOHIRHHHIRCCIIOOOIROHC.read(byteBuffer, this.HRIICCRCHROHOCIIIRCIRRIICHOOHC + this.position);
            if (n2 > 0) {
                this.position += (long)n2;
            }
            int n3 = n2;
            return n3;
        }
        finally {
            byteBuffer.limit(n);
        }
    }

    @Override
    public int write(ByteBuffer byteBuffer) {
        throw new NonWritableChannelException();
    }

    @Override
    public long position() {
        this.ensureOpen();
        return this.position;
    }

    @Override
    public SeekableByteChannel position(long l) {
        this.ensureOpen();
        if (l < 0L || l > this.size) {
            throw new IllegalArgumentException("Position out of bounds: " + l);
        }
        this.position = l;
        return this;
    }

    @Override
    public long size() {
        this.ensureOpen();
        return this.size;
    }

    @Override
    public SeekableByteChannel truncate(long l) {
        throw new NonWritableChannelException();
    }

    @Override
    public boolean isOpen() {
        return this.open && this.IIRCIROHOOHIRHHHIRCCIIOOOIROHC.isOpen();
    }

    @Override
    public void close() {
        this.open = false;
        this.IIRCIROHOOHIRHHHIRCCIIOOOIROHC.close();
    }

    private void ensureOpen() {
        if (!this.isOpen()) {
            throw new ClosedChannelException();
        }
    }
}

