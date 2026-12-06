package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;

/** C_02712/C_04890 setting observations; no native controls or clients. */
public final class OptionsTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){try{action.run();throw new AssertionError(message+": no failure");}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    public static void main(String[] args){subscriptions();reentry();overrides();loadFailures();ownerSettings();check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/inventory-mod"),"module cwd");System.out.println("OptionsTest: "+checks+" checks PASS; actual option/listener/persistence and owner-child setting interactions");}
    private static void subscriptions(){
        Options options=new Options();var value=options.bool("value",false);int[] deliveries={0};Consumer<Boolean> throwing=next->{deliveries[0]++;throw new IllegalArgumentException("initial");};
        value.listen(throwing);eq(deliveries[0],1,"initial delivery occurs immediately");eq(value.drainListenerFailures().size(),1,"immediate Exception retained locally");fails(IllegalArgumentException.class,()->value.set(true),"retained listener throws on later changes");eq(deliveries[0],2,"failed initial subscription remains registered");check(value.raw(),"raw value published before callback failure");
        var error=options.bool("error",false);fails(AssertionError.class,()->error.listen(next->{throw new AssertionError("initial Error");}),"initial Error escapes");eq(error.drainListenerFailures().size(),0,"Error not retained as Exception");fails(AssertionError.class,()->error.set(true),"Error subscription also remains published");
        var first=options.bool("first",false);var second=options.bool("second",false);int[] observed={0};Runnable observer=()->observed[0]++;first.addObserver(observer);second.addObserver(observer);first.removeObserver(observer);first.set(true);second.set(true);eq(observed[0],2,"shared weak observer map replaces wrapper used by another option removal");second.removeObserver(observer);second.set(false);eq(observed[0],3,"first removal already consumed the shared map entry");
    }
    private static void reentry(){
        Options options=new Options();var value=options.integer("value",0,-10,10);List<String> trace=new ArrayList<>();boolean[] entered={false};
        value.listenLater(next->{trace.add("first:"+next);if(!entered[0]){entered[0]=true;value.listenLater(late->trace.add("late:"+late));value.set(2);}});value.listenLater(next->trace.add("second:"+next));value.set(1);
        eq(trace,List.of("first:1","first:2","second:2","late:2","second:2"),"old pass is a snapshot; every raw callback reads the current reentrant value");
        trace.clear();value.set(3);eq(trace,List.of("first:3","second:3","late:3"),"added callback persists in later snapshots");
        Options aliases=new Options();String original=new String("same"),equal=new String("same");var identity=aliases.add("identity",original,input->(String)input,input->input,UnaryOperator.identity());int[] count={0};identity.listenLater(next->count[0]++);identity.set(equal);check(identity.raw()==original,"equal ordinary assignment keeps the old raw identity");eq(count[0],0,"equal ordinary assignment has no callbacks");identity.set(null);check(identity.get()==null,"generic source option permits null values");eq(count[0],1,"generic null reaches callbacks");
    }
    private static void overrides(){
        Options options=new Options();String raw=new String("raw"),override=new String("override"),equal=new String("override"),nested=new String("nested");var value=options.add("value",raw,input->(String)input,input->input,UnaryOperator.identity());List<String> trace=new ArrayList<>();boolean[] enter={false};
        value.override(override);value.listenLater(next->{trace.add("first:"+next);if(!enter[0]){enter[0]=true;value.override(nested);}});value.listenLater(next->trace.add("second:"+next));value.override(equal);
        eq(trace,List.of("first:override","first:nested","second:nested","second:override"),"equal-but-distinct override reference notifies; outer effective value stays captured across reentry");check(value.get()==nested,"nested override persists after outer pass");
        trace.clear();value.set("changed raw");eq(trace,List.of(),"raw changes under an override suppress generic notifications");eq(value.raw(),"changed raw","overridden raw state still changes");eq(options.save().get("value"),"changed raw","persistence saves changed raw instead of override");
        List<String> initial=new ArrayList<>();value.listen(initial::add);eq(initial,List.of("changed raw"),"immediate subscription receives raw state while overridden");value.override(null);eq(initial,List.of("changed raw","changed raw"),"override removal notifies effective raw state");trace.clear();value.override(null);eq(trace,List.of(),"repeated removal with identical effective reference is a no-op");
    }
    private static void loadFailures(){
        Options options=new Options();var value=options.integer("value",0,0,5);value.listenLater(next->{throw new IllegalArgumentException("callback");});fails(IllegalArgumentException.class,()->options.load(Map.of("value",2)),"decoded setting callback failure escapes load");eq(value.raw(),2,"failed callback preserves successfully decoded raw value");eq(options.errors(),List.of(),"listener failure is not a codec error");
        options.load(Map.of("value",9));eq(value.raw(),2,"invalid codec leaves old raw state");eq(options.errors().size(),1,"codec error retained separately");fails(IllegalArgumentException.class,()->options.load(Map.of()),"missing setting reset callback failure also escapes");eq(value.raw(),0,"failed missing reset retains default mutation");
    }
    private static void ownerSettings(){
        InventoryMod owner=new InventoryMod(6,()->0,()->0);owner.setEnabled(true);List<Boolean> seen=new ArrayList<>();owner.binding.lockBound.listenLater(seen::add);owner.locking.setEnabled(false);check(!owner.binding.lockBound.get(),"actual locking disable clears bound-lock setting");eq(seen,List.of(false),"actual dependent setting uses the local signal list");
        owner.binding.lockBound.listenLater(next->{if(next)throw new IllegalStateException("downstream");});fails(IllegalStateException.class,()->owner.binding.lockBound.set(true),"later listener failure propagates after owner callback");check(owner.locking.rawEnabled()&&owner.binding.lockBound.raw(),"owner-side locking change remains published before downstream failure");
    }
}
