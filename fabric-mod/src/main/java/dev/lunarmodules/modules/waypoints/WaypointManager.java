package dev.lunarmodules.modules.waypoints;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;
import java.util.regex.*;
import java.time.*;
import java.time.temporal.ChronoUnit;
import dev.lunarmodules.modules.waypoints.Waypoint.*;

/** C_02902 persistence, migrations, groups, dimensions, UI publication and chat policy. */
public final class WaypointManager implements AutoCloseable {
    public static final int VERSION=26;
    public final Set<Waypoint> waypoints=ConcurrentHashMap.newKeySet();
    public final Set<Group> groups=ConcurrentHashMap.newKeySet();
    public final Map<String,Integer> dimensions=new HashMap<>();
    public final AtomicInteger totalDeaths=new AtomicInteger(1);
    public int sortIndex;
    public String loadedWorld;
    private final List<Pattern> patterns=new ArrayList<>();
    private final Services services;
    /** Only filesystem, native localization/identity and UI transport. No algorithm callbacks. */
    public interface Services {
        String read(String relativePath) throws Exception;
        boolean exists(String relativePath);boolean create(String relativePath) throws Exception;
        void write(String relativePath,String json) throws Exception;
        boolean saveBlocked();
        boolean worldMatches(String world);
        void publish(String property,Object value);
        void failure(String operation,Exception failure);
        void openAddScreen(double x,double y,double z);
        String relativeDate(String key,long days);
        String dimensionName(String key);
        Clock clock();
    }
    public WaypointManager(Services services){this.services=Objects.requireNonNull(services,"C_02857 storage and UI integration");}
    public boolean add(Waypoint w){return add(w,true);}
    public boolean add(Waypoint w,boolean notifyServer){
        for(Waypoint existing:waypoints)if(w.name.equals(existing.name)&&w.server.equals(existing.server)&&(existing.world.isEmpty()||w.world.isEmpty()||services.worldMatches(existing.world)))return false;
        waypoints.add(w);if(w.customDimensionKey!=null&&!w.customDimensionKey.isEmpty())dimension(w.customDimensionKey,w.dimension);
        // C_02902.m_13614 and m_13615 have empty original bytecode bodies: no packet is invented.
        if(!w.handledByServer)saveFile();publish();return true;
    }
    private void dimension(String key,int value){if(!dimensions.containsKey(key)){if(dimensions.containsValue(value))throw new IllegalArgumentException("BiMap value already present: "+value);dimensions.put(key,value);}}
    public boolean remove(Waypoint w){return !w.forced&&removeIf(item->item==w);}
    public boolean removeIf(Predicate<Waypoint> predicate){if(waypoints.removeIf(predicate)){publish();return true;}return false;}
    public Optional<Waypoint> find(String server,String world,String name){return waypoints.stream().filter(w->w.name.equals(name)&&w.server.equals(server)&&w.world.equals(world)).findFirst();}
    public Optional<Group> group(UUID id){return groups.stream().filter(g->g.id.equals(id)).findFirst();}
    public boolean addGroup(Group g){if(group(g.id).isPresent())return false;groups.add(g);publish();saveFile();return true;}
    public boolean removeGroup(UUID id,boolean members){Group g=group(id).orElse(null);if(g==null)return false;if(members)waypoints.removeIf(w->w.group!=null&&id.equals(w.group.id));else waypoints.stream().filter(w->w.group!=null&&id.equals(w.group.id)).forEach(w->w.group=null);groups.remove(g);publish();return true;}
    public void sort(int value){sortIndex=value;services.publish("activeSortIndex",value);}
    public void worldChanged(String loaded,String server,boolean worldPresent,int dimension,String key){loadedWorld=loaded;dimensions.clear();dimension("minecraft:overworld",0);dimension("minecraft:the_nether",-1);dimension("minecraft:the_end",1);if(worldPresent&&(dimension< -1||dimension>1))dimension(key,dimension);services.publish("server",server);services.publish("loadedWorld",loadedWorld);services.publish("knownDimensions",new HashMap<>(dimensions));}
    public record Server(boolean worldPresent,boolean serverData,boolean realms,boolean hosted,String worldId,String serverName,String ip) {}
    public String serverIdentity(Server s,UnaryOperator<String> replayServer){String value="";if(s.worldPresent&&!s.serverData)value="sp:"+loadedWorld;else if(s.realms){value="realms";if(s.serverData)value+=": "+s.serverName;}else if(s.worldPresent&&s.hosted)value="hostedworld:"+s.worldId;else if(s.serverData)value="mp:"+s.ip;return Objects.requireNonNull(replayServer,"server replay interception").apply(value);}
    public void init(){loadFile();loadPatterns();}
    public boolean loadFile(){if(!services.exists("waypoints.json"))return false;try{Object root=Json.parse(services.read("waypoints.json"));if(root instanceof Map<?,?>)load(Json.object(root));return true;}catch(Exception e){services.failure("load waypoints.json",e);return false;}}
    public void saveFile(){if(services.saveBlocked())return;try{if(!services.exists("waypoints.json")&&!services.create("waypoints.json"))return;services.write("waypoints.json",Json.write(save()));}catch(Exception e){services.failure("save waypoints.json",e);}}
    @Override public void close(){saveFile();}
    public Map<String,Object> save(){var out=Json.map("version",VERSION,"totalDeaths",totalDeaths.get(),"sortIndex",sortIndex);var gs=Json.map();for(Group g:groups)gs.put(g.id.toString(),g.save());out.put("groups",gs);out.put("waypoints",encode(waypoints));return out;}
    public Map<String,Object> encode(Collection<Waypoint> values){var out=Json.map();for(Waypoint w:values)try{if(w.handledByServer)continue;Map<String,Object> worlds=nested(out,w.server),names=nested(worlds,w.world);var data=Json.map("location",Json.map("x",w.location.x(),"y",w.location.y(),"z",w.location.z()),"icon",w.renderConfig.icon(),"addedAtMs",w.addedAtMs,"isDeathWaypoint",w.deathWaypoint,"visible",w.visible,"dimension",w.dimension,"isSkyBlockWaypoint",w.skyBlockWaypoint,"skyBlockLocation",w.skyBlockLocation.mapValue,"sortIndex",w.sortIndex);if(w.groupIndex!=-1)data.put("groupIndex",w.groupIndex);if(w.customDimensionKey!=null&&!w.customDimensionKey.isEmpty())data.put("dimensionKey",w.customDimensionKey);data.put("renderConfig",w.renderConfig.save());if(w.group!=null)data.put("groupId",w.group.id.toString());names.put(w.name,data);}catch(Exception ignored){}return out;}
    static Map<String,Object> nested(Map<String,Object> parent,String key){return Json.object(parent.computeIfAbsent(Objects.requireNonNull(key),unused->Json.map()));}
    public void load(Map<String,Object> root){waypoints.clear();groups.clear();migrate(root);if(root.containsKey("sortIndex"))sort((int)Json.number(root.get("sortIndex")));if(root.containsKey("totalDeaths"))totalDeaths.set((int)Json.number(root.get("totalDeaths")));if(root.containsKey("groups"))loadGroups(Json.object(root.get("groups")));if(root.containsKey("waypoints")){for(Waypoint w:decode(root))add(w);publish();}}
    public void loadGroups(Map<String,Object> input){try{for(var entry:input.entrySet())groups.add(Group.load(entry.getKey(),Json.object(entry.getValue())));}catch(Exception e){services.failure("load waypoint groups",e);}}
    public List<Waypoint> decode(Map<String,Object> root){var out=new ArrayList<Waypoint>();try{for(var server:Json.object(root.get("waypoints")).entrySet())for(var world:Json.object(server.getValue()).entrySet())for(var entry:Json.object(world.getValue()).entrySet()){
        var data=Json.object(entry.getValue());var loc=Json.object(data.get("location"));Waypoint w=new Waypoint(entry.getKey(),new Vec3(Json.number(loc.get("x")),Json.number(loc.get("y")),Json.number(loc.get("z"))),world.getKey(),server.getKey(),data.get("addedAtMs")==null?0:((Number)data.get("addedAtMs")).longValue());w.renderConfig=new RenderConfig();w.renderConfig.load(Json.object(data.get("renderConfig")));w.dimension=(int)Json.number(data.get("dimension"));w.skyBlockWaypoint=SettingsBool(data,"isSkyBlockWaypoint");w.deathWaypoint=SettingsBool(data,"isDeathWaypoint");w.skyBlockLocation=data.containsKey("skyBlockLocation")?SkyBlock.byMapValue(Json.text(data.get("skyBlockLocation"))):SkyBlock.NONE;w.sortIndex=data.get("sortIndex")==null?-1:(int)Json.number(data.get("sortIndex"));w.visible=Json.bool(data.get("visible"));w.handledByServer=false;if(data.containsKey("groupId"))w.group=group(UUID.fromString(Json.text(data.get("groupId")))).orElse(null);if(data.containsKey("groupIndex"))w.groupIndex=(int)Json.number(data.get("groupIndex"));if(data.containsKey("dimensionKey"))w.customDimensionKey=Json.text(data.get("dimensionKey"));out.add(w);
    }}catch(Exception e){services.failure("load waypoints",e);}return out;}
    private static boolean SettingsBool(Map<String,Object> data,String key){return data.get(key)!=null&&Json.bool(data.get(key));}
    /** C_02784 stage 0 and C_02771 stage 13; other migration owners do not target this manager. */
    public void migrate(Map<String,Object> root){int version=root.get("version")==null?0:(int)Json.number(root.get("version"));if(version<=0){var servers=Json.map();for(var server:new ArrayList<>(root.entrySet())){for(Object world:Json.object(server.getValue()).values())for(Object object:Json.object(world).values()){var w=Json.object(object);String from=findKey(w,"color");if(!from.equals("color")&&w.get(from)!=null){w.put("color",w.remove(from));for(String k:List.of("value","chroma","chromaSpeed","chromaType"))rename(Json.object(w.get("color")),k);}}servers.put(server.getKey(),server.getValue());root.remove(server.getKey());}root.put("waypoints",servers);}
        if(version<=13)try{for(Object server:Json.object(root.get("waypoints")).values())for(Object world:Json.object(server).values())for(Object object:Json.object(world).values()){var w=Json.object(object);var config=Json.map();for(String key:List.of("showBeam","showText","color"))if(w.containsKey(key))config.put(key,w.remove(key));w.put("renderConfig",config);}}catch(Exception e){services.failure("waypoint migration 13",e);}
    }
    // Exact subset of assets/conversion/V0toV1/options.json used by C_02784's waypoint branch.
    private static final Map<String,String> LEGACY_OPTIONS=Map.of("color","color_clr_nr","value","value_nr","chroma","chroma_bl","chromaSpeed","chroma_speed_nr","chromaType","chroma_type");
    static String findKey(Map<String,Object> map,String key){String legacy=LEGACY_OPTIONS.get(key);return legacy!=null&&map.containsKey(legacy)?legacy:key;}
    static void rename(Map<String,Object> map,String key){String from=findKey(map,key);if(!from.equals(key)&&map.get(from)!=null)map.put(key,map.remove(from));}
    public void loadPatterns(){if(!services.exists("waypoint-patterns.json"))return;Object data;try{data=Json.parse(services.read("waypoint-patterns.json"));}catch(Exception e){services.failure("load waypoint-patterns.json",e);return;}if(data!=null)for(Object pattern:Json.object(data).values())patterns.add(Pattern.compile(Json.text(pattern),Pattern.CASE_INSENSITIVE));}
    public void patterns(Collection<String> values){for(String value:values)patterns.add(Pattern.compile(value,Pattern.CASE_INSENSITIVE));}
    public record Coordinates(String x,String y,String z) {}
    public Optional<Coordinates> coordinates(String text){for(Pattern p:patterns){Matcher m=p.matcher(text);if(m.matches())return Optional.of(new Coordinates(m.group(1),m.group(2),m.group(3)));}return Optional.empty();}
    public record Click(int start,int end,String command,String hoverText) {}
    /** Adventure owns component traversal. This handles each eligible text node in source pattern order. */
    public List<Click> chatText(String text,boolean existingClick,boolean moduleEnabled,boolean addFromChat,String localizedHover){var out=new ArrayList<Click>();if(existingClick||!moduleEnabled||!addFromChat)return out;for(Pattern p:patterns){Matcher m=p.matcher(text);while(m.find())out.add(new Click(m.start(),m.end(),"/lc_waypoint_chat ["+m.group(1)+", "+m.group(2)+", "+m.group(3)+"]",localizedHover));}return out;}
    public boolean interceptCommand(String command,List<String> args){if(!"/lc_waypoint_chat".equals(command))return false;try{double x,y,z;if(args.get(0).contains("[")){String a=args.get(0),b=args.get(1),c=args.get(2);x=Double.parseDouble(a.substring(1,a.length()-1));y=Double.parseDouble(b.substring(0,b.length()-1));z=Double.parseDouble(c.substring(0,c.length()-1));}else{x=Double.parseDouble(args.get(1));y=Double.parseDouble(args.get(3));z=Double.parseDouble(args.get(5));}services.openAddScreen(x,y,z);}catch(Exception ignored){}return true;}
    public boolean interceptCompletion(String command){return "/lc_waypoint_chat".equals(command);}
    public Map<String,Object> ui(Waypoint w){var loc=Json.map("x",w.location.x(),"y",w.location.y(),"z",w.location.z(),"world",Json.map("name",w.world));var out=Json.map("name",w.name,"icon",w.renderConfig.icon(),"server",w.server,"isHandledByServer",w.handledByServer,"isDeathWaypoint",w.deathWaypoint,"skyBlockLocation",w.skyBlockLocation.name(),"skyBlockLocationName",w.skyBlockLocation.mapValue,"location",loc,"dimension",w.dimension,"visible",w.visible,"renderConfig",renderUi(w.renderConfig),"sortIndex",w.sortIndex,"addedAt",relative(w.addedAtMs));if(w.customDimensionKey!=null&&!w.customDimensionKey.isEmpty()&&(w.dimension< -1||w.dimension>1)){String key=services.dimensionName(w.customDimensionKey);out.put("dimensionKey",key.contains(":")?capitalize(key.substring(key.indexOf(':')+1).replace('_',' ')):key);}if(w.group!=null)out.put("groupId",w.group.id.toString());return out;}
    private String relative(long millis){Clock clock=Objects.requireNonNull(services.clock());long days=ChronoUnit.DAYS.between(LocalDate.now(clock),Instant.ofEpochMilli(millis).atZone(clock.getZone()).toLocalDate());return services.relativeDate(days==0?"today":days==1?"tomorrow":days== -1?"yesterday":days>0?"inDays":"daysAgo",Math.abs(days));}
    static String capitalize(String text){StringBuilder out=new StringBuilder();boolean start=true;for(char c:text.toLowerCase().toCharArray()){out.append(start?Character.toTitleCase(c):c);start=Character.isWhitespace(c);}return out.toString();}
    static Map<String,Object> renderUi(RenderConfig config){var m=config.save();m.put("icon",config.iconOrdinal());m.put("color",config.color.ui());return m;}
    public void publish(){var servers=Json.map();for(Waypoint w:waypoints)try{nested(nested(servers,w.server),w.world).put(w.name,ui(w));}catch(Exception ignored){}services.publish("waypoints",servers);var gs=new ArrayList<Object>();for(Group g:groups){var m=g.save();m.remove("addedAtMs");m.put("addedAt",relative(g.addedAtMs));m.put("renderConfig",renderUi(g.renderConfig));gs.add(m);}services.publish("groups",gs);}
}
