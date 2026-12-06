package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

public final class SettingsGraphTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    private static final Setting.Codec<Integer> INT=new Setting.Codec<>(){
        public Setting.Result<Integer> decode(Object value){return value instanceof Integer number?Setting.Result.success(number):Setting.Result.error("Integer required");}
        public Setting.Result<Object> encode(Integer value){return Setting.Result.success(value);}
    };
    public static void main(String[] args){
        Setting<Integer> count=new Setting<>("count",INT,"range",1);List<String> errors=new ArrayList<>();BooleanSetting child=new BooleanSetting("child",true);
        count.valueChildren(()->List.of(child));count.set(3);child.set(false);Map<String,Object> profile=new LinkedHashMap<>();count.save(profile);eq(profile,Map.of("count",Map.of("value",3,"child",false)),"nested value and child profile");
        count.set(5);child.set(true);count.load(profile,false,errors::add);eq(count.get(),3,"nested generic decode");eq(child.get(),false,"nested Boolean decode");
        count.load(Map.of("count",Map.of("child",true)),false,errors::add);eq(count.get(),3,"missing nested value retains previous");eq(child.get(),true,"nested child loaded");
        child.set(false);count.load(Map.of(),false,errors::add);eq(count.get(),1,"missing outer resets only outer");check(!child.get(),"missing outer does not reset nested children");
        count.load(Map.of("count","bad"),false,errors::add);eq(errors,List.of("count: Integer required"),"codec errors reported without value change");eq(count.get(),1,"error retains value");
        count.set(9);count.reset();child.reset();Map<String,Object> stale=new LinkedHashMap<>(Map.of("count",Map.of("stale",true)));count.save(stale);eq(stale,Map.of("count",Map.of("stale",true)),"empty nested save retains existing key as source");
        Setting<Integer> plain=new Setting<>("plain",INT,"range",1);Map<String,Object> defaults=new LinkedHashMap<>(Map.of("plain",2));plain.save(defaults);check(defaults.isEmpty(),"default scalar save removes stale key");
        List<String> valueEvents=new ArrayList<>();plain.listen(value->valueEvents.add("a:"+value));plain.clone().set(4);check(valueEvents.isEmpty(),"clone owns empty listeners");plain.copyFrom(new Setting<>("other",INT,"range",8));eq(plain.get(),8,"typed copy");
        fails(IllegalArgumentException.class,()->plain.copyFrom(child),"copy rejects differing raw classes");
        AtomicInteger layout=new AtomicInteger();BooleanSetting hidden=new BooleanSetting("hidden",true,new BooleanSetting.Effects(){public void hiddenLayoutChanged(){layout.incrementAndGet();}});AtomicBoolean condition=new AtomicBoolean(false);
        hidden.node(new Setting.Node("owner",List.of(),condition::get));check(!hidden.hidden(false),"nonnotifying read updates previous-hidden state");eq(layout.get(),0,"no layout event requested");condition.set(true);check(hidden.hidden(),"hidden predicate true");eq(layout.get(),1,"hidden transition requests layout once");hidden.hidden();eq(layout.get(),1,"stable hidden no layout event");
        hidden.override(Setting.OverrideKind.SERVER,false);condition.set(false);check(hidden.hidden(),"override itself hides option");eq(layout.get(),2,"predicate transition tracked despite override");
        hidden.translations(key->key.equals("hiddenDescription")?"Description":key);hidden.name(()->"Named");hidden.icon(new Setting.Icon(7,Setting.IconKind.STROKE));hidden.badge("advanced");hidden.action(null,"Reset",()->{});Map<String,Object> metadata=hidden.provide();
        eq(metadata.get("value"),true,"metadata raw value independent of override");eq(metadata.get("name"),"Named","supplied name");eq(metadata.get("description"),"Description","translated description");eq(metadata.get("icon"),7,"metadata icon ordinal");eq(metadata.get("actionButton"),Map.of("text","Reset"),"action metadata");
        fails(IllegalArgumentException.class,()->hidden.icon(new Setting.Icon(1,Setting.IconKind.SOLID)),"noncategory icons require stroke");

        BooleanSetting a=new BooleanSetting("a",true),b=new BooleanSetting("b",false);AtomicInteger changed=new AtomicInteger();DependencyReads reads=new DependencyReads(changed::incrementAndGet);
        reads.evaluate(a::get);eq(reads.dependencies(),Set.of(a),"identity read capture");a.set(false);eq(changed.get(),1,"captured setting subscribed");reads.evaluate(b::get);eq(reads.dependencies(),Set.of(b),"evaluation replaces dependencies");a.set(true);eq(changed.get(),1,"obsolete subscription removed");b.set(true);eq(changed.get(),2,"new subscription active");
        BooleanSetting sourceOr=new BooleanSetting("or",false);sourceOr.sourceOr(a::get);reads.evaluate(sourceOr::get);eq(reads.dependencies(),Set.of(a,sourceOr),"source-OR short circuit still observes Boolean and source");
        AtomicBoolean eventThread=new AtomicBoolean(false);DependencyReads.eventThread(new DependencyReads.EventThread(){public boolean isEventThread(){return eventThread.get();}public <T>T call(Supplier<T> action){return action.get();}});reads.evaluate(a::get);check(reads.dependencies().isEmpty(),"non-event reads not subscribed");eventThread.set(true);reads.evaluate(b::get);eq(reads.dependencies(),Set.of(b),"event thread adapter capture");

        SettingsGraph.Context context=new SettingsGraph.Context(1,4,name->name.equals("present"));SettingsGraph graph=new SettingsGraph();BooleanSetting parent=new BooleanSetting("parent",true),first=new BooleanSetting("first",true),second=new BooleanSetting("second",true),removed=new BooleanSetting("removed",true);
        graph.add(parent);graph.add(first,second).parents(parent);graph.add(removed).onlyVersions(context,0).onlyVersions(context,1);List<Setting<?>> retired=new ArrayList<>();
        Set<Setting<?>> roots=graph.build("owner",true,retired::add);eq(new ArrayList<>(roots),List.of(parent),"child roots excluded and gated root pruned");eq(parent.children(),List.of(first,second),"source child order");eq(retired,List.of(removed),"version disable sticky across subsequent allowed condition");eq(first.node().id(),"owner","built node owner id");
        SettingsGraph categoryGraph=new SettingsGraph();CategorySetting category=new CategorySetting("category"),empty=new CategorySetting("empty");BooleanSetting gate=new BooleanSetting("gate",false),leaf=new BooleanSetting("leaf",true);categoryGraph.add(gate);categoryGraph.add(category).parents(gate);categoryGraph.add(leaf).parents(category);categoryGraph.add(empty);
        Set<Setting<?>> categories=categoryGraph.build("owner",true,null);eq(new ArrayList<>(categories),List.of(gate,category),"category promoted to independent root and empty category removed");check(gate.children().isEmpty(),"promoted category removed from parent children");check(category.hidden(),"promoted category observes disabled parent");gate.set(true);check(!category.hidden(),"category visibility follows source Boolean parent");eq(category.children(),List.of(leaf),"category retains children");
        BooleanSetting disguised=new BooleanSetting("disguised",true);disguised.type("category");SettingsGraph identity=new SettingsGraph();identity.add(disguised);eq(identity.build("owner",true,null),Set.of(disguised),"metadata type alone is not category identity");
        SettingsRegistry registry=new SettingsRegistry(id->false,false);List<String> contributors=new ArrayList<>();registry.rebuild("owner",g->{contributors.add("owner");g.add(a);},List.of((SettingsRegistry.Contributor)g->{contributors.add("trait");g.add(b);}),true);eq(contributors,List.of("owner","trait"),"owner before trait contributors");eq(new ArrayList<>(registry.roots()),List.of(a,b),"contributor append order");
        System.out.println("SettingsGraphTest: "+checks+" checks");
    }
}
