package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** The PackOrganizer constructor and explicitly staged inherited owner.
 * Use registered() for an immediately usable empty-profile module. */
public final class PackOrganizer {
    public static final String ID="PACK_ORGANIZER";
    public final BooleanSetting enabledSetting;
    public final BooleanSetting showIncompatibleSetting;
    public final SettingsRegistry settings;
    private final List<String> profileErrors=new ArrayList<>();
    private final OwnerLifecycle owner;
    private final ProfileLifecycle profiles;
    private final ProfileMigration migration;
    private List<String> loadErrors=List.of();
    public PackOrganizer(){this(new OwnerLifecycle.Runtime(){ },new KeyClashes(()->false,()->{ }));}
    public PackOrganizer(OwnerLifecycle.Runtime runtime,KeyClashes keyClashes){
        this(runtime,keyClashes,runtime.migrations());
    }
    public PackOrganizer(OwnerLifecycle.Runtime runtime,KeyClashes keyClashes,ProfileMigration.SharedSteps sharedMigrations){
        migration=new ProfileMigration(sharedMigrations);
        settings=new SettingsRegistry(id->false,false,runtime.metadataGeneration());
        BooleanSetting.Effects effects=new BooleanSetting.Effects(){
            public boolean worldPresent(){return runtime.worldPresent();}
            public boolean replaying(){return runtime.replaying();}
            public void broadcast(BooleanSetting setting,Boolean value){runtime.broadcastSetting(setting,value);}
            public void dirty(BooleanSetting setting){runtime.dirtySetting(setting);}
            public void caught(Throwable error){runtime.caught(error);}
            public void hiddenLayoutChanged(){runtime.hiddenLayoutChanged();}
            public void codecError(String error){runtime.codecError(error);}
        };
        enabledSetting=new BooleanSetting("enabled",true,effects);
        showIncompatibleSetting=new BooleanSetting("showIncompatible",true,effects);
        showIncompatibleSetting.translations(key->runtime.translate("settings",key));
        SettingsGraph.Context context=new SettingsGraph.Context(runtime.versionOrdinal(),runtime.maximumVersionOrdinal(),runtime::hasModule);
        owner=new OwnerLifecycle(enabledSetting,settings,graph->graph.add(showIncompatibleSetting).minimumVersion(context,1),runtime,keyClashes,null);
        profiles=new ProfileLifecycle(()->owner.traits().values(),()->owner.traits().size(),error->profileErrors.add(error.toString()));
    }
    public static PackOrganizer registered(){PackOrganizer result=new PackOrganizer();result.initialize();result.loadRegistered(Map.of());return result;}
    public OwnerLifecycle owner(){return owner;}
    public PackSettingsScreen settingsScreen(PackSettingsScreen.Context context,PackSettingsScreen.Parent parent,PackClipStack clips,PackScroll.Offset offset){return new PackSettingsScreen(this,context,parent,clips,offset);}
    public ProfileMigration migration(){return migration;}
    public void initialize(){owner.initialize();}
    public void finishRegistration(){owner.finishRegistration();}
    /** The registry's LOADING_CONFIG/load/LOADED_CONFIG/listener/COMPLETE order. */
    public void loadRegistered(Map<String,?> profile){owner.loadingConfig();try{load(profile);}catch(Exception error){owner.configurationError(error);}owner.loadedConfig();owner.finishRegistration();}
    public boolean enabled(){return owner.enabled();}
    public boolean rawEnabled(){return enabledSetting.raw();}
    public void setEnabled(boolean value){enabledSetting.set(value);}
    public boolean showIncompatible(){return showIncompatibleSetting.get();}
    public boolean rawShowIncompatible(){return showIncompatibleSetting.raw();}
    public void setShowIncompatible(boolean value){showIncompatibleSetting.set(value);}
    public void override(Boolean enabled,Boolean showIncompatible){
        enabledSetting.override(Setting.OverrideKind.CLIENT_OVERRIDE,enabled);
        showIncompatibleSetting.override(Setting.OverrideKind.CLIENT_OVERRIDE,showIncompatible);
    }
    public boolean overrideAllowed(Setting.OverrideKind kind,Boolean enabled){
        AllowedState allowed=owner.traits().get(OwnerTraits.ALLOWED);
        return allowed!=null&&allowed.override(owner,kind,enabled);
    }
    public boolean recordsRewind(){return false;}
    public record UiOption(String id,int minimumVersionOrdinal){
        /** Historical facade name; the original 1 is a VERSION gate, not spacing. */
        @Deprecated public int layoutValue(){return minimumVersionOrdinal;}
    }
    public List<UiOption> uiOptions(){return List.of(new UiOption("showIncompatible",1));}
    public List<String> loadErrors(){return loadErrors;}
    public Map<String,Object> saveOptions(){Map<String,Object> out=new LinkedHashMap<>();for(Setting<?> setting:settings.all())setting.save(out);return out;}
    public void loadOptions(Map<String,?> input){settings.load(Map.of("options",input));loadErrors=settings.errors();}
    public void resetOptions(){for(Setting<?> setting:settings.all())setting.reset();}
    public Map<String,Object> save(){Map<String,Object> out=new LinkedHashMap<>();profiles.save(out);return out;}
    /** Convenience wrapper for immutable maps. loadInPlace is the source route. */
    public void load(Map<String,?> profile){loadInPlace(ProfileMigration.copy(profile));}
    public void loadInPlace(Map<String,Object> profile){
        profileErrors.clear();migration.migrate(profile,owner.traits().get(OwnerTraits.OPTIONS));
        profiles.load(profile);profileErrors.addAll(settings.errors());loadErrors=List.copyOf(profileErrors);
    }
    public record NativeOptions(boolean enabled,boolean showIncompatible){ }
    public NativeOptions nativeOptions(){return new NativeOptions(enabled(),showIncompatible());}
    public void renderNativePackScreen(){throw new UnsupportedOperationException("PackOrganizer exposes getShowIncompatible():C_02725 and cached enablement; the established owner/registry closure has no pack-list compositor/version consumer. A native resource-pack screen implementation is required.");}
}
