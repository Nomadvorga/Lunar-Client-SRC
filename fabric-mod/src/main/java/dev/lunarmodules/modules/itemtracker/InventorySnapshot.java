package dev.lunarmodules.modules.itemtracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** C_03181 aggregation; mirrors fastutil's open-addressed name table traversal (descending bucket order). */
final class InventorySnapshot {
    private record SlotCount(int slot, int count) {}
    private String[] keys = new String[32];
    private final Map<String, List<SlotCount>> values = new java.util.HashMap<>();
    InventorySnapshot() {}
    InventorySnapshot(InventorySnapshot source) {
        // fastutil putAll constructs a fresh default map then inserts in source key iteration order.
        int capacity = 32;
        while (capacity < Math.ceil(source.values.size() / .75f)) capacity *= 2;
        keys = new String[capacity];
        for (String key : source.keys()) put(key, source.values.get(key));
    }
    private static int hash(String key) { int h = key.hashCode() * 0x9E3779B9; return h ^ h >>> 16; }
    private void insertKey(String key) {
        int mask = keys.length - 1, slot = hash(key) & mask;
        while (keys[slot] != null) slot = slot + 1 & mask;
        keys[slot] = key;
    }
    private void put(String key, List<SlotCount> list) {
        if (!values.containsKey(key)) {
            insertKey(key); int oldSize = values.size(); values.put(key, list);
            if (oldSize >= Math.min(keys.length - 1, (int)Math.ceil(keys.length * .75))) rehash(keys.length * 2);
        }
    }
    private void rehash(int size) {
        List<String> old = keys(); keys = new String[size];
        for (String key : old) insertKey(key);
    }
    void add(String key, int slot, int count) {
        List<SlotCount> list = values.get(key);
        if (list == null) { list = new ArrayList<>(); put(key, list); }
        list.add(new SlotCount(slot, count));
    }
    List<String> keys() {
        List<String> result = new ArrayList<>();
        for (int i = keys.length; i-- != 0;) if (keys[i] != null) result.add(keys[i]);
        return result;
    }
    int total(String key) { return count(key, Map.of()); }
    int count(String key, Map<Integer, Boolean> ignored) {
        List<SlotCount> list = values.get(key); if (list == null) return 0;
        int result = 0;
        for (SlotCount entry : list) if (!ignored.getOrDefault(entry.slot(), false)) result += entry.count();
        return result;
    }
    void remove(String key) {
        if (values.remove(key) == null) return;
        int mask = keys.length - 1, pos = hash(key) & mask;
        while (!key.equals(keys[pos])) pos = pos + 1 & mask;
        for (;;) {
            int last = pos; pos = pos + 1 & mask;
            String current;
            while ((current = keys[pos]) != null) {
                int home = hash(current) & mask;
                if (last <= pos ? last >= home || home > pos : last >= home && home > pos) break;
                pos = pos + 1 & mask;
            }
            if (current == null) { keys[last] = null; break; }
            keys[last] = current;
        }
        if (keys.length > 32 && values.size() < (int)Math.ceil(keys.length * .75) / 4) rehash(keys.length / 2);
    }
}
