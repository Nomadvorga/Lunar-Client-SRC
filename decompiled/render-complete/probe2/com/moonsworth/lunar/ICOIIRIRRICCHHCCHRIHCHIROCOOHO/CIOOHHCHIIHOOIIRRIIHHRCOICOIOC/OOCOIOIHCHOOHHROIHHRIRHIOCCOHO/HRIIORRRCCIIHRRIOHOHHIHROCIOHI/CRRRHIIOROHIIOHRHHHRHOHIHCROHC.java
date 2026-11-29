/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import java.util.Arrays;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    protected static final char[] IIOOOHHOROOOOHOCOIICCROROCIICH;
    protected static final char[] RHHHIIHRHRCORIOCHROCOIRCCHRIHO;
    protected static final byte[] IIHIOCCOORRIOCOROIHHOIRRHOOROO;
    protected static final byte[] IOCHIRCOOORORCCROHCOCCIIIOHHCH;
    protected static final int[] HOHICIOCCCRHICCOOHIIICOIRIICIO;
    protected static final int[] IIHHOCHHIIRRHOICHOCCORRCIORHHO;
    protected static final int[] ORHHHOHICCHCIIIIRRROCOIHOIRIIC;
    protected static final int[] HIOCOCOICHROCICRHIIROOICIORRHO;
    protected static final int[] OIIIIRCHHIIRIRHIHHRHHHRHRCCCIO;
    protected static final int[] COOIRRCCOHCCRRRCROHOIICCRHCHCO;
    protected static final int[] HHICRHICORHCORRCRCRRHOICCCIOHR;
    protected static final int[] IRRRHRRIHRCCOIICRROOIHOOCIIIRC;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static int[] IRCRHRROCRCIRHHHRIOHRHOIIOIHOH() {
        return HOHICIOCCCRHICCOOHIIICOIRIICIO;
    }

    public static int[] OCHCIRIHIICOCCIOHCIROCIOIIORRO() {
        return IIHHOCHHIIRRHOICHOCCORRCIORHHO;
    }

    public static int[] CCROCHICCOORRIHHORORHCRHRIIIOC() {
        return ORHHHOHICCHCIIIIRRROCOIHOIRIIC;
    }

    public static int[] HIHOOHHRCCHRROHROIRCCROCIIOORO() {
        return HIOCOCOICHROCICRHIIROOICIORRHO;
    }

    public static int[] OCIOROICIOCRRHRCRORHOIOROIROCO() {
        return OIIIIRCHHIIRIRHIHHRHHHRHRCCCIO;
    }

    public static int[] OHRIHOHHIHRICHIRIRCIIIHOIOCOOH() {
        return COOIRRCCOHCCRRRCROHOIICCRHCHCO;
    }

    public static int[] RCORCIOOOCRICOCCHRICIRIRIOOICC() {
        return HHICRHICORHCORRCRCRRHOICCCIOHR;
    }

    public static int[] RCOHHRRICHRCHIHOCOHOROIOHHRIRC(int n) {
        if (n == 34) {
            return HHICRHICORHCORRCRCRRHOICCCIOHR;
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOCCHCCIRRCOHIHCHIHIOOHIOCHIR.RCOHRHHHOCIIHIHROHIRCICORCCCIC(n);
    }

    public static int RRCHRCOICIIHCCICCRHHCHRHOHHHCH(int n) {
        return IRRRHRRIHRCCOIICRROOIHOOCIIIRC[n & 0xFF];
    }

    public static char IROROOIHORIRIROCHIORRCCOHOCRII(int n) {
        return IIOOOHHOROOOOHOCOIICCROROCIICH[n];
    }

    public static void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(StringBuilder stringBuilder, String string) {
        int[] nArray = HHICRHICORHCORRCRCRRHOICCCIOHR;
        int n = nArray.length;
        int n2 = string.length();
        for (int i = 0; i < n2; ++i) {
            char c = string.charAt(i);
            if (c >= n || nArray[c] == 0) {
                stringBuilder.append(c);
                continue;
            }
            stringBuilder.append('\\');
            int n3 = nArray[c];
            if (n3 < 0) {
                stringBuilder.append('u');
                stringBuilder.append('0');
                stringBuilder.append('0');
                char c2 = c;
                stringBuilder.append(IIOOOHHOROOOOHOCOIICCROROCIICH[c2 >> 4]);
                stringBuilder.append(IIOOOHHOROOOOHOCOIICCROROCIICH[c2 & 0xF]);
                continue;
            }
            stringBuilder.append((char)n3);
        }
    }

    @Deprecated
    public static char[] HHCRHRCCCHROIIHROCCRRROHHCICOH() {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOICHCRIORCOCICIHHOROHIOIHHCCR(true);
    }

    public static char[] HOICHCRIORCOCICIHHOROHIOIHHCCR(boolean bl) {
        return bl ? (char[])IIOOOHHOROOOOHOCOIICCROROCIICH.clone() : (char[])RHHHIIHRHRCORIOCHROCOIRCCHRIHO.clone();
    }

    @Deprecated
    public static byte[] CIOOORHHORHCIIOORIRCHHOHRHRHCC() {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCRCHCORCIIRCRRORRCCIIRROOIRO(true);
    }

    public static byte[] CCCRCHCORCIIRCRRORRCCIIRROOIRO(boolean bl) {
        return bl ? (byte[])IIHIOCCOORRIOCOROIHHOIRRHOOROO.clone() : (byte[])IOCHIRCOOORORCCROHCOCCIIIOHHCH.clone();
    }

    static {
        int n;
        int n2;
        IIOOOHHOROOOOHOCOIICCROROCIICH = "0123456789ABCDEF".toCharArray();
        RHHHIIHRHRCORIOCHROCOIRCCHRIHO = "0123456789abcdef".toCharArray();
        int n3 = IIOOOHHOROOOOHOCOIICCROROCIICH.length;
        IIHIOCCOORRIOCOROIHHOIRRHOOROO = new byte[n3];
        IOCHIRCOOORORCCROHCOCCIIIOHHCH = new byte[n3];
        for (n2 = 0; n2 < n3; ++n2) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IIHIOCCOORRIOCOROIHHOIRRHOOROO[n2] = (byte)IIOOOHHOROOOOHOCOIICCROROCIICH[n2];
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IOCHIRCOOORORCCROHCOCCIIIOHHCH[n2] = (byte)RHHHIIHRHRCORIOCHROCOIRCCHRIHO[n2];
        }
        int[] nArray = new int[256];
        for (n2 = 0; n2 < 32; ++n2) {
            nArray[n2] = -1;
        }
        nArray[34] = 1;
        nArray[92] = 1;
        HOHICIOCCCRHICCOOHIIICOIRIICIO = nArray;
        nArray = new int[HOHICIOCCCRHICCOOHIIICOIRIICIO.length];
        System.arraycopy(HOHICIOCCCRHICCOOHIIICOIRIICIO, 0, nArray, 0, nArray.length);
        for (n2 = 128; n2 < 256; ++n2) {
            int n4 = (n2 & 0xE0) == 192 ? 2 : ((n2 & 0xF0) == 224 ? 3 : ((n2 & 0xF8) == 240 ? 4 : -1));
            nArray[n2] = n4;
        }
        IIHHOCHHIIRRHOICHOCCORRCIORHHO = nArray;
        nArray = new int[256];
        Arrays.fill(nArray, -1);
        for (n2 = 33; n2 < 256; ++n2) {
            if (!Character.isJavaIdentifierPart((char)n2)) continue;
            nArray[n2] = 0;
        }
        nArray[64] = 0;
        nArray[35] = 0;
        nArray[42] = 0;
        nArray[45] = 0;
        nArray[43] = 0;
        ORHHHOHICCHCIIIIRRROCOIHOIRIIC = nArray;
        nArray = new int[256];
        System.arraycopy(ORHHHOHICCHCIIIIRRROCOIHOIRIIC, 0, nArray, 0, nArray.length);
        Arrays.fill(nArray, 128, 128, 0);
        HIOCOCOICHROCICRHIIROOICIORRHO = nArray;
        nArray = new int[256];
        System.arraycopy(IIHHOCHHIIRRHOICHOCCORRCIORHHO, 128, nArray, 128, 128);
        Arrays.fill(nArray, 0, 32, -1);
        nArray[9] = 0;
        nArray[10] = 10;
        nArray[13] = 13;
        nArray[42] = 42;
        OIIIIRCHHIIRIRHIHHRHHHRHRCCCIO = nArray;
        nArray = new int[256];
        System.arraycopy(IIHHOCHHIIRRHOICHOCCORRCIORHHO, 128, nArray, 128, 128);
        Arrays.fill(nArray, 0, 32, -1);
        nArray[32] = 1;
        nArray[9] = 1;
        nArray[10] = 10;
        nArray[13] = 13;
        nArray[47] = 47;
        nArray[35] = 35;
        COOIRRCCOHCCRRRCROHOIICCRHCHCO = nArray;
        nArray = new int[128];
        for (n2 = 0; n2 < 32; ++n2) {
            nArray[n2] = -1;
        }
        nArray[34] = 34;
        nArray[92] = 92;
        nArray[8] = 98;
        nArray[9] = 116;
        nArray[12] = 102;
        nArray[10] = 110;
        nArray[13] = 114;
        HHICRHICORHCORRCRCRRHOICCCIOHR = nArray;
        IRRRHRRIHRCCOIICRROOIHOOCIIIRC = new int[256];
        Arrays.fill(IRRRHRRIHRCCOIICRROOIHOOCIIIRC, -1);
        for (n = 0; n < 10; ++n) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRRRHRRIHRCCOIICRROOIHOOCIIIRC[48 + n] = n;
        }
        for (n = 0; n < 6; ++n) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRRRHRRIHRCCOIICRROOIHOOCIIIRC[97 + n] = 10 + n;
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRRRHRRIHRCCOIICRROOIHOOCIIIRC[65 + n] = 10 + n;
        }
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHOCCHCCIRRCOHIHCHIHIOOHIOCHIR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
        private int[][] ORICCRIOOIRHHCIHRIIHHHIHRRIRIH = new int[128][];

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public int[] RCOHRHHHOCIIHIHROHIRCICORCCCIC(int n) {
            int[] nArray = this.ORICCRIOOIRHHCIHRIIHHHIHRRIRIH[n];
            if (nArray == null) {
                nArray = Arrays.copyOf(HHICRHICORHCORRCRCRRHOICCCIOHR, 128);
                if (nArray[n] == 0) {
                    nArray[n] = -1;
                }
                this.ORICCRIOOIRHHCIHRIIHHHIHRRIRIH[n] = nArray;
            }
            return nArray;
        }

        static {
        }
    }
}

