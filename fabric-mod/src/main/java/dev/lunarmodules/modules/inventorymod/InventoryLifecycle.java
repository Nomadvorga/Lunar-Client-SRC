package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.*;

/** Inventory-owned C_04305/C_04291 activation and C_02811 switch registration. */
public final class InventoryLifecycle {
    public enum Stage { CONSTRUCTOR,INITIALIZED,OPTIONS_INITIALIZED,CHILDREN_INITIALIZED,LOADING_CONFIG,LOADED_CONFIG,COMPLETE }
    public static final InventoryTraits.Registry REGISTRY=new InventoryTraits.Registry();
    private static final InventoryTraits.Key<Object> HUD_RENDERER=REGISTRY.register("hud_renderer"),STAFF=REGISTRY.register("staff_mod"),ICHOR_KEY=REGISTRY.register("feature_ichor_keybind"),INTERCEPT=REGISTRY.register("feature_intercept");
    public static final InventoryTraits.Key<List<Node>> CHILDREN=REGISTRY.register("feature_children");
    private static final InventoryTraits.Key<InventoryConfiguration> ENABLED=REGISTRY.register("feature_enabled");
    public static final InventoryTraits.Key<Stage> STAGE=REGISTRY.register("feature_load_state");
    private static final InventoryTraits.Key<Object> INDEX=REGISTRY.register("feature_index"),PANEL=REGISTRY.register("feature_panel"),PAGE=REGISTRY.register("feature_page"),EVENTS=REGISTRY.register("feature_events");
    public static final InventoryTraits.Key<Details> DETAILS=REGISTRY.register("feature_details");
    public static final InventoryTraits.Key<OptionsAttachment> OPTIONS=REGISTRY.register("feature_options");
    private static final InventoryTraits.Key<Object> DISPLAY=REGISTRY.register("feature_display"),CHILD=REGISTRY.register("feature_child",rules->rules.removes(DISPLAY,ICHOR_KEY)),LABEL=REGISTRY.register("feature_label",rules->rules.requires(CHILD));
    public static final InventoryTraits.Key<Criteria> SUPPORT=REGISTRY.register("feature_support");
    public static final InventoryTraits.Key<Dynamic> DYNAMIC=REGISTRY.register("feature_dynamic");
    public final class OptionsAttachment implements InventoryConfiguration {
        private final Node node;
        private InventorySettings.Graph graph;
          private OptionsAttachment(Node node){this.node=node;Options options=owner.featureOptions(node.id);options.initializeFrameworkStorage(runtime.metadataExport);options.broadcaster((setting,value)->runtime.broadcast.option(node.id,setting.id(),value));}
        public InventorySettings.Graph graph(){return graph;}
        public int priority(){return 200;}
        public void load(Map<String,?> input){Object options=input.get("options");if(options!=null&&!(options instanceof Map<?,?>))throw new IllegalArgumentException("Options object required");owner.featureOptions(node.id).loadFramework(options instanceof Map<?,?> map?map:Map.of(),()->graph);}
        public void save(Map<String,Object> output){Map<String,Object> options=owner.featureOptions(node.id).saveFramework(graph);if(!options.isEmpty())output.put("options",options);}
    }
    public interface Labels {String feature(String id,String key);String setting(String id);}
    /** Raw integration effects only; reason selection and callback cuts are local. */
    public interface Broadcast {
        default void feature(String ownerId,boolean value){}
        default void option(String ownerId,String settingId,Object value){}
    }
    public final class Details {
        private final String id;private final Set<String> aliases=new HashSet<>();
        private Details(String id){this.id=id;}public String languagePath(){return "features."+id+".details";}public String name(){return runtime.labels.feature(id,"name");}public String description(){return runtime.labels.feature(id,"description");}public Set<String> aliases(){return aliases;}
    }
    private record Handler<T>(Class<T> type,Consumer<T> consumer,int priority){
        void bind(SearchEvents bus){bus.on(type,consumer,priority);}void unbind(SearchEvents bus){bus.off(type,consumer);}
    }
    public static final class Runtime {
        public final SearchEvents events=new SearchEvents();
        private final Cursor cursor;private final Input.KeyClashes keyClashes;private final Input.KeyDispatcher keyDispatcher;private final InventoryObservation.Cell<Boolean> onSkyblock=new InventoryObservation.Cell<>(false);private final InventoryObservation.Cell<Object> server=new InventoryObservation.Cell<>(null);
        private final List<InventoryLifecycle> owners=new ArrayList<>();
        private Labels labels=new Labels(){public String feature(String id,String key){return key;}public String setting(String id){return id;}};
        private boolean metadataExport,development;
        private Broadcast broadcast=new Broadcast(){};private final List<Throwable> broadcastFailures=new ArrayList<>();
        private Supplier<InventoryTraits> traits=InventoryTraits::new;
        private InventoryPolicy.Host policy=InventoryPolicy.DISCONNECTED;
        private Supplier<Supplier<String>> criteriaServer=()->null;
        private final InventoryMetadata metadata=new InventoryMetadata(()->owners.stream().map(life->life.root).toList());
        public Runtime(LongSupplier wallClock){this(wallClock,new Input.KeyClashes(()->false,()->false,()->{}));}
        public Runtime(LongSupplier wallClock,Input.KeyClashes keyClashes){this.keyClashes=Objects.requireNonNull(keyClashes);cursor=new Cursor(events,Objects.requireNonNull(wallClock));cursor.initialize();keyDispatcher=new Input.KeyDispatcher(wallClock);events.on(InventoryEvents.C04452.class,event->keyDispatcher.keyboard(event.key(),event.action()));events.on(InventoryEvents.C04449.class,event->keyDispatcher.mouse(event.button(),event.action()));events.on(InventoryEvents.C04398.class,event->{Supplier<String> data=criteriaServer.get();if(data!=null)applyCriteria(data.get());});events.on(InventoryEvents.C04380.class,event->clearCriteria());events.on(InventoryEvents.C04386.class,event->{if(event.channel().toLowerCase().contains("brand")){Supplier<String> data=criteriaServer.get();applyCriteria(data==null?null:data.get());}});}
        public Input.KeyDispatcher keyDispatcher(){return keyDispatcher;}
        public void policyHost(InventoryPolicy.Host host){policy=Objects.requireNonNull(host);}
        /** Supplier of nullable server data, then its IP read, at dispatch time. */
        public void criteriaServer(Supplier<Supplier<String>> source){criteriaServer=Objects.requireNonNull(source);}
        public InventoryMetadata metadataAliases(){return metadata;}
        public void modSettings(Map<String,?> input,Predicate<String> predicate){metadata.apply(input,predicate);}
        public void modSettingsJson(String input,Predicate<String> predicate){modSettings(InventoryMetadata.object(ItemJson.parse(input)),predicate);}
        public Input.KeyClashes keyClashes(){return keyClashes;}
        public void labels(Labels value){labels=Objects.requireNonNull(value);}
        public void broadcaster(Broadcast value){broadcast=Objects.requireNonNull(value);}
        /** Set before InventoryMod.initialize(runtime); every node gets a fresh
         * store. An exact fastutil adapter can be provided through Backend. */
        public void traits(Supplier<InventoryTraits> factory){traits=Objects.requireNonNull(factory);}
        private void broadcast(Node node,boolean value){try{broadcast.feature(node.id,value);}catch(Throwable failure){broadcastFailures.add(failure);}}
        public List<Throwable> drainBroadcastFailures(){List<Throwable> result=new ArrayList<>(broadcastFailures);broadcastFailures.clear();return result;}
        /** C_02696 invokes each root; C_04281 itself walks children, options, self. */
        public void applyCriteria(String context){for(InventoryLifecycle life:owners)life.root.applyCriteria(context);}
        public void clearCriteria(){for(InventoryLifecycle life:owners)life.root.clearCriteria();}
        public void environment(boolean metadataExport,boolean development){this.metadataExport=metadataExport;this.development=development;}
        /** The server predicate is an observed input; the dependent option and
         * subscription changes are evaluated locally. */
        public void onSkyblock(boolean value){onSkyblock.set(value);}
        public boolean onSkyblock(){return onSkyblock.get();}
        /** C_01814.m_08067: publish identity to observers without a join traversal. */
        public void server(Object value){server.set(value);}public Object server(){return server.get();}
        public void joinServer(Object value){server.set(value);if(value!=null)for(InventoryLifecycle life:owners)life.root.serverJoined(value);}
        public void leaveServer(){Object previous=server.get();if(previous!=null){server.set(null);for(InventoryLifecycle life:owners)life.root.serverLeft(previous);clearServerOverrides();}}
        /** C_01814.m_08063 clears each owner and its children before a separate
         * enabled-state pass. A callback failure keeps the reached mutations. */
        public void clearServerOverrides(){for(InventoryLifecycle life:owners){life.root.clearServerOverrides();life.root.walkChildren(Node::clearServerOverrides);}for(InventoryLifecycle life:owners)life.refreshEnabled();}
        public int cursorReferences(){return cursor.references();}
        public boolean preserveCursor(){return cursor.enabled()&&cursor.preserve();}
    }
    /** C_02658 references and observed predicate with source publication cuts. */
    public static class Dependency {
        private final SearchEvents bus;private final Map<Class<?>,Handler<?>> handlers=new HashMap<>();private final Set<Dependency> dependencies=new HashSet<>();
        private int references;private boolean enabled,initialized;private InventoryObservation.Tracker observation;
        public Dependency(SearchEvents bus){this.bus=Objects.requireNonNull(bus);}
        public final int references(){return references;}public final boolean enabled(){return enabled;}
        public final <T> void handle(Class<T> type,Consumer<T> consumer,int priority){handlers.put(type,new Handler<>(type,consumer,priority));}
        public final void dependency(Dependency value){if(initialized)throw new IllegalStateException("Dependency must be added before initialization");dependencies.add(value);}
        protected boolean eligible(){return true;}
        protected void onEnable(){}protected void onDisable(){}
        public final void initialize(){if(!initialized){initialized=true;observation=new InventoryObservation.Tracker(this::refresh);refresh();}}
        public final void refresh(){if(observation==null)return;boolean next=observation.evaluate(()->references!=0&&eligible());if(next!=enabled){if(next){for(Handler<?> handler:handlers.values())handler.bind(bus);dependencies.forEach(Dependency::retain);enabled=true;onEnable();}else{onDisable();enabled=false;dependencies.forEach(Dependency::release);for(Handler<?> handler:handlers.values())handler.unbind(bus);}}}
        public final void retain(){if(++references==1&&observation!=null)refresh();}
        public final void release(){if(--references==0&&observation!=null)refresh();}
    }
    private static final class Cursor extends Dependency {
        private final LongSupplier clock;private final List<LongSupplier> providers=new ArrayList<>();private long lastClose;
        Cursor(SearchEvents events,LongSupplier clock){super(events);this.clock=clock;handle(InventoryEvents.C04410.class,event->lastClose=clock.getAsLong(),100);}
        boolean preserve(){long maximum=providers.stream().mapToLong(LongSupplier::getAsLong).max().orElse(0L);return maximum!=0L&&clock.getAsLong()-lastClose<=maximum;}
    }
    /** C_04282 uses reference identity for the optional server criterion. */
    public static final class Criteria {
        private final boolean available;private final Object server;private boolean flipped;
        public Criteria(boolean available,Object server){this.available=available;this.server=server;}
        public boolean available(){return available;}public boolean hasServer(){return server!=null;}public boolean accepts(Object value){return server==value;}public boolean flipped(){return flipped;}public void flipped(boolean value){flipped=value;}
        /** C_04303.build short-circuits module checks after version exclusion. */
        public static Criteria build(boolean versionAllowed,boolean export,boolean development,Object server,String[] modules,boolean wanted,Predicate<String> hasModule){if(export)return new Criteria(true,null);if(development)return new Criteria(true,server);boolean available=versionAllowed;if(available&&modules!=null&&modules.length>0){available=false;for(String module:modules)if(wanted==hasModule.test(module)){available=true;break;}}return new Criteria(available,server);}
        public static Builder builder(int version){return new Builder(version);}
        public static final class Builder {
            private final int version;private boolean allowed=true,wanted;private String[] modules;private Object server;
            private Builder(int version){this.version=version;}
            public Builder includeVersions(int... versions){allowed=false;for(int value:versions)if(value==version){allowed=true;break;}return this;}
            public Builder excludeVersions(int... versions){allowed=true;for(int value:versions)if(value==version){allowed=false;break;}return this;}
            public Builder modules(boolean wanted,String... values){if(modules!=null)throw new UnsupportedOperationException("You are only allowed to set modules once!");this.wanted=wanted;modules=values;return this;}
            public Builder server(Object value){if(server!=null)throw new UnsupportedOperationException("You are only allowed to set a single server!");server=value;return this;}
            public Criteria build(boolean export,boolean development,Predicate<String> hasModule){return Criteria.build(allowed,export,development,server,modules,wanted,hasModule);}
        }
    }
    /** C_04347 capability; renderer code must test it only when present. */
    public interface Dynamic {boolean eligible();}
    public final class Node {
        private final Object owner;private final String id;private final Node parent;private final BooleanSupplier raw;private final Supplier<Boolean> override;private final Consumer<Boolean> changed;
        private final Map<Class<?>,Handler<?>> handlers=new HashMap<>();private final Set<Dependency> dependencies=new HashSet<>();
        private final List<Node> children=new ArrayList<>(),routed=new ArrayList<>();private final List<Runnable> enables=new ArrayList<>(),disables=new ArrayList<>(),firsts=new ArrayList<>();
         private BooleanSupplier gate;private InventoryObservation.Tracker gateObservation;private boolean allowed;private boolean requested,active,first,switched,effective,complete,registered;private Boolean overrideOriginal;private EnumMap<InventoryOverrides.Reason,InventoryOverrides.Slot<Boolean>> overrides;
        private final InventoryTraits traits=runtime.traits.get();private final List<Stage> stages=new ArrayList<>(List.of(Stage.CONSTRUCTOR));private Supplier<InventorySettings.Graph> discover;private InventorySettings.Graph graph;private boolean expanded;
        private final List<Node> discoveredChildren=new ArrayList<>();private final List<String> searchNames=new ArrayList<>(),searchOptions=new ArrayList<>();private int optionChanges;
        private Node(Object owner,String id,Node parent,BooleanSupplier raw,Supplier<Boolean> override,Consumer<Boolean> changed){this.owner=owner;this.id=id;this.parent=parent;this.raw=raw;this.override=override;this.changed=changed;traits.put(STAGE,Stage.CONSTRUCTOR);traits.put(ENABLED,new InventoryConfiguration(){public int priority(){return 100;}public void load(Map<String,?> input){setSwitch(input.get("enabled") instanceof Boolean value?value:defaultSwitch());}public void save(Map<String,Object> output){if(raw.getAsBoolean()!=defaultSwitch())output.put("enabled",raw.getAsBoolean());}});traits.put(INTERCEPT,new Object());traits.put(INDEX,new Object());traits.put(PANEL,new Object());traits.put(DISPLAY,new Object());if(parent!=null)traits.put(CHILD,parent);}
        public Object owner(){return owner;}public String id(){return id;}public boolean enabled(){return effective;}public boolean active(){return active;}public boolean requested(){return requested;}public boolean switched(){return switched;}public boolean complete(){return complete;}
        public List<Node> children(){return Collections.unmodifiableList(children);}
        public boolean rawSwitch(){return raw.getAsBoolean();}public boolean defaultSwitch(){return this==locking||this==binding;}
        public boolean expanded(){return expanded;}public void expanded(boolean value){expanded=value;}
        public void setSwitch(boolean value){if(this==root)InventoryLifecycle.this.owner.setEnabled(value);else if(this==locking)InventoryLifecycle.this.owner.locking.setEnabled(value);else if(this==binding)InventoryLifecycle.this.owner.binding.setEnabled(value);else if(this==hud)InventoryLifecycle.this.owner.hud.setEnabled(value);else if(this==search)InventoryLifecycle.this.owner.search.setEnabled(value);}
        public InventoryTraits traits(){return traits;}public Stage stage(){return traits.get(STAGE);}public List<Stage> stages(){return List.copyOf(stages);}public Details details(){return traits.get(DETAILS);}public InventorySettings.Graph settings(){return graph;}public boolean optionsPublished(){return traits.contains(OPTIONS);}public boolean childrenPublished(){return traits.contains(CHILDREN);}public int optionChanges(){return optionChanges;}
        public List<String> searchNames(){return searchNames;}public List<String> searchOptions(){return searchOptions;}
        private void stage(Stage value){traits.ifPresent(STAGE,key->value);stages.add(value);}
        private void initializeFeature(){
            traits.ifAbsent(DETAILS,key->new Details(id));stage(Stage.INITIALIZED);OptionsAttachment manager=traits.ifAbsent(OPTIONS,key->new OptionsAttachment(this));graph=discover.get();graph.environment(id,runtime.development,runtime.metadataExport,traits.values());manager.graph=graph;if(graph.roots().isEmpty())traits.remove(OPTIONS);stage(Stage.OPTIONS_INITIALIZED);refreshSearch();
            if(!discoveredChildren.isEmpty()){traits.ifAbsent(CHILDREN,key->new ChildAttachment(this));Criteria criteria=criteria();if(criteria==null||criteria.available()){children.clear();for(Node child:discoveredChildren)if(child.criteria()==null||child.criteria().available()){children.add(child);child.initializeFeature();}}stage(Stage.CHILDREN_INITIALIZED);}else traits.remove(CHILDREN);
            for(Options.Setting setting:graph.all()){if(setting instanceof Options.Value<?> value){value.listenLater(next->{optionChanges++;recordConfiguration();});if(value.defaults() instanceof Input.Binding){value.onKeyPress(()->recordKey(value,true,false));value.onKeyRelease(shortRelease->recordKey(value,false,shortRelease));}}else if(setting instanceof Options.ColorValue color)color.listenLater(next->{optionChanges++;recordConfiguration();});}
        }
        private Map<String,Object> recordingSnapshot(){Map<String,Object> snapshot=saveConfiguration();snapshot.put("version",InventoryMetadata.VERSION);return snapshot;}
        private void recordConfiguration(){if(runtime.policy.clientPresent()){InventoryPolicy.Recorder recorder=runtime.policy.recorder();if(recorder.recording()){Map<String,Object> snapshot=recordingSnapshot();recorder.session().configurations().put(id,snapshot);}}}
        private void recordKey(Options.Value<?> key,boolean press,boolean shortRelease){InventoryPolicy.Recorder recorder=runtime.policy.recorder();if(recorder.recording()){recordingSnapshot();try{recorder.session().keyActions().append(new InventoryPolicy.KeyAction(id,key.id(),press,shortRelease),recorder.session().tick());}catch(Exception failure){throw new RuntimeException(failure);}}}
        public void refreshSearch(){if(searchNames.isEmpty()){Set<String> names=new HashSet<>(),options=new HashSet<>();Details details=details();if(details!=null){String name=details.name();names.add(InventoryControls.normalize(name));for(String word:name.split(" "))names.add(InventoryControls.normalize(word));for(String alias:details.aliases())for(String word:alias.split(" "))names.add(InventoryControls.normalize(word));}names.add(InventoryControls.normalize(id));if(optionsPublished()&&graph!=null)for(Options.Setting setting:graph.all())for(String word:runtime.labels.setting(setting.id()).split(" "))options.add(InventoryControls.normalize(word));if(childrenPublished())for(Node child:children){child.refreshSearch();names.addAll(child.searchNames);options.addAll(child.searchOptions);}searchNames.addAll(names);searchOptions.addAll(options);}}
        public boolean search(String query,boolean includeOptions){for(String word:searchNames)if(word.startsWith(query))return true;if(includeOptions)for(String word:searchOptions)if(word.startsWith(query))return true;return false;}
        /** Replacing a live registration leaves the old live consumer installed,
         * exactly as C_04291's map.put followed by registration does. */
        public <T> void handle(Class<T> type,Consumer<T> consumer,int priority){traits.ifAbsent(EVENTS,key->this);Handler<T> value=new Handler<>(type,consumer,priority);handlers.put(type,value);if(active)value.bind(runtime.events);}
        public void dependency(Dependency value){traits.ifAbsent(EVENTS,key->this);dependencies.add(value);}
        public void onEnable(Runnable value){enables.add(value);}public void onDisable(Runnable value){disables.add(value);}public void onFirstEnable(Runnable value){firsts.add(value);}
        public void route(Node value){routed.add(value);if(active)value.request(true);}
        public void unroute(Node value){routed.remove(value);value.request(false);}
        public void criteria(Criteria value){traits.put(SUPPORT,value);}public Criteria criteria(){return traits.get(SUPPORT);}
        /** C_04281 EnumMap order, saved switch, broadcast before the second
         * selection and identity comparison. No rollback on listener failure. */
        public boolean override(InventoryOverrides.Reason reason,Boolean value){
            if(overrides==null){if(value==null)return false;overrides=new EnumMap<>(InventoryOverrides.Reason.class);}
            Boolean previous=overrideValue();boolean current=raw.getAsBoolean();
            if(value==null){InventoryOverrides.Slot<Boolean> slot=overrides.get(reason);if(slot==null)return false;if(slot.clear()){overrides.remove(reason);if(overrides.isEmpty())overrides=null;}}
            else{if(overrideOriginal==null)overrideOriginal=current;overrides.computeIfAbsent(reason,key->new InventoryOverrides.Slot<>()).set(reason,value);}
            runtime.broadcast(this,value==null?current:value);
            Boolean next=overrideValue();if(previous==next)return false;
            if(next==null){if(overrideOriginal==null)return false;setSwitch(overrideOriginal);overrideOriginal=null;}else setSwitch(next);
            refreshEnabled();walkChildren(Node::refreshEnabled);return true;
        }
        private InventoryOverrides.Slot<Boolean> selectedOverride(){if(overrides!=null)for(InventoryOverrides.Slot<Boolean> slot:overrides.values())if(slot.value()!=null)return slot;return null;}
        public Boolean overrideValue(){InventoryOverrides.Slot<Boolean> slot=selectedOverride();return slot==null?null:slot.value();}
        public InventoryOverrides.Reason overrideReason(){InventoryOverrides.Slot<Boolean> slot=selectedOverride();return slot==null?null:slot.reason();}
        public boolean serverOverride(Boolean value){return override(InventoryOverrides.Reason.SERVER,value);}
        public Boolean serverOverride(){InventoryOverrides.Slot<Boolean> slot=overrides==null?null:overrides.get(InventoryOverrides.Reason.SERVER);return slot==null?null:slot.value();}
        public void criteria(Predicate<String> predicate,Boolean value){if(overrides==null)overrides=new EnumMap<>(InventoryOverrides.Reason.class);overrides.computeIfAbsent(InventoryOverrides.Reason.CLIENT_CRITERIA,key->new InventoryOverrides.Slot<>()).criteria(predicate,value);}
        public void applyCriteria(String context){for(Node child:children)child.applyCriteria(context);OptionsAttachment manager=traits.get(OPTIONS);if(manager!=null)for(Options.Setting setting:manager.graph.all())setting.applyCriteria(context);InventoryOverrides.Slot<Boolean> slot=overrides==null?null:overrides.get(InventoryOverrides.Reason.CLIENT_CRITERIA);if(slot!=null&&slot.test(context))override(InventoryOverrides.Reason.CLIENT_CRITERIA,slot.conditionalValue());}
        public void clearCriteria(){for(Node child:children)child.clearCriteria();OptionsAttachment manager=traits.get(OPTIONS);if(manager!=null)for(Options.Setting setting:manager.graph.all())setting.clearCriteria();if(overrides!=null&&overrides.containsKey(InventoryOverrides.Reason.CLIENT_CRITERIA))override(InventoryOverrides.Reason.CLIENT_CRITERIA,null);}
        private void clearServerOverrides(){serverOverride(null);OptionsAttachment manager=traits.get(OPTIONS);if(manager!=null)for(Options.Setting setting:manager.graph.roots())clearOptionOverride(setting);}
        private void clearOptionOverride(Options.Setting setting){setting.clearServerOverride();for(Options.Setting child:setting.children())clearOptionOverride(child);}
        public void refreshEnabled(){if(parent!=null&&!parent.enabled())effective=false;else{Criteria criteria=criteria();if(criteria!=null&&criteria.hasServer()&&(runtime.server()==null||!criteria.accepts(runtime.server())))effective=false;else{Boolean forced=overrideValue();if(forced==null)forced=override.get();effective=forced==null?raw.getAsBoolean():forced;}}}
        /** C_04304.m_24205 updates requested before activation and propagates
         * routed nodes even when no active-state edge is taken. */
        public void request(boolean value){if(requested!=value){requested=value;refreshGate(false);refreshActivity();}}
        private void criterion(BooleanSupplier value){gate=value;gateObservation=new InventoryObservation.Tracker(()->refreshGate(true));refreshGate(true);traits.put(DYNAMIC,()->allowed);}
        public boolean dynamicEligible(boolean preview){Dynamic dynamic=traits.get(DYNAMIC);return preview||dynamic==null||dynamic.eligible();}
        /** C_04336.m_24436: a dynamic veto skips the renderer predicate; preview
         * bypasses only that veto, not the renderer's own visibility result. */
        public boolean rendererEligible(boolean preview,BooleanSupplier visibility){return dynamicEligible(preview)&&visibility.getAsBoolean();}
        public void rebuildSettings(){OptionsAttachment manager=traits.ifAbsent(OPTIONS,key->new OptionsAttachment(this));graph=discover.get();graph.environment(id,runtime.development,runtime.metadataExport,traits.values());manager.graph=graph;}
        public void loadConfiguration(Map<String,?> input){InventoryConfiguration.load(traits,input,configurationFailures::add);InventoryLifecycle.this.owner.loadPayload(id,input);}
        public Map<String,Object> saveConfiguration(){Map<String,Object> output=new LinkedHashMap<>();InventoryConfiguration.save(traits,output,configurationFailures::add);InventoryLifecycle.this.owner.savePayload(id,output);return output;}
        private void serverJoined(Object server){Criteria criteria=criteria();if(criteria!=null&&criteria.hasServer()&&criteria.accepts(server)){boolean value=raw.getAsBoolean();if(value)switchState(true);criteria.flipped(value);}for(Node child:children)child.serverJoined(server);}
        private void serverLeft(Object server){Criteria criteria=criteria();if(criteria!=null&&criteria.hasServer()&&criteria.accepts(server)&&raw.getAsBoolean()){boolean restore=criteria.flipped();setSwitch(false);if(restore){criteria.flipped(true);setSwitch(true);criteria.flipped(true);}}for(Node child:children)child.serverLeft(server);}
        private void refreshGate(boolean notify){if(gateObservation!=null){boolean next=gateObservation.evaluate(()->requested&&gate.getAsBoolean());if(next!=allowed){allowed=next;if(notify)refreshActivity();}}}
        public int observedCriteria(){return gateObservation==null?0:gateObservation.observedCount();}
        public void refreshActivity(){
            Dynamic dynamic=traits.get(DYNAMIC);boolean condition=dynamic==null||dynamic.eligible(),parentActive=parent==null||parent.active;boolean next=requested&&condition&&parentActive;
            if(next!=active){active=next;if(next)activate();else deactivate();for(Node child:children)child.refreshActivity();}
            for(Node route:routed)route.request(next);
        }
        private void activate(){dependencies.forEach(Dependency::retain);for(Handler<?> handler:handlers.values())handler.bind(runtime.events);enables.forEach(Runnable::run);if(!first){first=true;firsts.forEach(Runnable::run);}}
        private void deactivate(){dependencies.forEach(Dependency::release);for(Handler<?> handler:handlers.values())handler.unbind(runtime.events);disables.forEach(Runnable::run);}
        /** C_04305.m_24238; keep the last switch, subscription activation,
         * cached enabled value, owner callback, children and event in this order. */
        public void switchState(boolean value){
            Criteria criteria=criteria();
            if(criteria!=null&&value&&criteria.hasServer()){Object server=runtime.server();criteria.flipped(!criteria.flipped());if(server==null||!criteria.accepts(server))return;}
            boolean transition=false;
            if(parent==null)transition=switched!=value||!complete;
            else if(switched){if(value){if(!parent.enabled()){transition=true;value=false;}}else transition=true;}
            else if(value&&parent.enabled())transition=true;
            if(transition){
                switched=value;request(value);refreshEnabled();changed.accept(value);
                for(Node child:children)if(!value||child.raw.getAsBoolean())child.switchState(value);
                walkChildren(Node::refreshEnabled);
                boolean published=value;runtime.events.post(InventoryEvents.C04445.class,()->new InventoryEvents.C04445(owner,published));
            }
        }
        private void walkChildren(Consumer<Node> action){for(Node child:children){action.accept(child);child.walkChildren(action);}}
        private void register(){registered=true;try{switchState(raw.getAsBoolean());}catch(Exception error){registrationFailures.add(error);}complete=true;stage(Stage.COMPLETE);}
        public boolean registered(){return registered;}
    }
    private final class ChildAttachment extends AbstractList<Node> implements InventoryConfiguration {
        private final Node node;private ChildAttachment(Node node){this.node=node;}
        public Node get(int index){return node.children.get(index);}public int size(){return node.children.size();}
        public int priority(){return 1500;}
        public void load(Map<String,?> input){int version=input.containsKey("version")?Options.number(input.get("version")).intValue():0;for(Node child:node.children)try{Object value=input.get(child.id);if(value!=null&&!(value instanceof Map<?,?>))throw new IllegalArgumentException("Child object required");Map<String,Object> profile=new LinkedHashMap<>();if(value instanceof Map<?,?> map)for(var entry:map.entrySet())profile.put((String)entry.getKey(),entry.getValue());profile.put("version",version);child.loadConfiguration(profile);}catch(Exception failure){owner.recordChildFailure(child.id,failure);}}
        public void save(Map<String,Object> output){for(Node child:node.children)try{Map<String,Object> profile=child.saveConfiguration();if(!profile.isEmpty())output.put(child.id,profile);}catch(Exception failure){owner.recordChildFailure(child.id,failure);}}
    }
    private final InventoryMod owner;private final Runtime runtime;private final Node root,locking,binding,hud,search;private boolean started;
    private final List<Exception> registrationFailures=new ArrayList<>();
    private final List<java.io.IOException> configurationFailures=new ArrayList<>();
    InventoryLifecycle(InventoryMod owner,Runtime runtime,int version){
        this.owner=owner;this.runtime=Objects.requireNonNull(runtime);
        // C02712's post-set manager path does not require an initialized hierarchy.
        for(String id:List.of(InventoryMod.ID,InventoryMod.Locking.ID,InventoryMod.Binding.ID,InventoryHud.ID,InventorySearch.ID))owner.featureOptions(id).postSet(setting->{if(runtime.policy.managerPresent()&&!runtime.policy.rewinding())runtime.policy.configurationChanged(setting);});
        // C02706/C02754 construction owns these identities, before child support
        // filtering. In particular version-zero Search keeps its unbaked hierarchy.
        for(Options.Value<?> key:List.of(owner.locking.key,owner.binding.key,owner.search.key)){runtime.keyClashes.register(key,()->true,()->runtime.labels.setting(key.id()));runtime.keyDispatcher.register(key);}
        root=new Node(owner,InventoryMod.ID,null,owner::rawEnabled,owner::enabledOverride,value->{});
        locking=new Node(owner.locking,InventoryMod.Locking.ID,root,owner.locking::rawEnabled,()->null,owner.locking::enabledChanged);
        binding=new Node(owner.binding,InventoryMod.Binding.ID,root,owner.binding::rawEnabled,()->null,value->{});
        hud=new Node(owner.hud,InventoryHud.ID,root,()->owner.hud.settings.enabled,()->null,value->{});
        hud.traits.put(HUD_RENDERER,owner.hud);
        search=new Node(owner.search,InventorySearch.ID,root,owner.search::rawEnabled,()->null,value->{});
        root.discover=owner::settings;locking.discover=owner.locking::settings;binding.discover=owner.binding::settings;hud.discover=owner.hud::settingGraph;search.discover=owner.search::settingGraph;
        root.discoveredChildren.addAll(List.of(locking,binding,hud,search));root.dependency(runtime.cursor);
        locking.handle(InventoryEvents.C04411.class,event->owner.locking.onClick(event.context(),event.click()),100);
        locking.handle(InventoryEvents.C04452.class,event->owner.locking.onKey(event.context(),event.key(),event.action(),event.modifiers()),100);
        locking.handle(InventoryEvents.C04532.class,event->{if(owner.locking.cancelDrop(event.context,event.item))event.cancelled=true;},100);
        locking.handle(InventoryEvents.C04424.class,event->owner.locking.renderContainer(event.context(),event.canvas(),event.colors()),100);
        locking.handle(InventoryEvents.C04485.class,event->owner.locking.renderHotbar(event.context(),event.canvas(),event.colors(),event.x(),event.y(),event.offhandIsItem(),event.offhandEmpty()),100);
        binding.handle(InventoryEvents.C04411.class,event->owner.binding.onClick(event.context(),event.click()),99);
        binding.handle(InventoryEvents.C04452.class,event->owner.binding.onKey(event.context(),event.key(),event.action()),100);
        binding.handle(InventoryEvents.C04424.class,event->owner.binding.render(event.context(),event.canvas(),event.colors(),event.physical(),event.mouse()),100);
        hud.handle(InventoryEvents.C04508.class,event->owner.hud.onC04508(event.inventory()),100);
        search.criterion(()->!owner.search.onlyOnSkyblock.get()||runtime.onSkyblock());search.criteria(Criteria.build(version>=1,runtime.metadataExport,runtime.development,null,null,false,key->false));
        if(version>=1){
            search.handle(InventoryEvents.C04416.class,event->{Integer value=owner.search.slotOverlay(event.onSkyblock,event.item,event.colors);if(value!=null)event.overlay=value;},100);
            search.handle(InventoryEvents.C04434.class,event->{if(owner.search.onKey(event.onSkyblock,event.overlayEligible,event.key,event.press,event.modifiers))event.cancelled=true;},100);
        }
    }
    public Runtime runtime(){return runtime;}public Node root(){return root;}public boolean started(){return started;}
    public Node child(String id){return switch(id){case InventoryMod.Locking.ID->locking;case InventoryMod.Binding.ID->binding;case InventoryHud.ID->hud;case InventorySearch.ID->search;default->throw new IllegalArgumentException(id);};}
    void initialize(){root.initializeFeature();started=true;runtime.owners.add(this);runtime.cursor.providers.addAll(owner.cursorProviders());root.register();root.walkChildren(Node::register);runtime.keyClashes.refresh();}
    public void loadConfiguration(Map<String,?> profile){root.stage(Stage.LOADING_CONFIG);owner.load(profile);root.stage(Stage.LOADED_CONFIG);root.register();root.walkChildren(Node::register);}
    void rawChanged(String id){if(started){Node node=InventoryMod.ID.equals(id)?root:child(id);if(node.registered)node.switchState(node.raw.getAsBoolean());}}
    void addCursorProvider(LongSupplier provider){runtime.cursor.providers.add(provider);}
    public void refreshEnabled(){root.refreshEnabled();root.walkChildren(Node::refreshEnabled);}
    public List<Exception> drainRegistrationFailures(){List<Exception> result=new ArrayList<>(registrationFailures);registrationFailures.clear();return result;}
    public List<java.io.IOException> drainConfigurationFailures(){List<java.io.IOException> result=new ArrayList<>(configurationFailures);configurationFailures.clear();return result;}
    /** Runtime detachment follows C_04291 activation without rewriting raw options. */
    public void deactivate(){root.request(false);}
    public void reactivate(){root.request(root.switched);}
}
