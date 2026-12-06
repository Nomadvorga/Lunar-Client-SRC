package dev.lunarmodules.modules.packorganizer;

import java.text.Normalizer;
import java.util.*;
import java.util.function.*;
import java.util.concurrent.ExecutionException;

/** Concrete childless Pack owner lifecycle from C_04270/C_02811/C_04305.
 * Settings controls and metadata/catalog construction have their own contracts;
 * this class owns trait publication, stages, searches and cached enablement. */
public final class OwnerLifecycle {
    public enum Stage { CONSTRUCTOR, INITIALIZED, OPTIONS_INITIALIZED, CHILDREN_INITIALIZED, LOADING_CONFIG, LOADED_CONFIG, COMPLETE }
    public interface Server { }
    public static final class Support {
        private final boolean supported;
        private final Server required;
        private boolean flipped;
        public Support(boolean supported,Server required){this.supported=supported;this.required=required;}
        public boolean supported(){return supported;}
        public boolean requiresServer(){return required!=null;}
        public boolean matches(Server current){return required==current;}
        public boolean flipped(){return flipped;}
        public void flipped(boolean value){flipped=value;}
    }
    public static final class Dynamic {
        private boolean active;
        public Dynamic(boolean active){this.active=active;}
        public boolean active(){return active;}
        public void active(boolean value){active=value;}
    }
    public interface Runtime {
        default String translate(String path,String key,Object... arguments){return path+"."+key;}
        default Server server(){return null;}
        default Object resource(String location){return null;}
        default boolean apolloAvailable(){return false;}
        default boolean worldPresent(){return true;}
        default boolean replaying(){return false;}
        default void broadcastEnabled(BooleanSetting setting,String ownerId,Boolean value){ }
        default void broadcastSetting(BooleanSetting setting,Boolean value){ }
        default void dirtySetting(BooleanSetting setting){ }
        default void hiddenLayoutChanged(){ }
        default void codecError(String error){ }
        default void caught(Throwable error){ }
        default void postEnabled(OwnerLifecycle owner,boolean enabled){ }
        default int versionOrdinal(){return 1;}
        default int maximumVersionOrdinal(){return Integer.MAX_VALUE;}
        default boolean hasModule(String name){return false;}
        default MetadataManager metadataManager(){return null;}
        default ProfileMigration.SharedSteps migrations(){return ProfileMigration.DEFAULT_SHARED;}
        default FeatureMetadata.Entry metadata(String id){MetadataManager manager=metadataManager();return manager==null?null:manager.get(id);}
        default FeatureMetadata.Categories metadataCategories(){return productionBuild()?FeatureMetadata.DEFAULT_CATEGORIES:FeatureMetadata.DEVELOPMENT_CATEGORIES;}
        /** Compatibility name for the metadata-generation path, not !production. */
        default boolean developmentMetadata(){return false;}
        default boolean productionBuild(){return true;}
        default boolean metadataGeneration(){MetadataManager manager=metadataManager();return developmentMetadata()||manager!=null&&manager.generating();}
        default void graphDiagnostic(String message){System.out.println(message);}
        default InfoCache newInfoCache(){return new LocalInfoCache();}
    }
    /** Guava cache concurrency/failure wrappers are an adapter boundary. */
    public interface InfoCache {
        CachedText get(String key,Supplier<CachedText> load) throws ExecutionException;
        void clear();
    }
    public static final class LocalInfoCache implements InfoCache {
        private final Map<String,CachedText> values=new HashMap<>();
        public CachedText get(String key,Supplier<CachedText> load){return values.computeIfAbsent(key,ignored->load.get());}
        public void clear(){values.clear();}
    }
    public static final class Details {
        private final String root;
        private final Runtime runtime;
        private final Set<String> aliases;
        private final Set<FeatureMetadata.Category> categories;
        private final Set<String> authors;
        private final boolean vanilla;
        private final Supplier<String> suppliedName,suppliedDescription;
        public Details(String root,Runtime runtime,Set<String> aliases){this(root,runtime,Set.of(),aliases,Set.of(),false,null,null);}
        public Details(String root,Runtime runtime,Set<FeatureMetadata.Category> categories,Set<String> aliases,Set<String> authors,boolean vanilla,Supplier<String> name,Supplier<String> description){
            this.root=root;this.runtime=runtime;this.categories=categories;this.aliases=aliases;this.authors=authors;this.vanilla=vanilla;suppliedName=name;suppliedDescription=description;
        }
        public String languagePath(){return root+".details";}
        public String name(){return suppliedName==null?runtime.translate(languagePath(),"name"):suppliedName.get();}
        public String description(){return suppliedDescription==null?runtime.translate(languagePath(),"description"):suppliedDescription.get();}
        public String info(String key,Object... arguments){return runtime.translate(root+".info",key,arguments);}
        public Set<String> aliases(){return aliases;}
        public Set<FeatureMetadata.Category> categories(){return categories;}
        public Set<String> originalAuthors(){return authors;}
        public boolean vanilla(){return vanilla;}
        public CachedText parsedInfo(String key){return CachedText.parse(info(key));}
    }
    public static final class SearchIndex {
        private final List<String> names=new ArrayList<>(),options=new ArrayList<>();
        public List<String> names(){return names;}
        public List<String> options(){return options;}
        private static String normalize(String value){return Normalizer.normalize(value,Normalizer.Form.NFD).replaceAll("[^A-Za-z0-9.]","").toLowerCase();}
        public void initialize(OwnerLifecycle owner){
            if(!names.isEmpty())return;
            Set<String> nameWords=new HashSet<>(),optionWords=new HashSet<>();
            Details details=owner.traits.get(OwnerTraits.DETAILS);
            if(details!=null){String name=details.name();nameWords.add(normalize(name));for(String word:name.split(" "))nameWords.add(normalize(word));
                if(details.aliases()!=null)for(String alias:details.aliases())for(String word:alias.split(" "))nameWords.add(normalize(word));}
            nameWords.add(normalize(PackOrganizer.ID));
            SettingsRegistry settings=owner.traits.get(OwnerTraits.OPTIONS);
            if(settings!=null)for(Setting<?> setting:settings.all())for(String word:setting.name().split(" "))optionWords.add(normalize(word));
            names.addAll(List.copyOf(nameWords));options.addAll(List.copyOf(optionWords));
        }
        public boolean matches(String query,boolean searchOptions){query=query.toLowerCase();return starts(names,query)||searchOptions&&starts(options,query);}
        public boolean matchesName(String query){return starts(names,query);}
        public boolean matchesOption(String query,boolean searchOptions){return searchOptions&&starts(options,query);}
        private static boolean starts(List<String> words,String query){for(String word:words)if(word.startsWith(query))return true;return false;}
    }
    public static final class EnabledState implements ProfileLifecycle.Component {
        private final BooleanSetting setting;
        private boolean applied;
        private EnabledState(BooleanSetting setting){this.setting=setting;setting.set(setting.initial(),true);}
        public BooleanSetting setting(){return setting;}
        public boolean applied(){return applied;}
        public void reset(){setting.reset();applied=false;}
        public int priority(){return 100;}
        public void load(Map<String,?> input){setting.load(input,false,ignored->{ });}
        public void save(Map<String,Object> output){setting.save(output);}
    }

    private final TraitMap traits=new TraitMap(OwnerTraits.REGISTRY);
    private final Runtime runtime;
    private final KeyClashes keyClashes;
    private final SettingsRegistry settings;
    private final Consumer<SettingsGraph> options;
    private final Supplier<Details> details;
    private final InfoCache infoCache;
    private boolean enabled;
    public OwnerLifecycle(BooleanSetting enabled,SettingsRegistry settings,
                          Consumer<SettingsGraph> options,
                          Runtime runtime,KeyClashes keyClashes,Supplier<Details> details){
        this.runtime=Objects.requireNonNull(runtime);this.keyClashes=Objects.requireNonNull(keyClashes);
        infoCache=runtime.newInfoCache();
        this.settings=settings;this.options=options;this.details=details;
        traits.put(OwnerTraits.STAGE,Stage.CONSTRUCTOR);
        traits.put(OwnerTraits.ENABLED,new EnabledState(enabled));
        traits.put(OwnerTraits.ALLOWED,new AllowedState());
        traits.put(OwnerTraits.INDEX,new SearchIndex());
        traits.put(OwnerTraits.PANEL,new PanelState());
        Object small=runtime.resource("lunar:icons/features/"+PackOrganizer.ID.toLowerCase()+"-20x20.png");
        Object large=runtime.resource("lunar:icons/features/"+PackOrganizer.ID.toLowerCase()+"-52x52.png");
        traits.put(OwnerTraits.DISPLAY,new FeatureDisplay(small,large,this::name,false,0L));
        enabled.listen(value->broadcast(value)); // Pack's rewind branch is false.
    }
    public TraitMap traits(){return traits;}
    MetadataManager metadataManager(){return runtime.metadataManager();}
    public Stage stage(){return traits.get(OwnerTraits.STAGE);}
    public boolean enabled(){return enabled;}
    public boolean active(){Dynamic dynamic=traits.get(OwnerTraits.DYNAMIC);return dynamic==null?enabled:enabled&&dynamic.active();}
    public boolean registrySupported(){Support support=traits.get(OwnerTraits.SUPPORT);return support==null||support.supported();}
    public String name(){Details details=traits.get(OwnerTraits.DETAILS);return details==null?PackOrganizer.ID:details.name();}
    public void clearInfoCache(){infoCache.clear();}
    public String info(String key,Object... arguments){
        Details current=traits.get(OwnerTraits.DETAILS);if(current==null)return key;
        try{return infoCache.get(key,()->arguments!=null&&arguments.length>0?current.parsedInfo(key):CachedText.constant(current.info(key))).render(arguments);}
        catch(ExecutionException error){throw new RuntimeException(error);}
    }
    /** C_04270.m_24097 specialized to Pack's empty child list. */
    public Map<String,Object> provide(){
        Map<String,Object> result=new LinkedHashMap<>();
        result.put("id",PackOrganizer.ID);result.put("enabled",enabled);
        AllowedState allowed=traits.get(OwnerTraits.ALLOWED);
        result.put("allowed",allowed==null||allowed.value().isEmpty()||allowed.value().get());result.put("rewind",false);
        Details details=traits.get(OwnerTraits.DETAILS);
        if(details!=null){
            result.put("name",details.name());
            if(details.categories()!=null){List<String> categories=new ArrayList<>();for(FeatureMetadata.Category category:details.categories())categories.add(category.toString());result.put("categories",categories);}
            if(details.aliases()!=null)result.put("aliases",new ArrayList<>(details.aliases()));
        }
        if(traits.has(OwnerTraits.CHILDREN))throw new UnsupportedOperationException("Pack's source initializes no children; a foreign children trait requires its own owner implementation");
        return result;
    }
    public List<Map<String,Object>> provideSettings(){
        SettingsRegistry options=traits.get(OwnerTraits.OPTIONS);List<Map<String,Object>> result=new ArrayList<>();
        if(options!=null)for(Setting<?> setting:options.all())result.add(setting.provide());return result;
    }
    public void initialize(){
        traits.computeIfAbsent(OwnerTraits.DETAILS,ignored->details==null?new FeatureMetadata.Builder().build(this,runtime):details.get());
        traits.replacePresent(OwnerTraits.STAGE,ignored->Stage.INITIALIZED);
        SettingsRegistry optionsTrait=traits.computeIfAbsent(OwnerTraits.OPTIONS,ignored->settings);
        optionsTrait.rebuild(PackOrganizer.ID,options,traits.values(),!runtime.metadataGeneration(),runtime.productionBuild(),runtime::graphDiagnostic);
        if(optionsTrait.roots().isEmpty())traits.remove(OwnerTraits.OPTIONS);
        traits.replacePresent(OwnerTraits.STAGE,ignored->Stage.OPTIONS_INITIALIZED);
        SearchIndex index=traits.get(OwnerTraits.INDEX);if(index!=null)index.initialize(this);
        // PackOrganizer.m_14854 inherits the empty list, independently of traits.
        traits.remove(OwnerTraits.CHILDREN);
        for(Setting<?> setting:optionsTrait.all())setting.listen(ignored->{ }); // m_24081 exits because m_16532=false.
    }
    /** C_02811.m_13036's enabled-setting route, after configuration loading. */
    public void finishRegistration(){
        EnabledState state=traits.get(OwnerTraits.ENABLED);
        if(state!=null)state.setting.listenNow(this::applyConfiguredEnabled);
        else updateEnabled();
        traits.put(OwnerTraits.STAGE,Stage.COMPLETE);
    }
    public void loadingConfig(){traits.put(OwnerTraits.STAGE,Stage.LOADING_CONFIG);}
    public void loadedConfig(){traits.put(OwnerTraits.STAGE,Stage.LOADED_CONFIG);}
    public void configurationError(Throwable error){runtime.caught(error);}
    /** C_04270.updateEnabled publishes the cache before dynamic-state cleanup. */
    public void updateEnabled(){
        BooleanSupplier parent=traits.get(OwnerTraits.PARENT);
        if(parent!=null&&!parent.getAsBoolean()){enabled=false;updateDynamic();return;}
        Support support=traits.get(OwnerTraits.SUPPORT);
        if(support!=null&&support.requiresServer()){
            Server current=runtime.server();if(current==null||!support.matches(current)){enabled=false;updateDynamic();return;}
        }
        AllowedState allowed=traits.get(OwnerTraits.ALLOWED);
        if(allowed!=null){Optional<Boolean> value=allowed.value();if(value.isPresent()){enabled=value.get();updateDynamic();return;}}
        EnabledState state=traits.get(OwnerTraits.ENABLED);enabled=state==null||state.setting.get();updateDynamic();
    }
    private void updateDynamic(){if(!traits.has(OwnerTraits.EVENTS)){Dynamic dynamic=traits.get(OwnerTraits.DYNAMIC);if(dynamic!=null)dynamic.active(false);}}
    private void applyConfiguredEnabled(boolean next){
        EnabledState state=traits.get(OwnerTraits.ENABLED);if(state==null)return;
        Support support=traits.get(OwnerTraits.SUPPORT);
        if(support!=null&&next&&support.requiresServer()){
            Server current=runtime.server();
            if(current==null||!support.matches(current)){support.flipped(!support.flipped());return;}
            if(support.matches(current))support.flipped(!support.flipped());
            else {if(support.flipped())return;support.flipped(false);}
        }
        BooleanSupplier parent=traits.get(OwnerTraits.PARENT);boolean changed=false;
        if(parent==null){Stage stage=stage();changed=state.applied!=next||(stage==null?Stage.COMPLETE:stage)!=Stage.COMPLETE;}
        else if(state.applied){if(next){if(!parent.getAsBoolean()){changed=true;next=false;}}else changed=true;}
        else if(next&&parent.getAsBoolean())changed=true;
        if(changed){state.applied=next;updateEnabled();runtime.postEnabled(this,next);}
        keyClashes.refresh();
    }
    private void broadcast(Boolean value){if(runtime.apolloAvailable())try{EnabledState state=traits.get(OwnerTraits.ENABLED);runtime.broadcastEnabled(state.setting,PackOrganizer.ID,value);}catch(Throwable error){runtime.caught(error);}}
    void broadcastAllowed(Boolean value){broadcast(value);}
}
