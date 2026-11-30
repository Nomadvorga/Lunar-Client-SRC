/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.io.IOException;
import java.io.InputStream;

public class RCIROCCCRORRRCOCCOIRIOIROCIICH
extends InputStream {
    private final byte[] CCOOROIOHROHOCRHCOOHCOIIHRHHCO;
    private final int IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
    private final int CRHCCHHIHOOHIHRCCHIOIHIRICCCIR;
    private boolean CIROOHRIHCHIIRHCHRCRHICIOOROCC = false;
    private int RRICHCOICHHOIIROOHIRHRIOOROICC = 0;
    private int HHIRHRHROCHOCHIROORCCRHCRIHRCH = 0;
    private int count = 0;
    private boolean writerClosed = false;
    private boolean OHRIRRRIOHOICORRHIRIHRCOOIICOO = false;

    public RCIROCCCRORRRCOCCOIRIOIROCIICH(int n) {
        this(n, 0);
    }

    public RCIROCCCRORRRCOCCOIRIOIROCIICH(int n, int n2) {
        super();
        if (n <= 0) {
            throw new IllegalArgumentException("RingBufferStream capacity must be positive.");
        }
        if (n2 < 0 || n2 > n) {
            throw new IllegalArgumentException("Low watermark must be between 0 and capacity.");
        }
        this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO = new byte[n];
        this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO = n;
        this.CRHCCHHIHOOHIHRCCHIOIHIRICCCIR = n2;
        if (this.CRHCCHHIHOOHIHRCCHIOIHIRICCCIR == 0) {
            this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
        }
    }

    public synchronized void write(byte by) {
        this.write(new byte[]{by}, 0, 1);
    }

    public synchronized void write(byte[] byArray, int n, int n2) {
        if (this.OHRIRRRIOHOICORRHIRIHRCOOIICOO) {
            throw new IOException("Stream closed by reader; cannot write.");
        }
        if (this.writerClosed) {
            throw new IOException("Writer closed; cannot write.");
        }
        if (byArray == null) {
            throw new NullPointerException("Data buffer cannot be null.");
        }
        if (n < 0 || n2 < 0 || n + n2 > byArray.length) {
            throw new IndexOutOfBoundsException("Invalid offset/length for data buffer.");
        }
        if (n2 == 0) {
            return;
        }
        int n3 = 0;
        while (n3 < n2) {
            while (this.count == this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO && !this.writerClosed && !this.OHRIRRRIOHOICORRHIRIHRCOOIICOO) {
                try {
                    this.wait();
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Write interrupted", interruptedException);
                }
            }
            if (this.OHRIRRRIOHOICORRHIRIHRCOOIICOO) {
                throw new IOException("Stream closed by reader; write aborted.");
            }
            if (this.writerClosed) {
                throw new IOException("Writer closed; write aborted.");
            }
            int n4 = n2 - n3;
            int n5 = this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO - this.count;
            int n6 = Math.min(n4, n5);
            if (n6 == 0) {
                if (!this.writerClosed && !this.OHRIRRRIOHOICORRHIRIHRCOOIICOO) continue;
                throw new IOException("Stream closed and buffer full, cannot complete write.");
            }
            int n7 = Math.min(n6, this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO - this.HHIRHRHROCHOCHIROORCCRHCRIHRCH);
            System.arraycopy(byArray, n + n3, this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO, this.HHIRHRHROCHOCHIROORCCRHCRIHRCH, n7);
            this.HHIRHRHROCHOCHIROORCCRHCRIHRCH = (this.HHIRHRHROCHOCHIROORCCRHCRIHRCH + n7) % this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
            this.count += n7;
            if ((n3 += n7) < n2 && n6 > n7) {
                int n8 = n6 - n7;
                System.arraycopy(byArray, n + n3, this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO, this.HHIRHRHROCHOCHIROORCCRHCRIHRCH, n8);
                this.HHIRHRHROCHOCHIROORCCRHCRIHRCH = (this.HHIRHRHROCHOCHIROORCCRHCRIHRCH + n8) % this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
                this.count += n8;
                n3 += n8;
            }
            if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && this.count >= this.CRHCCHHIHOOHIHRCCHIOIHIRICCCIR) {
                this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
            }
            this.notifyAll();
        }
    }

    public synchronized void HOCOCHCHIOIHOCCIHRRIIOORHCRIHC() {
        if (!this.writerClosed) {
            this.writerClosed = true;
            if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC) {
                this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
            }
            this.notifyAll();
        }
    }

    @Override
    public synchronized int read() {
        while (!(this.count != 0 && this.CIROOHRIHCHIIRHCHRCRHICIOOROCC || this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO || this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && this.count > 0)) {
            if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && this.count > 0 && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
                this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
                break;
            }
            try {
                this.wait();
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                throw new IOException("Read interrupted", interruptedException);
            }
        }
        if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
            this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
        }
        if (this.count == 0 && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
            return -1;
        }
        if (this.count == 0 && !this.CIROOHRIHCHIIRHCHRCRHICIOOROCC) {
            return -1;
        }
        int n = this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO[this.RRICHCOICHHOIIROOHIRHRIOOROICC] & 0xFF;
        this.RRICHCOICHHOIIROOHIRHRIOOROICC = (this.RRICHCOICHHOIIROOHIRHRIOOROICC + 1) % this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
        --this.count;
        this.notifyAll();
        return n;
    }

    @Override
    public synchronized int read(byte[] byArray, int n, int n2) {
        if (byArray == null) {
            throw new NullPointerException();
        }
        if (n < 0 || n2 < 0 || n2 > byArray.length - n) {
            throw new IndexOutOfBoundsException();
        }
        if (n2 == 0) {
            return 0;
        }
        while (!(this.count != 0 && this.CIROOHRIHCHIIRHCHRCRHICIOOROCC || this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO || this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && this.count > 0)) {
            if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && this.count > 0 && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
                this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
                break;
            }
            try {
                this.wait();
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                throw new IOException("Read interrupted", interruptedException);
            }
        }
        if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
            this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
        }
        if (this.count == 0 && (this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
            return -1;
        }
        if (this.count == 0 && !this.CIROOHRIHCHIIRHCHRCRHICIOOROCC) {
            return -1;
        }
        int n3 = Math.min(n2, this.count);
        int n4 = 0;
        int n5 = Math.min(n3, this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO - this.RRICHCOICHHOIIROOHIRHRIOOROICC);
        System.arraycopy(this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO, this.RRICHCOICHHOIIROOHIRHRIOOROICC, byArray, n + n4, n5);
        this.RRICHCOICHHOIIROOHIRHRIOOROICC = (this.RRICHCOICHHOIIROOHIRHRIOOROICC + n5) % this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
        this.count -= n5;
        if ((n4 += n5) < n3) {
            int n6 = n3 - n4;
            System.arraycopy(this.CCOOROIOHROHOCRHCOOHCOIIHRHHCO, this.RRICHCOICHHOIIROOHIRHRIOOROICC, byArray, n + n4, n6);
            this.RRICHCOICHHOIIROOHIRHRIOOROICC = (this.RRICHCOICHHOIIROOHIRHRIOOROICC + n6) % this.IHHOIHCHICOIIIORCIOCOIHIIIHIHO;
            this.count -= n6;
        }
        this.notifyAll();
        return n3;
    }

    @Override
    public synchronized int available() {
        if (!(this.CIROOHRIHCHIIRHCHRCRHICIOOROCC || this.writerClosed || this.OHRIRRRIOHOICORRHIRIHRCOOIICOO)) {
            return 0;
        }
        return this.count;
    }

    @Override
    public synchronized void close() {
        if (!this.OHRIRRRIOHOICORRHIRIHRCOOIICOO) {
            this.OHRIRRRIOHOICORRHIRIHRCOOIICOO = true;
            if (!this.CIROOHRIHCHIIRHCHRCRHICIOOROCC) {
                this.CIROOHRIHCHIIRHCHRCRHICIOOROCC = true;
            }
            this.notifyAll();
        }
    }

    public synchronized boolean CHOORIHCOROIOIHHHCORRIHRHHHIHI() {
        return this.OHRIRRRIOHOICORRHIRIHRCOOIICOO;
    }
}

