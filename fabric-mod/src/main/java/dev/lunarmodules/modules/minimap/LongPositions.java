package dev.lunarmodules.modules.minimap;

import java.util.ArrayList;
import java.util.List;

/** JDK-only long set with the statically captured fastutil 8.5.15 bucket traversal. */
final class LongPositions {
    private long[] keys = new long[32]; private int size; private boolean zero;
    static int hash(long key) { long h = key * -7046029254386353131L; h ^= h >>> 32; return (int)(h ^ h >>> 16); }
    boolean contains(long key) {
        if (key == 0) return zero;
        int p = hash(key) & keys.length - 1;
        while (keys[p] != 0) { if (keys[p] == key) return true; p = p + 1 & keys.length - 1; }
        return false;
    }
    boolean add(long key) {
        if (contains(key)) return false;
        if (key == 0) zero = true; else insert(key);
        if (size++ >= Math.min(keys.length - 1, (int)Math.ceil(keys.length * .75f))) rehash(keys.length * 2);
        return true;
    }
    private void insert(long key) {
        int p = hash(key) & keys.length - 1;
        while (keys[p] != 0) p = p + 1 & keys.length - 1;
        keys[p] = key;
    }
    boolean remove(long key) {
        if (!contains(key)) return false;
        if (key == 0) zero = false;
        else {
            int mask = keys.length - 1, p = hash(key) & mask;
            while (keys[p] != key) p = p + 1 & mask;
            for (;;) {
                int last = p; p = p + 1 & mask; long current;
                while ((current = keys[p]) != 0) {
                    int home = hash(current) & mask;
                    if (last <= p ? last >= home || home > p : last >= home && home > p) break;
                    p = p + 1 & mask;
                }
                if (current == 0) { keys[last] = 0; break; }
                keys[last] = current;
            }
        }
        size--;
        if (keys.length > 32 && size < (int)Math.ceil(keys.length * .75f) / 4) rehash(keys.length / 2);
        return true;
    }
    private void rehash(int capacity) {
        List<Long> old = values(); keys = new long[capacity];
        for (long key : old) if (key != 0) insert(key);
    }
    List<Long> values() {
        List<Long> result = new ArrayList<>(); if (zero) result.add(0L);
        for (int i = keys.length; i-- != 0;) if (keys[i] != 0) result.add(keys[i]); return result;
    }
    void clear() { java.util.Arrays.fill(keys, 0); zero = false; size = 0; }
    boolean isEmpty() { return size == 0; }
}
