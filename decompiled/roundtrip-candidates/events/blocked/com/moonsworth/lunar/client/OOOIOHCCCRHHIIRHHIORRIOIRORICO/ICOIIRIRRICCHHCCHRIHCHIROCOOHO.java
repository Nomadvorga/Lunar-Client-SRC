/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;

public final class ICOIIRIRRICCHHCCHRIHCHIROCOOHO<T>
extends Record {
    private final int CIRRHHCOHOCOIOHHOOCOCHRICHCRHH;
    private final Consumer<T> IOCICCCIHRCOIRHRIIHCOHOIHRRORR;

    public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int n, Consumer<T> consumer) {
        super();
        this.CIRRHHCOHOCOIOHHOOCOCHRICHCRHH = n;
        this.IOCICCCIHRCOIRHRIIHCOHOIHRRORR = consumer;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "priority;consumer", "CIRRHHCOHOCOIOHHOOCOCHRICHCRHH", "IOCICCCIHRCOIRHRIIHCOHOIHRRORR"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "priority;consumer", "CIRRHHCOHOCOIOHHOOCOCHRICHCRHH", "IOCICCCIHRCOIRHRIIHCOHOIHRRORR"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class, "priority;consumer", "CIRRHHCOHOCOIOHHOOCOCHRICHCRHH", "IOCICCCIHRCOIRHRIIHCOHOIHRRORR"}, this, object);
    }

    public int priority() {
        return this.CIRRHHCOHOCOIOHHOOCOCHRICHCRHH;
    }

    public Consumer<T> CCOHOHHOORIICIHOICHORCHOHORHOR() {
        return this.IOCICCCIHRCOIRHRIIHCOHOIHRRORR;
    }
}

