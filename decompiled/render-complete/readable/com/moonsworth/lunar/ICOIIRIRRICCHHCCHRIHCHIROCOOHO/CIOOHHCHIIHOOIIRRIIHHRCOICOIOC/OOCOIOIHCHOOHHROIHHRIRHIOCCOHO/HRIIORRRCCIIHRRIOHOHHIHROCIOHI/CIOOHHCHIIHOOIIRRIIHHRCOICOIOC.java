/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import java.math.BigDecimal;
import java.util.Arrays;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final static int RRHCCRORCOOORCCOOIRIHICOOOHHRO = 1000;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static BigDecimal ICCRCOIOICCRRRIIRIIIOHOCRCHHRH(String string) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string.toCharArray());
    }

    public static BigDecimal OOOIOHCCCRHHIIRHHIORRIOIRORICO(char[] cArray, int n, int n2) {
        try {
            if (n2 < 500) {
                return new BigDecimal(cArray, n, n2);
            }
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n, n2, n2 / 10);
        }
        catch (ArithmeticException | NumberFormatException runtimeException) {
            String string = runtimeException.getMessage();
            if (string == null) {
                string = "Not a valid number representation";
            }
            String string2 = n2 <= 1000 ? new String(cArray, n, n2) : new String(Arrays.copyOfRange(cArray, n, 1000)) + "(truncated, full length is " + cArray.length + " chars)";
            throw new NumberFormatException("Value \"" + string2 + "\" can not be represented as `java.math.BigDecimal`, reason: " + string);
        }
    }

    public static BigDecimal CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(char[] cArray) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(cArray, 0, cArray.length);
    }

    public static BigDecimal CHOCCOIIRRCORHHOHHOCROIOIRCIOR(String string) {
        try {
            return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseBigDecimal(string);
        }
        catch (NumberFormatException numberFormatException) {
            String string2 = string.length() <= 1000 ? string : string.substring(0, 1000) + " [truncated]";
            throw new NumberFormatException("Value \"" + string2 + "\" can not be represented as `java.math.BigDecimal`, reason: " + numberFormatException.getMessage());
        }
    }

    public static BigDecimal CRIHCRIRROOHHOHCCHOCIICHHIRRHR(char[] cArray, int n, int n2) {
        try {
            return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parseBigDecimal(cArray, n, n2);
        }
        catch (NumberFormatException numberFormatException) {
            String string = n2 <= 1000 ? new String(cArray, n, n2) : new String(cArray, n, 1000) + " [truncated]";
            throw new NumberFormatException("Value \"" + string + "\" can not be represented as `java.math.BigDecimal`, reason: " + numberFormatException.getMessage());
        }
    }

    private static BigDecimal CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int n, int n2, int n3) {
        Object object;
        int n4;
        int n5;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        int n6 = n;
        int n7 = -1;
        int n8 = -1;
        int n9 = 0;
        int n10 = n + n2;
        block6: for (n5 = n; n5 < n10; ++n5) {
            n4 = cArray[n5];
            switch (n4) {
                case 43: {
                    if (n7 >= 0) {
                        if (bl2) {
                            throw new NumberFormatException("Multiple signs in exponent");
                        }
                        bl2 = true;
                        continue block6;
                    }
                    if (bl) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    bl = true;
                    n6 = n5 + 1;
                    continue block6;
                }
                case 45: {
                    if (n7 >= 0) {
                        if (bl2) {
                            throw new NumberFormatException("Multiple signs in exponent");
                        }
                        bl2 = true;
                        continue block6;
                    }
                    if (bl) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    bl = true;
                    bl3 = true;
                    n6 = n5 + 1;
                    continue block6;
                }
                case 69: 
                case 101: {
                    if (n7 >= 0) {
                        throw new NumberFormatException("Multiple exponent markers");
                    }
                    n7 = n5;
                    continue block6;
                }
                case 46: {
                    if (n8 >= 0) {
                        throw new NumberFormatException("Multiple decimal points");
                    }
                    n8 = n5;
                    continue block6;
                }
                default: {
                    if (n8 < 0 || n7 != -1) continue block6;
                    ++n9;
                }
            }
        }
        n4 = 0;
        if (n7 >= 0) {
            n5 = n7;
            object = new String(cArray, n7 + 1, n10 - n7 - 1);
            n4 = Integer.parseInt((String)object);
            n9 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(n9, n4);
        } else {
            n5 = n10;
        }
        if (n8 >= 0) {
            int n11 = n8 - n6;
            BigDecimal bigDecimal = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n6, n11, n4, n3);
            int n12 = n5 - n8 - 1;
            BigDecimal bigDecimal2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n8 + 1, n12, n4 - n12, n3);
            object = bigDecimal.add(bigDecimal2);
        } else {
            object = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n6, n5 - n6, n4, n3);
        }
        if (n9 != 0) {
            object = ((BigDecimal)object).setScale(n9);
        }
        if (bl3) {
            object = ((BigDecimal)object).negate();
        }
        return object;
    }

    private static int CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int n, long l) {
        long l2 = (long)n - l;
        if (l2 > Integer.MAX_VALUE || l2 < Integer.MIN_VALUE) {
            throw new NumberFormatException("Scale out of range: " + l2 + " while adjusting scale " + n + " to exponent " + l);
        }
        return (int)l2;
    }

    private static BigDecimal CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int n, int n2, int n3, int n4) {
        if (n2 > n4) {
            int n5 = n2 / 2;
            BigDecimal bigDecimal = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n, n5, n3 + n2 - n5, n4);
            BigDecimal bigDecimal2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cArray, n + n5, n2 - n5, n3, n4);
            return bigDecimal.add(bigDecimal2);
        }
        if (n2 == 0) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(cArray, n, n2).scaleByPowerOfTen(n3);
    }
}

