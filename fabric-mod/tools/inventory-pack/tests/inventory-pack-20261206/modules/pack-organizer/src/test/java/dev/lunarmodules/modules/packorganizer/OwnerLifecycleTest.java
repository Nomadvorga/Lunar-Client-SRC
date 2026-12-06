package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;

public final class OwnerLifecycleTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static final class Runtime implements OwnerLifecycle.Runtime {
        final List<String> trace=new ArrayList<>();final List<Throwable> errors=new ArrayList<>();
        OwnerLifecycle.Server server;int version=1;boolean failPost;
        public int versionOrdinal(){return version;}
        public OwnerLifecycle.Server server(){return server;}
        public Object resource(String path){trace.add(path);return path;}
        public String translate(String path,String key,Object... arguments){return key.equals("name")?"Páck Organizer":key.equals("showIncompatible")?"Show Incompatible":key;}
        public boolean apolloAvailable(){return true;}
        public void broadcastEnabled(BooleanSetting setting,String ownerId,Boolean value){trace.add("broadcast:"+value);}
        public void postEnabled(OwnerLifecycle owner,boolean enabled){trace.add("post:"+enabled+":"+owner.stage()+":"+owner.enabled());if(failPost)throw new IllegalStateException("post");}
        public void caught(Throwable error){errors.add(error);}
    }
    public static void main(String[] args){
        Runtime runtime=new Runtime();AtomicInteger refresh=new AtomicInteger();PackOrganizer pack=new PackOrganizer(runtime,new KeyClashes(()->true,refresh::incrementAndGet));OwnerLifecycle owner=pack.owner();
        eq(owner.stage(),OwnerLifecycle.Stage.CONSTRUCTOR,"constructor stage");check(!pack.enabled()&&pack.rawEnabled(),"constructor keeps cache false and raw true");eq(pack.settings.roots().size(),0,"constructor does not build settings");eq(owner.traits().size(),6,"constructor installs six traits");
        eq(runtime.trace,List.of("lunar:icons/features/pack_organizer-20x20.png","lunar:icons/features/pack_organizer-52x52.png"),"constructor texture requests and no transition");runtime.trace.clear();
        List<String> stages=new ArrayList<>();owner.traits().listen(OwnerTraits.STAGE,(reason,before,next)->stages.add(before+">"+next+":"+owner.stage()+":"+owner.enabled()));
        owner.traits().listen(OwnerTraits.DETAILS,(reason,before,next)->check(owner.traits().get(OwnerTraits.DETAILS)==null,"details compute notification precedes storage"));
        pack.initialize();eq(owner.stage(),OwnerLifecycle.Stage.OPTIONS_INITIALIZED,"childless initialization final stage");check(!pack.enabled(),"initialization alone never refreshes cache");eq(refresh.get(),0,"initialization no key refresh");
        eq(stages,List.of("CONSTRUCTOR>INITIALIZED:CONSTRUCTOR:false","INITIALIZED>OPTIONS_INITIALIZED:INITIALIZED:false"),"initialization prepublication stage notifications");stages.clear();
        eq(new ArrayList<>(pack.settings.roots()),List.of(pack.showIncompatibleSetting),"one concrete option");eq(pack.showIncompatibleSetting.node().id(),PackOrganizer.ID,"node owner metadata");check(!owner.traits().has(OwnerTraits.CHILDREN),"empty children trait removed");
        OwnerLifecycle.SearchIndex index=owner.traits().get(OwnerTraits.INDEX);check(index.matches("pack",false)&&index.matches("incompat",true),"search normalized names and setting words");check(!index.matches("incompat",false),"setting search conditional");
        pack.loadRegistered(Map.of("enabled",true));check(pack.enabled(),"registration updates cache");eq(owner.stage(),OwnerLifecycle.Stage.COMPLETE,"registration COMPLETE after listener");
        check(runtime.trace.contains("post:true:LOADED_CONFIG:true"),"transition sees LOADED_CONFIG and published cache");eq(refresh.get(),1,"registration immediate callback key refresh");
        eq(stages,List.of("OPTIONS_INITIALIZED>LOADING_CONFIG:LOADING_CONFIG:false","LOADING_CONFIG>LOADED_CONFIG:LOADED_CONFIG:false","LOADED_CONFIG>COMPLETE:COMPLETE:true"),"registry ordinary stage puts publish first");
        runtime.trace.clear();pack.setEnabled(false);check(!pack.enabled(),"listener updates cached enablement");eq(runtime.trace,List.of("broadcast:false","post:false:COMPLETE:false"),"enabled broadcast before transition");eq(refresh.get(),2,"toggle refresh");
        AtomicBoolean parent=new AtomicBoolean(false);owner.traits().put(OwnerTraits.PARENT,parent::get);pack.setEnabled(true);check(!pack.enabled(),"parent disabled gate");
        check(pack.overrideAllowed(Setting.OverrideKind.SERVER,true),"allowed intercept published");check(!pack.enabled(),"parent takes precedence over allowed override");parent.set(true);owner.updateEnabled();check(pack.enabled(),"parent gate clears");
        OwnerLifecycle.Server required=new OwnerLifecycle.Server(){};owner.traits().put(OwnerTraits.SUPPORT,new OwnerLifecycle.Support(false,required));owner.updateEnabled();check(!pack.enabled(),"required server blocks allowed true");runtime.server=required;owner.updateEnabled();check(pack.enabled(),"server permits allowed value independent of supported flag");check(!owner.registrySupported(),"registry support is separate");
        owner.traits().remove(OwnerTraits.SUPPORT);owner.traits().remove(OwnerTraits.PARENT);check(!pack.overrideAllowed(Setting.OverrideKind.CLIENT_OVERRIDE,false),"lower priority insertion retains effective value and returns false");
        // SERVER is the first enum value, so lower-priority insertion must retain its effective value.
        eq(owner.traits().get(OwnerTraits.ALLOWED).value(),Optional.of(true),"intercept enum precedence");
        pack.overrideAllowed(Setting.OverrideKind.SERVER,null);check(!pack.enabled(),"removing first override exposes second");pack.overrideAllowed(Setting.OverrideKind.CLIENT_OVERRIDE,null);check(pack.enabled(),"last override restores preoverride value");
        OwnerLifecycle.Dynamic dynamic=new OwnerLifecycle.Dynamic(true);owner.traits().put(OwnerTraits.DYNAMIC,dynamic);owner.updateEnabled();check(!dynamic.active()&&!owner.active(),"no event trait clears dynamic state");owner.traits().put(OwnerTraits.EVENTS,new Object());dynamic.active(true);owner.updateEnabled();check(owner.active(),"event trait preserves dynamic state");

        Runtime oldRuntime=new Runtime();oldRuntime.version=0;PackOrganizer old=new PackOrganizer(oldRuntime,new KeyClashes(()->false,()->{}));old.initialize();check(old.settings.roots().isEmpty()&&!old.owner().traits().has(OwnerTraits.OPTIONS),"minimum VERSION gate prunes option and empty options trait");
        Map<String,Object> legacy=new LinkedHashMap<>();legacy.put("options",new LinkedHashMap<>(Map.of("showIncompatible_bl",false)));old.loadInPlace(legacy);check(old.rawShowIncompatible(),"retired option migration does not load removed setting");
        Runtime failureRuntime=new Runtime();failureRuntime.failPost=true;PackOrganizer failed=new PackOrganizer(failureRuntime,new KeyClashes(()->true,()->{throw new AssertionError("post failed before refresh");}));failed.initialize();failed.loadRegistered(Map.of());
        check(failed.enabled()&&failed.owner().stage()==OwnerLifecycle.Stage.COMPLETE,"immediate callback exception keeps earlier state and registration continues");eq(failureRuntime.errors.size(),1,"immediate listener Exception caught");
        Runtime malformedRuntime=new Runtime();PackOrganizer malformed=new PackOrganizer(malformedRuntime,new KeyClashes(()->false,()->{}));malformed.initialize();malformed.loadRegistered(Map.of("version",26,"enabled",false,"options","bad"));check(!malformed.enabled()&&malformed.owner().stage()==OwnerLifecycle.Stage.COMPLETE,"registry catches malformed component then finishes registration");eq(malformedRuntime.errors.size(),1,"registry reports load exception");
        System.out.println("OwnerLifecycleTest: "+checks+" checks");
    }
}
