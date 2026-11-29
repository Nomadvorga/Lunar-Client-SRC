/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Arrays;

abstract class ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
    public static final String HCOHCHRCCCRRCCOOHCCRHOIOHRRHOC = "offset < 0 or length > str.length";
    public static final String ROOCIIIROICIRCOICCIOCROCHCOOCI = "illegal syntax";
    public static final String IIICRIIOCRIRORIOHIOIRIIRRRIIRH = "value exceeds limits";
    static final byte ROOCHRCIRIIHHIHHIOCROCCOHHHRCO = -4;
    static final byte RCROROHICOOOOICOCRHRICRIOORIHO = -1;
    static final byte[] HHRCRHHCOOICOIOCCIHCHCOOOOOROC;

    ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        super();
    }

    protected static byte charAt(byte[] byArray, int n, int n2) {
        return n < n2 ? byArray[n] : (byte)0;
    }

    protected static char charAt(char[] cArray, int n, int n2) {
        return n < n2 ? cArray[n] : (char)'\u0000';
    }

    protected static char charAt(CharSequence charSequence, int n, int n2) {
        return n < n2 ? charSequence.charAt(n) : (char)'\u0000';
    }

    protected static int lookupHex(byte by) {
        return HHRCRHHCOOICOIOCCIHCHCOOOOOROC[by & 0xFF];
    }

    protected static int lookupHex(char c) {
        return c < '\u0080' ? HHRCRHHCOOICOIOCCIHCHCOOOOOROC[c] : -1;
    }

    static {
        int n;
        HHRCRHHCOOICOIOCCIHCHCOOOOOROC = new byte[256];
        Arrays.fill(HHRCRHHCOOICOIOCCIHCHCOOOOOROC, (byte)-1);
        for (n = 48; n <= 57; n = (int)((char)(n + 1))) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n] = (byte)(n - 48);
        }
        for (n = 65; n <= 70; n = (int)((char)(n + 1))) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n] = (byte)(n - 65 + 10);
        }
        for (n = 97; n <= 102; n = (int)((char)(n + 1))) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n] = (byte)(n - 97 + 10);
        }
        for (n = 46; n <= 46; n = (int)((char)(n + 1))) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HHRCRHHCOOICOIOCCIHCHCOOOOOROC[n] = -4;
        }
    }
}

