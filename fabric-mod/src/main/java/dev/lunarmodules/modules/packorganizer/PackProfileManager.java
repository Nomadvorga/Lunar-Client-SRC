package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

/** C_02811/C_02857 and C_02860.m_13034 for the concrete childless Pack set.
 * Root migration, version injection, stages, merge/rewrite selection and stream
 * lifetime are policy here. Adapters only supply path/state/parser/I/O effects. */
public final class PackProfileManager implements AutoCloseable {
    public interface Primitives {
        default Path file(){return Path.of("mods.json");}
        default MetadataManager.Client client(){return null;}
        boolean exists(Path path);
        Reader reader(Path path) throws IOException;
        Object parse(Reader input);
        boolean createFile(Path path) throws IOException;
        Writer writer(Path path) throws IOException;
        void diagnostic(Exception failure);
    }
    private final PackOrganizer pack;
    private final ProfileMigration.SharedSteps migrations;
    private final Primitives io;
    private final Set<PackOrganizer> owners=new LinkedHashSet<>();
    public PackProfileManager(PackOrganizer pack,Primitives primitives){
        this.pack=Objects.requireNonNull(pack);io=Objects.requireNonNull(primitives);migrations=pack.migration().sharedSteps();
        if(pack.owner().registrySupported())owners.add(pack);
        for(PackOrganizer owner:owners)owner.initialize();
        MetadataManager metadata=pack.owner().metadataManager();
        if(metadata!=null&&metadata.generating()){
            Set<OwnerLifecycle> selected=new LinkedHashSet<>();for(PackOrganizer owner:owners)selected.add(owner.owner());metadata.collect(selected);
        }
    }
    public Set<PackOrganizer> owners(){return owners;}
    public void init(){loadFile();}
    public boolean loadFile(){
        for(PackOrganizer owner:owners)owner.owner().loadingConfig();
        boolean loaded=readFile();
        for(PackOrganizer owner:owners)owner.finishRegistration();
        return loaded;
    }
    private boolean readFile(){
        Path file=io.file();if(!io.exists(file))return false;
        try(Reader reader=io.reader(file)){
            Object parsed=io.parse(reader);if(parsed instanceof Map<?,?>)load(object(parsed));
        }catch(Exception failure){io.diagnostic(failure);return false;}
        return true;
    }
    public void load(Map<String,Object> profile){
        boolean migrated=migrations.coordinator().migrate(this,profile);
        int version=profile.containsKey("version")?ProfileValues.intValue(profile.get("version")):0;
        for(PackOrganizer owner:owners){
            try{
                Map<String,Object> selected;
                if(profile.containsKey(PackOrganizer.ID)&&profile.get(PackOrganizer.ID)!=null){selected=object(profile.get(PackOrganizer.ID));selected.put("version",version);}
                else selected=new LinkedHashMap<>();
                owner.loadInPlace(selected);
            }catch(Exception failure){io.diagnostic(failure);}
            owner.owner().loadedConfig();
        }
        if(migrated)persist(true);
    }
    void migrateInitial(Map<String,Object> profile){
        Object legacy=profile.get("pack_organizer");if(legacy!=null){profile.put(PackOrganizer.ID,legacy);profile.remove("pack_organizer");}
    }
    public void save(Map<String,Object> profile){
        profile.put("version",ProfileMigration.VERSION);
        for(PackOrganizer owner:owners)try{Map<String,Object> selected=owner.save();if(!selected.isEmpty())profile.put(PackOrganizer.ID,selected);}
        catch(Exception failure){io.diagnostic(failure);}
    }
    public void persist(boolean force){
        if(!(io.client()==null||io.client().features()==null||!io.client().features().profilesLocked()||this==io.client().unrestrictedManager()))return;
        Path file=io.file();boolean exists=io.exists(file);Map<String,Object> profile=new LinkedHashMap<>();
        try{
            if(!force&&exists)try(Reader reader=io.reader(file)){Object parsed=io.parse(reader);if(parsed instanceof Map<?,?>)profile=object(parsed);}
        }catch(Exception failure){io.diagnostic(failure);}
        try{
            if(!exists&&!io.createFile(file))return;
            save(profile);try(Writer writer=io.writer(file)){MetadataJson.write(profile,writer,false);}
        }catch(Exception failure){io.diagnostic(failure);}
    }
    @Override public void close(){persist(false);}
    @SuppressWarnings("unchecked") private static Map<String,Object> object(Object value){
        if(!(value instanceof Map<?,?>))throw new ClassCastException("JsonObject required");return (Map<String,Object>)value;
    }
}
