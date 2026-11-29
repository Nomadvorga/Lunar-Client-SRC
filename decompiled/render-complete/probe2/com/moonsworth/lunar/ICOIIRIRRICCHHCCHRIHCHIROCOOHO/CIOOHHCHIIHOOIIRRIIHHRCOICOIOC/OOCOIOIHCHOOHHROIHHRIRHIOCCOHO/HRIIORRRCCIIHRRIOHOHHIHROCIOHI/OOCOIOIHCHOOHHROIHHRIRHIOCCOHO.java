/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import java.math.BigInteger;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    public static BigInteger HCHIOIHHOHOOIHHCHHOHHRCOHOHCOC(String string) {
        try {
            return IHRRIHORRHOCOIOROOCIHROHHCOIRH.parseBigInteger(string);
        }
        catch (NumberFormatException numberFormatException) {
            String string2 = string.length() <= 1000 ? string : string.substring(0, 1000) + " [truncated]";
            throw new NumberFormatException("Value \"" + string2 + "\" can not be represented as `java.math.BigInteger`, reason: " + numberFormatException.getMessage());
        }
    }

    public static BigInteger CICIOCIOOCROCIORCRHOHHRRIOOHHI(String string, int n) {
        try {
            return IHRRIHORRHOCOIOROOCIHROHHCOIRH.parseBigInteger(string, n);
        }
        catch (NumberFormatException numberFormatException) {
            String string2 = string.length() <= 1000 ? string : string.substring(0, 1000) + " [truncated]";
            throw new NumberFormatException("Value \"" + string2 + "\" can not be represented as `java.math.BigInteger` with radix " + n + ", reason: " + numberFormatException.getMessage());
        }
    }
}

