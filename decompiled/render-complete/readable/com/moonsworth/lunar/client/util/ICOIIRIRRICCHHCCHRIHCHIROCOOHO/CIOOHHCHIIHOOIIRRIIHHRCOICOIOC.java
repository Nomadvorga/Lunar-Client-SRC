/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.util.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<K, V>
implements Map<K, V> {
    private final Map<K, V> ORCCIHHORRRCHCOIOCIRRIIHRHCCIC = new HashMap();
    private Collection<V> values;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public int size() {
        if (this.values == null) {
            return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.size();
        }
        return this.values.size();
    }

    @Override
    public boolean isEmpty() {
        if (this.values == null) {
            return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.isEmpty();
        }
        return this.values.isEmpty();
    }

    @Override
    public boolean containsKey(Object object) {
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.containsKey(object);
    }

    @Override
    public boolean containsValue(Object object) {
        if (this.values == null) {
            return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.containsValue(object);
        }
        return this.values.contains(object);
    }

    @Override
    public V get(Object object) {
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.get(object);
    }

    @Override
    @Nullable
    public V put(K k, V v) {
        this.values = null;
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.put(k, v);
    }

    @Override
    public V remove(Object object) {
        this.values = null;
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.remove(object);
    }

    @Override
    public void putAll(@NotNull Map<? extends K, ? extends V> map) {
        this.values = null;
        this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.putAll(map);
    }

    @Override
    public void clear() {
        this.values = null;
        this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.clear();
    }

    @Override
    @NotNull
    public Set<K> keySet() {
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.keySet();
    }

    @Override
    @NotNull
    public Collection<V> values() {
        if (this.values == null) {
            this.values = Collections.unmodifiableList(new ArrayList<V>(this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.values()));
        }
        return this.values;
    }

    @Override
    @NotNull
    public Set<Map.Entry<K, V>> entrySet() {
        return this.ORCCIHHORRRCHCOIOCIRRIIHRHCCIC.entrySet();
    }
}

