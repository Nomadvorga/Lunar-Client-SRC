/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Arrays;
import java.util.Collection;
import org.jetbrains.annotations.Contract;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T>
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T> {
    @Contract(value="_->this")
    default public <B> B RRHICHRIRRRCORIIIOICHIOIROCCRO(T ... TArray) {
        return this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(Arrays.asList(TArray));
    }

    @Contract(value="_->this")
    public <B> B ROHRORIOICHORHHHCRCIIRRHCCCOIR(Collection<T> var1);
}

