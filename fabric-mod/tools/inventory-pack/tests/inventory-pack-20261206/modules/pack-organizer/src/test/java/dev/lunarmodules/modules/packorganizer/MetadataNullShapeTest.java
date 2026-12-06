package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.*;

/** C_03016.load: an absent member and JsonNull have different failure cuts. */
public final class MetadataNullShapeTest {
    private static int checks;
    private static void eq(Object actual,Object expected){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
    private static void same(Object actual,Object expected){checks++;if(actual!=expected)throw new AssertionError("Identity differs");}
    @FunctionalInterface private interface Action {void run() throws Exception;}
    private static void fails(Class<? extends Throwable> expected,Action action){
        checks++;try{action.run();}catch(Throwable failure){if(failure.getClass()==expected)return;throw new AssertionError("Expected "+expected+", got "+failure,failure);}throw new AssertionError("Expected "+expected);
    }
    private static Map<String,Object> map(Object... fields){Map<String,Object> result=new LinkedHashMap<>();for(int i=0;i<fields.length;i+=2)result.put((String)fields[i],fields[i+1]);return result;}
    private static final class Memory implements MetadataManager.Primitives {
        Object remote,disk;boolean hasDisk;int requests,parses,reads,closes,writes;final List<Throwable> diagnostics=new ArrayList<>();
        public Future<MetadataManager.Response> request(){requests++;return CompletableFuture.completedFuture(new MetadataManager.Response(200,"remote"));}
        public Object parse(Reader input,boolean lenient){parses++;return lenient?remote:disk;}
        public boolean exists(Path file){return hasDisk;}
        public Reader reader(Path file){reads++;return new StringReader("disk"){@Override public void close(){closes++;super.close();}};}
        public boolean createFile(Path file){return true;}
        public void directories(Path directory){throw new AssertionError("No generation");}
        public Writer writer(Path file){writes++;return new StringWriter();}
        public String translate(String path,String key){return key;}
        public void diagnostic(Throwable failure){diagnostics.add(failure);}
        public void exit(int status){throw new AssertionError("No exit");}
    }
    private static Map<String,Object> raw(MetadataManager manager){Map<String,Object> saved=map();manager.save(saved);return saved;}
    private static Map<String,Object> seed(MetadataManager manager) throws IOException {
        Map<String,Object> mods=map("retained",map());manager.load(map("mods",mods));return mods;
    }
    private static void retained(MetadataManager manager,Map<String,Object> mods,FeatureMetadata.Entry entry){
        same(raw(manager).get("mods"),mods);same(manager.entries().get("retained"),entry);eq(manager.entries().size(),1);
    }
    private static void direct() throws Exception {
        Memory io=new Memory();MetadataManager manager=new MetadataManager(null,false,io);Map<String,Object> mods=seed(manager);FeatureMetadata.Entry entry=manager.entries().get("retained");int writes=io.writes;
        fails(NullPointerException.class,()->manager.load(map()));retained(manager,mods,entry);
        fails(IllegalStateException.class,()->manager.load(map("mods",null)));retained(manager,mods,entry);
        for(Object value:List.of(7,false,"text",List.of())){fails(IllegalStateException.class,()->manager.load(map("mods",value)));retained(manager,mods,entry);}
        eq(io.writes,writes);eq(io.diagnostics.size(),0);
        Map<String,Object> empty=map();manager.load(map("mods",empty));same(raw(manager).get("mods"),empty);eq(manager.entries().size(),0);eq(io.writes,writes+1);
    }
    private static void remote() throws Exception {
        for(boolean nullRoot:new boolean[]{false,true}){
            Memory io=new Memory();MetadataManager manager=new MetadataManager(null,false,io);Map<String,Object> mods=seed(manager);FeatureMetadata.Entry entry=manager.entries().get("retained");int writes=io.writes;
            io.remote=nullRoot?null:map("mods",null);manager.request();eq(manager.pending(),true);
            fails(nullRoot?NullPointerException.class:IllegalStateException.class,()->manager.get("retained"));
            eq(manager.pending(),false);retained(manager,mods,entry);eq(io.requests,1);eq(io.parses,1);eq(io.reads,0);eq(io.writes,writes);eq(io.diagnostics.size(),0);
            same(manager.get("retained"),entry);eq(io.parses,1);
        }
        Memory io=new Memory();MetadataManager manager=new MetadataManager(null,false,io);seed(manager);
        io.remote=map();io.hasDisk=true;io.disk=map("mods",map("fallback",map()));manager.request();
        same(manager.get("retained"),MetadataManager.EMPTY);eq(manager.entries().containsKey("fallback"),true);eq(manager.pending(),false);eq(io.parses,2);eq(io.reads,1);eq(io.closes,1);eq(io.diagnostics.size(),0);
    }
    private static void fallback() throws Exception {
        for(boolean missing:new boolean[]{false,true}){
            Memory io=new Memory();MetadataManager manager=new MetadataManager(null,false,io);Map<String,Object> mods=seed(manager);FeatureMetadata.Entry entry=manager.entries().get("retained");int writes=io.writes;
            io.hasDisk=true;io.disk=missing?map():map("mods",null);
            eq(manager.loadFallback(),false);retained(manager,mods,entry);eq(io.reads,1);eq(io.closes,1);eq(io.writes,writes);eq(io.diagnostics.size(),1);
            eq(io.diagnostics.get(0).getClass(),missing?NullPointerException.class:IllegalStateException.class);
        }
    }
    public static void main(String[] args) throws Exception {direct();remote();fallback();System.out.println("MetadataNullShapeTest: "+checks+" checks");}
}
