package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.*;

/** C_03016 and its C_02857 persistence policy. Only transport, JSON text parsing,
 * streams, diagnostics and process termination are supplied by the caller. */
public class MetadataManager implements AutoCloseable {
    public static final String FALLBACK="mod_fallback.json";
    public static final FeatureMetadata.Entry EMPTY=new FeatureMetadata.Entry(null,null,null,null);
    // Gson reflects the original (not remapped) C_03012 field names.
    public static final String ALIASES="IHCHRORRRIICOIICRIHOOCOOOCROHR";
    public static final String CATEGORIES="ROIIORCHHCOHHCHIIIHOIIRRRCIICI";
    public static final String AUTHORS="RHORRCHCRHIHCROICROROCOOCHHCOC";
    public static final String LANGUAGE="ORHCOCICRRCOHHHICOIOHHRHRHOOOI";
    public record Response(int status,String body) { }
    public interface Client {
        Features features();
        Object unrestrictedManager();
    }
    public interface Features {boolean profilesLocked();}
    public interface Primitives {
        Future<Response> request() throws Exception;
        /** Parser returns maps/lists/primitives/null. lenient is true for HTTP only. */
        Object parse(Reader input,boolean lenient);
        boolean exists(Path path);
        Reader reader(Path path) throws IOException;
        boolean createFile(Path path) throws IOException;
        void directories(Path path) throws IOException;
        Writer writer(Path path) throws IOException;
        default List<String> list(Path directory){return null;}
        String translate(String path,String key);
        default Client client(){return null;}
        void diagnostic(Throwable failure);
        default void fileFailure(String operation,Exception failure,Path file){diagnostic(failure);}
        void exit(int status);
    }
    private final Primitives primitives;
    private final Path generationPath;
    private final Map<String,FeatureMetadata.Entry> entries=new HashMap<>();
    private final MetadataGeneration generation;
    private Map<String,Object> rawMods=new LinkedHashMap<>();
    private Future<Response> pending;
    public MetadataManager(String generationProperty,boolean enabled,Primitives primitives){
        this.primitives=Objects.requireNonNull(primitives);
        generationPath=generationProperty!=null&&!generationProperty.isEmpty()?Path.of(generationProperty):null;
        generation=generationPath==null?null:new MetadataGeneration(primitives);
        if(generation==null&&enabled)request();
    }
    public boolean generating(){return generationPath!=null;}
    public Map<String,FeatureMetadata.Entry> entries(){return entries;}
    public boolean pending(){return pending!=null;}
    public MetadataGeneration generation(){return generation;}
    public void request(){
        try{pending=primitives.request();}
        catch(Exception failure){primitives.diagnostic(failure);loadFallback();}
    }
    public FeatureMetadata.Entry get(String id){
        if(generating())return EMPTY;
        if(pending!=null){
            try{
                Response response=pending.get();
                if(response.status()==200){
                    Map<String,Object> parsed=object(primitives.parse(new StringReader(response.body()),true));
                    try{if(parsed.containsKey("mods"))load(parsed);else loadFallback();}
                    catch(IOException failure){primitives.diagnostic(failure);loadFallback();}
                }else loadFallback();
            }catch(InterruptedException|ExecutionException failure){primitives.diagnostic(failure);loadFallback();}
            finally{pending=null;}
        }
        return entries.getOrDefault(id,EMPTY);
    }
    /** Publish raw mods, then clear and populate in source order; failures keep partial state. */
    public void load(Map<String,Object> input) throws IOException {
        Object mods=input.get("mods");
        // A present JsonNull fails getAsJsonObject; a missing member dereferences null.
        if(mods==null&&input.containsKey("mods"))throw new IllegalStateException("Not a JSON Object: null");
        rawMods=object(mods);entries.clear();
        for(var entry:rawMods.entrySet())entries.put(entry.getKey(),decodeEntry(entry.getValue()));
        saveFallback();
    }
    protected FeatureMetadata.Entry decodeEntry(Object value) throws IOException {
        if(value==null)return null;
        Map<String,Object> fields=object(value);
        return new FeatureMetadata.Entry(strings(fields.get(ALIASES)),strings(fields.get(CATEGORIES)),strings(fields.get(AUTHORS)),text(fields.get(LANGUAGE)));
    }
    public void save(Map<String,Object> output){output.put("mods",rawMods);}
    public void clear(){entries.clear();}
    public boolean loadFallback(){
        Path file=Path.of(FALLBACK);if(!primitives.exists(file))return false;
        try(Reader input=primitives.reader(file)){
            Object parsed=primitives.parse(input,false);
            if(parsed instanceof Map<?,?>)load(object(parsed));
        }catch(Exception failure){primitives.fileFailure("load",failure,file);return false;}
        return true;
    }
    public void saveFallback(){
        // C_02857.m_13191: keep the short circuit and distinct global lookups.
        if(!(primitives.client()==null||primitives.client().features()==null||!primitives.client().features().profilesLocked()||this==primitives.client().unrestrictedManager()))return;
        Path file=Path.of(FALLBACK);boolean exists=primitives.exists(file);
        try{
            if(!exists&&!primitives.createFile(file))return;
            Map<String,Object> output=new LinkedHashMap<>();save(output);
            try(Writer writer=primitives.writer(file)){MetadataJson.write(output,writer,false);}
        }catch(Exception failure){primitives.fileFailure("save",failure,file);}
    }
    public void collect(Set<OwnerLifecycle> owners){
        for(OwnerLifecycle owner:owners)collect(PackOrganizer.ID,owner,owner.traits().get(OwnerTraits.DETAILS));
    }
    public void collect(String id,OwnerLifecycle owner,OwnerLifecycle.Details details){
        Set<String> categories,aliases,authors;
        if(details!=null){
            categories=new HashSet<>();
            for(FeatureMetadata.Category category:details.categories()){
                if(category.name().equals("none"))return;
                categories.add(category.name());
            }
            aliases=details.aliases();authors=details.originalAuthors();
        }else {categories=Collections.emptySet();aliases=Collections.emptySet();authors=Collections.emptySet();}
        FeatureMetadata.Entry entry=new FeatureMetadata.Entry(aliases,categories,authors,null);entries.put(id,entry);
        List<Setting<?>> options=new LinkedList<>();
        OwnerLifecycle.EnabledState enabled=owner.traits().get(OwnerTraits.ENABLED);if(enabled!=null)options.add(enabled.setting());
        SettingsRegistry settings=owner.traits().get(OwnerTraits.OPTIONS);
        if(settings!=null)for(Setting<?> option:settings.all())if(eligible(option))options.add(option);
        generation.register(id,entry.languageRoot(id)+".details",options);
    }
    /** C_02725 Boolean is Pack's only exportable option family. Hidden/override is unrelated. */
    public static boolean eligible(Setting<?> setting){return !setting.flagTwo()&&setting instanceof BooleanSetting;}
    @Override public void close(){
        if(generating()){
            generationMetadata();
            try{generation.export(generationPath.resolve("api"));generation.docs(generationPath,entries);}
            catch(IOException failure){throw new RuntimeException(failure);}
            primitives.exit(0);
        }else {clear();rawMods=null;}
    }
    private void generationMetadata(){
        Map<String,Object> mods=new LinkedHashMap<>();
        for(var entry:entries.entrySet())mods.put(entry.getKey(),encodeEntry(entry.getValue()));
        Map<String,Object> output=new LinkedHashMap<>();output.put("mods",mods.isEmpty()?null:mods);
        // These paths are tokens passed to inert I/O; no filesystem access occurs here.
        Path directory=Path.of(".").normalize().toAbsolutePath(),file=directory.resolve("mod_metadata.json");
        try{primitives.directories(directory);primitives.createFile(file);MetadataJson.write(output,primitives.writer(file),true);}
        catch(IOException failure){primitives.diagnostic(failure);}
        // Source does not close the metadata FileWriter, unlike API/docs/fallback streams.
    }
    private static Object encodeEntry(FeatureMetadata.Entry entry){
        if(entry==null)return null;
        Map<String,Object> fields=new LinkedHashMap<>();putSet(fields,ALIASES,entry.aliases());putSet(fields,CATEGORIES,entry.categoryChanges());putSet(fields,AUTHORS,entry.originalAuthors());
        if(entry.languagePath()!=null&&!entry.languagePath().isEmpty())fields.put(LANGUAGE,entry.languagePath());return fields;
    }
    private static void putSet(Map<String,Object> target,String key,Set<String> values){
        if(values!=null&&!values.isEmpty()){List<String> array=new ArrayList<>();for(String value:values)array.add(value==null||value.isEmpty()?null:value);target.put(key,array);}
    }
    @SuppressWarnings("unchecked") static Map<String,Object> object(Object value){
        if(value==null)throw new NullPointerException("JsonObject");
        if(!(value instanceof Map<?,?>))throw new IllegalStateException("Not a JSON Object: "+value);
        return (Map<String,Object>)value;
    }
    private static Set<String> strings(Object value){
        if(value==null)return null;
        if(!(value instanceof List<?> list))throw new IllegalStateException("Expected BEGIN_ARRAY");
        Set<String> result=new LinkedHashSet<>();for(Object item:list)result.add(text(item));return result;
    }
    private static String text(Object value){
        if(value==null)return null;if(value instanceof Map<?,?>||value instanceof List<?>)throw new IllegalStateException("Expected a string");return value.toString();
    }
}
