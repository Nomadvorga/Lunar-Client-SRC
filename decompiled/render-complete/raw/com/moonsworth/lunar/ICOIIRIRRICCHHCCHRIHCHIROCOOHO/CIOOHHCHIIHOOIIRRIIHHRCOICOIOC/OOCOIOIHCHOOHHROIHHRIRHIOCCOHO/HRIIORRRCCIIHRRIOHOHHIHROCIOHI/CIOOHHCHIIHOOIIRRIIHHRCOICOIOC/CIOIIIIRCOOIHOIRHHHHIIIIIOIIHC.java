/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    private static int skipWhitespace(CharSequence charSequence, int n, int n2) {
        while (n < n2 && charSequence.charAt(n) <= ' ') {
            ++n;
        }
        return n;
    }

    abstract long nan();

    abstract long negativeInfinity();

    private long parseDecFloatLiteral(CharSequence charSequence, int n, int n2, int n3, boolean bl, boolean bl2) {
        int n4;
        boolean bl3;
        int n5;
        int n6;
        long l = 0L;
        int n7 = n;
        int n8 = -1;
        boolean bl4 = false;
        char c = '\u0000';
        while (n < n3) {
            c = charSequence.charAt(n);
            if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c)) {
                l = 10L * l + (long)c - 48L;
            } else {
                if (c != '.') break;
                bl4 |= n8 >= 0;
                n8 = n;
            }
            ++n;
        }
        int n9 = n;
        if (n8 < 0) {
            n6 = n9 - n7;
            n8 = n9;
            n5 = 0;
        } else {
            n6 = n9 - n7 - 1;
            n5 = n8 - n9 + 1;
        }
        int n10 = 0;
        if ((c | 0x20) == 101) {
            boolean bl5 = bl3 = (c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3)) == '-';
            if (bl3 || c == '+') {
                c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            do {
                if (n10 >= 1024) continue;
                n10 = 10 * n10 + c - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3)));
            if (bl3) {
                n10 = -n10;
            }
            n5 += n10;
        }
        if (c == 'd' | c == 'D' | c == 'f' | c == 'F') {
            ++n;
        }
        n = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.skipWhitespace(charSequence, n, n3);
        if (bl4 || n < n3 || !bl2 && n6 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int n11 = 0;
        if (n6 > 19) {
            l = 0L;
            for (n = n7; n < n9; ++n) {
                c = charSequence.charAt(n);
                if (c == '.') {
                    ++n11;
                    continue;
                }
                if (Long.compareUnsigned(l, 1000000000000000000L) >= 0) break;
                l = 10L * l + (long)c - 48L;
            }
            bl3 = n < n9;
            n4 = n8 - n + n11 + n10;
        } else {
            bl3 = false;
            n4 = 0;
        }
        return this.valueOfFloatLiteral(charSequence, n2, n3, bl, l, n5, bl3, n4);
    }

    public final long CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CharSequence charSequence, int n, int n2) {
        boolean bl;
        boolean bl2;
        int n3 = n + n2;
        if (n < 0 || n3 < n || n3 > charSequence.length() || n2 > 0x7FFFFFFB) {
            throw new IllegalArgumentException("offset < 0 or length > str.length");
        }
        int n4 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.skipWhitespace(charSequence, n, n3);
        if (n4 == n3) {
            throw new NumberFormatException("illegal syntax");
        }
        char c = charSequence.charAt(n4);
        boolean bl3 = bl2 = c == '-';
        if ((bl2 || c == '+') && (c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n4, n3)) == '\u0000') {
            throw new NumberFormatException("illegal syntax");
        }
        if (c >= 'I') {
            return this.parseNaNOrInfinity(charSequence, n4, n3, bl2);
        }
        boolean bl4 = bl = c == '0';
        if (bl && ((c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n4, n3)) == 'x' || c == 'X')) {
            return this.parseHexFloatLiteral(charSequence, n4 + 1, n, n3, bl2);
        }
        return this.parseDecFloatLiteral(charSequence, n4, n, n3, bl2, bl);
    }

    private long parseHexFloatLiteral(CharSequence charSequence, int n, int n2, int n3, boolean bl) {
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
            c = charSequence.charAt(n);
            n5 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.lookupHex(c);
            if (n5 >= 0) {
                l = l << 4 | (long)n5;
            } else {
                long l2;
                if (n5 != -4) break;
                bl4 |= n8 >= 0;
                n8 = n;
                while (n < n3 - 8 && (l2 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigits(charSequence, n + 1)) >= 0L) {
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
            boolean bl6 = bl2 = (c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3)) == '-';
            if (bl2 || c == '+') {
                c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            do {
                if (n9 >= 1024) continue;
                n9 = 10 * n9 + c - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.charAt(charSequence, ++n, n3)));
            if (bl2) {
                n9 = -n9;
            }
            n6 += n9;
        }
        if (c == 'd' | c == 'D' | c == 'f' | c == 'F') {
            ++n;
        }
        n = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.skipWhitespace(charSequence, n, n3);
        if (bl4 || n < n3 || n4 == 0 || !bl3) {
            throw new NumberFormatException("illegal syntax");
        }
        int n10 = 0;
        if (n4 > 16) {
            l = 0L;
            for (n = n7; n < n5; ++n) {
                c = charSequence.charAt(n);
                int n11 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.lookupHex(c);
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
        return this.valueOfHexLiteral(charSequence, n2, n3, bl, l, n6, bl2, (n8 - n + n10) * 4 + n9);
    }

    private long parseNaNOrInfinity(CharSequence charSequence, int n, int n2, boolean bl) {
        if (charSequence.charAt(n) == 'N') {
            if (n + 2 < n2 && charSequence.charAt(n + 1) == 'a' && charSequence.charAt(n + 2) == 'N' && (n = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.skipWhitespace(charSequence, n + 3, n2)) == n2) {
                return this.nan();
            }
        } else if (n + 7 < n2 && charSequence.charAt(n) == 'I' && charSequence.charAt(n + 1) == 'n' && charSequence.charAt(n + 2) == 'f' && charSequence.charAt(n + 3) == 'i' && charSequence.charAt(n + 4) == 'n' && charSequence.charAt(n + 5) == 'i' && charSequence.charAt(n + 6) == 't' && charSequence.charAt(n + 7) == 'y' && (n = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.skipWhitespace(charSequence, n + 8, n2)) == n2) {
            return bl ? this.negativeInfinity() : this.positiveInfinity();
        }
        throw new NumberFormatException("illegal syntax");
    }

    abstract long positiveInfinity();

    abstract long valueOfFloatLiteral(CharSequence var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);

    abstract long valueOfHexLiteral(CharSequence var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);
}

