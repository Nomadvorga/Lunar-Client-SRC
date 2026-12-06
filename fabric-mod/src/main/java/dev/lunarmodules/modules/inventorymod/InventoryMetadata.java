package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;
import static dev.lunarmodules.modules.inventorymod.InventoryOverrides.Reason.*;

/** C_02822/C_02818 ingress restricted to attached Inventory roots and their
 * actual child/setting graph. JSON trees use the existing symbolic Map domain. */
public final class InventoryMetadata {
    public static final int VERSION=26;
    private final Supplier<List<InventoryLifecycle.Node>> roots;
    private final Map<String,String> featureNames;private final Map<String,List<String>> optionNames=new HashMap<>();
    InventoryMetadata(Supplier<List<InventoryLifecycle.Node>> roots){
        this.roots=roots;featureNames=Map.of();
        // Exact Inventory projection of the pinned V0toV1 table, in its array
        // construction order. No arbitrary foreign registry/resource is loaded.
        optionNames.put("background",List.of("background_bl"));
        optionNames.put("backgroundColor",List.of("background_clr_nr","background_color_clr_nr"));
        optionNames.put("color",List.of("color_clr_nr"));optionNames.put("gridColor",List.of("gridColor_clr_nr"));
        optionNames.put("scale",List.of("scale_nr"));optionNames.put("chromaSpeed",List.of("chroma_speed_nr"));
        optionNames.put("chromaType",List.of("chroma_type"));optionNames.put("chroma",List.of("chroma_bl"));
        optionNames.put("value",List.of("value_nr"));
    }
    /** Actual Inventory IDs have no root/child aliases in the pinned table. */
    public String feature(String id,Predicate<String> present){String old=featureNames.getOrDefault(id,id);return present.test(old)?old:id;}
    public String setting(Options.Setting setting,Predicate<String> present){for(String old:optionNames.getOrDefault(setting.id(),List.of()))if(present.test(old))return old;return setting.id();}
    public void apply(Map<String,?> input,Predicate<String> predicate){
        migrate(input);
        for(InventoryLifecycle.Node root:roots.get()){
            String id=root.id(),old=feature(id,key->true);Map<String,?> entry;
            if(input.containsKey(old))entry=object(input.get(old));else if(input.containsKey(id))entry=object(input.get(id));else continue;
            if(entry==null)continue;
            if(entry.containsKey("enabled")){boolean enabled=Boolean.parseBoolean(primitive(entry,"enabled"));if(predicate==null)root.override(CLIENT_REMOTE,enabled);else{root.criteria(predicate,enabled);root.refreshEnabled();}}
            Map<String,?> properties=entry.containsKey("properties")?object(entry.get("properties")):null;if(properties==null)continue;
            children(root,root,properties,predicate);
            if(root.optionsPublished())for(Options.Setting setting:root.settings().all()){
                InventoryOverrides.Reason reason=reason(setting);String key=setting.id();if(reason!=CLIENT_REMOTE){key=properties.containsKey(key)?key:setting(setting,properties::containsKey);if(!properties.containsKey(key))continue;}
                // CLIENT_REMOTE deliberately bypasses aliases and still reads missing JSON.
                applyOption(setting,primitive(properties,key),predicate);
            }
        }
    }
    private void children(InventoryLifecycle.Node parent,InventoryLifecycle.Node root,Map<String,?> properties,Predicate<String> predicate){for(InventoryLifecycle.Node child:parent.children()){
        String key=child.id();if(child.overrideReason()!=CLIENT_REMOTE){key=properties.containsKey(key)?key:feature(key,properties::containsKey);if(!properties.containsKey(key)){children(child,root,properties,predicate);continue;}}
        boolean value=Boolean.parseBoolean(primitive(properties,key));
        // C02818 passes the override attachment itself as T. C04281's erased
        // bridge casts T to C04277 before entering its concrete override method.
        if(predicate==null)throw new ClassCastException("C_04281 attachment cannot be cast to C_04277");
        child.criteria(predicate,value);root.refreshEnabled();children(child,root,properties,predicate);
    }}
    private static InventoryOverrides.Reason reason(Options.Setting setting){return setting instanceof Options.Value<?> v?v.overrideReason():setting instanceof Options.ColorValue c?c.overrideReason():null;}
    @SuppressWarnings({"rawtypes","unchecked"}) private static void applyOption(Options.Setting setting,String text,Predicate<String> predicate){
        if(setting instanceof Options.Value value){Optional parsed=value.parseMetadata(text);if(parsed.isEmpty())return;if(predicate==null)value.override(CLIENT_REMOTE,parsed.get());else value.criteria(predicate,parsed.get());}
        else if(setting instanceof Options.ColorValue color){Integer parsed=(int)Double.parseDouble(text);if(predicate==null)color.override(CLIENT_REMOTE,parsed);else color.criteria(predicate,parsed);}
    }
    private void migrate(Map<String,?> input){Object supplied=input.get("version");int version=input.containsKey("version")?(supplied instanceof Number number?number.intValue():Integer.parseInt(primitive(input,"version"))):0;if(version<0)throw new IndexOutOfBoundsException("migration index: "+version);
        // C02784 and C02783 are the only metadata-dispatch branches. The
        // remaining migration stages select foreign object types, hence no-op.
        if(version<=0)for(InventoryLifecycle.Node root:roots.get()){
            String old=feature(root.id(),key->true);rename(input,old,root.id());if(nonnull(input,root.id())){Map<String,?> entry=object(input.get(root.id()));for(Options.Setting value:migrationSettings(root)){String alias=setting(value,entry::containsKey);rename(entry,alias,value.id());if(value instanceof Options.ColorValue&&nonnull(entry,value.id())){Map<String,?> nested=object(entry.get(value.id()));for(String id:List.of("value","chroma","chromaSpeed","chromaType")){String key=id;for(String candidate:optionNames.getOrDefault(id,List.of()))if(nested.containsKey(candidate)){key=candidate;break;}rename(nested,key,id);}}}}
        }
        if(version<=23)for(InventoryLifecycle.Node root:roots.get()){String key=feature(root.id(),candidate->true);if(nonnull(input,key)){Map<String,?> entry=object(input.get(key));for(Options.Setting value:migrationSettings(root))if(value instanceof Options.ColorValue||value instanceof Options.Value<?> v&&v.defaults() instanceof Number)numeric(entry,setting(value,entry::containsKey));}}
    }
    private static List<Options.Setting> migrationSettings(InventoryLifecycle.Node root){if(!root.optionsPublished())return List.of();List<Options.Setting> all=new ArrayList<>(root.settings().all());for(Options.Setting value:root.settings().removed())if(!all.contains(value))all.add(value);return all;}
    @SuppressWarnings("unchecked") private static void numeric(Map<String,?> tree,String id){Object value=tree.get(id);if(value instanceof String text)try{double number=Double.parseDouble(text);Map<String,Object> map=(Map<String,Object>)tree;map.remove(id);map.put(id,number);}catch(NumberFormatException ignored){}}
    private static boolean nonnull(Map<String,?> tree,String key){return tree.containsKey(key)&&tree.get(key)!=null;}
    @SuppressWarnings("unchecked") private static void rename(Map<String,?> tree,String old,String id){if(!old.equals(id)&&nonnull(tree,old)){Map<String,Object> map=(Map<String,Object>)tree;Object value=map.get(old);map.put(id,value);map.remove(old);}}
    @SuppressWarnings("unchecked") static Map<String,?> object(Object value){if(value instanceof Map<?,?> map)return (Map<String,?>)map;throw new ClassCastException("JSON object required");}
    private static String primitive(Map<String,?> object,String key){if(object.containsKey(key)&&object.get(key)==null)throw new UnsupportedOperationException("JsonNull primitive");return primitive(object.get(key));}
    static String primitive(Object value){Objects.requireNonNull(value,"missing JSON primitive");if(value instanceof String||value instanceof Number||value instanceof Boolean)return value.toString();if(value instanceof List<?> list&&list.size()==1)return primitive(list.get(0));throw new UnsupportedOperationException("JSON primitive required");}
}
