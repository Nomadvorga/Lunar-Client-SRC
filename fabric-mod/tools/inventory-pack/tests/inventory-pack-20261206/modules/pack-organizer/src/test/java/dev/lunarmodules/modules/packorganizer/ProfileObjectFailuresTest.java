package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Distinguish JsonElement object access from JsonObject's named-member cast. */
public final class ProfileObjectFailuresTest {
    private static int checks;
    private static final List<String> failures=new ArrayList<>();
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))failures.add(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){
        checks++;try{action.run();failures.add(message+": no exception");}catch(Throwable error){if(error.getClass()!=type)failures.add(message+": "+error);}
    }
    private static Map<String,Object> map(Object... entries){Map<String,Object> result=new LinkedHashMap<>();for(int i=0;i<entries.length;i+=2)result.put((String)entries[i],entries[i+1]);return result;}
    public static void main(String[] args){
        List<Object> malformed=List.of(42,"bad",true,List.of(),List.of(Map.of("flag",false)));
        SettingsRegistry registry=new SettingsRegistry(id->true,false);BooleanSetting flag=new BooleanSetting("flag",true);registry.rebuild(()->List.of(flag));
        registry.load(map("options",map("flag",false,"foreign",9)));
        for(Object value:malformed){
            fails(IllegalStateException.class,()->registry.load(map("options",value)),"element object access: "+value);
            eq(flag.raw(),false,"shape failure precedes setting reset");eq(registry.errors(),List.of(),"shape failure escapes outside individual setting catch");
            Map<String,Object> saved=map();registry.save(saved);eq(saved,map("options",map("flag",false,"foreign",9)),"shape failure preserves prior retained options");
        }
        registry.load(map("options",null));eq(flag.raw(),true,"registry treats direct null as absent and resets default");

        ProfileMigration migration=new ProfileMigration();
        for(Object value:malformed){
            Map<String,Object> profile=map("pack_organizer_enabled_bl",false,"options",value);
            fails(ClassCastException.class,()->migration.migrate(profile,registry),"step-zero named object cast: "+value);
            eq(profile.containsKey("pack_organizer_enabled_bl"),false,"rename precedes object cast failure");eq(profile.get("enabled"),false,"renamed enablement remains published");eq(migration.steps(),List.of(0),"object cast failure stops later steps");
        }
        migration.migrate(map("version",0,"options",null),registry);eq(migration.steps().size(),26,"step zero skips direct null options");

        List<Object> overlayShapes=new ArrayList<>(malformed);overlayShapes.add(null);
        OverlayMigration overlay=new OverlayMigration(()->null);overlay.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",false));
        for(Object value:overlayShapes){
            Map<String,Object> profile=map("enabled",false,"options",value);
            fails(ClassCastException.class,()->overlay.migrate(OverlayMigration.SourceKind.OVERLAY,profile),"queued named object cast: "+value);
            eq(overlay.pendingCount(),1,"object cast failure preserves queue");eq(profile.get("enabled"),false,"object cast failure precedes overlay enablement");eq(profile.get("options"),value,"object cast failure preserves malformed input");
        }
        Map<String,Object> recovered=map("options",map());overlay.migrate(OverlayMigration.SourceKind.OVERLAY,recovered);eq(recovered,map("options",map("coloredString",false),"enabled",true),"queue can drain into repaired object");eq(overlay.pendingCount(),0,"repaired object consumes queue");

        List<Throwable> caught=new ArrayList<>();PackOrganizer pack=new PackOrganizer(new OwnerLifecycle.Runtime(){public void caught(Throwable error){caught.add(error);}},new KeyClashes(()->false,()->{}));pack.initialize();
        pack.loadRegistered(map("version",26,"enabled",false,"options",List.of()));eq(caught.size(),1,"registered route reports malformed options once");if(!caught.isEmpty())eq(caught.get(0).getClass(),IllegalStateException.class,"registered route retains element object failure type");eq(pack.owner().stage(),OwnerLifecycle.Stage.COMPLETE,"registration completes after caught object failure");eq(pack.enabled(),false,"earlier enabled component still applies");
        if(!failures.isEmpty())throw new AssertionError(String.join("\n",failures));
        System.out.println("ProfileObjectFailuresTest: "+checks+" checks");
    }
}
