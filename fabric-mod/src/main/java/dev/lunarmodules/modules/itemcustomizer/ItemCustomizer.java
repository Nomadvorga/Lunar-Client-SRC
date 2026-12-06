package dev.lunarmodules.modules.itemcustomizer;

import java.util.*;
import java.util.function.LongSupplier;
import dev.lunarmodules.modules.itemcustomizer.ItemRegistry.Stack;

/** Recovered child configuration, event transforms and lookup lifecycle. */
public final class ItemCustomizer {
    public static final String ID="ITEM_CUSTOMIZER";
    public static final List<String> ALIASES=List.of("Animations","UhcOverlay","ItemSize","ItemResizer","ItemScale","HeldItem","Overlay");
    public static final List<String> CHILD_ORDER=List.of("CUSTOM_HELD_ITEMS","HELD_ITEM_ANIMATIONS","CUSTOM_DROPPED_ITEMS");
    public static final int HELD_PRIORITY=2147483632, EMPTY_ARM_PRIORITY=100;
    public boolean enabled;
    public final Held held=new Held();
    public final Animations animations=new Animations();
    public final Dropped dropped=new Dropped();
    private final ItemRegistry registry;
    private final LongSupplier nanoTime;
    private final Changes changes;
    private final int versionIndex;
    private final Map<String,Cached> cache=new HashMap<>();
    private static final Object MISS=new Object();
    private record Cached(Object entry,long accessed) {}
    public interface Changes {
        void rebuildOptionTree(String child);
        void refreshOpenSettingsScreen();
        void saveModuleManager();
        void markEnableOptionAttention(String child);
        void scheduleTicks(Runnable action,int ticks);
    }
    public interface Matrix {
        void translate(double x,double y,double z);
        void rotate(float degrees,float x,float y,float z);
        void scale(float x,float y,float z);
    }
    public enum Phase {BEFORE_TRANSFORMS,AFTER_TRANSFORMS}
    public enum Hand {LEFT,RIGHT;public Hand opposite(){return this==LEFT?RIGHT:LEFT;}}
    public record Perspective(boolean firstPerson,boolean thirdPerson,boolean rightHand) {}
    public record Transform(float x,float y,float z,float xRotation,float yRotation,float zRotation,float scale) {}
    public static final class EmptyArms {
        public final boolean left;
        public float x,y,z,xRotation,yRotation,zRotation,scale=1;
        public EmptyArms(boolean left){this.left=left;}
    }
    public ItemCustomizer(ItemRegistry registry,int versionIndex,LongSupplier nanoTime,Changes changes) {
        this.registry=Objects.requireNonNull(registry,"native item registry snapshot");this.versionIndex=versionIndex;
        this.nanoTime=Objects.requireNonNull(nanoTime,"expire-after-access clock");this.changes=Objects.requireNonNull(changes,"settings integration");
    }
    /** Caffeine policy, including display-name collisions, negative caching and access refresh. */
    public ItemRegistry.Entry lookup(Stack stack) {
        if(stack==null)return null;
        String key=Objects.requireNonNull(stack.displayName());long now=nanoTime.getAsLong();Cached found=cache.get(key);
        if(found!=null&&now-found.accessed<300_000_000_000L) {
            cache.put(key,new Cached(found.entry,now));return found.entry==MISS?null:(ItemRegistry.Entry)found.entry;
        }
        for(ItemRegistry.Entry entry:registry.ordered)if(entry.matches(stack)){cache.put(key,new Cached(entry,now));return entry;}
        cache.put(key,new Cached(MISS,now));return null;
    }
    public ItemRegistry.Entry lookup(String id){return registry.byId.get(id);}
    private void changed(String child,boolean rebuild,boolean persist) {
        if(rebuild)changes.rebuildOptionTree(child);changes.refreshOpenSettingsScreen();if(persist)changes.saveModuleManager();
    }
    public static final class HandConfig {
        public boolean enabled;
        public float scale=1,x,y,z,xRotation,yRotation,zRotation;
        HandConfig(boolean enabled){this.enabled=enabled;}
        public void copy(HandConfig other){enabled=other.enabled;scale=other.scale;x=other.x;y=other.y;z=other.z;xRotation=other.xRotation;yRotation=other.yRotation;zRotation=other.zRotation;}
        Map<String,Object> save(boolean right) {
            Map<String,Object> out=Json.map();if(enabled!=right)out.put(right?"rightHand":"leftHand",enabled);
            put(out,"scale",scale,1);put(out,"x",x,0);put(out,"y",y,0);put(out,"z",z,0);
            put(out,"xRotation",xRotation,0);put(out,"yRotation",yRotation,0);put(out,"zRotation",zRotation,0);return out;
        }
        void load(Map<String,Object> out,boolean right) {
            enabled=bool(out,right?"rightHand":"leftHand",right);scale=num(out,"scale",1,0,2);x=num(out,"x",0,-1,1);y=num(out,"y",0,-1,1);z=num(out,"z",0,-1,1);
            xRotation=num(out,"xRotation",0,-180,180);yRotation=num(out,"yRotation",0,-180,180);zRotation=num(out,"zRotation",0,-180,180);
        }
        public Transform transform(){return new Transform(x,y,z,xRotation,yRotation,zRotation,scale);}
    }
    public final class Config {
        public boolean enabled=true,splitHands,enabledOptionAttention;
        public final HandConfig right=new HandConfig(true),left=new HandConfig(false);
        public void splitHands(boolean value){if(splitHands!=value){splitHands=value;changed("CUSTOM_HELD_ITEMS",true,false);}}
        public boolean split(){return versionIndex>=5&&splitHands;}
        public HandConfig raw(Hand hand){return hand==Hand.LEFT?(versionIndex>=5?left:null):right;}
        public HandConfig select(Hand hand,boolean playerPresent,boolean mainHandSwapped) {
            if(versionIndex>=5&&!splitHands&&playerPresent&&mainHandSwapped)hand=hand.opposite();
            HandConfig cfg=raw(hand);return cfg!=null&&(!split()?hand==Hand.RIGHT:cfg.enabled)?cfg:null;
        }
        public void copyFromOther(Hand hand){HandConfig a=raw(hand),b=raw(hand.opposite());if(a!=null&&b!=null)a.copy(b);}
        Map<String,Object> save(){
            Map<String,Object> out=Json.map();if(!enabled)out.put("enabled",false);
            Map<String,Object> r=right.save(true);if(!r.isEmpty())out.put("rightHand",r);
            if(versionIndex>=5){if(splitHands)out.put("splitHands",true);Map<String,Object> l=left.save(false);if(!l.isEmpty())out.put("leftHand",l);}return out;
        }
        void load(Map<String,Object> input){
            enabled=bool(input,"enabled",true);
            if(input.get("rightHand") instanceof Map<?,?>)right.load(Json.object(input.get("rightHand")),true);
            if(versionIndex>=5){splitHands=bool(input,"splitHands",false);if(input.get("leftHand") instanceof Map<?,?>)left.load(Json.object(input.get("leftHand")),false);}
        }
    }
    public final class Held {
        public boolean enabled;
        public final Config global=new Config(),emptyArms=new Config();
        public final LinkedHashMap<String,Config> individual=new LinkedHashMap<>();
        public final LinkedHashSet<String> selectedItems=new LinkedHashSet<>();
        public Config selection(String id,boolean selected) {
            if(selected)selectedItems.add(id);else selectedItems.remove(id);
            ItemRegistry.Entry entry=lookup(id);if(entry==null)return null;boolean altered=false;
            if(selected){if(!individual.containsKey(entry.id)){individual.put(entry.id,new Config());altered=true;}}
            else altered=individual.remove(entry.id)!=null;
            if(altered){changed("CUSTOM_HELD_ITEMS",true,true);changes.markEnableOptionAttention("CUSTOM_HELD_ITEMS");}
            return individual.get(entry.id);
        }
        public void addHeldItem(Stack stack){if(stack!=null&&!stack.empty()){var e=lookup(stack);if(e!=null)selection(e.id,true);}}
        public void remove(Config cfg){for(var entry:individual.entrySet())if(entry.getValue()==cfg){selection(entry.getKey(),false);break;}cfg.enabledOptionAttention=true;}
        public void reset(){enabled=false;global.enabled=true;global.splitHands=false;global.right.load(Map.of(),true);global.left.load(Map.of(),false);emptyArms.enabled=true;emptyArms.splitHands=false;emptyArms.right.load(Map.of(),true);emptyArms.left.load(Map.of(),false);individual.clear();selectedItems.clear();changed("CUSTOM_HELD_ITEMS",true,true);}
        public HandConfig select(Stack stack,boolean rightHand,boolean playerPresent,boolean mainHandSwapped) {
            var entry=lookup(stack);if(entry==null)return null;
            Config cfg=individual.get(entry.id);if(cfg==null||!cfg.enabled){cfg=global;if(!cfg.enabled)return null;}
            return cfg.select(rightHand?Hand.RIGHT:Hand.LEFT,playerPresent,mainHandSwapped);
        }
        /** Public source getters do not check enabled; native callers own their gating. */
        public float scale(Stack stack,boolean rightHand,boolean playerPresent,boolean swapped){HandConfig cfg=select(stack,rightHand,playerPresent,swapped);return cfg==null?1:cfg.scale;}
        public Transform transform(Stack stack,boolean rightHand,boolean playerPresent,boolean swapped){HandConfig cfg=select(stack,rightHand,playerPresent,swapped);return cfg==null?null:cfg.transform();}
        public void heldEvent(Stack stack,Perspective perspective,Phase phase,boolean playerPresent,boolean swapped,Matrix matrix) {
            if(!ItemCustomizer.this.enabled||!enabled||!perspective.firstPerson||stack==null||stack.empty())return;
            HandConfig cfg=select(stack,perspective.rightHand,playerPresent,swapped);if(cfg==null)return;
            Objects.requireNonNull(matrix,"native held matrix C_00424");
            float x=cfg.x,y=cfg.y,z=cfg.z;
            if(phase==Phase.BEFORE_TRANSFORMS||versionIndex>5) {
                if(versionIndex>5&&perspective.thirdPerson){x=-x;float temp=y;y=z;z=temp;y=-y;}
                matrix.translate(x,y,z);
            }
            float rx=versionIndex>5?cfg.xRotation:cfg.zRotation;
            float ry=cfg.yRotation,rz=versionIndex>5?cfg.zRotation:cfg.xRotation;
            if(phase==Phase.AFTER_TRANSFORMS) {
                if(rx!=0){if(versionIndex>5&&perspective.firstPerson)rx+=-1.13f;matrix.rotate(rx,1,0,0);}
                if(ry!=0)matrix.rotate(ry,0,1,0);if(rz!=0)matrix.rotate(rz,0,0,1);
                if(cfg.scale!=1)matrix.scale(cfg.scale,cfg.scale,cfg.scale);
            }
        }
        public void emptyArmsEvent(EmptyArms event,boolean playerPresent,boolean swapped) {
            if(!ItemCustomizer.this.enabled||!enabled||!emptyArms.enabled)return;
            HandConfig cfg=emptyArms.select(event.left?Hand.LEFT:Hand.RIGHT,playerPresent,swapped);if(cfg!=null){event.x=cfg.x;event.y=cfg.y;event.z=cfg.z;event.xRotation=cfg.xRotation;event.yRotation=cfg.yRotation;event.zRotation=cfg.zRotation;event.scale=cfg.scale;}
        }
        public Map<String,Object> save(){var configs=Json.map();individual.forEach((id,cfg)->configs.put(id,cfg.save()));configs.put("global",global.save());configs.put("emptyArms",emptyArms.save());return Json.map("enabled",enabled,"individualConfigs",configs);}
        public void load(Map<String,Object> input) {
            enabled=bool(input,"enabled",false);individual.clear();selectedItems.clear();
            if(input.get("individualConfigs") instanceof Map<?,?>)for(var entry:Json.object(input.get("individualConfigs")).entrySet())if(entry.getValue() instanceof Map<?,?>) {
                String id=entry.getKey();var value=Json.object(entry.getValue());
                if(id.equals("global"))global.load(value);else if(id.equals("emptyArms"))emptyArms.load(value);
                else if(lookup(id)!=null){Config cfg=new Config();cfg.load(value);individual.put(id,cfg);selectedItems.add(id);}
            }
            changed("CUSTOM_HELD_ITEMS",true,false);
        }
    }
    public static final class Animations {
        public boolean enabled,customHeldItemSwingSpeed,heldItemIgnoreHaste,heldItemIgnoreMiningFatigue,heldItemRotationlessDrink,cancelReEquip;
        public boolean heldItemScaleSwing=true;
        public float heldItemSwingSpeed=.5f;
        public boolean scaleSwing(){return enabled&&heldItemScaleSwing;}
        public boolean ignoreHaste(){return enabled&&heldItemIgnoreHaste;}
        public boolean ignoreMiningFatigue(){return enabled&&heldItemIgnoreMiningFatigue;}
        public boolean rotationlessDrink(){return enabled&&heldItemRotationlessDrink;}
        public boolean cancelReEquip(){return enabled&&cancelReEquip;}
        public float swingSpeed(){return !customHeldItemSwingSpeed?1:(heldItemSwingSpeed-0)/(2f-0)*(.5f-4f)+4f;}
        public Map<String,Object> save(){var o=Json.map();if(!heldItemScaleSwing)o.put("heldItemScaleSwing",false);if(customHeldItemSwingSpeed)o.put("customHeldItemSwingSpeed",true);put(o,"heldItemSwingSpeed",heldItemSwingSpeed,.5f);if(heldItemIgnoreHaste)o.put("heldItemIgnoreHaste",true);if(heldItemIgnoreMiningFatigue)o.put("heldItemIgnoreMiningFatigue",true);if(heldItemRotationlessDrink)o.put("heldItemRotationlessDrink",true);if(cancelReEquip)o.put("cancelReEquip",true);return Json.map("enabled",enabled,"options",o);}
        public void load(Map<String,Object> input){enabled=bool(input,"enabled",false);var o=input.get("options") instanceof Map<?,?>?Json.object(input.get("options")):Map.<String,Object>of();heldItemScaleSwing=bool(o,"heldItemScaleSwing",true);customHeldItemSwingSpeed=bool(o,"customHeldItemSwingSpeed",false);heldItemSwingSpeed=num(o,"heldItemSwingSpeed",.5f,0,2);heldItemIgnoreHaste=bool(o,"heldItemIgnoreHaste",false);heldItemIgnoreMiningFatigue=bool(o,"heldItemIgnoreMiningFatigue",false);heldItemRotationlessDrink=bool(o,"heldItemRotationlessDrink",false);cancelReEquip=bool(o,"cancelReEquip",false);}
    }
    public Map<String,Object> save(){return Json.map("enabled",enabled,"CUSTOM_HELD_ITEMS",held.save(),"HELD_ITEM_ANIMATIONS",animations.save(),"CUSTOM_DROPPED_ITEMS",dropped.save());}
    public void load(Map<String,Object> input){ProfileMigrations.module(input,input.get("version")==null?0:(int)Json.number(input.get("version")));enabled=bool(input,"enabled",false);if(input.get("CUSTOM_HELD_ITEMS") instanceof Map<?,?>)held.load(Json.object(input.get("CUSTOM_HELD_ITEMS")));if(input.get("HELD_ITEM_ANIMATIONS") instanceof Map<?,?>)animations.load(Json.object(input.get("HELD_ITEM_ANIMATIONS")));if(input.get("CUSTOM_DROPPED_ITEMS") instanceof Map<?,?>)dropped.load(Json.object(input.get("CUSTOM_DROPPED_ITEMS")));}
    public final class Dropped {
        public boolean enabled;
        public final LinkedHashSet<String> selectedItems=new LinkedHashSet<>();
        public final Map<String,Float> scales=new HashMap<>();
        public static String scaleKey(String id) {StringBuilder b=new StringBuilder();boolean lower=true;for(char ch:id.replace('-','_').toCharArray()){if(ch=='_')lower=false;else if(lower)b.append(Character.toLowerCase(ch));else{b.append(Character.toUpperCase(ch));lower=true;}}String normalized=b.toString();int colon=normalized.indexOf(':');if(colon!=-1&&colon<normalized.length()-1)normalized=normalized.substring(colon+1);return normalized+"Scale";}
        public void selection(String id,boolean selected){if(selected){selectedItems.add(id);if(lookup(id)!=null)scales.put(id,2f);}else{selectedItems.remove(id);scales.remove(id);}changed("CUSTOM_DROPPED_ITEMS",false,true);changes.markEnableOptionAttention("CUSTOM_DROPPED_ITEMS");}
        public void scale(String id,float value){if(scales.containsKey(id))scales.put(id,roundScale(value));}
        // C_02697's integer is a multiplier, not decimal digits: dropped options pass 2.
        private float roundScale(float value){if(Float.compare(value,1f)<0)value=1f;if(Float.compare(value,5f)>0)value=5f;return (float)Math.round(value*2)/2;}
        public Float scale(Stack stack){if(stack==null)return null;var entry=lookup(stack);return entry==null?null:scales.get(entry.id);}
        public Float scale(String itemRegistryName){var entry=lookup(itemRegistryName);return entry==null?null:scales.get(entry.id);}
        public void entityEvent(Stack stack,Matrix matrix){if(!ItemCustomizer.this.enabled||!enabled)return;Float value=scale(stack);if(value!=null){Objects.requireNonNull(matrix,"dropped-item native matrix").scale(value,value,value);if(versionIndex<5)matrix.translate(0,.15,0);}}
        public Float physicsEvent(Stack stack,boolean itemPhysicsEnabled,Matrix matrix){if(!ItemCustomizer.this.enabled||!enabled||!itemPhysicsEnabled)return null;Float value=scale(stack);if(value!=null&&versionIndex<5)Objects.requireNonNull(matrix,"item-physics native matrix").translate(0,.15,0);return value;}
        public void reset(){enabled=false;selectedItems.clear();rebuild(null);}
        private void rebuild(Map<String,Object> options){scales.clear();for(String id:selectedItems)if(lookup(id)!=null){float value=options==null?2:num(options,scaleKey(id),2,1,5);scales.put(id,roundScale(value));}changes.scheduleTicks(()->changed("CUSTOM_DROPPED_ITEMS",false,true),1);}
        public Map<String,Object> save(){var options=Json.map();if(!selectedItems.isEmpty())options.put("selectedItems",new ArrayList<>(selectedItems));scales.forEach((id,value)->{if(value!=2f)options.put(scaleKey(id),value);});return Json.map("enabled",enabled,"options",options);}
        public void load(Map<String,Object> input){enabled=bool(input,"enabled",false);selectedItems.clear();var options=input.get("options") instanceof Map<?,?>?Json.object(input.get("options")):Map.<String,Object>of();if(options.get("selectedItems") instanceof List<?>)for(Object id:Json.array(options.get("selectedItems")))if(lookup(Json.text(id))!=null)selectedItems.add(Json.text(id));rebuild(options);}
    }
    static boolean bool(Map<String,Object> m,String key,boolean fallback){return m.get(key)==null?fallback:Json.bool(m.get(key));}
    static float num(Map<String,Object> m,String key,float fallback,float min,float max){if(m.get(key)==null)return fallback;float value=(float)Json.number(m.get(key));return Float.isFinite(value)&&value>=min&&value<=max?value:fallback;}
    static void put(Map<String,Object> m,String key,float value,float defaultValue){if(value!=defaultValue)m.put(key,value);}
}
