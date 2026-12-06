package dev.lunarmodules.modules.soundchanger;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

/** Recovered SoundChanger/C_03197/C_03198 orchestration; all I/O is injected. */
public final class SoundChanger implements AutoCloseable {
    public static final String ID="SOUND_CHANGER", FILE_NAME="sound_settings.txt";
    public static final int CONFIG_VERSION=26;
    public boolean enabled;
    private boolean loaded;
    private Map<String,Object> retained=new LinkedHashMap<>();
    private Map<Location,Entry> entries;
    private final List<Group> groups=new ArrayList<>();
    private final Map<Location,Integer> options=new LinkedHashMap<>();
    private AutoCloseable registration;

    public interface Filesystem { boolean exists(Path path);void createFile(Path path)throws IOException;String read(Path path)throws IOException;void write(Path path,String text)throws IOException; }
    public interface Engine { void setPlayingSoundVolume(Location sound,float factor); }
    public interface Diagnostics { void failure(String operation,Exception exception); }
    public interface FileOpener { void open(Path path); }
    public interface Installer { AutoCloseable install(SoundChanger module); }
    public interface MappingResource {String read()throws IOException;}
    /** C_03198 holds independent lazy modern/legacy caches; loading failure still caches the empty result. */
    public static final class MappingCache {
        private Mappings modern,legacy;
        public Mappings get(boolean sourceModernPredicate,MappingResource resource,Diagnostics diagnostics){
            Mappings cached=sourceModernPredicate?modern:legacy;if(cached!=null)return cached;
            MappingResource required=Objects.requireNonNull(resource,"bundled sound mapping resource");String json=null;
            try{json=required.read();if(json==null)diagnostics.failure("Couldn't find the sound mappings file: lunar:sound_mod/sound_mappings.json",null);}
            catch(Exception e){diagnostics.failure("Loading SoundMappings",e);}
            cached=Mappings.parse(json,sourceModernPredicate,diagnostics);
            if(sourceModernPredicate)modern=cached;else legacy=cached;
            return cached;
        }
    }
    public record Location(String namespace,String path) {
        public Location { Objects.requireNonNull(namespace);Objects.requireNonNull(path); }
        public static Location parse(String text){int i=text.indexOf(':');return new Location(i>0?text.substring(0,i):"minecraft",i<0?text:text.substring(i+1));}
        public String toString(){return namespace+":"+path;}
    }
    public final class Entry {
        public final Location location;
        private int volume=100;
        private String prettyName;
        private final String[] category;
        public final String leaf;
        Entry(Location sound){location=sound;String[] parts=sound.path().split("\\.");category=Arrays.copyOfRange(parts,0,parts.length-1);leaf=parts[parts.length-1];prettyName=capitalize(leaf.replace('_',' '));}
        public int volume(){return volume;} public String prettyName(){return prettyName;} public List<String> categories(){return List.of(category.clone());}
        public String joinedCategory(){return String.join(".",category);} public String categorizedName(){return joinedCategory()+"."+leaf;}
        /** C_03197: disabled/absent-registry case does not update the stored runtime volume. */
        public void setVolume(int value,boolean registryAvailable,Engine engine){if(registryAvailable&&enabled){Objects.requireNonNull(engine,"native sound engine").setPlayingSoundVolume(location,value*0.01F);volume=value;}}
    }
    public sealed interface Node permits Group,VolumeOption { String id(); }
    public static final class Group implements Node {
        private final String id;public final String name;public boolean expanded;
        private final List<Node> children=new ArrayList<>();Group(String id,String name){this.id=id;this.name=name;}
        public String id(){return id;}public List<Node> children(){return Collections.unmodifiableList(children);}
        void sort(){children.sort(Comparator.comparing((Node n)->n instanceof Group?0:1).thenComparing(Node::id));}
        Group child(String segment,String checkId){for(Node n:children)if(n instanceof Group g&&g.id.equals(checkId))return g;Group g=new Group(id+"."+segment,segment);children.add(g);sort();return g;}
    }
    public record VolumeOption(String id,Location location,String name) implements Node { }
    public record Category(String key,String prettyName,String fullPath,int index,Map<String,Category> children) { }
    public record Mappings(Map<Location,String> names,Map<String,Category> categories) {
        /** Missing file returns empty; malformed data retains mappings accumulated before the failure. */
        public static Mappings parse(String json,boolean sourceModernPredicate,Diagnostics diagnostics){Map<Location,String> names=new HashMap<>();Map<String,Category> cats=new HashMap<>();if(json==null)return new Mappings(names,cats);try{Map<String,Object> all=Json.object(Json.parse(json));Map<String,Object> selected=Json.object(all.get(sourceModernPredicate?"modern":"legacy"));for(var e:Json.object(selected.get("name_mappings")).entrySet())names.put(Location.parse(e.getKey()),Json.string(e.getValue()));for(var e:Json.object(selected.get("category_mappings")).entrySet()){Map<String,Object> data=Json.object(e.getValue());Category c=new Category(e.getKey(),Json.string(data.get("pretty_name")),e.getKey(),0,new HashMap<>());cats.put(e.getKey(),c);sub(data,c,1);}}catch(Exception e){diagnostics.failure("Loading SoundMappings",e);}return new Mappings(names,cats);}
        static void sub(Map<String,Object> data,Category parent,int index){if(data.containsKey("sub_mappings"))for(var e:Json.object(data.get("sub_mappings")).entrySet()){Map<String,Object>d=Json.object(e.getValue());Category c=new Category(e.getKey(),Json.string(d.get("pretty_name")),parent.fullPath()+"."+e.getKey(),index,new HashMap<>());sub(d,c,index+1);parent.children().put(c.key(),c);}}
    }
    /** m_16590/91/92: native registered set, independently selected mapping branch, and recursive UI tree. */
    public void initialize(Collection<Location> registered,Mappings mappings){entries=new HashMap<>();for(Location l:registered)entries.put(l,new Entry(l));for(Entry e:entries.values())if(mappings.names.containsKey(e.location))e.prettyName=mappings.names.get(e.location);rename(mappings.categories.values());groups.clear();options.clear();Map<String,Group> roots=new HashMap<>();for(Entry e:entries.values())if(e.category.length!=0){Group g=roots.computeIfAbsent(e.category[0],x->new Group(x,x));String path=e.category[0];for(int i=1;i<e.category.length;i++){path=path+"."+e.category[i];g=g.child(e.category[i],path);}g.children.add(new VolumeOption(e.location.toString(),e.location,e.prettyName));g.sort();options.put(e.location,e.volume);}groups.addAll(roots.values());}
    private void rename(Collection<Category> mappings){for(Category c:mappings){for(Entry e:entries.values())if(e.category.length>c.index&&e.category[c.index].equals(c.key))e.category[c.index]=c.prettyName;rename(c.children.values());}}
    static String capitalize(String s){StringBuilder b=new StringBuilder(s.length());boolean next=true;for(int i=0;i<s.length();i++){char c=s.charAt(i);if(Character.isWhitespace(c)){next=true;b.append(c);}else if(next){b.append(Character.toTitleCase(c));next=false;}else b.append(c);}return b.toString();}
    public Map<Location,Entry> entries(){return Collections.unmodifiableMap(Objects.requireNonNull(entries,"initialize native sound registry before options"));}
    public List<Group> groups(){return Collections.unmodifiableList(groups);}public boolean loaded(){return loaded;}
    public int option(Location id){return Objects.requireNonNull(options.get(id),"No UI option for this sound");}
    public void volume(Location id,int value,boolean registryAvailable,Engine engine){int clamped=Math.min(100,Math.max(0,value));Integer old=options.replace(id,clamped);if(old==null)throw new IllegalArgumentException("Uncategorized sound has no slider");if(old!=clamped)entries.get(id).setVolume(clamped,registryAvailable,engine);}
    /** Recovered reload event forces Integer callbacks even when the value is unchanged. */
    public void onSoundReload(boolean registryAvailable,Engine engine){
        for(Node n:orderedNodes())if(n instanceof VolumeOption v)
            entries.get(v.location()).setVolume(options.get(v.location()),registryAvailable,engine);
    }
    public static Path settingsPath(Object sourceProfileRoot,String separator,String profileName){return new File(String.valueOf(sourceProfileRoot)+separator+profileName,FILE_NAME).toPath();}
    public void openFile(Path path,FileOpener opener){Objects.requireNonNull(opener).open(path);}
    public void load(Map<String,Object> main,Path path,Filesystem fs,boolean registryAvailable,Engine engine,Diagnostics diagnostics){
        enabled=Boolean.TRUE.equals(main.get("enabled"));
        if(!fs.exists(path))try{fs.createFile(path);fs.write(path,"{}");}
        catch(IOException e){diagnostics.failure("Creating SoundMod",e);return;}
        try {
            retained=Json.object(Json.parse(fs.read(path)));migrate(retained);
            for(Node node:orderedNodes())try{
                Object value=retained.get(node.id());
                if(node instanceof Group group){
                    if(value!=null&&!(value instanceof Boolean))throw new IllegalArgumentException("Expected boolean");
                    group.expanded=Boolean.TRUE.equals(value);
                }else if(node instanceof VolumeOption option){
                    if(value!=null&&!(value instanceof Number))throw new IllegalArgumentException("Expected number");
                    int number=value==null?100:((Number)value).intValue();
                    if(number<0||number>100)throw new IllegalArgumentException("Volume outside of range [0:100]");
                    volume(option.location(),number,registryAvailable,engine);
                }
            }catch(Exception e){diagnostics.failure("Loading option "+node.id(),e);}
        }catch(IOException e){diagnostics.failure("Loading SoundMod",e);}
        loaded=true;
    }
    private List<Node> orderedNodes(){List<Node> nodes=new ArrayList<>();for(Group g:groups)appendNodes(g,nodes);return nodes;}
    private static void appendNodes(Group group,List<Node> nodes){nodes.add(group);for(Node n:group.children){if(n instanceof Group g)appendNodes(g,nodes);else nodes.add(n);}}
    private void migrate(Map<String,Object> data){
        Object rawVersion=data.get("version");
        int version=data.containsKey("version")?(rawVersion instanceof String s?Integer.parseInt(s):((Number)rawVersion).intValue()):0;
        if(version<0)throw new IndexOutOfBoundsException("Negative settings migration version");
        if(version==0){
            if(data.get("sound_changer_enabled_bl")!=null)data.put("enabled",data.remove("sound_changer_enabled_bl"));
            if(!data.containsKey("options"))for(Location l:entries().keySet()){
                String old=l+"_nr";
                if(data.get(old)!=null)data.put(l.toString(),data.remove(old));
            }
        }
        if(version<=23){
            migrateStrings(data);
            if(data.get("options") instanceof Map)migrateStrings(Json.object(data.get("options")));
        }
    }
    private void migrateStrings(Map<String,Object> data){
        for(Location l:options.keySet())if(data.get(l.toString()) instanceof String s)
            try{data.put(l.toString(),Double.parseDouble(s));}catch(NumberFormatException ignored){}
        for(Group g:groups)migrateGroup(g,data);
    }
    private static void migrateGroup(Group g,Map<String,Object> data){if(data.get(g.id)instanceof String s)data.put(g.id,Boolean.parseBoolean(s));for(Node n:g.children)if(n instanceof Group c)migrateGroup(c,data);}
    public void save(Map<String,Object> main,Path path,Filesystem fs,Diagnostics diagnostics){
        if(!loaded)return;main.put("enabled",enabled);
        Map<String,Object> next=new LinkedHashMap<>();next.put("version",CONFIG_VERSION);Set<String> known=new HashSet<>();
        for(Node node:orderedNodes()){
            known.add(node.id());
            if(node instanceof Group g){if(g.expanded)next.put(g.id,true);}
            else if(node instanceof VolumeOption option){int value=options.get(option.location());if(value!=100)next.put(node.id(),value);}
        }
        retained.forEach((k,v)->{if(!known.contains(k)&&!next.containsKey(k))next.put(k,v);});
        try{fs.write(path,Json.write(next));}catch(IOException e){diagnostics.failure("Saving SoundMod",e);}
    }
    public void reset(boolean registryAvailable,Engine engine){enabled=false;for(Location l:new ArrayList<>(options.keySet()))volume(l,100,registryAvailable,engine);for(Group g:groups)resetGroup(g);}
    private static void resetGroup(Group g){g.expanded=false;for(Node n:g.children)if(n instanceof Group c)resetGroup(c);}
    public void attach(Installer installer){if(registration!=null)throw new IllegalStateException("Already attached");registration=Objects.requireNonNull(Objects.requireNonNull(installer).install(this));}
    public void close()throws Exception{if(registration!=null){AutoCloseable r=registration;registration=null;r.close();}}
}
