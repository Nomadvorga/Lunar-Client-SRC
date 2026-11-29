/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.Map;
import java.util.function.Function;

public class RHOIROOICIIRHHIHICCHOCCHIOHROO<M extends Map<K, V>, K, V> {
    private final M map;

    public RHOIROOICIIRHHIHICCHOCCHIOHROO(M m4) {
        super();
        this.map = m4;
    }

    public RHOIROOICIIRHHIHICCHOCCHIOHROO<M, K, V> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(K k, V v) {
        this.map.put(k, v);
        return this;
    }

    public RHOIROOICIIRHHIHICCHOCCHIOHROO<M, K, V> RCORHCHCCORHIOICHIHCOOHHHOOHHH(Map<? extends K, ? extends V> map) {
        this.map.putAll(map);
        return this;
    }

    public RHOIROOICIIRHHIHICCHOCCHIOHROO<M, K, V> CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(K k, V v) {
        this.map.putIfAbsent(k, v);
        return this;
    }

    public RHOIROOICIIRHHIHICCHOCCHIOHROO<M, K, V> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(K k, Function<? super K, ? extends V> function) {
        this.map.computeIfAbsent(k, function);
        return this;
    }

    public M ORICOCHHIOCOICHORCIOHRIICOCCRC() {
        return this.map;
    }
}

