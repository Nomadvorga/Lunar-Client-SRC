/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;

public class HHOROIOROHOCRHCRCCCHORRCIORIRI<T>
implements Map<Integer, T> {
    private final Consumer<Consumer<Map<Integer, T>>> CHHRRIRHCCIOIORCOHCRHHCCIHCCIH;
    private final T[] HHHRHHOOICHICIORCORRRIHHCRORIH;
    private int size = 0;

    public HHOROIOROHOCRHCRCCCHORRCIORIRI(int n, Consumer<Consumer<Map<Integer, T>>> consumer) {
        super();
        this.HHHRHHOOICHICIORCORRRIHHCRORIH = new Object[n];
        this.CHHRRIRHCCIOIORCOHCRHHCCIHCCIH = consumer2 -> {
            System.out.println("overflowed");
            consumer.accept((Consumer)consumer2);
        };
    }

    @Override
    public T get(Object object) {
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        if (object instanceof Integer) {
            Integer n = (Integer)object;
            int n2 = n;
            if (n2 >= TArray.length || n2 < 0) {
                return null;
            }
            return TArray[n2];
        }
        return null;
    }

    @Override
    public T put(Integer n, T t2) {
        if (n == null || t2 == null) {
            throw new IllegalArgumentException("Null keys or values are not permitted");
        }
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        int n2 = n;
        if (n2 < TArray.length && n2 >= 0) {
            T t3 = TArray[n2];
            TArray[n2] = t2;
            if (t3 == null) {
                ++this.size;
            }
            return t3;
        }
        this.CHHRRIRHCCIOIORCOHCRHHCCIHCCIH.accept(map -> {
            map.putAll(this);
            map.put(n, t2);
        });
        return null;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override
    public boolean containsKey(Object object) {
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        if (object instanceof Integer) {
            Integer n = (Integer)object;
            int n2 = n;
            if (n2 >= TArray.length || n2 < 0) {
                return false;
            }
            return TArray[n2] != null;
        }
        return false;
    }

    @Override
    public boolean containsValue(Object object) {
        if (object == null) {
            return false;
        }
        for (T t2 : this.HHHRHHOOICHICIORCORRRIHHCRORIH) {
            if (t2 == null || !t2.equals(object)) continue;
            return true;
        }
        return false;
    }

    @Override
    public T remove(Object object) {
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        if (object instanceof Integer) {
            Integer n = (Integer)object;
            int n2 = n;
            if (n2 >= TArray.length || n2 < 0) {
                return null;
            }
            T t2 = TArray[n2];
            if (t2 != null) {
                --this.size;
            }
            TArray[n2] = null;
            return t2;
        }
        return null;
    }

    @Override
    public void putAll(@NotNull Map<? extends Integer, ? extends T> map) {
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        for (Map.Entry<Integer, T> entry : map.entrySet()) {
            if (entry.getKey() < TArray.length) continue;
            this.CHHRRIRHCCIOIORCOHCRHHCCIHCCIH.accept(map2 -> {
                map2.putAll(map);
                map2.putAll(this);
            });
            return;
        }
        for (Map.Entry<Integer, T> entry : map.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public void clear() {
        T[] TArray = this.HHHRHHOOICHICIORCORRRIHHCRORIH;
        int n = TArray.length;
        for (int i = 0; i < n; ++i) {
            TArray[i] = null;
        }
    }

    @Override
    @NotNull
    public Set<Integer> keySet() {
        return new AbstractSet<Integer>(){

            @Override
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>(){
                    private final Iterator<Map.Entry<Integer, T>> it;
                    {
                        this.it = HHOROIOROHOCRHCRCCCHORRCIORIRI.this.entrySet().iterator();
                    }

                    @Override
                    public boolean hasNext() {
                        return this.it.hasNext();
                    }

                    @Override
                    public Integer java_lang_Integer_next() {
                        return this.it.next().getKey();
                    }

                    @Override
                    public void remove() {
                        this.it.remove();
                    }

                    @Override
                    public Object java_lang_Object_next() {
                        return this.java_lang_Integer_next();
                    }
                };
            }

            @Override
            public int size() {
                return HHOROIOROHOCRHCRCCCHORRCIORIRI.this.size();
            }
        };
    }

    @Override
    @NotNull
    public Collection<T> values() {
        return new AbstractCollection<T>(){

            @Override
            public Iterator<T> iterator() {
                return new Iterator<T>(){
                    private final Iterator<Map.Entry<Integer, T>> IRIHIOHHIOICCCICCCICRCRRHCCCOH;
                    {
                        this.IRIHIOHHIOICCCICCCICRCRRHCCCOH = HHOROIOROHOCRHCRCCCHORRCIORIRI.this.entrySet().iterator();
                    }

                    @Override
                    public boolean hasNext() {
                        return this.IRIHIOHHIOICCCICCCICRCRRHCCCOH.hasNext();
                    }

                    @Override
                    public T next() {
                        return this.IRIHIOHHIOICCCICCCICRCRRHCCCOH.next().getValue();
                    }

                    @Override
                    public void remove() {
                        this.IRIHIOHHIOICCCICCCICRCRRHCCCOH.remove();
                    }
                };
            }

            @Override
            public int size() {
                return HHOROIOROHOCRHCRCCCHORRCIORIRI.this.size;
            }
        };
    }

    @Override
    @NotNull
    public Set<Map.Entry<Integer, T>> entrySet() {
        return new AbstractSet<Map.Entry<Integer, T>>(){

            @Override
            public Iterator<Map.Entry<Integer, T>> iterator() {
                return new Iterator<Map.Entry<Integer, T>>(){
                    private int i;
                    private int offset;
                    {
                        this.i = 0;
                        this.offset = 0;
                    }

                    @Override
                    public boolean hasNext() {
                        return this.i < HHOROIOROHOCRHCRCCCHORRCIORIRI.this.size;
                    }

                    @Override
                    public Map.Entry<Integer, T> next() {
                        Object t2;
                        T[] TArray = HHOROIOROHOCRHCRCCCHORRCIORIRI.this.HHHRHHOOICHICIORCORRRIHHCRORIH;
                        while ((t2 = TArray[this.offset]) == null) {
                            ++this.offset;
                            if (this.offset < TArray.length) continue;
                        }
                        ++this.i;
                        return new AbstractMap.SimpleEntry(this.offset++, t2);
                    }

                    @Override
                    public void remove() {
                        HHOROIOROHOCRHCRCCCHORRCIORIRI.this.remove(this.offset);
                    }

                    @Override
                    public Object next() {
                        return this.next();
                    }
                };
            }

            @Override
            public int size() {
                return HHOROIOROHOCRHCRCCCHORRCIORIRI.this.size;
            }
        };
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof HHOROIOROHOCRHCRCCCHORRCIORIRI) {
            HHOROIOROHOCRHCRCCCHORRCIORIRI hHOROIOROHOCRHCRCCCHORRCIORIRI = (HHOROIOROHOCRHCRCCCHORRCIORIRI)object;
            return this.entrySet().equals(hHOROIOROHOCRHCRCCCHORRCIORIRI.entrySet());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.HHHRHHOOICHICIORCORRRIHHCRORIH);
    }

    @Override
    public Object put(Object object, Object object2) {
        return this.put((Integer)object, object2);
    }
}

