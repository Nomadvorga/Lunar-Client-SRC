/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;
import javax.annotation.concurrent.NotThreadSafe;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;

@NotThreadSafe
public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T>
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> {
    private List<T> RIOOIOHROCRHHHHOHCIOCCRIORHOOO;
    private List<T> RRCHOHICOOCRCORHRRCHCHOHCICRRI = null;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        this(10);
    }

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n) {
        super();
        this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO = new ArrayList<T>(n);
    }

    private void CCIICROIOHOCCCCCHIIOOOCHRHHCCH() {
        if (this.RRCHOHICOOCRCORHRRCHCHOHCICRRI == this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO) {
            this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO = new ArrayList<T>(this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO);
            this.RRCHOHICOOCRCORHRRCHCHOHCICRRI = null;
        }
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Use inside withImmutableView() instead!");
    }

    @Override
    public boolean add(T t2) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.add(t2);
    }

    @Override
    public boolean remove(Object object) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.remove(object);
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends T> collection) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.addAll(collection);
    }

    @Override
    public boolean addAll(int n, @NotNull Collection<? extends T> collection) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.addAll(n, collection);
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> collection) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.removeAll(collection);
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> collection) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.retainAll(collection);
    }

    @Override
    public void clear() {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.clear();
    }

    @Override
    public T get(int n) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.get(n);
    }

    @Override
    public T set(int n, T t2) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.set(n, t2);
    }

    @Override
    public void add(int n, T t2) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.add(n, t2);
    }

    @Override
    public T remove(int n) {
        this.CCIICROIOHOCCCCCHIIOOOCHRHHCCH();
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.remove(n);
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator() {
        throw new UnsupportedOperationException("Use inside withImmutableView() instead!");
    }

    @Override
    @NotNull
    public ListIterator<T> listIterator(int n) {
        throw new UnsupportedOperationException("Use inside withImmutableView() instead!");
    }

    @NotNull
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<T> OCHHHHHRIHRHHOORORCIHOOOIOHIRC(int n, int n2) {
        throw new UnsupportedOperationException("CopyOnWriteIfNeededArrayList doesn't support subList()!");
    }

    @Override
    public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(Consumer<CRRRHIIOROHIIOHRHHHRHOHIHCROHC<T>> consumer) {
        List<T> list = this.RRCHOHICOOCRCORHRRCHCHOHCICRRI;
        this.RRCHOHICOOCRCORHRRCHCHOHCICRRI = this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO;
        consumer.accept(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRCOHHOROHOIOHORRROIHCOCRRHROR(this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO));
        if (this.RRCHOHICOOCRCORHRRCHCHOHCICRRI == this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO) {
            this.RRCHOHICOOCRCORHRRCHCHOHCICRRI = list;
        }
    }

    @Override
    public void forEach(Consumer<? super T> consumer) {
        this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(cRRRHIIOROHIIOHRHHHRHOHIHCROHC -> cRRRHIIOROHIIOHRHHHRHOHIHCROHC.forEach(consumer));
    }

    @Override
    @Generated
    public int size() {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.size();
    }

    @Override
    @Generated
    public boolean isEmpty() {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.isEmpty();
    }

    @Override
    @Generated
    public boolean contains(Object object) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.contains(object);
    }

    @Override
    @Generated
    public Object[] toArray() {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.toArray();
    }

    @Override
    @Generated
    public <E> E[] toArray(E[] EArray) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.toArray(EArray);
    }

    @Override
    @Generated
    public boolean containsAll(Collection<?> collection) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.containsAll(collection);
    }

    @Override
    @Generated
    public int indexOf(Object object) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.indexOf(object);
    }

    @Override
    @Generated
    public int lastIndexOf(Object object) {
        return this.RIOOIOHROCRHHHHOHCIOCCRIORHOOO.lastIndexOf(object);
    }

    @Override
    @NotNull
    public /* synthetic */ List subList(int n, int n2) {
        return this.OCHHHHHRIHRHHOORORCIHOOOIOHIRC(n, n2);
    }
}

