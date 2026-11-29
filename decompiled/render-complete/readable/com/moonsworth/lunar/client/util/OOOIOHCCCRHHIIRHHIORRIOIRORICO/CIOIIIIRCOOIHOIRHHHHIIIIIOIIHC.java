/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<T>
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T> {
    private final List<T> IOHOOCICOOOHCCHCOOIROCHOIOOOOH;

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(List<T> list) {
        super();
        this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH = list;
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new Iterator<T>(){
            private int index;
            {
                this.index = 0;
            }

            @Override
            public boolean hasNext() {
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.size() > this.index;
            }

            @Override
            public T next() {
                if (!this.hasNext()) {
                    return null;
                }
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.get(this.index++);
            }
        };
    }

    @Override
    public T get(int n) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.get(n);
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        return this.listIterator(0);
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int n) {
        return new ListIterator<T>(){
            private int index;
            {
                this.index = 0;
            }

            @Override
            public boolean hasNext() {
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.size() > this.index;
            }

            @Override
            public T next() {
                if (!this.hasNext()) {
                    return null;
                }
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.get(this.index++);
            }

            @Override
            public boolean hasPrevious() {
                return this.index > 0;
            }

            @Override
            public T previous() {
                if (!this.hasPrevious()) {
                    return null;
                }
                return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.get(--this.index);
            }

            @Override
            public int nextIndex() {
                return this.index;
            }

            @Override
            public int previousIndex() {
                return this.index - 1;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("List is immutable!");
            }

            @Override
            public void set(T t2) {
                throw new UnsupportedOperationException("List is immutable!");
            }

            @Override
            public void add(T t2) {
                throw new UnsupportedOperationException("List is immutable!");
            }
        };
    }

    @Override
    @NotNull
    public List<T> subList(int n, int n2) {
        return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCOHHOROHOIOHORRROIHCOCRRHROR(this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.subList(n, n2));
    }

    @Override
    @Generated
    public int size() {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.size();
    }

    @Override
    @Generated
    public boolean isEmpty() {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.isEmpty();
    }

    @Override
    @Generated
    public boolean contains(Object object) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.contains(object);
    }

    @Override
    @Generated
    public Object[] toArray() {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.toArray();
    }

    @Override
    @Generated
    public <E> E[] toArray(E[] EArray) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.toArray(EArray);
    }

    @Override
    @Generated
    public boolean containsAll(Collection<?> collection) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.containsAll(collection);
    }

    @Override
    @Generated
    public int indexOf(Object object) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.indexOf(object);
    }

    @Override
    @Generated
    public int lastIndexOf(Object object) {
        return this.IOHOOCICOOOHCCHCOOIROCHOIOOOOH.lastIndexOf(object);
    }
}

