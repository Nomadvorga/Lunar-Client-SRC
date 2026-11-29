/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;
import java.math.BigInteger;
import java.util.NavigableMap;

class COIRICIRIIORIRCORHOHICHOHHHRHO
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final int HCOCORORIRRIHRIHIHCCROOOIHCRIR = 1292782622;
    private static final int OIOCIRHRORICOOOCCIHCRHCCCOIHRH = 646456993;
    private static final int ORHIIOHRIORRCCCCIIROHIOHIIHRHC = 0x20000000;

    COIRICIRIIORIRCORHOHICHOHHHRHO() {
        super();
    }

    public BigInteger parseBigIntegerLiteral(char[] cArray, int n, int n2, int n3) {
        try {
            boolean bl;
            int n4 = n + n2;
            if (n < 0 || n4 < n || n4 > cArray.length || n2 > 1292782622) {
                throw new IllegalArgumentException("offset < 0 or length > str.length");
            }
            int n5 = n;
            char c = cArray[n5];
            boolean bl2 = bl = c == '-';
            if ((bl || c == '+') && (c = COIRICIRIIORIRCORHOHICHOHHHRHO.charAt(cArray, ++n5, n4)) == '\u0000') {
                throw new NumberFormatException("illegal syntax");
            }
            switch (n3) {
                case 10: {
                    return this.parseDecDigits(cArray, n5, n4, bl);
                }
                case 16: {
                    return this.parseHexDigits(cArray, n5, n4, bl);
                }
            }
            return new BigInteger(new String(cArray, n, n2), n3);
        }
        catch (ArithmeticException arithmeticException) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(arithmeticException);
            throw numberFormatException;
        }
    }

    private BigInteger parseDecDigits(char[] cArray, int n, int n2, boolean bl) {
        int n3 = n2 - n;
        if (n3 > 18) {
            return this.parseManyDecDigits(cArray, n, n2, bl);
        }
        int n4 = n + (n3 & 7);
        long l = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseUpTo7Digits(cArray, n, n4);
        boolean bl2 = l >= 0L;
        for (n = n4; n < n2; n += 8) {
            int n5 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigits(cArray, n);
            bl2 &= n5 >= 0;
            l = l * 100000000L + (long)n5;
        }
        if (!bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        return BigInteger.valueOf(bl ? -l : l);
    }

    private BigInteger parseHexDigits(char[] cArray, int n, int n2, boolean bl) {
        char c;
        int n3;
        int n4 = n2 - (n = this.skipZeroes(cArray, n, n2));
        if (n4 <= 0) {
            return BigInteger.ZERO;
        }
        if (n4 > 0x20000000) {
            throw new NumberFormatException("value exceeds limits");
        }
        byte[] byArray = new byte[(n4 + 1 >> 1) + 1];
        int n5 = 1;
        boolean bl2 = false;
        if ((n4 & 1) != 0) {
            n3 = cArray[n++];
            c = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n3];
            byArray[n5++] = (byte)c;
            bl2 = c < '\u0000';
        }
        n3 = n + (n2 - n & 7);
        while (n < n3) {
            c = cArray[n];
            char c2 = cArray[n + 1];
            int n6 = c >= '\u0080' ? -1 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[c];
            int n7 = c2 >= '\u0080' ? -1 : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[c2];
            byArray[n5++] = (byte)(n6 << 4 | n7);
            bl2 |= n6 < 0 || n7 < 0;
            n += 2;
        }
        while (n < n2) {
            long l = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigits(cArray, n);
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.writeIntBE(byArray, n5, (int)l);
            bl2 |= l < 0L;
            n += 8;
            n5 += 4;
        }
        if (bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        BigInteger bigInteger = new BigInteger(byArray);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private BigInteger parseManyDecDigits(char[] cArray, int n, int n2, boolean bl) {
        int n3 = n2 - (n = this.skipZeroes(cArray, n, n2));
        if (n3 > 646456993) {
            throw new NumberFormatException("value exceeds limits");
        }
        NavigableMap<Integer, BigInteger> navigableMap = OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOf10Floor16(n, n2);
        BigInteger bigInteger = ORRHOCCIOCCOHRHRRCRHRCROROCIOI.parseDigitsRecursive(cArray, n, n2, navigableMap);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private int skipZeroes(char[] cArray, int n, int n2) {
        while (n < n2 - 8 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroes(cArray, n)) {
            n += 8;
        }
        while (n < n2 && cArray[n] == '0') {
            ++n;
        }
        return n;
    }
}

