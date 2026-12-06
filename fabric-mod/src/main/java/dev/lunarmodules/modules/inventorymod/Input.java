package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;

public final class Input {
    private Input(){}
    /** Exact symbolic key domain of C_00306. Native numeric mapping belongs to its backend. */
    public enum Key {
        KEY_NONE,KEY_0,KEY_1,KEY_2,KEY_3,KEY_4,KEY_5,KEY_6,KEY_7,KEY_8,KEY_9,
        KEY_A,KEY_B,KEY_C,KEY_D,KEY_E,KEY_F,KEY_G,KEY_H,KEY_I,KEY_J,KEY_K,KEY_L,KEY_M,KEY_N,KEY_O,KEY_P,KEY_Q,KEY_R,KEY_S,KEY_T,KEY_U,KEY_V,KEY_W,KEY_X,KEY_Y,KEY_Z,
        KEY_RSHIFT,KEY_LSHIFT,KEY_FUNCTION,KEY_LCONTROL,KEY_RCONTROL,KEY_LCOMMAND,KEY_RCOMMAND,KEY_LWINDOWS,KEY_RWINDOWS,KEY_CLEAR,KEY_LMENU,KEY_RMENU,KEY_RETURN,KEY_ESCAPE,KEY_GRAVE,KEY_TAB,KEY_UP,KEY_BACK,KEY_LEFT,KEY_RIGHT,KEY_HOME,KEY_PGUP,KEY_PGDOWN,KEY_PG,KEY_END,KEY_DELETE,
        KEY_F1,KEY_F2,KEY_F3,KEY_F4,KEY_F5,KEY_F6,KEY_F7,KEY_F8,KEY_F9,KEY_F10,KEY_F11,KEY_F12,KEY_DOWN,KEY_SPACE,
        KEY_MOUSE1,KEY_MOUSE2,KEY_MOUSE3,KEY_MOUSE4,KEY_MOUSE5,KEY_MOUSE6,KEY_MOUSE7,KEY_MOUSE8,KEY_MOUSE9,KEY_MOUSE10,KEY_MOUSE11,KEY_MOUSE12,KEY_MOUSE13,KEY_MOUSE14,KEY_MOUSE15,KEY_MOUSE16,
        KEY_MINUS,KEY_EQUALS,KEY_LBRACKET,KEY_RBRACKET,KEY_SEMICOLON,KEY_APOSTROPHE,KEY_BACKSLASH,KEY_COMMA,KEY_PERIOD,KEY_SLASH,KEY_MULTIPLY,KEY_CAPITAL,KEY_NUMLOCK,KEY_SCROLL,KEY_PRINTSC,
        KEY_NUMPAD7,KEY_NUMPAD8,KEY_NUMPAD9,KEY_SUBTRACT,KEY_NUMPAD4,KEY_NUMPAD5,KEY_NUMPAD6,KEY_ADD,KEY_NUMPAD1,KEY_NUMPAD2,KEY_NUMPAD3,KEY_NUMPAD0,KEY_DECIMAL,KEY_F13,KEY_F14,KEY_F15,KEY_F16,KEY_F17,KEY_F18,KEY_F19,KEY_NUMPADEQUALS,KEY_NUMPADENTER,KEY_DIVIDE,KEY_PAUSE,KEY_INSERT;
        public static Key fromMouse(int button){return valueOf("KEY_MOUSE"+(button+1));}
        public String displayName(){String result=name().contains("_")?name().split("_")[1]:name();result=result.replace("MENU","ALT");if(result.contains("META"))result=result.replace("META",System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")?"COMMAND":"WINDOWS");return result.toUpperCase(Locale.ROOT);}
    }
    public enum Action { DOWN, UP, REPEAT }
    public interface Physical {boolean down(Key key);boolean control();}
    /** Raw screen and physical-key reads for the Inventory projection of C02690.
     * All concrete Inventory C02754 keys have owner=null, screen gate=true,
     * and the C02695 suppression flag=false. No foreign key registry is built. */
    public interface DispatchHost extends Physical {boolean screenPresent();}
    public static final class KeyDispatcher {
        private static final class Entry {final Options.Value<?> option;boolean down;long pressed;Entry(Options.Value<?> option){this.option=option;}}
        private final List<Entry> entries=new ArrayList<>();private final LongSupplier clock;
        private DispatchHost host=new DispatchHost(){public boolean screenPresent(){return false;}public boolean down(Key key){return false;}public boolean control(){return false;}};
        KeyDispatcher(LongSupplier clock){this.clock=clock;}
        public void host(DispatchHost host){this.host=Objects.requireNonNull(host);}
        void register(Options.Value<?> option){entries.add(new Entry(option));}
        private Input.Binding binding(Entry entry){return (Input.Binding)entry.option.get();}
        private boolean modifiers(Entry entry){return (!binding(entry).shift()||host.down(Key.KEY_LSHIFT))&&(!binding(entry).control()||host.control())&&(!binding(entry).alt()||host.down(Key.KEY_LMENU));}
        private boolean physical(Entry entry){return modifiers(entry)&&host.down(binding(entry).key());}
        public void keyboard(Key key,Action action){for(Entry entry:entries)dispatch(key,entry,action==Action.DOWN);}
        public void mouse(int button,Action action){if(button>=0)for(Entry entry:entries)dispatch(Key.fromMouse(button),entry,action==Action.DOWN);}
        private void dispatch(Key key,Entry entry,boolean press){if(binding(entry).key().equals(key)&&!host.screenPresent()){
            if(physical(entry)&&modifiers(entry)&&press){entry.pressed=clock.getAsLong();entry.down=true;entry.option.fireKeyPress();}
            else if(entry.down&&modifiers(entry)&&!press){entry.down=false;entry.option.fireKeyRelease(clock.getAsLong()-entry.pressed<=200);}
        }}
    }
    public enum KeySource { MINECRAFT,LUNAR }
    public record KeyClash(String id,KeySource source,Object keyObject){}
    public record KeyGroup(String key,boolean shift,boolean alt,boolean control){
        public KeyGroup(Binding binding){this(binding.key().name(),binding.shift(),binding.alt(),binding.control());}
        public KeyGroup(String key){this(key,false,false,false);}
    }
    /** Primitive reads for the concrete clash path. Replacement bindings and
     * excluded categories are data; their suppression policy is implemented here. */
    public interface NativeKey {
        Object object();String id();String label();Key key();String category();void clashes(Set<KeyClash> members);
    }
    public interface KeyHost {
        boolean clientLoaded();boolean gameSettingsPresent();
        /** Presence of C_02239.f_05789 specifically, rather than any game screen. */
        boolean clashScreenPresent();
        Iterable<? extends NativeKey> bindings();
        Collection<?> replacementBindings();
        boolean clientServicesPresent();boolean featureManagerPresent();Collection<String> excludedCategories();
        void refreshMappings();
    }
    /** C_04834.m_26251/56/57 local registry, shared by one framework Runtime.
     * The integration supplies availability, current-screen state and external
     * Minecraft bindings; membership is not inferred by a UI control. */
    public static final class KeyClashes {
        private record Entry(KeyClash member,Supplier<Binding> binding,Supplier<String> label,BooleanSupplier tracked,BooleanSupplier eligible,Consumer<Set<KeyClash>> publish){}
        private final Map<KeyGroup,Set<KeyClash>> groups=new HashMap<>();private final Map<Object,KeyGroup> previous=new HashMap<>();private final Map<String,String> labels=new HashMap<>();
        private final Map<Object,Entry> lunar=new HashMap<>(),known=new HashMap<>();private final List<Entry> minecraft=new ArrayList<>();
        private final BooleanSupplier available,screenPresent;private final Runnable afterFullRefresh;
        private final KeyHost host;
        public KeyClashes(){this(()->true,()->false,()->{});}
        /** Low-level, precomposed environment contract retained for existing callers. */
        public KeyClashes(BooleanSupplier available,BooleanSupplier screenPresent,Runnable afterFullRefresh){this.available=Objects.requireNonNull(available);this.screenPresent=Objects.requireNonNull(screenPresent);this.afterFullRefresh=Objects.requireNonNull(afterFullRefresh);host=null;}
        public KeyClashes(KeyHost host){this.host=Objects.requireNonNull(host);available=()->host.clientLoaded()&&host.gameSettingsPresent();screenPresent=host::clashScreenPresent;afterFullRefresh=host::refreshMappings;}
        public boolean screenPresent(){return screenPresent.getAsBoolean();}public Map<String,String> labels(){return labels;}
        public void register(Options.Value<?> option,BooleanSupplier ownerEnabled,Supplier<String> label){
            if(!(option.defaults() instanceof Binding))throw new IllegalArgumentException("Binding option required");option.keyRegistry(this);
            Entry entry=new Entry(new KeyClash(option.id(),KeySource.LUNAR,option),()->(Binding)option.get(),label,option::trackKeyConflicts,()->ownerEnabled.getAsBoolean()&&!option.hidden(),option::keyClashes);lunar.put(option,entry);known.put(option,entry);
        }
        public void registerExternal(KeyClash member,Supplier<Binding> binding,Supplier<String> label,BooleanSupplier tracked,Consumer<Set<KeyClash>> publish){
            if(member.source()!=KeySource.MINECRAFT)throw new IllegalArgumentException("Minecraft source required");Entry entry=new Entry(member,binding,label,tracked,()->true,publish);minecraft.add(entry);known.put(member.keyObject(),entry);
        }
        public void unregister(Options.Value<?> option){lunar.remove(option);}
        private KeyGroup group(Entry entry){if(entry.member.source()==KeySource.LUNAR)return new KeyGroup(entry.binding.get().key().name(),entry.binding.get().shift(),entry.binding.get().alt(),entry.binding.get().control());return new KeyGroup(entry.binding.get());}
        private Entry nativeEntry(NativeKey key){Object object=key.object();Entry entry=new Entry(new KeyClash(key.id(),KeySource.MINECRAFT,object),()->new Binding(key.key()),key::label,()->!host.replacementBindings().contains(object)&&(!host.clientServicesPresent()||!host.featureManagerPresent()||!host.excludedCategories().contains(key.category())),()->true,members->{if(!host.replacementBindings().contains(object))key.clashes(members);});known.put(object,entry);return entry;}
        public void refresh(){refresh(null);}
        public void refresh(Object changed){
            if(!available.getAsBoolean())return;
            if(!groups.isEmpty()&&changed!=null){if(host!=null&&changed instanceof NativeKey key){KeyGroup group=new KeyGroup(key.key().name());publish(group,nativeEntry(key));}else{Entry entry=known.get(changed);if(entry!=null&&(entry.member.source()==KeySource.MINECRAFT||entry.eligible.getAsBoolean()))publish(group(entry),entry);}}
            else{
                List<Object> removed=new ArrayList<>(previous.keySet());
                for(Entry entry:lunar.values())if(entry.tracked.getAsBoolean()&&entry.eligible.getAsBoolean()){publish(group(entry),entry);removed.remove(entry.member.keyObject());}
                for(Entry entry:minecraft){publish(new KeyGroup(entry.binding.get()),entry);removed.remove(entry.member.keyObject());}
                if(host!=null)for(NativeKey key:host.bindings()){KeyGroup group=new KeyGroup(key.key().name());Entry entry=nativeEntry(key);publish(group,entry);removed.remove(entry.member.keyObject());}
                for(Object object:removed){Entry entry=known.get(object);if(entry!=null)publish(new KeyGroup(Key.KEY_NONE.name()),entry);}
                afterFullRefresh.run();
            }
        }
        private void publish(KeyGroup group,Entry entry){
            KeyClash member=entry.member;labels.put(member.id(),entry.label.get());Object object=member.keyObject();
            if(previous.containsKey(object)){KeyGroup before=previous.get(object);if(before==group)return;Set<KeyClash> old=groups.get(before);if(old!=null)old.removeIf(value->value.id().equals(member.id()));}
            Set<KeyClash> next;if(!group.key().equals(Key.KEY_NONE.name())&&entry.tracked.getAsBoolean()){groups.putIfAbsent(group,new HashSet<>());next=groups.get(group);next.add(member);}else next=Collections.emptySet();
            previous.put(object,group);entry.publish.accept(next);
        }
        /** Preserve source iteration, repeated size reads and trailing separator
         * when an excluded self entry is encountered last. */
        public static String formatLabels(Collection<KeyClash> members,String excludedId,Map<String,String> labels){
            if(members.isEmpty())return "";StringBuilder result=new StringBuilder();int index=0;for(KeyClash member:members){if(member.id().equals(excludedId))index++;else{result.append(labels.getOrDefault(member.id(),member.id()));if(index!=members.size()-1)result.append(", ");index++;}}return result.toString();
        }
    }
    public record Binding(boolean alt,boolean shift,boolean control,Key key) {
        public Binding{Objects.requireNonNull(key);}
        public Binding(Key key){this(false,false,false,key);}
        public boolean hasModifiers(){return alt||shift||control;}
        public boolean matches(Key key,int mask){return this.key==key&&shift==((mask&1)!=0)&&control==((mask&2)!=0)&&alt==((mask&4)!=0);}
        public boolean down(Physical p){return (!shift||p.down(Key.KEY_LSHIFT))&&(!control||p.control())&&(!alt||p.down(Key.KEY_LMENU))&&p.down(key);}
        public static Binding decode(Object o){if(!(o instanceof Map<?,?> m))throw new IllegalArgumentException("Binding object required");boolean alt=flag(m,"alt"),shift=flag(m,"shift"),control=flag(m,"control");Object v=m.get("value");Key key;
            if(v instanceof String s)key=Key.valueOf(s);else throw new IllegalArgumentException("key value required");
            return new Binding(alt,shift,control,key);}
        private static boolean flag(Map<?,?> m,String k){return m.get(k)!=null&&Options.booleanValue(m.get(k));}
        public Map<String,Object> encode(){var out=new LinkedHashMap<String,Object>();if(alt)out.put("alt",true);if(shift)out.put("shift",true);if(control)out.put("control",true);out.put("value",key.name());return out;}
    }
}
