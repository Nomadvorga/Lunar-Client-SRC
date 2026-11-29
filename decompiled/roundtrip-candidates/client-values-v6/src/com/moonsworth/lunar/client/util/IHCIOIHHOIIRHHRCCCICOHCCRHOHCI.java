/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.List;
import lombok.Generated;

public final class IHCIOIHHOIIRHHRCCCICOHCCRHOHCI {
    public static <T> T CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(List<T> list, int n) {
        int n2 = list.size();
        T t2 = list.get(n);
        list.set(n, list.get(n2 - 1));
        list.remove(n2 - 1);
        return t2;
    }

    @Generated
    private IHCIOIHHOIIRHHRCCCICOHCCRHOHCI() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

