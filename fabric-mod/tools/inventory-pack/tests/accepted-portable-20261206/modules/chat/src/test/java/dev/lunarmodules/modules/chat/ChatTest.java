package dev.lunarmodules.modules.chat;

import java.awt.image.BufferedImage;
import java.io.*;
import java.lang.reflect.Modifier;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import static dev.lunarmodules.modules.chat.ChatComponent.Decoration.*;

/** Golden cases are taken from the captured Chat/helpers/consumers, not a client runtime.
 * No test resolves DNS, opens a URL, sends a message or accesses a profile. */
public final class ChatTest {
    private static int checks;
    private static void eq(Object expected,Object actual){checks++;if(!Objects.equals(expected,actual))throw new AssertionError("expected="+expected+", actual="+actual);}
    private static void yes(boolean value){eq(true,value);}
    private static void near(double expected,double actual){checks++;if(Math.abs(expected-actual)>0.00001)throw new AssertionError("expected="+expected+", actual="+actual);}
    private static final Chat.IncomingContext PLAYER=new Chat.IncomingContext(true,false,false,"Player","Nick",false);
    private static final class Fixture implements Chat.Effects,Chat.Content,HoverImagePreview.Services,HoverImagePreview.Canvas {
        long now=1_000_000,nanos=1_000_000_000;
        boolean delay,failRead,failDecode,closed,disconnected,failDomain;
        int submissions,opens,textures;
        String translated="\u00a7aTranslated";
        final List<String> events=new ArrayList<>();
        final List<FutureTask<BufferedImage>> jobs=new ArrayList<>();
        final List<HoverImagePreview.Request> requests=new ArrayList<>();
        final Map<Integer,ChatComponent> history=new HashMap<>();
        final List<Exception> errors=new ArrayList<>();
        byte[] pixels;
        BufferedImage textureImage;
        List<HoverImagePreview.Vertex> vertices;
        final Chat chat;
        Fixture(){
            try{BufferedImage image=new BufferedImage(800,400,BufferedImage.TYPE_INT_ARGB);image.setRGB(0,0,0x7F123456);
                ByteArrayOutputStream out=new ByteArrayOutputStream();ImageIO.write(image,"png",out);pixels=out.toByteArray();
            }catch(IOException ex){throw new AssertionError(ex);}
            chat=new Chat(()->now,Clock.fixed(Instant.parse("2026-12-05T13:04:05Z"),ZoneOffset.UTC),()->Locale.US,this,this,
                new Chat.FilterCatalog(List.of(Pattern.compile("bad"),Pattern.compile(""),Pattern.compile("()")),Pattern.compile("evil"),
                    List.of(Pattern.compile("BAD",Pattern.CASE_INSENSITIVE)),Pattern.compile("worse")),this);
        }
        public void sound(String resource){events.add("sound:"+resource);}
        public void clipboard(String text){events.add("clipboard:"+text);}
        public void copiedToast(String key,String preview){events.add("toast:"+key+":"+preview);}
        public boolean openFilterFile(File file){events.add("open:"+file.getName());return true;}
        public void filterReloaded(String text){events.add("filter-toast:"+text);}
        public void deleteHistoryMessage(int id,boolean apollo){events.add("delete:"+id+":"+apollo);}
        public ChatComponent historyMessage(int id){events.add("history:"+id);return history.get(id);}
        public void error(Exception e,String context){errors.add(e);events.add("error:"+context);}
        public void rebuildAliasOptions(){events.add("alias-options");}
        public void refreshAliasScreen(){events.add("alias-screen");}
        public List<? extends CommandAliases.Panel> visibleAliasPanels(){return List.of(new CommandAliases.Panel(){
            public CommandAliases owner(){return chat.aliases;}
            public void expand(){events.add("alias-expand");}
        });}
        public String nativeTranslatedText(ChatComponent c){return translated;}
        public String compactDebug(ChatComponent c){return "compact:"+c.value();}
        public String topPrivateDomain(String host) throws Exception{
            if(failDomain)throw new IllegalArgumentException("fixture domain failure");
            return switch(host){case "i.imgur.com"->"imgur.com";case "cdn.allowed.example"->"allowed.example";default->host;};
        }
        public Future<BufferedImage> submit(Callable<BufferedImage> job){submissions++;FutureTask<BufferedImage> future=new FutureTask<>(job);jobs.add(future);if(!delay)future.run();return future;}
        public HoverImagePreview.Connection open(HoverImagePreview.Request request){
            requests.add(request);opens++;closed=false;disconnected=false;
            return new HoverImagePreview.Connection(){
                public InputStream input() throws IOException{
                    if(failRead)throw new IOException("fixture I/O failure");
                    return new ByteArrayInputStream(failDecode?new byte[]{1,2,3}:pixels){public void close() throws IOException{closed=true;events.add("stream-close");super.close();}};
                }
                public void disconnect(){disconnected=true;events.add("disconnect");}
            };
        }
        public long cacheNanos(){return nanos;}
        public Object createNativeTexture(BufferedImage image){textureImage=image;events.add("texture-create");return ++textures;}
        public void deleteTexture(String resource){events.add("texture-delete:"+resource);}
        public void loadTexture(String resource,Object handle){events.add("texture-load:"+resource+":"+handle);}
        public void error(Exception ex){errors.add(ex);events.add("preview-error");}
        public void stateM01243(){events.add("state:01243");}
        public void color(float r,float g,float b,float a){events.add("white:"+r+","+g+","+b+","+a);}
        public void translate(double x,double y,double z){events.add("translate:"+x+","+y+","+z);}
        public void texturedQuad(String resource,List<HoverImagePreview.Vertex> v,boolean batched){events.add("quad:"+resource+":"+batched);vertices=v;}
        Chat.Event message(String text,int id){return new Chat.Event(ChatComponent.text(text),text,text,id);}
        void incoming(Chat.Event e){chat.incoming(e,PLAYER);}
        HoverImagePreview.Frame frame(boolean modern){return new HoverImagePreview.Frame(1000,600,new HoverImagePreview.Pointer(950,200),null,true,false,modern);}
    }
    public static void main(String[] args)throws Exception{
        ImageIO.setUseCache(false);defaults();components();eventsAndFiltering();timestampsAndStacking();copyAndAliases();previews();
        System.out.println("ChatTest PASS checks="+checks+"; captured transport/render/history; profile writes=0; network=0; original execution=0");
    }
    @FunctionalInterface private interface ReadLines {List<String> read(File file)throws IOException;}
    private static Chat.FilterStore store(ReadLines lines){return new Chat.FilterStore(){
        private boolean created;
        public boolean exists(File file){return created;}
        public boolean createFile(File file){created=true;return true;}
        public List<String> readAllLines(File file)throws IOException{yes(created);return lines.read(file);}
    };}
    private static void defaults()throws Exception{
        Fixture f=new Fixture();Chat c=f.chat;ChatSettings s=c.settings;yes(c.enabled);eq(Map.of(),c.save());
        Set<String> trueDefaults=Set.of("unlimitedChat","stackMessagesTimeBased","chatShadow","noCloseMyChat","chatPingSound","smoothChat","showBrackets","twelveHourClock","timestampItalics","copyChatRightClick","fullscreenImage");
        int booleans=0;for(var field:ChatSettings.class.getFields())if(!Modifier.isStatic(field.getModifiers())&&field.getType()==boolean.class){eq(trueDefaults.contains(field.getName()),field.get(s));booleans++;}eq(31,booleans);
        eq(10,s.timeBasedStackMessagesTimeframe);eq(1.0F,s.chatBackgroundOpacity);eq(5.0F,s.inputFieldOpacity);eq(3,s.smoothChatSpeed);
        eq(0.0,s.minImageSize);eq(30.0,s.maxImageSize);eq(ChatSettings.Profanity.OFF,s.profanity);eq(ChatSettings.Color.OFF,s.chatNameColor);
        eq(ChatSettings.Color.GRAY,s.timestampColor);eq(ChatSettings.Color.GRAY,s.bracketsColor);eq("",s.customWhitelistedDomains);
        eq(new ChatSettings.Binding("KEY_LCONTROL",false,false,false),s.copyChatBind);eq(new ChatSettings.Binding("KEY_NONE",false,false,false),s.copyChatDebugBind);eq("KEY_NONE",s.chatVisibilityKeybind);
        eq(Float.floatToIntBits((3.0F-1.0F)/(10.0F-1.0F)*(0.01F-0.001F)+0.001F),Float.floatToIntBits(c.smoothSpeed()));eq(1.0F,c.inputOpacity());
        s.inputFieldOpacity=10;eq(2.0F,c.inputOpacity());s.longChatSingleplayer=true;s.modernChatLengthHypixel=true;
        eq(10000,c.inputLength(true,true,100));eq(256,c.inputLength(false,true,100));eq(100,c.inputLength(false,false,100));
        c.visibilityKey();yes(c.hidden());yes(c.bypassHudCache());c.enabled=false;eq(false,c.hidden());eq(false,c.smooth());eq(false,c.bypassHudCache());eq(1.0F,c.inputOpacity());eq(100,c.inputLength(true,true,100));
        c.enabled=true;List<String> failures=new ArrayList<>();s.loadOptions(Map.of("minImageSize",3.8,"maxImageSize",21.6,"inputFieldOpacity",10.1,"chatNameColor","gray"),(k,e)->failures.add(k));
        eq(4.0,s.minImageSize);eq(22.0,s.maxImageSize);eq(10.0F,s.inputFieldOpacity);yes(failures.containsAll(List.of("inputFieldOpacity","chatNameColor")));eq(ChatSettings.Color.OFF,s.chatNameColor);
        s.loadOptions(Map.of());eq(5.0F,s.inputFieldOpacity);eq(Map.of(),s.saveOptions());
        s.setNumber("smoothChatSpeed",4.6);eq(5,s.smoothChatSpeed);s.setNumber("maxImageSize",2.5);eq(3.0,s.maxImageSize);
        s.setNumber("inputFieldOpacity",100);eq(10.0F,s.inputFieldOpacity);s.setNumber("chatBackgroundOpacity",-1);eq(0.0F,s.chatBackgroundOpacity);
        s.loadOptions(Map.of("chatBackgroundOpacity",1.000000001));eq(1.0F,s.chatBackgroundOpacity); // float codec converts before range check
        s.loadOptions(Map.of());
        c.load(Map.of("version",0,"chat_enabled_bl",false,"options",Map.of("smooth_chat_speed_nr","7","chat_shadow_bl",false,"input_field_opacity_nr","8.5","chatVisibilityKeybind","k")),new File("fixture-root"),"profile",store(p->List.of()));
        eq(false,c.enabled);eq(7,s.smoothChatSpeed);eq(false,s.chatShadow);eq(8.5F,s.inputFieldOpacity);eq("KEY_K",s.chatVisibilityKeybind);
        Map<String,Object> saved=c.save();c.load(saved,new File("fixture-root"),"profile",store(p->List.of()));eq(saved,c.save());
        eq(new File("null"+File.separator+"p","profanity_filter.txt"),Chat.filterPath(null,"p"));
        boolean missing=false;try{Chat.requireNativeLayout();}catch(UnsupportedOperationException ex){missing=ex.getMessage().contains("version chat GUI");}yes(missing);
        eq("(Lcom/moonsworth/lunar/p_23/p_49/p_10/C_00617;IZ)V",Chat.NATIVE_BOUNDARIES.get(0).descriptor());
    }
    private static void components(){
        var style=ChatComponent.Style.empty().color(0x123456).decorate(BOLD).hover(ChatComponent.text("bad hover"));
        ChatComponent node=ChatComponent.text("pre bad post").style(style).append(ChatComponent.text("bad child"));
        ChatComponent result=node.transform(Pattern.compile("bad"),m->ChatComponent.text("*".repeat(m.value().length())).style(m.style()));
        eq("pre ",result.value());eq(3,result.children().size());eq("***",result.children().get(0).value());eq(" post",result.children().get(1).value());
        eq(ChatComponent.Style.empty(),result.children().get(0).style());eq("*** hover",text(result.style().hoverText()));eq("pre *** post*** child",text(result));
        eq("pre bad postbad child",text(node));
        ChatComponent full=ChatComponent.text("bad").style(style).append(ChatComponent.text("tail"));
        ChatComponent replacement=full.transform(Pattern.compile("bad"),m->ChatComponent.text("***").style(m.style()));
        eq(style,replacement.style());eq("***tail",text(replacement)); // replacement keeps its own original hover
        ChatComponent name=ChatComponent.text("X").style(ChatComponent.Style.empty().color(0xFF0000));
        replacement=full.transform(Pattern.compile("bad"),m->name);eq("Xtail",text(replacement));eq("*** hover",text(result.style().hoverText()));
        eq("X hover",text(replacement.style().hoverText()));eq(Integer.valueOf(0xFF0000),replacement.style().rgb());
        ChatComponent split=ChatComponent.text("Pla").append(ChatComponent.text("yer"));eq(false,split.containsLiteral("Player"));
        ChatComponent translated=new ChatComponent(ChatComponent.Kind.TRANSLATABLE,"key",style,List.of(),List.of("before",ChatComponent.text("bad"),5,ChatComponent.text("bad")),Map.of("fallback","literal"));
        ChatComponent changed=translated.transform(Pattern.compile("bad"),m->ChatComponent.text("***").style(m.style()));
        eq(List.of("before",ChatComponent.text("***"),ChatComponent.text("***")),changed.arguments());eq(translated.attributes(),changed.attributes());eq(false,translated.containsLiteral("bad"));
        eq("literal",translated.plainText());
        eq("key",new ChatComponent(ChatComponent.Kind.TRANSLATABLE,"key",ChatComponent.Style.empty(),List.of(),List.of(ChatComponent.text("ignored")),Map.of()).plainText());
        eq("tail",new ChatComponent(ChatComponent.Kind.NBT,"path",ChatComponent.Style.empty(),List.of(ChatComponent.text("tail")),List.of(),Map.of()).plainText());
        eq("[test@atlas]",new ChatComponent(ChatComponent.Kind.OBJECT,"minecraft:test",ChatComponent.Style.empty(),List.of(),List.of(),Map.of("type","sprite","atlas","minecraft:atlas")).plainText());
        eq("[test]",new ChatComponent(ChatComponent.Kind.OBJECT,"minecraft:test",ChatComponent.Style.empty(),List.of(),List.of(),Map.of("type","sprite","atlas","minecraft:blocks")).plainText());
        eq("[unknown player head]",new ChatComponent(ChatComponent.Kind.OBJECT,"",ChatComponent.Style.empty(),List.of(),List.of(),Map.of("type","player-head")).plainText());
        eq("v!",new ChatComponent(ChatComponent.Kind.SCORE,"player",ChatComponent.Style.empty(),List.of(ChatComponent.text("!")),List.of(),Map.of("scoreValue","v")).plainText());
        eq("bad hover",text(changed.style().hoverText())); // translatable renderSelf always reports replaced=true
        eq("",text(ChatComponent.text("tail").transform(Pattern.compile("^"),m->ChatComponent.text("")))); // source's end>0 trailing-text condition
        Fixture f=new Fixture();eq("Translated",f.chat.textContent(translated));eq("x\u00a7x",Chat.stripFormatting("\u00a7Ax\u00a7x"));
        eq(ChatComponent.text(""),ChatComponent.text("").append(ChatComponent.text("")));
    }
    private static String text(ChatComponent c){return c.textContent(v->{throw new AssertionError("unexpected translation");});}
    private static void eventsAndFiltering(){
        Fixture f=new Fixture();Chat c=f.chat;Chat.Event e=f.message("Player",1);f.incoming(e);eq(List.of("sound:minecraft:entity.experience_orb.pickup"),f.events);
        f.events.clear();e=f.message("player",2);f.incoming(e);eq(List.of(),f.events);
        e=new Chat.Event(ChatComponent.text("Pla").append(ChatComponent.text("yer")),"Player","Player",3);f.incoming(e);eq(List.of(),f.events);
        c.settings.chatPingExactMatch=true;f.incoming(f.message("PlayerX",4));eq(List.of(),f.events);f.incoming(f.message("[Player]",5));eq(1,f.events.size());
        for(String suffix:List.of(" has joined"," joined the lobby!"," spooked into the lobby!")){f.events.clear();f.incoming(f.message("Player"+suffix,5));eq(List.of(),f.events);}
        Chat.pingIgnoredText("skip");f.incoming(f.message("Player skip",6));eq(List.of(),f.events);Chat.pingIgnoredText(null);
        c.settings.profanity=ChatSettings.Profanity.NORMAL;c.optionsChanged();e=f.message("bad evil",7);f.incoming(e);yes(e.profane);eq("*** ****",text(e.component));
        c.settings.stopProfaneMessages=true;e=f.message("bad Player",8);f.events.clear();f.incoming(e);yes(e.cancelled);eq(List.of(),f.events);
        e=f.message("bad Player",9);c.incoming(e,new Chat.IncomingContext(true,false,true,"Player",null,false));eq(false,e.cancelled);eq("bad Player",text(e.component));eq(List.of(),f.events);
        e=f.message("{bad Player",10);c.incoming(e,new Chat.IncomingContext(true,true,false,"Player",null,false));eq(false,e.changed);eq(false,e.cancelled);
        c.settings.disableChat=true;e=f.message("clean",11);f.incoming(e);yes(e.cancelled);c.settings.disableChat=false;
        c.settings.profanity=ChatSettings.Profanity.OFF;c.settings.chatNameColor=ChatSettings.Color.AQUA;c.settings.chatNameBold=true;c.optionsChanged();
        e=f.message("Player",12);c.outgoingFilter(e,true,"Player");eq(Integer.valueOf(0x55FFFF),e.component.style().rgb());eq(Boolean.TRUE,e.component.style().decorations().get(BOLD));eq(false,e.profane);
        e=f.message("Player",13);e.cancelled=true;c.outgoingFilter(e,true,"Player");eq(false,e.changed);
        c.settings.profanity=ChatSettings.Profanity.CUSTOM;c.optionsChanged();
        c.reloadFilter(new File("fixture-root"),"fixture",store(file->{eq("profanity_filter.txt",file.getName());return List.of("a.b"," ");}));
        eq("(\\Qa.b\\E)|",Chat.customAlternatives(List.of("a.b"," ")));yes(c.customPattern().matcher("").find());
        e=f.message("a.b",14);c.outgoingFilter(e,true,"Player");yes(e.profane);eq("***",text(e.component));
        c.reloadFilter(new File("fixture-root"),"fixture",store(file->List.of()));e=f.message("unfiltered",15);c.outgoingFilter(e,true,"Player");eq(false,e.profane);
        Pattern prior=c.customPattern();c.reloadFilter(new File("fixture-root"),"fixture",store(file->{throw new IOException("fixture");}));eq(prior,c.customPattern());eq("error:Loading ChatMod",f.events.get(f.events.size()-1));
        f.events.clear();yes(c.openFilter(new File("fixture-root"),"fixture"));eq(List.of("open:profanity_filter.txt"),f.events);
        f.events.clear();yes(c.reloadFilterButton(new File("fixture-root"),"fixture",store(file->{throw new IOException("fixture");})));
        eq(List.of("error:Loading ChatMod","filter-toast:Reloaded custom filter!"),f.events); // notification follows even the caught I/O failure
        boolean missingStore=false;try{c.reloadFilter(new File("fixture-root"),"fixture",null);}catch(NullPointerException expected){missingStore=true;}yes(missingStore);
        c.enabled=false;e=f.message("Player",16);f.incoming(e);eq(false,e.changed);
    }
    private static void timestampsAndStacking(){
        Fixture f=new Fixture();Chat c=f.chat;c.settings.chatPingSound=false;c.settings.chatTimestamps=true;
        Chat.Event e=f.message("hello",1);f.incoming(e);eq("[1:04] hello",text(e.component));eq(Boolean.TRUE,e.component.children().get(0).style().decorations().get(ITALIC));
        c.settings.twelveHourClock=false;c.settings.showAmPm=true;c.settings.showSeconds=true;c.settings.showBrackets=false;c.settings.timestampBold=true;c.optionsChanged();
        e=f.message("hi",2);f.incoming(e);eq("13:04:05 PM hi",text(e.component));eq(Integer.valueOf(0xAAAAAA),e.component.children().get(0).style().rgb());
        c.settings.chatTimestamps=false;c.settings.stackMessages=true;
        e=f.message("A",10);f.incoming(e);eq(1,c.trackedStackCount());eq(false,e.changed);
        f.now+=1000;e=f.message("A",11);f.incoming(e);eq("A [x2]",text(e.component));yes(e.replacePrevious);
        e=f.message("B",12);f.incoming(e);e=f.message("A",13);f.incoming(e);eq("A [x3]",text(e.component));eq(false,e.replacePrevious);eq(List.of("delete:11:false"),f.events);
        f.now+=10_000;e=f.message("A",14);f.incoming(e);eq("A [x4]",text(e.component)); // strict greater-than expiry
        f.now+=10_001;e=f.message("A",15);f.incoming(e);eq("A [x5]",text(e.component));eq(0,c.trackedStackCount()); // consecutive counter survives map expiry
        c.worldChanged();eq(0,c.trackedStackCount());e=f.message("A",16);f.incoming(e);eq(false,e.changed);
        c.settings.chatStackIgnoreBlank=true;e=f.message("",17);f.incoming(e);eq(false,e.changed);e=f.message("A",18);f.incoming(e);eq("A [x2]",text(e.component));
        c.worldChanged();c.settings.chatStackIgnoreBreak=true;for(String line:List.of("","---","\u25ac\u25ac")){yes(Chat.isBreakLine(line));e=f.message(line,19);f.incoming(e);eq(false,e.changed);}eq(false,Chat.isBreakLine("-\u25ac"));eq(false,Chat.isBreakLine(" "));
        c.settings.chatStackIgnoreBreak=false;c.settings.chatStackIgnoreBlank=false;c.settings.stackMessagesTimeBased=true;
        e=f.message("A",20);f.incoming(e);c.settings.stackMessagesTimeBased=false;f.incoming(f.message("B",21));e=f.message("A",22);f.incoming(e);eq(false,e.changed);e=f.message("A",23);f.incoming(e);eq("A [x2]",text(e.component));
    }
    private static void copyAndAliases(){
        Fixture f=new Fixture();Chat c=f.chat;c.settings.copyChat=true;Chat.hoveredMessage(-1);eq(false,c.copy(true,false,true));
        ChatComponent component=ChatComponent.text("a\u0100\u00ff\ud83d\ude00");f.history.put(7,component);Chat.hoveredMessage(7);
        yes(c.copy(true,false,true));eq(List.of("history:7","clipboard:a\u0100\u00ff\ud83d\ude00","toast:copiedMessage:a\u00ff"),f.events);f.events.clear();
        yes(c.copy(false,true,false));eq("clipboard:compact:a\u0100\u00ff\ud83d\ude00",f.events.get(1));eq(false,c.copy(false,true,true));
        eq(false,c.rightClick(0,true,true,false,true));yes(c.rightClick(1,true,true,false,true));c.settings.copyChatRightClick=false;eq(false,c.rightClick(1,true,true,false,true));
        Chat.hoveredMessage(999);f.events.clear();yes(c.copy(true,false,true));eq("clipboard:",f.events.get(1));Chat.hoveredMessage(-1);
        CommandAliases a=c.aliases;eq(false,a.enabled);a.enabled=true;f.events.clear();CommandAliases.Alias row=a.add();eq(List.of("alias-options","alias-screen","alias-expand"),f.events);row.alias="Go";row.command="TARGET Mixed";
        eq("/target mixed  Suffix CASE",c.outgoingAlias("/GO  Suffix CASE",false,true));eq("/GO",c.outgoingAlias("/GO",true,true));
        row.caseSensitive=true;eq("/GO",a.outgoing("/GO",false,true));eq("/TARGET Mixed Arg",a.outgoing("/Go Arg",false,true));
        CommandAliases.Alias second=a.add();second.alias="TARGET";second.command="other";eq("/Go x",a.outgoing("/Go x",false,true));
        a.remove(second);row.alias=" /Go ";eq("/ /Go",row.normalizedAlias());row.alias="Go";row.command="Go";eq("/Go",a.outgoing("/Go",false,true));
        row.command="end";Map<String,Object> saved=a.save();a.load(saved);eq(saved,a.save());eq("/Go -> /end (caseSensitive)",a.aliases().get(0).displayName("empty","caseSensitive"));
        c.enabled=false;eq("/Go",c.outgoingAlias("/Go",false,true));
    }
    private static void previews()throws Exception{
        Fixture f=new Fixture();Chat c=f.chat;HoverImagePreview p=c.preview();eq(false,p.hover("https://imgur.com/a",null,true));c.settings.hoverImagePreview=true;
        yes(p.hover(null,"\u00a7ahttps://imgur.com/a 'https://lunr.pics/b'",true));eq(List.of("https://i.imgur.com/a.png","https://lunr.pics/i/b.png"),p.urls());
        eq(1,f.submissions);eq(new HoverImagePreview.Request("https://i.imgur.com/a.png","GET",Map.of("Accept","image/*","User-Agent","LunarClient-Java")),f.requests.get(0));yes(f.closed);yes(f.disconnected);
        f.events.clear();HoverImagePreview.Geometry g=p.render(f.frame(true),f);near(700,g.x());near(250,g.y());near(300,g.width());near(150,g.height());
        eq(0x7F563412,f.textureImage.getRGB(0,0));eq(List.of("texture-create","texture-delete:lunar:hover_image","texture-load:lunar:hover_image:1","state:01243","white:1.0,1.0,1.0,1.0","translate:0.0,0.0,200.0","quad:lunar:hover_image:true"),f.events);
        eq(new HoverImagePreview.Vertex(700,400,0,0,1,255,255,255,255),f.vertices.get(0));eq(new HoverImagePreview.Vertex(700,250,0,0,0,255,255,255,255),f.vertices.get(3));
        p.render(f.frame(true),f);eq(1,f.textures);f.delay=true;p.key(false,true,"KEY_LCONTROL");yes(p.hover(null,"https://imgur.com/a https://lunr.pics/b",true));eq("https://i.imgur.com/a.png",p.selectedUrl());eq(2,f.submissions);
        f.jobs.get(1).run();yes(p.hover(null,"https://imgur.com/a https://lunr.pics/b",true));eq("https://lunr.pics/i/b.png",p.selectedUrl());
        p.reset();eq(false,p.active());eq(2,p.cachedCount());yes(p.hover("https://imgur.com/raw",null,false));eq("https://imgur.com/raw",p.selectedUrl());f.jobs.get(2).run();
        g=p.render(f.frame(false),f);near(50,g.y());eq(0x7F123456,f.textureImage.getRGB(0,0));
        f.delay=false;p.reset();yes(p.hover("https://denied.example/a",null,true));eq(3,f.submissions);eq(null,p.render(f.frame(true),f));
        c.settings.customWhitelistedDomains="ALLOWED.EXAMPLE, other.example";c.optionsChanged();eq(0,p.cachedCount());yes(p.hover("https://cdn.allowed.example/a",null,true));eq(4,f.submissions);
        f.failDomain=true;p.reset();p.hover("https://invalid/a",null,true);eq(4,f.submissions);f.failDomain=false;
        f.failRead=true;p.reset();p.hover("https://imgur.com/io",null,true);yes(f.disconnected);eq(null,p.render(f.frame(true),f));eq(List.of(),f.errors);f.failRead=false;
        f.failDecode=true;p.reset();p.hover("https://imgur.com/notimage",null,true);yes(f.closed);yes(f.disconnected);eq(null,p.render(f.frame(true),f));f.failDecode=false;
        p.reset();p.hover("https://imgur.com/geometry",null,true);c.settings.fullscreenImage=false;c.settings.minImageSize=80;c.settings.maxImageSize=30;
        g=p.render(f.frame(true),f);near(300,g.width());near(150,g.height());near(250,g.y()); // equality with min proceeds to max check
        c.settings.minImageSize=90;g=p.render(f.frame(true),f);near(900,g.width());near(450,g.height());near(0,g.y()); // strictly below min returns min before checking max
        c.settings.minImageSize=0;c.settings.maxImageSize=30;c.settings.fullscreenImage=true;
        var shiftFrame=new HoverImagePreview.Frame(1000,600,new HoverImagePreview.Pointer(0,0),null,true,true,true);
        p.render(shiftFrame,f);f.now+=125;g=p.render(shiftFrame,f);near(475,g.width());f.now+=125;g=p.render(new HoverImagePreview.Frame(1000,600,new HoverImagePreview.Pointer(0,0),null,true,false,true),f);near(800,g.width());
        // Holding shift begins the inverse animation immediately after completion.
        p.render(shiftFrame,f);f.now+=125;g=p.render(shiftFrame,f);near(475,g.width());
        var replay=new HoverImagePreview.ReplayPointer(10,20,20,40,HoverImagePreview.ReplayAnchor.CENTER,HoverImagePreview.ReplayAnchor.END,0.5F,1001,601);
        eq(new HoverImagePreview.Pointer(485,571),replay.position());
        c.settings.fullscreenImage=false;g=p.render(new HoverImagePreview.Frame(1000,600,new HoverImagePreview.Pointer(0,0),replay,true,false,true),f);near(485,g.x());near(0,g.y());
        p.render(new HoverImagePreview.Frame(1000,600,new HoverImagePreview.Pointer(0,0),null,false,false,true),f);eq(false,p.active());
        p.clearCache();for(int i=0;i<11;i++){p.reset();p.hover("https://imgur.com/cache"+i,null,true);}eq(10,p.cachedCount());int before=f.submissions;
        f.nanos+=TimeUnit.MINUTES.toNanos(5);p.reset();p.hover("https://imgur.com/cache10",null,true);eq(before+1,f.submissions);eq(1,p.cachedCount());
        BufferedImage pixel=new BufferedImage(1,1,BufferedImage.TYPE_INT_ARGB);pixel.setRGB(0,0,0xA1123456);eq(pixel,HoverImagePreview.copyPixels(pixel,true));eq(0xA1563412,pixel.getRGB(0,0));
    }
}
