package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Function;

/** Local C_04617 mutation/listener/dependency orchestration. The private table's
 * used owner operations are compared with pinned fastutil 8.5.15, including live
 * iteration and saved-slot remapping. The original library version is unknown. */
public final class TraitMap {
    public static final class Key<T> {
        private final int id;
        private final String name;
        private Key(int id,String name){this.id=id;this.name=name;}
        public int id(){return id;}
        public String name(){return name;}
        @Override public String toString(){return name;}
    }
    public enum Relation { CONFLICTS, REQUIRES, REMOVE }
    public enum Reason { TRAIT_SET, TRAIT_REMOVED, TRAIT_REMOVED_CONDITIONALLY }
    /** C_04620 and its two checked failure types; mutation APIs do not wrap them. */
    public static abstract class ValidationException extends Exception {
        public ValidationException(String message){super(message);}
    }
    public static final class ConflictingTraitsException extends ValidationException {
        public ConflictingTraitsException(String source,String target){super("Conflicting Trait Types found: "+source+" and "+target);}
    }
    public static final class RequiredTraitException extends ValidationException {
        public RequiredTraitException(String source,String target){super("Trait Type '"+source+"' requires trait type '"+target+"' to also be set.");}
    }
    @SuppressWarnings("unchecked") private static <E extends Throwable> RuntimeException propagate(ValidationException error) throws E {throw (E)error;}
    @FunctionalInterface public interface Listener {
        void changed(Reason reason,Object previous,Object next);
    }
    public record Entry(int id,Object value) { }
    public static final class Registry {
        private final Map<String,Key<?>> names=new HashMap<>();
        private final List<Key<?>> keys=new ArrayList<>();
        private final Map<Integer,EnumMap<Relation,int[]>> relations=new HashMap<>();
        public <T> Key<T> register(String name){
            if(names.containsKey(name))throw new IllegalArgumentException("Trait type with id "+name+" already exists!");
            Key<T> key=new Key<>(names.size(),name);names.put(name,key);keys.add(key);return key;
        }
        public void relation(Key<?> source,Relation relation,Key<?>... targets){
            EnumMap<Relation,int[]> rules=relations.computeIfAbsent(source.id(),ignored->new EnumMap<>(Relation.class));
            int[] previous=rules.get(relation);int before=previous==null?0:previous.length;
            int[] result=previous==null?new int[targets.length]:Arrays.copyOf(previous,before+targets.length);
            for(int i=0;i<targets.length;i++)result[before+i]=targets[i].id();
            rules.put(relation,result);
        }
        public Key<?> key(int id){return keys.get(id);}
        public int size(){return names.size();}
    }

    private final Registry registry;
    private final IntTable values=new IntTable();
    private Map<Integer,List<Listener>> listeners;
    public TraitMap(Registry registry){this.registry=Objects.requireNonNull(registry);}
    public Registry registry(){return registry;}
    @SuppressWarnings("unchecked") public <T> T get(Key<T> key){return (T)values.get(key.id());}
    public Object get(int id){return values.get(id);}
    public boolean has(Key<?> key){return get(key)!=null;}
    public int size(){return values.size;}
    public boolean isEmpty(){return size()==0;}
    public List<Integer> keys(){return values.keys();}
    public List<Entry> entries(){
        List<Entry> result=new ArrayList<>(size());IntTable.Cursor cursor=values.new Cursor();
        while(cursor.hasNext()){int position=cursor.nextIndex();result.add(new Entry(values.keys[position],values.values[position]));}
        return result;
    }
    public Collection<?> values(){
        return new AbstractCollection<Object>() {
            @Override public int size(){return TraitMap.this.size();}
            @Override public Iterator<Object> iterator(){
                IntTable.Cursor cursor=values.new Cursor();
                return new Iterator<>() {
                    public boolean hasNext(){return cursor.hasNext();}
                    public Object next(){return values.values[cursor.nextIndex()];}
                    public void remove(){cursor.remove();}
                };
            }
        };
    }

    /** Storage is published before notification, then dependencies are checked. */
    @SuppressWarnings("unchecked") public <T> T put(Key<T> key,T value){return (T)set(key.id(),value);}
    public Object set(int id,Object value){
        Object previous=values.put(id,value);
        if(previous!=null||value!=null)notify(id,previous,value,value==null?Reason.TRAIT_REMOVED:Reason.TRAIT_SET);
        if((previous==null)==(value!=null))validate(previous==null,id);
        return previous;
    }

    /** C_04617.m_24103 notifies inside the remapping function, before storage. */
    @SuppressWarnings("unchecked") public <T> T replacePresent(Key<T> key,Function<Key<T>,T> factory){
        int position=values.find(key.id());
        if(position<0)return null;
        Object previous=values.values[position];if(previous==null)return null;
        T next=factory.apply(key);notify(key.id(),previous,next,Reason.TRAIT_SET);
        // fastutil keeps the pre-callback position, even if the callback rehashes.
        if(next==null){if(key.id()==0)values.removeZero();else values.removeAt(position);}
        else values.values[position]=next;
        return next;
    }

    /** C_04617.m_24104 validates even when no factory call is necessary. */
    @SuppressWarnings("unchecked") public <T> T computeIfAbsent(Key<T> key,Function<Key<T>,T> factory){
        Object next;int position=values.find(key.id());
        if(position>=0)next=values.values[position];
        else {next=factory.apply(key);notify(key.id(),null,next,Reason.TRAIT_SET);values.insert(-position-1,key.id(),next);}
        validate(true,key.id());return (T)next;
    }
    @SuppressWarnings("unchecked") public <T> T remove(Key<? extends T> key){
        Object previous=values.remove(key.id());
        if(previous!=null){notify(key.id(),previous,null,Reason.TRAIT_REMOVED);validate(false,key.id());}
        return (T)previous;
    }
    public void listen(Key<?> key,Listener listener){
        if(listeners==null)listeners=new HashMap<>();
        listeners.computeIfAbsent(key.id(),ignored->new ArrayList<>()).add(listener);
    }
    public void unlisten(Key<?> key,Listener listener){
        if(listeners!=null){List<Listener> found=listeners.get(key.id());if(found!=null)found.remove(listener);}
    }
    public int listenerCount(Key<?> key){List<Listener> found=listeners==null?null:listeners.get(key.id());return found==null?0:found.size();}
    private void notify(int id,Object previous,Object next,Reason reason){
        List<Listener> found=listeners==null?null:listeners.get(id);
        if(found!=null)for(int index=found.size()-1;index>=0;index--)found.get(index).changed(reason,previous,next);
    }
    private void validate(boolean adding,int changedId){
        // The original snapshots key membership but reads current values per rule.
        for(int id:keys()){
            EnumMap<Relation,int[]> rules=registry.relations.get(id);
            if(rules==null)continue;
            for(var rule:rules.entrySet())switch(rule.getKey()){
                case CONFLICTS -> {for(int target:rule.getValue())if(get(target)!=null)throw TraitMap.<RuntimeException>propagate(new ConflictingTraitsException(registry.key(id).name(),registry.key(target).name()));}
                case REQUIRES -> {
                    if(!adding||changedId!=-1&&id==changedId)
                        for(int target:rule.getValue())if(get(target)==null)throw TraitMap.<RuntimeException>propagate(new RequiredTraitException(registry.key(id).name(),registry.key(target).name()));
                }
                case REMOVE -> {
                    if(adding)for(int target:rule.getValue()){
                        Object removed=values.remove(target);
                        // Source uses the rule OWNER id, not the removed target id.
                        if(removed!=null)notify(id,removed,null,Reason.TRAIT_REMOVED_CONDITIONALLY);
                    }
                }
            }
        }
    }

    /** Narrow integer storage: zero key first, then descending hash slots. */
    private static final class IntTable {
        private int[] keys=new int[5];
        private Object[] values=new Object[5];
        private int capacity=4,mask=3,maxFill=3,size;
        private boolean zero;
        private static int mix(int value){int hash=value*0x9e3779b9;return hash^(hash>>>16);}
        private int find(int key){
            if(key==0)return zero?capacity:-(capacity+1);
            int position=mix(key)&mask,current=keys[position];
            if(current==0)return -(position+1);
            if(current==key)return position;
            while((current=keys[position=(position+1)&mask])!=0)if(current==key)return position;
            return -(position+1);
        }
        private Object get(int key){int position=find(key);return position<0?null:values[position];}
        private Object put(int key,Object value){
            int position=find(key);
            if(position>=0){Object previous=values[position];values[position]=value;return previous;}
            insert(-position-1,key,value);
            return null;
        }
        private void insert(int position,int key,Object value){
            if(position==capacity)zero=true;keys[position]=key;values[position]=value;
            if(size++>=maxFill)rehash(arraySize(size+1));
        }
        private Object remove(int key){
            int position=find(key);if(position<0)return null;
            return key==0?removeZero():removeAt(position);
        }
        private Object removeAt(int position){
            Object previous=values[position];values[position]=null;size--;shift(position);
            if(capacity>16&&size<maxFill/4)rehash(capacity/2);
            return previous;
        }
        private Object removeZero(){
            zero=false;Object previous=values[capacity];values[capacity]=null;size--;
            if(capacity>16&&size<maxFill/4)rehash(capacity/2);
            return previous;
        }
        private void shift(int position){
            int last,current;
            for(;;){
                position=((last=position)+1)&mask;
                for(;;){
                    if((current=keys[position])==0){keys[last]=0;values[last]=null;return;}
                    int slot=mix(current)&mask;
                    if(last<=position?last>=slot||slot>position:last>=slot&&slot>position)break;
                    position=(position+1)&mask;
                }
                keys[last]=current;values[last]=values[position];
            }
        }
        private static int arraySize(int expected){
            long needed=Math.max(2L,(long)Math.ceil(expected/0.75d));
            int result=2;while(result<needed){if(result>=1<<30)throw new IllegalArgumentException("Too many traits");result<<=1;}return result;
        }
        private void rehash(int nextCapacity){
            int[] oldKeys=keys;Object[] oldValues=values;int oldCapacity=capacity;
            int[] nextKeys=new int[nextCapacity+1];Object[] nextValues=new Object[nextCapacity+1];int nextMask=nextCapacity-1;
            int position=oldCapacity;
            for(int remaining=zero?size-1:size;remaining--!=0;){
                while(oldKeys[--position]==0){}
                int slot=mix(oldKeys[position])&nextMask;while(nextKeys[slot]!=0)slot=(slot+1)&nextMask;
                nextKeys[slot]=oldKeys[position];nextValues[slot]=oldValues[position];
            }
            nextValues[nextCapacity]=oldValues[oldCapacity];keys=nextKeys;values=nextValues;capacity=nextCapacity;mask=nextMask;maxFill=Math.min((int)Math.ceil(nextCapacity*0.75d),nextCapacity-1);
        }
        private List<Integer> keys(){
            // C_04617 validation snapshots its IntSet into an exactly sized int[].
            int[] snapshot=new int[size];int index=0;Cursor cursor=new Cursor();
            while(cursor.hasNext())snapshot[index++]=keys[cursor.nextIndex()];
            List<Integer> result=new ArrayList<>(snapshot.length);for(int key:snapshot)result.add(key);return result;
        }
        /** Live table scan with the reference iterator's initial count and zero flag.
         * View removal bypasses owner notifications/validation. It ordinarily keeps
         * capacity; only removal of a wrapped key uses the map's shrink path. */
        private final class Cursor {
            private int position=capacity,last=-1,remaining=size;
            private boolean returnZero=zero;
            private List<Integer> wrapped;
            private boolean hasNext(){return remaining!=0;}
            private int nextIndex(){
                if(!hasNext())throw new NoSuchElementException();remaining--;
                if(returnZero){returnZero=false;return last=capacity;}
                int[] currentKeys=keys;
                for(;;){
                    if(--position<0){
                        last=Integer.MIN_VALUE;int key=wrapped.get(-position-1),slot=mix(key)&mask;
                        while(key!=currentKeys[slot])slot=(slot+1)&mask;return slot;
                    }
                    if(currentKeys[position]!=0)return last=position;
                }
            }
            private void remove(){
                if(last==-1)throw new IllegalStateException();
                if(last==capacity){zero=false;values[capacity]=null;}
                else if(position>=0)shiftForIterator(last);
                else {IntTable.this.remove(wrapped.get(-position-1));last=-1;return;}
                size--;last=-1;
            }
            private void shiftForIterator(int position){
                int[] currentKeys=keys;Object[] currentValues=values;int last,current;
                for(;;){
                    position=((last=position)+1)&mask;
                    for(;;){
                        if((current=currentKeys[position])==0){currentKeys[last]=0;currentValues[last]=null;return;}
                        int slot=mix(current)&mask;
                        if(last<=position?last>=slot||slot>position:last>=slot&&slot>position)break;
                        position=(position+1)&mask;
                    }
                    if(position<last){if(wrapped==null)wrapped=new ArrayList<>(2);wrapped.add(currentKeys[position]);}
                    currentKeys[last]=current;currentValues[last]=currentValues[position];
                }
            }
        }
    }
}
