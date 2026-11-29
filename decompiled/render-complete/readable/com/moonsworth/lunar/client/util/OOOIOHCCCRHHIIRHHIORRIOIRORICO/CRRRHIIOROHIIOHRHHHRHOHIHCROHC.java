/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T>
extends List<T> {
    public static <T> CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T> RRCOHHOROHOIOHORRROIHCOCRRHROR(List<T> list) {
        return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T>(list);
    }

    @Override
    default public boolean add(T t2) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public boolean addAll(@NotNull Collection<? extends T> collection) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public boolean remove(Object object) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public boolean removeAll(@NotNull Collection<?> collection) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public boolean retainAll(@NotNull Collection<?> collection) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public void clear() {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public T set(int n, T t2) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public void add(int n, T t2) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public T remove(int n) {
        throw new UnsupportedOperationException("List is immutable!");
    }

    @Override
    default public boolean addAll(int n, @NotNull Collection<? extends T> collection) {
        throw new UnsupportedOperationException("List is immutable!");
    }
}

