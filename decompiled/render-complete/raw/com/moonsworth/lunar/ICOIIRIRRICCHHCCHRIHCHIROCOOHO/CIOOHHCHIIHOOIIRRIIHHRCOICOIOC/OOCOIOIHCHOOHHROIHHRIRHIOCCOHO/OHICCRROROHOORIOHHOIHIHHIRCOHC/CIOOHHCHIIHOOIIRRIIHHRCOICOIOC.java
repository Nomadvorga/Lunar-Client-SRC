/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import java.util.concurrent.atomic.AtomicReferenceArray;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public static final int CCOCHOCOCCHCROCCRORHOICCCRHROI = 0;
    public static final int IHHCHCOIIHCHHICCRIHRHHRICRCRCI = 1;
    public static final int OIICOHHROICIOICCCRIOCRHOIRCRIR = 2;
    public static final int IHHIHHHRIROIOIHHORRRICIHRCCIRI = 3;
    public static final int HCHOCCOIROOIRRIHHRHHRIIIIHHHHI = 0;
    public static final int HOCRIROIOCOCIIRHHHRROHIOCIRCIO = 1;
    public static final int RCCHCCOOICHIROOIIHRIRCIIIRCRRR = 2;
    public static final int RIROHOOOCCRIICIRHRRHIOCCHIIICO = 3;
    private static final int[] OIICCRCHOCORHRHCCRIOHOHORIHCIR = new int[]{8000, 8000, 2000, 2000};
    private static final int[] HCOCOCIIORHHIRHOOCRICIHOICOOHI = new int[]{4000, 4000, 200, 200};
    protected final AtomicReferenceArray<byte[]> OHORHCHRIHIHROOCRCHRIOIHHRCOIH;
    protected final AtomicReferenceArray<char[]> CCRIHIICOIRICOCOHOHOIIIICCRHHI;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        this(4, 4);
    }

    protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2) {
        super();
        this.OHORHCHRIHIHROOCRCHRIOIHHRCOIH = new AtomicReferenceArray(n);
        this.CCRIHIICOIRICOCOHOHOIIIICCRHHI = new AtomicReferenceArray(n2);
    }

    public final byte[] HCCORHOOICRRHCROCRIHIHROORCCII(int n) {
        return this.IRRCIRCHROCROOCORIOHOOHHCIIHRI(n, 0);
    }

    public byte[] IRRCIRCHROCROOCORIOHOOHHCIIHRI(int n, int n2) {
        byte[] byArray;
        int n3 = this.IRCRRRCHRIRCHIICHHCRHORIHROOHC(n);
        if (n2 < n3) {
            n2 = n3;
        }
        if ((byArray = (byte[])this.OHORHCHRIHIHROOCRCHRIOIHHRCOIH.getAndSet(n, null)) == null || byArray.length < n2) {
            byArray = this.HHIIHICCHHROHIOCOOCRCROCRHORHI(n2);
        }
        return byArray;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, byte[] byArray) {
        this.OHORHCHRIHIHROOCRCHRIOIHHRCOIH.set(n, byArray);
    }

    public final char[] CRRRCCOHRIOIRHOIOCCRHROHCHHCRI(int n) {
        return this.RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(n, 0);
    }

    public char[] RHOIHCCCHHIIOOHIHRRHIHIIHCRHOC(int n, int n2) {
        char[] cArray;
        int n3 = this.CIRHOICHIICOHICHCCIOOCOCCRHCCO(n);
        if (n2 < n3) {
            n2 = n3;
        }
        if ((cArray = (char[])this.CCRIHIICOIRICOCOHOHOIIIICCRHHI.getAndSet(n, null)) == null || cArray.length < n2) {
            cArray = this.HROHIIRIOICIHOORIIIHRHRRCRRCHR(n2);
        }
        return cArray;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, char[] cArray) {
        this.CCRIHIICOIRICOCOHOHOIIIICCRHHI.set(n, cArray);
    }

    protected int IRCRRRCHRIRCHIICHHCRHORIHROOHC(int n) {
        return OIICCRCHOCORHRHCCRIOHOHORIHCIR[n];
    }

    protected int CIRHOICHIICOHICHCCIOOCOCCRHCCO(int n) {
        return HCOCOCIIORHHIRHOOCRICIHOICOOHI[n];
    }

    protected byte[] HHIIHICCHHROHIOCOOCRCROCRHORHI(int n) {
        return new byte[n];
    }

    protected char[] HROHIIRIOICIHOORIIIHRHRRCRRCHR(int n) {
        return new char[n];
    }

    static {
    }
}

