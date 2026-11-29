/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public class HHRORCOIORCORROCIRORIIOROOCOHC {
    private static final double RRHIRHIOCCCOOCOIOOIIHIHIHOOIOH = 360.0;
    private static final double OHICCOIHICIOOCHHHCIHOIHCRIIRHC = 180.0;
    private static final double IRROOHIIICHIORCORICOHRIHORIIHH = 255.0;
    private static final double OIRORCIIHHCIRIICIORRCROCOCHHOO = 0.04045;
    private static final double CCCIRHOIHHORRCHOOHCHOCIHROORHO = 12.92;
    private static final double ICRCIOCOIICICCRHOIRICIOCCOHCRR = 0.055;
    private static final double OHCHHHRRCROHHCRIRIORIOCHIHRHCR = 1.055;
    private static final double HIROCIORORHCOHICOIHCHHOICRICRR = 2.4;
    private static final double ORORROORIORCIOORHHIRRRCICOIRCR = 0.4124;
    private static final double CORRRIIOIROCRCRRICRROIOOIOHHCI = 0.3576;
    private static final double OIRRCRROORORHIHIIIIHCCRCIHRORC = 0.1805;
    private static final double CCRHCCCCOIRRRROOOICCORIIRRCCCI = 0.2126;
    private static final double RRIHCCHRRRCHCHIIIHOIIRORCCHCRR = 0.7152;
    private static final double ORCCRHOCROCCIHROIOHHRHICHRROIO = 0.0722;
    private static final double OCCHHCHIORRCOHHHRCORORRRIRRORI = 0.0193;
    private static final double HHHOHHCOOOCRRCIRIIHHHOOHOOIHOO = 0.1192;
    private static final double OOOIRRORICOCOHORRHCOCHHOHOOOOI = 0.9505;
    private static final double RHCCCIOIROCOIHHRCIIIROOHORRORH = 95.047;
    private static final double IRCRCIHROHRHCROCRRRCIOICIOHCCC = 100.0;
    private static final double CHRHHHHHHHIRRRCHOIHCROOOCIIRIR = 108.883;
    private static final double ORORIOOCCHORCOOOIRRCHORICROIHH = 100.0;
    private static final double IIIHIORHHCOHCICHHIHOICCRCOHCRI = 0.008856;
    private static final double IOOHHHIOOIOIHHIORHIIROHROOHOHR = 7.787;
    private static final double CROCHHRHHOORCRCCRRHHCRCIOOROII = 0.13793103448275862;
    private static final double OICIHHHCCIIRCICOCHRIRCOROHIHCO = 116.0;
    private static final double OIIORIIIRROROROCCHCIIIOIOORCRO = 16.0;
    private static final double ICOOICCIOCHCRCOCIRRHRHCRIORHOH = 500.0;
    private static final double HHIIOHOIRRHCIICRCCRCHORHCOOIOI = 200.0;
    private static final double OICRHOICOOIHIRHORHCCCRHHIRIRCH = 3.2406;
    private static final double RCHOCOORIRRHHOOOCHIRRCRCHRRICO = -1.5372;
    private static final double IOIOHICCROCOOHCHRORRRIRCIIOROC = -0.4986;
    private static final double OCCOCOHRIRHHOHOIIORIIIOOCRRCHO = -0.9689;
    private static final double RIOHCOOIRHCRHOHCHRRROIOCCCCCOO = 1.8758;
    private static final double IHORCOOIHHCIHORHIROIHHCIIRIICR = 0.0415;
    private static final double IIRIHCHIRCOOIHICIHORHICOOIRHCI = 0.0557;
    private static final double IIICICIOORRORCCHHCOIOOOIRHCHRI = -0.204;
    private static final double ORCCROROCHHHHOHCHCOORROCIROIOR = 1.057;
    private static final double OROCRRCROHRROCRRICHIICOICIORCH = 0.0031308;

    public HHRORCOIORCORROCIRORIIOROOCOHC() {
        super();
    }

    public static double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, float f) {
        double d3 = d2 - d;
        if (d3 > 180.0) {
            d3 -= 360.0;
        } else if (d3 < -180.0) {
            d3 += 360.0;
        }
        double d4 = d + (double)f * d3;
        if (d4 < 0.0) {
            d4 += 360.0;
        }
        if (d4 >= 360.0) {
            d4 -= 360.0;
        }
        return d4;
    }

    public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHROCRROCCORRIOOORORRCIRIOH(int n) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = HHRORCOIORCORROCIRORIIOROOCOHC.IOCOIHCIHCHCIHOOICIHHHOCORHCOH(n);
        double d = Math.hypot(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.a, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.b);
        double d2 = Math.toDegrees(Math.atan2(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.b, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.a));
        if (d2 < 0.0) {
            d2 += 360.0;
        }
        return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOHRHCHOCRRCHIHHHHCICCRRCOHIO, d, d2);
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(double d, double d2, double d3, int n) {
        double d4 = Math.toRadians(d3);
        double d5 = d2 * Math.cos(d4);
        double d6 = d2 * Math.sin(d4);
        return HHRORCOIORCORROCIRORIIOROOCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(d, d5, d6, n);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOCOIHCIHCHCIHOOICIHHHOCORHCOH(int n) {
        int n2 = n >> 16 & 0xFF;
        int n3 = n >> 8 & 0xFF;
        int n4 = n & 0xFF;
        double d = (double)n2 / 255.0;
        double d2 = (double)n3 / 255.0;
        double d3 = (double)n4 / 255.0;
        d = d > 0.04045 ? Math.pow((d + 0.055) / 1.055, 2.4) : d / 12.92;
        d2 = d2 > 0.04045 ? Math.pow((d2 + 0.055) / 1.055, 2.4) : d2 / 12.92;
        d3 = d3 > 0.04045 ? Math.pow((d3 + 0.055) / 1.055, 2.4) : d3 / 12.92;
        double d4 = d * 0.4124 + d2 * 0.3576 + d3 * 0.1805;
        double d5 = d * 0.2126 + d2 * 0.7152 + d3 * 0.0722;
        double d6 = d * 0.0193 + d2 * 0.1192 + d3 * 0.9505;
        double d7 = (d4 *= 100.0) / 95.047;
        double d8 = (d5 *= 100.0) / 100.0;
        double d9 = (d6 *= 100.0) / 108.883;
        d7 = d7 > 0.008856 ? Math.cbrt(d7) : 7.787 * d7 + 0.13793103448275862;
        d8 = d8 > 0.008856 ? Math.cbrt(d8) : 7.787 * d8 + 0.13793103448275862;
        d9 = d9 > 0.008856 ? Math.cbrt(d9) : 7.787 * d9 + 0.13793103448275862;
        double d10 = 116.0 * d8 - 16.0;
        double d11 = 500.0 * (d7 - d8);
        double d12 = 200.0 * (d8 - d9);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d10, d11, d12);
    }

    private static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(double d, double d2, double d3, int n) {
        double d4 = (d + 16.0) / 116.0;
        double d5 = d2 / 500.0 + d4;
        double d6 = d4 - d3 / 200.0;
        double d7 = Math.pow(d5, 3.0);
        double d8 = Math.pow(d4, 3.0);
        double d9 = Math.pow(d6, 3.0);
        d5 = d7 > 0.008856 ? d7 : (d5 - 0.13793103448275862) / 7.787;
        d4 = d8 > 0.008856 ? d8 : (d4 - 0.13793103448275862) / 7.787;
        d6 = d9 > 0.008856 ? d9 : (d6 - 0.13793103448275862) / 7.787;
        double d10 = d5 * 95.047;
        double d11 = d4 * 100.0;
        double d12 = d6 * 108.883;
        double d13 = (d10 /= 100.0) * 3.2406 + (d11 /= 100.0) * -1.5372 + (d12 /= 100.0) * -0.4986;
        double d14 = d10 * -0.9689 + d11 * 1.8758 + d12 * 0.0415;
        double d15 = d10 * 0.0557 + d11 * -0.204 + d12 * 1.057;
        d13 = d13 > 0.0031308 ? 1.055 * Math.pow(d13, 0.4166666666666667) - 0.055 : 12.92 * d13;
        d14 = d14 > 0.0031308 ? 1.055 * Math.pow(d14, 0.4166666666666667) - 0.055 : 12.92 * d14;
        d15 = d15 > 0.0031308 ? 1.055 * Math.pow(d15, 0.4166666666666667) - 0.055 : 12.92 * d15;
        int n2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp((int)Math.round(d13 * 255.0), 0, 255);
        int n3 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp((int)Math.round(d14 * 255.0), 0, 255);
        int n4 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.clamp((int)Math.round(d15 * 255.0), 0, 255);
        return n << 24 | n2 << 16 | n3 << 8 | n4;
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final double RHOHRHCHOCRRCHIHHHHCICCRRCOHIO;
        private final double a;
        private final double b;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, double d2, double d3) {
            super();
            this.RHOHRHCHOCRRCHIHHHHCICCRRCOHIO = d;
            this.a = d2;
            this.b = d3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "L;a;b", "RHOHRHCHOCRRCHIHHHHCICCRRCOHIO", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "L;a;b", "RHOHRHCHOCRRCHIHHHHCICCRRCOHIO", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "L;a;b", "RHOHRHCHOCRRCHIHHHHCICCRRCOHIO", "a", "b"}, this, object);
        }

        public double HOHOHCHHOOHHRIIHCIIRRHHROHCCIH() {
            return this.RHOHRHCHOCRRCHIHHHHCICCRRCOHIO;
        }

        public double IOOORHHIOCIOIROCHIIHCHCIOHCCHR() {
            return this.a;
        }

        public double IIRCOCCCRIHRCIICCHRIIOCOIHRHOI() {
            return this.b;
        }
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        private final double CICIRRCOIRORRHRORRHOOICIHRICOO;
        private final double IIOCRIOHIIHCOHRCHICCORIROCHRHR;
        private final double RORRHHCROHROIOICOOIROIORROOHCR;

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double d, double d2, double d3) {
            super();
            this.CICIRRCOIRORRHRORRHOOICIHRICOO = d;
            this.IIOCRIOHIIHCOHRCHICCORIROCHRHR = d2;
            this.RORRHHCROHROIOICOOIROIORROOHCR = d3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "L;C;H", "CICIRRCOIRORRHRORRHOOICIHRICOO", "IIOCRIOHIIHCOHRCHICCORIROCHRHR", "RORRHHCROHROIOICOOIROIORROOHCR"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "L;C;H", "CICIRRCOIRORRHRORRHOOICIHRICOO", "IIOCRIOHIIHCOHRCHICCORIROCHRHR", "RORRHHCROHROIOICOOIROIORROOHCR"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "L;C;H", "CICIRRCOIRORRHRORRHOOICIHRICOO", "IIOCRIOHIIHCOHRCHICCORIROCHRHR", "RORRHHCROHROIOICOOIROIORROOHCR"}, this, object);
        }

        public double HOHOHCHHOOHHRIIHCIIRRHHROHCCIH() {
            return this.CICIRRCOIRORRHRORRHOOICIHRICOO;
        }

        public double HOCHORORCCRIOCCIRHCRRROHOHRORO() {
            return this.IIOCRIOHIIHCOHRCHICCORIROCHRHR;
        }

        public double CHIOOROHRCOOIRCRIIRHOHROCRRIHI() {
            return this.RORRHHCROHROIOICOOIROIORROOHCR;
        }
    }
}

