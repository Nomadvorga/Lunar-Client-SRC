/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.Arrays;
import java.util.Collection;
import org.jetbrains.annotations.Contract;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T> {
    @Contract(value="_->this")
    default public <B> B OHICCRROROHOORIOHHOIHIHHIRCOHC(T ... TArray) {
        return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Arrays.asList(TArray));
    }

    @Contract(value="_->this")
    public <B> B COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Collection<T> var1);
}

