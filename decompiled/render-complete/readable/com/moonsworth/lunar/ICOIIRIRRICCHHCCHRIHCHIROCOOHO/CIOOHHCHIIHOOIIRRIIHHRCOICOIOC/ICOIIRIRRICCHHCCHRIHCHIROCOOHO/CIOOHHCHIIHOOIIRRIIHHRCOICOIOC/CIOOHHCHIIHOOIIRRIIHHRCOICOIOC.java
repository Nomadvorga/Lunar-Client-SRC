/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.BiFunction;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final static BigDecimal IHOCCHRRCCCRCCRHHIRHHCRICHRORH = new BigDecimal(1000000000L);

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static String CRRRHIIOROHIIOHRHHHRHOHIHCROHC(long l, int n) {
        StringBuilder stringBuilder = new StringBuilder(20).append(l).append('.');
        if ((long)n == 0L) {
            if (l == 0L) {
                return "0.0";
            }
            stringBuilder.append("000000000");
        } else {
            StringBuilder stringBuilder2 = new StringBuilder(9);
            stringBuilder2.append(n);
            int n2 = stringBuilder2.length();
            for (int i = 9 - n2; i > 0; --i) {
                stringBuilder.append('0');
            }
            stringBuilder.append((CharSequence)stringBuilder2);
        }
        return stringBuilder.toString();
    }

    public static BigDecimal CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(long l, int n) {
        if ((long)n == 0L) {
            if (l == 0L) {
                return BigDecimal.ZERO.setScale(1);
            }
            return BigDecimal.valueOf(l).setScale(9);
        }
        return COCIOCRRHIIRIROIHICIROOIIHCHIR.parseBigDecimal(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(l, n));
    }

    @Deprecated
    public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BigDecimal bigDecimal, long l) {
        return bigDecimal.subtract(BigDecimal.valueOf(l)).multiply(IHOCCHRRCCCRCCRHHIRHHCRICHRORH).intValue();
    }

    public static <T> T CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(BigDecimal bigDecimal, BiFunction<Long, Integer, T> biFunction) {
        long l;
        int n;
        BigDecimal bigDecimal2 = bigDecimal.scaleByPowerOfTen(9);
        if (bigDecimal2.precision() - bigDecimal2.scale() <= 0) {
            n = 0;
            l = 0;
        } else if (bigDecimal.scale() < -63) {
            n = 0;
            l = 0;
        } else {
            l = bigDecimal.longValue();
            n = bigDecimal2.subtract(BigDecimal.valueOf(l).scaleByPowerOfTen(9)).intValue();
            if (l < 0L && l > Instant.MIN.getEpochSecond()) {
                n = Math.abs(n);
            }
        }
        return biFunction.apply(l, n);
    }

    static {
    }
}

