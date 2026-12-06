package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

/** C_02783 owner options guard precedes the Boolean-family no-op and profile loads. */
public final class PackMigrationShapeTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(Object actual,Object expected,String label){check(Objects.equals(actual,expected),label+": "+actual+" != "+expected);}
    private static <T extends Throwable> T fails(Class<T> type,Runnable action,String label){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return type.cast(error);throw new AssertionError(label+": "+error,error);}throw new AssertionError(label+": no failure");}
    private static final class Runtime implements OwnerLifecycle.Runtime {
        final List<Throwable> failures=new ArrayList<>();
        public void caught(Throwable failure){failures.add(failure);}
    }
    private static PackOrganizer pack(Runtime runtime){PackOrganizer p=new PackOrganizer(runtime,new KeyClashes(()->false,()->{}),new ProfileMigration.SharedSteps(()->null));p.initialize();return p;}
    private static Map<String,Object> profile(int version,Object options){Map<String,Object> p=new LinkedHashMap<>();p.put("version",version);p.put("enabled",false);p.put("options",options);return p;}
    private static void rejectionBeforeLoads(){
        for(int version:new int[]{1,17,18,22,23})for(Object malformed:List.of(true,1,"bad",List.of(),List.of(Map.of()))){
            PackOrganizer p=pack(new Runtime());Map<String,Object> input=profile(version,malformed);
            fails(ClassCastException.class,()->p.loadInPlace(input),"step 23 named member cast v"+version);
            check(p.rawEnabled(),"migration failure precedes enabled component publication");check(p.rawShowIncompatible(),"migration failure precedes option publication");
            eq(p.migration().steps().get(p.migration().steps().size()-1),23,"failure stops later steps");eq(p.migration().sharedSteps().coordinator().context().version(),24,"context is published before failed step");
            check(input.get("options")==malformed,"malformed member identity retained");eq(input.get("version"),version,"individual owner migration does not stamp version");
        }
    }
    private static void guardsAndVersions(){
        PackOrganizer p=pack(new Runtime());p.owner().traits().remove(OwnerTraits.OPTIONS);
        fails(ClassCastException.class,()->p.migration().migrate(profile(23,true),null),"cast precedes absent settings-trait test");
        for(int version:new int[]{24,25,26,27}){
            PackOrganizer skipped=pack(new Runtime());fails(IllegalStateException.class,()->skipped.loadInPlace(profile(version,true)),"step 23 skipped, registry shape failure v"+version);
            check(!skipped.rawEnabled(),"later registry rejection follows enabled publication");
        }
        for(boolean present:new boolean[]{false,true}){
            PackOrganizer nullable=pack(new Runtime());Map<String,Object> input=profile(23,null);if(!present)input.remove("options");nullable.loadInPlace(input);
            check(!nullable.rawEnabled(),"absent/null member skips migration cast");check(nullable.rawShowIncompatible(),"empty registry load restores default");eq(nullable.migration().steps(),List.of(23,24,25),"valid guard completes later steps");
        }
        PackOrganizer bool=pack(new Runtime());Map<String,Object> options=new LinkedHashMap<>();options.put("showIncompatible","false");bool.loadInPlace(profile(23,options));
        eq(options.get("showIncompatible"),"false","C_02725 is not C_02716 coercion family");check(bool.rawShowIncompatible(),"strict Boolean codec retains old value");check(!bool.settings.errors().isEmpty(),"strict codec reports invalid Boolean");
        PackOrganizer zero=pack(new Runtime());Map<String,Object> initial=profile(0,true);initial.put("pack_organizer_enabled_bl",false);
        fails(ClassCastException.class,()->zero.loadInPlace(initial),"step zero retains earlier shape failure");check(!initial.containsKey("pack_organizer_enabled_bl")&&Boolean.FALSE.equals(initial.get("enabled")),"step zero rename precedes cast");eq(zero.migration().steps(),List.of(0),"step zero failure not relabeled as step 23");
    }
    private static final class Io implements PackProfileManager.Primitives {
        final List<Exception> errors=new ArrayList<>();
        public boolean exists(Path path){return false;}
        public Reader reader(Path path){return new StringReader("{}");}
        public Object parse(Reader reader){return new LinkedHashMap<String,Object>();}
        public boolean createFile(Path path){return false;}
        public Writer writer(Path path){return new StringWriter();}
        public void diagnostic(Exception failure){errors.add(failure);}
    }
    private static void catchAndRootBoundary(){
        Runtime runtime=new Runtime();PackOrganizer p=pack(runtime);p.loadRegistered(profile(23,true));
        eq(runtime.failures.size(),1,"registered facade catches owner migration failure");check(runtime.failures.get(0) instanceof ClassCastException,"registered failure type");check(p.rawEnabled()&&p.enabled(),"registered failure retains old value then applies it");eq(p.owner().stage(),OwnerLifecycle.Stage.COMPLETE,"registered lifecycle continues");
        PackOrganizer managed=new PackOrganizer(new Runtime(),new KeyClashes(()->false,()->{}),new ProfileMigration.SharedSteps(()->null));Io io=new Io();PackProfileManager manager=new PackProfileManager(managed,io);
        Map<String,Object> root=new LinkedHashMap<>(),owner=profile(23,true);root.put("version",23);root.put("options",true);root.put(PackOrganizer.ID,owner);
        manager.load(root);eq(io.errors.size(),1,"root catches one selected-owner failure");check(io.errors.get(0) instanceof ClassCastException,"root preserves selected-owner failure type");check(managed.rawEnabled(),"root migration does not load enabled before owner shape failure");eq(managed.owner().stage(),OwnerLifecycle.Stage.LOADED_CONFIG,"root publishes loaded stage after catch");eq(root.get("options"),true,"root is not an owner-options cast target");
    }
    public static void main(String[] args){rejectionBeforeLoads();guardsAndVersions();catchAndRootBoundary();System.out.println("PackMigrationShapeTest: "+checks+" checks passed; inert concrete owner shape/order only");}
}
