package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

/** Source/bytecode fixtures for C_02781 and C_02788's lazy shared step 17. */
public final class OverlayMigrationTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    private static Map<String,Object> map(Object... entries){Map<String,Object> result=new LinkedHashMap<>();for(int i=0;i<entries.length;i+=2)result.put((String)entries[i],entries[i+1]);return result;}
    private static final class Overlay implements OverlayMigration.Overlay {
        OwnerLifecycle.Stage stage=OwnerLifecycle.Stage.CONSTRUCTOR;
        final List<Consumer<OwnerLifecycle.Stage>> listeners=new ArrayList<>();
        final List<String> trace=new ArrayList<>();
        Map<String,Object> saved=map("enabled",false,"version",3,"options",map("existing",9)),loaded;
        boolean failSave,failLoad;
        public OwnerLifecycle.Stage stage(){trace.add("stage:"+stage);return stage;}
        public void listenStage(Consumer<OwnerLifecycle.Stage> listener){listeners.add(listener);}
        public void save(Map<String,Object> output){trace.add("save");if(failSave)throw new IllegalStateException("save");output.putAll(ProfileMigration.copy(saved));}
        public void load(Map<String,Object> input){trace.add("load");loaded=input;if(failLoad)throw new IllegalStateException("load");}
        void stage(OwnerLifecycle.Stage next){stage=next;for(var listener:listeners)listener.accept(next);}
    }
    public static void main(String[] args){
        OverlayMigration isolated=new OverlayMigration(()->null);
        Map<String,Object> general=map("clearGlass","ALL","redString",false,"fireHeight",0.25,"shieldHeight",null,"minimalViewBobbing",true,"unrelated",4);
        isolated.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,general);
        eq(general,map("unrelated",4),"old source keys removed in place");eq(isolated.pendingCount(),5,"one queued conversion for each present source key, including null");
        Map<String,Object> target=map("enabled",false,"version",7,"options",map("clearGlass",false,"coloredString",true));
        isolated.migrate(OverlayMigration.SourceKind.OVERLAY,target);
        eq(target,map("enabled",true,"version",7,"options",map("clearGlass",true,"coloredString",false,"clearColoredGlass",true,"fireHeight",0.25,"shieldHeight",null,"minimalViewBobbing",true)),"overlay consumes queue, overrides values and enables without stamping version");
        eq(isolated.pendingCount(),0,"successful consumer removes queued work");
        Map<String,Object> untouched=map("enabled",false,"options",42);isolated.migrate(OverlayMigration.SourceKind.OVERLAY,untouched);eq(untouched,map("enabled",false,"options",42),"empty queue does not inspect malformed options or change enabled");
        for(String value:List.of("regular","rEgUlAr","all","ALL","off","true")){
            isolated.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("clearGlass",value));Map<String,Object> output=map();isolated.migrate(OverlayMigration.SourceKind.OVERLAY,output);
            eq(output.get("options"),value.equalsIgnoreCase("regular")?map("clearGlass",true):value.equalsIgnoreCase("all")?map("clearGlass",true,"clearColoredGlass",true):map(),"clearGlass conversion "+value);
            eq(output.get("enabled"),true,"even no-op queued conversion enables overlay");
        }
        List<String> renderKeys=List.of("glint","hideFoliage","groundArrows","stuckArrows","hideSkulls","hideHelmet","hideChest","hideLeggings","hideBoots","selfOnly","hideEndportals","entityShadow");
        Map<String,Object> render=map();for(int i=0;i<renderKeys.size();i++)render.put(renderKeys.get(i),i);isolated.migrate(OverlayMigration.SourceKind.RENDER_SETTINGS,render);eq(render,map(),"all twelve render keys removed");
        Map<String,Object> rendered=map();isolated.migrate(OverlayMigration.SourceKind.OVERLAY,rendered);eq(new ArrayList<>(((Map<?,?>)rendered.get("options")).keySet()),renderKeys,"render queue preserves captured collection order");
        Map<String,Object> legacy=map("seenOverlayMigration",true);isolated.migrate(OverlayMigration.SourceKind.LEGACY_SETTINGS,legacy);eq(legacy.get("seenOverlayMigration"),false,"legacy marker set independently of queue");

        Overlay first=new Overlay();AtomicReference<Overlay> current=new AtomicReference<>(first);AtomicInteger reads=new AtomicInteger();
        OverlayMigration live=new OverlayMigration(()->{reads.incrementAndGet();return ()->current.get();});eq(reads.get(),2,"constructor makes two client reads");eq(first.listeners.size(),1,"constructor subscribes once");
        live.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",true));eq(reads.get(),4,"non-overlay migration makes two further client reads");eq(live.pendingCount(),1,"non-loaded stage defers queue");
        first.stage(OwnerLifecycle.Stage.COMPLETE);eq(first.loaded,null,"COMPLETE does not flush callback");
        Overlay replacement=new Overlay();current.set(replacement);first.stage(OwnerLifecycle.Stage.LOADED_CONFIG);
        eq(first.loaded,null,"callback does not retain old overlay target");eq(replacement.loaded,map("enabled",true,"version",26,"options",map("existing",9,"coloredString",true)),"callback resolves current client, saves, drains, versions, then loads");eq(live.pendingCount(),0,"callback consumes queue");eq(replacement.trace,List.of("save","load"),"callback does not recheck target stage");
        replacement.stage=OwnerLifecycle.Stage.LOADED_CONFIG;live.migrate(OverlayMigration.SourceKind.RENDER_SETTINGS,map("glint",false));eq(replacement.loaded.get("version"),26,"already-loaded overlay is versioned during immediate flush");eq(live.pendingCount(),0,"other owner triggers immediate flush");

        Overlay failures=new Overlay();OverlayMigration failing=new OverlayMigration(()->()->failures);
        failing.migrate(OverlayMigration.SourceKind.RENDER_SETTINGS,map("glint",1));List<Object> badGlass=new ArrayList<>();failing.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("clearGlass",badGlass,"redString",false));
        Map<String,Object> partial=map("enabled",false);fails(IllegalStateException.class,()->failing.migrate(OverlayMigration.SourceKind.OVERLAY,partial),"failing conversion escapes");eq(partial,map("enabled",false,"options",map("glint",1)),"earlier consumer publication retained; later enabled assignment absent");eq(failing.pendingCount(),2,"failing and later consumers remain queued");
        badGlass.add("all");failing.migrate(OverlayMigration.SourceKind.OVERLAY,partial);eq(failing.pendingCount(),0,"retry observes captured mutable input reference");eq(partial.get("enabled"),true,"successful retry enables overlay");
        failing.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",true));failures.failSave=true;fails(IllegalStateException.class,()->failures.stage(OwnerLifecycle.Stage.LOADED_CONFIG),"save failure escapes listener");eq(failing.pendingCount(),1,"save failure leaves queue intact");
        failures.failSave=false;failures.failLoad=true;fails(IllegalStateException.class,()->failures.stage(OwnerLifecycle.Stage.LOADED_CONFIG),"load failure escapes after draining");eq(failing.pendingCount(),0,"load failure does not restore consumed queue");eq(failures.loaded.get("version"),26,"version assigned before load failure");
        failing.migrate(OverlayMigration.SourceKind.OVERLAY,map());eq(failing.pendingCount(),0,"empty overlay retry does nothing");
        OverlayMigration malformed=new OverlayMigration(()->null);malformed.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("clearGlass",null));fails(UnsupportedOperationException.class,()->malformed.migrate(OverlayMigration.SourceKind.OVERLAY,map()),"null clear-glass conversion fails at consumer time");eq(malformed.pendingCount(),1,"null conversion retained after failure");
        OverlayMigration badOptions=new OverlayMigration(()->null);badOptions.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",false));fails(ClassCastException.class,()->badOptions.migrate(OverlayMigration.SourceKind.OVERLAY,map("options",null)),"explicit null options is not replaced when queue is nonempty");eq(badOptions.pendingCount(),1,"malformed options do not consume queue");

        Overlay sharedOverlay=new Overlay();ProfileMigration.SharedSteps shared=new ProfileMigration.SharedSteps(()->()->sharedOverlay);
        PackOrganizer pack=new PackOrganizer(new OwnerLifecycle.Runtime(){},new KeyClashes(()->false,()->{}),shared);pack.initialize();pack.loadInPlace(map("version",18));eq(sharedOverlay.listeners.size(),0,"newer profile never constructs shared step 17");
        pack.loadInPlace(map("version",17));eq(sharedOverlay.listeners.size(),1,"first version-17 profile constructs shared step exactly once");
        shared.overlay().migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",true));sharedOverlay.stage=OwnerLifecycle.Stage.LOADED_CONFIG;
        pack.loadInPlace(map("version",18));eq(shared.overlay().pendingCount(),1,"version 18 skips shared flush");pack.loadInPlace(map("version",17));eq(shared.overlay().pendingCount(),0,"Pack's OTHER branch flushes a loaded overlay");
        PackOrganizer second=new PackOrganizer(new OwnerLifecycle.Runtime(){},new KeyClashes(()->false,()->{}),shared);second.initialize();second.loadInPlace(map("version",17));eq(sharedOverlay.listeners.size(),1,"shared context reuses migration instance across Pack owners");
        AtomicReference<OverlayMigration.Client> lateClient=new AtomicReference<>();OverlayMigration late=new OverlayMigration(lateClient::get);lateClient.set(()->sharedOverlay);late.migrate(OverlayMigration.SourceKind.GENERAL_SETTINGS,map("redString",false));eq(sharedOverlay.listeners.size(),1,"client arriving after construction does not attach a deferred listener");eq(late.pendingCount(),0,"late client is still observed by migrate-time flush");
        System.out.println("OverlayMigrationTest: "+checks+" checks");
    }
}
