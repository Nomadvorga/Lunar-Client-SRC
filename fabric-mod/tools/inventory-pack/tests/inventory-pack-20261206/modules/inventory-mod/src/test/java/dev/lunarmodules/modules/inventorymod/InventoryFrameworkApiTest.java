package dev.lunarmodules.modules.inventorymod;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.function.*;

/** Source-derived framework API probes for the two cross-owner UI obligations. */
public final class InventoryFrameworkApiTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(Object actual,Object expected,String label){check(Objects.equals(actual,expected),label+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String label){try{action.run();throw new AssertionError("no failure: "+label);}catch(IllegalStateException expected){checks++;}}
    private static Input.Binding key(Input.Key key){return new Input.Binding(key);}
    private static Options.Value<Input.Binding> option(Options options,String id){return options.binding(id,key(Input.Key.KEY_L));}
    private static void authority(String file)throws Exception{byte[] bytes=Files.readAllBytes(Path.of(file));System.out.println("FRAMEWORK_INPUT_SHA256 "+HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes))+" "+file);}
    private static void inputs()throws Exception{
        String base="evidence/audits/20261205-framework-recovery-g/";authority(base+"manifest.json");
        for(String name:List.of("com/moonsworth/lunar/client/util/C_04834","com/moonsworth/lunar/client/util/C_04834$C_04835","com/moonsworth/lunar/p_23/p_70/C_00706","com/moonsworth/lunar/p_23/p_70/C_00709","com/moonsworth/lunar/client/p_54/C_02706","com/moonsworth/lunar/client/p_54/C_02712","com/moonsworth/lunar/client/p_54/C_02723","com/moonsworth/lunar/client/p_54/C_02754","com/moonsworth/lunar/client/p_15/p_66/C_02160","com/moonsworth/lunar/client/p_13/p_45/p_66/C_02103","com/moonsworth/lunar/client/p_62/p_09/p_18/InventoryMod","com/moonsworth/lunar/client/p_62/p_09/p_18/p_10/SlotLocking","com/moonsworth/lunar/client/p_62/p_09/p_18/p_10/SlotBinding","com/moonsworth/lunar/client/p_62/p_09/p_18/p_10/p_10/InventorySearch")){
            authority(base+"source/"+name+".java");authority(base+"mapping/"+name+".tiny");authority(base+"javap/"+name+".txt");
        }
    }
    private static void metadata(){
        InventoryMod owner=new InventoryMod(6,()->0,()->0);
        eq(owner.search.theme.uiType(),Options.UiType.DROPDOWN,"Theme type before initialization");eq(owner.search.theme.icon(),Options.Icon.PI_COLOR_PALETTE_STROKE,"Theme original icon");
        eq(owner.search.scale.uiType(),Options.UiType.DROPDOWN,"Scale type before initialization");eq(owner.search.scale.icon(),Options.Icon.PI_MAXIMIZE_LINE_ARROW_STROKE,"Scale original icon");
        eq(owner.search.position.uiType(),Options.UiType.RADIO,"Position default enum type");eq(owner.search.position.icon(),null,"Position has no icon");
        check(!owner.locking.key.trackKeyConflicts()&&!owner.binding.key.trackKeyConflicts(),"both original L bindings opt out of clash membership");check(owner.search.key.trackKeyConflicts(),"Search retains tracking");
        Options options=new Options();var value=options.enumeration("choice",InventorySearch.Theme.LIGHT,t->t.id);eq(value.uiType(),Options.UiType.RADIO,"generic enum defaults RADIO");eq(value.icon(),null,"generic enum defaults no icon");
        int[] calls={0};value.listenLater(v->calls[0]++);value.uiType(Options.UiType.DROPDOWN).icon(Options.Icon.PI_COLOR_PALETTE_STROKE);eq(calls[0],0,"metadata has no value notification");eq(options.save(),Map.of(),"metadata does not enter persisted value data");
        owner.initialize(new InventoryLifecycle.Runtime(()->0,new Input.KeyClashes()));owner.search.theme.reset();eq(owner.search.theme.uiType(),Options.UiType.DROPDOWN,"reset preserves metadata");check(owner.search.key.keyUnique(),"one tracked concrete key is unique");eq(owner.search.key.keyClashMembers().size(),1,"concrete Runtime registers actual Search key");check(owner.locking.key.keyClashMembers().isEmpty()&&owner.binding.key.keyClashMembers().isEmpty(),"untracked L values remain bound without membership");eq(owner.locking.key.get().key(),Input.Key.KEY_L,"tracking flag does not unbind");
    }
    private static void membership(){
        Options options=new Options();var a=option(options,"a");var b=option(options,"b");check(a.keyUnique()&&b.keyUnique(),"equal unregistered bindings do not imply original clashes");
        Input.KeyClashes registry=new Input.KeyClashes();registry.register(a,()->true,()->"Alpha");registry.register(b,()->true,()->"Beta");registry.refresh();
        check(!a.keyUnique()&&!b.keyUnique(),"two published members are duplicates");check(a.keyClashMembers()==b.keyClashMembers(),"same group retains shared set identity");eq(a.keyClashes().size(),2,"clash set includes self");eq(registry.labels().get("a"),"Alpha","labels are captured on membership publication");
        b.set(new Input.Binding(false,true,false,Input.Key.KEY_L));check(a.keyUnique()&&b.keyUnique(),"modifier tuple splits groups");eq(a.keyClashes(),Set.of(),"singleton returns empty clash view");eq(a.keyClashMembers().size(),1,"singleton raw membership retained");
        b.set(key(Input.Key.KEY_L));check(!a.keyUnique(),"key change rejoins original bucket");b.trackKeyConflicts(false);check(!a.keyUnique(),"flag setter does not eagerly rewrite membership");registry.refresh();check(a.keyUnique()&&b.keyUnique()&&b.keyClashMembers().isEmpty(),"full refresh clears opted-out previous member");eq(b.get().key(),Input.Key.KEY_L,"opt-out never forces unbinding");
        b.trackKeyConflicts(true);registry.refresh();b.set(key(Input.Key.KEY_NONE));check(b.keyClashMembers().isEmpty()&&a.keyUnique(),"NONE has empty membership");registry.unregister(a);registry.refresh();check(a.keyClashMembers().isEmpty(),"full refresh clears removed registered option");
    }
    private static void eligibilityAndExternal(){
        boolean[] available={false},enabled={true},hidden={false};int[] full={0};Options options=new Options();var a=option(options,"a");var b=option(options,"b");a.hiddenWhen(()->hidden[0]);
        Input.KeyClashes registry=new Input.KeyClashes(()->available[0],()->false,()->full[0]++);registry.register(a,()->enabled[0],()->"Alpha");registry.register(b,()->true,()->"Beta");registry.refresh();check(a.keyClashMembers().isEmpty(),"unavailable framework skips grouping");eq(full[0],0,"unavailable framework skips full-refresh callback");available[0]=true;registry.refresh();check(!a.keyUnique(),"available framework performs full refresh");
        hidden[0]=true;a.set(key(Input.Key.KEY_F));check(!a.keyUnique(),"incremental hidden option preserves preceding group");registry.refresh();check(a.keyClashMembers().isEmpty()&&b.keyUnique(),"full refresh clears hidden option");hidden[0]=false;enabled[0]=false;registry.refresh();check(a.keyClashMembers().isEmpty(),"disabled owner is excluded");enabled[0]=true;a.set(key(Input.Key.KEY_L));check(!a.keyUnique(),"eligible incremental update rejoins group");
        Object minecraft=new Object();List<Set<Input.KeyClash>> published=new ArrayList<>();registry.registerExternal(new Input.KeyClash("native.action",Input.KeySource.MINECRAFT,minecraft),()->key(Input.Key.KEY_L),()->"Native Action",()->true,published::add);registry.refresh();eq(a.keyClashMembers().size(),3,"external native key joins through explicit framework membership");check(published.get(published.size()-1)==a.keyClashMembers(),"external adapter receives same live set");eq(registry.labels().get("native.action"),"Native Action","native labels supplied at refresh boundary");
        registry.labels().put("a","Renamed");a.set(a.raw());eq(registry.labels().get("a"),"Alpha","same raw setter still reaches post-set membership refresh");
    }
    private static void labelsAndCallbacks(){
        Options options=new Options();var a=option(options,"a");var b=option(options,"b");var self=new Input.KeyClash("a",Input.KeySource.LUNAR,a);var other=new Input.KeyClash("b",Input.KeySource.LUNAR,b);LinkedHashSet<Input.KeyClash> members=new LinkedHashSet<>(List.of(other,self));
        eq(Input.KeyClashes.formatLabels(members,"a",Map.of("b","Beta")),"Beta, ","source trailing separator when excluded self is last");eq(Input.KeyClashes.formatLabels(new LinkedHashSet<>(List.of(self,other)),"a",Map.of()),"b","label fallback preserves source order");
        boolean[] screen={false};Input.KeyClashes registry=new Input.KeyClashes(()->true,()->screen[0],()->{});registry.register(a,()->true,()->"Alpha");registry.register(b,()->true,()->"Beta");registry.refresh();registry.labels().put("b","Beta2");a.keyClashes(members);eq(a.keyClashLabels(),"Beta2, ","tooltip labels use current map with self exclusion");
        a.keyClashes(new LinkedHashSet<>(List.of(self,other)));List<String> trace=new ArrayList<>();a.listenLater(v->trace.add("a"));b.listenLater(v->trace.add("b"));screen[0]=true;a.keyClashes(new LinkedHashSet<>(List.of(other,self)));eq(trace,List.of("a","b","b","a","a"),"old members then new members then owner notifications");check(a.duplicateKeyTag()&&b.duplicateKeyTag(),"supported screen refresh publishes duplicate tags");
        a.listenLater(v->{throw new IllegalStateException("clash callback");});Set<Input.KeyClash> next=new LinkedHashSet<>(List.of(self));fails(()->a.keyClashes(next),"clash callback failure escapes");check(a.keyClashMembers()==next,"membership assignment survives callback failure");check(a.keyUnique(),"failed callback does not roll back uniqueness");
    }
    private static void failureCuts(){
        Options options=new Options();var a=option(options,"a");var b=option(options,"b");Input.KeyClashes registry=new Input.KeyClashes();registry.register(a,()->true,()->"Alpha");registry.register(b,()->true,()->"Beta");registry.refresh();Set<Input.KeyClash> prior=a.keyClashMembers();a.listenLater(v->{throw new IllegalStateException("raw callback");});fails(()->a.set(key(Input.Key.KEY_F)),"raw callback fails before registry refresh");eq(a.raw().key(),Input.Key.KEY_F,"raw mutation retained after callback failure");check(a.keyClashMembers()==prior&&!a.keyUnique(),"failed setter leaves prior clash publication");
        Options fresh=new Options();var value=option(fresh,"fresh");Input.KeyClashes failed=new Input.KeyClashes(()->true,()->false,()->{throw new IllegalStateException("backend refresh");});failed.register(value,()->true,()->"Fresh");fails(failed::refresh,"full-refresh callback failure escapes");eq(value.keyClashMembers().size(),1,"membership survives final integration callback failure");
    }
    private static void capturedLabels(){
        Options options=new Options();var option=option(options,"self");var other=new Input.KeyClash("other",Input.KeySource.MINECRAFT,new Object());var self=new Input.KeyClash("self",Input.KeySource.LUNAR,option);int[] emptyReads={0},iterations={0};
        Set<Input.KeyClash> captured=new LinkedHashSet<>(List.of(other,self)){
            @Override public boolean isEmpty(){emptyReads[0]++;option.keyClashes(Set.of());return super.isEmpty();}
            @Override public Iterator<Input.KeyClash> iterator(){iterations[0]++;return super.iterator();}
        };
        option.keyClashes(captured);Set<Input.KeyClash> observed=option.keyClashes();check(!observed.isEmpty(),"tooltip captured-set empty observation before formatting");check(option.keyClashes().isEmpty(),"empty observation can reenter and replace option membership");eq(option.keyClashLabels(observed),"other, ","explicit labels retain supplied captured set after reentry");eq(emptyReads[0],2,"outer tooltip and formatter each read the captured isEmpty");eq(iterations[0],1,"formatter iterates captured membership once");eq(option.keyClashLabels(),"","zero-arg convenience observes current membership");
        Input.KeyClashes registry=new Input.KeyClashes();registry.register(option,()->true,()->"Self");registry.labels().put("other","Localized Other");eq(option.keyClashLabels(observed),"Localized Other, ","captured overload observes registry labels without reacquiring membership");
        Set<Input.KeyClash> broken=new LinkedHashSet<>(){@Override public boolean isEmpty(){throw new IllegalStateException("captured empty");}};fails(()->option.keyClashLabels(broken),"explicit captured empty failure propagates");check(option.keyClashMembers().isEmpty(),"captured formatting never restores or publishes option membership");
    }
    public static void main(String[] args)throws Exception{inputs();metadata();membership();eligibilityAndExternal();labelsAndCallbacks();failureCuts();capturedLabels();System.out.println("InventoryFrameworkApiTest: "+checks+" checks PASS; original enum metadata, shared clash membership/labels and failure cuts; no native execution");}
}
