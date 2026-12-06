package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

public final class MigrationCoordinatorTest {
    private static int checks;
    private static void eq(Object actual,Object expected){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
    private static Throwable fails(Class<? extends Throwable> type,Runnable action){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return error;throw new AssertionError(type.toString(),error);}throw new AssertionError("Expected "+type);}
    private static Map<String,Object> map(Object... values){Map<String,Object> out=new LinkedHashMap<>();for(int i=0;i<values.length;i+=2)out.put((String)values[i],values[i+1]);return out;}
    private static void coordinator(){
        List<String> trace=new ArrayList<>();AtomicInteger constructed=new AtomicInteger();
        MigrationCoordinator manager=new MigrationCoordinator(Arrays.asList(()->{constructed.incrementAndGet();return new MigrationCoordinator.Step(){
            public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){trace.add("first:"+context.version());profile.put("first",true);}
            public String forward(String id){trace.add("forward-0");return id+"0";}
            public String[] owners(String id,Object owner){trace.add("reverse-0:"+id);return new String[]{id+"a",id+"b"};}
        };},null,()->{constructed.incrementAndGet();return new MigrationCoordinator.Step(){
            public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){trace.add("last:"+context.version());}
            public String forward(String id){trace.add("forward-2");return id+"2";}
            public String[] owners(String id,Object owner){trace.add("reverse-2:"+id);return new String[]{id+"x",id+"y"};}
        };}));
        eq(constructed.get(),0);eq(manager.version(),3);eq(manager.migrate(null,map("version",3)),false);eq(constructed.get(),0);eq(manager.migrate(null,map("version",4)),true);eq(constructed.get(),0);
        Map<String,Object> input=map();eq(manager.migrate(null,input),true);eq(trace,List.of("first:1","last:3"));eq(input,map("first",true));eq(constructed.get(),2);eq(manager.context().version(),3);
        trace.clear();manager.migrate(null,map("version",1));eq(trace,List.of("last:3"));eq(constructed.get(),2);eq(manager.step(30),null);fails(IndexOutOfBoundsException.class,()->manager.step(-1));
        trace.clear();eq(manager.forward("id",0),"id02");eq(trace,List.of("forward-0","forward-2"));
        trace.clear();eq(manager.resolveOwner("id",null,0,candidate->{trace.add("test:"+candidate);return candidate.equals("idxb");}),"idxb");
        eq(trace,List.of("reverse-2:id","reverse-0:idx","reverse-0:idy","test:idxa","test:idxb"));
        trace.clear();eq(manager.resolveOwner("id",null,0,candidate->false),"id");eq(trace,List.of("reverse-2:id","reverse-0:idx","reverse-0:idy"));eq(manager.resolveOwner("id",null,3,candidate->true),"id");
        AtomicInteger nulls=new AtomicInteger();MigrationCoordinator nullable=new MigrationCoordinator(List.of(()->{nulls.incrementAndGet();return null;}));eq(nullable.step(0),null);eq(nullable.step(0),null);eq(nulls.get(),1);
        MigrationCoordinator pruned=new MigrationCoordinator(List.of(()->new MigrationCoordinator.Step(){public String[] owners(String id,Object owner){return null;}}));AtomicInteger predicates=new AtomicInteger();eq(pruned.resolveOwner("x",null,0,value->{predicates.incrementAndGet();return true;}),"x");eq(predicates.get(),0);
        IllegalStateException failure=new IllegalStateException("step");MigrationCoordinator failing=new MigrationCoordinator(List.of(()->{throw failure;}));eq(fails(IllegalStateException.class,()->failing.migrate(null,map())),failure);eq(failing.context().version(),0);
        MigrationCoordinator nestedFailure=new MigrationCoordinator(List.of(()->new MigrationCoordinator.Step(){public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){profile.put("published",context.version());throw failure;}}));input=map();Map<String,Object> partial=input;eq(fails(IllegalStateException.class,()->nestedFailure.migrate(null,partial)),failure);eq(input,map("published",1));eq(nestedFailure.context().version(),1);
        AtomicReference<MigrationCoordinator> recursive=new AtomicReference<>();List<Integer> versions=new ArrayList<>();MigrationCoordinator reentrant=new MigrationCoordinator(List.of(()->new MigrationCoordinator.Step(){public void migrate(MigrationCoordinator.Context context,Object owner,Map<String,Object> profile){versions.add(context.version());recursive.get().migrate(owner,map("version",1));versions.add(context.version());}},()->new MigrationCoordinator.Step(){}));recursive.set(reentrant);reentrant.migrate(null,map());eq(versions,List.of(1,2));eq(reentrant.context().version(),2);
        for(Object version:List.of("3",3.99,List.of("3"))){eq(manager.migrate(null,map("version",version)),false);}
        fails(IndexOutOfBoundsException.class,()->manager.migrate(null,map("version",-1)));
    }
    private static void actualStages(){
        PackOrganizer target=PackOrganizer.registered();List<String> events=new ArrayList<>();AtomicReference<Map<String,Object>> loaded=new AtomicReference<>();
        OverlayMigration.Overlay overlay=OverlayMigration.stageTarget(target.owner(),out->{events.add("save");out.putAll(map("enabled",false,"version",0,"options",map("existing",4)));},input->{events.add("load");loaded.set(input);});
        ProfileMigration.SharedSteps shared=new ProfileMigration.SharedSteps(()->()->overlay);
        OwnerLifecycle.Runtime runtime=new OwnerLifecycle.Runtime(){public ProfileMigration.SharedSteps migrations(){return shared;}};
        PackOrganizer pack=new PackOrganizer(runtime,new KeyClashes(()->false,()->{}));pack.initialize();
        int before=target.owner().traits().listenerCount(OwnerTraits.STAGE);pack.loadInPlace(map("version",18));eq(target.owner().traits().listenerCount(OwnerTraits.STAGE),before);
        target.owner().loadingConfig();pack.loadInPlace(map("version",17));eq(target.owner().traits().listenerCount(OwnerTraits.STAGE),before+1);
        shared.overlay().migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",true));eq(shared.overlay().pendingCount(),1);target.owner().loadedConfig();eq(events,List.of("save","load"));eq(loaded.get(),map("enabled",true,"version",26,"options",map("existing",4,"coloredString",true)));eq(shared.overlay().pendingCount(),0);
        eq(target.owner().stage(),OwnerLifecycle.Stage.LOADED_CONFIG);eq(shared.coordinator().context().version(),26);
        eq(new OwnerLifecycle.Runtime(){}.migrations(),ProfileMigration.DEFAULT_SHARED);
        PackOrganizer second=new PackOrganizer(new OwnerLifecycle.Runtime(){},new KeyClashes(()->false,()->{}),shared);second.initialize();second.loadInPlace(map("version",17));eq(target.owner().traits().listenerCount(OwnerTraits.STAGE),before+1);
        IllegalStateException failure=new IllegalStateException("save");OverlayMigration.Overlay broken=OverlayMigration.stageTarget(target.owner(),out->{throw failure;},out->{});OverlayMigration migration=new OverlayMigration(()->()->broken);target.owner().loadingConfig();migration.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",false));eq(fails(IllegalStateException.class,target.owner()::loadedConfig),failure);
        // set publishes the stage before reverse listeners; a failed save retains queued work.
        eq(target.owner().stage(),OwnerLifecycle.Stage.LOADED_CONFIG);eq(migration.pendingCount(),1);
    }
    public static void main(String[] args){coordinator();actualStages();System.out.println("MigrationCoordinatorTest: "+checks+" checks");}
}
