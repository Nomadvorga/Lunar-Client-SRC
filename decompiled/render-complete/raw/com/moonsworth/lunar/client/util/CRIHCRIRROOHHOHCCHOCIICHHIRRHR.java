/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Objects;
import lombok.Generated;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
extends InputStream {
    private final InputStream IHRHIOCIHHHCCICRRIRHORCCRCHHHC;
    private ByteArrayOutputStream OROICOIHIORHICIOIRCHHCIHOROIRH = new ByteArrayOutputStream();
    private byte[] RORCHHOOOOHOCOCRHHHCRCIOROHCOR = null;
    private int position = 0;
    private int mark = 0;

    public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(InputStream inputStream) {
        super();
        this.IHRHIOCIHHHCCICRRIRHORCCRCHHHC = inputStream;
    }

    @Override
    public synchronized int read() {
        byte[] byArray = new byte[1];
        int n = this.read(byArray, 0, 1);
        if (n == -1) {
            return -1;
        }
        return byArray[0] & 0xFF;
    }

    @Override
    public synchronized int read(byte[] byArray, int n, int n2) {
        byte[] byArray2;
        Objects.checkFromIndexSize(n, n2, byArray.length);
        if (n2 == 0) {
            return 0;
        }
        int n3 = this.position + n2;
        if (this.OROICOIHIORHICIOIRCHHCIHOROIRH != null && n3 > this.OROICOIHIORHICIOIRCHHCIHOROIRH.size()) {
            int n4;
            int n5 = n3 - this.OROICOIHIORHICIOIRCHHCIHOROIRH.size();
            byte[] byArray3 = new byte[Math.max(8192, n5)];
            while (this.OROICOIHIORHICIOIRCHHCIHOROIRH.size() < n3 && (n4 = this.IHRHIOCIHHHCCICRRIRHORCCRCHHHC.read(byArray3)) != -1) {
                this.OROICOIHIORHICIOIRCHHCIHOROIRH.write(byArray3, 0, n4);
            }
            if (this.OROICOIHIORHICIOIRCHHCIHOROIRH.size() < n3) {
                this.RORCHHOOOOHOCOCRHHHCRCIOROHCOR = this.OROICOIHIORHICIOIRCHHCIHOROIRH.toByteArray();
                this.IHRHIOCIHHHCCICRRIRHORCCRCHHHC.close();
                this.OROICOIHIORHICIOIRCHHCIHOROIRH = null;
            }
        }
        byte[] byArray4 = byArray2 = this.OROICOIHIORHICIOIRCHHCIHOROIRH == null ? this.RORCHHOOOOHOCOCRHHHCRCIOROHCOR : this.OROICOIHIORHICIOIRCHHCIHOROIRH.toByteArray();
        if (this.position >= byArray2.length) {
            return -1;
        }
        int n6 = Math.min(n2, byArray2.length - this.position);
        System.arraycopy(byArray2, this.position, byArray, n, n6);
        this.position += n6;
        return n6;
    }

    @Override
    public int available() {
        if (this.RORCHHOOOOHOCOCRHHHCRCIOROHCOR != null) {
            return this.RORCHHOOOOHOCOCRHHHCRCIOROHCOR.length - this.position;
        }
        return this.IHRHIOCIHHHCCICRRIRHORCCRCHHHC.available() + (this.OROICOIHIORHICIOIRCHHCIHOROIRH.size() - this.position);
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public synchronized void mark(int n) {
        this.mark = this.position;
    }

    @Override
    public synchronized void reset() {
        this.position = this.mark;
        this.mark = 0;
    }

    @Override
    public void close() {
        this.IHRHIOCIHHHCCICRRIRHORCCRCHHHC.close();
        super.close();
    }

    @Generated
    public int getPosition() {
        return this.position;
    }
}

