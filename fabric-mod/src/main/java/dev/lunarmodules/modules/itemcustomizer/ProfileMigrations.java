package dev.lunarmodules.modules.itemcustomizer;

import java.util.*;

/** Only Item Customizer's recovered profile routes; not a second UHC module or Apollo remapper. */
public final class ProfileMigrations {
    private ProfileMigrations() {}
    public static final int SKULL_AND_SELECTION_INDEX=5, SUCCESSOR_INDEX=21, NUMERIC_INDEX=23;
    /** C_02860 profile root, already normalized by the coordinator's earlier ID migrations. */
    public static void profile(Map<String,Object> root,int storedVersion){
        if(storedVersion<=SKULL_AND_SELECTION_INDEX){var old=object(root,"UHC_OVERLAY");var options=old==null?null:object(old,"options");if(options!=null){var selected=new ArrayList<Object>();if(options.get("skullScale")!=null){options.put("playerHeadScale",(float)Json.number(options.remove("skullScale")));selected.add("minecraft:player_head");}String[][] entries={{"minecraft:gold_ingot","goldIngotScale"},{"minecraft:gold_nugget","goldNuggetScale"},{"minecraft:gold_ore","goldOreScale"},{"minecraft:golden_apple","goldAppleScale"}};for(String[] e:entries)if(options.get(e[1])!=null)selected.add(e[0]);if(!selected.isEmpty())options.put("selectedItems",selected);}}
        if(storedVersion<=SUCCESSOR_INDEX){
            var old=object(root,"UHC_OVERLAY");if(old!=null){root.remove("UHC_OVERLAY");var options=object(old,"options");if(options!=null){var target=ensure(root,"ITEM_CUSTOMIZER");var dropped=ensure(target,"CUSTOM_DROPPED_ITEMS");if(truth(old,"enabled")){target.put("enabled",true);dropped.put("enabled",true);}var dest=ensure(dropped,"options");if(options.get("selectedItems") instanceof List<?>)replace(dest,"selectedItems",options.get("selectedItems"));for(var entry:options.entrySet())if(entry.getKey().endsWith("Scale")&&primitive(entry.getValue()))replace(dest,entry.getKey(),entry.getValue());}}
            var overlay=object(root,"OVERLAY_MOD");var options=overlay==null?null:object(overlay,"options");if(options!=null&&(options.containsKey("heldItemScale")||options.containsKey("totemScale"))){boolean enabled=truth(overlay,"enabled");var target=ensure(root,"ITEM_CUSTOMIZER");var held=ensure(target,"CUSTOM_HELD_ITEMS");if(enabled){target.put("enabled",true);held.put("enabled",true);}var configs=ensure(held,"individualConfigs");for(String[] e:new String[][]{{"heldItemScale","global"},{"totemScale","minecraft:totem_of_undying"}})if(primitive(options.get(e[0]))){float scale=(float)Json.number(options.get(e[0]));var config=ensure(configs,e[1]);if(enabled)config.put("enabled",true);replace(config,"splitHands",true);for(String hand:List.of("leftHand","rightHand")){var h=ensure(config,hand);if(enabled)replace(h,hand,true);replace(h,"scale",String.valueOf(scale));}}}
        }
    }
    /** C_02783's exact ItemCustomizer-specific branch, called before normal option loading. */
    public static void module(Map<String,Object> root,int storedVersion){if(storedVersion<=NUMERIC_INDEX){var dropped=object(root,"CUSTOM_DROPPED_ITEMS");var options=dropped==null?null:object(dropped,"options");if(options!=null)for(var entry:new ArrayList<>(options.entrySet()))if(entry.getKey().endsWith("Scale")&&entry.getValue() instanceof String s)replace(options,entry.getKey(),Float.parseFloat(s));}}
    private static boolean primitive(Object v){return v instanceof String||v instanceof Number||v instanceof Boolean;}
    private static boolean truth(Map<String,Object> map,String key){Object v=map.get(key);return primitive(v)&&Json.bool(v);}
    private static Map<String,Object> object(Map<String,Object> map,String key){return map.get(key) instanceof Map<?,?>?Json.object(map.get(key)):null;}
    private static Map<String,Object> ensure(Map<String,Object> map,String key){var value=object(map,key);if(value==null){value=Json.map();map.put(key,value);}return value;}
    private static void replace(Map<String,Object> map,String key,Object value){map.remove(key);map.put(key,value);}
}
