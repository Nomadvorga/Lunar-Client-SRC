/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2d
 */
package com.moonsworth.lunar.client.util;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2d;

public final class CHROIIOOOOICOOOROICIRHHOOORHHR<T>
extends Record {
    @NotNull
    private final Vector2d HICRHRIHIHOIROOHORHCOOHRIRRCRI;
    @NotNull
    private final T HCHHRIHCIOHIRHIHIRIROHRCHOCIOO;

    public CHROIIOOOOICOOOROICIRHHOOORHHR(@NotNull Vector2d vector2d, @NotNull T t2) {
        super();
        this.HICRHRIHIHOIROOHORHCOOHRIRRCRI = vector2d;
        this.HCHHRIHCIOHIRHIHIRIROHRCHOCIOO = t2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CHROIIOOOOICOOOROICIRHHOOORHHR.class, "screenPosition;object", "HICRHRIHIHOIROOHORHCOOHRIRRCRI", "HCHHRIHCIOHIRHIHIRIROHRCHOCIOO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CHROIIOOOOICOOOROICIRHHOOORHHR.class, "screenPosition;object", "HICRHRIHIHOIROOHORHCOOHRIRRCRI", "HCHHRIHCIOHIRHIHIRIROHRCHOCIOO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CHROIIOOOOICOOOROICIRHHOOORHHR.class, "screenPosition;object", "HICRHRIHIHOIROOHORHCOOHRIRRCRI", "HCHHRIHCIOHIRHIHIRIROHRCHOCIOO"}, this, object);
    }

    @NotNull
    public Vector2d CRIIHCHCHHCHRCOICHRCOIICCCIOIH() {
        return this.HICRHRIHIHOIROOHORHCOOHRIRRCRI;
    }

    @NotNull
    public T CRIOHHROHIOIIIIRHIIRRCCRCICIOC() {
        return this.HCHHRIHCIOHIRHIHIRIROHRCHOCIOO;
    }
}

