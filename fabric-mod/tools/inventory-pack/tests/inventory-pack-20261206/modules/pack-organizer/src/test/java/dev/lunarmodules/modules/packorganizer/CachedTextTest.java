package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public final class CachedTextTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return;throw new AssertionError(message,error);}throw new AssertionError(message);}
    public static void main(String[] args){
        CachedText literal=CachedText.constant("");eq(literal.parameterCount(),0,"empty literal allowed");eq(literal.render((Object[])null),"","literal ignores null argument array");fails(RuntimeException.class,()->CachedText.parse(""),"empty parsed builder fails");
        CachedText slots=CachedText.parse("a$7 b%2$s c$0");eq(slots.parameterCount(),2,"trailing slot has no synthetic suffix");eq(slots.render("X","Y","Z","unused"),"aX bY cZ","slot IDs ignored in encounter order");eq(slots.render("X"),"aX b c","missing arguments omit values");eq(slots.renderMapped(x->"["+x+"]",1,2,3),"a[1] b[2] c[3]","mapped replacement");
        eq(CachedText.parse("prefix$ suffix%").render(),"prefix suffix","bare dollar and percent removed");eq(CachedText.parse("x${unknown}y").render(),"xnully","captured empty variable enum produces null text");eq(CachedText.parse("$0").render("value"),"value","single trailing placeholder still renders value");
        fails(NullPointerException.class,()->slots.render((Object)null),"null positional argument fails");
        AtomicInteger dynamic=new AtomicInteger(),statik=new AtomicInteger();
        CachedText variable=CachedText.parse("A${live}B$4C${fixed}D",name->name.equals("live")?new CachedText.Variable(true,dynamic::incrementAndGet):new CachedText.Variable(false,statik::incrementAndGet));
        eq(statik.get(),1,"static variable evaluated at parse");eq(dynamic.get(),0,"dynamic variable deferred");eq(variable.render("!"),"A1B!C1D","dynamic segment and positional separator");eq(variable.render("?"),"A2B?C1D","live value reevaluated");eq(statik.get(),1,"static remains captured");
        CachedText.Builder builder=new CachedText.Builder();eq(builder.supplied(null).text("fixed").build().render(),"fixed","null supplier ignored");
        AtomicInteger translations=new AtomicInteger();OwnerLifecycle.Runtime runtime=new OwnerLifecycle.Runtime(){public String translate(String path,String key,Object... arguments){translations.incrementAndGet();return path.endsWith(".info")?"value=$0!":key;}};
        PackOrganizer pack=new PackOrganizer(runtime,new KeyClashes(()->false,()->{}));eq(pack.owner().info("before",1),"before","uninitialized details bypass cache");pack.initialize();int before=translations.get();
        eq(pack.owner().info("key",1),"value=1!","owner info parser used when first called with args");eq(pack.owner().info("key",2),"value=2!","cache retains template and uses current arguments");eq(translations.get()-before,1,"same-key cache translates once");
        pack.owner().clearInfoCache();eq(pack.owner().info("key"),"value=$0!","first no-argument call caches raw literal");eq(pack.owner().info("key",3),"value=$0!","first-call template selection persists across argument arity");
        OwnerLifecycle.Runtime failedRuntime=new OwnerLifecycle.Runtime(){public OwnerLifecycle.InfoCache newInfoCache(){return new OwnerLifecycle.InfoCache(){public CachedText get(String key,Supplier<CachedText> load) throws ExecutionException{throw new ExecutionException(new Exception("checked"));}public void clear(){}};}};
        PackOrganizer failed=new PackOrganizer(failedRuntime,new KeyClashes(()->false,()->{}));failed.initialize();
        try{failed.owner().info("bad");throw new AssertionError("checked cache failure must escape");}catch(RuntimeException error){eq(error.getCause().getClass(),ExecutionException.class,"owner wraps checked cache failure");}
        System.out.println("CachedTextTest: "+checks+" checks");
    }
}
