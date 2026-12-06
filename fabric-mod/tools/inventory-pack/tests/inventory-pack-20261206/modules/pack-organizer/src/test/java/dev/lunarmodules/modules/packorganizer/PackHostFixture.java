package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Inert font/input/raster bridge. Never touches a game, network or profile. */
final class PackHostFixture implements PackSettingsScreen.Context,PackSettingsScreen.Canvas,PackSettingsScreen.Parent {
    final List<String> events=new ArrayList<>();final PackClipStack clips=new PackClipStack();final PackScroll.Offset offset=new PackScroll.Offset();
    long time=1000;float ratio=1;boolean mouse,ctrl,shift,altLeft,altRight,flush;String clipboard="",fail="";int depth,init,back,ratioReads,mouseReads,failRatioRead;long[] times;int timeIndex;
    Object screen=(PackSettingsScreen.ScreenBridge)()->{event("screen-gui");return new PackSettingsScreen.Gui(){public void initGui(){event("init");init++;}public float height(){event("gui-height");return 300;}};};
    void event(String value){events.add(value);if(!fail.isEmpty()&&(value.equals(fail)||value.startsWith(fail+":")))throw new IllegalStateException("injected "+fail);}
    void clear(){events.clear();}
    PackSettingsScreen screen(PackOrganizer owner){return owner.settingsScreen(this,this,clips,offset);}
    static PackOrganizer pack(Setting<?>... settings){PackOrganizer p=PackOrganizer.registered();p.owner().traits().remove(OwnerTraits.DETAILS);p.settings.roots().clear();p.settings.roots().addAll(Arrays.asList(settings));return p;}
    static BooleanSetting bool(String id){BooleanSetting b=new BooleanSetting(id,true);b.translations(k->k);return b;}
    public long nowMillis(){event("clock");return times==null?time:times[Math.min(timeIndex++,times.length-1)];}
    public float pixelRatio(){ratioReads++;event("ratio");if(failRatioRead==ratioReads)throw new IllegalStateException("injected ratio read");return ratio;}
    public String componentText(String key){event("component:"+key);return key;}
    public void clickSound(){event("sound");}public void reinitializeScreen(){event("guarded-init");}
    public Object currentScreen(){event("current-screen");return screen;}
    public SettingScale.Source scaleSource(){event("scale-source");return new SettingScale.Source(){public SettingScale.Resolution resolution(){event("resolution");return new SettingScale.Resolution(600,600,300,300,300,300,2);}public boolean clientPresent(){return true;}public boolean managerPresent(){return true;}public SettingScale.Settings settings(){return new SettingScale.Settings(SettingScale.Mode.ALL,false);}public boolean clientReady(){return true;}public boolean highDpiDisabled(){return false;}public int version(){return 10;}public boolean displayAvailable(){return true;}public int displayHeight(){return 600;}public int logicalHeight(){return 600;}public SettingScale.Screen screen(){return SettingScale.Screen.MOD_MENU;}};}
    public boolean leftMouseDown(){mouseReads++;event("mouse");return mouse;}
    public String trimSearch(String text,float width,boolean reverse){event("trim:"+text+":"+width+":"+reverse);int count=Math.max(0,Math.min(text.length(),(int)Math.floor(width/4)));return reverse?text.substring(text.length()-count):text.substring(0,count);}
    public PackSearch.Clipboard clipboard(){event("clipboard");return new PackSearch.Clipboard(){public String get(){event("clipboard-get");return clipboard;}public void set(String text){event("clipboard-set:"+text);clipboard=text;}};}
    public boolean ctrlDown(){event("ctrl");return ctrl;}public boolean leftShiftDown(){event("left-shift");return shift;}public boolean shiftDown(){event("shift");return shift;}public boolean leftAltDown(){event("left-alt");return altLeft;}public boolean rightAltDown(){event("right-alt");return altRight;}
    public List<String> hostWrap(PackSettingsScreen.Font font,String text,double width){event("host-wrap:"+font+":"+text+":"+width);return Arrays.asList(text.split("\\|",-1));}
    public float hostWidth(PackSettingsScreen.Font font,String text){event("host-width:"+font+":"+text);return text.length()*4;}
    public int hostFontHeight(PackSettingsScreen.Font font){event("host-height:"+font);return 8;}
    public float hostText(PackSettingsScreen.Font font,String text,float x,float y,int color){event("host-text:"+font+":"+text+":"+x+":"+y+":"+color);return x+text.length()*4;}
    public float width(SettingControl.Font font,String text){event("width:"+font+":"+text);return text.length()*4;}
    public List<String> wrap(SettingControl.Font font,String text,double width){event("wrap:"+font+":"+text);return Arrays.asList(text.split("\\|",-1));}
    public void text(SettingControl.Font font,String text,float x,float y,int color,boolean centered){event("text:"+font+":"+text+":"+x+":"+y+":"+color+":"+centered);}
    public void roundedFill(float x,float y,float width,float height,float radius,int color){event("rounded:"+x+":"+y+":"+width+":"+height+":"+radius+":"+color);}
    public void roundedOutline(float x,float y,float width,float height,float radius,int color){event("outline:"+x+":"+y+":"+width+":"+height+":"+radius+":"+color);}
    public void panel(float x,float y,float width,float height,float radius,int color){event("panel");}
    public void tooltipBackground(float x,float y,float width,float height,float radius,int color){event("tooltip:"+x+":"+y+":"+width+":"+height+":"+radius+":"+color);}
    public void hostPanel(float x,float y,float width,float height,float radius,int color,boolean a,boolean b,boolean c,boolean d){event("host-panel:"+x+":"+y+":"+width+":"+height+":"+radius+":"+color+":"+a+":"+b+":"+c+":"+d);}
    public void fill(float x,float y,float width,float height,int color){event("fill:"+x+":"+y+":"+width+":"+height+":"+color);}
    public void push(){event("push");depth++;}public void pop(){event("pop");depth--;}
    public void translate(double x,double y,double z){event("translate:"+x+":"+y+":"+z);}
    public void rotate(float angle,float x,float y,float z){event("rotate");}
    public void texture(String location,float x,float y,float width,float height,int color){event("texture:"+location+":"+x+":"+y+":"+width+":"+height+":"+color);}
    public void icon(String location,float scale,float x,float y,int color){event("icon:"+location+":"+scale+":"+x+":"+y+":"+color);}
    public void searchBackground(float x,float y,float width,float height,float radius,int background,int border,int color){event("search-background:"+x+":"+y+":"+width+":"+height);}
    public void cursorRectangle(float x,float y,float right,float bottom,int color){event("cursor:"+x+":"+y+":"+right+":"+bottom);}
    public void selectionBegin(){event("selection-begin");}public void selectionRectangle(float x,float y,float width,float height,int color){event("selection:"+x+":"+y+":"+width+":"+height);}public void selectionEnd(){event("selection-end");}public void ibeam(){event("ibeam");}
    public boolean scissorActive(){event("clip-active");return clips.active();}public int[] saveScissor(){event("save-scissor");return clips.pop(this);}public void restoreScissor(int[] rectangle){event("restore-scissor");clips.restore(this,rectangle);}
    public boolean needsFlush(){event("needs-flush");return flush;}public void flush(){event("flush");}public int version(){event("version");return 29;}public void endBatch(){event("end-batch");}public void scissorEnabled(boolean enabled){event("scissor-enabled:"+enabled);}public void scissor(int x,int y,int width,int height){event("scissor:"+x+":"+y+":"+width+":"+height);}
    public void clearSearch(){event("back-clear");}public void showList(){event("back-show");back++;}public void selectPage(int index){event("back-page:"+index);}
    static final class View implements PackSettingView {
        final Setting<?> option;final PackHostFixture f;float x,y,w,h;boolean positioned,half,consumeUp,consumeDown,consumeWheel,consumeDrag;int downs,ups,renders,keys,updates,closes,wheels;
        View(PackHostFixture f,Setting<?> option,float height,boolean half){this.f=f;this.option=option;h=height;this.half=half;}
        public Setting<?> option(){return option;}public float x(){return x;}public float y(){return y;}public float width(){return w;}public float height(){f.event("view-height:"+option.id());return h;}public boolean halfWidth(){return half;}public boolean positioned(){return positioned;}
        public void layout(float x,float y,float width){f.event("view-layout:"+option.id());this.x=x;this.y=y;w=width;positioned=true;}
        public boolean hit(float mx,float my){return mx>x&&mx<x+w&&my>y&&my<y+h;}
        public boolean mouseDown(float x,float y,int button){f.event("view-down:"+option.id()+":"+y);downs++;return consumeDown;}public boolean mouseUp(float x,float y,int button){f.event("view-up:"+option.id()+":"+y);ups++;return consumeUp;}public boolean mouseDrag(float x,float y,int button){f.event("view-drag:"+option.id());return consumeDrag;}
        public void render(PackSettingsScreen.Canvas c,float x,float y,boolean hover){f.event("view-render:"+option.id()+":"+y+":"+hover);renders++;}public void tooltip(PackSettingsScreen.Canvas c,float x,float y){f.event("view-tooltip:"+option.id()+":"+y);}
        public void update(){f.event("view-update:"+option.id());updates++;}public void key(char c,Object key){f.event("view-key:"+option.id());keys++;}public boolean wheel(int delta){f.event("view-wheel:"+option.id());wheels++;return consumeWheel;}public void close(){f.event("view-close:"+option.id());closes++;}
    }
}
