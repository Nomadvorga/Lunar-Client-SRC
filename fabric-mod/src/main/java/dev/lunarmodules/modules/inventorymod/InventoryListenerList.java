package dev.lunarmodules.modules.inventorymod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Inventory-local C_04890 traversal: copy on mutation during a delivery,
 * and retain the observed view if a callback throws. */
final class InventoryListenerList<T> {
    private List<T> values=new ArrayList<>(0),observed;
    private void writable(){if(observed==values){values=new ArrayList<>(values);observed=null;}}
    void add(T value){writable();values.add(value);}
    void remove(T value){writable();values.remove(value);}
    int size(){return values.size();}
    void forEach(Consumer<T> action){List<T> previous=observed,snapshot=values;observed=values;snapshot.forEach(action);if(observed==values)observed=previous;}
}
