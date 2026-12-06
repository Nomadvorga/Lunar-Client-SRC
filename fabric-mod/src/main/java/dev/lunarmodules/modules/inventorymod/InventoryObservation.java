package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.locks.ReentrantLock;

/** Local C_02684 instrumentation target. Reads of portable values call read()
 * explicitly, replacing the original bytecode-injected observation hook. */
public final class InventoryObservation {
    private InventoryObservation(){}
    public interface Source {void addObserver(Runnable listener);void removeObserver(Runnable listener);}
    private static Set<Source> collecting;
    private static final ReentrantLock lock=new ReentrantLock();
    public static void read(Source source){if(collecting!=null&&lock.isHeldByCurrentThread())collecting.add(source);}
    static <T> T locked(Supplier<T> action){lock.lock();try{return action.get();}finally{lock.unlock();}}
    static void locked(Runnable action){locked(()->{action.run();return null;});}
    public static final class Tracker {
        private final Set<Source> observed=Collections.newSetFromMap(new IdentityHashMap<>());private final Runnable changed;
        public Tracker(Runnable changed){this.changed=Objects.requireNonNull(changed);}
        /** No finally reset: a failed supplier leaves the source collection
         * installed, matching C_02684's reached mutations and failure order. */
        public <T> T evaluate(Supplier<T> supplier){return locked(()->{Set<Source> next=Collections.newSetFromMap(new IdentityHashMap<>());collecting=next;T result=supplier.get();collecting=null;Iterator<Source> iterator=observed.iterator();while(iterator.hasNext()){Source source=iterator.next();if(!next.contains(source)){source.removeObserver(changed);iterator.remove();}}for(Source source:next)if(observed.add(source))source.addObserver(changed);return result;});}
        public int observedCount(){return observed.size();}
    }
    /** Typed external observation (e.g. current server/location identity).
     * Subscription discovery and delivery remain local. */
    public static final class Cell<T> implements Source {
        private T value;private final InventoryListenerList<Runnable> listeners=new InventoryListenerList<>();private final InventoryLifecycle.Dependency owner;
        public Cell(T value){this(null,value);}public Cell(InventoryLifecycle.Dependency owner,T value){this.owner=owner;this.value=value;}public T get(){read(this);return value;}
        public void set(T next){locked(()->{if(next!=value){value=next;listeners.forEach(Runnable::run);}});}
        public void addObserver(Runnable listener){listeners.add(listener);if(owner!=null)owner.retain();}public void removeObserver(Runnable listener){listeners.remove(listener);if(owner!=null)owner.release();}public int observers(){return listeners.size();}
    }
}
