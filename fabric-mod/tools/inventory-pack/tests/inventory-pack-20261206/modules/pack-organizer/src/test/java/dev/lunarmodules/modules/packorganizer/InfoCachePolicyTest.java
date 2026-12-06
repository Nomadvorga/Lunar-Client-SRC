package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

/** Cache orchestration only; does not assert Guava/HashMap equivalence. */
public final class InfoCachePolicyTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static final class Cache implements OwnerLifecycle.InfoCache {
        final Map<String,CachedText> values=new HashMap<>();final List<String> calls=new ArrayList<>();Runnable beforeLoad=()->{};ExecutionException checked;RuntimeException unchecked;
        public CachedText get(String key,Supplier<CachedText> load) throws ExecutionException{calls.add("get:"+key);if(checked!=null)throw checked;if(unchecked!=null)throw unchecked;CachedText text=values.get(key);if(text==null){beforeLoad.run();values.put(key,text=load.get());}return text;}
        public void clear(){calls.add("clear");values.clear();}
    }
    public static void main(String[] args){
        Cache cache=new Cache();List<String> translations=new ArrayList<>();OwnerLifecycle.Runtime runtime=new OwnerLifecycle.Runtime(){
            public OwnerLifecycle.InfoCache newInfoCache(){return cache;}public String translate(String path,String key,Object... arguments){translations.add(path+"/"+key);return path+":$0!";}
        };PackOrganizer pack=new PackOrganizer(runtime,new KeyClashes(()->false,()->{}));OwnerLifecycle owner=pack.owner();
        eq(owner.info("missing",1),"missing","missing details returns key");eq(cache.calls,List.of(),"missing details bypasses cache");pack.initialize();
        OwnerLifecycle.Details old=owner.traits().get(OwnerTraits.DETAILS),replacement=new OwnerLifecycle.Details("replacement",runtime,Set.of());
        cache.beforeLoad=()->owner.traits().put(OwnerTraits.DETAILS,replacement);eq(owner.info("captured",1),old.languagePath().replace(".details", ".info")+":1!","loader captures details before cache call");
        eq(owner.info("captured",2),old.languagePath().replace(".details", ".info")+":2!","cache is keyed only by info key");cache.beforeLoad=()->{};owner.clearInfoCache();
        eq(owner.info("captured",3),"replacement.info:3!","explicit invalidation permits new details");
        eq(owner.info("literal",(Object[])null),"replacement.info:$0!","null arguments choose constant template");eq(owner.info("literal",4),"replacement.info:$0!","cached constant ignores later arguments");
        owner.traits().remove(OwnerTraits.DETAILS);eq(owner.info("captured",5),"captured","missing details bypasses even cached template");owner.traits().put(OwnerTraits.DETAILS,replacement);
        cache.checked=new ExecutionException(new Exception("checked"));try{owner.info("checked");throw new AssertionError("Expected wrapper");}catch(RuntimeException error){eq(error.getCause(),cache.checked,"only checked cache exception gets RuntimeException wrapper");}cache.checked=null;
        cache.unchecked=new IllegalArgumentException("unchecked");try{owner.info("unchecked");throw new AssertionError("Expected original exception");}catch(IllegalArgumentException error){eq(error,cache.unchecked,"unchecked cache exception identity retained");}
        System.out.println("InfoCachePolicyTest: "+checks+" checks");
    }
}
