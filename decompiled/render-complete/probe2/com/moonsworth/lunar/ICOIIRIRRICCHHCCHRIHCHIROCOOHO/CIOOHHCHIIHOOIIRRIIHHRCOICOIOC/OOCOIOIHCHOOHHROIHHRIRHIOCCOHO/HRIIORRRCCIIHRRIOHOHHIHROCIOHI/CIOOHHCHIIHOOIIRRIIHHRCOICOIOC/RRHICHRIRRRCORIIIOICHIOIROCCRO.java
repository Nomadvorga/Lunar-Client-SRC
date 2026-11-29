/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

class RRHICHRIRRRCORIIIOICHIOIROCCRO {
    private static final int OOHHHHOHIIHORHOICOIIIHRIRRCHHR = 127;
    private static final int HOCHHHCHRHOCCHRIOIORIHOHRHOHIC = 24;
    private static final int HHHHIHOORCOCICIIIOHOHHROOROOHR = -45;
    private static final int CRICIIHHCCRRIICOIRHRCIICIOOIRR = 38;
    private static final int HCIHHIHICCOIIHRCIIOIIOCHCCCHOR = -126;
    private static final int HOCCRIHHCIRIRHOIIOICRCOHIOORHC = 127;
    private static final float[] HCCIROCOOCOCCOCOCIICHRRIOIHOOO = new float[]{1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    private RRHICHRIRRRCORIIIOICHIOIROCCRO() {
        super();
    }

    static float decFloatLiteralToFloat(boolean bl, long l, int n, boolean bl2, int n2) {
        float f;
        if (l == 0L) {
            return bl ? -0.0f : 0.0f;
        }
        if (bl2) {
            if (-45 <= n2 && n2 <= 38) {
                float f2 = RRHICHRIRRRCORIIIOICHIOIROCCRO.tryDecToFloatWithFastAlgorithm(bl, l, n2);
                float f3 = RRHICHRIRRRCORIIIOICHIOIROCCRO.tryDecToFloatWithFastAlgorithm(bl, l + 1L, n2);
                if (!Float.isNaN(f2) && f3 == f2) {
                    return f2;
                }
            }
            f = Float.NaN;
        } else {
            f = -45 <= n && n <= 38 ? RRHICHRIRRRCORIIIOICHIOIROCCRO.tryDecToFloatWithFastAlgorithm(bl, l, n) : Float.NaN;
        }
        return f;
    }

    static float hexFloatLiteralToFloat(boolean bl, long l, int n, boolean bl2, int n2) {
        int n3;
        int n4 = n3 = bl2 ? n2 : n;
        if (-126 <= n3 && n3 <= 127) {
            float f = Math.abs((float)l);
            f *= Math.scalb(1.0f, n3);
            if (bl) {
                f = -f;
            }
            return f;
        }
        return Float.NaN;
    }

    static float tryDecToFloatWithFastAlgorithm(boolean bl, long l, int n) {
        if (-10 <= n && n <= 10 && Long.compareUnsigned(l, 0xFFFFFFL) <= 0) {
            float f = l;
            f = n < 0 ? (f /= HCCIROCOOCOCCOCOCIICHRRIOIHOOO[-n]) : (f *= HCCIROCOOCOCCOCOCIICHRRIOIHOOO[n]);
            return bl ? -f : f;
        }
        long l2 = OOOIOHCCCRHHIIRHHIORRIOIRORICO.RCORIRRCCOCOOCCOOORIHRIROCOCOO[n - -325];
        long l3 = (217706L * (long)n >> 16) + 127L + 64L;
        int n2 = Long.numberOfLeadingZeros(l);
        long l4 = l << n2;
        OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC(l4, l2);
        long l5 = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIOOICHCIHHHOROOOIHOHHCCCHIOHH;
        long l6 = l5 >>> 63;
        long l7 = l5 >>> (int)(l6 + 38L);
        n2 += (int)(1L ^ l6);
        if ((l5 & 0x3FFFFFFFFFL) == 0x3FFFFFFFFFL || (l5 & 0x3FFFFFFFFFL) == 0L && (l7 & 3L) == 1L) {
            return Float.NaN;
        }
        ++l7;
        if ((l7 >>>= 1) >= 0x1000000L) {
            l7 = 0x800000L;
            --n2;
        }
        l7 &= 0xFFFFFFFFFF7FFFFFL;
        long l8 = l3 - (long)n2;
        if (l8 < 1L || l8 > 254L) {
            return Float.NaN;
        }
        int n3 = (int)(l7 | l8 << 23 | (bl ? 0x80000000L : 0L));
        return Float.intBitsToFloat(n3);
    }

    static {
    }
}

