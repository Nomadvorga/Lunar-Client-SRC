package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Expectations derive from C_04617's publication points and C_04630 rules. */
public final class TraitMapTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    public static void main(String[] args){
        TraitMap.Registry registry=new TraitMap.Registry();TraitMap.Key<String> a=registry.register("a"),b=registry.register("b"),c=registry.register("c");
        eq(a.id(),0,"zero based allocation");eq(c.id(),2,"registration order");fails(IllegalArgumentException.class,()->registry.register("a"),"duplicate name rejected");
        TraitMap map=new TraitMap(registry);List<String> trace=new ArrayList<>();
        map.listen(a,(reason,before,next)->trace.add(reason+":"+before+":"+next+":"+map.get(a)));
        eq(map.put(a,"one"),null,"put returns previous");eq(trace,List.of("TRAIT_SET:null:one:one"),"ordinary put publishes first");trace.clear();
        eq(map.replacePresent(a,key->"two"),"two","compute present returns next");eq(trace,List.of("TRAIT_SET:one:two:one"),"compute notifies before publication");trace.clear();
        eq(map.computeIfAbsent(a,key->{throw new AssertionError("must not call");}),"two","present compute does not replace");eq(trace,List.of(),"present compute no notification");
        map.listen(b,(reason,before,next)->trace.add("b:"+map.get(b)+":"+next));map.computeIfAbsent(b,key->"new");eq(trace,List.of("b:null:new"),"absent compute callback sees absent storage");trace.clear();
        map.remove(a);eq(trace,List.of("TRAIT_REMOVED:two:null:null"),"remove publishes before listeners");trace.clear();
        map.set(a.id(),null);eq(map.has(a),false,"null entry is not a trait");eq(map.keys().contains(a.id()),true,"null entry still contributes membership");
        map.computeIfAbsent(a,key->{throw new AssertionError("null membership must not call factory");});eq(trace,List.of(),"stored null compute notifies nobody");
        eq(map.size(),2,"stored null contributes size");map.remove(a);eq(map.size(),1,"null removal still removes membership");

        TraitMap live=new TraitMap(registry);List<String> calls=new ArrayList<>();TraitMap.Listener first=(r,p,n)->calls.add("first");
        live.listen(a,first);live.listen(a,(r,p,n)->calls.add("middle"));live.listen(a,(r,p,n)->{calls.add("last");live.unlisten(a,first);});live.put(a,"x");
        eq(calls,List.of("last","last","middle"),"live reverse iteration retains source index-shift behavior");eq(live.listenerCount(a),2,"listener removal live");
        TraitMap failure=new TraitMap(registry);failure.listen(a,(r,p,n)->{throw new IllegalArgumentException("listener");});
        fails(IllegalArgumentException.class,()->failure.put(a,"published"),"put listener failure escapes");eq(failure.get(a),"published","put failure retains publication");
        fails(IllegalArgumentException.class,()->failure.replacePresent(a,key->"not stored"),"compute listener failure escapes");eq(failure.get(a),"published","compute failure retains old storage");
        TraitMap missing=new TraitMap(registry);missing.listen(c,(r,p,n)->{throw new IllegalArgumentException("compute");});
        fails(IllegalArgumentException.class,()->missing.computeIfAbsent(c,key->"not stored"),"absent compute listener failure escapes");eq(missing.size(),0,"failed absent compute never publishes");

        TraitMap.Registry requires=new TraitMap.Registry();TraitMap.Key<String> parent=requires.register("parent"),child=requires.register("child");requires.relation(child,TraitMap.Relation.REQUIRES,parent);
        TraitMap dependent=new TraitMap(requires);fails(TraitMap.RequiredTraitException.class,()->dependent.put(child,"c"),"requires checked after put");eq(dependent.get(child),"c","requires failure is nontransactional");dependent.put(parent,"p");
        fails(TraitMap.RequiredTraitException.class,()->dependent.remove(parent),"dependent removal validation");eq(dependent.has(parent),false,"required removal remains published");
        TraitMap.Registry conflicts=new TraitMap.Registry();TraitMap.Key<String> x=conflicts.register("x"),y=conflicts.register("y");conflicts.relation(x,TraitMap.Relation.CONFLICTS,y);
        TraitMap conflict=new TraitMap(conflicts);conflict.put(x,"x");fails(TraitMap.ConflictingTraitsException.class,()->conflict.put(y,"y"),"conflicts validated");eq(conflict.size(),2,"conflict failure retains both");
        TraitMap.Registry removing=new TraitMap.Registry();TraitMap.Key<String> owner=removing.register("owner"),target=removing.register("target");removing.relation(owner,TraitMap.Relation.REMOVE,target);
        TraitMap removal=new TraitMap(removing);List<String> removed=new ArrayList<>();removal.put(target,"target");
        removal.listen(owner,(r,p,n)->removed.add(r+":"+p+":"+n));removal.listen(target,(r,p,n)->{throw new AssertionError("source notifies owner id");});removal.put(owner,"owner");
        eq(removed,List.of("TRAIT_SET:null:owner","TRAIT_REMOVED_CONDITIONALLY:target:null"),"conditional removal notifies rule owner");eq(removal.has(target),false,"conditional target removed");
        System.out.println("TraitMapTest: "+checks+" checks");
    }
}
