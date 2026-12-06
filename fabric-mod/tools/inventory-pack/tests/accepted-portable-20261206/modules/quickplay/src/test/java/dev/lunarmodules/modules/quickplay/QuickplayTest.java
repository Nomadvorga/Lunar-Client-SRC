package dev.lunarmodules.modules.quickplay;

import java.util.*;
import java.util.concurrent.Executor;
import dev.lunarmodules.modules.quickplay.Quickplay.Menu;
import static dev.lunarmodules.modules.quickplay.Quickplay.*;

/** Expected coordinates and branches are transcribed from C_03319..23 and widgets. */
public final class QuickplayTest {
    static int checks;
    static void check(boolean ok,String why){checks++;if(!ok)throw new AssertionError(why);}
    static void eq(Object expected,Object actual,String why){check(Objects.equals(expected,actual),why+": "+expected+" != "+actual);}
    static void near(float e,float a,String why){check(Math.abs(e-a)<.0001,why+": "+e+" != "+a);}
    static void fails(Class<? extends Throwable> type,Runnable action,String why){try{action.run();throw new AssertionError(why);}catch(Throwable e){check(type.isInstance(e),why+": "+e);}}
    static final String FIXTURE="""
        [{"key":"BEDWARS","name":"Bed Wars","icon":"BEDWARS","disabled":true,"modes":[
          {"key":"EIGHT_ONE","name":"Solo"},
          {"key":"DREAM","name":"Dream","modes":[{"key":"CASTLE","name":"Castle","command":"/play castle"}]}]},
         {"key":"SKYWARS","name":"SkyWars"},{"key":"DUELS","name":"Duels"},{"key":"ARCADE","name":"Arcade"},
         {"key":"SPECIAL","name":"Special","command":"/special"}]
        """;
    static final class Service implements Services {
        String data=FIXTURE;int reads,loads;boolean fail;Executor executor=Runnable::run;
        final List<String> commands=new ArrayList<>(),failures=new ArrayList<>();final List<Menu> screens=new ArrayList<>();
        public String read(String path) throws Exception{reads++;eq(DATA_PATH,path,"exact data path");if(fail)throw new Exception("fixture failure");return data;}
        public Executor loader(){loads++;return executor;}
        public void failure(String operation,Exception e){failures.add(operation);}
        public void sendCommand(String command){commands.add(command);}
        public void display(Menu menu){screens.add(menu);}
        public String translate(String key){return key;}
    }
    record Draw(String operation,String value,float x,float y,float w,float h,int color){}
    static final class Capture implements Canvas {
        final List<Draw> draws=new ArrayList<>();
        public float width(Font font,String text){return text.length()*(font==Font.GAME_NAME?7f:3f);}
        public float height(Font font){return 7;}
        public void text(Font font,String text,float x,float y,int color,int shadow,boolean centered){draws.add(new Draw("text:"+font,text,x,y,centered?1:0,shadow,color));}
        public void icon(String resource,float x,float y,float w,float h,int color){draws.add(new Draw("icon",resource,x,y,w,h,color));}
        public void rounded(float x,float y,float w,float h,float r,int first,int outline,int second){eq(4f,r,"card rounding");draws.add(new Draw("round","",x,y,w,h,first));}
        public void shape(Shape s,float x,float y,float w,float h,float r,int color){draws.add(new Draw(s.name(),"",x,y,w,h,color));}
        Draw find(String value){return draws.stream().filter(d->d.value.equals(value)).findFirst().orElseThrow();}
    }
    static Quickplay loaded(Service s){Quickplay q=new Quickplay(s);q.onEffectiveEnabled(true);return q;}
    static void loadingAndData(){
        Service s=new Service();Quickplay q=new Quickplay(s);check(!q.enabled,"disabled module");eq("KEY_R",q.quickplayUIKeybind.value,"UI bind default");check(q.quickplayUIKeybind.suppressInOverlay&&q.quickplayUIKeybind.suppressInScreen,"both suppressors");
        eq("{}",q.save(),"no games, no serialization");q.onEffectiveEnabled(false);eq(0,s.reads,"disabled no I/O");q.onEffectiveEnabled(true);q.onEffectiveEnabled(true);eq(1,s.reads,"one attempt");eq(5,q.games().size(),"ordered top level");
        Game root=q.find("BEDWARS"),solo=q.find("EIGHT_ONE");eq(root,solo.parent,"recursive parent");check(!root.disabled,"disabled input ignored");eq("/l bedwars",root.command(),"lobby default lower ROOT");eq("/play eight_one",solo.command(),"mode default");eq("/special",q.find("SPECIAL").command(),"explicit command");eq("lunar:icons/hypixel/bedwars.webp",root.icon(),"resource identity");eq("lunar:icons/hypixel/unknown.webp",solo.icon(),"missing icon fallback identity");eq(null,q.find("bedwars"),"lookup exact");
        Service broken=new Service();broken.fail=true;Quickplay b=loaded(broken);b.onEffectiveEnabled(false);b.onEffectiveEnabled(true);eq(1,broken.reads,"failure no retry");eq(List.of("Load QuickPlay Games"),broken.failures,"failure consumer");check(b.root().loading,"failure loading screen retained");
        List<Runnable> queued=new ArrayList<>();Service delayed=new Service();delayed.executor=queued::add;Quickplay d=loaded(delayed);check(d.attempted()&&d.games()==null,"attempt flag before load completion");Menu loading=d.root();loading.update();check(delayed.screens.get(0).loading,"original update rebuilds loading while attempted");queued.get(0).run();loading.update();check(!delayed.screens.get(1).loading,"completed load rebuild");
        fails(NullPointerException.class,()->new Quickplay(null),"missing service");fails(NoSuchElementException.class,()->q.parseGame(Json.parse("{}")),"required game fields");fails(IllegalArgumentException.class,()->Json.parse("[1,]"),"malformed JSON");eq(1L,Json.number(Json.parse("1.9")),"Gson integer coercion");
    }
    static void persistenceAndInput(){
        Service s=new Service();Quickplay q=loaded(s);Game solo=q.find("EIGHT_ONE");Binding b=q.binding(solo);eq("KEY_NONE",b.value,"game bind default");
        b.value="KEY_B";b.control=true;q.favorites.add("EIGHT_ONE");q.favorites.add("BEDWARS");q.favorites.add("EIGHT_ONE");
        Map<String,Object> data=Json.object(Json.parse(q.save())),bindings=Json.object(data.get("qpKeyBinds"));
        Map<String,Object> outer=Json.object(bindings.get("EIGHT_ONE")),inner=Json.object(outer.get("EIGHT_ONE"));eq("KEY_B",inner.get("value"),"C_02712 codec enum identity");eq(true,inner.get("control"),"modifier codec");check(!outer.containsKey("default")&&!inner.containsKey("alt"),"config codec differs from provide UI metadata");eq(List.of("EIGHT_ONE","BEDWARS"),Json.array(data.get("qpFavorites")),"ordered favorites");
        Quickplay copy=loaded(new Service());copy.load(q.save());eq("KEY_B",copy.binding(copy.find("EIGHT_ONE")).value,"roundtrip bind");check(copy.binding(copy.find("EIGHT_ONE")).control,"roundtrip modifier");
        q.binding(q.find("DUELS"));Map<String,Object> saved=Json.object(Json.object(Json.parse(q.save())).get("qpKeyBinds"));eq(Map.of(),saved.get("DUELS"),"default binding retains empty outer record");
        q.key("KEY_B",0,true,false,false);eq(0,s.commands.size(),"required modifier");q.key("KEY_B",3,true,false,false);eq(List.of("/play eight_one"),s.commands,"DOWN dispatcher allows extra modifiers");check(!b.matches("KEY_B",3),"m_12843 exact-modifier helper remains separate");
        q.key("KEY_B",2,true,true,false);q.key("KEY_B",2,true,false,true);q.key("KEY_B",2,false,false,false);eq(1,s.commands.size(),"screen overlay effective gates");q.key("KEY_R",4,true,false,false);eq(1,s.screens.size(),"UI extra modifier permitted");
        q.load("{\"qpKeyBinds\":{\"EIGHT_ONE\":{}},\"qpFavorites\":[\"BEDWARS\"]}");eq("KEY_NONE",q.binding(solo).value,"missing id resets binding");eq(Set.of("BEDWARS"),q.favorites,"favorites replace");q.load("{}");eq(Set.of("BEDWARS"),q.favorites,"absent favorites preserved");
        q.load("{\"qpKeyBinds\":{\"EIGHT_ONE\":{\"EIGHT_ONE\":{\"value\":\"B\"}}}}");eq("KEY_NONE",q.binding(solo).value,"provide display name is not the persistence enum codec");eq(List.of("Option Load EIGHT_ONE"),s.failures,"invalid enum decode reported");
        for(InputKey key:InputKey.values()){Binding parsed=new Binding("KEY_NONE");parsed.load(Map.of("value",key.name()));eq(key.name(),parsed.value,"every original enum identity accepted");}
    }
    static void menusAndGeometry(){
        Service s=new Service();Quickplay q=loaded(s);q.favorites.add("EIGHT_ONE");q.favorites.add("BEDWARS");q.favorites.add("missing");Menu root=q.root();root.init(800,600);eq(7,root.buttons.size(),"valid favorite cards only");
        Rect first=root.buttons.get(0).bounds;eq(new Rect(190,180,100,22),first,"root card origin and size");eq(new Rect(190,207,100,22),root.buttons.get(4).bounds,"four-column wrap");eq(new Rect(190,251,100,16),root.buttons.get(5).bounds,"favorites begin after 44px on current row");
        check(!first.contains(190,190)&&first.contains(191,190)&&!first.contains(290,190),"strict interior hit testing");
        Capture c=new Capture();root.render(c,-1,-1,true,1000);eq(5L,c.draws.stream().filter(d->d.operation.equals("icon")).count(),"root icons only");near(400,c.find("chooseGame").x,"title center");near(160,c.find("chooseGame").y,"title y");near(229.75f,c.find("Favorites").y,"fractional games/4 title source arithmetic");
        root.buttons.get(0).click(0);Menu modes=s.screens.get(0);eq(Kind.MODES,modes.kind,"submenu");eq(4,modes.buttons.size(),"return lobby and two modes");modes.init(800,600);eq(new Rect(190,240,100,16),modes.buttons.get(0).bounds,"modes origin");modes.buttons.get(0).click(0);eq(root.kind,s.screens.get(1).kind,"return root");
        modes.buttons.get(1).click(0);eq("/l BEDWARS",s.commands.get(0),"explicit lobby card keeps case");modes.buttons.get(2).click(0);eq("/play eight_one",s.commands.get(1),"leaf click");modes.buttons.get(3).click(1);Menu nested=s.screens.get(2);eq(Kind.MODES,nested.kind,"right submenu opens modes");eq(2,nested.buttons.size(),"nested no duplicate lobby");eq("lunar:icons/hypixel/bedwars.webp",nested.icon,"submenu parent icon");
        Menu options=q.options(root,q.find("EIGHT_ONE"));options.init(800,600);Capture panel=new Capture();options.render(panel,-1,-1,true,1000);eq("M_09600",panel.draws.get(0).operation,"panel source draw order");near(300,panel.draws.get(0).x,"panel centered x");near(275,panel.draws.get(0).y,"panel first separator");eq(7L,panel.draws.stream().limit(7).filter(d->d.operation.startsWith("M_")).count(),"all recovered panel passes");near(308,panel.find("Solo Options").x,"panel title");near(282.5f,panel.find("Keybind").y,"key label: panel y + 30 + 1.5");
        options.click(411,284,0,1000);check(options.editing,"key widget editing");options.key("KEY_B",Set.of("KEY_LSHIFT","KEY_LCONTROL"));Binding bind=q.binding(q.find("EIGHT_ONE"));check(bind.shift&&!bind.control&&!bind.alt,"modifier priority");
        options.click(411,284,0,1100);options.key("KEY_B",Set.of("KEY_LCONTROL"));check(bind.control&&!bind.alt,"ctrl retained");options.click(411,284,0,1200);options.key("KEY_B",Set.of("KEY_LMENU"));check(bind.alt&&!bind.control,"alt retained");
        options.click(411,284,0,1300);options.key("KEY_LSHIFT",Set.of("KEY_LSHIFT"));check(options.editing,"deferred modifier");options.updateBinding(Set.of());eq("KEY_LSHIFT",bind.value,"modifier release standalone");check(!bind.shift,"standalone no flag");
        options.click(411,284,0,1400);options.click(0,0,4,1400);eq("KEY_MOUSE5",bind.value,"editing captures mouse outside widget");
        options.click(411,284,0,1500);options.key("KEY_ESCAPE",Set.of());eq("KEY_NONE",bind.value,"escape resets");
        options.click(411,284,0,1510);options.key("KEY_B",Set.of("KEY_RCONTROL"),false);check(bind.control,"right control via isCtrlKeyDown");
        options.click(411,284,0,1520);options.key("KEY_B",Set.of("KEY_RCOMMAND"),true);check(bind.control&&!bind.alt,"mac Command via isCtrlKeyDown");
        options.click(411,284,0,1530);options.key("KEY_B",Set.of("KEY_LCONTROL","KEY_LMENU"),true);check(bind.alt&&!bind.control,"mac raw-control fallback loses priority to left Alt");
        options.click(309,300,0,1600);check(!q.favorites.contains("EIGHT_ONE"),"favorite toggle off");eq(6,root.buttons.size(),"existing favorite removed by object identity");options.click(309,300,0,1700);check(q.favorites.contains("EIGHT_ONE"),"favorite toggled on");
        options.click(456,327,0,1800);eq(Kind.ROOT,s.screens.get(s.screens.size()-1).kind,"done rebuilds root");
        Quickplay.Hover hover=new Quickplay.Hover(0x00000000,0xffffffff);eq(0,hover.color(false,1000),"hover off");eq(0,hover.color(true,1000),"hover starts endpoint");eq(0x7e7e7e7e,hover.color(true,1062),"float linear channels truncated");eq(0xffffffff,hover.color(false,1063),"reversal jumps to endpoint");eq(0,hover.color(false,1188),"125ms completes");
    }
    public static void main(String[] args){loadingAndData();persistenceAndInput();menusAndGeometry();System.out.println("QuickplayTest PASS checks="+checks+"; original/native execution=false; commands=captured");}
}
