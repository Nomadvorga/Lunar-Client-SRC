/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    final static int HCCHHOORHOHCHHRIIIOHORRHOIOOCI = 24;
    private final static int HICHCCOOORIOOOIIIOHOCRICHCCIHO = 8;
    final static int CICIIHRIRHHIIRCHHIHHHHRIRHHHCO = -149;
    final static int HCCRHHOICOIIRCORICOHHHCOIIHCOI = 104;
    final static int HIROHHHHIRIHICRCHCICRRICOROIRO = -44;
    final static int CRCOHIOOIICIRIHCROIIOIOOIRCRRH = 39;
    final static int IRHIRHHCRCHRCRCCHIORHCORIRHOCC = 8;
    final static int ROIRRCCRCHCROOIOOOHIRHHHRHOHII = -45;
    final static int IOICRCOIICCRORICHCHOIOOOOHHROC = 31;
    final static int CCOOOIHHHOHOHCHOCHRICHROCOIIOH = 9;
    private final static int COROCHHROHCRCCCROCRCHCCHHHHICO = 0x800000;
    private final static int CRIHHCRRCRCCCHHIOIHHROHIOOCHOR = 255;
    private final static int RIHRHOCRHHICIRCIRHOCCOHHORCRHR = 0x7FFFFF;
    private final static long RRHHOCRHCCORRCHIHHICOIIHRCRHOC = 0xFFFFFFFFL;
    private final static int CROCOOHIIIHRRCIOICHIHRCHCIRRRI = 0xFFFFFFF;
    private final static int RHHRROROCIOORICHHORIORHICHICOI = 0;
    private final static int RCHRHHROOCHCRHIIOHHIRRRHRHCHOC = 1;
    private final static int ROIHHRHCOHIOIOHIHHRIRHOIRHCROH = 2;
    private final static int CIIHRIRHHHIOOHOCCIHRIROOOCOIOC = 3;
    private final static int HRRHIHRIICOHHOHRIIRHCORIRCIIIO = 4;
    private final static int IHHICHCIIRHHICOCOCRHRRHCHOOOHC = 5;
    final public int IICOCRRROHCHCHIIICHICHIHCHOICO = 15;
    private final byte[] OHHOOIHRRHORCRCCCIRIIRHORIROHR = new byte[15];
    private int index;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static String RHCHOIOHIOCRCIHIHHORRHRCHCCHIO(float f) {
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO().RRRRHORCHIICOCRIOCHIIOCIIRHIOH(f);
    }

    private String RRRRHORCHIICOCRIOCHIIOCIIRHIOH(float f) {
        switch (this.OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH(f)) {
            case 0: {
                return this.HRIICOOHROCCHOOIHCIIRCRRCRCCIO();
            }
            case 1: {
                return "0.0";
            }
            case 2: {
                return "-0.0";
            }
            case 3: {
                return "Infinity";
            }
            case 4: {
                return "-Infinity";
            }
        }
        return "NaN";
    }

    private int OCHHHRRRHHRIRCRCOCIIHCRRIRIRRH(float f) {
        int n = Float.floatToRawIntBits(f);
        int n2 = n & 0x7FFFFF;
        int n3 = n >>> 23 & 0xFF;
        if (n3 < 255) {
            this.index = -1;
            if (n < 0) {
                this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(45);
            }
            if (n3 != 0) {
                int n4;
                int n5 = 150 - n3;
                int n6 = 0x800000 | n2;
                if (0 < n5 & n5 < 24 && (n4 = n6 >> n5) << n5 == n6) {
                    return this.CIHCOHCHICIIRHIHRCCIRORRIOOHHO(n4, 0);
                }
                return this.HHOROIOROHOCRHCRCCCHORRCIORIRI(-n5, n6, 0);
            }
            if (n2 != 0) {
                return n2 < 8 ? this.HHOROIOROHOCRHCRCCCHORRCIORIRI(-149, 10 * n2, -1) : this.HHOROIOROHOCRHCRCCCHORRCIORIRI(-149, n2, 0);
            }
            return n == 0 ? 1 : 2;
        }
        if (n2 != 0) {
            return 5;
        }
        return n > 0 ? 3 : 4;
    }

    private int HHOROIOROHOCRHCRCCCHORRCIORIRI(int n, int n2, int n3) {
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        long l;
        int n9 = n2 & 1;
        long l2 = n2 << 2;
        long l3 = l2 + 2L;
        if (n2 != 0x800000 | n == -149) {
            l = l2 - 2L;
            n8 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIRIHRHORHHCOHIOROCRCHRRIRRCH(n);
        } else {
            l = l2 - 1L;
            n8 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOCCCCCHRCRCCOOIIRRIRCICICCCH(n);
        }
        int n10 = n + CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRCOCCROHHICRCRCOHIIRIRCCHCRRH(-n8) + 33;
        long l4 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOHICHROHIHRRICIIIHROOIOOOCHCI(n8) + 1L;
        int n11 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHRRIHORRHOCOIOROOCIHROHHCOIRH(l4, l2 << n10);
        int n12 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHRRIHORRHOCOIOROOCIHROHHCOIRH(l4, l << n10);
        int n13 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHRRIHORRHOCOIOROOCIHROHHCOIRH(l4, l3 << n10);
        int n14 = n11 >> 2;
        if (n14 >= 100) {
            n7 = 10 * (int)((long)n14 * 0x66666667L >>> 34);
            n6 = n7 + 10;
            n5 = n12 + n9 <= n7 << 2 ? 1 : 0;
            int n15 = n4 = (n6 << 2) + n9 <= n13 ? 1 : 0;
            if (n5 != n4) {
                return this.CIHCOHCHICIIRHIHRCCIRORRIOOHHO(n5 != 0 ? n7 : n6, n8);
            }
        }
        n7 = n14 + 1;
        n6 = n12 + n9 <= n14 << 2 ? 1 : 0;
        int n16 = n5 = (n7 << 2) + n9 <= n13 ? 1 : 0;
        if (n6 != n5) {
            return this.CIHCOHCHICIIRHIHRCCIRORRIOOHHO(n6 != 0 ? n14 : n7, n8 + n3);
        }
        n4 = n11 - (n14 + n7 << 1);
        return this.CIHCOHCHICIIRHIHRCCIRORRIOOHHO(n4 < 0 || n4 == 0 && (n14 & 1) == 0 ? n14 : n7, n8 + n3);
    }

    private static int IHRRIHORRHOCOIOROOCIHROHHCOIRH(long l, long l2) {
        long l3 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(l, l2);
        long l4 = l3 >>> 31;
        return (int)(l4 | (l3 & 0xFFFFFFFFL) + 0xFFFFFFFFL >>> 32);
    }

    private int CIHCOHCHICIIRHIHRCCIRORRIOOHHO(int n, int n2) {
        int n3 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIRIHRHORHHCOHIOROCRCHRRIRRCH(32 - Integer.numberOfLeadingZeros(n));
        if ((long)n >= CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROCORIHCOROCHCIHHHHRHCRHIOCH(n3)) {
            ++n3;
        }
        n = (int)((long)n * CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROCORIHCOROCHCIHHHHRHCRHIOCH(9 - n3));
        int n4 = (int)((long)n * 1441151881L >>> 57);
        int n5 = n - 100000000 * n4;
        if (0 < (n2 += n3) && n2 <= 7) {
            return this.HIHIOORROORIICRIHCRIIHRRHIRHOR(n4, n5, n2);
        }
        if (-3 < n2 && n2 <= 0) {
            return this.IRIRRICCOHORHCCCIIOHOOCOIIROHI(n4, n5, n2);
        }
        return this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(n4, n5, n2);
    }

    private int HIHIOORROORIICRIHCRIIHRRHIRHOR(int n, int n2, int n3) {
        int n4;
        int n5;
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        int n6 = this.RICIHICOHHHCIHOHOIHHRRHCRRCRRC(n2);
        for (n5 = 1; n5 < n3; ++n5) {
            n4 = 10 * n6;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n4 >>> 28);
            n6 = n4 & 0xFFFFFFF;
        }
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        while (n5 <= 8) {
            n4 = 10 * n6;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n4 >>> 28);
            n6 = n4 & 0xFFFFFFF;
            ++n5;
        }
        this.OCOCRHIHOOIICIHCIIIIIRIHHHHCRI();
        return 0;
    }

    private int IRIRRICCOHORHCCCIIOHOOCOIIROHI(int n, int n2, int n3) {
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(0);
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        while (n3 < 0) {
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(0);
            ++n3;
        }
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        this.CORROOCHHOCIRIIICHIOOORHCHORCC(n2);
        this.OCOCRHIHOOIICIHCIIIIIRIHHHHCRI();
        return 0;
    }

    private int RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(int n, int n2, int n3) {
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        this.CORROOCHHOCIRIIICHIOOORHCHORCC(n2);
        this.OCOCRHIHOOIICIHCIIIIIRIHHHHCRI();
        this.IROIROHHORROOCCHROHIHRIRRROIIO(n3 - 1);
        return 0;
    }

    private void CORROOCHHOCIRIIICHIOOORHCHORCC(int n) {
        int n2 = this.RICIHICOHHHCIHOHOIHHRRHCRRCRRC(n);
        for (int i = 0; i < 8; ++i) {
            int n3 = 10 * n2;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n3 >>> 28);
            n2 = n3 & 0xFFFFFFF;
        }
    }

    private void OCOCRHIHOOIICIHCIIIIIRIHHHHCRI() {
        while (this.OHHOOIHRRHORCRCCCIRIIRHORIROHR[this.index] == 48) {
            --this.index;
        }
        if (this.OHHOOIHRRHORCRCCCIRIIRHORIROHR[this.index] == 46) {
            ++this.index;
        }
    }

    private int RICIHICOHHHCIHOHOIHHRRHCRRCRRC(int n) {
        return (int)(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR((long)(n + 1) << 28, 193428131138340668L) >>> 20) - 1;
    }

    private void IROIROHHORROOCCHROHIHRIRRROIIO(int n) {
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(69);
        if (n < 0) {
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(45);
            n = -n;
        }
        if (n < 10) {
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
            return;
        }
        int n2 = n * 103 >>> 10;
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n2);
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n - 10 * n2);
    }

    private void HRRHCRCIICHCOOIRRRHIHICHCIOOHC(int n) {
        this.OHHOOIHRRHORCRCCCIRIIRHORIROHR[++this.index] = (byte)n;
    }

    private void RHCRRCRIHCOCIROOOIIROHCIOROOCI(int n) {
        this.OHHOOIHRRHORCRCCCIRIIRHORIROHR[++this.index] = (byte)(48 + n);
    }

    private String HRIICOOHROCCHOOIHCIIRCRRCRCCIO() {
        return new String(this.OHHOOIHRRHORCRCCCIRIIRHORIROHR, 0, 0, this.index + 1);
    }
}

