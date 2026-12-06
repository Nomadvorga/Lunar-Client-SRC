package dev.lunarmodules.modules.tiertagger;

import java.awt.Color;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

/** Recovered providers, payload decoding, config metadata and C_04932 fetch policy. */
public final class TierData {
    private TierData() {}
    public enum Source {
        PVPTIERS_COM("pvptiers","pvptiers.com"), MCTIERS_COM("mctiersCom","mctiers.com"),
        SUBTIERS("subtiers","subtiers.net"), TIERTESTS("tiertests",null);
        public final String id,host;
        Source(String id,String host){this.id=id;this.host=host;}
    }
    public record Mode(String apiName,String niceName,String icon,int color) {
        public static final Mode NONE=new Mode("none","None",null,0);
        @Override public boolean equals(Object o){return o==this||o instanceof Mode m&&Objects.equals(m.apiName,apiName);}
        @Override public int hashCode(){return Objects.hash(apiName);}
        @Override public String toString(){return apiName;}
    }
    public record Ranking(Mode gameMode,int tier,int pos,int peakTier,int peakPos,long attained,boolean retired) {}
    public enum Region {
        NA(14244970),EU(9040284),AS(11501457),SA(6147292),ME(15061894),AU(14003584),AF(12409789);
        public final int color;Region(int color){this.color=color;}
        public static Region fromString(String s){String[] parts=s.split("_");if(parts.length==1)return valueOf(parts[0].substring(0,2));StringBuilder out=new StringBuilder();for(String p:parts)out.append(p.charAt(0));return valueOf(out.toString());}
    }
    public record Profile(UUID id,String username,Region region,int points,int overall,Map<Mode,Ranking> rankings) {
        public Profile { rankings=Collections.unmodifiableMap(new HashMap<>(rankings)); }
        public static Profile empty(UUID id){return new Profile(id,null,null,-1,-1,Map.of());}
        public Ranking highest(){return rankings.values().stream().min(Comparator.comparingInt(r->r.tier*2+r.pos)).orElse(null);}
    }
    public record TierFormat(String apiName,String displayName,int tier,int pos) {}
    @FunctionalInterface public interface VersionResolver { OptionalInt ordinal(String id); }
    @FunctionalInterface public interface Files { String read(String path) throws Exception; }
    public static final class Metadata {
        private final int version,invalidVersionFallbackOrdinal;
        private final VersionResolver versions;
        private final Consumer<String> log;
        private final EnumMap<Source,List<Mode>> fallback=new EnumMap<>(Source.class);
        private final EnumMap<Source,Map<String,String>> icons=new EnumMap<>(Source.class);
        private final EnumMap<Source,Map<String,Integer>> colors=new EnumMap<>(Source.class);
        private final EnumSet<Source> loaded=EnumSet.noneOf(Source.class);
        private final Map<String,TierFormat> formats=new HashMap<>();
        private String apiUrl,legacyEndpoint,modernEndpoint,tierEndpoint;
        public Metadata(int version,VersionResolver versions,int invalidVersionFallbackOrdinal,Consumer<String> log){
            this.version=version;this.versions=Objects.requireNonNull(versions);this.invalidVersionFallbackOrdinal=invalidVersionFallbackOrdinal;this.log=Objects.requireNonNull(log);
            for(Source s:Source.values()){fallback.put(s,new ArrayList<>());icons.put(s,new HashMap<>());colors.put(s,new HashMap<>());}
        }
        /** Original constructor initializes MCTiers, SubTiers, TierTests, in one try block. */
        public void initialize(Files files,Consumer<Throwable> errors){try{for(String key:List.of("mctiers","subtiers","tiertests")){String json=files.read("tier-tagger.json");if(json==null){log.accept("Unable to load tier-tagger.json, file doesn't exist");continue;}Object root=Json.parse(json);if(root instanceof Map<?,?>)loadSection(Json.object(root),key);else log.accept("Unable to load tier-tagger.json, not a json object");}}catch(Throwable t){errors.accept(t);}}
        public void load(String json){Map<String,Object> root=Json.object(Json.parse(json));for(String key:List.of("mctiers","subtiers","tiertests"))loadSection(root,key);}
        private void loadSection(Map<String,Object> root,String key){
            if(!root.containsKey(key)){log.accept("No "+key+" entry in tier tagger data!");return;}
            Map<String,Object> section=Json.object(root.get(key));
            Source source=switch(key){case "mctiers"->Source.MCTIERS_COM;case "subtiers"->Source.SUBTIERS;default->Source.TIERTESTS;};
            if(source==Source.TIERTESTS){
                if((apiUrl=endpoint(section,"apiUrl"))==null||(legacyEndpoint=endpoint(section,"gamemodesEndpointLegacy"))==null||(modernEndpoint=endpoint(section,"gamemodesEndpointModern"))==null||(tierEndpoint=endpoint(section,"tierEndpoint"))==null)return;
            }
            if(section.containsKey("gameModeData"))for(var entry:Json.object(section.get("gameModeData")).entrySet()){
                Map<String,Object> data=Json.object(entry.getValue());String name=entry.getKey().toLowerCase(Locale.ROOT);
                String icon=icon(data);if(icon!=null)icons.get(source).put(name,icon);else log.accept("Missing icon for "+name);
                if(data.containsKey("color"))colors.get(source).put(name,hex(Json.string(data.get("color"))));else log.accept("Missing color for "+name);
            }
            if(source==Source.MCTIERS_COM){
                icons.get(Source.PVPTIERS_COM).putAll(icons.get(source));colors.get(Source.PVPTIERS_COM).putAll(colors.get(source));
                modes(section,"fallbackGameModes_com",Source.MCTIERS_COM);modes(section,"fallbackGameModes_io",Source.PVPTIERS_COM);
                loaded.add(Source.PVPTIERS_COM);
            } else {
                if(source==Source.TIERTESTS&&section.containsKey("mcTiersFormat"))for(var e:Json.object(section.get("mcTiersFormat")).entrySet()){
                    Map<String,Object> v=Json.object(e.getValue());formats.put(e.getKey().toLowerCase(Locale.ROOT),new TierFormat(e.getKey(),Json.string(v.get("displayName")),Json.integer(v.get("tier")),Json.integer(v.get("pos"))));
                }
                modes(section,source==Source.TIERTESTS&&version>1?"fallbackGameModesModern":"fallbackGameModes",source);
            }
            loaded.add(source);
        }
        private void modes(Map<String,Object> section,String key,Source source){if(!section.containsKey(key)){log.accept("No "+key);return;}for(var e:Json.object(section.get(key)).entrySet())fallback.get(source).add(new Mode(e.getKey(),Json.string(e.getValue()),icon(source,e.getKey()),color(source,e.getKey())));}
        private String endpoint(Map<String,Object> m,String key){if(!Json.primitive(m.get(key))){log.accept("No "+key);return null;}String s=Json.string(m.get(key));if(s.startsWith("/"))s=s.substring(1);if(!s.endsWith("/"))s+="/";return s;}
        private String icon(Map<String,Object> m){
            if(!m.containsKey("icon"))return null;Object o=m.get("icon");if(!(o instanceof Map<?,?>))return Json.string(o);
            Map<String,Object> icon=Json.object(o);if(!icon.containsKey("minVersion"))return Json.string(icon.get("value"));
            String name=Json.string(icon.get("minVersion"));OptionalInt v=versions.ordinal(name);if(v.isEmpty())log.accept("Invalid MinecraftVersion? "+name);
            if(version>=v.orElse(invalidVersionFallbackOrdinal))return Json.string(icon.get("value"));
            if(icon.containsKey("orElse"))return Json.string(icon.get("orElse"));log.accept("Missing 'orElse' in icon object");return null;
        }
        public static int hex(String s){if(s.startsWith("#"))s=s.substring(1);else if(s.startsWith("0x")||s.startsWith("0X"))s=s.substring(2);if(s.length()==6)s="FF"+s;else if(s.length()!=8)throw new IllegalArgumentException("Invalid hex string: "+s);return (int)Long.parseLong(s,16);}
        public boolean loaded(Source s){return loaded.contains(s);}
        public List<Mode> fallback(Source s){return List.copyOf(fallback.get(s));}
        public String icon(Source s,String key){return icons.get(s).get(key.toLowerCase(Locale.ROOT));}
        public int color(Source s,String key){return colors.get(s).getOrDefault(key.toLowerCase(Locale.ROOT),16777215);}
        public TierFormat tier(String s){return formats.get(s.toLowerCase(Locale.ROOT));}
        public Collection<TierFormat> formats(){return List.copyOf(formats.values());}
        public String display(Ranking r){return formats.values().stream().filter(f->f.tier==r.tier&&f.pos==r.pos).findFirst().map(TierFormat::displayName).orElse(null);}
    }
    public record Request(String url,boolean asynchronous,long timeoutMillis,String userAgent) {}
    public record Response(int status,String body) {}
    public record HttpResult(boolean available,Object json) {}
    @FunctionalInterface public interface Transport { CompletableFuture<Response> send(Request request); }
    /** Scheduling is injected; expiring the derived future never cancels the HTTP operation. */
    @FunctionalInterface public interface TimeoutScheduler { void schedule(long millis,Runnable timeout); }
    public static final class Http {
        private final Transport transport;private final Consumer<String> log;private final String version;
        private final TimeoutScheduler timeouts;
        public Http(Transport transport,String clientVersion,Consumer<String> log,TimeoutScheduler timeouts){this.transport=Objects.requireNonNull(transport,"injected transport");this.version=Objects.requireNonNull(clientVersion);this.log=Objects.requireNonNull(log);this.timeouts=Objects.requireNonNull(timeouts,"injected timeout scheduler");}
        public CompletableFuture<HttpResult> get(String url,boolean async){
            if(url.endsWith("/"))url=url.substring(0,url.length()-1);final String target=url;
            CompletableFuture<Response> future;
            try { future=Objects.requireNonNull(transport.send(new Request(url,async,10000,"LunarClient/"+version))); }
            catch(Exception e){log.accept("httpGet exception "+target);return CompletableFuture.completedFuture(new HttpResult(false,null));}
            // Both paths carry the request timeout; the async path also has thenApply(...).orTimeout(10s).
            CompletableFuture<HttpResult> result=future.handle((response,error)->{
                if(error!=null||response==null){log.accept("httpGet failed: "+target);return new HttpResult(false,null);}
                if(response.status!=200){if(response.status!=404&&response.status!=400)log.accept("httpGet status "+response.status);return new HttpResult(response.status==404||response.status==422||response.status==400,new LinkedHashMap<String,Object>());}
                try{return new HttpResult(true,Json.parse(response.body));}catch(Exception e){log.accept("httpGet json parse failed "+target);return new HttpResult(true,new LinkedHashMap<String,Object>());}
            });
            if(async){timeouts.schedule(10000,()->result.complete(new HttpResult(false,null)));}
            return result;
        }
    }
    public static final class Provider {
        public final Source source;private final Metadata metadata;private final int version;private final boolean remoteModesDisabled;
        private final Http http;private final Executor executor;private final LongSupplier clock;private final Consumer<String> log;
        private volatile List<Mode> remoteModes;private FetchCache<UUID,Profile> cache;
        public Provider(Source source,Metadata metadata,int version,boolean remoteModesDisabled,Http http,Executor executor,LongSupplier clock,Consumer<String> log){this.source=Objects.requireNonNull(source);this.metadata=Objects.requireNonNull(metadata);this.version=version;this.remoteModesDisabled=remoteModesDisabled;this.http=Objects.requireNonNull(http);this.executor=Objects.requireNonNull(executor);this.clock=Objects.requireNonNull(clock);this.log=Objects.requireNonNull(log);}
        public synchronized Profile get(UUID id){if(cache==null)cache=new FetchCache<>(this::fetch,executor,clock,t->log.accept("Fetch thread task "+source+": "+t));return cache.get(id);}
        public synchronized boolean pump(){return cache!=null&&cache.pump();}
        public synchronized void clearCache(){if(cache!=null)cache.invalidateAll();}
        public synchronized void clearTasks(){if(cache!=null)cache.clearTasks();}
        public synchronized List<Profile> profiles(){return cache==null?List.of():cache.values();}
        public synchronized String info(){return cache==null?"N/A":cache.info();}
        public synchronized List<Mode> modes(){
            boolean ready=source==Source.TIERTESTS?metadata.loaded(source):(source==Source.SUBTIERS&&metadata.loaded(Source.SUBTIERS)||metadata.loaded(Source.MCTIERS_COM));
            if(!remoteModesDisabled&&remoteModes==null&&ready){
                remoteModes=List.of();String url=source==Source.TIERTESTS?metadata.apiUrl+(version>1?metadata.modernEndpoint:metadata.legacyEndpoint):base()+"tierlists";
                http.get(url,true).thenAccept(result->{if(!result.available){log.accept("Unable to fetch gamemodes");return;}if(!(result.json instanceof Map<?,?>)){log.accept("Invalid gamemodes json");return;}remoteModes=parseModes(Json.object(result.json));});
            }
            return remoteModes!=null&&!remoteModes.isEmpty()?remoteModes:metadata.fallback(source);
        }
        public Optional<Mode> find(String name){return modes().stream().filter(m->m.apiName.equalsIgnoreCase(name)).findFirst();}
        private String base(){return "https://"+source.host+"/api/";}
        private List<Mode> parseModes(Map<String,Object> root){
            List<Mode> out=new ArrayList<>();
            if(source==Source.TIERTESTS){
                if(!root.containsKey("data")){log.accept("No tiertests gamemodes array!");return remoteModes;}
                for(Object value:Json.array(root.get("data")))if(value instanceof Map<?,?>){Map<String,Object> m=Json.object(value);if(!m.containsKey("name"))continue;String name=Json.string(m.get("name"));String nice=m.containsKey("beautifiedName")?Json.string(m.get("beautifiedName")):"";if(nice.trim().isEmpty())nice=name.isEmpty()?"":Character.toUpperCase(name.charAt(0))+name.substring(1).toLowerCase(Locale.ROOT);
                    String icon=metadata.icon(source,name);if(icon==null&&m.containsKey("unicode"))icon=Json.string(m.get("unicode"));int color=metadata.color(source,name);if(m.containsKey("colorHex")){try{color=Color.decode(Json.string(m.get("colorHex"))).getRGB();}catch(Exception ignored){}}
                    out.add(new Mode(name,nice,icon,color));}
            }else for(var e:root.entrySet()){Map<String,Object> m=Json.object(e.getValue());String name=e.getKey();String nice=has(m,"title")?Json.string(m.get("title")):name.isEmpty()?name:Character.toTitleCase(name.charAt(0))+name.substring(1);out.add(new Mode(name,nice,metadata.icon(source,name),metadata.color(source,name)));}
            return List.copyOf(out);
        }
        private Profile fetch(UUID id){
            if(id==null)return null;String url=source==Source.TIERTESTS?String.format(metadata.apiUrl+metadata.tierEndpoint,id):base()+"profile/"+id.toString().replace("-","");
            HttpResult result=http.get(url,false).join();if(!result.available)throw new IllegalStateException("Error while fetching");
            return source==Source.TIERTESTS?parseTierTests(id,result.json):parseMcTiers(id,result.json);
        }
        public Profile parseMcTiers(UUID id,Object json){
            if(!(json instanceof Map<?,?>))return null;Map<String,Object> root=Json.object(json);if(root.isEmpty())return null;
            Region region=null;if(has(root,"region"))try{region=Region.fromString(Json.string(root.get("region")));}catch(Exception ignored){}
            Map<Mode,Ranking> rankings=new HashMap<>();if(root.get("rankings") instanceof Map<?,?>)for(var e:Json.object(root.get("rankings")).entrySet()){
                Mode mode=find(e.getKey()).orElse(null);if(mode==null||!(e.getValue() instanceof Map<?,?>)){log.accept("Invalid/malformed ranking "+e.getKey());continue;}Map<String,Object> m=Json.object(e.getValue());
                if(!has(m,"tier")||!has(m,"pos")){log.accept("Malformed ranking");continue;}
                rankings.put(mode,new Ranking(mode,Json.integer(m.get("tier")),Json.integer(m.get("pos")),integer(m,"peak_tier",-1),integer(m,"peak_pos",-1),has(m,"attained")?Json.longValue(m.get("attained")):-1L,has(m,"retired")&&Json.bool(m.get("retired"))));
            }
            return new Profile(id,has(root,"name")?Json.string(root.get("name")):null,region,integer(root,"points",-1),integer(root,"overall",-1),rankings);
        }
        public Profile parseTierTests(UUID id,Object json){
            if(!(json instanceof Map<?,?>))return null;Map<String,Object> root=Json.object(json);if(!(root.get("data") instanceof List<?> rows)||rows.isEmpty())return null;
            Map<Mode,Ranking> rankings=new HashMap<>();Region region=null;int points=-1,rank=-1;
            for(Object value:rows){Map<String,Object> m=Json.object(value);Mode mode=null;if(m.get("gamemode") instanceof Map<?,?>){Map<String,Object> g=Json.object(m.get("gamemode"));if(Json.primitive(g.get("name")))mode=find(Json.string(g.get("name"))).orElse(null);}if(mode==null)continue;
                if(region==null&&m.get("user") instanceof Map<?,?>){Object r=Json.object(m.get("user")).get("region");if(Json.primitive(r))try{region=Region.fromString(Json.string(r));}catch(IllegalArgumentException e){log.accept("Unable to parse tiertests region "+r);}}
                if(points==-1||rank==-1){Object r=m.get(version>1?"rankModern":"rankLegacy");if(r instanceof Map<?,?>){Map<String,Object> v=Json.object(r);if(v.containsKey("points"))points=Json.integer(v.get("points"));if(v.containsKey("rank"))rank=Json.integer(v.get("rank"));}}
                TierFormat format=metadata.tier(Json.string(m.get("tier")).toUpperCase(Locale.ROOT));if(format==null){log.accept("Unsupported TierTests tier");continue;}
                rankings.put(mode,new Ranking(mode,format.tier,format.pos,-1,-1,-1L,false));
            }
            return rankings.isEmpty()?Profile.empty(id):new Profile(id,null,region,points,rank,rankings);
        }
    }
    private static boolean has(Map<String,Object> m,String key){return m.containsKey(key)&&m.get(key)!=null;}
    private static int integer(Map<String,Object> m,String key,int fallback){return has(m,key)?Json.integer(m.get(key)):fallback;}
    /** Explicitly pumped equivalent of the original thread. Executor/clock are injected. */
    public static final class FetchCache<K,V> {
        private static final Object PROCESSING=new Object(),NULL=new Object();
        private final Function<K,V> fetch;private final Executor executor;private final LongSupplier clock;
        private final Consumer<Throwable> errors;
        private final Set<K> requested=new HashSet<>();private final Deque<Task<K>> queue=new ArrayDeque<>();
        private final Map<K,Task<K>> tasks=new HashMap<>();private final Map<K,Long> interest=new HashMap<>();
        private final LinkedHashMap<K,Entry> entries=new LinkedHashMap<>(150,0.75F,true);private long nextPump=Long.MIN_VALUE;
        private record Entry(Object value,long written) {}
        private static final class Task<K>{final K key;int failures;Task(K key){this.key=key;}}
        public FetchCache(Function<K,V> fetch,Executor executor,LongSupplier clock,Consumer<Throwable> errors){this.fetch=Objects.requireNonNull(fetch);this.executor=Objects.requireNonNull(executor);this.clock=Objects.requireNonNull(clock);this.errors=Objects.requireNonNull(errors);}
        private Object entry(K key){Entry e=entries.get(key);if(e!=null&&clock.getAsLong()-e.written>=900000){entries.remove(key);return null;}return e==null?null:e.value;}
        private void put(K key,Object value){long now=clock.getAsLong();entries.values().removeIf(e->now-e.written>=900000);entries.put(key,new Entry(value,now));while(entries.size()>650)entries.remove(entries.keySet().iterator().next());}
        @SuppressWarnings("unchecked") public synchronized V get(K key){if(key==null)return null;Object v=entry(key);if(v==NULL)return null;if(v!=null&&v!=PROCESSING)return (V)v;interest.put(key,clock.getAsLong());requested.add(key);return null;}
        public synchronized boolean pump(){
            long now=clock.getAsLong();if(now<nextPump)return false;
            interest.values().removeIf(written->now-written>=7000);
            for(Iterator<K> it=requested.iterator();it.hasNext();){K key=it.next();it.remove();Object v=entry(key);if(v==null){Task<K> task=new Task<>(key);queue.add(task);tasks.put(key,task);put(key,PROCESSING);}else if(v==PROCESSING){Task<K> task=tasks.get(key);if(task!=null&&queue.remove(task))queue.addFirst(task);}}
            Task<K> task=queue.poll();boolean run=task!=null&&interest.containsKey(task.key)&&now-interest.get(task.key)<7000;
            nextPump=now+(run?150:10);
            if(run)try{executor.execute(()->perform(task));}catch(Exception e){errors.accept(e);}return run;
        }
        private void perform(Task<K> task){
            synchronized(this){if(entry(task.key)!=PROCESSING)return;}
            boolean success=false;V value=null;
            try{value=fetch.apply(task.key);success=true;}catch(Throwable error){errors.accept(error);}
            synchronized(this){if(tasks.get(task.key)!=task)return;if(success)put(task.key,value==null?NULL:value);
                boolean retry=!success&&++task.failures<2;if(retry)queue.addFirst(task);else{tasks.remove(task.key);if(!success&&entry(task.key)==PROCESSING)put(task.key,NULL);}}
        }
        public synchronized void clearTasks(){for(var e:tasks.entrySet()){requested.remove(e.getKey());if(entry(e.getKey())==PROCESSING)entries.remove(e.getKey());interest.remove(e.getKey());queue.remove(e.getValue());}tasks.clear();}
        public synchronized void invalidateAll(){clearTasks();entries.clear();interest.clear();}
        @SuppressWarnings("unchecked") public synchronized List<V> values(){List<V> out=new ArrayList<>();long now=clock.getAsLong();for(Iterator<Entry> it=entries.values().iterator();it.hasNext();){Entry e=it.next();if(now-e.written>=900000){it.remove();continue;}Object v=e.value;if(v!=NULL&&v!=PROCESSING)out.add((V)v);}return List.copyOf(out);}
        public synchronized String info(){return "keysToProcess="+requested.size()+", taskQueue="+queue.size()+", keyToTask="+tasks.size()+", executor=true, waitTime=150, retries=2, cache="+entries.size()+", expiryCache="+interest.size()+", nullMarkers="+entries.values().stream().filter(e->e.value==NULL).count()+", processingMarkers="+entries.values().stream().filter(e->e.value==PROCESSING).count();}
    }
}
