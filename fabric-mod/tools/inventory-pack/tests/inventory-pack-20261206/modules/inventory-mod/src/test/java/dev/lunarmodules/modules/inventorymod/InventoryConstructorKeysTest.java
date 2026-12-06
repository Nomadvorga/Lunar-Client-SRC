package dev.lunarmodules.modules.inventorymod;

import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** INV-SEM-001: same concrete probes run on the immutable 3798 predecessor. */
public final class InventoryConstructorKeysTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(Object actual,Object expected,String label){check(Objects.equals(actual,expected),label+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String label){try{action.run();throw new AssertionError("no failure: "+label);}catch(IllegalStateException expected){checks++;}}
    private static final class Native implements Input.NativeKey {
        Set<Input.KeyClash> members=Set.of();int callbacks;
        public Object object(){return this;}public String id(){return "nativeF";}public String label(){return "Native F";}public Input.Key key(){return Input.Key.KEY_F;}public String category(){return "native";}
        public void clashes(Set<Input.KeyClash> value){callbacks++;members=value;}
    }
    private static final class Host implements Input.KeyHost {
        final Native nativeF=new Native();boolean loaded=true,screen,failRefresh;int mappings,labels;
        public boolean clientLoaded(){return loaded;}public boolean gameSettingsPresent(){return true;}public boolean clashScreenPresent(){return screen;}
        public Iterable<? extends Input.NativeKey> bindings(){return List.of(nativeF);}public Collection<?> replacementBindings(){return List.of();}
        public boolean clientServicesPresent(){return false;}public boolean featureManagerPresent(){throw new AssertionError("services guard");}public Collection<String> excludedCategories(){throw new AssertionError("services guard");}
        public void refreshMappings(){mappings++;if(failRefresh)throw new IllegalStateException("refresh");}
    }
    private static InventoryLifecycle.Runtime runtime(Host host,Input.KeyClashes registry){var runtime=new InventoryLifecycle.Runtime(()->0,registry);runtime.labels(new InventoryLifecycle.Labels(){public String feature(String id,String key){return key;}public String setting(String id){if(id.equals("invSearchOpenKeybind"))host.labels++;return "label:"+id;}});return runtime;}
    private static boolean contains(Set<Input.KeyClash> set,Object key){return set.stream().anyMatch(member->member.keyObject()==key);}
    private static void concrete(){
        Host host=new Host();var registry=new Input.KeyClashes(host);var runtime=runtime(host,registry);InventoryMod owner=new InventoryMod(0,()->0,()->0);var life=owner.initialize(runtime);
        check(!life.root().children().contains(life.child("INVENTORY_SEARCH")),"version-zero Search remains filtered");check(!life.child("INVENTORY_SEARCH").optionsPublished(),"no forced options initialization");eq(life.child("INVENTORY_SEARCH").stage(),InventoryLifecycle.Stage.CONSTRUCTOR,"excluded Search remains constructor stage");eq(owner.search.key.hierarchy().ownerId,null,"Search hierarchy stays unbaked");check(!owner.search.key.hidden(),"unbaked default Search key is not hidden");
        eq(registry.labels().get("invSearchOpenKeybind"),"label:invSearchOpenKeybind","constructor-owned default CtrlF label");eq(owner.search.key.keyClashMembers().size(),1,"default CtrlF shared singleton");check(contains(owner.search.key.keyClashMembers(),owner.search.key),"singleton contains concrete identity");eq(owner.search.key.keyClashes(),Set.of(),"unique UI membership remains empty");check(!contains(host.nativeF.members,owner.search.key),"default CtrlF does not clash with plain native F");eq(host.labels,1,"one tracked Lunar publication at initialization");eq(host.nativeF.callbacks,1,"one native publication at initialization");eq(host.mappings,1,"one final mapping callback");
        owner.search.key.set(new Input.Binding(Input.Key.KEY_F));check(contains(owner.search.key.keyClashMembers(),host.nativeF),"direct setter joins existing native F group");check(contains(host.nativeF.members,owner.search.key),"native shared set observes constructor key after direct setter");eq(owner.search.key.keyClashMembers(),host.nativeF.members,"same membership contents");check(owner.search.key.keyClashMembers()==host.nativeF.members,"same live shared set identity");eq(host.labels,2,"setter has exactly one targeted Lunar publication");eq(host.nativeF.callbacks,1,"targeted Lunar setter adds no native callback");
        registry.refresh();eq(host.labels,3,"full refresh has no duplicate Lunar registration");eq(host.nativeF.callbacks,2,"full refresh publishes native once");eq(host.nativeF.members.size(),2,"full F group contains precisely native and Search");registry.refresh(host.nativeF);eq(host.labels,3,"targeted native refresh does not republish Lunar");eq(host.nativeF.callbacks,3,"targeted native callback once");
        owner.search.key.trackKeyConflicts(false);registry.refresh();check(!contains(host.nativeF.members,owner.search.key),"tracking predicate still removes existing member");owner.search.key.trackKeyConflicts(true);owner.search.key.hiddenWhen(()->true);registry.refresh();check(!contains(host.nativeF.members,owner.search.key),"hidden predicate still excludes constructed member");
        owner.search.key.hiddenWhen(()->false);registry.refresh();check(contains(host.nativeF.members,owner.search.key),"visible tracked key is restored");int labels=host.labels;owner.search.key.listenLater(value->{throw new IllegalStateException("setter listener");});fails(()->owner.search.key.set(new Input.Binding(Input.Key.KEY_G)),"setter failure skips targeted registry refresh");eq(owner.search.key.raw().key(),Input.Key.KEY_G,"setter raw reached mutation retained");eq(host.labels,labels,"listener failure skips labels and refresh");check(contains(host.nativeF.members,owner.search.key),"old shared membership remains at failure cut");registry.refresh();check(!contains(host.nativeF.members,owner.search.key),"later full traversal consumes reached raw mutation");
    }
    private static void constructionFailure(){Host host=new Host();host.failRefresh=true;var registry=new Input.KeyClashes(host);var runtime=runtime(host,registry);InventoryMod owner=new InventoryMod(0,()->0,()->0);fails(()->owner.initialize(runtime),"final mapping callback failure");check(owner.lifecycle()!=null&&owner.lifecycle().started(),"initialized lifecycle retained at final callback failure");eq(owner.search.key.keyClashMembers().size(),1,"constructor key membership remains on final refresh failure");check(!owner.lifecycle().child("INVENTORY_SEARCH").optionsPublished(),"failure does not initialize excluded Search");host.failRefresh=false;registry.refresh();eq(host.labels,2,"recovery full refresh still has one registration");}
    public static void main(String[] args)throws Exception{Path fixture=Path.of("evidence/audits/20261206-inventory-policy-closure/authority-files.txt");List<String> paths=new ArrayList<>(Files.readAllLines(fixture));paths.add(fixture.toString().replace('\\','/'));for(String file:paths)if(!file.isBlank()&&!file.startsWith("#"))System.out.println("CONSTRUCTOR_KEY_INPUT_SHA256 "+HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(file))))+" "+file);concrete();constructionFailure();System.out.println("InventoryConstructorKeysTest: "+checks+" checks PASS; INV-SEM-001 concrete constructor identity, filtering, native shared sets and failure cuts");}
}
