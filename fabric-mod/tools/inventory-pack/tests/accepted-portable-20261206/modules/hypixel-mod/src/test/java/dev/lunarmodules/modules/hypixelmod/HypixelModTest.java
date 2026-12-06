package dev.lunarmodules.modules.hypixelmod;

import dev.lunarmodules.api.HudCanvas;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import static dev.lunarmodules.modules.hypixelmod.HypixelMod.*;

/** Standalone local-fixture tests. All commands/requests/transforms are captured. */
public final class HypixelModTest {
    private static int checks;
    static void check(boolean value,String why){checks++;if(!value)throw new AssertionError(why);}
    static void eq(Object expected,Object actual,String why){check(Objects.equals(expected,actual),why+": expected "+expected+", got "+actual);}
    static void fails(Class<? extends Throwable> type,Runnable action,String why){try{action.run();throw new AssertionError(why+" did not fail");}catch(Throwable e){check(type.isInstance(e),why+": "+e);}}
    record Node(String text,Integer color,boolean translated,List<Node> children){Node(String text,Integer color){this(text,color,false,List.of());}}
    static final class Access implements ComponentLogic.Access {
        final List<String> transforms=new ArrayList<>();
        public boolean isText(Object n){return !((Node)n).translated;}
        public boolean isTranslatable(Object n){return ((Node)n).translated;}
        public String text(Object n){return ((Node)n).text;}
        public Integer color(Object n){return ((Node)n).color;}
        public List<?> children(Object n){return ((Node)n).children;}
        public String translatedText(Object n){return ((Node)n).text;}
        public boolean regexMatches(Object n,String regex,int color){transforms.add("match:"+regex+":"+color);return Objects.equals(((Node)n).color,color)&&java.util.regex.Pattern.compile(regex).matcher(((Node)n).text).find();}
        public Object replaceRegex(Object n,String regex,String replacement){transforms.add(regex+"=>"+replacement);return new Node(((Node)n).text.replaceFirst(regex,replacement),((Node)n).color);}
        public Object replaceLiteral(Object n,String text,String replacement){transforms.add(text+"=>"+replacement);return new Node(((Node)n).text.replace(text,replacement),((Node)n).color);}
        public Object levelLine(String prefix,int a,String value,int b){return List.of(prefix,a,value,b);}
    }
    static final class Service implements Services {
        String formats,autocomplete="{\"party|p\":{\"__values__\":[\"%PARTY%\"],\"invite|add\":{\"__values__\":[\"%PLAYERS%\"]}},\"lobby\":{}}";
        int formatReads,completionReads;final List<String> commands=new ArrayList<>(),logs=new ArrayList<>();
        final List<Request> requests=new ArrayList<>();final Access access=new Access();
        final Components components=new ComponentLogic(access);CompletableFuture<String> response=new CompletableFuture<>();
        Service() throws Exception{formats=Files.readString(Path.of("reference/bedwars_levels_format.json.txt"));}
        public String resource(String id){if(id.equals(FORMAT_RESOURCE)){formatReads++;return formats;}completionReads++;return autocomplete;}
        public void log(String s,Exception e){logs.add(s);}
        public void sendCommand(String s){commands.add(s);}
        public CompletionStage<String> request(Request r){requests.add(r);return response;}
        public String prefix(Source source){return source.optionId+"Prefix";}
        public Components components(){return components;}
    }
    static HypixelMod create(Service s){return new HypixelMod(s,Locale.US);}
    static String originalString(String suffix,int index) throws Exception {
        for(Object value:Json.array(Json.parse(Files.readString(Path.of("reference/constant-pool.json"))))){Map<String,Object> row=Json.object(value);if(Json.string(row.get("mappedOwner")).endsWith(suffix))for(Object item:Json.array(row.get("strings"))){Map<String,Object> str=Json.object(item);if(Json.number(str.get("index"))==index)return Json.string(str.get("value"));}}
        throw new AssertionError("Missing original constant "+suffix+" #"+index);
    }
    static ChatEvent chat(HypixelMod m,String text,Integer color,long now){ChatEvent e=new ChatEvent(new Node(text,color),text,false);m.chat(e,now,false);return e;}
    static void settingsAndComponents() throws Exception {
        Service s=new Service();HypixelMod m=create(s);Settings o=m.settings;
        eq("\u2726",originalString("/HypixelMod",125),"UTF-8 classfile prefix independent of console encoding");
        eq("?",originalString("/HypixelMod",30),"query-prefix constant distinct from Mystery Box");
        eq("(?i)§[0-9A-FK-OR]",originalString("/C_00148",2),"component strip expression provenance");
        check(o.enabled&&o.hypixelAutocomplete&&o.removeGuildOnTab&&o.removeGuildMotd&&o.useBedwarsLevelsFormat,"true defaults");
        check(!o.autoFriend&&!o.autoGG&&!o.antiGG&&!o.autoTip&&!o.autoWho&&!o.levelHead&&!o.levelAbove,"disabled defaults");
        eq(Source.NETWORK,o.source(),"source default");eq("gg",o.message(),"gg default");eq(-171,o.levelColor,"level color");eq(-11141121,o.levelHeadNumberColor,"number color");
        o.message("x".repeat(249));eq('a',o.validate('a'),"249 accepts one more");o.message("x".repeat(250));eq(null,o.validate('a'),"250 rejects normal");eq('\b',o.validate('\b'),"backspace");eq('\0',o.validate('\0'),"null char");o.message("");eq("gg",o.message(),"empty reset");
        eq("\u00a775\u00a777\u00a77\u00a77\u00a77\u272b",m.formatLevel(57),"five color writes including no digits");
        eq("\u00a76"+"1\u00a7e0\u00a7a0\u00a7b0\u00a7d\u272b",m.formatLevel(1000),"multicolor format");
        check(m.formatLevel(999999).length()>0,"format clamps final index, five digit loop");fails(IndexOutOfBoundsException.class,()->m.formatLevel(-100),"negative index remains visible");
        ComponentLogic c=(ComponentLogic)s.components;
        Node inherited=new Node("",0xffaa00,false,List.of(new Node("joined the lobby!",null)));
        check(!c.containsColoredText(inherited,0xffaa00,"joined the lobby!"),"child does not inherit matching color");
        Node colored=new Node("",null,false,List.of(new Node("",null),new Node("[SHOUT] hi",0xffaa00)));
        check(c.startsWith(colored,"[SHOUT]",0xffaa00),"first nonempty text");
        check(!c.startsWith(new Node("[SH",null,false,List.of(new Node("OUT]",null))),"[SHOUT]",null),"prefix does not flatten");
        check(c.containsColoredText(new Node("root",null,false,List.of(new Node("joined the lobby!",0xffaa00))),0xffaa00,"joined the lobby!"),"recursive own color");
        eq("rootchild",c.content(new Node("root",null,false,List.of(new Node("child",null)))),"plain recursive");
        eq("translated",c.content(new Node("\u00a7atranslated",null,true,List.of(new Node("not appended twice",null)))),"native translated whole component strip");
        Service missing=new Service();missing.formats=null;HypixelMod absent=create(missing);eq(1,missing.logs.size(),"missing format logs");fails(NullPointerException.class,()->absent.formatLevel(1),"missing format explicit failure");fails(NullPointerException.class,()->new HypixelMod(null,Locale.US),"missing service");
    }
    static void chatAndLocation() throws Exception {
        Service s=new Service();HypixelMod m=create(s);m.settings.autoGG=true;m.settings.autoFriend=true;m.settings.hidePrivateMessages=true;
        check(!chat(m,"From Person: hello",null,2000).cancelled,"GG cooldown returns entire handler");
        chat(m," Winner: Blue",null,2001);eq(List.of("/achat gg"),s.commands,"win command captured");eq(2001L,m.lastGG(),"gg time");
        chat(m,"Friend request from [MVP] Person",null,4002);eq("/friend accept Person",s.commands.get(1),"friend final token");
        check(chat(m,"From Person: hello",null,4002).cancelled,"private filter after cooldown");
        m.settings.autoGG=false;m.settings.antiGG=true;check(chat(m,"someone: GOOD GAME",null,5000).cancelled,"antiGG ROOT lowercase");
        m.settings.message("UPPER");check(!chat(m,"someone: UPPER",null,5000).cancelled,"custom message not lowercased");m.settings.antiGG=false;
        m.settings.hideMysteryBoxAnnouncements=true;check(chat(m,"\u2726 Person found a Mystery Box",null,5000).cancelled,"classfile index 125 star prefix");check(!chat(m,"? Person found a Mystery Box",null,5000).cancelled,"index 30 belongs to a different method");
        m.settings.shortChannelNames=true;ChatEvent party=chat(m,"Party > Person",null,5000);eq("P > Person",s.components.content(party.component),"party regex request");
        m.settings.hidePartyChat=true;check(chat(m,"Party > Person",null,5000).cancelled,"party suppression");
        m.settings.removeLobbyStatuses=true;check(chat(m,"joined the lobby!",0xffaa00,5000).cancelled,"gold lobby status");
        m.settings.hideJoinMessages=true;check(chat(m,"Person joined.",0xffff55,5000).cancelled,"yellow regex predicate delegated");
        m.settings.hideTeamChat=true;ChatEvent team=new ChatEvent(new Node("Person: hi",null),"Person: hi",false);m.chat(team,5000,true);check(team.cancelled,"Bedwars team chat broad pattern");
        m.onEffectiveEnabled(true,6000);check(chat(m,MOTD,0x55ffff,6000).cancelled,"MOTD begin");eq(0,m.motdLine(),"motd counter");
        for(int i=1;i<=6;i++)check(chat(m,"any",null,6000+i).cancelled,"MOTD line "+i);eq(-1,m.motdLine(),"motd ends sixth");
        Location lobby=new Location("lobby1","BEDWARS",null,null,"lobby");eq("Name ",m.tabName("Name [TAG]",lobby,true),"tab tag suffix trim");eq("Name [TAG]",m.tabName("Name [TAG]",lobby,false),"tab disabled");
        eq("Name ",s.components.content(m.tabComponent("Name [TAG]",new Node("Name [TAG]",null),lobby,true)),"component literal transform");
        m.settings.autoTip=true;m.settings.autoWho=true;m.onLocation(new Location("mini","SKYBLOCK",null,"Dungeon",null),true);eq("/who",s.commands.get(s.commands.size()-1),"dungeon skips tip, who remains");check(m.awaitingWho(),"awaiting who");
        check(chat(m,"Game hasn't started yet!",null,10000).cancelled,"who response suppressed");check(!m.awaitingWho(),"who state cleared");
        int n=s.commands.size();m.onLocation(lobby,false);eq(n,s.commands.size(),"absent player");m.onLocation(lobby,true);eq(List.of("/tip all","/who"),s.commands.subList(n,n+2),"tip-before-who order");
    }
    static void autocompleteAndLevels() throws Exception {
        Service s=new Service();HypixelMod m=create(s);Set<String> party=new LinkedHashSet<>(List.of("Alice","Bob"));
        check(Arrays.asList(m.complete("/p",party,"Self",List.of())).contains("/party"),"alias root");
        eq(List.of("add","Alice"),Arrays.asList(m.complete("/p A",party,"Self",List.of())),"alias shares child including child command candidates");
        eq(List.of("Alice","Alice"),Arrays.asList(m.complete("/party invite a",party,"Self",List.of("Alice"))),"PLAYERS intentionally duplicates");
        eq(null,m.complete("/p ",null,"Self",List.of()),"party absent leaves unchanged");eq(0,m.complete("/lobby",party,"Self",List.of()).length,"one exact result clears");eq(1,s.completionReads,"one lazy read");
        UUID id=UUID.fromString("12345678-1234-4234-9234-123456789abc");Player p=new Player(id,"Player",false,false);m.settings.levelHead=true;m.nametag(p,new ArrayList<>(),true);check(m.pending().contains(id),"cancelled tag still queues request");
        Session session=new Session(true,true,"0123456789abcdef0123456789abcdef","Bed Wars","https://offline.invalid","commit","test",StandardCharsets.UTF_8);
        for(int i=0;i<3;i++)m.interval(session,true).toCompletableFuture().join();eq(0,s.requests.size(),"every fourth event");CompletionStage<Void> request=m.interval(session,true);eq(1,s.requests.size(),"fourth starts");check(m.pending().isEmpty(),"pending cleared before response");
        Request r=s.requests.get(0);eq("GET",r.method(),"GET policy");check(r.uri().toString().contains("gameMode=Bed+Wars"),"URL encoding");eq("01234567-89ab-cdef-0123-456789abcdef",r.headers().get("X-SourceUuid"),"source UUID format");eq("LunarClient/test",r.headers().get("User-Agent"),"request header");
        m.source(Source.BEDWARS);s.response.complete("{\""+id+"\":123}");request.toCompletableFuture().join();eq(m.formatLevel(123),m.levels().get(id),"response uses CURRENT source settings");
        List<Object> lines=new ArrayList<>();m.nametag(p,lines,false);eq(1,lines.size(),"formatted nametag");eq(0xdf<<24,((Integer)((List<?>)lines.get(0)).get(1))&0xff000000,"223 alpha");
        m.bedwarsFormat(false);check(m.levels().isEmpty()&&m.names().isEmpty()&&m.pending().isEmpty(),"all caches invalidated");
        m.nametag(p,new ArrayList<>(),false);m.disconnect();check(m.names().isEmpty()&&m.levels().containsKey(id)&&m.pending().contains(id),"disconnect clears names only");
        UUID nick=UUID.fromString("00000000-0000-1000-8000-000000001000");eq(17,Source.NETWORK.nickLevel(nick),"signed Long.MIN overflow retained");
        m.nametag(new Player(nick,"Nick",false,false),new ArrayList<>(),false);eq("17",m.levels().get(nick),"UUID v1 synthetic cached");
        m.source(Source.NETWORK);s.response=new CompletableFuture<>();m.nametag(p,new ArrayList<>(),false);for(int i=0;i<3;i++)m.interval(session,true);CompletionStage<Void> missing=m.interval(session,true);s.response.complete("{}");missing.toCompletableFuture().join();check(m.levels().get(id).isEmpty()&&!m.names().containsValue(id),"missing result retains empty level but removes name");
    }
    static final class Canvas implements HudCanvas {
        final List<String> calls=new ArrayList<>();
        public float textWidth(String s){return s.length()*4.25f;}public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){calls.add("push:"+x+":"+y+":"+scale);}public void pop(){calls.add("pop");}
        public void fill(float x,float y,float w,float h,int color){calls.add("fill");}public void text(String s,float x,float y,int color,boolean shadow){calls.add(s);}
    }
    static void tpsAndLocraw() throws Exception {
        HypixelMod m=create(new Service());Tps t=m.tps;eq(10,t.window(),"rolling window");fails(IllegalArgumentException.class,()->t.window(31),"window range");eq("TPS: Loading...",t.average(10,0),"empty sample");
        t.joined(100);for(int i=0;i<40;i++)t.tick();t.interval(5100);eq("TPS: Loading...",t.average(10,5100),"strict warmup");t.interval(5101);for(int i=0;i<30;i++)t.tick();t.interval(6100);eq("TPS: 10",t.average(10,6100),"warmup samples retained, clamp after average");
        t.window(1);t.interval(6200);eq("TPS: 0",t.average(1,6200),"latest empty interval");Canvas canvas=new Canvas();check(t.render(canvas,800,600,true,true,true)==null,"empty location gate");check(t.render(canvas,800,600,true,false,true)!=null,"preview");eq("push:0.0:0.0:1.0",canvas.calls.get(0),"scale-only absolute HUD");check(canvas.calls.contains("TPS: 20.0"),"preview literal");
        List<String> events=new ArrayList<>();Locraw l=new Locraw(new Locraw.Services(){public void command(String c){events.add(c);}public void enteringSkyblock(){events.add("enter");}public void leavingSkyblock(){events.add("leave");}public void locationId(String id){events.add(id);}public void changed(Locraw.Value a,Locraw.Value b){events.add("changed");}public void richStatus(Locraw.RichStatus s){events.add(s.subServer());}});
        l.enable();eq(50,l.delay(),"initial delay");for(int i=0;i<49;i++)l.tick(true,10000);eq(0,events.size(),"no early locraw");l.tick(true,10000);eq(List.of("/locraw"),events,"automatic locraw");eq(10,l.delay(),"first retry");eq(2,l.retries(),"retry counter");for(int i=0;i<10;i++)l.tick(true,10010);eq(20,l.delay(),"second retry delay");for(int i=0;i<20;i++)l.tick(true,10030);eq(30,l.delay(),"third retry");
        check(l.incoming("You are sending commands too fast! Please slow down.",true,10031),"fast warning suppressed");
        check(l.incoming("{\"server\":\"mini\",\"gametype\":\"SKYBLOCK\",\"map\":\"Dungeon\"}",true,10040),"automated locraw hidden");eq(0,l.delay(),"valid reply stops retries");eq(Locraw.Skyblock.DUNGEON,l.value().skyblock(),"source enum map");check(events.indexOf("enter")<events.indexOf("DUNGEON"),"transition before location field");l.publishStatus(l.value());eq("mini",events.get(events.size()-1),"rich status request");
        l.outgoing(true,11000);check(!l.incoming("{\"server\":\"lobby\",\"gametype\":\"BEDWARS\"}",true,16000),"manual five seconds inclusive visible");check(events.contains("leave"),"leave transition");
        l.enable();eq(20,l.delay(),"later enable minimum");for(int i=0;i<18;i++)l.tick(true,20000);l.outgoing(false,20000);eq(4,l.delay(),"other command postpones last ticks");
        eq(false,l.incoming("{\"malformed\":",true,22000),"malformed parser swallowed");l.disable();check(l.value().location().empty(),"disable clears location");
    }
    public static void main(String[] args) throws Exception {settingsAndComponents();chatAndLocation();autocompleteAndLevels();tpsAndLocraw();System.out.println("HypixelModTest PASS checks="+checks+"; original/native execution=false; requests=captured");}
}
