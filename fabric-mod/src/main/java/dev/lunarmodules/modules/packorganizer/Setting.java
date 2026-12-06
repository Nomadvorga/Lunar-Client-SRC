package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.*;

/** C_02712's value, observer, profile and metadata algorithms. JSON values use
 * JDK maps/lists/primitives; codecs expose the original success/error split. */
public class Setting<T> implements Cloneable {
    public enum OverrideKind { SERVER, CLIENT_INTERNAL, CLIENT_REMOTE, CLIENT_CRITERIA, CLIENT_OVERRIDE }
    public record Result<V>(V value,String error) {
        public static <V> Result<V> success(V value){return new Result<>(value,null);}
        public static <V> Result<V> error(String error){return new Result<>(null,error);}
        public boolean successful(){return error==null;}
    }
    public interface Codec<V> {
        Result<V> decode(Object input);
        Result<Object> encode(V value);
    }
    public interface Effects {
        default boolean worldPresent(){return true;}
        default boolean replaying(){return false;}
        default void broadcast(Setting<?> setting,Object value){ }
        default void dirty(Setting<?> setting){ }
        default void caught(Throwable error){ }
        default void hiddenLayoutChanged(){ }
        default void codecError(String error){ }
    }
    public enum IconKind { SOLID, STROKE }
    public record Icon(int ordinal,IconKind kind) { }
    public record Action(Icon icon,String text,Runnable onClick) { }
    public static final class Node {
        private final String id;
        private List<Setting<?>> children;
        private BooleanSupplier hidden;
        private boolean previousHidden;
        public Node(String id,List<? extends Setting<?>> children,BooleanSupplier hidden){
            this.id=id;this.children=castChildren(children);this.hidden=hidden;previousHidden=hidden!=null;
        }
        public String id(){return id;}
        public List<Setting<?>> children(){return children;}
        public BooleanSupplier hidden(){return hidden;}
        public boolean previousHidden(){return previousHidden;}
        public void hidden(BooleanSupplier hidden){this.hidden=hidden;}
        private boolean isHidden(Setting<?> setting,boolean notify){
            if(hidden==null)return setting.overrideValue().isPresent();
            boolean next=hidden.getAsBoolean();
            if(previousHidden!=next){previousHidden=next;if(notify)setting.effects.hiddenLayoutChanged();}
            return next||setting.overrideValue().isPresent();
        }
    }

    private static final Map<Runnable,Consumer<?>> RUNNABLES=new WeakHashMap<>();
    private final String id;
    private final Codec<T> codec;
    private final Effects effects;
    private T initial,raw,override,criteriaValue;
    private OverrideKind overrideKind;
    private boolean overrideState,flagOne,flagTwo;
    private Predicate<String> criteria;
    private List<Consumer<T>> listeners=new ArrayList<>();
    private Supplier<String> name;
    private Function<String,String> translations=Function.identity();
    private Node node=new Node(null,List.of(),null);
    private Supplier<? extends List<? extends Setting<?>>> valueChildren=()->null;
    private String type;
    private Icon icon;
    private Set<String> badges;
    private Action action;
    public Setting(String id,Codec<T> codec,String type,T initial){this(id,codec,type,initial,new Effects(){ });}
    public Setting(String id,Codec<T> codec,String type,T initial,Effects effects){
        this.id=id;this.codec=Objects.requireNonNull(codec);this.type=type;this.initial=this.raw=initial;this.effects=Objects.requireNonNull(effects);
    }
    @SuppressWarnings("unchecked") private static List<Setting<?>> castChildren(List<? extends Setting<?>> input){return (List<Setting<?>>)(List<?>)input;}
    public String id(){return id;}
    public T raw(){return raw;}
    public T initial(){return initial;}
    public void initial(T value){initial=value;}
    public String languagePath(){return "settings";}
    public String name(){return name==null?translate(id):name.get();}
    public void name(Supplier<String> value){name=value;}
    public String translate(String key){return translations.apply(key);}
    public void translations(Function<String,String> value){translations=value;}
    public T get(){DependencyReads.read(this);return override==null?raw:override;}
    public OverrideKind overrideKind(){return overrideKind;}
    public Optional<T> overrideValue(){return Optional.ofNullable(override);}
    public void set(T next){set(next,false);}
    public void set(T next,boolean force){
        boolean changed=!Objects.equals(raw,next);
        if(force||changed){raw=next;if(override==null){notifyRaw();if(changed)broadcast(next);}if(effects.worldPresent()&&!effects.replaying())effects.dirty(this);}
    }
    public void silentSet(T next){if(!Objects.equals(raw,next)){raw=next;if(effects.worldPresent())effects.dirty(this);}}
    @SuppressWarnings("unchecked") public void silentSetNoSave(Object value){
        if(value instanceof Setting<?> setting)value=setting.get();
        if(value.getClass().isInstance(raw))raw=(T)value;
    }
    @SuppressWarnings("unchecked") public void copyFrom(Setting<?> other){
        Object value=other.get();
        if(value==null)throw new IllegalArgumentException("Can't set value to null!");
        if(raw==null)throw new IllegalArgumentException("Can't copy into a null option!");
        if(!Objects.equals(raw.getClass(),value.getClass()))throw new IllegalArgumentException(String.format(
            "Can't set '%s %s' option value, expected %s, got %s from '%s %s'",id,getClass().getName(),raw.getClass(),value.getClass(),other.id(),other.getClass().getName()));
        set((T)value);
    }
    public Setting<T> listen(Consumer<T> listener){listeners.add(listener);return this;}
    public Setting<T> listenNow(Consumer<T> listener){listeners.add(listener);try{listener.accept(raw);}catch(Exception error){effects.caught(error);}return this;}
    public Setting<T> onChange(Runnable callback){listeners.add(value->callback.run());return this;}
    public void listenTree(Consumer<Object> listener){listen(listener::accept);for(Setting<?> child:children())child.listenTree(listener);}
    public void addRunnable(Runnable callback){Consumer<T> listener=value->callback.run();RUNNABLES.put(callback,listener);listeners.add(listener);}
    public void removeRunnable(Runnable callback){listeners.remove(RUNNABLES.remove(callback));}
    public List<Consumer<T>> listeners(){return listeners;}
    private void notifyRaw(){for(Consumer<T> listener:new ArrayList<>(listeners))listener.accept(raw);}
    private void notifyValue(T value){for(Consumer<T> listener:new ArrayList<>(listeners))listener.accept(value);}
    private void broadcast(T value){try{effects.broadcast(this,value);}catch(Throwable error){effects.caught(error);}}
    public boolean override(OverrideKind kind,T value){
        if(!overrideState){if(value==null)return false;overrideState=true;}
        T previous=get();
        if(value==null){override=null;overrideKind=null;if(criteria==null)overrideState=false;}else{overrideKind=kind;override=value;}
        T next=get();broadcast(next);if(previous!=next){notifyValue(next);return true;}return false;
    }
    public void criteria(Predicate<String> predicate,T value){overrideState=true;criteria=criteria==null?predicate:criteria.or(predicate);criteriaValue=value;}
    public void applyCriteria(String context){if(criteria!=null&&criteria.test(context))override(OverrideKind.CLIENT_CRITERIA,criteriaValue);}
    public void clearCriteriaOverride(){if(overrideKind==OverrideKind.CLIENT_CRITERIA)override(OverrideKind.CLIENT_CRITERIA,null);}
    public Node node(){return node;}
    public void node(Node value){if(value==null)throw new NullPointerException("node is marked non-null but is null");node=value;}
    public boolean hidden(){return hidden(true);}
    public boolean hidden(boolean notify){return node.isHidden(this,notify);}
    public void hiddenWhen(BooleanSupplier value){node.hidden(value);}
    public List<Setting<?>> children(){return node.children;}
    public void children(List<? extends Setting<?>> children){node.children=castChildren(children);}
    public void valueChildren(Supplier<? extends List<? extends Setting<?>>> children){valueChildren=children;}
    public void reset(){set(initial);}
    public boolean isDefault(){return Objects.equals(raw,initial);}
    public void save(Map<String,Object> output){save(output,effects::codecError);}
    public void save(Map<String,Object> output,Consumer<String> errors){
        List<? extends Setting<?>> children=valueChildren.get();
        Map<String,Object> target=children==null?output:new LinkedHashMap<>();
        if(!isDefault()){
            Result<Object> encoded=codec.encode(raw);
            if(!encoded.successful())errors.accept(id+": "+encoded.error());
            else if(children!=null)target.put("value",encoded.value());
            else {
                Object value=encoded.value();
                if(value instanceof Map<?,?> map){if(!map.isEmpty())target.put(id,value);}
                else if(value instanceof List<?> list){if(!list.isEmpty())target.put(id,value);}
                else if(value!=null)target.put(id,value);
            }
        }else if(children==null)target.remove(id);
        if(children!=null){for(Setting<?> child:children)child.save(target,errors);if(!target.isEmpty())output.put(id,target);}
    }
    public void load(Map<String,?> input,boolean forceNotification,Consumer<String> errors){
        try{loadValue(input,errors);}finally{if(forceNotification)notifyRaw();}
    }
    private void loadValue(Map<String,?> input,Consumer<String> errors){
        Object value=input.get(id);
        if(value==null){reset();return;}
        List<? extends Setting<?>> children=valueChildren.get();
        if(children!=null&&value instanceof Map<?,?> map){
            @SuppressWarnings("unchecked") Map<String,?> nested=(Map<String,?>)map;
            if(nested.get("value")!=null)decode(nested.get("value"),errors);
            for(Setting<?> child:children)child.load(nested,false,errors);
        }else decode(value,errors);
    }
    private void decode(Object value,Consumer<String> errors){Result<T> decoded=codec.decode(value);if(decoded.successful())set(decoded.value());else errors.accept(id+": "+decoded.error());}
    public String type(){return type;}
    public void type(String value){type=value;}
    public Icon icon(){return icon;}
    public void icon(Icon value){if(!"category".equals(type)&&value.kind()!=IconKind.STROKE)throw new IllegalArgumentException("Option icons must be of type 'stroke'");icon=value;}
    public boolean badge(String value){if(badges==null)badges=new HashSet<>();return badges.add(value);}
    public Action action(){return action;}
    public void action(Icon icon,String text,Runnable onClick){action=new Action(icon,text,onClick);}
    public boolean flagOne(){return flagOne;}
    public void flagOne(boolean value){flagOne=value;}
    public boolean flagTwo(){return flagTwo;}
    public void flagTwo(boolean value){flagTwo=value;}
    public Map<String,Object> provide(){
        Map<String,Object> output=new LinkedHashMap<>();
        output.put("id",id);output.put("name",name());output.put("type",type);output.put("value",primitive(raw));output.put("default",primitive(initial));
        output.put("isDefault",isDefault());output.put("isHidden",hidden(false));if(icon!=null)output.put("icon",icon.ordinal());
        String descriptionKey=id+"Description",description=translate(descriptionKey);if(!description.equals(descriptionKey))output.put("description",description);
        List<Map<String,Object>> children=new ArrayList<>(children().size());for(Setting<?> child:children())children.add(child.provide());output.put("children",children);
        output.put("badges",badges==null||badges.isEmpty()?new ArrayList<>():new ArrayList<>(badges));
        if(action!=null){Map<String,Object> button=new LinkedHashMap<>();if(action.icon()!=null)button.put("icon",action.icon().ordinal());button.put("text",action.text());output.put("actionButton",button);}
        return output;
    }
    private static Object primitive(Object value){
        if(value==null)return "null";
        Class<?> type=value.getClass();return type==String.class||type==Boolean.class||type==Integer.class||type==Float.class||type==Double.class?value:value.toString();
    }
    @SuppressWarnings("unchecked") @Override public Setting<T> clone(){try{Setting<T> result=(Setting<T>)super.clone();result.listeners=new ArrayList<>();return result;}catch(CloneNotSupportedException error){throw new AssertionError(error);}}
}
