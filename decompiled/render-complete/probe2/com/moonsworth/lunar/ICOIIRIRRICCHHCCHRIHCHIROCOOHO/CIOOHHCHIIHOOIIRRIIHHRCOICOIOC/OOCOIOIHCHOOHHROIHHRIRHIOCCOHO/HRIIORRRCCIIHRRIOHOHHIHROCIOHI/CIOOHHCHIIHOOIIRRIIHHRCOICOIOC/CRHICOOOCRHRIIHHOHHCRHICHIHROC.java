/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.math.BigInteger;
import java.util.NavigableMap;

class CRHICOOOCRHRIIHHOHHCRHICHIHROC
extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final int OCOHOCHCIRIICOHHOOICRCHIHCRHIC = 1292782622;
    private static final int ORIHORHOHHICOIHCOIICCRROHCOICC = 646456993;
    private static final int OCICRIIICROHHHCIRROHIROHHHHCRH = 0x20000000;

    CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super();
    }

    public BigInteger parseBigIntegerLiteral(CharSequence charSequence, int n, int n2, int n3) {
        try {
            boolean bl;
            int n4 = n + n2;
            if (n < 0 || n4 < n || n4 > charSequence.length() || n2 > 1292782622) {
                throw new IllegalArgumentException("offset < 0 or length > str.length");
            }
            int n5 = n;
            char c = charSequence.charAt(n5);
            boolean bl2 = bl = c == '-';
            if ((bl || c == '+') && (c = CRHICOOOCRHRIIHHOHHCRHICHIHROC.charAt(charSequence, ++n5, n4)) == '\u0000') {
                throw new NumberFormatException("illegal syntax");
            }
            switch (n3) {
                case 10: {
                    return this.parseDecDigits(charSequence, n5, n4, bl);
                }
                case 16: {
                    return this.parseHexDigits(charSequence, n5, n4, bl);
                }
            }
            return new BigInteger(charSequence.subSequence(n, n2).toString(), n3);
        }
        catch (ArithmeticException arithmeticException) {
            NumberFormatException numberFormatException = new NumberFormatException("value exceeds limits");
            numberFormatException.initCause(arithmeticException);
            throw numberFormatException;
        }
    }

    private BigInteger parseDecDigits(CharSequence charSequence, int n, int n2, boolean bl) {
        int n3 = n2 - n;
        if (n3 > 18) {
            return this.parseManyDecDigits(charSequence, n, n2, bl);
        }
        int n4 = n + (n3 & 7);
        long l = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseUpTo7Digits(charSequence, n, n4);
        boolean bl2 = l >= 0L;
        for (n = n4; n < n2; n += 8) {
            int n5 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigits(charSequence, n);
            bl2 &= n5 >= 0;
            l = l * 100000000L + (long)n5;
        }
        if (!bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        return BigInteger.valueOf(bl ? -l : l);
    }

    private BigInteger parseHexDigits(CharSequence charSequence, int n, int n2, boolean bl) {
        int n3;
        int n4 = n2 - (n = this.skipZeroes(charSequence, n, n2));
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
            n3 = charSequence.charAt(n++);
            int c = CRHICOOOCRHRIIHHOHHCRHICHIHROC.lookupHex((char)n3);
            byArray[n5++] = (byte)c;
            bl2 = c < 0;
        }
        n3 = n + (n2 - n & 7);
        while (n < n3) {
            char l = charSequence.charAt(n);
            char c = charSequence.charAt(n + 1);
            int n6 = CRHICOOOCRHRIIHHOHHCRHICHIHROC.lookupHex(l);
            int n7 = CRHICOOOCRHRIIHHOHHCRHICHIHROC.lookupHex(c);
            byArray[n5++] = (byte)(n6 << 4 | n7);
            bl2 |= n7 < 0 || n6 < 0;
            n += 2;
        }
        while (n < n2) {
            long bigInteger = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigits(charSequence, n);
            CRIHCRIRROOHHOHCCHOCIICHHIRRHR.writeIntBE(byArray, n5, (int)bigInteger);
            bl2 |= bigInteger < 0L;
            n += 8;
            n5 += 4;
        }
        if (bl2) {
            throw new NumberFormatException("illegal syntax");
        }
        BigInteger bigInteger = new BigInteger(byArray);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private BigInteger parseManyDecDigits(CharSequence charSequence, int n, int n2, boolean bl) {
        int n3 = n2 - (n = this.skipZeroes(charSequence, n, n2));
        if (n3 > 646456993) {
            throw new NumberFormatException("value exceeds limits");
        }
        NavigableMap<Integer, BigInteger> navigableMap = OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOf10Floor16(n, n2);
        BigInteger bigInteger = CORCRIRHROCICICHRHCIRCIHRHCIIO.parseDigitsRecursive(charSequence, n, n2, navigableMap);
        return bl ? bigInteger.negate() : bigInteger;
    }

    private int skipZeroes(CharSequence charSequence, int n, int n2) {
        while (n < n2 && charSequence.charAt(n) == '0') {
            ++n;
        }
        return n;
    }
}

