package dev.lunarmodules.modules.hypixelmod;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import dev.lunarmodules.render.TextHudRenderer;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;

/** Original HypixelMod behavior; original ledger remains MISMATCH/code-length. */
public final class HypixelMod {
    public static final String ID="HYPIXEL_MOD",FORMAT_RESOURCE="lunar:hypixel/bedwars_levels_format.json",AUTOCOMPLETE_RESOURCE="lunar:data/hypixel/autocomplete.json";
    public static final String MOTD="--------------  Guild: Message Of The Day  --------------";
    public static final List<String> WIN_MARKERS=List.of("Winner #1 (","Top Survivors","Winners - ","Winners: ","Winner: ","Winning Team: "," won the game!","Top Seeker: ","Last team standing!","1st Place: ","1st Killer - ","1st Place - ","Winner: "," - Damage Dealt - ","Damage Dealt: ","Winning Team -","1st - "," Duel - ","Most Wool Placed  -");
    private static final Pattern PRIVATE=Pattern.compile("^From .*: .*"),SOUL=Pattern.compile("^You found .*in the well!"),TEAM=Pattern.compile(".*\\[TEAM] .*: .*"),CHAT=Pattern.compile(".*: .*");
    public static final class Settings {
        public boolean enabled=true,autoFriend,autoGG,antiGG,autoTip,autoWho,levelHead;
        public boolean hypixelAutocomplete=true,shortChannelNames,removeGuildOnTab=true,removeLobbyStatuses,removeGuildMotd=true,levelAbove;
        public int levelColor=-171,levelHeadNumberColor=-11141121;
        public boolean useBedwarsLevelsFormat=true,hideTeamChat,hideGuildChat,hidePartyChat,hideShout,hideSpectatorChat,hideJoinMessages,hideLeaveMessages,hidePrivateMessages,hideSoulWellAnnouncements,hideMysteryBoxAnnouncements;
        private Source levelHeadSource=Source.NETWORK;
        private String autoGGMessage="gg";
        public Source source(){return levelHeadSource;}
        public String message(){return autoGGMessage;}
        /** Original validator tests CURRENT length (>249), accepting one additional char at 249. */
        public Character validate(char c){return autoGGMessage.length()>256-"/achat ".length()&&c!='\b'&&c!=0?null:c;}
        public void message(String s){autoGGMessage=Objects.requireNonNull(s);if(s.isEmpty())autoGGMessage="gg";}
    }
    public enum Source {
        NETWORK("levelHeadSourceNetwork",25,50),BEDWARS("levelHeadSourceBedWars",25,50),SKYWARS("levelHeadSourceSkyWars",12,30);
        public final String optionId;private final int min,max;
        Source(String id,int min,int max){optionId=id;this.min=min;this.max=max;}
        public int nickLevel(UUID id){long n=id.getMostSignificantBits()^id.getLeastSignificantBits();n=n<0?-n:n;return (int)(n%(max-min))+min;}
    }
    /** Native/Adventure objects stay opaque; predicates and transformers are exact external entrypoints. */
    public interface Components {
        String content(Object component);
        Integer rootColor(Object component);
        boolean containsColoredText(Object component,int rgb,String... text);
        boolean startsWith(Object component,String text,Integer requiredRgb);
        boolean regexMatches(Object component,String pattern,int rgb);
        Object replaceRegex(Object component,String regex,String replacement);
        Object replaceLiteral(Object component,String text,String replacement);
        Object levelLine(String prefix,int prefixArgb,String level,int numberArgb);
    }
    public interface Services {
        String resource(String identity) throws Exception;
        void log(String message,Exception error);
        void sendCommand(String command);
        CompletionStage<String> request(Request request);
        String prefix(Source source);
        Components components();
    }
    public record Request(URI uri,Map<String,String> headers,String method,Set<UUID> requested){}
    public record Session(boolean clientPresent,boolean valid,String playerId,String gameMode,String baseUrl,String commit,String version,Charset urlEncoding){}
    public record Location(String server,String gametype,String mode,String map,String lobbyname) {
        public boolean lobby(){return lobbyname!=null;}
        public boolean empty(){return server.isEmpty()&&gametype.isEmpty();}
        public static Location parse(String json){Map<String,Object>o=Json.object(Json.parse(json));return new Location(Json.string(Json.required(o,"server")),Json.string(Json.required(o,"gametype")),(String)o.get("mode"),(String)o.get("map"),(String)o.get("lobbyname"));}
    }
    public static final class ChatEvent {
        public Object component;public final String text;public boolean cancelled;
        public ChatEvent(Object component,String text,boolean cancelled){this.component=component;this.text=text;this.cancelled=cancelled;}
    }
    public final Settings settings=new Settings();
    public final Tps tps;
    private final Services services;
    private final Map<UUID,String> levels=new ConcurrentHashMap<>();
    private final Map<String,UUID> names=new ConcurrentHashMap<>();
    private final Set<UUID> pending=ConcurrentHashMap.newKeySet();
    private List<Format> formats;
    private CompletionNode completion;
    private long lastGG,enabledAt,cadence;
    private int motdLine=-1;
    private boolean awaitingWho;
    public HypixelMod(Services services,Locale locale){this.services=Objects.requireNonNull(services);tps=new Tps(locale);try{String text=services.resource(FORMAT_RESOURCE);if(text==null)services.log("Could not find bedwars levels format json file: "+String.valueOf((Object)FORMAT_RESOURCE),null);else{formats=new ArrayList<>();for(Object v:Json.array(Json.object(Json.parse(text)).get("formats"))){Map<String,Object>o=Json.object(v);formats.add(new Format((String)o.get("colors"),(String)o.get("symbol")));}}}catch(RuntimeException e){throw e;}catch(Exception e){throw new IllegalStateException("Read bedwars format",e);}}
    public record Format(String colors,String symbol){}
    public void source(Source value){settings.levelHeadSource=Objects.requireNonNull(value);clearLevels();}
    public void bedwarsFormat(boolean value){settings.useBedwarsLevelsFormat=value;clearLevels();}
    private void clearLevels(){levels.clear();names.clear();pending.clear();}
    public Map<UUID,String> levels(){return Collections.unmodifiableMap(levels);}
    public Map<String,UUID> names(){return Collections.unmodifiableMap(names);}
    public Set<UUID> pending(){return Collections.unmodifiableSet(pending);}
    public long lastGG(){return lastGG;}
    public int motdLine(){return motdLine;}
    public boolean awaitingWho(){return awaitingWho;}
    public void onEffectiveEnabled(boolean enabled,long systemTime){if(enabled)enabledAt=systemTime;}
    public void disconnect(){names.clear();}
    public String formatLevel(int level){Objects.requireNonNull(formats,"Missing "+FORMAT_RESOURCE);Format f=formats.get(Math.min(level/100,formats.size()-1));String value=String.valueOf(level);StringBuilder b=new StringBuilder();for(int i=0;i<5;i++){char code=f.colors.charAt(i);b.append(legacyCode(code));if(i<value.length())b.append(value.charAt(i));}return b.append(f.symbol).toString();}
    private static String legacyCode(char c){if("0123456789abcdefklmnor".indexOf(Character.toLowerCase(c))<0)return "null";return "\u00a7"+Character.toLowerCase(c);}
    public void onLocation(Location location,boolean playerPresent){if(playerPresent){if(settings.autoTip&&location!=null&&(location.map==null||!location.gametype.equals("SKYBLOCK")||!location.map.equals("Dungeon")))services.sendCommand("/tip all");if(settings.autoWho){services.sendCommand("/who");awaitingWho=true;}}}
    /** Caller supplies the original effective module/event gate, including HYPIXEL brand. */
    public void chat(ChatEvent e,long now,boolean bedwarsTeamChat){
        Components c=services.components();Object component=e.component;
        if(motdLine>=0){motdLine++;if(motdLine!=1&&(motdLine>=6||Objects.equals(c.rootColor(component),0x55ffff)&&c.content(component).startsWith("-------------------------------------------")))motdLine=-1;e.cancelled=true;return;}
        String text=e.text;
        if(settings.autoWho){if(text.equalsIgnoreCase("Cages opened! FIGHT!")){services.sendCommand("/who");awaitingWho=true;}else if(awaitingWho){if(text.equalsIgnoreCase("This command is not available on this server!")||text.equalsIgnoreCase("Game hasn't started yet!")){e.cancelled=true;awaitingWho=false;}else if(text.startsWith("Mode: ")||text.startsWith("ONLINE: "))awaitingWho=false;}}
        if(settings.autoTip&&text.equalsIgnoreCase("You already tipped everyone that has boosters active, so there isn't anybody to be tipped right now!")){e.cancelled=true;return;}
        if(settings.antiGG){String lower=text.toLowerCase(Locale.ROOT),message=settings.message();if(lower.endsWith("gg")||lower.endsWith("good game")||!message.isEmpty()&&lower.endsWith(message))e.cancelled=true;}
        if(settings.autoGG){if(now-lastGG<=2000)return;if(text.startsWith(" ")&&!text.startsWith(" + ")&&!settings.message().isEmpty())for(String marker:WIN_MARKERS)if(text.contains(marker)){services.sendCommand("/achat "+settings.message());lastGG=now;break;}}
        if(settings.autoFriend&&!text.contains(":")&&text.contains("Friend request from"))for(String line:text.split("\n"))if(line.contains("Friend request from ")){String name=line.replace("Friend request from ","");String[]parts=name.split(" ");services.sendCommand("/friend accept "+parts[parts.length-1]);break;}
        if(e.cancelled)return;
        if(settings.removeLobbyStatuses&&c.containsColoredText(component,0xffaa00,"joined the lobby!","spooked into the lobby!"))e.cancelled=true;
        else if(settings.hideJoinMessages&&c.regexMatches(component,"joined\\.$",0xffff55))e.cancelled=true;
        else if(settings.hideLeaveMessages&&c.regexMatches(component,"left\\.$",0xffff55))e.cancelled=true;
        else if(settings.hidePrivateMessages&&PRIVATE.matcher(text).matches())e.cancelled=true;
        else if(settings.hideShout&&c.startsWith(component,"[SHOUT]",0xffaa00))e.cancelled=true;
        else if(settings.hideSpectatorChat&&c.startsWith(component,"[SPECTATOR]",0xaaaaaa))e.cancelled=true;
        else if(settings.hideSoulWellAnnouncements&&SOUL.matcher(text).matches())e.cancelled=true;
        else if(settings.hideMysteryBoxAnnouncements & c.startsWith(component,"\u2726",null)&&text.contains("Mystery Box"))e.cancelled=true;
        else if(settings.hideTeamChat&&(bedwarsTeamChat?CHAT:TEAM).matcher(text).matches())e.cancelled=true;
        if(!e.cancelled&&settings.removeGuildMotd&&now-enabledAt<3000&&Objects.equals(c.rootColor(component),0x55ffff)&&c.content(component).equals(MOTD)){motdLine=0;e.cancelled=true;}
        else if(!e.cancelled){String regex=null,replacement=null;if(text.startsWith("Party > ")){if(settings.hidePartyChat)e.cancelled=true;else if(settings.shortChannelNames){regex="^Party";replacement="P";}}else if(text.startsWith("Guild > ")){if(settings.hideGuildChat)e.cancelled=true;else if(settings.shortChannelNames){regex="^Guild >";replacement="G >";}}else if(settings.shortChannelNames){if(text.startsWith("Friend > ")){regex="^Friend >";replacement="F >";}else if(text.startsWith("Officer > ")){regex="^Officer >";replacement="O >";}}if(regex!=null)e.component=c.replaceRegex(component,regex,replacement);}
    }
    public boolean removeGuild(Location location,boolean effectiveEnabled){return effectiveEnabled&&settings.removeGuildOnTab&&location.lobby();}
    public String tabName(String value,Location location,boolean effectiveEnabled){return value.endsWith("]")&&removeGuild(location,effectiveEnabled)?value.substring(0,value.lastIndexOf('[')):value;}
    public Object tabComponent(String name,Object component,Location location,boolean effectiveEnabled){return name.endsWith("]")&&removeGuild(location,effectiveEnabled)?services.components().replaceLiteral(component,name.substring(name.lastIndexOf('[')),""):component;}
    public record Player(UUID id,String name,boolean filtered,boolean customNameObfuscated){}
    public void nametag(Player player,List<Object> lines,boolean cancelled){if(!settings.levelHead||player.filtered||player.customNameObfuscated)return;UUID id=player.id;if(levels.containsKey(id)){String value=levels.get(id);if(!value.isEmpty()&&!cancelled){Object line=services.components().levelLine(services.prefix(settings.source()),alpha(settings.levelColor),value,alpha(settings.levelHeadNumberColor));if(settings.levelAbove)lines.add(line);else lines.add(0,line);}}else if(id.version()==1){int n=settings.source().nickLevel(id);levels.put(id,settings.source()==Source.BEDWARS&&settings.useBedwarsLevelsFormat?formatLevel(n):String.valueOf(n));}else{if(names.containsKey(player.name))return;names.put(player.name,id);levels.put(id,"");pending.add(id);}}
    private static int alpha(int color){int a=(int)(0.8745098f*255f+.5f),r=(int)((color>>>16&255)/255f*255f+.5f),g=(int)((color>>>8&255)/255f*255f+.5f),b=(int)((color&255)/255f*255f+.5f);return a<<24|r<<16|g<<8|b;}
    public CompletionStage<Void> interval(Session session,boolean effectiveEnabled){cadence++;cadence%=4;if(cadence!=0||session==null||!session.clientPresent||!session.valid)return CompletableFuture.completedFuture(null);String sourceUuid=session.playerId.contains("-")?session.playerId:session.playerId.replaceAll("-","").replaceFirst("(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)","$1-$2-$3-$4-$5");if(!effectiveEnabled||!settings.levelHead||pending.isEmpty())return CompletableFuture.completedFuture(null);Set<UUID> requested=Set.copyOf(pending);pending.clear();String mode=session.gameMode==null?"unknown":URLEncoder.encode(session.gameMode,Objects.requireNonNull(session.urlEncoding));StringBuilder query=new StringBuilder("?");for(UUID id:requested)query.append("uuid=").append(id).append('&');query.append("gameMode=").append(mode).append('&').append("sourceUuid=").append(sourceUuid).append('&').append("commit=").append(session.commit).append('&').append("level=").append(settings.source().name()).append('&');query.setLength(query.length()-1);URI uri=URI.create(session.baseUrl+"/hypixel/levelhead"+String.valueOf((Object)query));Request request=new Request(uri,Map.of("User-Agent","LunarClient/"+session.version,"X-Hypixel-Gamemode",mode,"X-SourceUuid",sourceUuid,"X-LC-Commit",session.commit),"GET",requested);return services.request(request).thenAccept(body->response(body,requested));}
    private void response(String body,Set<UUID> requested){if(body==null)return;Object parsed;try{parsed=Json.parse(body);}catch(IllegalArgumentException e){return;}Map<String,Object> values=Json.object(parsed);for(UUID id:requested){Object value=values.get(id.toString());if(value!=null){int level=(int)Json.number(value);levels.put(id,settings.source()==Source.BEDWARS&&settings.useBedwarsLevelsFormat?formatLevel(level):String.valueOf(level));}else names.values().removeIf(id::equals);}}
    public static final class CompletionNode {
        public String[] values=new String[0];public final Map<String,CompletionNode> children=new HashMap<>();
        static CompletionNode decode(Object v){CompletionNode n=new CompletionNode();if(v instanceof Map){for(Map.Entry<String,Object>e:Json.object(v).entrySet()){if(e.getKey().equals("__values__")&&e.getValue() instanceof List)n.values=Json.array(e.getValue()).stream().map(Json::string).toArray(String[]::new);else if(e.getValue() instanceof Map){CompletionNode child=decode(e.getValue());for(String alias:e.getKey().split("\\|"))n.children.put(alias,child);}}}return n;}
    }
    private void loadCompletion(){if(completion==null){try{String s=services.resource(AUTOCOMPLETE_RESOURCE);if(s==null){services.log("Couldn't find the autocomplete json file: "+AUTOCOMPLETE_RESOURCE,null);completion=new CompletionNode();}else completion=CompletionNode.decode(Json.parse(s));}catch(Exception e){services.log("Read autocomplete",e);completion=new CompletionNode();}}}
    /** null means leave existing suggestions; empty means explicitly clear. Party absence is significant. */
    public String[] complete(String input,Set<String> party,String self,List<String> online){if(!settings.hypixelAutocomplete||!input.startsWith("/"))return null;loadCompletion();String lower=input.substring(1).toLowerCase(Locale.ROOT);List<String> tokens=new ArrayList<>();for(String s:lower.split(" "))if(!s.trim().isEmpty())tokens.add(s.trim());if(input.endsWith(" "))tokens.add("");if(tokens.isEmpty()||party==null)return null;CompletionNode n=completion;for(int i=0;i<tokens.size();i++){String token=tokens.get(i);if(i==tokens.size()-1){List<String> out=new ArrayList<>();for(String key:n.children.keySet())if(key.startsWith(token))out.add(i==0?"/"+key:key);for(String value:n.values){if(value.equals("%PARTY%")){for(String name:party)if(name.toLowerCase(Locale.ROOT).startsWith(token))out.add(name);if(self.toLowerCase(Locale.ROOT).startsWith(token)&&!out.contains(self))out.add(self);}else if(value.equals("%PLAYERS%")){for(String name:party)if(name.toLowerCase(Locale.ROOT).startsWith(token))out.add(name);for(String name:online)if(name.toLowerCase(Locale.ROOT).startsWith(token))out.add(name);}else if(value.startsWith(token))out.add(i==0?"/"+value:value);}if(out.size()==1&&("/"+lower).endsWith(out.get(0)))return new String[0];return out.isEmpty()?null:out.toArray(String[]::new);}n=n.children.get(token);if(n==null)return null;}return null;}
    public static final class Tps {
        public static final String ID="HYPIXEL_TPS";
        public boolean enabled;
        private int window=10,count;private boolean warming;private long until;private String value="";
        private final Deque<Integer> samples=new ArrayDeque<>();
        private final DecimalFormat format;
        public final HudSettings hud=new HudSettings(0,0,Anchor.BOTTOM_CENTER_L,new HudSize(10,18,30,50,100,200));
        private final TextHudRenderer renderer=new TextHudRenderer();
        Tps(Locale locale){format=new DecimalFormat("#0.#",DecimalFormatSymbols.getInstance(locale));}
        public int window(){return window;}
        public void window(int n){if(n<1||n>30)throw new IllegalArgumentException("rollingAverageWindow 1..30");window=n;}
        public void joined(long now){warming=true;until=now+5000;}
        public void tick(){if(!warming)count++;}
        public void interval(long now){if(samples.size()>=30)samples.remove();samples.add(count);count=0;average(10,now);value=average(window,now);}
        public String average(int n,long now){if(warming){if(now>until)warming=false;return "TPS: Loading...";}int size=Math.min(samples.size(),n);if(size<=0)return "TPS: Loading...";int skip=Math.max(samples.size()-n,0),i=0,sum=0;for(int sample:samples)if(i++>=skip)sum+=sample;float v=Math.max(0f,Math.min(20f,(float)sum/size));return "TPS: "+format.format(v);}
        public TextHudRenderer.Layout render(HudCanvas c,int width,int height,boolean preview,boolean locationEmpty,boolean effectiveGate){if(locationEmpty||!effectiveGate)return null;return renderer.render(c,hud,preview?"TPS: 20.0":value,width,height);}
    }
}
