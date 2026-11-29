/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

class CRIHCRIRROOHHOHCCHOCIICHHIRRHR {
    CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
        super();
    }

    protected static boolean isDigit(char c) {
        return (char)(c - 48) < '\n';
    }

    protected static boolean isDigit(byte by) {
        return (char)(by - 48) < '\n';
    }

    public static boolean isEightDigits(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigitsUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongLE(byArray, n));
    }

    public static boolean isEightDigits(char[] cArray, int n) {
        long l = (long)cArray[n] | (long)cArray[n + 1] << 16 | (long)cArray[n + 2] << 32 | (long)cArray[n + 3] << 48;
        long l2 = (long)cArray[n + 4] | (long)cArray[n + 5] << 16 | (long)cArray[n + 6] << 32 | (long)cArray[n + 7] << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightDigitsUtf16(l, l2);
    }

    public static boolean isEightDigits(CharSequence charSequence, int n) {
        boolean bl = true;
        for (int i = 0; i < 8; ++i) {
            char c = charSequence.charAt(i + n);
            bl &= CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
        }
        return bl;
    }

    public static boolean isEightDigitsUtf16(long l, long l2) {
        long l3 = l - 0x30003000300030L;
        long l4 = l + 0x46004600460046L | l3;
        long l5 = l2 - 0x30003000300030L;
        long l6 = l2 + 0x46004600460046L | l5;
        return ((l4 | l6) & 0xFF80FF80FF80FF80L) == 0L;
    }

    public static boolean isEightDigitsUtf8(long l) {
        long l2 = l - 0x3030303030303030L;
        long l3 = (l + 0x4646464646464646L | l2) & 0x8080808080808080L;
        return l3 == 0L;
    }

    public static boolean isEightZeroes(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroesUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongLE(byArray, n));
    }

    public static boolean isEightZeroes(CharSequence charSequence, int n) {
        boolean bl = true;
        for (int i = 0; i < 8; ++i) {
            bl &= '0' == charSequence.charAt(i + n);
        }
        return bl;
    }

    public static boolean isEightZeroes(char[] cArray, int n) {
        long l = (long)cArray[n] | (long)cArray[n + 1] << 16 | (long)cArray[n + 2] << 32 | (long)cArray[n + 3] << 48;
        long l2 = (long)cArray[n + 4] | (long)cArray[n + 5] << 16 | (long)cArray[n + 6] << 32 | (long)cArray[n + 7] << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isEightZeroesUtf16(l, l2);
    }

    public static boolean isEightZeroesUtf16(long l, long l2) {
        return l == 0x30003000300030L && l2 == 0x30003000300030L;
    }

    public static boolean isEightZeroesUtf8(long l) {
        return l == 0x3030303030303030L;
    }

    public static int parseEightDigitsUtf16(long l, long l2) {
        long l3 = l - 0x30003000300030L;
        long l4 = l2 - 0x30003000300030L;
        return (int)(l4 * 281475406208040961L >>> 48) + (int)(l3 * 281475406208040961L >>> 48) * 10000;
    }

    public static int readIntBE(byte[] byArray, int n) {
        return (byArray[n] & 0xFF) << 24 | (byArray[n + 1] & 0xFF) << 16 | (byArray[n + 2] & 0xFF) << 8 | byArray[n + 3] & 0xFF;
    }

    public static int readIntLE(byte[] byArray, int n) {
        return (byArray[n + 3] & 0xFF) << 24 | (byArray[n + 2] & 0xFF) << 16 | (byArray[n + 1] & 0xFF) << 8 | byArray[n] & 0xFF;
    }

    public static long readLongBE(byte[] byArray, int n) {
        return ((long)byArray[n] & 0xFFL) << 56 | ((long)byArray[n + 1] & 0xFFL) << 48 | ((long)byArray[n + 2] & 0xFFL) << 40 | ((long)byArray[n + 3] & 0xFFL) << 32 | ((long)byArray[n + 4] & 0xFFL) << 24 | ((long)byArray[n + 5] & 0xFFL) << 16 | ((long)byArray[n + 6] & 0xFFL) << 8 | (long)byArray[n + 7] & 0xFFL;
    }

    public static long readLongLE(byte[] byArray, int n) {
        return ((long)byArray[n + 7] & 0xFFL) << 56 | ((long)byArray[n + 6] & 0xFFL) << 48 | ((long)byArray[n + 5] & 0xFFL) << 40 | ((long)byArray[n + 4] & 0xFFL) << 32 | ((long)byArray[n + 3] & 0xFFL) << 24 | ((long)byArray[n + 2] & 0xFFL) << 16 | ((long)byArray[n + 1] & 0xFFL) << 8 | (long)byArray[n] & 0xFFL;
    }

    public static int tryToParseEightDigits(char[] cArray, int n) {
        long l = (long)cArray[n] | (long)cArray[n + 1] << 16 | (long)cArray[n + 2] << 32 | (long)cArray[n + 3] << 48;
        long l2 = (long)cArray[n + 4] | (long)cArray[n + 5] << 16 | (long)cArray[n + 6] << 32 | (long)cArray[n + 7] << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigitsUtf16(l, l2);
    }

    public static int tryToParseEightDigits(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigitsUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongLE(byArray, n));
    }

    public static int tryToParseEightDigits(CharSequence charSequence, int n) {
        long l = (long)charSequence.charAt(n) | (long)charSequence.charAt(n + 1) << 16 | (long)charSequence.charAt(n + 2) << 32 | (long)charSequence.charAt(n + 3) << 48;
        long l2 = (long)charSequence.charAt(n + 4) | (long)charSequence.charAt(n + 5) << 16 | (long)charSequence.charAt(n + 6) << 32 | (long)charSequence.charAt(n + 7) << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigitsUtf16(l, l2);
    }

    public static int tryToParseEightDigitsUtf16(long l, long l2) {
        long l3 = l - 0x30003000300030L;
        long l4 = l + 0x46004600460046L | l3;
        long l5 = l2 - 0x30003000300030L;
        long l6 = l2 + 0x46004600460046L | l5;
        if (((l4 | l6) & 0xFF80FF80FF80FF80L) != 0L) {
            return -1;
        }
        return (int)(l5 * 281475406208040961L >>> 48) + (int)(l3 * 281475406208040961L >>> 48) * 10000;
    }

    public static int tryToParseEightDigitsUtf8(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightDigitsUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongLE(byArray, n));
    }

    public static int tryToParseEightDigitsUtf8(long l) {
        long l2 = l - 0x3030303030303030L;
        long l3 = (l + 0x4646464646464646L | l2) & 0x8080808080808080L;
        if (l3 != 0L) {
            return -1;
        }
        long l4 = 0xFF000000FFL;
        long l5 = 4294967296000100L;
        long l6 = 42949672960001L;
        l2 = l2 * 10L + (l2 >>> 8);
        l2 = (l2 & l4) * l5 + (l2 >>> 16 & l4) * l6 >>> 32;
        return (int)l2;
    }

    public static long tryToParseEightHexDigits(CharSequence charSequence, int n) {
        long l = (long)charSequence.charAt(n) << 48 | (long)charSequence.charAt(n + 1) << 32 | (long)charSequence.charAt(n + 2) << 16 | (long)charSequence.charAt(n + 3);
        long l2 = (long)charSequence.charAt(n + 4) << 48 | (long)charSequence.charAt(n + 5) << 32 | (long)charSequence.charAt(n + 6) << 16 | (long)charSequence.charAt(n + 7);
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigitsUtf16(l, l2);
    }

    public static long tryToParseEightHexDigits(char[] cArray, int n) {
        long l = (long)cArray[n] << 48 | (long)cArray[n + 1] << 32 | (long)cArray[n + 2] << 16 | (long)cArray[n + 3];
        long l2 = (long)cArray[n + 4] << 48 | (long)cArray[n + 5] << 32 | (long)cArray[n + 6] << 16 | (long)cArray[n + 7];
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigitsUtf16(l, l2);
    }

    public static long tryToParseEightHexDigits(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseEightHexDigitsUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readLongBE(byArray, n));
    }

    public static long tryToParseEightHexDigitsUtf16(long l, long l2) {
        long l3 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourHexDigitsUtf16(l);
        long l4 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourHexDigitsUtf16(l2);
        return l3 << 16 | l4;
    }

    public static long tryToParseEightHexDigitsUtf8(long l) {
        long l2 = (l | 0x2020202020202020L) - 0x3030303030303030L;
        long l3 = l2 + 0x7676767676767676L;
        long l4 = l2 + 0x4F4F4F4F4F4F4F4FL;
        long l5 = 0x3737373737373737L + (l2 ^ 0x7F7F7F7F7F7F7F7FL);
        if ((l3 &= 0x8080808080808080L) != ((l4 &= 0x8080808080808080L) & l5)) {
            return -1L;
        }
        long l6 = (l3 >>> 7) * 255L;
        long l7 = l2 & (l6 ^ 0xFFFFFFFFFFFFFFFFL) | l2 - (0x2727272727272727L & l6);
        long l8 = l7 | l7 >>> 4;
        long l9 = l8 & 0xFF00FF00FF00FFL;
        long l10 = l9 | l9 >>> 8;
        long l11 = l10 >>> 16 & 0xFFFF0000L | l10 & 0xFFFFL;
        return l11;
    }

    public static int tryToParseFourDigits(char[] cArray, int n) {
        long l = (long)cArray[n] | (long)cArray[n + 1] << 16 | (long)cArray[n + 2] << 32 | (long)cArray[n + 3] << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigitsUtf16(l);
    }

    public static int tryToParseFourDigits(CharSequence charSequence, int n) {
        long l = (long)charSequence.charAt(n) | (long)charSequence.charAt(n + 1) << 16 | (long)charSequence.charAt(n + 2) << 32 | (long)charSequence.charAt(n + 3) << 48;
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigitsUtf16(l);
    }

    public static int tryToParseFourDigits(byte[] byArray, int n) {
        return CRIHCRIRROOHHOHCCHOCIICHHIRRHR.tryToParseFourDigitsUtf8(CRIHCRIRROOHHOHCCHOCIICHHIRRHR.readIntLE(byArray, n));
    }

    public static int tryToParseFourDigitsUtf16(long l) {
        long l2 = l - 0x30003000300030L;
        long l3 = l + 0x46004600460046L | l2;
        if ((l3 & 0xFF80FF80FF80FF80L) != 0L) {
            return -1;
        }
        return (int)(l2 * 281475406208040961L >>> 48);
    }

    public static int tryToParseFourDigitsUtf8(int n) {
        int n2 = n - 0x30303030;
        int n3 = (n + 0x46464646 | n2) & 0x80808080;
        if ((long)n3 != 0L) {
            return -1;
        }
        n2 = n2 * 2561 >>> 8;
        n2 = (n2 & 0xFF) * 100 + ((n2 & 0xFF0000) >> 16);
        return n2;
    }

    public static long tryToParseFourHexDigitsUtf16(long l) {
        long l2 = l - 0x30003000300030L;
        long l3 = l2 + 0x7FF67FF67FF67FF6L;
        long l4 = l2 + 0x7FCF7FCF7FCF7FCFL;
        long l5 = 0x37003700370037L + (l2 ^ 0x7FFF7FFF7FFF7FFFL);
        if ((l3 &= 0x8000800080008000L) != ((l4 &= 0x8000800080008000L) & l5)) {
            return -1L;
        }
        long l6 = (l3 >>> 15) * 65535L;
        long l7 = l2 & (l6 ^ 0xFFFFFFFFFFFFFFFFL) | l2 - (0x27002700270027L & l6);
        long l8 = l7 | l7 >>> 12;
        long l9 = (l8 | l8 >>> 24) & 0xFFFFL;
        return l9;
    }

    public static int tryToParseUpTo7Digits(byte[] byArray, int n, int n2) {
        int n3 = 0;
        boolean bl = true;
        while (n < n2) {
            byte by = byArray[n];
            bl &= CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(by);
            n3 = 10 * n3 + by - 48;
            ++n;
        }
        return bl ? n3 : -1;
    }

    public static int tryToParseUpTo7Digits(char[] cArray, int n, int n2) {
        int n3 = 0;
        boolean bl = true;
        while (n < n2) {
            char c = cArray[n];
            bl &= CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            n3 = 10 * n3 + c - 48;
            ++n;
        }
        return bl ? n3 : -1;
    }

    public static int tryToParseUpTo7Digits(CharSequence charSequence, int n, int n2) {
        int n3 = 0;
        boolean bl = true;
        while (n < n2) {
            char c = charSequence.charAt(n);
            bl &= CRIHCRIRROOHHOHCCHOCIICHHIRRHR.isDigit(c);
            n3 = 10 * n3 + c - 48;
            ++n;
        }
        return bl ? n3 : -1;
    }

    public static void writeIntBE(byte[] byArray, int n, int n2) {
        byArray[n] = (byte)(n2 >>> 24);
        byArray[n + 1] = (byte)(n2 >>> 16);
        byArray[n + 2] = (byte)(n2 >>> 8);
        byArray[n + 3] = (byte)n2;
    }

    public static void writeLongBE(byte[] byArray, int n, long l) {
        byArray[n] = (byte)(l >>> 56);
        byArray[n + 1] = (byte)(l >>> 48);
        byArray[n + 2] = (byte)(l >>> 40);
        byArray[n + 3] = (byte)(l >>> 32);
        byArray[n + 4] = (byte)(l >>> 24);
        byArray[n + 5] = (byte)(l >>> 16);
        byArray[n + 6] = (byte)(l >>> 8);
        byArray[n + 7] = (byte)l;
    }

    public static double fma(double d, double d2, double d3) {
        return d * d2 + d3;
    }
}

