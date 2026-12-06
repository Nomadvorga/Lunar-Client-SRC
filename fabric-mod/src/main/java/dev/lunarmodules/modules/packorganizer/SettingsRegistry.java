package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_04295 ordered graph/flatten traversal, two-pass load and retained options. */
public final class SettingsRegistry implements ProfileLifecycle.Component {
    @FunctionalInterface public interface Contributor {void contribute(SettingsGraph graph);}
    private final LinkedHashSet<Setting<?>> roots=new LinkedHashSet<>();
    private final Set<String> retiredIds;private Set<Setting<?>> retired;
    private Map<String,Object> retained;private final Predicate<String> retainUnknown;private final boolean forceLoad;
    private final List<String> errors=new ArrayList<>();
    public SettingsRegistry(Predicate<String> retainUnknown,boolean forceLoad){this(retainUnknown,forceLoad,false);}
    public SettingsRegistry(Predicate<String> retainUnknown,boolean forceLoad,boolean generationMode){
        this.retainUnknown=retainUnknown;this.forceLoad=forceLoad;
        retiredIds=generationMode?null:new HashSet<>();retired=generationMode?null:new HashSet<>();
    }
    public Set<Setting<?>> roots(){return roots;}
    public Set<Setting<?>> all(){Set<Setting<?>> result=new LinkedHashSet<>();for(Setting<?> root:roots){result.add(root);visitChildren(root,child->{result.add(child);return false;});}return result;}
    public Set<Setting<?>> includingRetired(){Set<Setting<?>> result=all();if(retired!=null)result.addAll(retired);return result;}
    public void visit(Predicate<Setting<?>> visitor){for(Setting<?> root:roots){if(visitor.test(root))return;visitChildren(root,visitor);}}
    /** Child early-return is local to its sibling call; it does not propagate to ancestors. */
    private void visitChildren(Setting<?> root,Predicate<Setting<?>> visitor){for(Setting<?> child:root.children()){if(visitor.test(child))return;visitChildren(child,visitor);}}
    public void rebuild(Supplier<? extends Collection<? extends Setting<?>>> builder){roots.clear();roots.addAll(builder.get());}
    public void rebuild(String ownerId,Consumer<SettingsGraph> owner,Collection<?> traits,boolean removeDisabled){
        rebuild(ownerId,owner,traits,removeDisabled,true,System.out::println);
    }
    public void rebuild(String ownerId,Consumer<SettingsGraph> owner,Collection<?> traits,boolean removeDisabled,boolean productionBuild,Consumer<String> diagnostics){
        roots.clear();SettingsGraph graph=new SettingsGraph();owner.accept(graph);
        for(Object trait:traits)if(trait instanceof Contributor contributor)contributor.contribute(graph);
        roots.addAll(graph.build(new SettingsGraph.Baker(ownerId,!productionBuild,productionBuild,diagnostics),removeDisabled,this::retire));
    }
    public void retire(Setting<?> setting){retiredIds.add(setting.id());if(retired!=null)retired.add(setting);}
    public List<String> errors(){return List.copyOf(errors);}
    public int priority(){return 200;}
    public void load(Map<String,?> profile){
        errors.clear();Object input=profile.get("options");Map<String,?> options;
        if(input==null)options=Map.of();else if(input instanceof Map<?,?> map){@SuppressWarnings("unchecked") Map<String,?> cast=(Map<String,?>)map;options=cast;}else throw new IllegalStateException("options: Object required");
        Set<Setting<?>> before=all();Set<String> loaded=new HashSet<>();
        for(Setting<?> setting:all())loadOne(setting,options,loaded);
        for(Setting<?> setting:all())if(!before.contains(setting))loadOne(setting,options,loaded);
        Map<String,Object> remaining=new LinkedHashMap<>();
        for(String id:options.keySet())if(!loaded.contains(id)&&(retiredIds.contains(id)||retainUnknown.test(id)))remaining.put(id,options.get(id));
        if(!remaining.isEmpty())retained=remaining;
        if(retired!=null){retired.clear();retired=null;}
    }
    private void loadOne(Setting<?> setting,Map<String,?> options,Set<String> loaded){try{setting.load(options,forceLoad,errors::add);loaded.add(setting.id());}catch(Exception error){errors.add(setting.id()+": "+error);}}
    public void save(Map<String,Object> profile){
        Map<String,Object> options=new LinkedHashMap<>();Set<String> written=retained==null?null:new HashSet<>();
        for(Setting<?> setting:all()){setting.save(options);if(written!=null)written.add(setting.id());}
        if(retained!=null)for(var entry:retained.entrySet())if(written==null||!written.contains(entry.getKey()))options.put(entry.getKey(),entry.getValue());
        if(!options.isEmpty())profile.put("options",options);
    }
}
