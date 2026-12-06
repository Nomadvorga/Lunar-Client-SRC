package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PackScreenHostTest {
    private static int checks;
    static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    static void eq(float expected,float actual,String label){check(Float.floatToIntBits(expected)==Float.floatToIntBits(actual),label+" expected="+expected+" actual="+actual);}
    public static void concrete(){
        PackHostFixture f=new PackHostFixture();PackOrganizer p=PackOrganizer.registered();p.owner().traits().remove(OwnerTraits.DETAILS);PackSettingsScreen s=f.screen(p);
        check(s.owner()==p,"owner identity");check(!s.hasPositionReset(),"no HUD/child position reset");check(s.roots().size()==1&&s.roots().get(0).option()==p.showIncompatibleSetting,"concrete root");check(p.owner().traits().get(OwnerTraits.PANEL).reset(),"constructor publishes panel flag after controls");
        s.layout(10,20,200,120);PackSettingView root=s.roots().get(0);eq(25,root.x(),"ordinary inset");eq(47,root.y(),"header offset");eq(85,root.width(),"half content width");eq(18,s.scroll().contentHeight(),"half last row and padding");eq(204,s.scroll().x(),"scroll x");eq(80,s.scroll().boxHeight(),"viewport");eq(84,s.search().x(),"search right inset");eq(188,s.resetX(),"reset right inset");
        check(s.mouseDown(root.x()+2,root.y()+3,0),"root input reachable");check(!p.rawShowIncompatible(),"root toggled through host");check(!f.events.contains("sound"),"overridden host input has no inherited sound");
        s.resetDefaults();check(p.rawShowIncompatible()&&f.init==1,"defaults and unchecked screen init");
        s.refreshSettings();check(s.roots().size()==1&&!s.roots().get(0).positioned(),"refresh recreates controls");s.refreshChildren();check(s.roots().size()==1,"child refresh no foreign insertion");
    }
    public static void grid(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());
        float[] heights={14,20,7,9,11};boolean[] half={true,true,false,true,true};List<PackHostFixture.View> views=new ArrayList<>();
        for(int i=0;i<heights.length;i++){var v=new PackHostFixture.View(f,PackHostFixture.bool("v"+i),heights[i],half[i]);views.add(v);s.roots().add(v);}s.layout(10,20,230,180);
        float[] xs={25,125,25,25,125},ys={47,47,67,74,74},ws={100,100,200,100,100};for(int i=0;i<views.size();i++){eq(xs[i],views.get(i).x(),"row x "+i);eq(ys[i],views.get(i).y(),"row y "+i);eq(ws[i],views.get(i).width(),"row width "+i);}eq(42,s.scroll().contentHeight(),"row max publication");
        s.pending(views.get(2));s.layout(10,20,230,180);eq(-20,s.scroll().scroll(),"pending target after content publication");check(s.pending()==null,"pending target cleared");
        var hidden=views.get(4);hidden.option().hiddenWhen(()->true);s.layout(10,20,230,180);eq(31,s.scroll().contentHeight(),"half row preceding trailing hidden is not flushed");check(!s.roots().contains(hidden),"hidden removed after layout");
        f.ratio=2;s.layout(10.24f,20.26f,230,180);eq(10,s.x(),"host rounded x");eq(20.5f,s.y(),"host rounded y");eq(47.5f,s.scroll().y(),"scroll rounds input-derived top");eq(20.26f+27.0f,views.get(0).y(),"root receives original top arithmetic");
    }
    public static void filterHidden(){
        PackHostFixture f=new PackHostFixture();BooleanSetting a=PackHostFixture.bool("first"),b=PackHostFixture.bool("second");a.translations(key->key.equals("first")?"Café Options":key);
        AtomicBoolean hide=new AtomicBoolean(true);b.hiddenWhen(hide::get);PackOrganizer p=PackHostFixture.pack(a,b);PackSettingsScreen s=f.screen(p);PackSettingView old=s.roots().get(1);
        s.layout(0,0,200,100);check(s.hidden().isEmpty()&&s.roots().contains(old),"first hidden observation not retained");s.layout(0,0,200,100);check(!s.roots().contains(old)&&s.hidden().contains(b),"second pass removes hidden");
        hide.set(false);s.layout(0,0,200,100);check(s.roots().size()==2,"unhide recreates");check(s.roots().get(1).option()==b&&s.roots().get(1)!=old&&!s.roots().get(1).positioned(),"recreated sorted root waits one layout");s.layout(0,0,200,100);check(s.roots().get(1).positioned(),"next pass positions recreated root");
        s.search().text("cafe");s.layout(0,0,200,100);eq(15,s.roots().get(0).x(),"normalized word match");eq(-170,s.roots().get(1).x(),"nonmatch offscreen");eq(0,s.roots().get(1).y(),"nonmatch uses header top");
        a.translations(key->key.equals("first")?"Other Label":key.equals("firstDescription")?"cafe":key);s.layout(0,0,200,100);eq(-170,s.roots().get(0).x(),"ordinary root search does not use id/description");
        s.search().text("   ");s.layout(0,0,200,100);eq(15,s.roots().get(0).x(),"nonempty raw whitespace normalizes empty and matches ordinary root");
        p.owner().traits().remove(OwnerTraits.OPTIONS);s.refreshSettings();check(s.roots().isEmpty(),"missing options yields empty host");
    }
    public static void metadata(){
        PackHostFixture f=new PackHostFixture();PackOrganizer p=PackHostFixture.pack(PackHostFixture.bool("x"));
        p.owner().traits().put(OwnerTraits.DETAILS,new OwnerLifecycle.Details("root",new OwnerLifecycle.Runtime(){},Set.of(),Set.of(),new LinkedHashSet<>(List.of("A","B")),false,()->"Pack Test",()->"one|two"));
        PackSettingsScreen s=f.screen(p);check(s.title().equals("P A C K   T E S T"),"spaced uppercase metadata title");s.layout(10,20,200,140);eq(83,s.scroll().y(),"description plus authors measurement");eq(64,s.scroll().boxHeight(),"viewport subtracts description and authors");
        check(f.events.contains("host-wrap:DESCRIPTION:originalAuthorsA, B:188.0"),"localized author prefix and join");f.clear();s.render(f,0,0,false);
        check(f.events.contains("host-text:DESCRIPTION:one:16.0:48.5:-1"),"description origin");check(f.events.contains("host-text:DESCRIPTION:originalAuthorsA, B:16.0:68.5:-1"),"author origin");check(f.events.contains("fill:10.0:46.0:200.0:36.0:352321536"),"description background after text");check(f.depth==0&&!f.clips.active(),"balanced normal frame");
    }
    public static void input(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());PackHostFixture.View a=new PackHostFixture.View(f,PackHostFixture.bool("a"),20,false),b=new PackHostFixture.View(f,PackHostFixture.bool("b"),20,false);s.roots().addAll(List.of(a,b));s.layout(30,10,200,120);a.consumeUp=true;f.clear();
        check(s.mouseDown(s.resetX()+1,s.resetY()+1,0),"preliminary root release consumes");check(f.init==0&&b.ups==0,"release precedes reset and short circuits");a.consumeUp=false;s.mouseDown(s.search().x()+20,s.search().y()+2,0);check(s.editing(),"search focused");s.search().text("abc");check(!s.mouseDown(s.search().x()+1,s.search().y()+1,1)&&s.search().text().isEmpty()&&s.editing(),"host right clear false without focus change");s.mouseUp(0,0,0);check(!s.editing(),"release unconditionally unfocuses search");
        f.clear();check(s.mouseDown(190,14,0),"absolute-x back hit across header");check(f.events.subList(f.events.size()-3,f.events.size()).equals(List.of("back-clear","back-show","back-page:0")),"navigation primitive order");
        s.scroll().scroll(-10);a.consumeDown=true;check(s.mouseDown(a.x()+1,a.y()-10+12,0),"content input translated");check(a.downs==1,"first eligible root handles");
        b.positioned=false;s.key('q',PackSearch.Key.ESCAPE);check(a.keys==1&&b.keys==1,"escape dispatch ignores positioned gate");s.key('q',PackSearch.Key.OTHER);check(a.keys==2&&b.keys==1,"ordinary key uses positioned gate");s.search().editing(true);s.key('x',PackSearch.Key.OTHER);check(a.keys==2&&s.search().text().equals("x"),"search consumes keys");s.key('\0',PackSearch.Key.ESCAPE);check(!s.editing()&&a.keys==2,"escape consumes focus clear");s.key('\0',PackSearch.Key.LEFT);check(f.back==2,"back key navigates when Boolean/category have no editor");
        a.consumeWheel=true;check(s.wheel(-120)&&a.wheels==1&&b.wheels==0,"root wheel short circuit before scrollbar");s.update();check(a.updates==1&&b.updates==0&&s.search().ticks()==1,"update positioned gate plus search tick");s.close();check(a.closes==1&&b.closes==0,"close gate");
    }
    public static void resetOrder(){
        PackHostFixture f=new PackHostFixture();BooleanSetting a=PackHostFixture.bool("a"),b=PackHostFixture.bool("b");PackOrganizer p=PackHostFixture.pack(a,b);a.set(false);b.set(false);a.listen(v->{f.event("reset-a");p.settings.roots().remove(b);});b.listen(v->f.event("reset-b"));PackSettingsScreen s=f.screen(p);f.clear();s.resetDefaults();check(f.events.equals(List.of("reset-a","reset-b","current-screen","screen-gui","init")),"reset flattened snapshot survives listener mutation; init last");
        a.set(false);f.clear();f.screen=new Object();try{s.resetDefaults();throw new AssertionError("cast expected");}catch(ClassCastException expected){checks++;}check(a.raw()&&f.events.get(f.events.size()-1).equals("current-screen"),"unchecked cast only after reset");
        a.set(false);f.screen=null;try{s.resetDefaults();throw new AssertionError("null expected");}catch(NullPointerException expected){checks++;}check(a.raw(),"null screen still resets first");
        a.set(false);f.fail="reset-a";f.clear();try{s.resetDefaults();throw new AssertionError("listener expected");}catch(IllegalStateException expected){checks++;}check(!f.events.contains("current-screen"),"setting failure stops before screen observation");
    }
    public static void layoutFailures(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack(PackHostFixture.bool("a")));s.layout(10,20,200,120);int previous=f.ratioReads;s.scroll().scroll(-12);f.failRatioRead=previous+2;
        try{s.layout(30,40,300,160);throw new AssertionError();}catch(IllegalStateException expected){checks++;}eq(30,s.x(),"x publishes before failed y sample");eq(20,s.y(),"failed y preserves previous y");eq(200,s.width(),"width publication follows both coordinate samples");eq(-12,s.scroll().scroll(),"coordinate failure does not change scroll");
        f.failRatioRead=0;var root=(PackSettingView.BooleanView)s.roots().get(0);BooleanSetting a=(BooleanSetting)root.option();a.hiddenWhen(()->{throw new IllegalStateException("hidden");});s.pending(root);float oldContent=s.scroll().contentHeight();
        try{s.layout(30,40,300,160);throw new AssertionError();}catch(IllegalStateException expected){checks++;}eq(300,s.width(),"root failure follows host geometry");eq(67,s.scroll().y(),"root failure follows scrollbar layout");eq(oldContent,s.scroll().contentHeight(),"root failure precedes content height publication");check(s.pending()==root,"pending target retained on root failure");
    }
    public static void heightResolver(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());f.screen=null;eq(0,s.screenHeight(),"nonbridge current screen height zero");f.screen=(PackSettingsScreen.ScreenBridge)()->new PackSettingsScreen.MainGui(){public void initGui(){}public float panelHeight(){return 111;}};eq(111,s.screenHeight(),"main GUI uses panel height");f.screen=(PackSettingsScreen.ScreenBridge)()->new PackSettingsScreen.AlternateGui(){public void initGui(){}public float alternateHeight(){return 222;}};eq(222,s.screenHeight(),"alternate GUI height");
        int[] reads={0};f.screen=(PackSettingsScreen.ScreenBridge)()->{reads[0]++;return ()->{};};eq(0,s.screenHeight(),"ordinary GUI height");check(reads[0]==3,"ordinary screen independently resolves GUI three times");f.screen=(PackSettingsScreen.ScreenBridge)()->null;try{s.screenHeight();throw new AssertionError();}catch(NullPointerException expected){checks++;}
    }
    public static void main(String[] args){concrete();grid();filterHidden();metadata();input();resetOrder();layoutFailures();heightResolver();System.out.println("PackScreenHostTest: "+checks+" checks passed");}
}
