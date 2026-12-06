package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/** Failure snapshots follow C_04270.m_24079 and C_04617 publication points. */
public final class OwnerPublicationTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void fails(Runnable action,String message){checks++;try{action.run();}catch(IllegalStateException expected){return;}throw new AssertionError(message);}
    private static OwnerLifecycle.Runtime runtime(){return new OwnerLifecycle.Runtime(){public String translate(String path,String key,Object... args){return key;}};}
    private static KeyClashes keys(){return new KeyClashes(()->false,()->{});}
    public static void main(String[] args){
        PackOrganizer detailsFailure=new PackOrganizer(runtime(),keys());
        detailsFailure.owner().traits().listen(OwnerTraits.DETAILS,(r,p,n)->{throw new IllegalStateException("details listener");});
        fails(detailsFailure::initialize,"details listener failure escapes");
        eq(detailsFailure.owner().stage(),OwnerLifecycle.Stage.CONSTRUCTOR,"details failure leaves constructor stage");
        check(!detailsFailure.owner().traits().has(OwnerTraits.DETAILS)&&!detailsFailure.owner().traits().has(OwnerTraits.OPTIONS),"failed compute never publishes details or later options");

        PackOrganizer stageFailure=new PackOrganizer(runtime(),keys());
        stageFailure.owner().traits().listen(OwnerTraits.STAGE,(r,p,n)->{if(n==OwnerLifecycle.Stage.INITIALIZED)throw new IllegalStateException("stage listener");});
        fails(stageFailure::initialize,"stage compute listener fails");
        eq(stageFailure.owner().stage(),OwnerLifecycle.Stage.CONSTRUCTOR,"stage remains previous inside failed compute");
        check(stageFailure.owner().traits().has(OwnerTraits.DETAILS)&&!stageFailure.owner().traits().has(OwnerTraits.OPTIONS),"earlier details retained and later options absent");

        SettingsRegistry registry=new SettingsRegistry(id->false,false);BooleanSetting enabled=new BooleanSetting("enabled",true);
        OwnerLifecycle graphFailure=new OwnerLifecycle(enabled,registry,g->{throw new IllegalStateException("graph");},runtime(),keys(),null);
        fails(graphFailure::initialize,"graph contributor fails");eq(graphFailure.stage(),OwnerLifecycle.Stage.INITIALIZED,"graph failure retains initialized stage");check(graphFailure.traits().get(OwnerTraits.OPTIONS)==registry&&registry.roots().isEmpty(),"options trait published before graph build");
        eq(graphFailure.traits().get(OwnerTraits.INDEX).names(),List.of(),"later search not initialized");

        SettingsRegistry searchRegistry=new SettingsRegistry(id->false,false);BooleanSetting badName=new BooleanSetting("bad",true);badName.name(()->{throw new IllegalStateException("name");});
        OwnerLifecycle searchFailure=new OwnerLifecycle(new BooleanSetting("enabled",true),searchRegistry,g->g.add(badName),runtime(),keys(),null);
        fails(searchFailure::initialize,"search translation fails");eq(searchFailure.stage(),OwnerLifecycle.Stage.OPTIONS_INITIALIZED,"options stage retained on search failure");check(searchRegistry.roots().contains(badName)&&badName.listeners().isEmpty(),"graph retained and final option listener not attached");eq(searchFailure.traits().get(OwnerTraits.INDEX).names(),List.of(),"search lists publish only after complete collection");

        PackOrganizer pack=new PackOrganizer(runtime(),keys());eq(pack.owner().provide(),Map.of("id",PackOrganizer.ID,"enabled",false,"allowed",true,"rewind",false),"constructor owner metadata excludes unavailable details");eq(pack.owner().provideSettings(),List.of(),"constructor metadata has no settings");pack.initialize();
        Map<String,Object> metadata=pack.owner().provide();eq(metadata.get("name"),"name","details metadata translated");eq(metadata.get("categories"),List.of(),"empty categories serialized");eq(metadata.get("aliases"),List.of(),"empty aliases serialized");check(!metadata.containsKey("children"),"childless owner omits children field");eq(pack.owner().provideSettings().size(),1,"actual options trait drives settings metadata");
        pack.overrideAllowed(Setting.OverrideKind.SERVER,false);eq(pack.owner().provide().get("allowed"),false,"allowed value serialized independently");
        AtomicInteger names=new AtomicInteger();PackOrganizer once=new PackOrganizer(new OwnerLifecycle.Runtime(){public String translate(String path,String key,Object... args){return key.equals("name")?"Name"+names.incrementAndGet():key;}},keys());once.initialize();List<String> indexed=List.copyOf(once.owner().traits().get(OwnerTraits.INDEX).names());once.initialize();eq(once.owner().traits().get(OwnerTraits.INDEX).names(),indexed,"repeat initialization preserves populated search index");eq(names.get(),1,"nonempty search short-circuits further translated name reads");
        System.out.println("OwnerPublicationTest: "+checks+" checks");
    }
}
