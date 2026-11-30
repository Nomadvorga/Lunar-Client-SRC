/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

public class HHICRHICCCHHHHCHIRORCOHIOIOOOH {
    private final byte[] HHOIOHIOHIOIRCICOOCHHHIORROHIR;
    private final Object COHRCIICHHIOIRHIOROOCIOIOROHOC = new Object();
    private int IIHHCRCOHHOCHOCOICCOIIIROCCRHI;
    private int HCIHIIOCHOHRCRHIHCCRIRIICOHRHI;
    private int COOCIRROIHICHRIRHICRHIROCOIOOO;

    public HHICRHICCCHHHHCHIRORCOHIOIOOOH(int n) {
        super();
        this.HHOIOHIOHIOIRCICOOCHHHIORROHIR = new byte[n];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int CIROOCIROIIOCIOCCROIOOHHHIHHOR() {
        Object object = this.COHRCIICHHIOIRHIOROOCIOIOROHOC;
        synchronized (object) {
            return this.COOCIRROIHICHRIRHICRHIROCOIOOO;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void write(byte[] byArray, int n, int n2) {
        Object object = this.COHRCIICHHIOIRHIOROOCIOIOROHOC;
        synchronized (object) {
            if (n2 > this.HHOIOHIOHIOIRCICOOCHHHIORROHIR.length - this.COOCIRROIHICHRIRHICRHIROCOIOOO) {
                System.err.println("RingBuffer overflow! Dropping " + n2 + " bytes.");
                return;
            }
            for (int i = 0; i < n2; ++i) {
                this.HHOIOHIOHIOIRCICOOCHHHIORROHIR[this.IIHHCRCOHHOCHOCOICCOIIIROCCRHI] = byArray[n + i];
                this.IIHHCRCOHHOCHOCOICCOIIIROCCRHI = (this.IIHHCRCOHHOCHOCOICCOIIIROCCRHI + 1) % this.HHOIOHIOHIOIRCICOOCHHHIORROHIR.length;
            }
            this.COOCIRROIHICHRIRHICRHIROCOIOOO += n2;
            this.COHRCIICHHIOIRHIOROOCIOIOROHOC.notifyAll();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byte[] byArray, boolean bl) {
        int n = byArray.length;
        Object object = this.COHRCIICHHIOIRHIOROOCIOIOROHOC;
        synchronized (object) {
            while (this.COOCIRROIHICHRIRHICRHIROCOIOOO < n) {
                if (!bl) {
                    return false;
                }
                this.COHRCIICHHIOIRHIOROOCIOIOROHOC.wait();
            }
            for (int i = 0; i < n; ++i) {
                byArray[i] = this.HHOIOHIOHIOIRCICOOCHHHIORROHIR[this.HCIHIIOCHOHRCRHIHCCRIRIICOHRHI];
                this.HCIHIIOCHOHRCRHIHCCRIRIICOHRHI = (this.HCIHIIOCHOHRCRHIHCCRIRIICOHRHI + 1) % this.HHOIOHIOHIOIRCICOOCHHHIORROHIR.length;
            }
            this.COOCIRROIHICHRIRHICRHIROCOIOOO -= n;
            return true;
        }
    }
}

