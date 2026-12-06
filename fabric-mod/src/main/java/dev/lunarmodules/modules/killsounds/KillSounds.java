package dev.lunarmodules.modules.killsounds;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import java.util.function.*;

/** KillSounds, child selection and watcher ownership. No real audio/filesystem implementation is installed. */
public final class KillSounds implements AutoCloseable {
    public static final String ID="KILL_SOUNDS";public static final long MAX_FILE_BYTES=1048576L;
    public static final String OPEN_FOLDER_KEY="openSoundFolder",PREVIEW_KEY="previewSoundButton";
    public static final float BUTTON_WIDTH=120.0F;
    public enum Type {PLAYER_KILL,MELEE_KILL,BOW_KILL,ROD_KILL,THROWABLE_KILL,BEDWARS_WIN}
    public static final class Settings {
        public final Type type;public boolean enabled;private int volume=100;private String fileName;
        private List<String> choices=List.of();Settings(Type type){this.type=type;}
        public String childId(){return "KILL_SOUND_"+type+"_CHILD";}public int volume(){return volume;}public String fileName(){return fileName;}public List<String> choices(){return choices;}
        public void volume(int n){volume=Math.min(100,Math.max(0,n));}public void fileName(String s){fileName=s;}public boolean hasFile(){return fileName!=null&&!fileName.isEmpty();}public boolean controlsHidden(){return choices.isEmpty();}
        void update(List<String> names){choices=names;if(names.isEmpty())fileName="";else if(!names.contains(fileName))fileName=names.get(0);}
    }
    public interface Filesystem { boolean exists(Path path);boolean mkdir(Path path);List<Path> list(Path directory)throws IOException;long size(Path file)throws IOException; }
    public interface Audio { Object playMp3FromUrl(String uri,float volume,boolean repeat,boolean sourceFourthFlag)throws Exception; }
    public interface Diagnostics {void failure(String message,Exception cause);}
    /** true iff already on the main thread; otherwise the adapter queues the supplied retry and returns false. */
    public interface MainThread {boolean ensure(Runnable retry);}
    public interface PollingWatch extends AutoCloseable { List<?> pollEvents();void close()throws Exception; }
    public interface WatchFactory {PollingWatch open(Path directory,List<String> kinds)throws Exception;}
    public interface Task {void cancel(boolean interrupt);}
    public interface Scheduler {Task fixedRate(Runnable action,long initialSeconds,long periodSeconds);}
    public interface FolderOpener {void open(Path directory);}
    public interface Installer {AutoCloseable install(KillSounds module,KillEvents events);}
    public boolean enabled;
    private final EnumMap<Type,Settings> settings=new EnumMap<>(Type.class);
    private final Supplier<Path> profileRoot;private final Filesystem fs;private final Audio audio;private final Diagnostics diagnostics;private final MainThread main;
    private PollingWatch watch;private Task pollTask;private AutoCloseable registration;
    public KillSounds(Supplier<Path> profileRoot,Filesystem fs,Audio audio,Diagnostics diagnostics,MainThread main){this.profileRoot=Objects.requireNonNull(profileRoot);this.fs=Objects.requireNonNull(fs);this.audio=Objects.requireNonNull(audio);this.diagnostics=Objects.requireNonNull(diagnostics);this.main=Objects.requireNonNull(main);for(Type type:Type.values())settings.put(type,new Settings(type));}
    public Settings settings(Type type){return settings.get(type);}
    public Path directory(){Path path=Objects.requireNonNull(profileRoot.get()).resolve("killsounds");if(!fs.exists(path)&&!fs.mkdir(path))diagnostics.failure("Could not create directory for kill sound folder!",null);return path;}
    public void openFolder(FolderOpener opener){Objects.requireNonNull(opener).open(directory());}
    public void refresh(){if(!main.ensure(this::refresh))return;List<String> names=new ArrayList<>();Path dir=directory();List<Path> files;try{files=fs.list(dir);}catch(IOException e){files=null;}if(files!=null)for(Path p:files){String name=p.getFileName().toString();int i=name.lastIndexOf('.');String extension=i<0?"":name.substring(i+1);if(!extension.equals("mp3")&&!extension.equals("wav"))continue;try{if(fs.size(p)<=MAX_FILE_BYTES)names.add(name);}catch(IOException e){diagnostics.failure("Could not get file size!",e);}}List<String> shared=Collections.unmodifiableList(names);for(Settings s:settings.values())s.update(shared);}
    /** The direct source method gates the child only; event subscription supplies the parent/effective gate. */
    public boolean play(Type type){return play(type,false);}
    public boolean preview(Type type){return play(type,true);}
    private boolean play(Type type,boolean force){Settings s=settings.get(type);if((s.enabled||force)&&s.hasFile()&&s.volume>0){try{Path path=directory().resolve(s.fileName);float factor=s.volume/100.0F;audio.playMp3FromUrl(path.toUri().toString(),factor,false,false);}catch(Exception e){diagnostics.failure("Could not play kill sound!",e);return false;}return true;}return false;}
    public void onProfileOpen(WatchFactory factory,Scheduler scheduler){closeWatcher(true);try{watch=Objects.requireNonNull(factory).open(directory(),List.of("ENTRY_CREATE","ENTRY_DELETE","ENTRY_MODIFY","OVERFLOW"));PollingWatch current=watch;pollTask=Objects.requireNonNull(scheduler).fixedRate(()->{List<?> events=current.pollEvents();if(!events.isEmpty())refresh();},0,1);}catch(Exception e){diagnostics.failure("Could not create watch service!",e);}refresh();}
    private void closeWatcher(boolean clear){if(pollTask!=null)pollTask.cancel(false);if(watch!=null)try{watch.close();}catch(Exception e){diagnostics.failure("Could not close watch service!",e);}if(clear){pollTask=null;watch=null;}}
    public void load(Map<String,Object> config){
        enabled=Boolean.TRUE.equals(config.get("enabled"));
        for(Settings s:settings.values()){
            Map<String,Object> child=config.get(s.childId())instanceof Map?Json.object(config.get(s.childId())):Map.of();
            s.enabled=Boolean.TRUE.equals(child.get("enabled"));
            Map<String,Object> options=child.get("options")instanceof Map?Json.object(child.get("options")):Map.of();
            try{
                Object value=options.get("volume");
                if(value!=null&&!(value instanceof Number))throw new IllegalArgumentException("Expected numeric volume");
                int number=value==null?100:((Number)value).intValue();
                if(number<0||number>100)throw new IllegalArgumentException("Volume outside of range [0:100]");
                s.volume(number);
            }catch(Exception e){diagnostics.failure("Loading option "+s.childId()+".volume",e);}
            try{
                Object value=options.get("soundFileName");
                if(value!=null&&!(value instanceof String))throw new IllegalArgumentException("Expected soundFileName string");
                s.fileName((String)value);
            }catch(Exception e){diagnostics.failure("Loading option "+s.childId()+".soundFileName",e);}
        }
        refresh();
    }
    public Map<String,Object> save(){Map<String,Object> config=new LinkedHashMap<>();config.put("enabled",enabled);for(Settings s:settings.values()){Map<String,Object> c=new LinkedHashMap<>(),o=new LinkedHashMap<>();c.put("enabled",s.enabled);if(s.volume!=100)o.put("volume",s.volume);if(s.fileName!=null)o.put("soundFileName",s.fileName);if(!o.isEmpty())c.put("options",o);config.put(s.childId(),c);}return config;}
    public void reset(){enabled=false;for(Settings s:settings.values()){s.enabled=false;s.volume=100;s.fileName=null;}}
    public void attach(Installer installer,KillEvents events){if(registration!=null)throw new IllegalStateException("Already attached");registration=Objects.requireNonNull(Objects.requireNonNull(installer).install(this,Objects.requireNonNull(events)));}
    public void close()throws Exception{closeWatcher(true);if(registration!=null){AutoCloseable r=registration;registration=null;r.close();}}
}
