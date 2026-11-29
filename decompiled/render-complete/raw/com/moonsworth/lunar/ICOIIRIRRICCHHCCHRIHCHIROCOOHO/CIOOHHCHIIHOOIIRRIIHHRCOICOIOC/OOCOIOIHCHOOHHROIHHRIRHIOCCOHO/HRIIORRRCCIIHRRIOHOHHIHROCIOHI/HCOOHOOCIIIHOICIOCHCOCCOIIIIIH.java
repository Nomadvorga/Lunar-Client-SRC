/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public final class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    private static int HORIOICIRIHCCIHIIOCORIRIOCCROR = 1000000;
    private static int HROOIHRHHHICIHROIROICOHROOCHOH = 1000000000;
    private static long RRIIHOOOHORIHHOCOHRCHHRHRRCCIO = 1000000000L;
    private static long RHIIRRCOCHHOCCCCCRIHIOOHRIHIIH = Integer.MIN_VALUE;
    private static long RHCHCCORRIOIIOOCIHHICIIRCCOIOH = Integer.MAX_VALUE;
    static final String OORHRHOHCCOOCOHOIICHRICOCOCROR = String.valueOf(Integer.MIN_VALUE);
    static final String OIRCRRCHRHRIRICIHORROHORHOCRRH = String.valueOf(Long.MIN_VALUE);
    private static final int[] HRHCIHHROCHIORHRRCHCHRIHRHOORH = new int[1000];
    private static final String[] RHHCORHRIRHHIICRICCIROOORIORRR;
    private static final String[] IIOHIIIRRHHROCHIROHICIORCHHCHI;

    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    public static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, char[] cArray, int n2) {
        if (n < 0) {
            if (n == Integer.MIN_VALUE) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cArray, n2);
            }
            cArray[n2++] = 45;
            n = -n;
        }
        if (n < HORIOICIRIHCCIHIIOCORIRIOCCROR) {
            if (n < 1000) {
                if (n < 10) {
                    cArray[n2] = (char)(48 + n);
                    return n2 + 1;
                }
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, cArray, n2);
            }
            int n3 = n / 1000;
            n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n3, cArray, n2);
            n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n -= n3 * 1000, cArray, n2);
            return n2;
        }
        if (n >= HROOIHRHHHICIHROIROICOHROOCHOH) {
            if ((n -= HROOIHRHHHICIHROIROICOHROOCHOH) >= HROOIHRHHHICIHROIROICOHROOCHOH) {
                n -= HROOIHRHHHICIHROIROICOHROOCHOH;
                cArray[n2++] = 50;
            } else {
                cArray[n2++] = 49;
            }
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(n, cArray, n2);
        }
        int n4 = n / 1000;
        int n5 = n - n4 * 1000;
        n = n4;
        int n6 = n - (n4 /= 1000) * 1000;
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n4, cArray, n2);
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n6, cArray, n2);
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n5, cArray, n2);
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, byte[] byArray, int n2) {
        if (n < 0) {
            if (n == Integer.MIN_VALUE) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOIRIOIHHHOOIRICRIOCRORIIOROI(byArray, n2);
            }
            byArray[n2++] = 45;
            n = -n;
        }
        if (n < HORIOICIRIHCCIHIIOCORIRIOCCROR) {
            if (n < 1000) {
                if (n < 10) {
                    byArray[n2++] = (byte)(48 + n);
                } else {
                    n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n, byArray, n2);
                }
            } else {
                int n3 = n / 1000;
                n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n3, byArray, n2);
                n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n -= n3 * 1000, byArray, n2);
            }
            return n2;
        }
        if (n >= HROOIHRHHHICIHROIROICOHROOCHOH) {
            if ((n -= HROOIHRHHHICIHROIROICOHROOCHOH) >= HROOIHRHHHICIHROIROICOHROOCHOH) {
                n -= HROOIHRHHHICIHROIROICOHROOCHOH;
                byArray[n2++] = 50;
            } else {
                byArray[n2++] = 49;
            }
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, byArray, n2);
        }
        int n4 = n / 1000;
        int n5 = n - n4 * 1000;
        n = n4;
        int n6 = n - (n4 /= 1000) * 1000;
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n4, byArray, n2);
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n6, byArray, n2);
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(n5, byArray, n2);
    }

    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, char[] cArray, int n) {
        if (l < 0L) {
            if (l > RHIIRRCOCHHOCCCCCRIHIOOHRIHIIH) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((int)l, cArray, n);
            }
            if (l == Long.MIN_VALUE) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cArray, n);
            }
            cArray[n++] = 45;
            l = -l;
        } else if (l <= RHCHCCORRIOIIOOCIHHICIIRCCOIOH) {
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((int)l, cArray, n);
        }
        long l2 = l / RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
        l -= l2 * RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
        if (l2 < RRIIHOOOHORIHHOCOHRCHHRHRRCCIO) {
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((int)l2, cArray, n);
        } else {
            long l3 = l2 / RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((int)l3, cArray, n);
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((int)(l2 -= l3 * RRIIHOOOHORIHHOCOHRCHHRHRRCCIO), cArray, n);
        }
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((int)l, cArray, n);
    }

    public static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(long l, byte[] byArray, int n) {
        if (l < 0L) {
            if (l > RHIIRRCOCHHOCCCCCRIHIOOHRIHIIH) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((int)l, byArray, n);
            }
            if (l == Long.MIN_VALUE) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(byArray, n);
            }
            byArray[n++] = 45;
            l = -l;
        } else if (l <= RHCHCCORRIOIIOOCIHHICIIRCCOIOH) {
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((int)l, byArray, n);
        }
        long l2 = l / RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
        l -= l2 * RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
        if (l2 < RRIIHOOOHORIHHOCOHRCHHRHRRCCIO) {
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((int)l2, byArray, n);
        } else {
            long l3 = l2 / RRIIHOOOHORIHHOCOHRCHHRHRRCCIO;
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI((int)l3, byArray, n);
            n = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((int)(l2 -= l3 * RRIIHOOOHORIHHOCOHRCHHRHRRCCIO), byArray, n);
        }
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((int)l, byArray, n);
    }

    public static String toString(int n) {
        if (n < RHHCORHRIRHHIICRICCIROOORIORRR.length) {
            if (n >= 0) {
                return RHHCORHRIRHHIICRICCIROOORIORRR[n];
            }
            int n2 = -n - 1;
            if (n2 < IIOHIIIRRHHROCHIROHICIORCHHCHI.length) {
                return IIOHIIIRRHHROCHIROHICIORCHHCHI[n2];
            }
        }
        return Integer.toString(n);
    }

    public static String toString(long l) {
        if (l <= Integer.MAX_VALUE && l >= Integer.MIN_VALUE) {
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.toString((int)l);
        }
        return Long.toString(l);
    }

    public static String RIHOOHIRHCIOROHICIIRRRHOICHOCC(double d) {
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(d, false);
    }

    public static String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d, boolean bl) {
        return bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIHOOHIRHCIOROHICIIRRRHOICHOCC(d) : Double.toString(d);
    }

    public static String RHCHOIOHIOCRCIHIHHORRHRCHCCHIO(float f) {
        return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(f, false);
    }

    public static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float f, boolean bl) {
        return bl ? OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHCHOIOHIOCRCIHIHHORRHRCHCCHIO(f) : Float.toString(f);
    }

    public static boolean CCCCROOICIHRIRRCOOHHRROHOHOOIH(double d) {
        return !Double.isFinite(d);
    }

    public static boolean ROHRCCRORRHROCIICOIRIOHORCICOO(float f) {
        return !Float.isFinite(f);
    }

    private static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n, char[] cArray, int n2) {
        if (n < HORIOICIRIHCCIHIIOCORIRIOCCROR) {
            if (n < 1000) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n, cArray, n2);
            }
            int n3 = n / 1000;
            int n4 = n - n3 * 1000;
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cArray, n2, n3, n4);
        }
        int n5 = n / 1000;
        int n6 = n - n5 * 1000;
        int n7 = n5 / 1000;
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(n7, cArray, n2);
        int n8 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n5 -= n7 * 1000];
        cArray[n2++] = (char)(n8 >> 16);
        cArray[n2++] = (char)(n8 >> 8 & 0x7F);
        cArray[n2++] = (char)(n8 & 0x7F);
        n8 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n6];
        cArray[n2++] = (char)(n8 >> 16);
        cArray[n2++] = (char)(n8 >> 8 & 0x7F);
        cArray[n2++] = (char)(n8 & 0x7F);
        return n2;
    }

    private static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, char[] cArray, int n2) {
        int n3 = n / 1000;
        int n4 = n - n3 * 1000;
        int n5 = n3 / 1000;
        int n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n5];
        cArray[n2++] = (char)(n6 >> 16);
        cArray[n2++] = (char)(n6 >> 8 & 0x7F);
        cArray[n2++] = (char)(n6 & 0x7F);
        n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n3 -= n5 * 1000];
        cArray[n2++] = (char)(n6 >> 16);
        cArray[n2++] = (char)(n6 >> 8 & 0x7F);
        cArray[n2++] = (char)(n6 & 0x7F);
        n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n4];
        cArray[n2++] = (char)(n6 >> 16);
        cArray[n2++] = (char)(n6 >> 8 & 0x7F);
        cArray[n2++] = (char)(n6 & 0x7F);
        return n2;
    }

    private static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, byte[] byArray, int n2) {
        if (n < HORIOICIRIHCCIHIIOCORIRIOCCROR) {
            if (n < 1000) {
                return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n, byArray, n2);
            }
            int n3 = n / 1000;
            int n4 = n - n3 * 1000;
            return HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byArray, n2, n3, n4);
        }
        int n5 = n / 1000;
        int n6 = n - n5 * 1000;
        int n7 = n5 / 1000;
        n2 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(n7, byArray, n2);
        int n8 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n5 -= n7 * 1000];
        byArray[n2++] = (byte)(n8 >> 16);
        byArray[n2++] = (byte)(n8 >> 8);
        byArray[n2++] = (byte)n8;
        n8 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n6];
        byArray[n2++] = (byte)(n8 >> 16);
        byArray[n2++] = (byte)(n8 >> 8);
        byArray[n2++] = (byte)n8;
        return n2;
    }

    private static int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, byte[] byArray, int n2) {
        int n3 = n / 1000;
        int n4 = n - n3 * 1000;
        int n5 = n3 / 1000;
        int n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n5];
        byArray[n2++] = (byte)(n6 >> 16);
        byArray[n2++] = (byte)(n6 >> 8);
        byArray[n2++] = (byte)n6;
        n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n3 -= n5 * 1000];
        byArray[n2++] = (byte)(n6 >> 16);
        byArray[n2++] = (byte)(n6 >> 8);
        byArray[n2++] = (byte)n6;
        n6 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n4];
        byArray[n2++] = (byte)(n6 >> 16);
        byArray[n2++] = (byte)(n6 >> 8);
        byArray[n2++] = (byte)n6;
        return n2;
    }

    private static int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(char[] cArray, int n, int n2, int n3) {
        int n4 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n2];
        if (n2 > 9) {
            if (n2 > 99) {
                cArray[n++] = (char)(n4 >> 16);
            }
            cArray[n++] = (char)(n4 >> 8 & 0x7F);
        }
        cArray[n++] = (char)(n4 & 0x7F);
        n4 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n3];
        cArray[n++] = (char)(n4 >> 16);
        cArray[n++] = (char)(n4 >> 8 & 0x7F);
        cArray[n++] = (char)(n4 & 0x7F);
        return n;
    }

    private static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(byte[] byArray, int n, int n2, int n3) {
        int n4 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n2];
        if (n2 > 9) {
            if (n2 > 99) {
                byArray[n++] = (byte)(n4 >> 16);
            }
            byArray[n++] = (byte)(n4 >> 8);
        }
        byArray[n++] = (byte)n4;
        n4 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n3];
        byArray[n++] = (byte)(n4 >> 16);
        byArray[n++] = (byte)(n4 >> 8);
        byArray[n++] = (byte)n4;
        return n;
    }

    private static int ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, char[] cArray, int n2) {
        int n3 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n];
        if (n > 9) {
            if (n > 99) {
                cArray[n2++] = (char)(n3 >> 16);
            }
            cArray[n2++] = (char)(n3 >> 8 & 0x7F);
        }
        cArray[n2++] = (char)(n3 & 0x7F);
        return n2;
    }

    private static int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n, byte[] byArray, int n2) {
        int n3 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n];
        if (n > 9) {
            if (n > 99) {
                byArray[n2++] = (byte)(n3 >> 16);
            }
            byArray[n2++] = (byte)(n3 >> 8);
        }
        byArray[n2++] = (byte)n3;
        return n2;
    }

    private static int HRIIORRRCCIIHRRIOHOHHIHROCIOHI(int n, char[] cArray, int n2) {
        int n3 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n];
        cArray[n2++] = (char)(n3 >> 16);
        cArray[n2++] = (char)(n3 >> 8 & 0x7F);
        cArray[n2++] = (char)(n3 & 0x7F);
        return n2;
    }

    private static int OOOIOHCCCRHHIIRHHIORRIOIRORICO(int n, byte[] byArray, int n2) {
        int n3 = HRHCIHHROCHIORHRRCHCHRIHRHOORH[n];
        byArray[n2++] = (byte)(n3 >> 16);
        byArray[n2++] = (byte)(n3 >> 8);
        byArray[n2++] = (byte)n3;
        return n2;
    }

    private static int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(char[] cArray, int n) {
        int n2 = OIRCRRCHRHRIRICIHORROHORHOCRRH.length();
        OIRCRRCHRHRIRICIHORROHORHOCRRH.getChars(0, n2, cArray, n);
        return n + n2;
    }

    private static int OICHIRCRICRRCCOCCIRIIOCOOHOHCR(byte[] byArray, int n) {
        int n2 = OIRCRRCHRHRIRICIHORROHORHOCRRH.length();
        for (int i = 0; i < n2; ++i) {
            byArray[n++] = (byte)OIRCRRCHRHRIRICIHORROHORHOCRRH.charAt(i);
        }
        return n;
    }

    private static int CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(char[] cArray, int n) {
        int n2 = OORHRHOHCCOOCOHOIICHRICOCOCROR.length();
        OORHRHOHCCOOCOHOIICHRICOCOCROR.getChars(0, n2, cArray, n);
        return n + n2;
    }

    private static int OCOIRIOIHHHOOIRICRIOCRORIIOROI(byte[] byArray, int n) {
        int n2 = OORHRHOHCCOOCOHOIICHRICOCOCROR.length();
        for (int i = 0; i < n2; ++i) {
            byArray[n++] = (byte)OORHRHOHCCOOCOHOIICHRICOCOCROR.charAt(i);
        }
        return n;
    }

    static {
        int n = 0;
        for (int i = 0; i < 10; ++i) {
            for (int j = 0; j < 10; ++j) {
                for (int k = 0; k < 10; ++k) {
                    int n2 = i + 48 << 16 | j + 48 << 8 | k + 48;
                    HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRHCIHHROCHIORHRRCHCHRIHRHOORH[n++] = n2;
                }
            }
        }
        RHHCORHRIRHHIICRICCIROOORIORRR = new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        IIOHIIIRRHHROCHIROHICIORCHHCHI = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }
}

