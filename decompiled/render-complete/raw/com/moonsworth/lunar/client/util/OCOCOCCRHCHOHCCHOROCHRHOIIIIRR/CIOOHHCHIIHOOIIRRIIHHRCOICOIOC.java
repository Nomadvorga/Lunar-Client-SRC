/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHHRIICIROIIRHCRCRROHORRCHOHC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    public float[] IICCOCCIHCOCCHHCIHRICROHHOOIHR = new float[16];
    public int size = 0;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public void ROOHICICCOOOCHOHCCRCCIRHCHOHCI(int n) {
        int n2 = this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length - this.size;
        if (n2 >= n) {
            return;
        }
        float[] fArray = new float[Math.max(this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length * 2, this.size + n)];
        System.arraycopy(this.IICCOCCIHCOCCHHCIHRICROHHOOIHR, 0, fArray, 0, this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length);
        this.IICCOCCIHCOCCHHCIHRICROHHOOIHR = fArray;
    }

    static {
    }
}

