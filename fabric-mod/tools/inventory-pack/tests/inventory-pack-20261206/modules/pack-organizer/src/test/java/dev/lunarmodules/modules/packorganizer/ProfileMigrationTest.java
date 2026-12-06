package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.stream.*;

public final class ProfileMigrationTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    public static void main(String[] args){
        PackOrganizer pack=new PackOrganizer();pack.initialize();ProfileMigration migration=pack.migration();
        Map<String,Object> options=new LinkedHashMap<>(Map.of("showIncompatible_bl",false,"showIncompatible",true,"unknown",42));Map<String,Object> profile=new LinkedHashMap<>(Map.of("pack_organizer_enabled_bl",false,"enabled",true,"options",options));
        pack.loadInPlace(profile);check(!pack.rawEnabled()&&!pack.rawShowIncompatible(),"V0 rename before profile traversal");check(!pack.enabled(),"loading without registration retains constructor cache");
        eq(profile,Map.of("enabled",false,"options",Map.of("showIncompatible",false,"unknown",42)),"legacy values overwrite present destinations and old keys removed");eq(migration.steps(),IntStream.range(0,26).boxed().toList(),"26 ascending migrations");check(!profile.containsKey("version"),"migration never stamps owner version");
        for(int version=0;version<=27;version++){
            Map<String,Object> input=new LinkedHashMap<>(Map.of("version",version));boolean result=migration.migrate(input,pack.settings);
            eq(result,version!=26,"only equal version returns false "+version);eq(migration.steps(),IntStream.range(version,26).boxed().toList(),"version migration range "+version);eq(input,Map.of("version",version),"version is preserved "+version);
        }
        Map<String,Object> skipped=new LinkedHashMap<>(Map.of("version",1,"pack_organizer_enabled_bl",false,"options",new LinkedHashMap<>(Map.of("showIncompatible_bl",false))));migration.migrate(skipped,pack.settings);check(skipped.containsKey("pack_organizer_enabled_bl"),"version 1 skips V0 renames");
        Map<String,Object> nulls=new LinkedHashMap<>();nulls.put("pack_organizer_enabled_bl",null);migration.migrate(nulls,pack.settings);check(nulls.containsKey("pack_organizer_enabled_bl")&&!nulls.containsKey("enabled"),"JSON null source not renamed");
        fails(IndexOutOfBoundsException.class,()->migration.migrate(new LinkedHashMap<>(Map.of("version",-1)),pack.settings),"negative version fails");fails(NumberFormatException.class,()->migration.migrate(new LinkedHashMap<>(Map.of("version","bad")),pack.settings),"invalid version fails");
        Map<String,Object> malformed=new LinkedHashMap<>(Map.of("pack_organizer_enabled_bl",false,"options","bad"));fails(ClassCastException.class,()->migration.migrate(malformed,pack.settings),"malformed options fails during V0");check(malformed.containsKey("enabled")&&!malformed.containsKey("pack_organizer_enabled_bl"),"earlier migration publication retained on failure");
        Map<String,Object> immutable=Map.of("pack_organizer_enabled_bl",false,"options",Map.of("showIncompatible_bl",false));pack.load(immutable);eq(immutable.get("options"),Map.of("showIncompatible_bl",false),"convenience route copies immutable caller maps");
        pack.finishRegistration();check(!pack.enabled(),"explicit registration applies migrated enabled state");
        System.out.println("ProfileMigrationTest: "+checks+" checks");
    }
}
