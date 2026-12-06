package dev.lunarmodules.modules.packorganizer;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

/** All effects are in-memory tokens/streams. No network, profile dirs or exit. */
public final class MetadataManagerTest {
    private static int checks;
    private static void eq(Object actual,Object expected){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(actual+" != "+expected);}
    private static void yes(boolean value){eq(value,true);}
    @FunctionalInterface private interface Action {void run() throws Exception;}
    private static Throwable fail(Class<? extends Throwable> type,Action action){checks++;try{action.run();}catch(Throwable error){if(type.isInstance(error))return error;throw new AssertionError(type.toString(),error);}throw new AssertionError("Expected "+type);}
    private static Map<String,Object> map(Object... fields){Map<String,Object> result=new LinkedHashMap<>();for(int i=0;i<fields.length;i+=2)result.put((String)fields[i],fields[i+1]);return result;}
    private static Map<String,Object> entry(String path){return map(MetadataManager.ALIASES,List.of("alias"),MetadataManager.CATEGORIES,List.of("hud"),MetadataManager.LANGUAGE,path,"unknown",5);}
    static final class Memory implements MetadataManager.Primitives {
        final List<String> trace=new ArrayList<>();final Map<String,Object> parsed=new HashMap<>();final Map<String,String> files=new LinkedHashMap<>();final Map<String,Sink> sinks=new LinkedHashMap<>();
        final Set<String> present=new HashSet<>();Future<MetadataManager.Response> future=CompletableFuture.completedFuture(new MetadataManager.Response(200,"remote"));
        String failingWrite,failingCreate;boolean requestFailure,suppress,create=true;int requests,parses,diagnostics,exits,clientReads;String translatingDescription="description";Object unrestricted;
        public Future<MetadataManager.Response> request() throws Exception {trace.add("request");requests++;if(requestFailure)throw new IOException("request");return future;}
        public Object parse(Reader reader,boolean lenient){
            try{StringWriter result=new StringWriter();reader.transferTo(result);String text=result.toString();trace.add("parse:"+lenient+":"+text);parses++;Object value=parsed.get(text);if(value instanceof RuntimeException failure)throw failure;return value;}catch(IOException error){throw new UncheckedIOException(error);}
        }
        public boolean exists(Path path){trace.add("exists:"+path);return present.contains(path.toString())||files.containsKey(path.toString());}
        public Reader reader(Path path) throws IOException {trace.add("reader:"+path);if(!files.containsKey(path.toString()))throw new IOException("missing");return new StringReader(files.get(path.toString())){
            public void close(){trace.add("reader-close:"+path);super.close();}
        };}
        public boolean createFile(Path path) throws IOException {trace.add("create:"+path);if(path.toString().equals(failingCreate))throw new IOException("create");if(create)present.add(path.toString());return create;}
        public void directories(Path path){trace.add("directories:"+path);}
        public Writer writer(Path path) throws IOException {trace.add("writer:"+path);if(path.toString().equals(failingWrite))throw new IOException("write");Sink sink=new Sink(path.toString());sinks.put(path.toString(),sink);return sink;}
        public List<String> list(Path path){trace.add("list:"+path);String prefix=path+java.io.File.separator;return files.keySet().stream().filter(k->k.startsWith(prefix)).map(k->k.substring(prefix.length())).toList();}
        public String translate(String path,String key){trace.add("translate:"+key);return key.equals("name")?"Pack Organizer":translatingDescription;}
        public MetadataManager.Client client(){clientReads++;return suppress?new MetadataManager.Client(){public MetadataManager.Features features(){return ()->true;}public Object unrestrictedManager(){return unrestricted;}}:null;}
        public void diagnostic(Throwable failure){trace.add("diagnostic:"+failure.getClass().getSimpleName());diagnostics++;}
        public void exit(int status){trace.add("exit:"+status);exits++;}
        final class Sink extends StringWriter {final String path;boolean closed;Sink(String path){this.path=path;}public void close(){trace.add("close:"+path);closed=true;files.put(path,toString());}}
    }
    private static PackOrganizer pack(MetadataManager manager){PackOrganizer result=new PackOrganizer(new OwnerLifecycle.Runtime(){public MetadataManager metadataManager(){return manager;}},new KeyClashes(()->false,()->{}));result.initialize();return result;}
    private static void consumption() throws Exception {
        Memory io=new Memory();io.parsed.put("remote",map("mods",map(PackOrganizer.ID,entry("remote.%s"))));MetadataManager manager=new MetadataManager(null,true,io);
        eq(io.requests,1);yes(manager.pending());FeatureMetadata.Entry got=manager.get(PackOrganizer.ID);eq(got.languageRoot("id"),"remote.id");eq(got.aliases(),Set.of("alias"));eq(got.categoryChanges(),Set.of("hud"));eq(io.parses,1);eq(manager.pending(),false);
        eq(manager.get("missing"),MetadataManager.EMPTY);eq(io.parses,1);yes(io.sinks.get(MetadataManager.FALLBACK).closed);
        Map<String,Object> saved=map();manager.save(saved);yes(((Map<?,?>)saved.get("mods")).containsKey(PackOrganizer.ID));
        for(int status:new int[]{201,404,500}){
            io=new Memory();io.future=CompletableFuture.completedFuture(new MetadataManager.Response(status,"bad"));io.files.put(MetadataManager.FALLBACK,"disk");io.parsed.put("disk",map("mods",map("x",entry("fallback"))));manager=new MetadataManager("",true,io);
            eq(manager.get("x").languagePath(),"fallback");eq(io.parses,1);yes(io.trace.contains("parse:false:disk"));eq(manager.pending(),false);yes(io.trace.indexOf("writer:"+MetadataManager.FALLBACK)<io.trace.indexOf("reader-close:"+MetadataManager.FALLBACK));
        }
        io=new Memory();io.parsed.put("remote",map("unused",true));io.files.put(MetadataManager.FALLBACK,"disk");io.parsed.put("disk",map("mods",map("x",entry("local"))));manager=new MetadataManager(null,true,io);eq(manager.get("x").languagePath(),"local");eq(io.parses,2);
        io=new Memory();io.requestFailure=true;manager=new MetadataManager(null,true,io);eq(io.diagnostics,1);eq(manager.pending(),false);eq(manager.get("x"),MetadataManager.EMPTY);
        for(boolean interrupted:new boolean[]{false,true}){
            io=new Memory();io.future=new Future<>(){
                public boolean cancel(boolean b){return false;}public boolean isCancelled(){return false;}public boolean isDone(){return true;}
                public MetadataManager.Response get() throws InterruptedException,ExecutionException {if(interrupted)throw new InterruptedException();throw new ExecutionException(new IOException());}
                public MetadataManager.Response get(long n,TimeUnit unit) throws InterruptedException,ExecutionException {return get();}
            };manager=new MetadataManager(null,true,io);eq(manager.get("x"),MetadataManager.EMPTY);eq(io.diagnostics,1);eq(manager.pending(),false);eq(Thread.currentThread().isInterrupted(),false);
        }
        for(Object response:new Object[]{null,4,map("mods",7),map("mods",map("x",map(MetadataManager.ALIASES,7))),new IllegalArgumentException("parser")}){
            io=new Memory();io.parsed.put("remote",response);manager=new MetadataManager(null,true,io);MetadataManager current=manager;fail(RuntimeException.class,()->current.get("x"));eq(manager.pending(),false);eq(io.diagnostics,0);eq(io.trace.stream().anyMatch(t->t.startsWith("reader:")),false);
        }
        io=new Memory();io.future=CompletableFuture.failedFuture(new IllegalStateException());manager=new MetadataManager(null,true,io);manager.get("x");eq(io.diagnostics,1);eq(manager.pending(),false);
        io=new Memory();io.future=CompletableFuture.completedFuture(null);manager=new MetadataManager(null,true,io);MetadataManager nullResponse=manager;fail(NullPointerException.class,()->nullResponse.get("x"));eq(manager.pending(),false);
        io=new Memory();io.future=new CompletableFuture<>();((CompletableFuture<?>)io.future).cancel(false);manager=new MetadataManager(null,true,io);MetadataManager cancelled=manager;fail(CancellationException.class,()->cancelled.get("x"));eq(io.diagnostics,0);eq(manager.pending(),false);
    }
    private static void publication() throws Exception {
        Memory io=new Memory();MetadataManager manager=new MetadataManager(null,false,io);manager.entries().put("stale",MetadataManager.EMPTY);
        Map<String,Object> mods=map("good",entry("ok"),"bad",map(MetadataManager.ALIASES,3),"unreached",entry("no"));
        fail(IllegalStateException.class,()->manager.load(map("mods",mods)));eq(manager.entries().keySet(),Set.of("good"));eq(io.sinks.size(),0);
        Map<String,Object> output=map("untouched",true);manager.save(output);yes(output.get("mods")==mods);mods.put("later",null);yes(((Map<?,?>)output.get("mods")).containsKey("later"));
        manager.load(map("mods",map("null",null,"empty",map(),"coerced",map(MetadataManager.ALIASES,Arrays.asList(1,true,null,1),MetadataManager.LANGUAGE,32))));eq(manager.get("null"),null);eq(manager.get("missing"),MetadataManager.EMPTY);eq(manager.get("coerced").languagePath(),"32");eq(manager.get("coerced").aliases(),new HashSet<>(Arrays.asList("1","true",null)));
        manager.load(map("mods",map("order",map(MetadataManager.ALIASES,List.of("z","a","b","z")))));eq(new ArrayList<>(manager.get("order").aliases()),List.of("z","a","b"));
        io.suppress=true;int writes=io.sinks.size();manager.load(map("mods",map()));eq(io.sinks.size(),writes);
        io.sinks.clear();io.clientReads=0;manager.saveFallback();eq(io.sinks.size(),0);eq(io.clientReads,4);io.unrestricted=manager;manager.saveFallback();eq(io.sinks.size(),1);io.unrestricted=null;
        io.suppress=false;io.create=false;io.present.clear();io.files.clear();io.sinks.clear();manager.load(map("mods",map()));eq(io.sinks.size(),0);
        io.create=true;io.failingWrite=MetadataManager.FALLBACK;manager.load(map("mods",map("x",entry("still"))));eq(manager.get("x").languagePath(),"still");eq(io.diagnostics,1);
        Memory failures=new Memory();failures.parsed.put("remote",map("mods",map("x",entry("http"))));failures.files.put(MetadataManager.FALLBACK,"disk");failures.parsed.put("disk",map("mods",map("local",entry("disk"))));
        MetadataManager checked=new MetadataManager(null,true,failures){protected FeatureMetadata.Entry decodeEntry(Object value) throws IOException {if(MetadataManager.object(value).get(MetadataManager.LANGUAGE).equals("http"))throw new IOException("decode");return super.decodeEntry(value);}};
        eq(checked.get("local").languagePath(),"disk");eq(failures.diagnostics,1);eq(checked.pending(),false);
        for(Object disk:Arrays.asList(null,3,map("mods",3),new IllegalArgumentException("parse"))){Memory primitive=new Memory();primitive.files.put(MetadataManager.FALLBACK,"disk");primitive.parsed.put("disk",disk);MetadataManager fallback=new MetadataManager(null,false,primitive);eq(fallback.loadFallback(),disk==null||disk instanceof Integer);yes(primitive.trace.contains("reader-close:"+MetadataManager.FALLBACK));}
        manager.close();eq(manager.entries().size(),0);Map<String,Object> closed=map();manager.save(closed);yes(closed.containsKey("mods"));eq(closed.get("mods"),null);eq(io.exits,0);
        Memory waiting=new Memory();MetadataManager pending=new MetadataManager(null,true,waiting);pending.close();yes(pending.pending());waiting.parsed.put("remote",map("mods",map("x",entry("reopened"))));eq(pending.get("x").languagePath(),"reopened");
    }
    private static void generation() throws Exception {
        Memory io=new Memory();MetadataManager manager=new MetadataManager("out",true,io);eq(io.requests,0);eq(manager.get("x"),MetadataManager.EMPTY);yes(manager.generating());PackOrganizer pack=pack(manager);
        eq(pack.owner().traits().get(OwnerTraits.DETAILS).languagePath(),"features.PACK_ORGANIZER.details");
        pack.enabledSetting.set(false);pack.showIncompatibleSetting.set(false);pack.showIncompatibleSetting.flagTwo(true);manager.collect(Set.of(pack.owner()));eq(manager.generation().options(PackOrganizer.ID),List.of(pack.enabledSetting));
        pack.showIncompatibleSetting.flagTwo(false);manager.collect(Set.of(pack.owner()));eq(manager.generation().options(PackOrganizer.ID),List.of(pack.enabledSetting,pack.showIncompatibleSetting));
        pack.showIncompatibleSetting.hiddenWhen(()->true);yes(MetadataManager.eligible(pack.showIncompatibleSetting));eq(MetadataManager.eligible(new Setting<>("s",new Setting.Codec<String>(){public Setting.Result<String> decode(Object x){return Setting.Result.success(x.toString());}public Setting.Result<Object> encode(String x){return Setting.Result.success(x);}},"string","x")),false);
        OwnerLifecycle.Details none=new OwnerLifecycle.Details("x",new OwnerLifecycle.Runtime(){},Set.of(new FeatureMetadata.Categories(false).none),Set.of(),Set.of(),false,null,null);
        int size=manager.entries().size();manager.collect("excluded",pack.owner(),none);eq(manager.entries().size(),size);eq(manager.generation().registered().containsKey("excluded"),false);
        manager.collect("withoutDetails",pack.owner(),null);eq(manager.entries().get("withoutDetails").aliases(),Set.of());manager.entries().remove("withoutDetails");manager.generation().registered().remove("withoutDetails");
        manager.close();eq(io.exits,1);yes(io.trace.get(io.trace.size()-1).equals("exit:0"));
        String api=io.files.get(Path.of("out/api/com/lunarclient/apollo/mods/impl/ModPackOrganizer.java").toString());yes(api.contains("SHOW_INCOMPATIBLE"));yes(api.contains(".defaultValue(true)"));yes(api.contains(".node(\"pack-organizer\", \"show-incompatible\")"));
        String docs=io.files.get(Path.of("out/docs/developers/mods/packorganizer.mdx").toString());yes(docs.contains("Default: `false`"));yes(docs.indexOf("ENABLED")<docs.indexOf("SHOW_INCOMPATIBLE"));eq(io.files.get(Path.of("out/docs/developers/mods/_meta.json").toString()),"{\n    \"packorganizer\": \"PackOrganizer\"\n}");
        Memory.Sink metadata=io.sinks.values().stream().filter(s->s.path.endsWith("mod_metadata.json")).findFirst().orElseThrow();eq(metadata.closed,false);yes(metadata.toString().contains("mods"));eq(manager.entries().size(),1);
        int firstApi=index(io.trace,"writer:","ModPackOrganizer.java"),firstDocs=index(io.trace,"writer:","_meta.json"),metadataWrite=index(io.trace,"writer:","mod_metadata.json");yes(metadataWrite<firstApi);yes(firstApi<firstDocs);manager.close();eq(io.exits,2);
        Memory failure=new Memory();MetadataManager failed=new MetadataManager("failure",true,failure);PackOrganizer p=pack(failed);failed.collect(Set.of(p.owner()));failure.failingWrite=Path.of("failure/api/com/lunarclient/apollo/mods/impl/ModPackOrganizer.java").toString();Throwable wrapped=fail(RuntimeException.class,failed::close);yes(wrapped.getCause() instanceof IOException);eq(failure.exits,0);eq(failure.trace.stream().anyMatch(t->t.contains("_meta.json")),false);
        failure=new Memory();MetadataManager continueAfterMetadata=new MetadataManager("out",true,failure);p=pack(continueAfterMetadata);continueAfterMetadata.collect(Set.of(p.owner()));failure.failingWrite=Path.of(".").normalize().toAbsolutePath().resolve("mod_metadata.json").toString();continueAfterMetadata.close();eq(failure.diagnostics,1);eq(failure.exits,1);
        failure=new Memory();MetadataManager docFailed=new MetadataManager("out",true,failure);p=pack(docFailed);docFailed.collect(Set.of(p.owner()));failure.failingWrite=Path.of("out/docs/developers/mods/packorganizer.mdx").toString();fail(RuntimeException.class,docFailed::close);eq(failure.exits,0);eq(failure.sinks.get(Path.of("out/docs/developers/mods/_meta.json").toString()).closed,false);
        Memory normalIo=new Memory();MetadataManager normal=new MetadataManager(null,false,normalIo);PackOrganizer normalPack=pack(normal);fail(NullPointerException.class,()->normal.collect(Set.of(normalPack.owner())));yes(normal.entries().containsKey(PackOrganizer.ID));
        eq(MetadataGeneration.className("PACK.ORGANIZER"),"PackOrganizer");eq(MetadataGeneration.constant("showIncompatible"),"SHOW_INCOMPATIBLE");eq(MetadataGeneration.constant("aBC_d"),"A_BC_D");
    }
    private static int index(List<String> trace,String prefix,String suffix){for(int i=0;i<trace.size();i++)if(trace.get(i).startsWith(prefix)&&trace.get(i).endsWith(suffix))return i;return -1;}
    public static void main(String[] args) throws Exception {consumption();publication();generation();System.out.println("MetadataManagerTest: "+checks+" checks");}
}
