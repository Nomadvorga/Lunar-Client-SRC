/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import java.util.function.BiFunction;

public enum HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
    START((n, n2) -> n),
    CENTER((n, n2) -> n2 / 2 - n),
    END((n, n2) -> n2 - n);

    final private BiFunction<Integer, Integer, Integer> function;

    private HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(BiFunction<Integer, Integer, Integer> biFunction) {
        this.function = biFunction;
    }

    public int apply(int n, int n2) {
        return this.function.apply(n, n2);
    }

    static {
    }
}

