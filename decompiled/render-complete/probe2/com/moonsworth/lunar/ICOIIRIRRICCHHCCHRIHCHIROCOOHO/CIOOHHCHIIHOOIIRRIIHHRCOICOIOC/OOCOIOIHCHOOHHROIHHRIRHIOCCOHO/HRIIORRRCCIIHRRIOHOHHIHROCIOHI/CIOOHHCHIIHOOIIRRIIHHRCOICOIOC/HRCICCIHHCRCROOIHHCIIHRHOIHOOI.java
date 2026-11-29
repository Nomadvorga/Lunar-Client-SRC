/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.nio.charset.StandardCharsets;

final class HRCICCIHHCRCROOIHHCIIHRHOIHOOI
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public HRCICCIHHCRCROOIHHCIIHRHOIHOOI() {
        super();
    }

    @Override
    long nan() {
        return Float.floatToRawIntBits(Float.NaN);
    }

    @Override
    long negativeInfinity() {
        return Float.floatToRawIntBits(Float.NEGATIVE_INFINITY);
    }

    @Override
    long positiveInfinity() {
        return Float.floatToRawIntBits(Float.POSITIVE_INFINITY);
    }

    @Override
    long valueOfFloatLiteral(byte[] byArray, int n, int n2, boolean bl, long l, int n3, boolean bl2, int n4) {
        float f = RRHICHRIRRRCORIIIOICHIOIROCCRO.decFloatLiteralToFloat(bl, l, n3, bl2, n4);
        return Float.floatToRawIntBits(Float.isNaN(f) ? Float.parseFloat(new String(byArray, n, n2 - n, StandardCharsets.ISO_8859_1)) : f);
    }

    @Override
    long valueOfHexLiteral(byte[] byArray, int n, int n2, boolean bl, long l, int n3, boolean bl2, int n4) {
        float f = RRHICHRIRRRCORIIIOICHIOIROCCRO.hexFloatLiteralToFloat(bl, l, n3, bl2, n4);
        return Float.floatToRawIntBits(Float.isNaN(f) ? Float.parseFloat(new String(byArray, n, n2 - n, StandardCharsets.ISO_8859_1)) : f);
    }
}

