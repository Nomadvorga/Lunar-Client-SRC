package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;

/** Inventory-owned C_02726/39/31/33/35/36 setting-graph slice and boolean header
 * mutations. Category coalescing, criteria, other controls and the complete
 * C_02105 screen layout/painting are not claimed by this implementation. */
public final class InventorySettings {
    private InventorySettings(){}
    /** C_02729 contributions are discovered from trait values after owner rows. */
    public interface Contributor {void configure(Builder builder);}
    /** C_02746.m_12698 selection and C_02734's non-finally depth counter. */
    public static final class Baker {
        private final String ownerId;private final boolean production;private int depth;private final List<String> diagnostics=new ArrayList<>();
        public Baker(String ownerId,boolean production){this(ownerId,production,production);}
        public Baker(String ownerId,boolean production,boolean productionEnvironment){this.ownerId=ownerId;this.production=production;if(!production&&!ownerId.equals("test")&&productionEnvironment)throw new IllegalAccessError("DevOptionBaker can only be used in a development environment!");}
        public boolean production(){return production;}public int depth(){return depth;}public List<String> diagnostics(){return List.copyOf(diagnostics);}
        public Graph bake(Builder builder,boolean metadataExport){return new Graph(ownerId,builder.rows,this,metadataExport);}
        private void prune(Node node,Set<Node> removed){Iterator<Node> iterator=node.children.iterator();while(iterator.hasNext()){Node child=iterator.next();if(child.removed||Graph.allParentsRemoved(child,removed)){iterator.remove();removed.add(child);}if(!production){if(depth>30)throw new StackOverflowError("Found option with hierarchy deeper than 30 for id: "+ownerId);if(depth>20){String message="Depth detection: "+child.setting.id();diagnostics.add(message);System.out.println(message);}depth++;}prune(child,removed);if(!production)depth--;}}
    }
    public static final class Row {
        private final List<Options.Setting> settings;private final List<Options.Setting> parents=new ArrayList<>();private BooleanSupplier hidden;private boolean removed;
        private Row(Options.Setting... values){settings=new LinkedList<>(List.of(values));}
        private Row(List<Options.Setting> values){settings=values;}
        public List<Options.Setting> settings(){return settings;}public List<Options.Setting> parents(){return parents;}
        public Row under(Options.Setting... values){parents.addAll(Arrays.asList(values));return this;}
        public Row hideWhen(BooleanSupplier value){if(hidden==null)hidden=value;else{BooleanSupplier before=hidden;hidden=()->before.getAsBoolean()||value.getAsBoolean();}return this;}
        public Row removeWhen(BooleanSupplier value){if(value.getAsBoolean())removed=true;return this;}
        public Row remove(boolean value){removed|=value;return this;}
        /** The source loop compares its index with the shrinking original list.
         * It consequently moves only part of the suffix; do not use subList. */
        private Row split(int index){ArrayList<Options.Setting> moved=new ArrayList<>(settings.size()-index);for(int at=index;at<settings.size();at++)moved.add(settings.remove(index));Row next=new Row(moved);next.parents.addAll(parents);next.hidden=hidden;next.removed=removed;return next;}
    }
    public static final class Builder {
        private final LinkedList<Row> rows=new LinkedList<>();
        public List<Row> rows(){return rows;}
        public Row add(Options.Setting... values){Row row=new Row(values);rows.add(row);return row;}
        public Row prepend(Options.Setting... values){Row row=new Row(values);rows.add(0,row);return row;}
        public Row nested(Options.Setting parent,Consumer<Builder> configure){Row result=add(parent);Builder child=new Builder();configure.accept(child);for(Row row:child.rows){if(row.parents.isEmpty())row.under(parent);rows.add(row);}return result;}
        public Row before(Options.Setting target,Options.Setting... values){return adjacent(target,false,values);}
        public Row after(Options.Setting target,Options.Setting... values){return adjacent(target,true,values);}
        private Row adjacent(Options.Setting target,boolean after,Options.Setting... values){for(int r=0;r<rows.size();r++){Row row=rows.get(r);for(int at=0;at<row.settings.size();at++){if(row.settings.get(at).equals(target)){int split=at+(after?1:0);Row inserted=new Row(values);if(split==0)rows.add(r,inserted);else if(split==row.settings.size())rows.add(r+1,inserted);else{Row tail=row.split(split);rows.add(r+1,tail);rows.add(r+1,inserted);}return inserted;}}}return null;}
        public void remove(Options.Setting value){for(Row row:rows){row.settings.remove(value);row.parents.remove(value);}}
        public Graph bake(String ownerId){return new Baker(ownerId,true).bake(this,false);}
        public Graph bake(String ownerId,boolean production,boolean metadataExport){return new Baker(ownerId,production,production).bake(this,metadataExport);}
    }
    private static final class Node {
        final Options.Setting setting;final List<Node> parents=new ArrayList<>(),children=new ArrayList<>();BooleanSupplier hidden;boolean removed;
        Node(Options.Setting setting){this.setting=setting;}
    }
    public static final class Graph {
        private final LinkedHashMap<Options.Setting,Node> nodes=new LinkedHashMap<>();private final Set<Options.Setting> removed=new HashSet<>();private final LinkedHashSet<Options.Setting> roots=new LinkedHashSet<>();private boolean dirty,metadataExport;private final List<Row> rows;private Baker baker;
        private Graph(String ownerId,List<Row> rows,Baker baker,boolean metadataExport){this.rows=new ArrayList<>(rows);build(ownerId,baker,metadataExport);}
        void environment(String ownerId,boolean development,boolean metadataExport,List<Object> attachments){Builder builder=new Builder();for(Row row:rows){Row copy=new Row(new LinkedList<>(row.settings));copy.parents.addAll(row.parents);copy.hidden=row.hidden;copy.removed=row.removed;builder.rows.add(copy);}for(Object value:attachments)if(value instanceof Contributor contributor)contributor.configure(builder);nodes.clear();removed.clear();roots.clear();build(ownerId,new Baker(ownerId,!development,!development),metadataExport,builder.rows);}
        private void build(String ownerId,Baker baker,boolean metadataExport){build(ownerId,baker,metadataExport,rows);}
        private void build(String ownerId,Baker baker,boolean metadataExport,List<Row> rows){this.baker=baker;this.metadataExport=metadataExport;
            for(Row row:rows){
                List<Node> entries=new ArrayList<>();for(Options.Setting value:row.settings)entries.add(nodes.computeIfAbsent(value,Node::new));
                List<Node> parents=new ArrayList<>();for(Options.Setting value:row.parents){Node parent=nodes.get(value);if(parent==null){parent=new Node(value);parent.children.addAll(entries);nodes.put(value,parent);}else parent.children.addAll(entries);parents.add(parent);}
                for(Options.Setting value:row.settings){Node entry=nodes.get(value);entry.parents.addAll(parents);if(row.hidden!=null){BooleanSupplier added=row.hidden,prior=entry.hidden;entry.hidden=prior==null?added:()->added.getAsBoolean()||prior.getAsBoolean();}entry.removed|=row.removed;}
            }
            Set<Node> excluded=new HashSet<>();if(!metadataExport){Iterator<Node> iterator=nodes.values().iterator();while(iterator.hasNext()){Node node=iterator.next();if(node.removed||allParentsRemoved(node,excluded)){iterator.remove();excluded.add(node);}baker.prune(node,excluded);}}
            for(Node node:excluded)removed.add(node.setting);
            // Construct every hierarchy before publishing any of them, as the
            // baker map is created before C_02738.m_12730's assignment loop.
            Map<Options.Setting,Options.Hierarchy> baked=new LinkedHashMap<>();for(Node node:nodes.values()){List<Options.Setting> children=new LinkedList<>();for(Node child:node.children)children.add(child.setting);baked.put(node.setting,new Options.Hierarchy(ownerId,children,node.hidden,()->dirty=true));}
            baked.forEach(Options.Setting::hierarchy);for(Node node:nodes.values())if(node.parents.isEmpty())roots.add(node.setting);
        }
        private static boolean allParentsRemoved(Node node,Set<Node> removed){if(node.parents.isEmpty())return false;for(Node parent:node.parents)if(!parent.removed&&!removed.contains(parent))return false;return true;}
        public boolean metadataExport(){return metadataExport;}public Baker baker(){return baker;}
        public List<Options.Setting> roots(){return List.copyOf(roots);}public Set<Options.Setting> removed(){return Set.copyOf(removed);}
        public List<InventoryMod.UiOption> uiOptions(){List<InventoryMod.UiOption> result=new ArrayList<>();for(Node node:nodes.values())result.add(new InventoryMod.UiOption(node.setting.id(),node.parents.isEmpty()?null:node.parents.get(0).setting.id(),node.setting.hidden()));return List.copyOf(result);}
        public List<Options.Setting> all(){LinkedHashSet<Options.Setting> result=new LinkedHashSet<>();for(Options.Setting root:roots){result.add(root);descendants(root,result);}return List.copyOf(result);}
        private static void descendants(Options.Setting value,Set<Options.Setting> result){for(Options.Setting child:value.children()){result.add(child);descendants(child,result);}}
        public boolean dirty(){return dirty;}public boolean takeDirty(){boolean result=dirty;dirty=false;return result;}
    }
    /** Header actions only: caller supplies coordinates relative to the control's
     * x origin after hit testing. The 32F split is C_02114.m_09662, not a guessed
     * toggle/arrow threshold from the drawing code. Animation/painting is open. */
    public static final class BooleanHeader {
        private final Options.Value<Boolean> option;private final boolean nested;private final Consumer<Options.Value<Boolean>> callback;
        public BooleanHeader(Options.Value<Boolean> option){this(option,null);}
        public BooleanHeader(Options.Value<Boolean> option,Consumer<Options.Value<Boolean>> callback){this.option=option;this.callback=callback;nested=!option.children().isEmpty();}
        public void click(float relativeX){if(nested){if(relativeX<32F){boolean next=!option.get();option.set(next);option.expanded(next);}else option.expanded(!option.expanded());}else{option.set(!option.get());if(callback!=null)callback.accept(option);}}
        public boolean nested(){return nested;}public void expanded(boolean value){option.expanded(value);}
    }
    static Graph owner(InventoryMod owner){Builder b=new Builder();b.add(owner.dontResetCursor);b.add(owner.resetCursorTimeout).under(owner.dontResetCursor);return b.bake(InventoryMod.ID);}
    static Graph locking(InventoryMod.Locking value){Builder b=new Builder();b.add(value.key,value.skyblockOnly,value.color);return b.bake(InventoryMod.Locking.ID);}
    static Graph binding(InventoryMod.Binding value){Builder b=new Builder();b.add(value.key,value.icons,value.iconColor,value.lockBound,value.skyblockOnly);return b.bake(InventoryMod.Binding.ID);}
    static Graph search(InventorySearch value){Builder b=new Builder();b.add(value.theme,value.scale,value.position,value.onlyOnSkyblock);b.nested(value.highlight,n->n.add(value.highlightColor));b.nested(value.openWithKey,n->n.add(value.key));return b.bake(InventorySearch.ID);}
    static Graph hud(InventoryHud value){Builder b=new Builder();b.add(value.showEmpty);b.nested(value.background,n->{n.add(value.mcBackground);n.nested(value.grid,g->g.add(value.gridColor)).hideWhen(value.mcBackground::get);n.nested(value.backgroundColor,c->c.add(value.color));});b.add(value.scale);return b.bake(InventoryHud.ID);}
}
