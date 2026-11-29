/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T>
implements Iterable<T>,
Iterator<T> {
    private final T[] CHROHOOCICHOHROICHHIIHRRIOOORC;
    private int _index;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(T[] TArray) {
        super();
        this.CHROHOOCICHOHROICHHIIHRRIOOORC = TArray;
        this._index = 0;
    }

    @Override
    public boolean hasNext() {
        return this._index < this.CHROHOOCICHOHROICHHIIHRRIOOORC.length;
    }

    @Override
    public T next() {
        if (this._index >= this.CHROHOOCICHOHROICHHIIHRRIOOORC.length) {
            throw new NoSuchElementException();
        }
        return this.CHROHOOCICHOHROICHHIIHRRIOOORC[this._index++];
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Iterator<T> iterator() {
        return this;
    }
}

