package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Supplier;

/** C_02788's 26 ordered steps specialized to the concrete childless Pack owner.
 * Only C_02784 changes its Boolean options. C_02783 does not coerce C_02725
 * strings; its Boolean-string branch is for the different C_02716 type.
 * Migration does not stamp a version onto an individual owner profile. */
public final class ProfileMigration {
    public static final int VERSION=26;
    /** Process-local default; adapters can supply a client-lifetime SharedSteps. */
    public static final SharedSteps DEFAULT_SHARED=new SharedSteps(()->null);
    /** Share this object across owners to retain the original lazy step lifetime. */
    public static final class SharedSteps {
        private final Supplier<OverlayMigration.Client> clients;
        private OverlayMigration overlay;
        private final MigrationCoordinator coordinator;
        public SharedSteps(Supplier<OverlayMigration.Client> clients){
            this.clients=Objects.requireNonNull(clients);
            List<Supplier<MigrationCoordinator.Step>> factories=new ArrayList<>();
            for(int index=0;index<VERSION;index++){
                final int step=index;
                factories.add(()->{
                    // C_02781 subscribes during lazy construction, before its first invocation.
                    if(step==17){OverlayMigration migration=overlay();return new MigrationCoordinator.Step(){
                        public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){migration.migrate(OverlayMigration.SourceKind.OTHER,profile);}
                    };}
                    if(step==0)return new MigrationCoordinator.Step(){
                        public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){if(owner instanceof PackProfileManager manager)manager.migrateInitial(profile);else migrateInitial(profile,(SettingsRegistry)owner);}
                    };
                    if(step==23)return new MigrationCoordinator.Step(){
                        public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){
                            // C_02783 casts the non-null member before testing the options trait or setting families.
                            if(!(owner instanceof PackProfileManager)&&profile.get("options")!=null)object(profile.get("options"),"options");
                        }
                    };
                    return new MigrationCoordinator.Step(){};
                });
            }
            coordinator=new MigrationCoordinator(factories);
        }
        public OverlayMigration overlay(){if(overlay==null)overlay=new OverlayMigration(clients);return overlay;}
        public MigrationCoordinator coordinator(){return coordinator;}
    }
    private final SharedSteps shared;
    private final List<Integer> steps=new ArrayList<>();
    public ProfileMigration(){this(DEFAULT_SHARED);}
    public ProfileMigration(SharedSteps shared){this.shared=Objects.requireNonNull(shared);}
    public List<Integer> steps(){return List.copyOf(steps);}
    SharedSteps sharedSteps(){return shared;}
    public boolean migrate(Map<String,Object> profile,SettingsRegistry settings){
        steps.clear();return shared.coordinator().migrate(settings,profile,steps::add);
    }
    private static void migrateInitial(Map<String,Object> profile,SettingsRegistry settings){
        rename(profile,"pack_organizer_enabled_bl","enabled");
        Object input=profile.get("options");
        if(input!=null){
            Map<String,Object> options=object(input,"options");
            if(settings!=null)for(Setting<?> setting:settings.includingRetired()){
                if(setting.id().equals("showIncompatible"))rename(options,"showIncompatible_bl","showIncompatible");
            }
        }
    }
    @SuppressWarnings("unchecked") private static Map<String,Object> object(Object value,String key){
        if(!(value instanceof Map<?,?>))throw new ClassCastException(key+": Object required");return (Map<String,Object>)value;
    }
    private static void rename(Map<String,Object> target,String before,String after){
        Object value=target.get(before);if(!before.equals(after)&&value!=null){target.put(after,value);target.remove(before);}
    }
    /** Convenience API input copying is separate from the in-place source route. */
    public static Map<String,Object> copy(Map<String,?> input){
        Map<String,Object> result=new LinkedHashMap<>();for(var entry:input.entrySet())result.put(entry.getKey(),copyValue(entry.getValue()));return result;
    }
    private static Object copyValue(Object value){
        if(value instanceof Map<?,?> map){Map<String,Object> result=new LinkedHashMap<>();for(var entry:map.entrySet())result.put((String)entry.getKey(),copyValue(entry.getValue()));return result;}
        if(value instanceof List<?> list){List<Object> result=new ArrayList<>();for(Object item:list)result.add(copyValue(item));return result;}
        return value;
    }
}
