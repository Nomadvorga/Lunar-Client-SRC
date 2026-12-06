package dev.lunarmodules.modules.inventorymod;

import java.lang.ref.SoftReference;
import java.util.*;
import java.util.function.LongSupplier;
import java.util.regex.Pattern;

/** Concrete item-feature state consumed by C_03885/3888. The styled lore and
 * custom-data records are raw item/component data, never precomputed policy. */
public final class SearchItemFeatures {
    public record Component(String text,Integer color,Boolean bold,List<Component> children,boolean textComponent){
        public Component(String text,Integer color,Boolean bold,List<Component> children){this(text,color,bold,children,true);}
        public String content(){StringBuilder out=new StringBuilder(text);for(Component child:children)out.append(child.content());return out.toString();}
    }
    public interface Data extends SearchDrag.Stack {
        List<Component> loreComponents(); // null denotes absent LORE data component
        CustomData customData(); // null denotes absent CUSTOM_DATA or null bridge$getData
    }
    public interface CustomData {String string(String key);}
    public enum Rarity {
        ADMIN("ADMIN",0xAA0000),ULTIMATE("ULTIMATE",0xAA0000),VERY_SPECIAL("VERY SPECIAL",0xFF5555),SPECIAL("SPECIAL",0xFF5555),DIVINE("DIVINE",0x55FFFF),MYTHIC("MYTHIC",0xFF55FF),LEGENDARY("LEGENDARY",0xFFAA00),EPIC("EPIC",0xAA00AA),RARE("RARE",0x5555FF),UNCOMMON("UNCOMMON",0x55FF55),COMMON("COMMON",0xFFFFFF),NONE(null,-1);
        final String tag,reverse;final int color;final Pattern starts,match;
        Rarity(String tag,int color){this.tag=tag;this.color=color;reverse=tag==null?null:new StringBuilder(tag).reverse().toString();String pattern="("+tag+"|"+reverse+")";starts=Pattern.compile("^(a )?(SHINY )?"+pattern);match=Pattern.compile(pattern);}
    }
    private record Entry(SoftReference<Rarity> value,long accessed){}
    private final Map<SearchDrag.Stack,Entry> rarities=new HashMap<>();private final LongSupplier nanos;
    public boolean rarityEnabled,protectionEnabled,iconsVisible=true;
    public final Options options=new Options();
    public final Options.Value<Float> rarityOpacity=options.decimal("skyBlockRarityOpacity",0.4F,0F,1F);
    public final Options.ColorValue protectionColor=options.color("slotLockingColorOption",-171);
    public final Set<String> protectedItems=new HashSet<>();
    public SearchItemFeatures(){this(System::nanoTime);}public SearchItemFeatures(LongSupplier nanos){this.nanos=Objects.requireNonNull(nanos);}
    public int rarityColor(SearchDrag.Stack item){
        long now=nanos.getAsLong();Entry entry=rarities.get(item);Rarity rarity=entry==null?null:entry.value.get();
        if(rarity==null||now-entry.accessed>=1_000_000_000L)rarity=rarity(item);
        rarities.put(item,new Entry(new SoftReference<>(rarity),now));
        if(rarity==Rarity.NONE)return -1;int alpha=Math.round(rarityOpacity.get()*255F);return (rarity.color&0xFFFFFF)|(alpha<<24);
    }
    public Rarity rarity(SearchDrag.Stack value){
        Data item=(Data)value;List<Component> lore=item.loreComponents();if(lore==null)return Rarity.NONE;
        for(int i=lore.size()-1;i>=0;i--){Component line=lore.get(i);String text=line.content().replaceFirst("^Rarity: ","");for(Rarity rarity:Rarity.values())if(rarity!=Rarity.NONE&&rarity.starts.matcher(text).find()&&styledMatch(line,rarity)==1)return rarity;}
        CustomData data=item.customData();if(data==null)return Rarity.NONE;String json=data.string("petInfo");if(json==null)return Rarity.NONE;return petRarity(json);
    }
    private int styledMatch(Component line,Rarity rarity){
        // ComponentMatcher.matches(component) passes false for style inheritance.
        // This single-pattern specialization also retains requiredMatches==1:
        // two regex occurrences exhaust the pattern without satisfying the match.
        if(line.color!=null&&line.color==rarity.color&&Boolean.TRUE.equals(line.bold)){
            if(!line.textComponent)return 1;
            java.util.regex.Matcher matcher=rarity.match.matcher(line.text);int count=0;while(matcher.find())count++;
            if(count>0)return count==1?1:-1;
        }
        for(Component child:line.children){int result=styledMatch(child,rarity);if(result!=0)return result;}return 0;
    }
    public static Rarity petRarity(String json){
        try{Object value=ItemJson.parse(json);Object tier=((Map<?,?>)value).get("tier");if(tier==null)return Rarity.NONE;
            // Gson JsonPrimitive.getAsString also accepts numbers and booleans.
            if(tier instanceof Map<?,?>||tier instanceof List<?>)throw new IllegalStateException("not primitive");String text=tier.toString();
            for(Rarity rarity:Rarity.values())if(text.contains(rarity.tag))return rarity;
        }catch(Exception ignored){return Rarity.NONE;}return Rarity.NONE;
    }
    public boolean protectedItem(SearchDrag.Stack value){if(value==null||value.empty())return false;CustomData data=((Data)value).customData();String uuid=data==null?null:data.string("uuid");return uuid!=null&&!uuid.isBlank()&&protectedItems.contains(uuid);}
}
