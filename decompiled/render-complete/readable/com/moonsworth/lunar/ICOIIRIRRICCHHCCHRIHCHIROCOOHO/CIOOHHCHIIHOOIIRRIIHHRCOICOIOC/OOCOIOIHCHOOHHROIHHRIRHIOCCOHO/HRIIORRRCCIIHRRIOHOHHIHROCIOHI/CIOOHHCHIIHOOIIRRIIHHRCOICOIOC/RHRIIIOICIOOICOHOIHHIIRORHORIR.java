/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.NavigableMap;

class RHRIIIOICIOOICOHOIHHIIRORHORIR
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    final static public int HOCRIHIOHHRROIORHROCOOOCRRHCRI = 1292782622;
    private final static int OOOCRCCICHOHRHRCHHIHOROOIOHCCC = 646456993;
    private final static int RCCCCRRIOCRCCCCIRHROIHOORCCHRC = 0x20000000;

    RHRIIIOICIOOICOHOIHHIIRORHORIR() {
        super();
    }

    public BigInteger parseBigIntegerLiteral(byte[] byArray, int n, int n2, int n3) {
        try {
            boolean bl;
            int n4 = n + n2;
            if (n < 0 || n4 < n || n4 > byArray.length || n2 > 1292782622) {
                throw new IllegalArgumentException("offset < 0 or length > str.length");
            }
            int n5 = n;
            byte by = byArray[n5];
            boolean bl2 = bl = by == 45;
            if ((bl || by == 43) && (by = RHRIIIOICIOOICOHOIHHIIRORHORIR.charAt(byArray, ++n5, n4)) == 0) {
                throw new NumberFormatException("illegal syntax");
            }
            switch (n3) {
                case 10: {
                    return this.parseDecDigits(byArray, n5, n4, bl);
                }
                case 16: {
                    return this.parseHexDigits(byArray, n5, n4, bl);
                }
            }
            return new BigInteger(new String(byArray, n, n2, StandardCharsets.ISO_8859_1), n3);
        }
        catch (ArithmeticException arithmeticException) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(arithmeticException);
            throw numberFormatException;
        }
    }

    private BigInteger parseDecDigits(byte[] byArray, int n, int n2, boolean bl) {
        int n3 = n2 - n;
        if (n3 > 18) {
            return this.parseManyDecDigits(byArray, n, n2, bl);
        }
        int n4 = n + (n3 & 7);
        long l = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseUpTo7Digits(byArray, n, n4);
        boolean bl2 = l >= 0L;
        for (n = n4; n < n2; n += 8) {
            int n5 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigitsUtf8(byArray, n);
            bl2 &= n5 >= 0;
            l = l * 100000000L + (long)n5;
        }
        if (!bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        return BigInteger.valueOf(bl ? -l : l);
    }

    private BigInteger parseHexDigits(byte[] byArray, int n, int n2, boolean bl) {
        int n3;
        int n4;
        int n5 = n2 - (n = this.skipZeroes(byArray, n, n2));
        if (n5 <= 0) {
            return BigInteger.ZERO;
        }
        if (n5 > 0x20000000) {
            throw new NumberFormatException("value exceeds limits");
        }
        byte[] byArray2 = new byte[(n5 + 1 >> 1) + 1];
        int n6 = 1;
        boolean bl2 = false;
        if ((n5 & 1) != 0) {
            n3 = (n4 = byArray[n++]) < 0 ? -1 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n4];
            byArray2[n6++] = (byte)n3;
            bl2 = n3 < 0;
        }
        n4 = n + (n2 - n & 7);
        while (n < n4) {
            n3 = byArray[n];
            byte by = byArray[n + 1];
            int n7 = n3 < 0 ? -1 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n3];
            int n8 = by < 0 ? -1 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[by];
            byArray2[n6++] = (byte)(n7 << 4 | n8);
            bl2 |= n7 < 0 || n8 < 0;
            n += 2;
        }
        while (n < n2) {
            long l = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigits(byArray, n);
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.writeIntBE(byArray2, n6, (int)l);
            bl2 |= l < 0L;
            n += 8;
            n6 += 4;
        }
        if (bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        BigInteger bigInteger = new BigInteger(byArray2);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private BigInteger parseManyDecDigits(byte[] byArray, int n, int n2, boolean bl) {
        int n3 = n2 - (n = this.skipZeroes(byArray, n, n2));
        if (n3 > 646456993) {
            throw new NumberFormatException("value exceeds limits");
        }
        NavigableMap<Integer, BigInteger> navigableMap = OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOf10Floor16(n, n2);
        BigInteger bigInteger = HRHHIHCRCCIORIOOIIHROOIIRHIOHH.parseDigitsRecursive(byArray, n, n2, navigableMap);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private int skipZeroes(byte[] byArray, int n, int n2) {
        while (n < n2 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(byArray, n)) {
            n += 8;
        }
        while (n < n2 && byArray[n] == 48) {
            ++n;
        }
        return n;
    }
}

