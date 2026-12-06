package dev.lunarmodules.modules.itemcustomizer;

import java.util.*;

/** C_02071 registry construction and C_03052..55 matching. Native item identity is an input. */
public final class ItemRegistry {
    public record ItemType(String id,Object identity,boolean potion,boolean legacyPotionClass) {
        public ItemType {Objects.requireNonNull(id);Objects.requireNonNull(identity);}
    }
    public record Stack(ItemType item,int damage,String displayName,String potionId,boolean empty) {
        public Stack {Objects.requireNonNull(item);Objects.requireNonNull(displayName);}
        public Stack damage(int value){return new Stack(item,value,displayName,potionId,empty);}
    }
    public interface NativeRegistry {
        List<ItemType> items();
        Stack defaultStack(String itemId);
        List<String> potionIds();
        Stack withPotion(Stack stack,String potionId);
    }
    public record Versions(boolean OICOHIHIOROHRIRIIHCHOCOHHCCHOH,boolean RHIIHRCRCOIOROOIHHROHOORHIOOIH) {}
    public enum Kind { BASIC, DAMAGE, MODERN_POTION, LEGACY_POTION }
    public static final class Entry {
        public final String id,registryName;
        public final Stack prototype;
        public final Kind kind;
        private String cachedLabel;
        Entry(String id,String registryName,Stack prototype,Kind kind){this.id=id;this.registryName=registryName;this.prototype=prototype;this.kind=kind;}
        public boolean matches(Stack stack) {
            return switch(kind) {
                case BASIC -> stack!=null&&stack.item.identity==prototype.item.identity;
                case DAMAGE -> stack!=null&&stack.item.identity==prototype.item.identity&&stack.damage==prototype.damage;
                case MODERN_POTION -> prototype.item.potion&&stack.item.potion&&prototype.item.identity==stack.item.identity&&Objects.equals(prototype.potionId,stack.potionId);
                case LEGACY_POTION -> stack.item.potion&&basePotion(prototype.damage).equals(basePotion(stack.damage))&&samePotionFlags(prototype.damage,stack.damage);
            };
        }
        public String label(String strongSuffix,String longSuffix) {
            if(kind==Kind.LEGACY_POTION||kind==Kind.MODERN_POTION) {
                boolean strong=kind==Kind.LEGACY_POTION?(prototype.damage&32)==32:prototype.potionId.contains("strong_");
                boolean longer=kind==Kind.LEGACY_POTION?(prototype.damage&64)==64:prototype.potionId.contains("long_");
                return prototype.displayName+(strong?" "+strongSuffix:longer?" "+longSuffix:"");
            }
            if(cachedLabel==null) {
                String prefix=prototype.displayName.length()>2&&prototype.displayName.charAt(0)==167?prototype.displayName.substring(0,2):"";
                cachedLabel=prefix+capitalizeFully(id.split(":")[1].replace('_',' '));
            }
            return cachedLabel;
        }
    }
    public final List<Entry> ordered;
    public final List<String> ids;
    public final Map<String,Entry> byId;
    public ItemRegistry(NativeRegistry nativeRegistry,Versions versions) {
        Objects.requireNonNull(nativeRegistry);Objects.requireNonNull(versions);
        var list=new ArrayList<Entry>();Map<String,List<Legacy>> legacy=legacy(versions.RHIIHRCRCOIOROOIHHROHOORHIOOIH);
        for(ItemType item:nativeRegistry.items()) {
            String id=item.id;
            if(!id.endsWith("potion")&&!id.equals("minecraft:water")) {
                List<Legacy> variants=legacy.getOrDefault(id,List.of());
                if(versions.OICOHIHIOROHRIRIIHCHOCOHHCCHOH||variants.isEmpty())list.add(new Entry(id,id,nativeRegistry.defaultStack(id),Kind.BASIC));
                else for(Legacy variant:variants)list.add(new Entry(variant.modern,id,nativeRegistry.defaultStack(id).damage(variant.damage),Kind.DAMAGE));
            }
        }
        if(versions.RHIIHRCRCOIOROOIHHROHOORHIOOIH) {
            for(int damage:RegistryTables.DAMAGE) {
                list.add(legacyPotion(nativeRegistry,damage));
                if(damage!=0&&damage!=16&&damage!=32&&damage!=64)list.add(legacyPotion(nativeRegistry,damage&-8193|16384));
            }
        } else for(String potion:nativeRegistry.potionIds())for(String type:List.of("minecraft:potion","minecraft:splash_potion","minecraft:lingering_potion")) {
            String suffix=type.equals("minecraft:splash_potion")?"_splash":type.equals("minecraft:lingering_potion")?"_lingering":"";
            list.add(new Entry(potion+suffix,type,nativeRegistry.withPotion(nativeRegistry.defaultStack(type),potion),Kind.MODERN_POTION));
        }
        ordered=List.copyOf(list);var lookup=new LinkedHashMap<String,Entry>();var names=new ArrayList<String>();
        for(Entry e:list){lookup.put(e.id,e);names.add(e.id);}byId=Collections.unmodifiableMap(lookup);ids=List.copyOf(names);
    }
    private static Entry legacyPotion(NativeRegistry registry,int damage) {
        Stack stack=registry.defaultStack("minecraft:potion").damage(damage);
        String id=stack.item.legacyPotionClass?RegistryTables.POTIONS[damage&127]:null;
        id=id+((damage&16384)==16384?"_splash ":""); // Original trailing space is significant.
        return new Entry(id,"minecraft:potion",stack,Kind.LEGACY_POTION);
    }
    record Legacy(String modern,int damage) {}
    static Map<String,List<Legacy>> legacy(boolean oldBedPredicate) {
        // C_03060 uses HashMap before grouping; reproduce its iteration rather than sorting variants.
        var table=new HashMap<String,String>();
        for(String row:RegistryTables.LEGACY) {
            String[] pair=row.split("=");
            if(pair[0].startsWith("minecraft:bed.")) {
                if(oldBedPredicate){if(pair[0].equals("minecraft:bed.0")&&pair[1].equals("minecraft:bed"))table.put(pair[0],pair[1]);}
                else if(!pair[1].equals("minecraft:bed"))table.put(pair[0],pair[1]);
            } else table.put(pair[0],pair[1]);
        }
        var grouped=new HashMap<String,List<Legacy>>();
        table.forEach((key,value)->{int dot=key.lastIndexOf('.');grouped.computeIfAbsent(key.substring(0,dot),ignored->new ArrayList<>()).add(new Legacy(value,Integer.parseInt(key.substring(dot+1))));});
        return grouped;
    }
    public static String potionName(int damage){return RegistryTables.POTIONS[damage&127];}
    static String basePotion(int damage){return RegistryTables.POTIONS[damage&15];}
    static int normalize(int damage){return switch(damage){case 8261,8268,16453,16460 -> damage&-65;default -> damage;};}
    public static boolean samePotionFlags(int a,int b){a=normalize(a);b=normalize(b);return (a&16384)==(b&16384)&&(a&64)==(b&64)&&(a&32)==(b&32);}
    static String capitalizeFully(String value) {
        String lower=value.toLowerCase();StringBuilder out=new StringBuilder(lower.length());boolean start=true;
        for(char ch:lower.toCharArray()){out.append(start?Character.toTitleCase(ch):ch);start=Character.isWhitespace(ch);}return out.toString();
    }
}
