package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.Function;
import java.util.function.Consumer;

/** C_04617/C_04630 registry rules used by Inventory feature attachments. */
public final class InventoryTraits {
    public static final class Key<T> {
        private final String name;private final int id;private final Rules rules;
        private static int anonymousId=1024;
        public Key(){this(null,anonymousId++,new Rules());}
        private Key(String name,int id,Rules rules){this.name=name;this.id=id;this.rules=rules;}
        public String name(){return name;}public int id(){return id;}
    }
    public static final class Rules {
        private final List<Key<?>> conflicts=new ArrayList<>(),requires=new ArrayList<>(),removes=new ArrayList<>();
        public Rules conflicts(Key<?>... keys){conflicts.addAll(List.of(keys));return this;}
        public Rules requires(Key<?>... keys){requires.addAll(List.of(keys));return this;}
        public Rules removes(Key<?>... keys){removes.addAll(List.of(keys));return this;}
        private Rules snapshot(){Rules copy=new Rules();copy.conflicts.addAll(conflicts);copy.requires.addAll(requires);copy.removes.addAll(removes);return copy;}
    }
    public static final class Registry {
        private final Map<String,Key<?>> keys=new HashMap<>();
        public <T> Key<T> register(String name){return register(name,rules->{});}
        public <T> Key<T> register(String name,Consumer<Rules> configure){if(keys.containsKey(name))throw new IllegalArgumentException("Trait type with id "+name+" already exists!");Rules rules=new Rules();configure.accept(rules);Key<T> key=new Key<>(name,keys.size(),rules.snapshot());keys.put(name,key);return key;}
        public int size(){return keys.size();}public Key<?> get(String name){return keys.get(name);}
    }
    public static final class ConstraintFailure extends Exception {
        private ConstraintFailure(String message){super(message);}
    }
    public enum Change { TRAIT_SET,TRAIT_REMOVED,TRAIT_REMOVED_CONDITIONALLY }
    @FunctionalInterface public interface Listener<T> {void changed(Change change,T previous,T next);}
    /** Exact library behavior may be injected without delegating trait policy.
     * Compute must own callback execution, publication and structural failures. */
    public interface Backend {
        Object get(int id);void put(int id,Object value);Object remove(int id);int size();
        Object computeIfPresent(int id,java.util.function.IntFunction<Object> factory);
        Object computeIfAbsent(int id,java.util.function.IntFunction<Object> factory);
        List<Integer> ids();List<Object> values();
    }
    public InventoryTraits(){this(new InventoryTraitMap());}
    public InventoryTraits(Backend backend){values=Objects.requireNonNull(backend);}
    private final Backend values;private final Map<Integer,Key<?>> types=new HashMap<>();
    private final Map<Integer,List<Listener<?>>> listeners=new HashMap<>();
    @SuppressWarnings("unchecked") public <T> T get(Key<T> key){return (T)values.get(key.id);}
    public boolean contains(Key<?> key){return values.get(key.id)!=null;}
    public <T> void listen(Key<T> key,Listener<T> listener){listeners.computeIfAbsent(key.id,k->new ArrayList<>()).add(listener);}
    public <T> void removeListener(Key<T> key,Listener<T> listener){List<Listener<?>> list=listeners.get(key.id);if(list!=null)list.remove(listener);}
    private void publish(Key<?> key,Object next){types.put(key.id,key);values.put(key.id,next);}
    public <T> T put(Key<T> key,T next){T previous=get(key);publish(key,next);if(previous!=null||next!=null)notify(key,previous,next,next==null?Change.TRAIT_REMOVED:Change.TRAIT_SET);if((previous==null)==(next!=null))checkRules(previous==null,key);return previous;}
    @SuppressWarnings("unchecked") public <T> T ifPresent(Key<T> key,Function<Key<T>,T> factory){T previous=get(key);return (T)values.computeIfPresent(key.id,id->{T next=factory.apply(key);notify(key,previous,next,Change.TRAIT_SET);types.put(key.id,key);return next;});}
    @SuppressWarnings("unchecked") public <T> T ifAbsent(Key<T> key,Function<Key<T>,T> factory){T next=(T)values.computeIfAbsent(key.id,id->{T value=factory.apply(key);notify(key,null,value,Change.TRAIT_SET);types.put(key.id,key);return value;});checkRules(true,key);return next;}
    public <T> T remove(Key<T> key){T previous=get(key);values.remove(key.id);if(previous!=null){notify(key,previous,null,Change.TRAIT_REMOVED);checkRules(false,key);}return previous;}
    public int size(){return values.size();}public List<Object> values(){return values.values();}
    private void checkRules(boolean added,Key<?> changed){
        for(int id:values.ids()){
            Key<?> key=types.get(id);
            Rules rules=key.rules;
            for(Key<?> other:rules.conflicts)if(contains(other))InventoryTraits.<RuntimeException>raise(new ConstraintFailure("Conflicting Trait Types found: "+key.name+" and "+other.name));
            if(!added||key==changed)for(Key<?> other:rules.requires)if(!contains(other))InventoryTraits.<RuntimeException>raise(new ConstraintFailure("Trait Type '"+key.name+"' requires trait type '"+other.name+"' to also be set."));
            if(added)for(Key<?> other:rules.removes){Object previous=values.remove(other.id);if(previous!=null)conditional(key,previous);}
        }
    }
    @SuppressWarnings({"rawtypes","unchecked"}) private void conditional(Key<?> key,Object previous){notify((Key)key,previous,null,Change.TRAIT_REMOVED_CONDITIONALLY);}
    @SuppressWarnings("unchecked") private static <E extends Throwable> void raise(Throwable failure)throws E{throw (E)failure;}
    @SuppressWarnings("unchecked") private <T> void notify(Key<T> key,T previous,T next,Change change){List<Listener<?>> list=listeners.get(key.id);if(list!=null)for(int n=list.size()-1;n>=0;n--)((Listener<T>)list.get(n)).changed(change,previous,next);}
}
