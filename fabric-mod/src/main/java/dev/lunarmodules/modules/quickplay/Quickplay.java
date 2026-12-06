package dev.lunarmodules.modules.quickplay;

import java.util.*;
import java.util.concurrent.Executor;

/** Portable Quickplay and C_03319..C_03323. Side effects are required adapter requests. */
public final class Quickplay {
    public static final String ID="QUICKPLAY", DATA_PATH="hypixel/quickplay.json";
    public boolean enabled;
    public final Binding quickplayUIKeybind=new Binding("KEY_R");
    private volatile boolean attempted;
    private volatile List<Game> games;
    private final Map<String,Binding> bindings=new HashMap<>();
    public final Set<String> favorites=new LinkedHashSet<>();
    private final Services services;
    public Quickplay(Services services){this.services=Objects.requireNonNull(services);}
    public interface Services {
        String read(String relativePath) throws Exception;
        Executor loader();
        void failure(String operation,Exception error);
        void sendCommand(String command);
        void display(Menu menu);
        String translate(String key);
    }
    public static final class Binding {
        public String value; public boolean shift,control,alt;
        public final boolean suppressInScreen=true,suppressInOverlay=true;
        Binding(String value){this.value=value;}
        public boolean matches(String key,int modifiers){return shift==((modifiers&1)!=0)&&control==((modifiers&2)!=0)&&alt==((modifiers&4)!=0)&&value.equals(key);}
        public String name(){return (control?"CTRL + ":alt?"ALT + ":shift?"SHIFT + ":"")+keyName(value);}
        static String keyName(String key){return (key.contains("_")?key.split("_")[1]:key).replace("MENU","ALT").toUpperCase(Locale.ROOT);}
        Map<String,Object> encode(){Map<String,Object>o=new LinkedHashMap<>();if(alt)o.put("alt",true);if(shift)o.put("shift",true);if(control)o.put("control",true);o.put("value",value);return o;}
        void load(Map<String,Object> v){String key=InputKey.valueOf(Json.string(Json.required(v,"value"))).name();boolean s=Json.bool(v.getOrDefault("shift",false)),c=Json.bool(v.getOrDefault("control",false)),a=Json.bool(v.getOrDefault("alt",false));value=key;shift=s;control=c;alt=a;}
        boolean isDefault(){return value.equals("KEY_NONE")&&!shift&&!control&&!alt;}
    }
    public static final class Game {
        public Game parent;
        public String key,name,icon,command;
        // The original parser deliberately never reads a "disabled" JSON member.
        public boolean disabled;
        public List<Game> modes=List.of();
        public String icon(){return "lunar:icons/hypixel/"+(icon!=null&&!icon.isEmpty()?icon.toLowerCase(Locale.ROOT):"unknown")+".webp";}
        public String command(){return command!=null&&!command.isEmpty()?command:(parent==null?"/l ":"/play ")+key.toLowerCase(Locale.ROOT);}
    }
    public void onEffectiveEnabled(boolean effective){
        if(effective&&!attempted){services.loader().execute(()->{try{List<Game> out=new ArrayList<>();for(Object v:Json.array(Json.parse(services.read(DATA_PATH))))out.add(parseGame(v));games=List.copyOf(out);}catch(Exception e){services.failure("Load QuickPlay Games",e);}});attempted=true;}
    }
    public boolean attempted(){return attempted;}
    public List<Game> games(){return games;}
    public Game parseGame(Object value){Map<String,Object> o=Json.object(value);Game g=new Game();g.key=Json.string(Json.required(o,"key"));g.name=Json.string(Json.required(o,"name"));if(o.containsKey("icon"))g.icon=Json.string(o.get("icon"));if(o.containsKey("command"))g.command=Json.string(o.get("command"));if(o.containsKey("modes")){List<Game>a=new ArrayList<>();for(Object v:Json.array(o.get("modes"))){Game c=parseGame(v);c.parent=g;a.add(c);}g.modes=List.copyOf(a);}return g;}
    public Game find(String key){return find(key,games);}
    private Game find(String key,List<Game> list){for(Game g:list){if(g.key.equals(key))return g;if(g.modes!=null){Game c=find(key,g.modes);if(c!=null)return c;}}return null;}
    public Binding binding(Game g){return bindings.computeIfAbsent(g.key,k->new Binding("KEY_NONE"));}
    public void load(String json){Map<String,Object> o=Json.object(Json.parse(json));if(o.containsKey("qpKeyBinds"))Json.object(o.get("qpKeyBinds")).forEach((k,v)->{Binding b=new Binding("KEY_NONE");bindings.put(k,b);Map<String,Object> stored=Json.object(v);if(stored.get(k)!=null)try{b.load(Json.object(stored.get(k)));}catch(RuntimeException e){services.failure("Option Load "+k,e);}});if(o.containsKey("qpFavorites")){favorites.clear();for(Object v:Json.array(o.get("qpFavorites")))favorites.add(Json.string(v));}}
    public String save(){Map<String,Object> o=new LinkedHashMap<>();if(games!=null&&!games.isEmpty()){Map<String,Object>b=new LinkedHashMap<>();for(Game g:games)saveBinding(g,b);o.put("qpKeyBinds",b);o.put("qpFavorites",new ArrayList<>(favorites));}return Json.write(o);}
    private void saveBinding(Game g,Map<String,Object> out){Binding b=bindings.get(g.key);if(b!=null)out.put(g.key,b.isDefault()?Map.of():Map.of(g.key,b.encode()));if(g.modes!=null)for(Game c:g.modes)saveBinding(c,out);}
    /** effectiveEnabled is the original HYPIXEL brand/module predicate result. */
    public void key(String key,int modifiers,boolean effectiveEnabled,boolean screenOpen,boolean overlayOpen){if(!effectiveEnabled||screenOpen||overlayOpen)return;if(down(quickplayUIKeybind,key,modifiers))services.display(root());for(Map.Entry<String,Binding> e:bindings.entrySet())if(down(e.getValue(),key,modifiers)){Game g=find(e.getKey());if(g!=null)services.sendCommand(g.command());}}
    /** C_02690 DOWN dispatch requires configured modifiers, but permits extra held ones. */
    private boolean down(Binding b,String key,int modifiers){return b.value.equals(key)&&(!b.shift||(modifiers&1)!=0)&&(!b.control||(modifiers&2)!=0)&&(!b.alt||(modifiers&4)!=0);}
    public enum Kind { ROOT, MODES, OPTIONS }
    public enum Font { TITLE, GAME_NAME, SMALL, SMALLER, LARGE, PANEL, OPTION, TOGGLE, BUTTON }
    public enum Shape { M_09600,M_09615,M_09614,M_09566,M_09621,M_09611,M_09563 }
    public record Rect(float x,float y,float width,float height){boolean contains(float mx,float my){return mx>x&&my>y&&mx<x+width&&my<y+height;}}
    public interface Canvas {
        float width(Font font,String text);
        float height(Font font);
        void text(Font font,String text,float x,float y,int color,int shadowColor,boolean centered);
        void icon(String resource,float x,float y,float width,float height,int color);
        void rounded(float x,float y,float width,float height,float radius,int first,int outline,int second);
        /** Exact C_02046 primitive identity; rounding/corner geometry remains native. */
        void shape(Shape primitive,float x,float y,float width,float height,float radius,int color);
    }
    public final class Button {
        public Rect bounds;
        public final Game parent,game;
        public final String command,label;
        public final boolean root,submenu;
        private final Menu back;
        private final Hover first=new Hover(1613047077,-1711276033),second=new Hover(Integer.MIN_VALUE,-1610612736);
        Button(Menu back,Game parent,Game game,String command,String label,boolean root){this.back=back;this.parent=parent;this.game=game;this.command=command;this.label=label;this.root=root;submenu=game!=null&&game.modes!=null&&!game.modes.isEmpty()&&!command.isEmpty();}
        public void click(int mouseButton){
            if(root){if(mouseButton==1){services.display(options(back,game));return;}if(game.modes==null||game.modes.isEmpty())services.sendCommand(game.command());else services.display(modes(root(),game,game.icon()));return;}
            if(game!=null&&!submenu&&mouseButton==1){services.display(options(back,game));return;}
            if(parent==null){if(command.isEmpty())services.display(back);else services.sendCommand(command);}
            else if(submenu)services.display(modes(back,game,parent.icon()));else services.sendCommand(command);
        }
        public void render(Canvas c,float mx,float my,boolean interactive,long now){Rect r=bounds;boolean hover=interactive&&r.contains(mx,my);c.rounded(r.x,r.y,r.width,r.height,4,first.color(hover,now),553648127,second.color(hover,now));if(root){c.icon(game.icon(),r.x,r.y,22,22,-1);c.text(Font.GAME_NAME,label,r.x+30,r.y+4,-1073741825,805306368,false);c.text(Font.SMALL,game.modes==null||game.modes.isEmpty()?"> Go To Lobby":"Select Mode",r.x+30,r.y+12,Integer.MAX_VALUE,805306368,false);}else{String text=(submenu?"> ":"")+label;boolean narrow=c.width(Font.GAME_NAME,text)+12>r.width;c.text(narrow?Font.SMALLER:Font.GAME_NAME,text,r.x+6,r.y+(narrow?5:4),-1073741825,805306368,false);}}
    }
    public final class Menu {
        public final Kind kind;
        public final List<Button> buttons=new ArrayList<>();
        public final Menu previous;
        public final Game game;
        public final String icon;
        public boolean loading;
        private int width,height;
        private Rect panel,done,keybind,favorite;
        public float pixelGrid=1;
        public boolean editing;
        private String pendingModifier;
        private long toggleStart;
        private final Hover doneOutline=new Hover(553648127,1174405119),keyOutline=new Hover(553648127,1174405119);
        Menu(Kind kind,Menu previous,Game game,String icon){this.kind=kind;this.previous=previous;this.game=game;this.icon=icon;}
        private Rect rect(float x,float y,float w,float h){return new Rect(Math.round(x*pixelGrid)/pixelGrid,Math.round(y*pixelGrid)/pixelGrid,w,h);}
        public void init(int width,int height){this.width=width;this.height=height;if(kind==Kind.OPTIONS){previous.init(width,height);float x=width/2f-100,y=height/2f-49;panel=rect(x,y,200,98);done=rect(panel.x+155,panel.y+75,40,15);keybind=rect(panel.x+8,panel.y+30,184,26);favorite=rect(panel.x+8,panel.y+45,184,26);return;}if(loading)return;float x=width/2f-(100+5)*4/2f,y=height/2f-(kind==Kind.ROOT?120:60);int col=0;for(Button b:buttons)if(kind==Kind.MODES||b.root){b.bounds=rect(x+col*105,y,100,kind==Kind.ROOT?22:16);if(col==3){col=0;y+=(kind==Kind.ROOT?22:16)+5;}else col++;}if(kind==Kind.ROOT){col=0;y+=44;for(Button b:buttons)if(!b.root){b.bounds=rect(x+col*105,y,100,16);if(col==3){col=0;y+=21;}else col++;}}}
        public void update(){if(loading&&attempted)services.display(root());}
        public void favorite(boolean checked){if(kind!=Kind.OPTIONS)throw new IllegalStateException();if(checked)favorites.add(game.key);else{favorites.remove(game.key);if(previous.kind==Kind.ROOT)previous.buttons.removeIf(b->!b.root&&b.game==game);}}
        public void click(float mx,float my,int button,long now){if(kind!=Kind.OPTIONS){for(Button b:buttons)if(b.bounds!=null&&b.bounds.contains(mx,my)){b.click(button);return;}return;}Binding b=binding(game);Rect keyButton=rect(keybind.x+keybind.width-82,keybind.y+2,70,12),reset=rect(keybind.x+keybind.width-9,keybind.y+3,8,8);if(editing&&(button==2||button==3||button==4||button==5)){assign("KEY_MOUSE"+(button+1),false,false,false);return;}if(done.contains(mx,my)){done();return;}if(reset.contains(mx,my)&&!isDefault(b)){assign("KEY_NONE",false,false,false);return;}if(keyButton.contains(mx,my)){if(button==1&&!editing)assign("KEY_NONE",false,false,false);else editing=!editing;return;}if(favorite.contains(mx,my)){favorite(!favorites.contains(game.key));toggleStart=now;}}
        private boolean isDefault(Binding b){return b.value.equals("KEY_NONE")&&!b.alt&&!b.shift&&!b.control;}
        private void assign(String key,boolean shift,boolean alt,boolean control){Binding b=binding(game);b.value=key;b.shift=shift;b.alt=alt;b.control=control;editing=false;pendingModifier=null;}
        /** Windows/Linux convenience overload; integrations supply the actual platform input. */
        public void key(String key,Set<String> held){key(key,held,false);}
        public void key(String key,Set<String> held,boolean macos){if(!editing)return;if(key.equals("KEY_ESCAPE")){assign("KEY_NONE",false,false,false);return;}if(Set.of("KEY_LSHIFT","KEY_LCONTROL","KEY_LMENU").contains(key)){pendingModifier=key;return;}assign(key,modifier("KEY_LSHIFT",held,macos),modifier("KEY_LMENU",held,macos),modifier("KEY_LCONTROL",held,macos));}
        /** C_02063.m_09755, including C_02046.isCtrlKeyDown and raw-key fallback. */
        private boolean modifier(String key,Set<String> held,boolean macos){if(held.contains("KEY_LSHIFT"))return key.equals("KEY_LSHIFT");if(macos?(held.contains("KEY_LCOMMAND")||held.contains("KEY_RCOMMAND")):(held.contains("KEY_LCONTROL")||held.contains("KEY_RCONTROL")))return key.equals("KEY_LCONTROL");if(held.contains("KEY_LMENU"))return key.equals("KEY_LMENU");return held.contains(key);}
        public void updateBinding(Set<String> held){updateBinding(held,false);}
        public void updateBinding(Set<String> held,boolean macos){if(editing&&pendingModifier!=null&&!modifier(pendingModifier,held,macos))assign(pendingModifier,false,false,false);}
        private void button(Canvas c,Rect r,String label,int color,boolean active,Hover hover,float mx,float my,boolean interactive,long now){c.rounded(r.x,r.y,r.width,r.height,4,1076176165,553648127,hover.color(active||interactive&&r.contains(mx,my),now));String value=services.translate(label).toUpperCase(Locale.getDefault()).replace(""," ").trim();float x=r.x+r.width/2-c.width(Font.BUTTON,value)/2,y=r.y+r.height/2-c.height(Font.BUTTON);c.text(Font.BUTTON,value,x+1,y+1,536870912,0,false);c.text(Font.BUTTON,value,x,y,color,0,false);}
        private void optionsRender(Canvas c,float mx,float my,boolean interactive,long now){Rect p=panel;float x=p.x,y=p.y,w=p.width,h=p.height;c.shape(Shape.M_09600,x,y+24,w,.5f,0,553648127);c.shape(Shape.M_09615,x,y+1,w,23,5,620756992);c.shape(Shape.M_09600,x,y+h-30,w,.5f,0,553648127);c.shape(Shape.M_09614,x,y+h-29.5f,w,28.5f,5,1157627904);c.shape(Shape.M_09566,x-1,y,w+2,h,4,1073741824);c.shape(Shape.M_09566,x,y+1,w,h-2,3,553648127);c.shape(Shape.M_09621,x,y+1,w,h-2,5,-1090519040);c.text(Font.PANEL,services.translate(game.name+" Options"),x+8,y+6,-1,0,false);button(c,done,"done",-4275267,false,doneOutline,mx,my,interactive,now);Binding b=binding(game);c.text(Font.OPTION,"Keybind",keybind.x,keybind.y+1.5f,-4079426,0,false);button(c,rect(keybind.x+keybind.width-82,keybind.y+2,70,12),editing?"?":b.name(),-4275267,false,keyOutline,mx,my,interactive,now);if(!isDefault(b))c.icon("lunar:icons/reset-14x14.png",keybind.x+keybind.width-9,keybind.y+3,8,8,-1);x=favorite.x;y=favorite.y;boolean checked=favorites.contains(game.key);c.text(Font.OPTION,services.translate("favorite"),x+36,y+1.5f,-4079426,0,false);c.shape(Shape.M_09611,x,y+2,30,10,5,interactive&&favorite.contains(mx,my)?1088611042:551740130);c.shape(Shape.M_09563,x+1,y+3,28,8,2.5f,905969663);float t=toggleStart==0?1:Math.min(1,Math.max(0,(now-toggleStart)/100f));t=(float)Math.pow(t,2);float slide=10*(checked?t:1-t);c.shape(Shape.M_09611,x+slide,y+2,20,10,5,checked?-1356212614:-1344396974);c.shape(Shape.M_09563,x+1+slide,y+3,18,8,2.5f,905969663);c.text(Font.TOGGLE,services.translate(checked?"on":"off"),x+slide+10,y+3,-1,0,true);}
        public void done(){services.display(previous.kind==Kind.ROOT?root():previous);}
        public void render(Canvas c,float mx,float my,boolean interactive,long now){if(kind==Kind.OPTIONS){optionsRender(c,mx,my,interactive,now);return;}if(kind==Kind.ROOT){c.text(Font.TITLE,services.translate(loading?"loadingGames":"chooseGame"),width/2f,height/2f-(loading?10:140),-1,0,true);if(!loading&&!favorites.isEmpty())c.text(Font.TITLE,"Favorites",width/2f,height/2f-120+games.size()/4f*27+16,-1,0,true);}else{float x=width/2f,y=height/2f-100;c.icon(icon,x-16,y-46,32,32,-1);c.text(Font.LARGE,game.name,x,y-10,-1,0,true);c.text(Font.TITLE,services.translate("chooseGame"),x,y+15,-1,0,true);c.text(Font.GAME_NAME,services.translate("keyBindHint"),x,y+25,-536870913,0,true);}if(!loading)for(Button b:buttons)b.render(c,mx,my,interactive,now);}
    }
    public Menu root(){Menu m=new Menu(Kind.ROOT,null,null,null);if(attempted&&games!=null&&!games.isEmpty()){for(Game g:games)m.buttons.add(new Button(m,null,g,g.command(),g.name,true));for(String key:favorites){Game g=find(key);if(g!=null)m.buttons.add(new Button(m,g.parent,g,g.command(),g.parent==null?g.name:g.parent.name+": "+g.name,false));}}else m.loading=true;return m;}
    public Menu modes(Menu previous,Game game,String icon){Menu m=new Menu(Kind.MODES,previous,game,icon);m.buttons.add(new Button(previous,null,null,"","< "+services.translate("returnMenu"),false));if(previous.kind!=Kind.MODES)m.buttons.add(new Button(previous,null,game,"/l "+game.key,services.translate("lobby"),false));for(Game g:game.modes)if(!g.disabled)m.buttons.add(new Button(m,game,g,g.command(),g.name,false));return m;}
    public Menu options(Menu previous,Game game){binding(game);return new Menu(Kind.OPTIONS,previous,game,null);}
    /** C_02036 restarts from the endpoint on reversal, rather than interpolating from current color. */
    public static final class Hover {
        private final int off,on;private boolean hovered;private long start;
        public Hover(int off,int on){this.off=off;this.on=on;}
        public int color(boolean h,long now){if(h!=hovered){hovered=h;start=now;}long remaining=start+125-now;if(start==0||remaining<=0)return h?on:off;float t=(float)(125-remaining)/125;int a=h?off:on,b=h?on:off,result=0;for(int shift=0;shift<32;shift+=8)result|=((int)Math.abs(t*(b>>>shift&255)+(1-t)*(a>>>shift&255))&255)<<shift;return result;}
    }
}
