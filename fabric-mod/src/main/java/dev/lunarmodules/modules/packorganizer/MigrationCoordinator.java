package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_02788/C_02787: shared lazy steps, a live current-version context, ascending
 * migration and eager reverse candidate expansion before first-match selection. */
public final class MigrationCoordinator {
    public interface Step {
        default void migrate(Context context,Object owner,Map<String,Object> profile){ }
        default String forward(String id){return id;}
        default String[] owners(String id,Object owner){return new String[]{id};}
        default String[] settings(String id,Setting<?> setting){return new String[]{id};}
    }
    public final class Context {
        private int version;
        private Context(){ }
        public int version(){return version;}
        public String owner(String id,Object owner,Predicate<String> accepted){return resolveOwner(id,owner,version,accepted);}
        public String setting(String id,Setting<?> setting,Predicate<String> accepted){return resolveSetting(id,setting,version,accepted);}
    }
    private final List<Supplier<Step>> factories;
    private final Map<Integer,Step> cached=new HashMap<>();
    private final Context context=new Context();
    public MigrationCoordinator(List<Supplier<Step>> factories){this.factories=new ArrayList<>(factories);}
    public int version(){return factories.size();}
    public Context context(){return context;}
    public Step step(int index){
        if(index>=version())return null;
        if(cached.containsKey(index))return cached.get(index);
        Supplier<Step> supplier=factories.get(index);Step step=supplier==null?null:supplier.get();cached.put(index,step);return step;
    }
    public boolean migrate(Object owner,Map<String,Object> profile){return migrate(owner,profile,ignored->{});}
    boolean migrate(Object owner,Map<String,Object> profile,IntConsumer visited){
        int from=profile.containsKey("version")?ProfileValues.intValue(profile.get("version")):0;
        if(from==version())return false;
        for(int index=from;index<version();index++){
            Step step=step(index);visited.accept(index);
            if(step!=null){context.version=index+1;step.migrate(context,owner,profile);}
        }return true;
    }
    public String forward(String id,int from){
        for(int index=from;index<version();index++){Step step=step(index);if(step!=null)id=step.forward(id);}return id;
    }
    public String resolveOwner(String id,Object owner,int from,Predicate<String> accepted){return resolve(id,from,accepted,(step,value)->step.owners(value,owner));}
    public String resolveSetting(String id,Setting<?> setting,int from,Predicate<String> accepted){return resolve(id,from,accepted,(step,value)->step.settings(value,setting));}
    private String resolve(String id,int from,Predicate<String> accepted,BiFunction<Step,String,String[]> mapper){
        for(String candidate:expand(id,version(),from,mapper))if(accepted.test(candidate))return candidate;return id;
    }
    private List<String> expand(String id,int until,int from,BiFunction<Step,String,String[]> mapper){
        if(until<=from)return Collections.singletonList(id);
        Step step=step(--until);if(step==null)return expand(id,until,from,mapper);
        String[] candidates=mapper.apply(step,id);List<String> expanded=new ArrayList<>();
        if(candidates!=null)for(String candidate:candidates)expanded.addAll(expand(candidate,until,from,mapper));return expanded;
    }
}
