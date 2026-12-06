package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_02726/C_02739/C_02731/C_02733/C_02738 graph construction and pruning.
 * Version ordinals and available module names are observations from the adapter;
 * grouping, Boolean predicates, category promotion and node publication are local. */
public final class SettingsGraph {
    public record Context(int versionOrdinal,int maximumVersionOrdinal,Predicate<String> hasModule) { }
    /** C_02731/C_02734. Depth is state on the selected baker, not a graph node. */
    public static final class Baker {
        private final String ownerId;
        private final boolean development;
        private final Consumer<String> diagnostics;
        private int depth;
        public Baker(String ownerId,boolean development,boolean productionBuild,Consumer<String> diagnostics){
            this.ownerId=ownerId;this.development=development;this.diagnostics=Objects.requireNonNull(diagnostics);
            if(development&&!ownerId.equals("test")&&productionBuild)throw new IllegalAccessError("DevOptionBaker can only be used in a development environment!");
        }
        private void pruneChildren(Draft parent,Set<Draft> removed){
            Iterator<Draft> children=parent.children.iterator();
            while(children.hasNext()){
                Draft child=children.next();
                if(child.disabled||excludedByParents(child,removed)){children.remove();removed.add(child);}
                if(development){
                    if(depth>30)throw new StackOverflowError("Found option with hierarchy deeper than 30 for id: "+ownerId);
                    if(depth>20)diagnostics.accept("Depth detection: "+child.setting.id());
                    depth++;
                }
                pruneChildren(child,removed);
                // Deliberately not a finally: the captured depth survives failure.
                if(development)depth--;
            }
        }
    }
    public static final class Group {
        private final List<Setting<?>> settings;
        private final List<Setting<?>> parents=new ArrayList<>();
        private BooleanSupplier hidden;
        private boolean disabled,retainEmpty;
        private Group(Setting<?>... settings){this.settings=new LinkedList<>(List.of(settings));}
        public List<Setting<?>> settings(){return settings;}
        public Group parents(Setting<?>... values){parents.addAll(Arrays.asList(values));return this;}
        public Group hiddenWhen(BooleanSupplier value){BooleanSupplier previous=hidden;hidden=previous==null?value:()->previous.getAsBoolean()||value.getAsBoolean();return this;}
        public Group disableIf(BooleanSupplier value){if(value.getAsBoolean())disabled=true;return this;}
        public Group disabled(boolean value){disabled|=value;return this;}
        public Group retainEmpty(boolean value){retainEmpty=value;return this;}
        public Group onlyVersions(Context context,int... versions){for(int version:versions)if(context.versionOrdinal()==version)return this;disabled=true;return this;}
        public Group exceptVersions(Context context,int... versions){for(int version:versions)if(context.versionOrdinal()==version){disabled=true;break;}return this;}
        public Group minimumVersion(Context context,int first){if(context.versionOrdinal()<first||context.versionOrdinal()>context.maximumVersionOrdinal())disabled=true;return this;}
        public Group requireModules(Context context,String... names){for(String name:names)if(!context.hasModule().test(name)){disabled=true;break;}return this;}
        public Group excludeModules(Context context,String... names){for(String name:names)if(context.hasModule().test(name)){disabled=true;break;}return this;}
    }
    private static final class Draft {
        private final Setting<?> setting;
        private final List<Draft> parents=new ArrayList<>(),children=new ArrayList<>();
        private BooleanSupplier hidden;
        private boolean disabled,retainEmpty;
        private Draft(Setting<?> setting){this.setting=setting;}
        @Override public boolean equals(Object other){return other instanceof Draft draft&&draft.setting.equals(setting);}
        @Override public int hashCode(){return setting.hashCode();}
    }
    private final List<Group> groups=new LinkedList<>();
    public Group add(Setting<?>... settings){Group group=new Group(settings);groups.add(group);return group;}
    public Group prepend(Setting<?>... settings){Group group=new Group(settings);groups.add(0,group);return group;}
    public List<Group> groups(){return groups;}
    public void remove(Setting<?> setting){for(Group group:groups){group.settings.remove(setting);group.parents.remove(setting);}}
    private LinkedHashMap<Setting<?>,Draft> drafts(){
        LinkedHashMap<Setting<?>,Draft> nodes=new LinkedHashMap<>();
        for(Group group:groups){
            List<Draft> parentNodes=new ArrayList<>(),children=new ArrayList<>();
            for(Setting<?> setting:group.settings)children.add(nodes.computeIfAbsent(setting,Draft::new));
            for(Setting<?> parent:group.parents){
                Draft found=nodes.get(parent);
                if(found==null){found=new Draft(parent);found.children.addAll(children);nodes.put(parent,found);}
                else found.children.addAll(children);
                parentNodes.add(found);
            }
            for(Setting<?> setting:group.settings){
                Draft found=nodes.get(setting);
                if(found==null){found=new Draft(setting);found.parents.addAll(parentNodes);found.hidden=group.hidden;found.disabled=group.disabled;found.retainEmpty=group.retainEmpty;nodes.put(setting,found);}
                else {
                    found.parents.addAll(parentNodes);
                    BooleanSupplier current=group.hidden,previous=found.hidden;
                    if(current!=null)found.hidden=previous==null?current:()->current.getAsBoolean()||previous.getAsBoolean();
                    found.disabled|=group.disabled;found.retainEmpty=group.retainEmpty;
                }
            }
        }
        Iterator<Draft> iterator=nodes.values().iterator();
        while(iterator.hasNext())promoteCategory(iterator.next(),iterator);
        return nodes;
    }
    private static void promoteCategory(Draft node,Iterator<Draft> iterator){
        if(!(node.setting instanceof CategorySetting)||Objects.equals(node.setting.id(),""))return;
        if(!node.retainEmpty&&node.children.isEmpty()){iterator.remove();return;}
        BooleanSupplier shared=node.hidden;boolean allSame=true;
        for(int index=0;index<node.children.size();index++){
            Draft child=node.children.get(index);
            if(index==0&&shared==null)shared=child.hidden;
            else if(shared!=null&&!shared.equals(child.hidden)){allSame=false;break;}
        }
        if(allSame)node.hidden=shared;
        if(!node.parents.isEmpty()){
            BooleanSupplier parentsHidden=null;
            Iterator<Draft> parents=node.parents.iterator();
            while(parents.hasNext()){
                Draft parent=parents.next();Setting<?> setting=parent.setting;
                BooleanSupplier previous=parentsHidden;
                if(setting instanceof BooleanSetting bool)parentsHidden=previous==null?()->!bool.get()||bool.hidden():()->(!bool.get()||bool.hidden())&&previous.getAsBoolean();
                else parentsHidden=previous==null?setting::hidden:()->setting.hidden()&&previous.getAsBoolean();
                parent.children.remove(node);parents.remove();
            }
            BooleanSupplier original=node.hidden,fromParents=parentsHidden;
            if(original==null)node.hidden=fromParents;
            else if(fromParents!=null)node.hidden=()->fromParents.getAsBoolean()||original.getAsBoolean();
        }
    }
    private static boolean excludedByParents(Draft node,Set<Draft> removed){
        if(node.parents.isEmpty())return false;
        for(Draft parent:node.parents)if(!parent.disabled&&!removed.contains(parent))return false;
        return true;
    }
    public Set<Setting<?>> build(String ownerId,boolean removeDisabled,Consumer<Setting<?>> retired){
        return build(new Baker(ownerId,false,true,System.out::println),removeDisabled,retired);
    }
    public Set<Setting<?>> build(Baker baker,boolean removeDisabled,Consumer<Setting<?>> retired){
        LinkedHashMap<Setting<?>,Draft> nodes=drafts();
        if(removeDisabled){
            Set<Draft> removed=new HashSet<>();Iterator<Draft> iterator=nodes.values().iterator();
            while(iterator.hasNext()){
                Draft node=iterator.next();if(node.disabled||excludedByParents(node,removed)){iterator.remove();removed.add(node);}
                baker.pruneChildren(node,removed);
            }
            if(retired!=null)for(Draft removedNode:removed)retired.accept(removedNode.setting);
        }
        LinkedHashMap<Setting<?>,Setting.Node> built=new LinkedHashMap<>();
        for(var entry:nodes.entrySet()){
            List<Setting<?>> children=new LinkedList<>();for(Draft child:entry.getValue().children)children.add(child.setting);
            built.put(entry.getKey(),new Setting.Node(baker.ownerId,children,entry.getValue().hidden));
        }
        for(var entry:built.entrySet())entry.getKey().node(entry.getValue());
        Set<Setting<?>> roots=new LinkedHashSet<>();for(Setting<?> setting:built.keySet())if(nodes.get(setting).parents.isEmpty())roots.add(setting);
        return roots;
    }
}
