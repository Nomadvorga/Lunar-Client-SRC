package dev.lunarmodules.modules.inventorymod;

import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.function.*;
import static dev.lunarmodules.modules.inventorymod.InventoryOverrides.Reason.*;

/** Concrete Inventory manager paths, not a reconstruction of other features. */
public final class InventoryConcretePolicyTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(Object actual,Object expected,String label){check(Objects.equals(actual,expected),label+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String label){try{action.run();throw new AssertionError("no failure: "+label);}catch(IllegalStateException expected){checks++;}}
    private static InventoryMod owner(){return new InventoryMod(6,()->0,()->0);}
    private static void inputs()throws Exception{
        String fixture="evidence/audits/20261205-framework-concrete-reconciliation/authority-files.txt";
        List<String> paths=new ArrayList<>(Files.readAllLines(Path.of(fixture)));paths.add(fixture);
        for(String file:paths){if(file.isEmpty()||file.startsWith("#"))continue;byte[] bytes=Files.readAllBytes(Path.of(file));System.out.println("CONCRETE_INPUT_SHA256 "+HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes))+" "+file);}
    }
    private static void featureReasons(){
        for(var first:InventoryOverrides.Reason.values())for(var second:InventoryOverrides.Reason.values()){
            InventoryMod owner=owner();var life=owner.initialize();owner.setEnabled(true);var node=life.root();
            check(node.override(first,false),"first feature override changes effective reference");node.override(second,true);
            var selected=first==second||second.ordinal()<first.ordinal()?second:first;
            eq(node.overrideReason(),selected,"EnumMap declaration priority");eq(node.overrideValue(),selected==second,"priority picks stored reference");
            if(first!=second)node.override(second,null);node.override(first,null);
            check(owner.rawEnabled()&&owner.enabled()&&node.overrideValue()==null,"last reason removal restores first captured switch");
        }
        InventoryMod owner=owner();var runtime=new InventoryLifecycle.Runtime(()->0);var life=owner.initialize(runtime);owner.setEnabled(true);var node=life.root();List<String> trace=new ArrayList<>();
        runtime.broadcaster(new InventoryLifecycle.Broadcast(){public void feature(String id,boolean value){trace.add(id+":"+value+":"+owner.rawEnabled());throw new AssertionError("broadcast only");}});
        check(node.override(CLIENT_REMOTE,false),"remote feature reason is locally executable");eq(trace,List.of("INVENTORY_MOD:false:true"),"feature broadcast precedes raw-switch update");eq(runtime.drainBroadcastFailures().size(),1,"feature broadcast Throwable retained and swallowed");
        owner.dontResetCursor.override(CLIENT_REMOTE,true);owner.resetCursorTimeout.override(SERVER,4F);runtime.clearServerOverrides();check(owner.dontResetCursor.overridden(),"server reset preserves option CLIENT_REMOTE");check(!owner.resetCursorTimeout.overridden(),"server reset removes option SERVER");eq(node.overrideReason(),CLIENT_REMOTE,"server reset preserves feature CLIENT_REMOTE");
        InventoryMod broken=owner();var brokenLife=broken.initialize();broken.setEnabled(true);brokenLife.root().onDisable(()->{throw new IllegalStateException("disable");});fails(()->brokenLife.root().override(CLIENT_REMOTE,false),"switch callback escapes feature override");check(!broken.rawEnabled()&&brokenLife.root().overrideValue()==Boolean.FALSE,"failed switch retains map and raw publication");
    }
    private static void criteria(){
        InventoryMod owner=owner();var runtime=new InventoryLifecycle.Runtime(()->0);var life=owner.initialize(runtime);List<String> trace=new ArrayList<>();
        life.child(InventoryHud.ID).criteria(s->{trace.add("hud-feature");return true;},true);
        owner.hud.showEmpty.criteria(s->{trace.add("hud-option");return true;},false);
        owner.dontResetCursor.criteria(s->{trace.add("root-option");return true;},true);
        life.root().criteria(s->{trace.add("root-feature");return true;},true);
        runtime.applyCriteria("context");eq(trace,List.of("hud-option","hud-feature","root-option","root-feature"),"criteria child subtree then owner options then self");check(owner.enabled()&&!owner.hud.showEmpty.get()&&owner.dontResetCursor.get(),"concrete criteria takes local effects");
        runtime.clearCriteria();check(!owner.enabled()&&owner.hud.showEmpty.get()&&!owner.dontResetCursor.get(),"criteria clearing restores raw values and root switch");trace.clear();runtime.applyCriteria("again");eq(trace.size(),4,"predicate entries remain registered after clearing");
        Options options=new Options();var value=options.bool("conditional",false);List<String> or=new ArrayList<>();value.criteria(s->{or.add("first");return true;},true);value.criteria(s->{or.add("second");return false;},false);value.applyCriteria(null);eq(or,List.of("first"),"OR predicates short-circuit in registration order");check(!value.get()&&value.overridden(),"last registered conditional value used even when earlier predicate wins");value.override(CLIENT_REMOTE,true);value.clearCriteria();eq(value.overrideReason(),CLIENT_REMOTE,"option criteria clearing does not erase another reason");
        InventoryMod failed=owner();var failedLife=failed.initialize();failed.hud.showEmpty.criteria(s->{throw new IllegalStateException("predicate");},false);failed.dontResetCursor.criteria(s->true,true);fails(()->failedLife.root().applyCriteria("x"),"criteria predicate exception escapes traversal");check(!failed.dontResetCursor.overridden(),"failed child stops owner options");
        Options colors=new Options();var color=colors.color("color",-1);color.criteria(s->true,0xff010203);color.applyCriteria("x");eq(color.overrideReason(),CLIENT_CRITERIA,"color uses same single-slot conditional policy");color.clearCriteria();eq(color.get(),-1,"color clear restores raw color");
    }
    private static void optionCuts(){
        Options options=new Options();var value=options.add("ref",new String("raw"),v->(String)v,v->v,UnaryOperator.identity());String captured=new String("captured"),replacement=new String("replacement");List<String> trace=new ArrayList<>();boolean[] reenter={true};
        options.broadcaster((setting,next)->{trace.add("broadcast:"+next);if(reenter[0]){reenter[0]=false;value.override(CLIENT_REMOTE,replacement);}});value.listenLater(next->trace.add("listen:"+next));value.override(SERVER,captured);
        eq(trace,List.of("broadcast:captured","broadcast:replacement","listen:replacement","listen:captured"),"override captures effective reference before reentrant broadcast");check(value.get()==replacement,"reentrant replacement remains published");
        options.broadcaster((setting,next)->{throw new AssertionError("broadcast");});value.override(SERVER,captured);eq(options.drainBroadcastFailures().size(),1,"option broadcast Error swallowed");value.listenLater(next->{throw new IllegalStateException("listener");});fails(()->value.override(SERVER,replacement),"option listener failure escapes");check(value.get()==replacement,"option override survives listener failure");
        Options raw=new Options();var rawValue=raw.bool("raw",false);List<String> order=new ArrayList<>();raw.broadcaster((setting,next)->order.add("broadcast"));rawValue.listenLater(next->{order.add("listener");throw new IllegalStateException("raw listener");});fails(()->rawValue.set(true),"raw listener failure precedes broadcast");eq(order,List.of("listener"),"no later broadcast after raw listener failure");
        InventoryMod owner=owner();var runtime=new InventoryLifecycle.Runtime(()->0);owner.initialize(runtime);List<String> nested=new ArrayList<>();runtime.broadcaster(new InventoryLifecycle.Broadcast(){public void option(String node,String id,Object value){nested.add(node+":"+id+":"+value);}});owner.hud.color.chroma.set(true);eq(nested,List.of("INVENTORY_HUD:chroma:true"),"nested color value uses owner broadcast boundary");
    }
    private static final class Native implements Input.NativeKey {
        final Object object=new Object();final String id;String category="normal";Input.Key key=Input.Key.KEY_F;Set<Input.KeyClash> members=Set.of();int publishes;
        Native(String id){this.id=id;}public Object object(){return object;}public String id(){return id;}public String label(){return id.toUpperCase(Locale.ROOT);}public Input.Key key(){return key;}public String category(){return category;}public void clashes(Set<Input.KeyClash> value){members=value;publishes++;}
    }
    private static final class Host implements Input.KeyHost {
        boolean loaded,settings,screen,services=true,manager=true;int settingsReads,enumerations,refreshes;final List<Native> bindings=new ArrayList<>();final List<Object> replacements=new ArrayList<>();final Set<String> excluded=new HashSet<>();
        public boolean clientLoaded(){return loaded;}public boolean gameSettingsPresent(){settingsReads++;return settings;}public boolean clashScreenPresent(){return screen;}public Iterable<Native> bindings(){enumerations++;return bindings;}public Collection<?> replacementBindings(){return replacements;}public boolean clientServicesPresent(){return services;}public boolean featureManagerPresent(){return manager;}public Collection<String> excludedCategories(){return excluded;}public void refreshMappings(){refreshes++;}
    }
    private static void keyHost(){
        Host host=new Host();Native nativeKey=new Native("native.action"),bridge=new Native("bridge.action");host.bindings.addAll(List.of(nativeKey,bridge));host.replacements.add(bridge.object);Input.KeyClashes registry=new Input.KeyClashes(host);InventoryMod owner=owner();owner.initialize(new InventoryLifecycle.Runtime(()->0,registry));
        eq(host.settingsReads,0,"client-unloaded short-circuits settings read");eq(host.enumerations,0,"unavailable path never enumerates keys");owner.search.openWithKey.set(true);owner.search.key.set(new Input.Binding(Input.Key.KEY_F));host.loaded=true;registry.refresh();eq(host.enumerations,0,"missing settings short-circuits refresh");host.settings=true;registry.refresh();
        eq(owner.search.key.keyClashMembers().size(),2,"tracked Search plus native F, root disabled and owner-null");check(nativeKey.members==owner.search.key.keyClashMembers(),"native key gets shared captured bucket");eq(bridge.publishes,0,"replacement native bridge publication suppressed locally");check(registry.labels().containsKey("bridge.action"),"suppression still reaches label publication");
        host.excluded.add("normal");registry.refresh();check(owner.search.key.keyUnique()&&nativeKey.members.isEmpty(),"excluded category removes native membership but still publishes empty");host.manager=false;registry.refresh();check(!owner.search.key.keyUnique(),"missing feature manager bypasses category exclusion");host.manager=true;host.services=false;registry.refresh();check(!owner.search.key.keyUnique(),"missing services bypasses category exclusion");host.services=true;host.excluded.clear();host.screen=true;registry.refresh();check(owner.search.key.duplicateKeyTag(),"only supported clash screen enables duplicate-tag callbacks");
        owner.search.key.override(CLIENT_REMOTE,new Input.Binding(Input.Key.KEY_F));registry.refresh();check(owner.search.key.keyClashMembers().isEmpty(),"overridden hidden concrete key cleared by full refresh");owner.search.key.override(null);registry.refresh();nativeKey.key=Input.Key.KEY_L;registry.refresh(nativeKey);check(owner.search.key.keyUnique(),"incremental typed native event migrates source group");eq(nativeKey.members.size(),1,"incremental native key singleton retains self");
        host.bindings.clear();registry.refresh();check(nativeKey.members.isEmpty(),"full refresh clears stale native entry");check(host.refreshes>0,"full refresh reaches mapping primitive");
    }
    private static void concreteGraphs(){
        for(int version:new int[]{0,1,5,6,29,30})for(boolean export:new boolean[]{false,true})for(boolean development:new boolean[]{false,true}){
            InventoryMod owner=new InventoryMod(version,()->0,()->0);InventoryLifecycle.Runtime runtime=new InventoryLifecycle.Runtime(()->0);runtime.environment(export,development);var life=owner.initialize(runtime);
            boolean search=version>=1||export||development;eq(life.root().children().size(),search?4:3,"concrete version and environment child availability");eq(owner.settings().all().stream().map(Options.Setting::id).toList(),List.of("dontResetCursor","resetCursorTimeout"),"fixed owner rows");
            eq(owner.hud.settingGraph().all().stream().map(Options.Setting::id).toList(),List.of("showEmpty","background","mcBackground","grid","gridColor","backgroundColor","color","scale"),"fixed HUD rows and hierarchy");
            check(owner.hud.grid.hidden(),"HUD grid hidden by mcBackground");owner.hud.mcBackground.set(false);check(!owner.hud.grid.hidden(),"HUD hide predicate is local");
            life.child(InventoryHud.ID).rebuildSettings();check(!owner.hud.grid.hidden(),"concrete rebake rebuilds hierarchy with current predicate");eq(owner.hud.settingGraph().baker().production(),!development,"environment chooses actual baker");
            if(search){eq(owner.search.settingGraph().all().size(),8,"concrete Search rows");check(life.child(InventorySearch.ID).settings().metadataExport()==export,"Search export retained independently of event guard");}
            owner.setEnabled(true);owner.search.setEnabled(true);int[] constructed={0};runtime.events.post(InventoryEvents.C04416.class,()->{constructed[0]++;return null;});eq(constructed[0],version>=1?1:0,"real event constructor guard remains version>=1");
        }
    }
    private static void backendContracts(){
        Options options=new Options();var value=options.integer("value",1,0,10);List<String> calls=new ArrayList<>();value.codec(new Options.Codec<Integer>(){public Integer decode(Object input){calls.add("decode:"+input);return 4;}public Object encode(Integer input){calls.add("encode:"+input);return "four";}});options.load(Map.of("value","backend"));eq(value.get(),4,"injected strict codec participates before setter");eq(options.save(),Map.of("value","four"),"injected codec owns encoded payload");eq(calls,List.of("decode:backend","encode:4"),"codec boundary leaves local traversal order intact");
        InventoryTraits.Key<String> key=new InventoryTraits.Key<>();int[] computes={0};InventoryTraitMap fallback=new InventoryTraitMap();InventoryTraits.Backend backend=new InventoryTraits.Backend(){public Object get(int id){return fallback.get(id);}public void put(int id,Object next){fallback.put(id,next);}public Object remove(int id){return fallback.remove(id);}public int size(){return fallback.size();}public List<Integer> ids(){return fallback.ids();}public List<Object> values(){return fallback.values();}public Object computeIfPresent(int id,IntFunction<Object> factory){computes[0]++;throw new IllegalStateException("backend present");}public Object computeIfAbsent(int id,IntFunction<Object> factory){computes[0]++;Object next=factory.apply(id);throw new IllegalStateException("backend after callback");}};
        InventoryTraits traits=new InventoryTraits(backend);List<String> trace=new ArrayList<>();traits.listen(key,(change,before,next)->trace.add(before+":"+next));fails(()->traits.ifAbsent(key,k->"next"),"backend compute owns post-callback failure");eq(trace,List.of("null:next"),"local trait notification still occurs inside backend callback");check(traits.get(key)==null,"backend controls publication after callback");eq(computes[0],1,"one delegated compute operation");
        var runtime=new InventoryLifecycle.Runtime(()->0);int[] stores={0};runtime.traits(()->{stores[0]++;return new InventoryTraits();});owner().initialize(runtime);eq(stores[0],5,"one injectable store per concrete constructed node");
    }
    public static void main(String[] args)throws Exception{inputs();featureReasons();criteria();optionCuts();keyHost();concreteGraphs();backendContracts();System.out.println("InventoryConcretePolicyTest: "+checks+" checks PASS; concrete versions/modes, overrides/criteria, key host policy and typed backend cuts; no original/native execution");}
}
