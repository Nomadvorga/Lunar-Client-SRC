package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** The C_04834.m_26257(null) refresh route used by feature enable transitions.
 * Discovery, grouping, removal and shared badge sets are local. Native key/name
 * observations and publishing the native badge/reset primitives are adapters. */
public final class KeyClashes {
    public enum Kind { CHORD, NATIVE_SETTING, VANILLA }
    public record Key(String name,boolean shift,boolean alt,boolean control) {
        public Key(String name){this(name,false,false,false);}
    }
    public record Descriptor(String id,boolean lunar,Binding binding) { }
    public static final class Binding {
        private final Kind kind;
        private final String id;
        private final Supplier<String> name;
        private final Supplier<Key> key;
        private final BooleanSupplier enabled,hidden,active,excluded;
        private final Consumer<Set<Descriptor>> badges;
        public Binding(Kind kind,String id,Supplier<String> name,Supplier<Key> key,
                       BooleanSupplier enabled,BooleanSupplier hidden,
                       BooleanSupplier active,BooleanSupplier excluded,
                       Consumer<Set<Descriptor>> badges){
            this.kind=kind;this.id=id;this.name=name;this.key=key;
            this.enabled=enabled;this.hidden=hidden;this.active=active;this.excluded=excluded;this.badges=badges;
        }
        public Kind kind(){return kind;}
        public String id(){return id;}
        private boolean hidden(){return !enabled.getAsBoolean()||hidden.getAsBoolean();}
    }
    /** Mutable registry lists preserve registration order and live source reads. */
    public final List<Binding> chords=new ArrayList<>();
    public final Map<Binding,Binding> nativeSettings=new LinkedHashMap<>();
    public final List<Binding> vanilla=new ArrayList<>();
    private final BooleanSupplier gameAndSettingsAvailable;
    private final Runnable resetNativeKeys;
    private final Map<Key,Set<Descriptor>> groups=new HashMap<>();
    private final Map<Binding,Key> previous=new HashMap<>();
    private final Map<String,String> names=new HashMap<>();
    public KeyClashes(BooleanSupplier gameAndSettingsAvailable,Runnable resetNativeKeys){
        this.gameAndSettingsAvailable=gameAndSettingsAvailable;this.resetNativeKeys=resetNativeKeys;
    }
    public Map<Key,Set<Descriptor>> groups(){return Collections.unmodifiableMap(groups);}
    public Map<String,String> names(){return Collections.unmodifiableMap(names);}
    public Map<Binding,Key> discovered(){return Collections.unmodifiableMap(previous);}
    public void refresh(){
        if(!gameAndSettingsAvailable.getAsBoolean())return;
        List<Binding> stale=new ArrayList<>(previous.keySet());
        for(Binding binding:chords)if(binding.active.getAsBoolean()&&!binding.hidden()){
            update(new Key(binding.key.get().name(),binding.key.get().shift(),binding.key.get().alt(),binding.key.get().control()),binding);stale.remove(binding);
        }
        for(Binding binding:nativeSettings.keySet())if(!binding.hidden()){
            update(new Key(binding.key.get().name()),binding);stale.remove(binding);
        }
        for(Binding binding:vanilla){update(new Key(binding.key.get().name()),binding);stale.remove(binding);}
        for(Binding binding:stale)update(new Key("KEY_NONE"),binding);
        resetNativeKeys.run();
    }
    private void update(Key key,Binding binding){
        Descriptor descriptor=new Descriptor(binding.id,binding.kind!=Kind.VANILLA,binding);
        names.put(descriptor.id(),binding.name.get());
        if(previous.containsKey(binding)){
            Key old=previous.get(binding);
            if(old==key)return;
            Set<Descriptor> oldGroup=groups.get(old);
            if(oldGroup!=null)oldGroup.removeIf(candidate->candidate.id().equals(descriptor.id()));
        }
        boolean excluded=switch(binding.kind){
            case CHORD -> !binding.active.getAsBoolean();
            case NATIVE_SETTING -> binding.excluded.getAsBoolean();
            case VANILLA -> nativeSettings.containsValue(binding)||binding.excluded.getAsBoolean();
        };
        Set<Descriptor> current;
        if(!key.name().equals("KEY_NONE")&&!excluded){current=groups.computeIfAbsent(key,ignored->new HashSet<>());current.add(descriptor);}
        else current=Collections.emptySet();
        previous.put(binding,key);
        if(binding.kind!=Kind.VANILLA||!nativeSettings.containsValue(binding))binding.badges.accept(current);
    }
}
