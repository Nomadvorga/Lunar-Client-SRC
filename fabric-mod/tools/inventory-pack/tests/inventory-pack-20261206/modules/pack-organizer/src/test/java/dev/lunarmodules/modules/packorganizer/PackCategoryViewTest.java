package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;

public final class PackCategoryViewTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static void eq(float expected,float actual,String label){check(Float.floatToIntBits(expected)==Float.floatToIntBits(actual),label+" "+actual);}
    public static void category(){
        PackHostFixture f=new PackHostFixture();CategorySetting label=new CategorySetting("label").supplied(()->"Heading").heading().spacer().color(123);PackSettingView v=PackSettingView.create(label,f);v.layout(10,20,100);check(v.categoryLabel()&&v.halfWidth(),"category label identity and spacer");eq(12,v.height(),"label height");f.clear();v.render(f,0,0,false);check(f.events.equals(List.of("host-text:CATEGORY:HEADING:10.0:23.0:123")),"heading suppresses label inset and uses setting color");
        BooleanSetting a=PackHostFixture.bool("a"),b=PackHostFixture.bool("b");CategorySetting group=new CategorySetting("general").supplied(()->"General");SettingsGraph graph=new SettingsGraph();graph.add(a,b).parents(group);graph.build("PACK_ORGANIZER",true,null);PackOrganizer p=PackHostFixture.pack(group);PackSettingsScreen s=f.screen(p);s.layout(10,20,200,140);
        var category=(PackSettingView.CategoryView)s.roots().get(0);eq(24,category.x(),"category +14 instead of ordinary +15");eq(25,category.height(),"category paired children plus 8+3");eq(24,category.children().get(0).x(),"child starts at category x");eq(58,category.children().get(0).y(),"category child +8+3");eq(81,category.children().get(0).width(),"half minus4");
        check(category.mouseDown(25,59,0)&&!a.raw(),"category child click");check(f.events.contains("sound"),"category inherited feedback after successful child");
        a.translations(k->k.equals("aDescription")?"needle":k);s.search().text("needle");s.layout(10,20,200,140);check(category.visibleChildren().size()==1&&category.visibleChildren().get(0).option()==a,"tree search includes child description");eq(-146,category.children().get(1).x(),"tree nonmatch offscreen x");
        s.search().text("General");s.layout(10,20,200,140);check(category.visibleChildren().size()==2,"parent match restores all children");s.search().text("absent");s.layout(10,20,200,140);eq(-146,category.x(),"empty category group excluded at host");s.search().text("");s.layout(10,20,200,140);check(category.visibleChildren().size()==2,"blank query uses full children list");
        AtomicBoolean hide=new AtomicBoolean();label.hiddenWhen(hide::get);hide.set(true);eq(0,v.height(),"hidden category label height zero");
        label.hiddenWhen(()->false);PackSettingsScreen labels=f.screen(PackHostFixture.pack(new CategorySetting("label").supplied(()->"Needle")));labels.search().text("needle");labels.layout(0,0,200,120);eq(-170,labels.roots().get(0).x(),"host search always excludes standalone label");
    }
    public static void failure(){
        PackHostFixture f=new PackHostFixture();CategorySetting c=new CategorySetting("cat").supplied(()->"Category");BooleanSetting a=PackHostFixture.bool("a");SettingsGraph graph=new SettingsGraph();graph.add(a).parents(c);graph.build("PACK_ORGANIZER",true,null);var v=(PackSettingView.CategoryView)PackSettingView.create(c,f);v.layout(0,0,100);a.listen(value->{throw new IllegalStateException("setting");});try{v.mouseDown(15,12,0);throw new AssertionError();}catch(IllegalStateException expected){checks++;}check(!a.raw()&&!f.events.contains("sound"),"child mutation failure precedes category feedback");
    }
    public static void main(String[] args){category();failure();System.out.println("PackCategoryViewTest: "+checks+" checks passed");}
}
