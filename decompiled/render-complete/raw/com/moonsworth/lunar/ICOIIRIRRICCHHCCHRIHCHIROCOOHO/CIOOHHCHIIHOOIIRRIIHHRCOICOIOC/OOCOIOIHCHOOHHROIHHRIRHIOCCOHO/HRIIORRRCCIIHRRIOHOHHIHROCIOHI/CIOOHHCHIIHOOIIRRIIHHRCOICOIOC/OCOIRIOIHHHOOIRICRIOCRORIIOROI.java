/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

final class OCOIRIOIHHHOOIRICRIOCRORIIOROI
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public OCOIRIOIHHHOOIRICRIOCRORIIOROI() {
        super();
    }

    @Override
    long nan() {
        return Double.doubleToRawLongBits(Double.NaN);
    }

    @Override
    long negativeInfinity() {
        return Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY);
    }

    @Override
    long positiveInfinity() {
        return Double.doubleToRawLongBits(Double.POSITIVE_INFINITY);
    }

    @Override
    long valueOfFloatLiteral(char[] cArray, int n, int n2, boolean bl, long l, int n3, boolean bl2, int n4) {
        double d = OOOIOHCCCRHHIIRHHIORRIOIRORICO.tryDecFloatToDoubleTruncated(bl, l, n3, bl2, n4);
        return Double.doubleToRawLongBits(Double.isNaN(d) ? Double.parseDouble(new String(cArray, n, n2 - n)) : d);
    }

    @Override
    long valueOfHexLiteral(char[] cArray, int n, int n2, boolean bl, long l, int n3, boolean bl2, int n4) {
        double d = OOOIOHCCCRHHIIRHHIORRIOIRORICO.tryHexFloatToDoubleTruncated(bl, l, n3, bl2, n4);
        return Double.doubleToRawLongBits(Double.isNaN(d) ? Double.parseDouble(new String(cArray, n, n2 - n)) : d);
    }
}

