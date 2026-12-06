package dev.renderhud.inventorypack;

import dev.lunarmodules.modules.inventorymod.InventoryTraits;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

/** One fastutil store per feature node, created once for the lifetime of the client runtime. */
final class InventoryPackTraits implements InventoryTraits.Backend {
    private final Int2ObjectOpenHashMap<Object> values = new Int2ObjectOpenHashMap<>(2);
    static InventoryTraits create() { return new InventoryTraits(new InventoryPackTraits()); }
    public Object get(int id) { return values.get(id); }
    public void put(int id, Object value) { values.put(id, value); }
    public Object remove(int id) { return values.remove(id); }
    public int size() { return values.size(); }
    public Object computeIfPresent(int id, IntFunction<Object> factory) {
        return values.computeIfPresent(id, (key, previous) -> factory.apply(key));
    }
    public Object computeIfAbsent(int id, IntFunction<Object> factory) { return values.computeIfAbsent(id, factory); }
    public List<Integer> ids() { return new ArrayList<>(values.keySet()); }
    public List<Object> values() { return new ArrayList<>(values.values()); }
}
