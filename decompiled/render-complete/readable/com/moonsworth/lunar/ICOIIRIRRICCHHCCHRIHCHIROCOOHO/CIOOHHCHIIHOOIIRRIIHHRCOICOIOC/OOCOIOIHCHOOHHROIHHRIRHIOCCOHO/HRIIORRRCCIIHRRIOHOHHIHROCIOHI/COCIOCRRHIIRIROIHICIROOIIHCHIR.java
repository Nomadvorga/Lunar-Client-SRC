/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class COCIOCRRHIIRIROIHICIROOIIHCHIR {
    @Deprecated
    final static public String OHOOIRIRIORCRCRRHHIOOHIIRIIROO = "2.2250738585072012e-308";
    final static long IRICCCIOCHHIICHRRRRHOCCICRORIO = 1000000000L;
    final static String IHCHRICCCCCRHORHHCHCOIORCORRHI = String.valueOf(Long.MIN_VALUE).substring(1);
    final static String RRHIIHHICRIICHCRHRHHOHCOOORIHI = String.valueOf(Long.MAX_VALUE);

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public static int RRHICHRIRRRCORIIIOICHIOIROCCRO(char[] cArray, int n, int n2) {
        if (n2 > 0 && cArray[n] == '+') {
            ++n;
            --n2;
        }
        int n3 = cArray[n + n2 - 1] - 48;
        switch (n2) {
            case 9: {
                n3 += (cArray[n++] - 48) * 100000000;
            }
            case 8: {
                n3 += (cArray[n++] - 48) * 10000000;
            }
            case 7: {
                n3 += (cArray[n++] - 48) * 1000000;
            }
            case 6: {
                n3 += (cArray[n++] - 48) * 100000;
            }
            case 5: {
                n3 += (cArray[n++] - 48) * 10000;
            }
            case 4: {
                n3 += (cArray[n++] - 48) * 1000;
            }
            case 3: {
                n3 += (cArray[n++] - 48) * 100;
            }
            case 2: {
                n3 += (cArray[n] - 48) * 10;
            }
        }
        return n3;
    }

    public static int parseInt(String string) {
        char c = string.charAt(0);
        int n = string.length();
        boolean bl = c == '-';
        int n2 = 1;
        if (bl) {
            if (n == 1 || n > 10) {
                return Integer.parseInt(string);
            }
            c = string.charAt(n2++);
        } else if (n > 9) {
            return Integer.parseInt(string);
        }
        if (c > '9' || c < '0') {
            return Integer.parseInt(string);
        }
        int n3 = c - 48;
        if (n2 < n) {
            if ((c = string.charAt(n2++)) > '9' || c < '0') {
                return Integer.parseInt(string);
            }
            n3 = n3 * 10 + (c - 48);
            if (n2 < n) {
                if ((c = string.charAt(n2++)) > '9' || c < '0') {
                    return Integer.parseInt(string);
                }
                n3 = n3 * 10 + (c - 48);
                if (n2 < n) {
                    do {
                        if ((c = string.charAt(n2++)) > '9' || c < '0') {
                            return Integer.parseInt(string);
                        }
                        n3 = n3 * 10 + (c - 48);
                    } while (n2 < n);
                }
            }
        }
        return bl ? -n3 : n3;
    }

    public static long OHICCRROROHOORIOHHOIHIHHIRCOHC(char[] cArray, int n, int n2) {
        int n3 = n2 - 9;
        long l = (long)COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(cArray, n, n3) * 1000000000L;
        return l + (long)COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO(cArray, n + n3, 9);
    }

    public static long CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int n, boolean bl) {
        long l = 0L;
        for (int i = 0; i < 19; ++i) {
            char c = cArray[n + i];
            l = l * 10L + (long)(c - 48);
        }
        return bl ? -l : l;
    }

    public static long COCHCRROIHOCOIICIRHOOOIOCRICHR(String string) {
        int n = string.length();
        if (n <= 9) {
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.parseInt(string);
        }
        return Long.parseLong(string);
    }

    public static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int n, int n2, boolean bl) {
        String string = bl ? IHCHRICCCCCRHORHHCHCOIORCORRHI : RRHIIHHICRIICHCRHRHHOHCOOORIHI;
        int n3 = string.length();
        if (n2 < n3) {
            return true;
        }
        if (n2 > n3) {
            return false;
        }
        for (int i = 0; i < n3; ++i) {
            int n4 = cArray[n + i] - string.charAt(i);
            if (n4 == 0) continue;
            return n4 < 0;
        }
        return true;
    }

    public static boolean HHHIHHHCCHIORIOORIHOICHOORCOOR(String string, boolean bl) {
        String string2 = bl ? IHCHRICCCCCRHORHHCHCOIORCORRHI : RRHIIHHICRIICHCRHRHHOHCOOORIHI;
        int n = string2.length();
        int n2 = string.length();
        if (n2 < n) {
            return true;
        }
        if (n2 > n) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            int n3 = string.charAt(i) - string2.charAt(i);
            if (n3 == 0) continue;
            return n3 < 0;
        }
        return true;
    }

    public static int COCICIOHOOIIHHHIRCHORHIIHOHRIR(String string, int n) {
        if (string == null) {
            return n;
        }
        int n2 = (string = string.trim()).length();
        if (n2 == 0) {
            return n;
        }
        int n3 = 0;
        char c = string.charAt(0);
        if (c == '+') {
            string = string.substring(1);
            n2 = string.length();
        } else if (c == '-') {
            n3 = 1;
        }
        while (n3 < n2) {
            char c2 = string.charAt(n3);
            if (c2 > '9' || c2 < '0') {
                try {
                    return (int)COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(string, true);
                }
                catch (NumberFormatException numberFormatException) {
                    return n;
                }
            }
            ++n3;
        }
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    public static long CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, long l) {
        if (string == null) {
            return l;
        }
        int n = (string = string.trim()).length();
        if (n == 0) {
            return l;
        }
        int n2 = 0;
        char c = string.charAt(0);
        if (c == '+') {
            string = string.substring(1);
            n = string.length();
        } else if (c == '-') {
            n2 = 1;
        }
        while (n2 < n) {
            char c2 = string.charAt(n2);
            if (c2 > '9' || c2 < '0') {
                try {
                    return (long)COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(string, true);
                }
                catch (NumberFormatException numberFormatException) {
                    return l;
                }
            }
            ++n2;
        }
        try {
            return Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            return l;
        }
    }

    public static double RRHICHRIRRRCORIIIOICHIOIROCCRO(String string, double d) {
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(string, d, false);
    }

    public static double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, double d, boolean bl) {
        if (string == null) {
            return d;
        }
        int n = (string = string.trim()).length();
        if (n == 0) {
            return d;
        }
        try {
            return COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(string, bl);
        }
        catch (NumberFormatException numberFormatException) {
            return d;
        }
    }

    public static double RIHCICRROHHOIHOICCIOOCRROIHHIH(String string) {
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(string, false);
    }

    public static double RCRCIRCCHIIHOCCRRICHICCCRHRHIH(String string, boolean bl) {
        return bl ? HHIICHROIRHHCIRCIIOCOOHICCRIOC.parseDouble(string) : Double.parseDouble(string);
    }

    public static float CHIOIRROOIRCOICHOCOOOHHORRCCHR(String string) {
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.CCHRCIIOCOOCHICHORRHRRORCHOIOH(string, false);
    }

    public static float CCHRCIIOCOOCHICHORRHRRORCHOIOH(String string, boolean bl) {
        return bl ? RCORHCHCCORHIOICHIHCOOHHHOOHHH.parseFloat(string) : Float.parseFloat(string);
    }

    public static BigDecimal parseBigDecimal(String string) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCOIOICCRRRIIRIIIOHOCRCHHRH(string);
    }

    public static BigDecimal IROOICRHIOHHCHCHOCCRCROCRRCOHR(String string, boolean bl) {
        return bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHOCCOIIRRCORHHOHHOCROIOIRCIOR(string) : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICCRCOIOICCRRRIIRIIIOHOCRCHHRH(string);
    }

    public static BigDecimal parseBigDecimal(char[] cArray, int n, int n2) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(cArray, n, n2);
    }

    public static BigDecimal OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(char[] cArray, int n, int n2, boolean bl) {
        return bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray, n, n2) : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(cArray, n, n2);
    }

    public static BigDecimal parseBigDecimal(char[] cArray) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cArray);
    }

    public static BigDecimal CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, boolean bl) {
        return bl ? CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray, 0, cArray.length) : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cArray);
    }

    public static BigInteger parseBigInteger(String string) {
        return new BigInteger(string);
    }

    public static BigInteger IHIHROICRRHCROCIIIOOHIIHICORIH(String string, boolean bl) {
        if (bl) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC(string);
        }
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.parseBigInteger(string);
    }

    public static BigInteger OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string, int n, boolean bl) {
        if (bl) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICIOCIOOCROCIORCRHOHHRRIOOHHI(string, n);
        }
        return new BigInteger(string, n);
    }

    static {
    }
}

