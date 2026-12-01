/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.LinkedList;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CCHCCRIHHCROOCROOIHHOOORCOOHIO<T>
extends AbstractQueue<T> {
    private final LinkedList<T> HROHOHIHCOHHCRRHCOHRICCOROORCR = new LinkedList<>();
    private final int capacity;

    public CCHCCRIHHCROOCROOIHHOOORCOOHIO(int n) {
        super();
        this.capacity = n;
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
    }

    @Override
    public int size() {
        return this.HROHOHIHCOHHCRRHCOHRICCOROORCR.size();
    }

    @Override
    public boolean offer(T t2) {
        if (this.HROHOHIHCOHHCRRHCOHRICCOROORCR.size() >= this.capacity) {
            this.HROHOHIHCOHHCRRHCOHRICCOROORCR.remove();
        }
        this.HROHOHIHCOHHCRRHCOHRICCOROORCR.add(t2);
        return true;
    }

    @Override
    public T poll() {
        return this.HROHOHIHCOHHCRRHCOHRICCOROORCR.poll();
    }

    @Override
    public T peek() {
        return this.HROHOHIHCOHHCRRHCOHRICCOROORCR.peekFirst();
    }

    public T peekLast() {
        return this.HROHOHIHCOHHCRRHCOHRICCOROORCR.peekLast();
    }

    @Nullable
    public T get(int n) {
        return this.HROHOHIHCOHHCRRHCOHRICCOROORCR.get(n);
    }

    @Generated
    public int getCapacity() {
        return this.capacity;
    }

    private class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements Iterator<T> {
        private int cursor;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
            this.cursor = 0;
        }

        @Override
        public boolean hasNext() {
            return this.cursor < CCHCCRIHHCROOCROOIHHOOORCOOHIO.this.size();
        }

        @Override
        @SuppressWarnings("unchecked")
        public T next() {
            Object t2 = CCHCCRIHHCROOCROOIHHOOORCOOHIO.this.HROHOHIHCOHHCRRHCOHRICCOROORCR.get(this.cursor);
            ++this.cursor;
            return (T)t2;
        }
    }
}
