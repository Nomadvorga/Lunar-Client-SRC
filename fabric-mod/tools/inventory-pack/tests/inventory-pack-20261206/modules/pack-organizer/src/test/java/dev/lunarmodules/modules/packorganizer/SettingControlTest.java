package dev.lunarmodules.modules.packorganizer;

import java.util.*;

/** Golden semantic draw calls, not a raster/native-client comparison. */
public final class SettingControlTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String message){checks++;try{action.run();}catch(IllegalStateException expected){return;}throw new AssertionError(message);}
    private record Call(String operation,List<Object> arguments) { }
    private static Call call(String operation,Object... arguments){return new Call(operation,Arrays.asList(arguments));}
    private static final class Context implements SettingControl.Context {
        long time=1000;int sounds,reinitializations,clockReads;final Deque<Long> times=new ArrayDeque<>();
        public long nowMillis(){clockReads++;return times.isEmpty()?time:times.removeFirst();}
        public float pixelRatio(){return 2.0f;}
        public String componentText(String key){return key.toUpperCase();}
        public void clickSound(){sounds++;}
        public void reinitializeScreen(){reinitializations++;}
    }
    private static final class Canvas implements SettingControl.Canvas {
        final List<Call> calls=new ArrayList<>();boolean clipped,flush,failWrap,failFlush,failTexture;int wraps=1;float labelWidth=10,mediumWidth=10;
        public float width(SettingControl.Font font,String text){return font==SettingControl.Font.LABEL?labelWidth:font==SettingControl.Font.MEDIUM_LABEL?mediumWidth:20.0f;}
        public List<String> wrap(SettingControl.Font font,String text,double width){calls.add(call("wrap",font,text,width));if(failWrap)throw new IllegalStateException("wrap");return wraps==1?List.of(text):List.of("first","second");}
        public void text(SettingControl.Font f,String t,float x,float y,int c,boolean center){calls.add(call("text",f,t,x,y,c,center));}
        public void roundedFill(float x,float y,float w,float h,float r,int c){calls.add(call("fill",x,y,w,h,r,c));}
        public void roundedOutline(float x,float y,float w,float h,float r,int c){calls.add(call("outline",x,y,w,h,r,c));}
        public void panel(float x,float y,float w,float h,float r,int c){calls.add(call("panel",x,y,w,h,r,c));}
        public void tooltipBackground(float x,float y,float w,float h,float r,int c){calls.add(call("tooltip",x,y,w,h,r,c));}
        public void push(){calls.add(call("push"));}public void pop(){calls.add(call("pop"));}
        public void translate(double x,double y,double z){calls.add(call("translate",x,y,z));}
        public void rotate(float angle,float x,float y,float z){calls.add(call("rotate",angle,x,y,z));}
        public void texture(String location,float x,float y,float w,float h,int c){calls.add(call("texture",location,x,y,w,h,c));if(failTexture)throw new IllegalStateException("texture");}
        public boolean scissorActive(){return clipped;}
        public int[] saveScissor(){calls.add(call("save"));return new int[]{1,2,3,4};}
        public void restoreScissor(int[] state){calls.add(call("restore",state[0],state[1],state[2],state[3]));}
        public boolean needsFlush(){return flush;}public void flush(){calls.add(call("flush"));if(failFlush)throw new IllegalStateException("flush");}
    }
    public static void main(String[] args){
        Context context=new Context();BooleanSetting option=new BooleanSetting("switch",true);option.name(()->"Switch");SettingControl checkbox=option.control(context);check(checkbox instanceof SettingControl.Checkbox,"childless Boolean uses checkbox");eq(checkbox.title(),"S W I T C H","title spacing");checkbox.layout(10.24f,20.26f,200.0f);
        eq(checkbox.x(),10.0f,"pixel snapped x");eq(checkbox.y(),20.5f,"pixel snapped y");eq(checkbox.height(),14.0f,"checkbox height");check(checkbox.halfWidth(),"default half-width");check(!checkbox.hit(10.0f,21.0f)&&checkbox.hit(10.1f,21.0f),"strict hit edges");
        context.time=1050;Canvas canvas=new Canvas();checkbox.render(canvas,11.0f,22.0f,true);
        eq(canvas.calls,List.of(call("text",SettingControl.Font.LABEL,"Switch",46.0f,22.0f,-4079426,false),call("fill",10.0f,22.5f,30.0f,10.0f,5.0f,1088611042),call("outline",11.0f,23.5f,28.0f,8.0f,2.5f,905969663),call("fill",12.5f,22.5f,20.0f,10.0f,5.0f,-1356212614),call("outline",13.5f,23.5f,18.0f,8.0f,2.5f,905969663),call("text",SettingControl.Font.TINY,"ON",22.5f,23.5f,-1,true)),"checkbox source draw sequence at 50ms squared easing");
        check(checkbox.click(11,22,2)&&!option.get(),"all mouse buttons toggle as original");context.time=1100;canvas.calls.clear();checkbox.render(canvas,0,0,false);eq(canvas.calls.get(3),call("fill",17.5f,22.5f,20.0f,10.0f,5.0f,-1344396974),"off animation uses 1-progress");
        checkbox.enabled(()->false);check(!checkbox.click(11,22,0)&&!checkbox.mouseDown(11,22,0),"disabled event predicate");checkbox.reset();check(option.get()&&context.reinitializations==1,"reset reinitializes only changed default");checkbox.reset();eq(context.reinitializations,1,"default reset has no screen side effect");
        option.hiddenWhen(()->true);eq(checkbox.height(),0.0f,"hidden checkbox zero measured height");option.hiddenWhen(null);
        Canvas tooltip=new Canvas();tooltip.clipped=true;tooltip.flush=true;tooltip.wraps=2;checkbox.tooltip(tooltip,100,200,"Description");
        eq(tooltip.calls,List.of(call("translate",0.0,0.0,100.0),call("save"),call("wrap",SettingControl.Font.TINY,"Description",150.0),call("tooltip",108.0f,206.0f,160.0f,21.0f,4.0f,-1275068416),call("text",SettingControl.Font.TOOLTIP,"first",112.5f,209.0f,-1,false),call("text",SettingControl.Font.TOOLTIP,"second",112.5f,217.0f,-1,false),call("flush"),call("restore",1,2,3,4),call("translate",0.0,0.0,-100.0)),"tooltip wraps, offsets, depth, flush and clip restore");

        BooleanSetting parent=new BooleanSetting("parent",false),a=new BooleanSetting("alpha",true),b=new BooleanSetting("beta",true),c=new BooleanSetting("gamma",true);parent.name(()->"Parent");a.name(()->"Álpha");parent.children(List.of(a,b,c));SettingControl.Tree tree=(SettingControl.Tree)parent.control(context);eq(tree.contentHeight(),42.0f,"three half children consume two rows plus header");check(tree.halfWidth()&&tree.height()==14.0f,"collapsed Boolean tree");tree.expanded(true);tree.layout(10.24f,20.26f,200.0f);eq(tree.height(),49.0f,"expanded content plus seven");
        eq(List.of(tree.children().get(0).x(),tree.children().get(0).y(),tree.children().get(0).width()),List.of(14.0f,37.5f,90.0f),"first child +4/+3 offsets and -10 width");eq(List.of(tree.children().get(1).x(),tree.children().get(1).y()),List.of(114.0f,37.5f),"second half column");eq(tree.children().get(2).y(),51.5f,"next row increments fourteen");
        canvas.calls.clear();context.time=1200;tree.render(canvas,0,0,false);check(canvas.calls.contains(call("translate",99.0,27.5,1.0)),"expanded header arrow at half width minus eleven");check(canvas.calls.contains(call("rotate",45.0f,0.0f,0.0f,1.0f)),"arrow uses 200ms linear animation");check(canvas.calls.contains(call("panel",10.0f,35.5f,198.0f,34.0f,6.0f,548450480)),"expanded panel dimensions and color");
        check(tree.mouseDown(43,22,0)&&!parent.expanded()&&!parent.get(),"header after x+32 only collapses");check(tree.mouseDown(11,22,0)&&parent.get()&&parent.expanded(),"toggle sets expanded equal new Boolean");
        check(tree.mouseDown(15,38,0)&&!a.get(),"child event changes option");eq(context.sounds,1,"child click sound occurs after accepted event");
        check(tree.search("alpha"),"normalized word-prefix search");eq(tree.visibleChildren(),List.of(tree.children().get(0)),"search selects only matching child");tree.layout(10,20,200);eq(tree.children().get(1).x(),-190.0f,"nonmatching child moved left by width");eq(tree.contentHeight(),28.0f,"search count recalculates visible row height");
        check(tree.search("parent"),"parent match exposes all children");eq(tree.visibleChildren().size(),3,"parent match includes children");check(!tree.search(" "),"blank query returns false");eq(tree.visibleChildren().size(),3,"blank query restores original child list");
        boundaries();System.out.println("SettingControlTest: "+checks+" checks");
    }
    private static void boundaries(){
        Context zero=new Context();zero.time=0;SettingControl atZero=new BooleanSetting("zero",true).control(zero);atZero.layout(0,0,100);Canvas canvas=new Canvas();atZero.render(canvas,0,0,false);
        eq(canvas.calls.get(3),call("fill",0.0f,2.0f,20.0f,10.0f,5.0f,-1356212614),"zero start is the original unstarted sentinel");eq(zero.clockReads,1,"zero sentinel does not read animation clock while rendering");
        Context clock=new Context();SettingControl timed=new BooleanSetting("timed",true).control(clock);timed.layout(0,0,100);clock.time=1100;canvas.calls.clear();timed.render(canvas,0,0,false);
        eq(canvas.calls.get(3),call("fill",10.0f,2.0f,20.0f,10.0f,5.0f,-1356212614),"exact duration boundary returns full factor");eq(clock.clockReads,2,"completed default animation only reads remaining time once");
        clock.times.addAll(List.of(1099L,1101L));canvas.calls.clear();timed.render(canvas,0,0,false);
        float overshoot=10.0f*(float)Math.pow(1.01f,2.0f);eq(canvas.calls.get(3),call("fill",overshoot,2.0f,20.0f,10.0f,5.0f,-1356212614),"separate guard/progress clock reads retain source boundary overshoot");eq(clock.clockReads,4,"active easing reads remaining time a second time");

        Canvas wrap=new Canvas();wrap.clipped=true;wrap.failWrap=true;fails(()->timed.tooltip(wrap,10,20,"text"),"wrap failure escapes");
        eq(wrap.calls,List.of(call("translate",0.0,0.0,100.0),call("save"),call("wrap",SettingControl.Font.TINY,"text",150.0)),"wrap failure leaves original depth/clip restoration unexecuted");
        Canvas flush=new Canvas();flush.clipped=true;flush.flush=true;flush.failFlush=true;fails(()->timed.tooltip(flush,10,20,"text"),"flush failure escapes");
        eq(flush.calls.get(flush.calls.size()-1),call("flush"),"flush failure stops before restore and reverse translation");check(flush.calls.stream().noneMatch(c->c.operation().equals("restore")),"failed tooltip has no invented finally cleanup");

        Context events=new Context();BooleanSetting parent=new BooleanSetting("parent",true),child=new BooleanSetting("child",true);parent.children(List.of(child));SettingControl.Tree tree=(SettingControl.Tree)parent.control(events);tree.expanded(true);tree.layout(0,0,200);
        parent.listen(value->{throw new IllegalStateException("parent listener");});int reads=events.clockReads;fails(()->tree.mouseDown(1,1,0),"header listener failure escapes");
        eq(parent.raw(),false,"header toggle publishes before listener failure");eq(parent.expanded(),true,"failed header setter prevents expansion assignment");eq(events.clockReads,reads+1,"failed header setter prevents arrow animation restart");
        child.listen(value->{child.hiddenWhen(()->true);throw new IllegalStateException("child listener");});float height=tree.contentHeight();fails(()->tree.mouseDown(5,18,0),"child listener failure escapes");
        eq(child.raw(),false,"child toggle retains publication");eq(events.sounds,0,"child failure precedes click sound");eq(tree.contentHeight(),height,"child failure precedes parent height recalculation");
        Canvas texture=new Canvas();texture.failTexture=true;fails(()->tree.render(texture,0,0,false),"arrow texture failure escapes");eq(texture.calls.get(texture.calls.size()-1).operation(),"texture","texture failure precedes matrix pop and child panel");check(texture.calls.stream().noneMatch(c->c.operation().equals("pop")||c.operation().equals("panel")),"tree rendering does not invent matrix cleanup after adapter failure");
    }
}
