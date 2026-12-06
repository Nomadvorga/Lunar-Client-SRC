package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/** InventoryMod, C_03115, C_03114, SlotLocking and SlotBinding control flow. */
public final class InventoryMod {
    public static final String ID="INVENTORY_MOD";
    public static final int OFFHAND=999,MAIN_SLOTS=36,WITH_ARMOR=40;
    public final Options options;
    public final Options.Value<Boolean> dontResetCursor;
    public final Options.Value<Float> resetCursorTimeout;
    public final Locking locking;
    public final Binding binding;
    public final InventoryHud hud;
    public final InventorySearch search;
    private final LongSupplier wallClock,systemClock;
    private final List<LongSupplier> cursorProviders=new ArrayList<>();
    private long cursorLastClose;
    private boolean enabled;private Boolean enabledOverride;private final int version;private InventoryLifecycle lifecycle;private InventorySettings.Graph settings;
    public record ChildPersistenceFailure(String id,Exception error){}
    private final List<ChildPersistenceFailure> childPersistenceFailures=new ArrayList<>();
    public List<ChildPersistenceFailure> drainChildPersistenceFailures(){List<ChildPersistenceFailure> result=new ArrayList<>(childPersistenceFailures);childPersistenceFailures.clear();return result;}
    public InventoryMod(int version,LongSupplier wallClock,LongSupplier systemClock){
        this.version=version;this.wallClock=Objects.requireNonNull(wallClock);this.systemClock=Objects.requireNonNull(systemClock);
        locking=new Locking();binding=new Binding();
        hud=new InventoryHud(this,version);search=new InventorySearch(this,version,systemClock);
        search.theme.uiType(Options.UiType.DROPDOWN).icon(Options.Icon.PI_COLOR_PALETTE_STROKE);search.scale.uiType(Options.UiType.DROPDOWN).icon(Options.Icon.PI_MAXIMIZE_LINE_ARROW_STROKE);
        options=new Options();dontResetCursor=options.bool("dontResetCursor",false);resetCursorTimeout=options.decimal("resetCursorTimeout",0.3F,0.1F,5.0F);
        cursorProviders.add(this::cursorTimeout);
    }
    public InventoryMod(int version){this(version,System::currentTimeMillis,System::currentTimeMillis);}
    private long cursorTimeout(){return !enabled()?0L:!dontResetCursor.get()?0L:(long)(resetCursorTimeout.get()*1000.0F);}
    public boolean enabled(){return lifecycle!=null&&lifecycle.started()?lifecycle.root().enabled():enabledOverride==null?enabled:enabledOverride;}
    public boolean rawEnabled(){return enabled;}Boolean enabledOverride(){return enabledOverride;}
    public void setEnabled(boolean enabled){if(this.enabled!=enabled){this.enabled=enabled;childChanged(ID);}}
    public void overrideEnabled(Boolean enabled){enabledOverride=enabled;if(lifecycle!=null)lifecycle.refreshEnabled();}
    /** Explicit manager initialization keeps construction/configuration separate,
     * as C_04270.m_24079 followed by C_02811.m_13036 does in the source. */
    public InventoryLifecycle initialize(){return initialize(new InventoryLifecycle.Runtime(wallClock));}
    public InventoryLifecycle initialize(InventoryLifecycle.Runtime runtime){if(lifecycle!=null)throw new IllegalStateException("Inventory runtime already attached");lifecycle=new InventoryLifecycle(this,runtime,version);lifecycle.initialize();return lifecycle;}
    public InventoryLifecycle lifecycle(){return lifecycle;}
    public InventorySettingsScreen settingsScreen(InventoryControls.Context context){if(lifecycle==null||!lifecycle.started())throw new IllegalStateException("Initialize Inventory before opening settings");return new InventorySettingsScreen(this,context);}
    void childChanged(String id){if(lifecycle!=null)lifecycle.rawChanged(id);}
    boolean childEnabled(String id,boolean raw){return lifecycle!=null&&lifecycle.started()?lifecycle.child(id).enabled():enabled()&&raw;}
    List<LongSupplier> cursorProviders(){return cursorProviders;}
    public List<String> children(){return List.of("SLOT_LOCKING","SLOT_BINDING","INVENTORY_HUD","INVENTORY_SEARCH");}
    public record UiOption(String id,String parent,boolean hidden){}
    public InventorySettings.Graph settings(){if(settings==null)settings=InventorySettings.owner(this);return settings;}
    public List<UiOption> uiOptions(){return settings().uiOptions();}
    public void registerCursorTimeout(LongSupplier provider){cursorProviders.add(Objects.requireNonNull(provider));if(lifecycle!=null)lifecycle.addCursorProvider(provider);}
    public void onC04410(){cursorLastClose=wallClock.getAsLong();}
    public boolean preserveCursor(){if(lifecycle!=null)return lifecycle.runtime().preserveCursor();long max=cursorProviders.stream().mapToLong(LongSupplier::getAsLong).max().orElse(0L);return max!=0L&&wallClock.getAsLong()-cursorLastClose<=max;}

    public interface Item {boolean empty();int count();String displayName();List<String> tooltip();}
    public enum ScreenKind { CONTAINER, PLAYER_INVENTORY, CREATIVE }
    public record Slot(int nativeIndex,int x,int y,Item item){}
    public record Container(ScreenKind kind,int guiLeft,int guiTop,List<Slot> slots,int hoveredIndex){
        public Container{Objects.requireNonNull(kind);slots=List.copyOf(slots);}
    }
    /** Inputs correspond to actual native/provider reads; no logical-slot policy is delegated. */
    public record Context(int version,boolean playerPresent,boolean creative,boolean onSkyblock,
                          boolean storageOverlayOpen,boolean protectedDropContext,
                          Container currentOrRewind,Container current,List<Item> mainInventory,Item held){
        public Context{mainInventory=mainInventory==null?null:Collections.unmodifiableList(new ArrayList<>(mainInventory));}
    }
    public record Point(int x,int y){}
    public enum ClickType { PICKUP, QUICK_MOVE, SWAP, CLONE, THROW, QUICK_CRAFT, PICKUP_ALL }
    public static final class Click {
        public final Container container;public int slotId,button;public ClickType type;public boolean cancelled;
        public Click(Container c,int slotId,int button,ClickType type,boolean cancelled){container=Objects.requireNonNull(c);this.slotId=slotId;this.button=button;this.type=Objects.requireNonNull(type);this.cancelled=cancelled;}
    }
    public static int logicalSlot(Container c,int nativeIndex,int version){int n=c.slots().size()-nativeIndex-1;if(version>=5&&c.kind()==ScreenKind.PLAYER_INVENTORY&&--n<0)return OFFHAND;return n;}
    public static int hovered(Context c){Container s=c.currentOrRewind();return s==null||s.hoveredIndex()<0?-1:logicalSlot(s,s.hoveredIndex(),c.version());}
    public static int nativeSlot(Container c,int logical,int version){if(logical==OFFHAND)return 45;if(version>=5&&c.kind()==ScreenKind.PLAYER_INVENTORY)logical++;return c.slots().size()-logical-1;}
    public static boolean valid(Context c,int logical){Container s=c.currentOrRewind();if(s==null||s.kind()==ScreenKind.CREATIVE)return false;return s.kind()==ScreenKind.PLAYER_INVENTORY?logical>=0&&(logical<WITH_ARMOR||logical==OFFHAND):logical>=0&&logical<MAIN_SLOTS;}
    public static Point position(Context c,int logical){Container s=c.currentOrRewind();if(s==null)return null;int i;if(s.kind()==ScreenKind.PLAYER_INVENTORY&&c.version()>=5&&logical==OFFHAND)i=45;else{if(s.kind()==ScreenKind.PLAYER_INVENTORY&&c.version()>=5)logical++;i=s.slots().size()-logical-1;}if(i<0||i>=s.slots().size())return null;Slot slot=s.slots().get(i);return new Point(s.guiLeft()+slot.x(),s.guiTop()+slot.y());}
    public static int heldSlot(Context c){if(!c.playerPresent()||c.held()==null)return -1;int index=c.mainInventory().indexOf(c.held());return index>9?-1:9-index-1;}
    public static int itemSlot(Container s,Item item,int version){for(Slot slot:s.slots())if(slot.item().equals(item))return logicalSlot(s,slot.nativeIndex(),version);return -1;}
    public record ColorContext(float scaledWidth,float scaledHeight,LongSupplier sourceNanos){}
    public interface Canvas {
        void texture(String path,int x,int y,int width,int height,int argb);
        void line(float x1,float y1,float x2,float y2,float thickness,int argb);
    }
    public record Mouse(double x,double y,double guiScale,int scaleMultiplier,int scaledHeight){}
    private static int sample(Options.ColorValue color,ColorContext c){return color.sample(0,c.scaledWidth(),c.scaledHeight(),c.sourceNanos());}

    public final class Locking {
        public static final String ID="SLOT_LOCKING",ICON="assets/lunar/icons/cosmetics/padlock-32x32.png";
        public final Options options=new Options();
        public final Options.Value<Input.Binding> key=options.binding("slotLockingKeyBind",new Input.Binding(Input.Key.KEY_L),false);
        public final Options.Value<Boolean> skyblockOnly=options.bool("slotLockingSkyblockOnly",false);
        public final Options.ColorValue color=options.color("slotLockingColorOption",-13619152);
        private final Set<Integer> locked=new HashSet<>();
        private boolean enabled=true;private Input.Key previousKey;private long previousTime;
        public boolean enabled(){return childEnabled(ID,enabled);}
        public boolean rawEnabled(){return enabled;}
        private InventorySettings.Graph settings;
        public InventorySettings.Graph settings(){if(settings==null)settings=InventorySettings.locking(this);return settings;}
        public void setEnabled(boolean value){if(enabled!=value){enabled=value;if(lifecycle!=null&&lifecycle.started())childChanged(ID);else enabledChanged(value);}}
        void enabledChanged(boolean value){if(!value&&binding.lockBound.get())binding.lockBound.set(false);}
        public Set<Integer> locked(){return Collections.unmodifiableSet(locked);}
        public void setLocked(int id,boolean value){if(value)locked.add(id);else locked.remove(id);}
        public boolean locked(int id){return locked.contains(id);}
        public boolean allowed(Context c,boolean ignoreStorage){if(skyblockOnly.get()&&!c.onSkyblock())return false;if(!ignoreStorage&&c.version()>=1&&c.storageOverlayOpen())return false;return c.playerPresent()&&!c.creative();}
        public void onKey(Context c,Input.Key input,Input.Action action,int modifierMask){
            if(!enabled()||!allowed(c,true)||action!=Input.Action.DOWN)return;
            if(key.get().matches(input,modifierMask)){
                if(input==previousKey&&systemClock.getAsLong()-previousTime<50L)return;
                int slot=hovered(c);if(valid(c,slot))setLocked(slot,!locked(slot));
            }
            previousKey=input;previousTime=systemClock.getAsLong();
        }
        public void onClick(Context c,Click event){if(!enabled()||!allowed(c,false))return;int logical=logicalSlot(event.container,event.slotId,c.version());
            if(event.type==ClickType.SWAP){if(event.button==40&&locked(OFFHAND)){event.cancelled=true;return;}int hotbar=9-event.button-1;if(locked(hotbar)){event.cancelled=true;return;}}
            if(valid(c,logical)&&locked(logical))event.cancelled=true;
        }
        public boolean cancelDrop(Context c,Item item){if(!enabled()||c.protectedDropContext()||!allowed(c,false))return false;if(c.current()!=null){int slot=itemSlot(c.current(),item,c.version());return valid(c,slot)&&locked(slot);}int slot=heldSlot(c);return slot!=-1&&locked(slot);}
        public void renderContainer(Context c,Canvas out,ColorContext colors){if(!enabled()||!allowed(c,false)||c.current()==null)return;for(int id:locked)if(valid(c,id)){Point p=position(c,id);if(p!=null)out.texture(ICON,p.x()+10,p.y(),6,6,sample(color,colors));}}
        public void renderHotbar(Context c,Canvas out,ColorContext colors,int x,int y,boolean offhandRenderStateIsItem,boolean offhandEmpty){if(!enabled()||c.version()<=0||!allowed(c,true))return;
            for(int i=0;i<9;i++)if(locked(9-i-1))out.texture(ICON,x+3+i*20+10,y+3,6,6,sample(color,colors));
            if(c.version()>=5&&locked(OFFHAND)&&c.playerPresent()&&offhandRenderStateIsItem&&!offhandEmpty)out.texture(ICON,x-16,y+3,6,6,sample(color,colors));
        }
        public void load(Map<String,?> profile){Object opts=profile.get("options");options.loadFramework(opts instanceof Map<?,?> m?m:Map.of(),this::settings);loadPayload(profile);}
        private void loadPayload(Map<String,?> profile){Object input=profile.get("lockedSlots");if(input instanceof Collection<?> list){var parsed=new ArrayList<Integer>();try{for(Object v:list)parsed.add(Options.number(v).intValue());locked.addAll(parsed);}catch(IllegalArgumentException ignored){/* source swallows JsonSyntaxException */}}}
        public Map<String,Object> save(){var m=new LinkedHashMap<String,Object>();var o=options.saveFramework(settings());if(!o.isEmpty())m.put("options",o);savePayload(m);return m;}
        private void savePayload(Map<String,Object> target){target.put("lockedSlots",new ArrayList<>(locked));}
    }
    public final class Binding {
        public static final String ID="SLOT_BINDING",ICON="assets/lunar/icons/assets/link-24x24.png";
        public final Options options=new Options();
        public final Options.Value<Input.Binding> key=options.binding("slotBindingKeybind",new Input.Binding(Input.Key.KEY_L),false);
        public final Options.Value<Boolean> skyblockOnly=options.bool("slotBindingSkyBlockOnly",false);
        public final Options.Value<Boolean> lockBound=options.bool("slotBindingLockBound",true);
        public final Options.Value<Boolean> icons=options.bool("slotBindingIcons",true);
        public final Options.ColorValue iconColor=options.color("slotBindingIconColor",-13619152);
        private final Map<Integer,Integer> bindings=new HashMap<>();private int start;private boolean enabled=true;
        private Binding(){lockBound.listen(v->{if(v)locking.setEnabled(true);});}
        public boolean enabled(){return childEnabled(ID,enabled);}public boolean rawEnabled(){return enabled;}
        private InventorySettings.Graph settings;
        public InventorySettings.Graph settings(){if(settings==null)settings=InventorySettings.binding(this);return settings;}
        public void setEnabled(boolean enabled){if(this.enabled!=enabled){this.enabled=enabled;childChanged(ID);}}public int dragStart(){return start;}
        public Map<Integer,Integer> bindings(){return Collections.unmodifiableMap(bindings);}
        public boolean bound(int id){return bindings.containsKey(id)||bindings.containsValue(id);}
        public boolean allowed(Context c){return (!skyblockOnly.get()||c.onSkyblock())&&c.playerPresent()&&!c.creative();}
        public void onClick(Context c,Click event){if(!enabled()||skyblockOnly.get()&&!c.onSkyblock()||event.slotId<0)return;int a=logicalSlot(event.container,event.slotId,c.version()),b=bindings.getOrDefault(a,-1);
            if(b!=-1&&valid(c,a)&&valid(c,b)&&event.type==ClickType.QUICK_MOVE){event.type=ClickType.SWAP;event.button=9-Math.min(a,b)-1;event.slotId=nativeSlot(event.container,Math.max(a,b),c.version());event.cancelled=false;}
        }
        public void onKey(Context c,Input.Key input,Input.Action action){if(!enabled()||!allowed(c)||input!=key.get().key())return;
            if(action==Input.Action.DOWN){start=hovered(c);if(!valid(c,start))return;var removed=new HashSet<Integer>();bindings.forEach((a,b)->{if(a==start||b==start){removed.add(a);removed.add(b);}});bindings.entrySet().removeIf(e->e.getKey()==start||e.getValue()==start);for(int id:removed)if(!bound(id))locking.setLocked(id,false);
            }else{if(!valid(c,start))return;int end=hovered(c);if(!valid(c,end))return;if(end==start){for(var e:bindings.entrySet())if(end==e.getValue()){bindings.put(end,e.getKey());break;}return;}if(start<=8?end>8:end<=8){bindings.put(start,end);bindings.put(end,start);locking.setLocked(start,lockBound.get());locking.setLocked(end,lockBound.get());}}
        }
        public void render(Context c,Canvas out,ColorContext colors,Input.Physical physical,Mouse mouse){if(!enabled()||!allowed(c))return;
            if(icons.get()&&c.current()!=null){var ids=new HashSet<>(bindings.keySet());ids.addAll(bindings.values());for(int id:ids)if(valid(c,id)){Point p=position(c,id);if(p!=null)out.texture(ICON,p.x(),p.y(),6,6,sample(iconColor,colors));}}
            int offset=c.version()>=6?10:8;
            if(key.get().down(physical)&&valid(c,start)){Point p=position(c,start);if(p!=null){float x=(float)mouse.x()/(float)mouse.guiScale()*(float)mouse.scaleMultiplier(),y=(float)mouse.y()/(float)mouse.guiScale()*(float)mouse.scaleMultiplier();if(c.version()<=5)y=mouse.scaledHeight()-y;out.line(p.x()+offset,p.y()+offset,x,y,3.0F,-16711681);}}
            int hover=hovered(c);if(valid(c,hover)&&bound(hover)){var rendered=new HashSet<Set<Integer>>();for(var e:bindings.entrySet()){int a=e.getKey(),b=e.getValue();if(valid(c,a)&&valid(c,b)&&(a==hover||b==hover)){Set<Integer> pair=new HashSet<>(Arrays.asList(a,b));if(rendered.contains(pair))continue;Point p=position(c,a),q=position(c,b);if(p!=null&&q!=null){out.line(p.x()+offset,p.y()+offset,q.x()+offset,q.y()+offset,3.0F,-16711681);rendered.add(pair);}}}}
        }
        public void load(Map<String,?> profile){Object opts=profile.get("options");options.loadFramework(opts instanceof Map<?,?> m?m:Map.of(),this::settings);loadPayload(profile);}
        private void loadPayload(Map<String,?> profile){if(profile.get("bindings") instanceof Map<?,?> input){var parsed=new HashMap<Integer,Integer>();try{for(var e:input.entrySet()){int key=e.getKey() instanceof String s?Integer.parseInt(s):Options.number(e.getKey()).intValue();parsed.put(key,Options.number(e.getValue()).intValue());}bindings.putAll(parsed);}catch(IllegalArgumentException ignored){}}}
        public Map<String,Object> save(){var m=new LinkedHashMap<String,Object>();var o=options.saveFramework(settings());if(!o.isEmpty())m.put("options",o);savePayload(m);return m;}
        private void savePayload(Map<String,Object> target){var b=new HashMap<String,Integer>();bindings.forEach((k,v)->b.put(k.toString(),v));target.put("bindings",b);}
    }
    /** Framework dispatch priorities: lock100, binding99; binding may undo cancellation. */
    public void onClick(Context c,Click event){locking.onClick(c,event);binding.onClick(c,event);}
    public void onKey(Context c,Input.Key input,Input.Action action,int modifierMask){locking.onKey(c,input,action,modifierMask);binding.onKey(c,input,action);}
    public Map<String,Object> save(){
        if(lifecycle!=null&&lifecycle.started())return lifecycle.root().saveConfiguration();
        var out=new LinkedHashMap<String,Object>();if(enabled)out.put("enabled",true);var opts=options.saveFramework(settings());if(!opts.isEmpty())out.put("options",opts);
        saveChild(out,Locking.ID,()->{var l=new LinkedHashMap<>(locking.save());if(!locking.rawEnabled())l.put("enabled",false);return l;});
        saveChild(out,Binding.ID,()->{var b=new LinkedHashMap<>(binding.save());if(!binding.enabled)b.put("enabled",false);return b;});
        saveChild(out,InventoryHud.ID,()->{var h=new LinkedHashMap<String,Object>();if(hud.settings.enabled)h.put("enabled",true);var ho=hud.options.saveFramework(hud.settingGraph());if(!hud.scale.overridden()&&hud.settings.scale!=1.0F)ho.put("scale",hud.settings.scale);if(!ho.isEmpty())h.put("options",ho);h.putAll(hud.position.save(hud.settings));return h;});
        if(searchAvailable())saveChild(out,InventorySearch.ID,()->{var s=new LinkedHashMap<String,Object>();if(search.rawEnabled())s.put("enabled",true);var so=search.options.saveFramework(search.settingGraph());if(!so.isEmpty())s.put("options",so);return s;});
        return out;
    }
    public void load(Map<String,?> profile){
        if(lifecycle!=null&&lifecycle.started()){lifecycle.root().loadConfiguration(profile);return;}
        setEnabled(enabledValue(profile,false));options.loadFramework(map(profile.get("options")),this::settings);
        loadChild(Locking.ID,()->{Map<String,?> l=map(profile.get(Locking.ID));locking.setEnabled(enabledValue(l,true));locking.load(l);});
        loadChild(Binding.ID,()->{Map<String,?> b=map(profile.get(Binding.ID));binding.setEnabled(enabledValue(b,true));binding.load(b);});
        loadChild(InventoryHud.ID,()->{Map<String,?> h=map(profile.get(InventoryHud.ID));hud.setEnabled(enabledValue(h,false));Map<String,?> ho=map(h.get("options"));hud.options.loadFramework(ho,hud::settingGraph);hud.settings.scale=hud.scale.get();hud.position.load(hud.settings,h);});
        if(searchAvailable())loadChild(InventorySearch.ID,()->{Map<String,?> s=map(profile.get(InventorySearch.ID));search.setEnabled(enabledValue(s,false));search.options.loadFramework(map(s.get("options")),search::settingGraph);});
    }
    private boolean searchAvailable(){return lifecycle!=null&&lifecycle.child(InventorySearch.ID).criteria()!=null?lifecycle.child(InventorySearch.ID).criteria().available():version>=1;}
    void recordChildFailure(String id,Exception failure){childPersistenceFailures.add(new ChildPersistenceFailure(id,failure));}
    Options featureOptions(String id){return switch(id){case ID->options;case Locking.ID->locking.options;case Binding.ID->binding.options;case InventoryHud.ID->hud.options;case InventorySearch.ID->search.options;default->throw new IllegalArgumentException(id);};}
    void loadPayload(String id,Map<String,?> profile){switch(id){case Locking.ID->locking.loadPayload(profile);case Binding.ID->binding.loadPayload(profile);case InventoryHud.ID->{hud.settings.scale=hud.scale.get();hud.position.load(hud.settings,profile);}default->{}}}
    void savePayload(String id,Map<String,Object> profile){switch(id){case Locking.ID->locking.savePayload(profile);case Binding.ID->binding.savePayload(profile);case InventoryHud.ID->{if(!hud.scale.overridden()&&hud.settings.scale!=1F){Map<String,Object> options=new LinkedHashMap<>(map(profile.get("options")));options.put("scale",hud.settings.scale);profile.put("options",options);}profile.putAll(hud.position.save(hud.settings));}default->{}}}
    private void loadChild(String id,Runnable action){try{action.run();}catch(Exception error){childPersistenceFailures.add(new ChildPersistenceFailure(id,error));}}
    private void saveChild(Map<String,Object> target,String id,Supplier<Map<String,Object>> action){try{Map<String,Object> value=action.get();if(!value.isEmpty())target.put(id,value);}catch(Exception error){childPersistenceFailures.add(new ChildPersistenceFailure(id,error));}}
    private static boolean enabledValue(Map<String,?> profile,boolean defaults){return profile.get("enabled") instanceof Boolean b?b:defaults;}
    private static Map<String,?> map(Object value){if(!(value instanceof Map<?,?> m))return Map.of();var result=new LinkedHashMap<String,Object>();m.forEach((k,v)->result.put((String)k,v));return result;}
}
