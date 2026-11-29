/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.List;
import java.util.Map;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T> {
    private final int OIOOOOOHIHOOOCOOOIOHCIIRROHIOI;
    private final Map<String, List<String>> headers;
    private final T data;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, Map<String, List<String>> map) {
        this(n, map, null);
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int n, Map<String, List<String>> map, T t2) {
        super();
        this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI = n;
        this.headers = map;
        this.data = t2;
    }

    public int ROOHICICCOOOCHOHCCRCCIRHCHOHCI() {
        return this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI;
    }

    public Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public T getData() {
        return this.data;
    }
}

