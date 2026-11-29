/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final static int CHHRHHOIIIIRRHCOCOIIROCHRCCHOI = 53;
    private final static int OIHOIROCHOHOICORCORRCHOCORCIIO = 11;
    final static int CCCIRRIRHRHHIHIOCIRIIHICOOIOOC = -1074;
    final static int RHIHOIOHROCOCORRRROOCHIICCICHC = 971;
    final static int IIIIRRCCOORHRIHOHICRICIHIHCOCH = -323;
    final static int OCCIORIIOOHOCORRCOIIIIOOCHHHIC = 309;
    final static long RIIICIRRIOCRCHHHIIIIHICOCCOROO = 3L;
    final static int HIROCOOOIOIICHRRCIHIIORCOICOHC = -324;
    final static int ICORCRRHRIORCIIIIIOOCCOCCHHCHC = 292;
    final static int ORCIRHRIRCRROROHRHHHRICRCCRCIR = 17;
    private final static long IIIOCIHRHIRHCORCHIRIOOCOHROCHI = 0x10000000000000L;
    private final static int RHRICHRCIHRCCOIRHOIHHIHOOCRCCI = 2047;
    private final static long IIROOCRHICOHHCIIRIHHHHOHROOHOH = 0xFFFFFFFFFFFFFL;
    private final static long ICCHOCCIIICIHIHHROOIHCHIHOIIHR = Long.MAX_VALUE;
    private final static int HHIOIRCHOOHICRRRRORIIOCCIHIRIO = 0xFFFFFFF;
    private final static int CHOCHOHHCCOIHIIIRRRIOOOOOORHHR = 0;
    private final static int OICRIHOOOHIIHOIIRCCORHOOCOCHIO = 1;
    private final static int RCORHHOOOICOOCOORHCOHIROIRHRRH = 2;
    private final static int HCCIIOCOORRIRCRIRIHICHOOCOIIOH = 3;
    private final static int ORIICROCHCCIHOHHCOHCCHICHCCHIO = 4;
    private final static int CIHRCRHHCIRRCHIHCOOHOHHRRORCOR = 5;
    final public int RIHRICROHOCRRHIHIOCHIROIRCHCII = 24;
    private final byte[] CHRHHCCHIORIOIHIOIHOOHICIROIIO = new byte[24];
    private int index;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static String RIHOOHIRHCIOROHICIIRRRHOICHOCC(double d) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC().RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(d);
    }

    private String RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(double d) {
        switch (this.ORICIOIIIIIORCHCICCRHRORRRCCHR(d)) {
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

    private int ORICIOIIIIIORCHCICCRHRORRRCCHR(double d) {
        long l = Double.doubleToRawLongBits(d);
        long l2 = l & 0xFFFFFFFFFFFFFL;
        int n = (int)(l >>> 52) & 0x7FF;
        if (n < 2047) {
            this.index = -1;
            if (l < 0L) {
                this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(45);
            }
            if (n != 0) {
                long l3;
                int n2 = 1075 - n;
                long l4 = 0x10000000000000L | l2;
                if (0 < n2 & n2 < 53 && (l3 = l4 >> n2) << n2 == l4) {
                    return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(l3, 0);
                }
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(-n2, l4, 0);
            }
            if (l2 != 0L) {
                return l2 < 3L ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(-1074, 10L * l2, -1) : this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(-1074, l2, 0);
            }
            return l == 0L ? 1 : 2;
        }
        if (l2 != 0L) {
            return 5;
        }
        return l > 0L ? 3 : 4;
    }

    private int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, long l, int n2) {
        boolean bl;
        long l2;
        int n3;
        long l3;
        int n4 = (int)l & 1;
        long l4 = l << 2;
        long l5 = l4 + 2L;
        if (l != 0x10000000000000L | n == -1074) {
            l3 = l4 - 2L;
            n3 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIRIHRHORHHCOHIOROCRCHRRIRRCH(n);
        } else {
            l3 = l4 - 1L;
            n3 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOCCCCCHRCRCCOOIIRRIRCICICCCH(n);
        }
        int n5 = n + CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRCOCCROHHICRCRCOHIIRIRCCHCRRH(-n3) + 2;
        long l6 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOHICHROHIHRRICIIIHROOIOOOCHCI(n3);
        long l7 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIOOCOOCOHHCIRIOHCHOHIIHORROOI(n3);
        long l8 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(l6, l7, l4 << n5);
        long l9 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(l6, l7, l3 << n5);
        long l10 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(l6, l7, l5 << n5);
        long l11 = l8 >> 2;
        if (l11 >= 100L) {
            boolean bl2;
            l2 = 10L * CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(l11, 1844674407370955168L);
            long l12 = l2 + 10L;
            boolean bl3 = l9 + (long)n4 <= l2 << 2;
            boolean bl4 = bl2 = (l12 << 2) + (long)n4 <= l10;
            if (bl3 != bl2) {
                return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(bl3 ? l2 : l12, n3);
            }
        }
        l2 = l11 + 1L;
        boolean bl5 = l9 + (long)n4 <= l11 << 2;
        boolean bl6 = bl = (l2 << 2) + (long)n4 <= l10;
        if (bl5 != bl) {
            return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(bl5 ? l11 : l2, n3 + n2);
        }
        long l13 = l8 - (l11 + l2 << 1);
        return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(l13 < 0L || l13 == 0L && (l11 & 1L) == 0L ? l11 : l2, n3 + n2);
    }

    private static long CRRRHIIOROHIIOHRHHHRHOHIHCROHC(long l, long l2, long l3) {
        long l4 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(l2, l3);
        long l5 = l * l3;
        long l6 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(l, l3);
        long l7 = (l5 >>> 1) + l4;
        long l8 = l6 + (l7 >>> 63);
        return l8 | (l7 & Long.MAX_VALUE) + Long.MAX_VALUE >>> 63;
    }

    private int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(long l, int n) {
        int n2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIIRIHRHORHHCOHIOROCRCHRRIRRCH(64 - Long.numberOfLeadingZeros(l));
        if (l >= CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROCORIHCOROCHCIHHHHRHCRHIOCH(n2)) {
            ++n2;
        }
        long l2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(l *= CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORROCORIHCOROCHCIHHHHRHCRHIOCH(17 - n2), 193428131138340668L) >>> 20;
        int n3 = (int)(l - 100000000L * l2);
        int n4 = (int)(l2 * 1441151881L >>> 57);
        int n5 = (int)(l2 - (long)(100000000 * n4));
        if (0 < (n += n2) && n <= 7) {
            return this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(n4, n5, n3, n);
        }
        if (-3 < n && n <= 0) {
            return this.COCICIOHOOIIHHHIRCHORHIIHOHRIR(n4, n5, n3, n);
        }
        return this.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(n4, n5, n3, n);
    }

    private int CICIOCIOOCROCIORCRHOHHRRIOOHHI(int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        int n7 = this.RICIHICOHHHCIHOHOIHHRRHCRRCRRC(n2);
        for (n6 = 1; n6 < n4; ++n6) {
            n5 = 10 * n7;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n5 >>> 28);
            n7 = n5 & 0xFFFFFFF;
        }
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        while (n6 <= 8) {
            n5 = 10 * n7;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n5 >>> 28);
            n7 = n5 & 0xFFFFFFF;
            ++n6;
        }
        this.OHCOHOOIHCCOIRRRIIOIOHHHCCOOCR(n3);
        return 0;
    }

    private int COCICIOHOOIIHHHIRCHORHIIHOHRIR(int n, int n2, int n3, int n4) {
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(0);
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        while (n4 < 0) {
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(0);
            ++n4;
        }
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        this.CORROOCHHOCIRIIICHIOOORHCHORCC(n2);
        this.OHCOHOOIHCCOIRRRIIOIOHHHCCOOCR(n3);
        return 0;
    }

    private int OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(int n, int n2, int n3, int n4) {
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(46);
        this.CORROOCHHOCIRIIICHIOOORHCHORCC(n2);
        this.OHCOHOOIHCCOIRRRIIOIOHHHCCOOCR(n3);
        this.IROIROHHORROOCCHROHIHRIRRROIIO(n4 - 1);
        return 0;
    }

    private void OHCOHOOIHCCOIRRRIIOIOHHHCCOOCR(int n) {
        if (n != 0) {
            this.CORROOCHHOCIRIIICHIOOORHCHORCC(n);
        }
        this.OCOCRHIHOOIICIHCIIIIIRIHHHHCRI();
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
        while (this.CHRHHCCHIORIOIHIOIHOOHICIROIIO[this.index] == 48) {
            --this.index;
        }
        if (this.CHRHHCCHIORIOIHIOIHOOHICIROIIO[this.index] == 46) {
            ++this.index;
        }
    }

    private int RICIHICOHHHCIHOHOIHHRRHCRRCRRC(int n) {
        return (int)(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR((long)(n + 1) << 28, 193428131138340668L) >>> 20) - 1;
    }

    private void IROIROHHORROOCCHROHIHRIRRROIIO(int n) {
        int n2;
        this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(69);
        if (n < 0) {
            this.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(45);
            n = -n;
        }
        if (n < 10) {
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n);
            return;
        }
        if (n >= 100) {
            n2 = n * 1311 >>> 17;
            this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n2);
            n -= 100 * n2;
        }
        n2 = n * 103 >>> 10;
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n2);
        this.RHCRRCRIHCOCIROOOIIROHCIOROOCI(n - 10 * n2);
    }

    private void HRRHCRCIICHCOOIRRRHIHICHCIOOHC(int n) {
        this.CHRHHCCHIORIOIHIOIHOOHICIROIIO[++this.index] = (byte)n;
    }

    private void RHCRRCRIHCOCIROOOIIROHCIOROOCI(int n) {
        this.CHRHHCCHIORIOIHIOIHOOHICIROIIO[++this.index] = (byte)(48 + n);
    }

    private String HRIICOOHROCCHOOIHCIIRCRRCRCCIO() {
        return new String(this.CHRHHCCHIORIOIHIOIHOOHICIROIIO, 0, 0, this.index + 1);
    }
}

