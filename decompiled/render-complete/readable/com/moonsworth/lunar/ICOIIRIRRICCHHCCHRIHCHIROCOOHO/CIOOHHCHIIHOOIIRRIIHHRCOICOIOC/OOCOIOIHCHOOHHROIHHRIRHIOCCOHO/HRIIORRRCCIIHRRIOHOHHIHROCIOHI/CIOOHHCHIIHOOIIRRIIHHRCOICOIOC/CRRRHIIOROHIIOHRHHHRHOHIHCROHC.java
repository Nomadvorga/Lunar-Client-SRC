/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

abstract class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final static boolean RICCIORCIOCCOICIIHRHCOIHCIIIOH = true;

    CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    private static int skipWhitespace(char[] cArray, int n, int n2) {
        while (n < n2 && cArray[n] <= ' ') {
            ++n;
        }
        return n;
    }

    abstract long nan();

    abstract long negativeInfinity();

    private long parseDecFloatLiteral(char[] cArray, int n, int n2, int n3, boolean bl, boolean bl2) {
        int n4;
        boolean bl3;
        int n5;
        int n6;
        long l = 0L;
        int n7 = n;
        int n8 = -1;
        boolean bl4 = false;
        char c = '\u0000';
        int n9 = Math.min(n3 - 4, 0x40000000);
        while (n < n3) {
            c = cArray[n];
            if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c)) {
                l = 10L * l + (long)c - 48L;
            } else {
                if (c != '.') break;
                bl4 |= n8 >= 0;
                n8 = n;
                while (n < n9 && (n6 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigits(cArray, n + 1)) >= 0) {
                    l = 10000L * l + (long)n6;
                    n += 4;
                }
            }
            ++n;
        }
        int n10 = n;
        if (n8 < 0) {
            n6 = n10 - n7;
            n8 = n10;
            n5 = 0;
        } else {
            n6 = n10 - n7 - 1;
            n5 = n8 - n10 + 1;
        }
        int n11 = 0;
        if ((c | 0x20) == 101) {
            boolean bl5 = bl3 = (c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3)) == '-';
            if (bl3 || c == '+') {
                c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            do {
                if (n11 >= 1024) continue;
                n11 = 10 * n11 + c - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3)));
            if (bl3) {
                n11 = -n11;
            }
            n5 += n11;
        }
        if (c == 'd' | c == 'D' | c == 'f' | c == 'F') {
            ++n;
        }
        n = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.skipWhitespace(cArray, n, n3);
        if (bl4 || n < n3 || !bl2 && n6 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int n12 = 0;
        if (n6 > 19) {
            l = 0L;
            for (n = n7; n < n10; ++n) {
                c = cArray[n];
                if (c == '.') {
                    ++n12;
                    continue;
                }
                if (Long.compareUnsigned(l, 1000000000000000000L) >= 0) break;
                l = 10L * l + (long)c - 48L;
            }
            bl3 = n < n10;
            n4 = n8 - n + n12 + n11;
        } else {
            bl3 = false;
            n4 = 0;
        }
        return this.valueOfFloatLiteral(cArray, n2, n3, bl, l, n5, bl3, n4);
    }

    public long parseFloatingPointLiteral(char[] cArray, int n, int n2) {
        boolean bl;
        boolean bl2;
        int n3 = n + n2;
        if (n < 0 || n3 < n || n3 > cArray.length || n2 > 0x7FFFFFFB) {
            throw new IllegalArgumentException("offset < 0 or length > str.length");
        }
        int n4 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.skipWhitespace(cArray, n, n3);
        if (n4 == n3) {
            throw new NumberFormatException("illegal syntax");
        }
        char c = cArray[n4];
        boolean bl3 = bl2 = c == '-';
        if ((bl2 || c == '+') && (c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n4, n3)) == '\u0000') {
            throw new NumberFormatException("illegal syntax");
        }
        if (c >= 'I') {
            return this.parseNaNOrInfinity(cArray, n4, n3, bl2);
        }
        boolean bl4 = bl = c == '0';
        if (bl && ((c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n4, n3)) == 'x' || c == 'X')) {
            return this.parseHexFloatLiteral(cArray, n4 + 1, n, n3, bl2);
        }
        return this.parseDecFloatLiteral(cArray, n4, n, n3, bl2, bl);
    }

    private long parseHexFloatLiteral(char[] cArray, int n, int n2, int n3, boolean bl) {
        boolean bl2;
        boolean bl3;
        int n4;
        int n5;
        long l = 0L;
        int n6 = 0;
        int n7 = n;
        int n8 = -1;
        boolean bl4 = false;
        char c = '\u0000';
        while (n < n3) {
            c = cArray[n];
            n5 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.lookupHex(c);
            if (n5 >= 0) {
                l = l << 4 | (long)n5;
            } else {
                long l2;
                if (n5 != -4) break;
                bl4 |= n8 >= 0;
                n8 = n;
                while (n < n3 - 8 && (l2 = this.tryToParseEightHexDigits(cArray, n + 1)) >= 0L) {
                    l = (l << 32) + l2;
                    n += 8;
                }
            }
            ++n;
        }
        n5 = n;
        if (n8 < 0) {
            n4 = n5 - n7;
            n8 = n5;
        } else {
            n4 = n5 - n7 - 1;
            n6 = Math.min(n8 - n + 1, 1024) * 4;
        }
        int n9 = 0;
        boolean bl5 = bl3 = (c | 0x20) == 112;
        if (bl3) {
            boolean bl6 = bl2 = (c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3)) == '-';
            if (bl2 || c == '+') {
                c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            do {
                if (n9 >= 1024) continue;
                n9 = 10 * n9 + c - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.charAt(cArray, ++n, n3)));
            if (bl2) {
                n9 = -n9;
            }
            n6 += n9;
        }
        if (c == 'd' | c == 'D' | c == 'f' | c == 'F') {
            ++n;
        }
        n = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.skipWhitespace(cArray, n, n3);
        if (bl4 || n < n3 || n4 == 0 || !bl3) {
            throw new NumberFormatException("illegal syntax");
        }
        int n10 = 0;
        if (n4 > 16) {
            l = 0L;
            for (n = n7; n < n5; ++n) {
                c = cArray[n];
                int n11 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.lookupHex(c);
                if (n11 >= 0) {
                    if (Long.compareUnsigned(l, 1000000000000000000L) >= 0) break;
                    l = l << 4 | (long)n11;
                    continue;
                }
                ++n10;
            }
            bl2 = n < n5;
        } else {
            bl2 = false;
        }
        return this.valueOfHexLiteral(cArray, n2, n3, bl, l, n6, bl2, (n8 - n + n10) * 4 + n9);
    }

    private long parseNaNOrInfinity(char[] cArray, int n, int n2, boolean bl) {
        if (cArray[n] == 'N') {
            if (n + 2 < n2 && cArray[n + 1] == 'a' && cArray[n + 2] == 'N' && (n = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.skipWhitespace(cArray, n + 3, n2)) == n2) {
                return this.nan();
            }
        } else if (n + 7 < n2 && cArray[n] == 'I' && cArray[n + 1] == 'n' && cArray[n + 2] == 'f' && cArray[n + 3] == 'i' && cArray[n + 4] == 'n' && cArray[n + 5] == 'i' && cArray[n + 6] == 't' && cArray[n + 7] == 'y' && (n = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.skipWhitespace(cArray, n + 8, n2)) == n2) {
            return bl ? this.negativeInfinity() : this.positiveInfinity();
        }
        throw new NumberFormatException("illegal syntax");
    }

    abstract long positiveInfinity();

    private long tryToParseEightHexDigits(char[] cArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigits(cArray, n);
    }

    abstract long valueOfFloatLiteral(char[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);

    abstract long valueOfHexLiteral(char[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);
}

