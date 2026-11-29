/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    private static int skipWhitespace(byte[] byArray, int n, int n2) {
        while (n < n2 && (byArray[n] & 0xFF) <= 32) {
            ++n;
        }
        return n;
    }

    abstract long nan();

    abstract long negativeInfinity();

    private long parseDecFloatLiteral(byte[] byArray, int n, int n2, int n3, boolean bl, boolean bl2) {
        int n4;
        boolean bl3;
        int n5;
        int n6;
        long l = 0L;
        int n7 = n;
        int n8 = -1;
        boolean bl4 = false;
        byte by = 0;
        while (n < n3) {
            by = byArray[n];
            if (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by)) {
                l = 10L * l + (long)by - 48L;
            } else {
                if (by != 46) break;
                bl4 |= n8 >= 0;
                n8 = n;
                while (n < n3 - 4 && (n6 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigits(byArray, n + 1)) >= 0) {
                    l = 10000L * l + (long)n6;
                    n += 4;
                }
            }
            ++n;
        }
        int n9 = n;
        if (n8 < 0) {
            n6 = n - n7;
            n8 = n;
            n5 = 0;
        } else {
            n6 = n - n7 - 1;
            n5 = n8 - n + 1;
        }
        int n10 = 0;
        if ((by | 0x20) == 101) {
            boolean bl5 = bl3 = (by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3)) == 45;
            if (bl3 || by == 43) {
                by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by);
            do {
                if (n10 >= 1024) continue;
                n10 = 10 * n10 + by - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3)));
            if (bl3) {
                n10 = -n10;
            }
            n5 += n10;
        }
        if (by == 100 | by == 68 | by == 102 | by == 70) {
            ++n;
        }
        n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.skipWhitespace(byArray, n, n3);
        if (bl4 || n < n3 || !bl2 && n6 == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        int n11 = 0;
        if (n6 > 19) {
            l = 0L;
            for (n = n7; n < n9; ++n) {
                by = byArray[n];
                if (by == 46) {
                    ++n11;
                    continue;
                }
                if (Long.compareUnsigned(l, 1000000000000000000L) >= 0) break;
                l = 10L * l + (long)by - 48L;
            }
            bl3 = n < n9;
            n4 = n8 - n + n11 + n10;
        } else {
            bl3 = false;
            n4 = 0;
        }
        return this.valueOfFloatLiteral(byArray, n2, n3, bl, l, n5, bl3, n4);
    }

    public long parseFloatingPointLiteral(byte[] byArray, int n, int n2) {
        boolean bl;
        boolean bl2;
        int n3 = n + n2;
        if (n < 0 || n3 < n || n3 > byArray.length || n2 > 0x7FFFFFFB) {
            throw new IllegalArgumentException("offset < 0 or length > str.length");
        }
        int n4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.skipWhitespace(byArray, n, n3);
        if (n4 == n3) {
            throw new NumberFormatException("illegal syntax");
        }
        byte by = byArray[n4];
        boolean bl3 = bl2 = by == 45;
        if ((bl2 || by == 43) && (by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n4, n3)) == 0) {
            throw new NumberFormatException("illegal syntax");
        }
        if (by >= 73) {
            return this.parseNaNOrInfinity(byArray, n4, n3, bl2);
        }
        boolean bl4 = bl = by == 48;
        if (bl && ((by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n4, n3)) == 120 || by == 88)) {
            return this.parseHexFloatingPointLiteral(byArray, n4 + 1, n, n3, bl2);
        }
        return this.parseDecFloatLiteral(byArray, n4, n, n3, bl2, bl);
    }

    private long parseHexFloatingPointLiteral(byte[] byArray, int n, int n2, int n3, boolean bl) {
        boolean bl2;
        boolean bl3;
        int n4;
        int n5;
        long l = 0L;
        int n6 = 0;
        int n7 = n;
        int n8 = -1;
        boolean bl4 = false;
        byte by = 0;
        while (n < n3) {
            by = byArray[n];
            n5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lookupHex(by);
            if (n5 >= 0) {
                l = l << 4 | (long)n5;
            } else {
                if (n5 != -4) break;
                bl4 |= n8 >= 0;
                n8 = n;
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
        boolean bl5 = bl3 = (by | 0x20) == 112;
        if (bl3) {
            boolean bl6 = bl2 = (by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3)) == 45;
            if (bl2 || by == 43) {
                by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3);
            }
            bl4 |= !CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by);
            do {
                if (n9 >= 1024) continue;
                n9 = 10 * n9 + by - 48;
            } while (CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.charAt(byArray, ++n, n3)));
            if (bl2) {
                n9 = -n9;
            }
            n6 += n9;
        }
        if (by == 100 | by == 68 | by == 102 | by == 70) {
            ++n;
        }
        n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.skipWhitespace(byArray, n, n3);
        if (bl4 || n < n3 || n4 == 0 || !bl3) {
            throw new NumberFormatException("illegal syntax");
        }
        int n10 = 0;
        if (n4 > 16) {
            l = 0L;
            for (n = n7; n < n5; ++n) {
                by = byArray[n];
                int n11 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.lookupHex(by);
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
        return this.valueOfHexLiteral(byArray, n2, n3, bl, l, n6, bl2, (n8 - n + n10) * 4 + n9);
    }

    private long parseNaNOrInfinity(byte[] byArray, int n, int n2, boolean bl) {
        if (byArray[n] == 78) {
            if (n + 2 < n2 && byArray[n + 1] == 97 && byArray[n + 2] == 78 && (n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.skipWhitespace(byArray, n + 3, n2)) == n2) {
                return this.nan();
            }
        } else if (n + 7 < n2 && CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongLE(byArray, n) == 8751735898823355977L && (n = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.skipWhitespace(byArray, n + 8, n2)) == n2) {
            return bl ? this.negativeInfinity() : this.positiveInfinity();
        }
        throw new NumberFormatException("illegal syntax");
    }

    abstract long positiveInfinity();

    abstract long valueOfFloatLiteral(byte[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);

    abstract long valueOfHexLiteral(byte[] var1, int var2, int var3, boolean var4, long var5, int var7, boolean var8, int var9);
}

