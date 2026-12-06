package dev.lunarmodules.modules.packorganizer;

import java.io.IOException;
import java.util.*;
import java.util.function.*;

public final class ProfileLifecycleTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){try{action.run();throw new AssertionError(message+": did not fail");}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    private static class Component implements ProfileLifecycle.Component {
        final String id;final int priority;final List<String> trace;Consumer<Map<String,?>> action=input->{};boolean ioLoad,ioSave;
        Component(String id,int priority,List<String> trace){this.id=id;this.priority=priority;this.trace=trace;}
        public int priority(){return priority;}
        public void load(Map<String,?> input)throws IOException{trace.add("load:"+id);action.accept(input);if(ioLoad)throw new IOException(id);}
        public void save(Map<String,Object> output)throws IOException{trace.add("save:"+id);output.put(id,true);if(ioSave)throw new IOException(id);}
    }
    public static void main(String[] args){order();growth();sameSize();failures();owner();check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/pack-organizer"),"module cwd");System.out.println("ProfileLifecycleTest: "+checks+" checks PASS; priority traversal and size-driven dynamic profile loading, synthetic components only");}
    private static void order(){
        List<Object> values=new ArrayList<>();List<String> trace=new ArrayList<>();Component a=new Component("a",200,trace),b=new Component("b",100,trace),c=new Component("c",200,trace);values.addAll(List.of(a,"non-profile trait",b,c));
        ProfileLifecycle profiles=new ProfileLifecycle(()->values,values::size,error->trace.add("error:"+error.getMessage()));
        eq(profiles.components(null),List.of(b,a,c),"priority sort is stable over current trait iteration");eq(profiles.components(List.of(a)),List.of(b,c),"exclude only supplied component identities");
        Component equal=new Component("equal",100,trace){public boolean equals(Object other){return other==b||other==this;}public int hashCode(){return 1;}};
        values.add(equal);eq(profiles.components(List.of(b)),List.of(a,c),"exclusion uses candidate equals through List.contains, not an identity set");values.remove(values.size()-1);
        profiles.load(Map.of());eq(trace,List.of("load:b","load:a","load:c"),"load follows priority");trace.clear();Map<String,Object> output=new LinkedHashMap<>();profiles.save(output);eq(trace,List.of("save:b","save:a","save:c"),"save follows same sorted snapshot");eq(new ArrayList<>(output.keySet()),List.of("b","a","c"),"shared profile object passed to every saver");
    }
    private static void growth(){
        List<Object> values=new ArrayList<>();List<String> trace=new ArrayList<>();Component a=new Component("a",100,trace),b=new Component("b",50,trace),c=new Component("c",0,trace);a.action=input->values.add(b);b.action=input->values.add(c);values.add(a);
        ProfileLifecycle profiles=new ProfileLifecycle(()->values,values::size,error->{throw new AssertionError(error);});profiles.load(Map.of());eq(trace,List.of("load:a","load:b","load:c"),"recursive size changes load only newly registered components despite lower priorities");
        trace.clear();a.action=input->{};b.action=input->{};profiles.load(Map.of());eq(trace,List.of("load:c","load:b","load:a"),"subsequent fresh load sees all current priorities");
    }
    private static void sameSize(){
        List<Object> values=new ArrayList<>();List<String> trace=new ArrayList<>();Component first=new Component("first",100,trace),later=new Component("later",200,trace),replacement=new Component("replacement",0,trace);values.addAll(List.of(first,later));first.action=input->values.set(1,replacement);
        ProfileLifecycle profiles=new ProfileLifecycle(()->values,values::size,error->{throw new AssertionError(error);});profiles.load(Map.of());eq(trace,List.of("load:first","load:later"),"same-size replacement does not trigger another pass; removed old component remains in snapshot");
        values.clear();trace.clear();Component duplicate=new Component("duplicate",100,trace);values.add(duplicate);duplicate.action=input->values.add(duplicate);profiles.load(Map.of());eq(trace,List.of("load:duplicate"),"growing registry with same component identity does not reload it");eq(values.size(),2,"duplicate trait value preserved");
    }
    private static void failures(){
        List<Object> values=new ArrayList<>();List<String> trace=new ArrayList<>();Component first=new Component("first",100,trace),last=new Component("last",200,trace);values.addAll(List.of(first,last));first.ioLoad=first.ioSave=true;
        ProfileLifecycle profiles=new ProfileLifecycle(()->values,values::size,error->trace.add("error:"+error.getMessage()));profiles.load(Map.of());eq(trace,List.of("load:first","error:first","load:last"),"IOException caught per component and later loads continue");
        trace.clear();Map<String,Object> output=new LinkedHashMap<>();profiles.save(output);eq(trace,List.of("save:first","error:first","save:last"),"IOException from save preserves partially written shared profile");eq(output,Map.of("first",true,"last",true),"partial profile content remains");
        trace.clear();first.action=input->{throw new IllegalStateException("synthetic runtime failure");};fails(IllegalStateException.class,()->profiles.load(Map.of()),"runtime exception is not broadened into IOException catch");eq(trace,List.of("load:first"),"runtime failure stops before later components");
        first.action=input->{values.add(new Object());throw new AssertionError("synthetic error");};trace.clear();fails(AssertionError.class,()->profiles.load(Map.of()),"Error escapes traversal");eq(values.size(),3,"failing component's trait mutation is retained");
    }
    private static void owner(){
        PackOrganizer owner=PackOrganizer.registered();List<String> trace=new ArrayList<>();owner.enabledSetting.listen(value->trace.add("enabled:"+value));owner.showIncompatibleSetting.listen(value->trace.add("option:"+value));
        owner.load(Map.of("enabled",false,"options",Map.of("showIncompatible",false)));eq(trace,List.of("enabled:false","option:false"),"concrete owner routes enabled100 before options200");
        fails(IllegalStateException.class,()->owner.load(Map.of("version",26,"enabled",true,"options","wrong")),"current-version malformed options object escapes owner runtime catch as in source");check(owner.rawEnabled()&&!owner.rawShowIncompatible(),"earlier enabled publication retained when later options object fails");
    }
}
