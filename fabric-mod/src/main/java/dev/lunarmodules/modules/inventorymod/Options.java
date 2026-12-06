package dev.lunarmodules.modules.inventorymod;

import dev.lunarmodules.core.ChromaColor;
import java.awt.Color;
import java.util.*;
import java.util.function.*;

/** Local C_02712/C_02697 codec/value subset and source listener-list behavior.
 * InventorySettings attaches the captured setting hierarchy; criteria and the
 * complete settings-screen renderer remain partial. */
public final class Options {
    public enum UiType { BUTTON,RANGE,SLIDER,CHECKBOX,TOGGLE,DATE,PASSWORD,RADIO,TEXT,TEXT_AREA,PLAYERS,COLOR_PICKER,DROPDOWN,KEYBIND,MULTI_NUMBER,MODIFIABLE_LIST,PACKS,INVENTORY_SLOTS,CATEGORY,UNKNOWN }
    /** Applicable original stroke identities; metadata does not choose a widget. */
    public enum Icon { PI_COLOR_PALETTE_STROKE,PI_MAXIMIZE_LINE_ARROW_STROKE }
    /** Strict uncompressed value boundary used by Inventory configuration.
     * A backend adapter must surface unsuccessful results as IllegalArgumentException;
     * this interface does not claim DFU compressed/error-partial equivalence. */
    public interface Codec<T> {T decode(Object input);Object encode(T value);}
    public interface Setting {
        String id();Object effective();boolean overridden();Hierarchy hierarchy();void hierarchy(Hierarchy value);
        void reset();boolean isDefault();
        default List<Setting> children(){return hierarchy().children;}
        default boolean hidden(){return hidden(true);}
        default boolean hidden(boolean invalidate){return hierarchy().hidden(this,invalidate);}
        default void hiddenWhen(BooleanSupplier value){hierarchy().predicate=value;}
        default void applyCriteria(String context){}
        default void clearCriteria(){}
        default void clearServerOverride(){}
    }
    /** C_02735 keeps the last predicate result separately from override hiding.
     * Replacing its supplier does not reset that result. */
    public static final class Hierarchy {
        public final String ownerId;public final List<Setting> children;private BooleanSupplier predicate;private boolean previous;private final Runnable invalidate;
        public Hierarchy(String ownerId,List<Setting> children,BooleanSupplier predicate,Runnable invalidate){this.ownerId=ownerId;this.children=children;this.predicate=predicate;previous=predicate!=null;this.invalidate=invalidate;}
        private boolean hidden(Setting option,boolean notify){if(predicate!=null){boolean next=predicate.getAsBoolean();if(previous!=next){previous=next;if(notify)invalidate.run();}return next||option.overridden();}return option.overridden();}
    }
    private static Hierarchy emptyHierarchy(){return new Hierarchy(null,List.of(),null,()->{});}
    /** C_02708 labels carry hierarchy and never read or write configuration. */
    public static final class Category implements Setting {
        private final String id;private Hierarchy hierarchy=emptyHierarchy();private boolean half,flush;private int color=1356059603;
        public Category(String id){this.id=id;}public String id(){return id;}public Object effective(){return id;}public boolean overridden(){return false;}public Hierarchy hierarchy(){return hierarchy;}public void hierarchy(Hierarchy value){hierarchy=value;}public void reset(){}public boolean isDefault(){return true;}
        public boolean half(){return half;}public Category half(boolean value){half=value;return this;}public boolean flush(){return flush;}public Category flush(boolean value){flush=value;return this;}public int color(){return color;}
    }
    private static final Map<Runnable,Consumer<?>> OBSERVERS=new WeakHashMap<>();
    private final List<Value<?>> values=new ArrayList<>();
    private final List<String> errors=new ArrayList<>();
    public record LoadFailure(String id,Exception error){}
    private final List<LoadFailure> frameworkFailures=new ArrayList<>();
    private BiConsumer<Setting,Object> broadcaster=(setting,value)->{};private final List<Throwable> broadcastFailures=new ArrayList<>();
    private Consumer<Setting> postSet=setting->{};
    void postSet(Consumer<Setting> callback){postSet=Objects.requireNonNull(callback);for(ColorValue color:colors)color.children.postSet(callback);}
    /** Typed Apollo boundary; local publication/notification order stays here. */
    public void broadcaster(BiConsumer<Setting,Object> value){broadcaster=Objects.requireNonNull(value);for(ColorValue color:colors)color.children.broadcaster(value);}
    private void broadcast(Setting setting,Object value){try{broadcaster.accept(setting,value);}catch(Throwable failure){broadcastFailures.add(failure);}}
    public List<Throwable> drainBroadcastFailures(){List<Throwable> result=new ArrayList<>(broadcastFailures);broadcastFailures.clear();return result;}
    private Set<String> removedIds=new HashSet<>();private Set<Setting> removedSettings=new HashSet<>();private Map<String,Object> retained;private boolean storageInitialized;
    public List<String> errors(){return List.copyOf(errors);}
    public List<Value<?>> values(){return List.copyOf(values);}
    public <T> Value<T> add(String id,T def,Function<Object,T> decode,Function<T,Object> encode,UnaryOperator<T> setter){
        var v=new Value<T>(id,def,decode,encode,setter);values.add(v);return v;
    }
    public Value<Boolean> bool(String id,boolean def){return add(id,def,Options::booleanValue,v->v,UnaryOperator.identity());}
    public Value<Integer> integer(String id,int def,int min,int max){var value=add(id,def,v->{int n=number(v).intValue();if(n<min||n>max)throw new IllegalArgumentException("outside "+min+".."+max);return n;},v->v,v->Math.max(min,Math.min(max,v)));value.range=new NumberRange(min,max,0);return value;}
    public Value<Float> decimal(String id,float def,float min,float max){var value=add(id,def,v->{float f=number(v).floatValue();if(Float.compare(f,min)<0||Float.compare(f,max)>0)throw new IllegalArgumentException("outside "+min+".."+max);return f;},v->v,v->Float.compare(v,min)<0?min:Float.compare(v,max)>0?max:v);value.range=new NumberRange(min,max,0);return value;}
    public record NumberRange(Number min,Number max,int subdivisions){}
    public <T extends Enum<T>> Value<T> enumeration(String id,T def,Function<T,String> name){
        T[] all=def.getDeclaringClass().getEnumConstants();
        return add(id,def,v->{for(T e:all)if(v instanceof String&&name.apply(e).equals(v))return e;throw new IllegalArgumentException("Unknown enum "+v);},name::apply,UnaryOperator.identity()).uiType(UiType.RADIO);
    }
    public Value<Input.Binding> binding(String id,Input.Binding def){return binding(id,def,true);}
    public Value<Input.Binding> binding(String id,Input.Binding def,boolean trackConflicts){return add(id,def,Input.Binding::decode,Input.Binding::encode,UnaryOperator.identity()).uiType(UiType.KEYBIND).trackKeyConflicts(trackConflicts);}
    public ColorValue color(String id,int argb){var c=new ColorValue(id,argb);colors.add(c);return c;}
    private final List<ColorValue> colors=new ArrayList<>();
    public void load(Map<?,?> map){errors.clear();for(var v:values)v.load(map);for(var c:colors)c.load(map);}
    /** C_04295 snapshots discovery once, but takes fresh traversals for both
     * passes. The second pass compares identities with the initial snapshot. */
    public void loadFramework(Map<?,?> map,InventorySettings.Graph graph){loadFramework(map,()->graph,id->false);}
    public void loadFramework(Map<?,?> map,Supplier<InventorySettings.Graph> discovery){loadFramework(map,discovery,id->false);}
    void initializeFrameworkStorage(boolean metadataExport){if(!storageInitialized){storageInitialized=true;if(metadataExport){removedIds=null;removedSettings=null;}}}
    public void loadFramework(Map<?,?> map,Supplier<InventorySettings.Graph> discovery,Predicate<String> preserve){
        errors.clear();InventorySettings.Graph first=discovery.get();initializeFrameworkStorage(first.metadataExport());rememberRemoved(first);Set<Setting> initial=new LinkedHashSet<>(first.all());Set<String> consumed=new HashSet<>();
        for(Setting value:discovery.get().all())loadOne(map,value,consumed);
        InventorySettings.Graph second=discovery.get();rememberRemoved(second);for(Setting value:second.all())if(!initial.contains(value))loadOne(map,value,consumed);
        Map<String,Object> next=new LinkedHashMap<>();for(Object key:map.keySet()){String id=(String)key;if(!consumed.contains(id)&&(removedIds.contains(id)||preserve.test(id)))next.put(id,map.get(id));}if(!next.isEmpty())retained=next;
        if(removedSettings!=null){removedSettings.clear();removedSettings=null;}
    }
    private void rememberRemoved(InventorySettings.Graph graph){for(Setting setting:graph.removed()){removedIds.add(setting.id());if(removedSettings!=null)removedSettings.add(setting);}}
    private void loadOne(Map<?,?> map,Setting value,Set<String> consumed){try{if(value instanceof Options.Value<?> v)v.load(map);else if(value instanceof Options.ColorValue c)c.load(map);consumed.add(value.id());}catch(Exception failure){frameworkFailures.add(new LoadFailure(value.id(),failure));}}
    public Map<String,Object> saveFramework(InventorySettings.Graph graph){Map<String,Object> out=new LinkedHashMap<>();Set<String> discovered=retained==null?null:new HashSet<>();for(Setting setting:graph.all()){if(setting instanceof Options.Value<?> value)value.save(out);else if(setting instanceof Options.ColorValue color)color.save(out);if(discovered!=null)discovered.add(setting.id());}if(retained!=null)for(var entry:retained.entrySet())if(!discovered.contains(entry.getKey()))out.put(entry.getKey(),entry.getValue());return out;}
    public Set<String> removedIds(){return removedIds==null?Set.of():Set.copyOf(removedIds);}public boolean removedSettingsCleared(){return removedSettings==null;}public boolean removalStorageAllocated(){return removedIds!=null;}
    public List<LoadFailure> drainFrameworkFailures(){List<LoadFailure> result=new ArrayList<>(frameworkFailures);frameworkFailures.clear();return result;}
    public Map<String,Object> save(){var out=new LinkedHashMap<String,Object>();for(var v:values)v.save(out);for(var c:colors)c.save(out);return out;}
    public void reset(){for(var v:values)v.reset();for(var c:colors)c.resetAll();}
    public static boolean booleanValue(Object v){if(v instanceof Boolean b)return b;throw new IllegalArgumentException("Boolean required");}
    public static Number number(Object v){if(v instanceof Number n)return n;throw new IllegalArgumentException("Number required");}
    public static int integerColor(Object v){if(v instanceof Number n)return n.intValue();if(v instanceof String s)return Integer.decode(s);throw new IllegalArgumentException("Color integer required");}

    public final class Value<T> implements Setting,InventoryObservation.Source {
        private final String id;private final T defaults;private T raw;private InventoryOverrides.Slot<T> override;
        private Function<Object,T> decode;private Function<T,Object> encode;private final UnaryOperator<T> setter;
        private List<Consumer<T>> listeners=new ArrayList<>(0),observed;private Hierarchy hierarchy=emptyHierarchy();private boolean expanded,half=true,trackKeyConflicts=true;private NumberRange range;
        private UiType uiType=UiType.UNKNOWN;private Icon icon;
        private Set<Input.KeyClash> keyClashes=new HashSet<>();private Input.KeyClashes keyRegistry;private boolean duplicateKeyTag;
        private final List<Exception> listenerFailures=new ArrayList<>();
        private final List<Runnable> keyPress=new ArrayList<>();private final List<Consumer<Boolean>> keyRelease=new ArrayList<>();
        Value(String id,T def,Function<Object,T> decode,Function<T,Object> encode,UnaryOperator<T> setter){this.id=id;this.defaults=this.raw=def;this.decode=decode;this.encode=encode;this.setter=setter;}
        public String id(){return id;}public T get(){InventoryObservation.read(this);return override==null||override.value()==null?raw:override.value();}public T raw(){return raw;}public T defaults(){return defaults;}
        public Object effective(){return get();}public boolean overridden(){return override!=null&&override.value()!=null;}public Hierarchy hierarchy(){return hierarchy;}public void hierarchy(Hierarchy value){hierarchy=value;}
        public boolean expanded(){return expanded;}public void expanded(boolean value){expanded=value;}
        public boolean half(){return half;}public Value<T> fullWidth(){half=false;return this;}
        public boolean trackKeyConflicts(){return trackKeyConflicts;}public Value<T> trackKeyConflicts(boolean value){trackKeyConflicts=value;return this;}
        public UiType uiType(){return uiType;}public Value<T> uiType(UiType value){uiType=value;return this;}
        public Icon icon(){return icon;}public Value<T> icon(Icon value){icon=Objects.requireNonNull(value);return this;}
        public Value<T> codec(Codec<T> codec){Objects.requireNonNull(codec);decode=codec::decode;encode=codec::encode;return this;}
        /** C_02706.isUnique/m_12552: membership includes self; keep live aliases. */
        public boolean keyUnique(){return keyClashes.size()<=1;}
        public Set<Input.KeyClash> keyClashes(){return keyUnique()?Collections.emptySet():keyClashes;}
        public Set<Input.KeyClash> keyClashMembers(){return keyClashes;}
        public String keyClashLabels(){return keyClashLabels(keyClashes());}
        public String keyClashLabels(Set<Input.KeyClash> members){return Input.KeyClashes.formatLabels(members,id,keyRegistry==null?Map.of():keyRegistry.labels());}
        public boolean duplicateKeyTag(){return duplicateKeyTag;}
        public void keyClashes(Set<Input.KeyClash> value){Set<Input.KeyClash> previous=keyClashes;keyClashes=value;if(keyRegistry!=null&&keyRegistry.screenPresent()){for(Input.KeyClash clash:previous)if(clash.keyObject() instanceof Options.Value<?> option)option.refreshKeyClashes();for(Input.KeyClash clash:value)if(clash.keyObject() instanceof Options.Value<?> option)option.refreshKeyClashes();refreshKeyClashes();}}
        void keyRegistry(Input.KeyClashes registry){if(keyRegistry!=null&&keyRegistry!=registry)throw new IllegalStateException("Key option already has a clash registry");keyRegistry=registry;}
        private void refreshKeyClashes(){duplicateKeyTag=!keyUnique();notifyRaw();}
        public NumberRange range(){return range;}public boolean isDefault(){return Objects.equals(raw,defaults);}
        public boolean integral(){return range!=null&&(range.subdivisions()==1||range.subdivisions()<1&&(get() instanceof Integer||get() instanceof Byte||get() instanceof Short||get() instanceof Long));}
        public String numberText(){Number n=(Number)get();return integral()?Math.round(n.floatValue())+"":String.format("%.2f",n.floatValue());}
        @SuppressWarnings("unchecked") public void setNumber(double number){Object next;if(raw instanceof Integer)next=(int)Math.round(number);else if(raw instanceof Float)next=(float)number;else if(raw instanceof Byte)next=(byte)Math.round(number);else if(raw instanceof Long)next=Math.round(number);else if(raw instanceof Short)next=(short)Math.round(number);else next=number;set((T)next);}
        public void set(T value){T next=setter.apply(value);publish(next,false);if(keyRegistry!=null)keyRegistry.refresh(this);}
        /** C02712.m12569 direct/forced path does not dispatch a subtype setter. */
        public void set(T value,boolean force){publish(value,force);}
        private void publish(T next,boolean force){boolean changed=!Objects.equals(raw,next);if(force||changed){raw=next;if(!overridden()){notifyRaw();if(changed)broadcast(this,next);}postSet.accept(this);}}
        public void onKeyPress(Runnable callback){keyPress.add(callback);}public void onKeyRelease(Consumer<Boolean> callback){keyRelease.add(callback);}
        public void fireKeyPress(){for(Runnable callback:keyPress)callback.run();}public void fireKeyRelease(boolean shortRelease){for(Consumer<Boolean> callback:keyRelease)callback.accept(shortRelease);}
        Optional<T> parseMetadata(String text){if(defaults instanceof Input.Binding)return Optional.empty();if(defaults instanceof Boolean){@SuppressWarnings("unchecked") T value=(T)Boolean.valueOf(Boolean.parseBoolean(text));return Optional.of(value);}if(defaults instanceof Number){double number=Double.parseDouble(text);Object value=defaults instanceof Float?(Object)(float)number:defaults instanceof Integer?(Object)(int)number:defaults instanceof Long?(Object)(long)number:defaults instanceof Byte?(Object)(byte)number:defaults instanceof Short?(Object)(short)number:number;@SuppressWarnings("unchecked") T typed=(T)value;return Optional.of(typed);}try{return Optional.ofNullable(decode.apply(text));}catch(IllegalArgumentException failure){if(defaults instanceof Enum<?>)return Optional.empty();throw failure;}}
        /** m_11198 compares effective references and captures the new effective value
         * once, unlike ordinary raw setting notifications during reentry. */
        public void override(T value){override(InventoryOverrides.Reason.SERVER,value);}
        public boolean override(InventoryOverrides.Reason reason,T value){if(override==null){if(value==null)return false;override=new InventoryOverrides.Slot<>();}T old=get();if(value==null){if(override.clear())override=null;}else override.set(reason,value);T next=get();broadcast(this,next);if(old!=next){notifyEach(()->next);return true;}return false;}
        public InventoryOverrides.Reason overrideReason(){return override==null?null:override.reason();}
        public void criteria(Predicate<String> predicate,T value){if(override==null)override=new InventoryOverrides.Slot<>();override.criteria(predicate,value);}
        public void applyCriteria(String context){if(override!=null&&override.test(context))override(InventoryOverrides.Reason.CLIENT_CRITERIA,override.conditionalValue());}
        public void clearCriteria(){if(overrideReason()==InventoryOverrides.Reason.CLIENT_CRITERIA)override(InventoryOverrides.Reason.CLIENT_CRITERIA,null);}
        public void clearServerOverride(){if(overrideReason()==InventoryOverrides.Reason.SERVER)override(InventoryOverrides.Reason.SERVER,null);}
        private void writable(){if(observed==listeners){listeners=new ArrayList<>(listeners);observed=null;}}
        private void notifyRaw(){notifyEach(()->raw);}
        private void notifyEach(Supplier<T> value){List<Consumer<T>> previous=observed,snapshot=listeners;observed=listeners;snapshot.forEach(listener->listener.accept(value.get()));if(observed==listeners)observed=previous;}
        public void listen(Consumer<T> listener){listenLater(listener);try{listener.accept(raw);}catch(Exception error){listenerFailures.add(error);}}
        public void listenLater(Consumer<T> listener){writable();listeners.add(listener);}
        public void onChange(Runnable listener){listenLater(value->listener.run());}
        public void addObserver(Runnable listener){Consumer<T> wrapper=value->listener.run();OBSERVERS.put(listener,wrapper);listenLater(wrapper);}
        public void removeObserver(Runnable listener){Consumer<?> wrapper=OBSERVERS.remove(listener);writable();listeners.remove(wrapper);}
        public List<Exception> drainListenerFailures(){List<Exception> result=new ArrayList<>(listenerFailures);listenerFailures.clear();return result;}
        public void reset(){set(defaults);}
        private void load(Map<?,?> map){Object input=map.get(id);if(input==null){reset();return;}T value;try{value=decode.apply(input);}catch(IllegalArgumentException e){errors.add(id+": "+e.getMessage());return;}set(value);}
        private void save(Map<String,Object> map){if(!Objects.equals(raw,defaults))map.put(id,encode.apply(raw));}
    }
    public final class ColorValue implements Setting,InventoryObservation.Source {
        private final String id;private final int defaults;private Integer raw;private InventoryOverrides.Slot<Integer> override;private Hierarchy hierarchy=emptyHierarchy();private float red,green,blue,alpha,hue,saturation,brightness;private boolean chromaAllowed=true,alphaAllowed=true;
        private List<Consumer<Integer>> listeners=new ArrayList<>(0),observed;private final List<Exception> listenerFailures=new ArrayList<>();
        public final Options children=new Options();
        private Codec<Integer> codec=new Codec<>(){public Integer decode(Object input){return integerColor(input);}public Object encode(Integer value){return value;}};
        public final Value<Boolean> chroma=children.bool("chroma",false);
        public final Value<Integer> speed=children.integer("chromaSpeed",40,1,100);
        public final Value<ChromaColor.Type> type=children.enumeration("chromaType",ChromaColor.Type.WAVE,v->v.name().toLowerCase(Locale.ROOT));
        ColorValue(String id,int def){this.id=id;defaults=def;set(def);}
        public String id(){return id;}public int raw(){return raw;}public int get(){InventoryObservation.read(this);return effectiveColor();}private Integer effectiveColor(){return override==null||override.value()==null?raw:override.value();}
        public boolean isDefault(){return raw==defaults;}public int defaults(){return defaults;}
        public Object effective(){return get();}public boolean overridden(){return override!=null&&override.value()!=null;}public Hierarchy hierarchy(){return hierarchy;}public void hierarchy(Hierarchy value){hierarchy=value;}
        public void set(int argb){if(!alphaAllowed)argb=argb&0xFFFFFF|0xFF000000;rgb(argb);alpha=alphaAllowed?(argb>>>24)/255F:1;hsb();publish(argb);}public void override(Integer argb){override(InventoryOverrides.Reason.SERVER,argb);}
        public boolean override(InventoryOverrides.Reason reason,Integer value){if(override==null){if(value==null)return false;override=new InventoryOverrides.Slot<>();}InventoryObservation.read(this);Integer old=effectiveColor();if(value==null){if(override.clear())override=null;}else override.set(reason,value);InventoryObservation.read(this);Integer next=effectiveColor();broadcast(this,next);if(old!=next){notifyEach(()->next);return true;}return false;}
        public InventoryOverrides.Reason overrideReason(){return override==null?null:override.reason();}
        public void criteria(Predicate<String> predicate,Integer value){if(override==null)override=new InventoryOverrides.Slot<>();override.criteria(predicate,value);}
        public void applyCriteria(String context){if(override!=null&&override.test(context))override(InventoryOverrides.Reason.CLIENT_CRITERIA,override.conditionalValue());}
        public void clearCriteria(){if(overrideReason()==InventoryOverrides.Reason.CLIENT_CRITERIA)override(InventoryOverrides.Reason.CLIENT_CRITERIA,null);}
        public void clearServerOverride(){if(overrideReason()==InventoryOverrides.Reason.SERVER)override(InventoryOverrides.Reason.SERVER,null);}
        private void publish(int argb){if(!Objects.equals(raw,argb)){raw=argb;if(!overridden()){notifyEach(()->raw);broadcast(this,argb);}postSet.accept(this);}}
        private void writable(){if(observed==listeners){listeners=new ArrayList<>(listeners);observed=null;}}
        private void notifyEach(Supplier<Integer> value){List<Consumer<Integer>> previous=observed,snapshot=listeners;observed=listeners;snapshot.forEach(listener->listener.accept(value.get()));if(observed==listeners)observed=previous;}
        public void listen(Consumer<Integer> listener){listenLater(listener);try{listener.accept(raw);}catch(Exception failure){listenerFailures.add(failure);}}public List<Exception> drainListenerFailures(){List<Exception> result=new ArrayList<>(listenerFailures);listenerFailures.clear();return result;}
        public void listenLater(Consumer<Integer> listener){writable();listeners.add(listener);}public void addObserver(Runnable listener){Consumer<Integer> wrapper=value->listener.run();OBSERVERS.put(listener,wrapper);listenLater(wrapper);}public void removeObserver(Runnable listener){Consumer<?> wrapper=OBSERVERS.remove(listener);writable();listeners.remove(wrapper);}
        public boolean chromaAllowed(){return chromaAllowed;}public ColorValue chromaAllowed(boolean value){chromaAllowed=value;return this;}
        public ColorValue codec(Codec<Integer> value){codec=Objects.requireNonNull(value);return this;}
        public boolean alphaAllowed(){return alphaAllowed;}public ColorValue alphaAllowed(boolean value){alphaAllowed=value;return this;}
        public float hue(){return hue;}public float saturation(){return saturation;}public float brightness(){return brightness;}public float alpha(){return alphaAllowed?alpha:1;}
        private void rgb(int color){red=(color>>16&255)/255F;green=(color>>8&255)/255F;blue=(color&255)/255F;}
        private void hsb(){float[] hsb=Color.RGBtoHSB((int)(red*255),(int)(green*255),(int)(blue*255),new float[3]);hue=hsb[0];saturation=hsb[1];brightness=hsb[2];}
        private void fromHsb(){rgb(Color.HSBtoRGB(hue,saturation,brightness));publish(pack(red,green,blue,alpha()));}
        public void hue(float value){hue=value;fromHsb();}public void saturation(float value){saturation=value;fromHsb();}public void brightness(float value){brightness=value;fromHsb();}
        public void alpha(float value){alpha=alphaAllowed?value:1;hsb();publish(pack(red,green,blue,alpha()));}
        private int pack(float r,float g,float b,float a){return (int)(a*255+0.5F)<<24|(int)(r*255+0.5F)<<16|(int)(g*255+0.5F)<<8|(int)(b*255+0.5F);}
        public boolean sameColor(ColorValue other){if(!chroma.get()||Objects.equals(other.speed.get(),speed.get())&&other.type.get()==type.get()){if(Math.abs(other.hue-hue)>0.015F)return false;if(Math.abs(other.saturation-saturation)>0.015F)return false;if(Math.abs(other.brightness-brightness)>0.015F)return false;return Math.abs(other.alpha-alpha)<=0.015F;}return false;}
        public void copyFrom(ColorValue other){set(other.get());chroma.set(other.chroma.get());speed.set(other.speed.get());type.set(other.type.get());}
        public int sample(float point,float width,float height,LongSupplier nanos){
            int color=get();if(!chroma.get())return color;
            float r=(color>>16&255)/255.0F,g=(color>>8&255)/255.0F,b=(color&255)/255.0F;
            float[] hsb=Color.RGBtoHSB((int)(r*255.0F),(int)(g*255.0F),(int)(b*255.0F),null);
            return new ChromaColor(type.get(),speed.get().intValue(),(color>>>24)/255.0F,hsb[1],hsb[2],width,height,Objects.requireNonNull(nanos,"source chroma clock")).at(point);
        }
        private void load(Map<?,?> map){Object input=map.get(id);if(input==null){set(defaults);return;}
            if(input instanceof Map<?,?> nested){Object v=nested.get("value");if(v!=null)parse(v);children.load(nested);errors.addAll(children.errors());}
            else parse(input);
        }
        private void parse(Object v){int color;try{color=codec.decode(v);}catch(IllegalArgumentException e){errors.add(id+": "+e.getMessage());return;}set(color);}
        private void save(Map<String,Object> map){var nested=new LinkedHashMap<String,Object>();if(raw!=defaults)nested.put("value",codec.encode(raw));nested.putAll(children.save());if(!nested.isEmpty())map.put(id,nested);}
        public void reset(){set(defaults);}public void resetAll(){reset();children.reset();}
    }
}
