package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_02781: shared step-17 queue and Overlay LOADED_CONFIG coordination.
 * Client lookup, profile I/O and stage subscription are integration primitives;
 * collection, conversion, draining, enablement and version ordering are local. */
public final class OverlayMigration {
    public enum SourceKind {
        /** C_02938 */ GENERAL_SETTINGS,
        /** C_02934 */ RENDER_SETTINGS,
        /** C_03007 */ LEGACY_SETTINGS,
        OVERLAY, OTHER
    }
    public interface Client { Overlay overlay(); }
    public interface Overlay {
        OwnerLifecycle.Stage stage();
        void listenStage(Consumer<OwnerLifecycle.Stage> listener);
        void save(Map<String,Object> output);
        void load(Map<String,Object> profile);
    }
    /** Concrete trait publication/subscription adapter. Profile operations are
     * typed in-memory operations; this never opens profile directories. */
    public static Overlay stageTarget(OwnerLifecycle owner,Consumer<Map<String,Object>> save,Consumer<Map<String,Object>> load){
        return new Overlay(){
            public OwnerLifecycle.Stage stage(){return owner.traits().get(OwnerTraits.STAGE);}
            public void listenStage(Consumer<OwnerLifecycle.Stage> listener){owner.traits().listen(OwnerTraits.STAGE,(key,before,after)->listener.accept((OwnerLifecycle.Stage)after));}
            public void save(Map<String,Object> output){save.accept(output);}
            public void load(Map<String,Object> input){load.accept(input);}
        };
    }
    private final Supplier<Client> clients;
    private final List<Consumer<Map<String,Object>>> pending=new ArrayList<>();
    public OverlayMigration(Supplier<Client> clients){
        this.clients=Objects.requireNonNull(clients);
        // The source makes distinct client reads, including in the callback.
        if(clients.get()!=null)clients.get().overlay().listenStage(stage->{
            if(stage==OwnerLifecycle.Stage.LOADED_CONFIG)flush(clients.get().overlay());
        });
    }
    public int pendingCount(){return pending.size();}
    public void migrate(SourceKind kind,Map<String,Object> profile){
        if(kind==SourceKind.GENERAL_SETTINGS){
            collect(profile,"clearGlass",OverlayMigration::clearGlass);
            collect(profile,"redString",(value,options)->options.put("coloredString",value));
            collect(profile,"fireHeight");collect(profile,"shieldHeight");collect(profile,"minimalViewBobbing");
        }else if(kind==SourceKind.RENDER_SETTINGS){
            for(String key:List.of("glint","hideFoliage","groundArrows","stuckArrows","hideSkulls","hideHelmet","hideChest","hideLeggings","hideBoots","selfOnly","hideEndportals","entityShadow"))collect(profile,key);
        }else if(kind==SourceKind.LEGACY_SETTINGS)profile.put("seenOverlayMigration",false);
        if(kind==SourceKind.OVERLAY){
            if(drain(profile)){if(profile.containsKey("enabled"))profile.remove("enabled");profile.put("enabled",true);}
        }else if(clients.get()!=null){
            Overlay overlay=clients.get().overlay();
            if(overlay.stage()==OwnerLifecycle.Stage.LOADED_CONFIG)flush(overlay);
        }
    }
    private static void clearGlass(Object value,Map<String,Object> options){
        String text=string(value);
        if(text.equalsIgnoreCase("regular"))options.put("clearGlass",true);
        else if(text.equalsIgnoreCase("all")){options.put("clearGlass",true);options.put("clearColoredGlass",true);}
    }
    private static String string(Object value){
        if(value==null)throw new UnsupportedOperationException("JsonNull");
        if(value instanceof List<?> array){
            if(array.size()!=1)throw new IllegalStateException("Array must have size 1, but has size "+array.size());
            return string(array.get(0));
        }
        if(value instanceof Map<?,?>)throw new UnsupportedOperationException("JsonObject");
        return value.toString();
    }
    private void collect(Map<String,Object> profile,String key){collect(profile,key,(value,options)->options.put(key,value));}
    private void collect(Map<String,Object> profile,String key,BiConsumer<Object,Map<String,Object>> conversion){
        if(profile.containsKey(key)){Object value=profile.remove(key);pending.add(options->conversion.accept(value,options));}
    }
    private void flush(Overlay overlay){
        if(!pending.isEmpty()){
            Map<String,Object> profile=new LinkedHashMap<>();overlay.save(profile);
            if(drain(profile)){if(profile.containsKey("enabled"))profile.remove("enabled");profile.put("enabled",true);}
            if(profile.containsKey("version"))profile.remove("version");profile.put("version",ProfileMigration.VERSION);
            overlay.load(profile);
        }
    }
    @SuppressWarnings("unchecked") private boolean drain(Map<String,Object> profile){
        if(pending.isEmpty())return false;
        Map<String,Object> options;
        if(profile.containsKey("options")){
            Object value=profile.get("options");
            if(!(value instanceof Map<?,?>))throw new ClassCastException("options: Object required");
            options=(Map<String,Object>)value;
        }else {options=new LinkedHashMap<>();profile.put("options",options);}
        Iterator<Consumer<Map<String,Object>>> iterator=pending.iterator();
        while(iterator.hasNext()){iterator.next().accept(options);iterator.remove();}
        return true;
    }
}
