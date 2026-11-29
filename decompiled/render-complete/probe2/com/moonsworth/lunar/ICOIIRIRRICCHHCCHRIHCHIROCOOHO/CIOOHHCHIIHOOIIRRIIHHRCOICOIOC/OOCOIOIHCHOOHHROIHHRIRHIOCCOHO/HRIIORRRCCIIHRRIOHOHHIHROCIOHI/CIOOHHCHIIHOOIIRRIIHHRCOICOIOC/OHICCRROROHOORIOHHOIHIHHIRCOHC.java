/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import java.math.BigInteger;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    public static final BigInteger HHIRORCIIHIRRHRHHIHHIOCCHCIICR = BigInteger.valueOf(5L);
    static final BigInteger COHCIHICHRCIHCOORORHCOORRIIHOH = BigInteger.valueOf(10000000000000000L);
    static final BigInteger RICRRHHORIIRHRRHCCHCRCRCHOIHOI = BigInteger.valueOf(152587890625L);
    private static final BigInteger[] RRHCRIIHRRRIIRROCCCIRCIRCHRCIO = new BigInteger[]{BigInteger.ONE, BigInteger.TEN, BigInteger.valueOf(100L), BigInteger.valueOf(1000L), BigInteger.valueOf(10000L), BigInteger.valueOf(100000L), BigInteger.valueOf(1000000L), BigInteger.valueOf(10000000L), BigInteger.valueOf(100000000L), BigInteger.valueOf(1000000000L), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L)};

    private OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    static BigInteger computePowerOfTen(NavigableMap<Integer, BigInteger> navigableMap, int n) {
        if (n < RRHCRIIHRRRIIRROCCCIRCIRCHRCIO.length) {
            return RRHCRIIHRRRIIRROCCCIRCIRCHRCIO[n];
        }
        if (navigableMap != null) {
            Map.Entry<Integer, BigInteger> entry = navigableMap.floorEntry(n);
            Integer n2 = entry.getKey();
            if (n2 == n) {
                return entry.getValue();
            }
            return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.multiply(entry.getValue(), OHICCRROROHOORIOHHOIHIHHIRCOHC.computePowerOfTen(navigableMap, n - n2));
        }
        return HHIRORCIIHIRRHRHHIHHIOCCHCIICR.pow(n).shiftLeft(n);
    }

    static BigInteger computeTenRaisedByNFloor16Recursive(NavigableMap<Integer, BigInteger> navigableMap, int n) {
        Map.Entry<Integer, BigInteger> entry = navigableMap.floorEntry(n &= 0xFFFFFFF0);
        int n2 = entry.getKey();
        BigInteger bigInteger = entry.getValue();
        if (n2 == n) {
            return bigInteger;
        }
        int n3 = n - n2;
        BigInteger bigInteger2 = (BigInteger)navigableMap.get(n3);
        if (bigInteger2 == null) {
            bigInteger2 = OHICCRROROHOORIOHHOIHIHHIRCOHC.computeTenRaisedByNFloor16Recursive(navigableMap, n3);
            navigableMap.put(n3, bigInteger2);
        }
        return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.multiply(bigInteger, bigInteger2);
    }

    static NavigableMap<Integer, BigInteger> createPowersOfTenFloor16Map() {
        TreeMap<Integer, BigInteger> treeMap = new TreeMap<Integer, BigInteger>();
        treeMap.put(0, BigInteger.ONE);
        treeMap.put(16, COHCIHICHRCIHCOORORHCOORRIIHOH);
        return treeMap;
    }

    public static long estimateNumBits(long l) {
        return (l * 3402L >>> 10) + 1L;
    }

    static NavigableMap<Integer, BigInteger> fillPowersOf10Floor16(int n, int n2) {
        TreeMap<Integer, BigInteger> treeMap = new TreeMap<Integer, BigInteger>();
        treeMap.put(0, BigInteger.valueOf(5L));
        treeMap.put(16, RICRRHHORIIRHRRHCCHCRCRCHOIHOI);
        OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOfNFloor16Recursive(treeMap, n, n2);
        for (Map.Entry entry : treeMap.entrySet()) {
            entry.setValue(((BigInteger)entry.getValue()).shiftLeft((Integer)entry.getKey()));
        }
        return treeMap;
    }

    static void fillPowersOfNFloor16Recursive(NavigableMap<Integer, BigInteger> navigableMap, int n, int n2) {
        int n3 = n2 - n;
        if (n3 <= 18) {
            return;
        }
        int n4 = OHICCRROROHOORIOHHOIHIHHIRCOHC.splitFloor16(n, n2);
        int n5 = n2 - n4;
        if (!navigableMap.containsKey(n5)) {
            OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOfNFloor16Recursive(navigableMap, n, n4);
            OHICCRROROHOORIOHHOIHIHHIRCOHC.fillPowersOfNFloor16Recursive(navigableMap, n4, n2);
            navigableMap.put(n5, OHICCRROROHOORIOHHOIHIHHIRCOHC.computeTenRaisedByNFloor16Recursive(navigableMap, n5));
        }
    }

    static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRHICOOOCRHRIIHHOHHCRHICHIHROC(long l, long l2) {
        long l3 = l & 0xFFFFFFFFL;
        long l4 = l >>> 32;
        long l5 = l2 & 0xFFFFFFFFL;
        long l6 = l2 >>> 32;
        long l7 = l4 * l6;
        long l8 = l3 * l6;
        long l9 = l4 * l5;
        long l10 = l3 * l5;
        long l11 = l9 + (l10 >>> 32) + (l8 & 0xFFFFFFFFL);
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l7 + (l11 >>> 32) + (l8 >>> 32), l11 << 32 | l10 & 0xFFFFFFFFL);
    }

    static int splitFloor16(int n, int n2) {
        int n3 = n + n2 >>> 1;
        n3 = n2 - (n2 - n3 + 15 >> 4 << 4);
        return n3;
    }

    static {
    }

    static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        final long OIOOICHCIHHHOROOOIHOHHCCCHIOHH;
        final long CIIRHHCHHIRHIOORORIORIOOHIRRRH;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, long l2) {
            super();
            this.OIOOICHCIHHHOROOOIHOHHCCCHIOHH = l;
            this.CIIRHHCHHIRHIOORORIORIOOHIRRRH = l2;
        }
    }
}

