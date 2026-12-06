package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** C_04620/21/22 checked failures escape C_04630 and C_04617 unchanged. */
public final class TraitValidationTest {
    private static int checks;
    private static final List<String> failures=new ArrayList<>();
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))failures.add(message+": "+actual+" != "+expected);}
    private static void checked(String type,String detail,Runnable action){
        Throwable caught=null;try{action.run();}catch(Throwable error){caught=error;}
        checks++;if(caught==null){failures.add(type+": no exception");return;}
        eq(caught instanceof Exception&&!(caught instanceof RuntimeException),true,"validation remains checked at runtime");
        eq(caught.getClass().getSimpleName(),type,"distinct validation type");
        eq(caught.getClass().getSuperclass().getSuperclass(),Exception.class,"shared checked validation base");
        eq(caught.getMessage(),detail,"source validation message");
        eq(caught.getCause(),null,"validation is not wrapped");
    }
    public static void main(String[] args){
        TraitMap.Registry registry=new TraitMap.Registry();TraitMap.Key<String> parent=registry.register("parent"),child=registry.register("child");
        registry.relation(child,TraitMap.Relation.REQUIRES,parent);TraitMap map=new TraitMap(registry);List<String> trace=new ArrayList<>();
        map.listen(child,(reason,previous,next)->trace.add(reason+":"+map.get(child)));
        String requirement="Trait Type 'child' requires trait type 'parent' to also be set.";
        checked("RequiredTraitException",requirement,()->map.put(child,"published"));
        eq(map.get(child),"published","failed required put retains publication");eq(trace,List.of("TRAIT_SET:published"),"put listener precedes dependency failure");
        checked("RequiredTraitException",requirement,()->map.computeIfAbsent(child,key->{throw new AssertionError("present factory");}));
        eq(trace,List.of("TRAIT_SET:published"),"present compute validates without notification");
        map.put(parent,"present");checked("RequiredTraitException",requirement,()->map.remove(parent));eq(map.has(parent),false,"required removal remains published");

        TraitMap.Registry conflicts=new TraitMap.Registry();TraitMap.Key<String> left=conflicts.register("left"),right=conflicts.register("right");
        conflicts.relation(left,TraitMap.Relation.CONFLICTS,right);TraitMap conflict=new TraitMap(conflicts);conflict.put(left,"L");
        checked("ConflictingTraitsException","Conflicting Trait Types found: left and right",()->conflict.put(right,"R"));eq(conflict.size(),2,"conflict retains both published traits");

        TraitMap suppressed=new TraitMap(registry);suppressed.listen(child,(r,p,n)->{throw new IllegalArgumentException("listener first");});
        Throwable caught=null;try{suppressed.put(child,"retained");}catch(Throwable error){caught=error;}
        eq(caught==null?null:caught.getClass(),IllegalArgumentException.class,"listener failure precedes validation");eq(suppressed.get(child),"retained","listener failure retains ordinary put");
        if(!failures.isEmpty())throw new AssertionError(String.join("\n",failures));
        System.out.println("TraitValidationTest: "+checks+" checks");
    }
}
