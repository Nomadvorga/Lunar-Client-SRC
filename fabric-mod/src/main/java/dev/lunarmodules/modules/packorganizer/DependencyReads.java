package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Supplier;

/** C_02684: identity dependencies and main-event-thread subscription refresh.
 * The original global capture slot (including its exception/nesting behavior)
 * is retained; the adapter only supplies event-thread dispatch/observation. */
public final class DependencyReads {
    public interface EventThread {
        boolean isEventThread();
        <T> T call(Supplier<T> operation);
    }
    private static Set<Setting<?>> capturing;
    private static EventThread thread=new EventThread(){
        private final Thread owner=Thread.currentThread();
        public boolean isEventThread(){return Thread.currentThread()==owner;}
        public <T> T call(Supplier<T> operation){return operation.get();}
    };
    private final Set<Setting<?>> dependencies=Collections.newSetFromMap(new IdentityHashMap<>());
    private final Runnable changed;
    public DependencyReads(Runnable changed){this.changed=changed;}
    public static void eventThread(EventThread value){thread=Objects.requireNonNull(value);}
    static void read(Setting<?> setting){if(capturing!=null&&thread.isEventThread())capturing.add(setting);}
    public Set<Setting<?>> dependencies(){return Collections.unmodifiableSet(dependencies);}
    public <T> T evaluate(Supplier<T> expression){
        return thread.call(()->{
            Set<Setting<?>> found=Collections.newSetFromMap(new IdentityHashMap<>());capturing=found;
            T value=expression.get();capturing=null;
            Iterator<Setting<?>> old=dependencies.iterator();
            while(old.hasNext()){Setting<?> setting=old.next();if(!found.contains(setting)){setting.removeRunnable(changed);old.remove();}}
            for(Setting<?> setting:found)if(dependencies.add(setting))setting.addRunnable(changed);
            return value;
        });
    }
}
