/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC;

import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.util.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI;
import java.util.function.Supplier;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T, Builder extends RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI<T>>
extends RHRIIIOICIOOICOHOIHHIIRORHORIR<T> {
    private final Supplier<Builder> OHOOROORRRRIHHIOHCCIRCCCIRCOHO;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, Supplier<Builder> supplier) {
        super(n);
        this.OHOOROORRRRIHHIOHCCIRCCCIRCOHO = supplier;
    }

    public Builder CRRICHRIIHCCHRRRIRCCCIHCHCRIRO() {
        return (Builder)((RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI)this.OHOOROORRRRIHHIOHCCIRCCCIRCOHO.get());
    }
}

