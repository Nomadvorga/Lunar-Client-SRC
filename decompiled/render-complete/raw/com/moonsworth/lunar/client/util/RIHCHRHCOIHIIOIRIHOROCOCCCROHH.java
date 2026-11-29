/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.Map;
import java.util.function.Predicate;
import lombok.Generated;

public final class RIHCHRHCOIHIIOIRIHOROCOCCCROHH {
    public static <K, V> void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Map<K, V> map, Predicate<K> predicate) {
        map.entrySet().removeIf(entry -> predicate.test(entry.getKey()));
    }

    public static <K, V> void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Map<K, V> map, Predicate<V> predicate) {
        map.entrySet().removeIf(entry -> predicate.test(entry.getValue()));
    }

    public static <K, V> void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Map<K, V> map, Predicate<K> predicate) {
        map.entrySet().removeIf(entry -> !predicate.test(entry.getKey()));
    }

    public static <K, V> void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Map<K, V> map, Predicate<V> predicate) {
        map.entrySet().removeIf(entry -> !predicate.test(entry.getValue()));
    }

    @Generated
    private RIHCHRHCOIHIIOIRIHOROCOCCCROHH() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

