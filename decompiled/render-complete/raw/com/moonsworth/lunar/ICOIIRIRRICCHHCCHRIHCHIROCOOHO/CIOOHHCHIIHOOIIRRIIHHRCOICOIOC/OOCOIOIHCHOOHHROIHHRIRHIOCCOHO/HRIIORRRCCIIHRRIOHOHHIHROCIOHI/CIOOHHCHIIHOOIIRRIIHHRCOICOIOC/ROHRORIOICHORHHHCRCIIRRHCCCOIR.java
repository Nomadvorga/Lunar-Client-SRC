/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.NavigableMap;

final class ROHRORIOICHORHHHCRCIIRRHCCCOIR
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final int HRHORCOHCIICOICORHHCHHHRRCIOCR = 1292782635;
    private static final int OORRCIOHIORRHHOCIOOIIRIROCHHRC = 32;
    private static final int COICCOHHICRHCCOHHICCCHCROIIIHI = 1292782621;
    private static final long OIIROROIIICIOCIRRRRCRHOICIORHI = Integer.MAX_VALUE;

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
    }

    public BigDecimal parseBigDecimalString(CharSequence charSequence, int n, int n2) {
        try {
            int n3;
            long l;
            int n4;
            boolean bl;
            int n5;
            if (n2 >= 32) {
                return this.parseBigDecimalStringWithManyDigits(charSequence, n, n2);
            }
            long l2 = 0L;
            int n6 = -1;
            int n7 = n + n2;
            char c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, n5, n7);
            boolean bl2 = false;
            boolean bl3 = bl = c == '-';
            if ((bl || c == '+') && (c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n7)) == '\u0000') {
                throw new NumberFormatException("illegal syntax");
            }
            int n8 = n5;
            for (n5 = n; n5 < n7; ++n5) {
                c = charSequence.charAt(n5);
                if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c)) {
                    l2 = 10L * l2 + (long)c - 48L;
                    continue;
                }
                if (c != '.') break;
                bl2 |= n6 >= 0;
                n6 = n5;
                while (n5 < n7 - 4 && (n4 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigits(charSequence, n5 + 1)) >= 0) {
                    l2 = 10000L * l2 + (long)n4;
                    n5 += 4;
                }
            }
            int n9 = n5;
            if (n6 < 0) {
                n4 = n9 - n8;
                n6 = n9;
                l = 0L;
            } else {
                n4 = n9 - n8 - 1;
                l = n6 - n9 + 1;
            }
            long l3 = 0L;
            if ((c | 0x20) == 101) {
                boolean bl4;
                n3 = n5++;
                c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, n5, n7);
                boolean bl5 = bl4 = c == '-';
                if (bl4 || c == '+') {
                    c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n7);
                }
                bl2 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
                do {
                    if (l3 >= Integer.MAX_VALUE) continue;
                    l3 = 10L * l3 + (long)c - 48L;
                } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n7)));
                if (bl4) {
                    l3 = -l3;
                }
                l += l3;
            } else {
                n3 = n7;
            }
            if (bl2 || n5 < n7 || n4 == 0 || n4 > 1292782621) {
                throw new NumberFormatException("illegal syntax");
            }
            if (l <= Integer.MIN_VALUE || l > Integer.MAX_VALUE) {
                throw new NumberFormatException("value exceeds limits");
            }
            if (n4 <= 18) {
                return new BigDecimal(bl ? -l2 : l2).scaleByPowerOfTen((int)l);
            }
            return this.valueOfBigDecimalString(charSequence, n8, n6, n6 + 1, n3, bl, (int)l);
        }
        catch (ArithmeticException arithmeticException) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(arithmeticException);
            throw numberFormatException;
        }
    }

    BigDecimal parseBigDecimalStringWithManyDigits(CharSequence charSequence, int n, int n2) {
        int n3;
        long l;
        int n4;
        boolean bl;
        int n5;
        if (n2 > 1292782635) {
            throw new NumberFormatException("illegal syntax");
        }
        int n6 = -1;
        int n7 = -1;
        int n8 = n + n2;
        char c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, n5, n8);
        boolean bl2 = false;
        boolean bl3 = bl = c == '-';
        if ((bl || c == '+') && (c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n8)) == '\u0000') {
            throw new NumberFormatException("illegal syntax");
        }
        int n9 = n5;
        for (n5 = n; n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(charSequence, n5); n5 += 8) {
        }
        while (n5 < n8 && charSequence.charAt(n5) == '0') {
            ++n5;
        }
        int n10 = n5;
        while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigits(charSequence, n5)) {
            n5 += 8;
        }
        while (n5 < n8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = charSequence.charAt(n5))) {
            ++n5;
        }
        if (c == '.') {
            n6 = n5++;
            while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(charSequence, n5)) {
                n5 += 8;
            }
            while (n5 < n8 && charSequence.charAt(n5) == '0') {
                ++n5;
            }
            n7 = n5;
            while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigits(charSequence, n5)) {
                n5 += 8;
            }
            while (n5 < n8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = charSequence.charAt(n5))) {
                ++n5;
            }
        }
        int n11 = n5;
        if (n6 < 0) {
            n4 = n11 - n10;
            n6 = n11;
            n7 = n11;
            l = 0L;
        } else {
            n4 = n10 == n6 ? n11 - n7 : n11 - n10 - 1;
            l = n6 - n11 + 1;
        }
        long l2 = 0L;
        if ((c | 0x20) == 101) {
            boolean bl4;
            n3 = n5++;
            c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, n5, n8);
            boolean bl5 = bl4 = c == '-';
            if (bl4 || c == '+') {
                c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n8);
            }
            boolean bl6 = bl2 = !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            do {
                if (l2 >= Integer.MAX_VALUE) continue;
                l2 = 10L * l2 + (long)c - 48L;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = ROHRORIOICHORHHHCRCIIRRHCCCOIR.charAt(charSequence, ++n5, n8)));
            if (bl4) {
                l2 = -l2;
            }
            l += l2;
        } else {
            n3 = n8;
        }
        if (bl2 || n5 < n8) {
            throw new NumberFormatException("illegal syntax");
        }
        if (n3 - n9 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (l < Integer.MIN_VALUE || l > Integer.MAX_VALUE || n4 > 1292782621) {
            throw new NumberFormatException("value exceeds limits");
        }
        return this.valueOfBigDecimalString(charSequence, n10, n6, n7, n3, bl, (int)l);
    }

    private BigDecimal valueOfBigDecimalString(CharSequence charSequence, int n, int n2, int n3, int n4, boolean bl, int n5) {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        int n6 = n4 - n2 - 1;
        int n7 = n4 - n3;
        int n8 = n2 - n;
        NavigableMap<Integer, BigInteger> navigableMap = null;
        if (n8 > 0) {
            if (n8 > 400) {
                navigableMap = OHICCRROROHOORIOHHOIHIHHIRCOHC.createPowersOfTenFloor16Map();
                OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOfNFloor16Recursive(navigableMap, n, n2);
                bigInteger2 = CORCRIRHROCICICHRHCIRCIHRHCIIO.parseDigitsRecursive(charSequence, n, n2, navigableMap);
            } else {
                bigInteger2 = CORCRIRHROCICICHRHCIRCIHRHCIIO.parseDigitsRecursive(charSequence, n, n2, null);
            }
        } else {
            bigInteger2 = BigInteger.ZERO;
        }
        if (n6 > 0) {
            BigInteger bigInteger3;
            if (n7 > 400) {
                if (navigableMap == null) {
                    navigableMap = OHICCRROROHOORIOHHOIHIHHIRCOHC.createPowersOfTenFloor16Map();
                }
                OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOfNFloor16Recursive(navigableMap, n3, n4);
                bigInteger3 = CORCRIRHROCICICHRHCIRCIHRHCIIO.parseDigitsRecursive(charSequence, n3, n4, navigableMap);
            } else {
                bigInteger3 = CORCRIRHROCICICHRHCIRCIHRHCIIO.parseDigitsRecursive(charSequence, n3, n4, null);
            }
            if (bigInteger2.signum() == 0) {
                bigInteger = bigInteger3;
            } else {
                BigInteger bigInteger4 = OHICCRROROHOORIOHHOIHIHHIRCOHC.computePowerOfTen(navigableMap, n6);
                bigInteger = OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.multiply(bigInteger2, bigInteger4).add(bigInteger3);
            }
        } else {
            bigInteger = bigInteger2;
        }
        return new BigDecimal(bl ? bigInteger.negate() : bigInteger, -n5);
    }
}

