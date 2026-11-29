/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.NavigableMap;

final class COCIOCRRHIIRIROIHICIROOIIHCHIR
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final int IHOOCOHIOCCIHRHRHRHOHOOOCICIRO = 1292782635;
    public static final int HRCORHCRORCOHOCHCOIIRICOHCCICI = 32;
    private static final long RIHCIRIRICORIHRRICICRIOHOIIIHC = Integer.MAX_VALUE;
    private static final int CHCRRHRHHROCHHOICOCOIRCHCHHCCO = 1292782621;

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public BigDecimal parseBigDecimalString(byte[] byArray, int n, int n2) {
        try {
            int n3;
            long l;
            int n4;
            boolean bl;
            int n5;
            if (n2 >= 32) {
                return this.parseBigDecimalStringWithManyDigits(byArray, n, n2);
            }
            long l2 = 0L;
            int n6 = -1;
            int n7 = n + n2;
            byte by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, n5, n7);
            boolean bl2 = false;
            boolean bl3 = bl = by == 45;
            if ((bl || by == 43) && (by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n7)) == 0) {
                throw new NumberFormatException("illegal syntax");
            }
            int n8 = n5;
            for (n5 = n; n5 < n7; ++n5) {
                by = byArray[n5];
                if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by)) {
                    l2 = 10L * l2 + (long)by - 48L;
                    continue;
                }
                if (by != 46) break;
                bl2 |= n6 >= 0;
                n6 = n5;
                while (n5 < n7 - 4 && (n4 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigits(byArray, n5 + 1)) >= 0) {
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
            if ((by | 0x20) == 101) {
                boolean bl4;
                n3 = n5++;
                by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, n5, n7);
                boolean bl5 = bl4 = by == 45;
                if (bl4 || by == 43) {
                    by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n7);
                }
                bl2 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by);
                do {
                    if (l3 >= Integer.MAX_VALUE) continue;
                    l3 = 10L * l3 + (long)by - 48L;
                } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n7)));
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
            return this.valueOfBigDecimalString(byArray, n8, n6, n6 + 1, n3, bl, (int)l);
        }
        catch (ArithmeticException arithmeticException) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(arithmeticException);
            throw numberFormatException;
        }
    }

    BigDecimal parseBigDecimalStringWithManyDigits(byte[] byArray, int n, int n2) {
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
        byte by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, n5, n8);
        boolean bl2 = false;
        boolean bl3 = bl = by == 45;
        if ((bl || by == 43) && (by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n8)) == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int n9 = n5;
        for (n5 = n; n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(byArray, n5); n5 += 8) {
        }
        while (n5 < n8 && byArray[n5] == 48) {
            ++n5;
        }
        int n10 = n5;
        while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigits(byArray, n5)) {
            n5 += 8;
        }
        while (n5 < n8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = byArray[n5])) {
            ++n5;
        }
        if (by == 46) {
            n6 = n5++;
            while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(byArray, n5)) {
                n5 += 8;
            }
            while (n5 < n8 && byArray[n5] == 48) {
                ++n5;
            }
            n7 = n5;
            while (n5 < n8 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigits(byArray, n5)) {
                n5 += 8;
            }
            while (n5 < n8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = byArray[n5])) {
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
        if ((by | 0x20) == 101) {
            boolean bl4;
            n3 = n5++;
            by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, n5, n8);
            boolean bl5 = bl4 = by == 45;
            if (bl4 || by == 43) {
                by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n8);
            }
            boolean bl6 = bl2 = !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by);
            do {
                if (l2 >= Integer.MAX_VALUE) continue;
                l2 = 10L * l2 + (long)by - 48L;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = COCIOCRRHIIRIROIHICIROOIIHCHIR.charAt(byArray, ++n5, n8)));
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
        return this.valueOfBigDecimalString(byArray, n10, n6, n7, n3, bl, (int)l);
    }

    private BigDecimal valueOfBigDecimalString(byte[] byArray, int n, int n2, int n3, int n4, boolean bl, int n5) {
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
                bigInteger2 = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.parseDigitsRecursive(byArray, n, n2, navigableMap);
            } else {
                bigInteger2 = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.parseDigitsRecursive(byArray, n, n2, null);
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
                bigInteger3 = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.parseDigitsRecursive(byArray, n3, n4, navigableMap);
            } else {
                bigInteger3 = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.parseDigitsRecursive(byArray, n3, n4, null);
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

