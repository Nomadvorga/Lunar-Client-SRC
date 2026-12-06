package dev.lunarmodules.modules.inventorymod;

import java.util.*;

public final class SearchWidgetsTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){try{action.run();throw new AssertionError(message+": did not fail");}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    private static final class Draw implements InventorySearch.Canvas {
        final List<String> trace=new ArrayList<>();SearchContext context;String fail;Rect clip;Runnable afterFill;
        private void add(String event){trace.add(event);if(event.startsWith(Objects.toString(fail,"\u0000")))throw new IllegalStateException(event);if(event.startsWith("fill:")&&afterFill!=null){Runnable action=afterFill;afterFill=null;action.run();}}
        public void push(){add("matrixPush");}public void pop(){add("matrixPop");}public void scale(float x,float y){add("scale:"+x+","+y);}public void coordinateScale(double x,double y){}
        public void flush(){add("flush:"+context.depth());}
        public void clip(int x,int y,int width,int height,double scale){throw new AssertionError("widgets must use logical context clipping");}
        public void clipState(Rect value,double sx,double sy){clip=value;add("clip:"+value+":"+sx+","+sy+":"+context.depth());}
        public void fill(int x,int y,int width,int height,int color){add("fill:"+x+","+y+","+width+","+height+","+color);}
        public void panelMask(int x,int y,int width,int height,boolean first,boolean second,double scale){throw new AssertionError("axis scales required");}
        public void panelMask(int x,int y,int width,int height,boolean first,boolean second,double sx,double sy){add("mask:"+x+","+y+","+width+","+height+","+first+","+second+":"+sx+","+sy);}
        public void resetPanelMask(){add("maskReset");}public int textWidth(String text){add("measure:"+text);return text.length()*7;}
        public void text(String text,int x,int y,boolean shadow,float scale){add("text:"+text+":"+x+","+y+","+shadow+","+scale);}
        public void glyphs(String text,int x,int y,boolean shadow){add("glyphs:"+text+":"+x+","+y+","+shadow);}public float fontHeight(){return 9F;}
    }
    private static SearchContext context(Draw draw){SearchContext c=new SearchContext(()->0);draw.context=c;c.start("widgets",new Object(),10,20,true,draw,new SearchRuntime(30,200,200,200,200,1,new SearchRuntime.Input(){},null,c.events));return c;}
    public static void main(String[] args){variableField();panels();clipping();failureOrder();cullingAndThemes();check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/inventory-mod"),"module cwd");System.out.println("SearchWidgetsTest: "+checks+" checks PASS; variable text/panels, live themes, culling and logical stack flush/clip order; recording primitives only");}
    private static void variableField(){
        Draw draw=new Draw();SearchContext c=context(draw);c.coordinateScale(1.25,2.5,1);c.replaceClip(0,0,200,200);Rect parent=c.state().clip;draw.trace.clear();
        var state=c.textState("textinput","widgets","field");state.selected=true;state.text="abcdef";state.scroll=2;state.cursor=3;state.selection=5;c.tooltips.lines(List.of("pending"));
        String text=new SearchWidgets(c,draw,InventorySearch.Theme.LIGHT).textField("field",10,20,60,15,"Search",true,null);
        eq(text,"abcdef","returns raw field text");eq(state.width,60,"variable width published");eq(state.height,15,"variable height published");
        check(draw.trace.contains("glyphs:c\u00a79de\u00a7rf:7,14,true")&&draw.trace.contains("scale:1.5,1.5"),"height/10 double then float scale precedes truncated native glyph coordinates");
        check(draw.trace.contains("fill:42,20,-21,15,-865704193"),"selection keeps reversed signed width");
        check(draw.trace.contains("fill:20,20,1,15,-3750202"),"cursor truncates 10+7*1.5 toward zero");
        eq(draw.trace.stream().filter(x->x.equals("maskReset")).count(),2L,"surround adds outer panel before inset");
        check(draw.trace.contains("mask:6,16,68,23,true,false:1.25,2.5"),"surround panel expands twice and keeps independent logical scales");
        int flush=draw.trace.indexOf("flush:1"),clip=draw.trace.indexOf("clip:Rect[left=10, top=20, right=70, bottom=35]:1.25,2.5:2");check(flush>=0&&clip>flush,"pending panels flush before copied child state and clip");
        int restore=draw.trace.indexOf("clip:"+parent+":1.25,2.5:1"),caret=draw.trace.indexOf("fill:20,20,1,15,-3750202");check(restore>=0&&caret>restore,"caret drawn after parent clip restored");
        eq(draw.trace.stream().filter("matrixPush"::equals).count(),1L,"only native text painter pushes a native matrix");eq(draw.trace.stream().filter("matrixPop"::equals).count(),1L,"native text painter balances its matrix");check(draw.trace.stream().noneMatch(x->x.startsWith("text:")),"field uses local text helper rather than a convenience text operation");eq(c.depth(),1,"child field state popped");eq(draw.clip,parent,"parent clip restored");check(!c.tooltips.pending(),"hover clears pending tooltip after painting");c.endInput();
    }
    private static void panels(){
        Draw draw=new Draw();SearchContext c=context(draw);SearchWidgets widgets=new SearchWidgets(c,draw,InventorySearch.Theme.BLUE);c.state().drawText=false;widgets.panel(1,2,3,4,false);eq(draw.trace,List.of(),"disabled panels emit no primitives");
        var state=c.textState("textinput","widgets","hidden");state.selected=true;state.text="x";state.cursor=state.selection=1;state.clearSelectionNextFrame=true;
        widgets.textField("hidden",10,20,40,20,"",false,null);check(!state.selected&&!state.clearSelectionNextFrame,"disabled field still finalizes deferred focus");eq(draw.trace,List.of(),"disabled field has no paint or logical stack effects");
        c.state().drawText=true;widgets.panel(1,2,-5,3,false);eq(draw.trace,List.of(),"width below -4 is rejected before mask construction");c.endInput();
    }
    private static void clipping(){
        Draw draw=new Draw();SearchContext c=context(draw);c.replaceClip(0,0,5,5);c.pushState();c.coordinateScale(2,3,1);c.intersectClip(20,30,2,3);eq(c.state().clip,new Rect(-5000,-5000,0,0),"disjoint intersection retains source sentinel");
        draw.trace.clear();c.popState();eq(draw.trace,List.of("flush:2","flush:1","clip:null:1.0,1.0:1","clip:Rect[left=0, top=0, right=5, bottom=5]:1.0,1.0:1"),"pop flushes before removal, clip helper flushes again and removes installed clip before restoring parent");c.endInput();
    }
    private static void failureOrder(){
        Draw draw=new Draw();SearchContext c=context(draw);c.replaceClip(0,0,100,100);draw.fail="flush:";fails(IllegalStateException.class,c::pushState,"flush failure blocks state copy");eq(c.depth(),1,"push failed before mutation");
        draw.fail=null;c.pushState();draw.fail="flush:";fails(IllegalStateException.class,c::popState,"flush failure blocks pop");eq(c.depth(),2,"pop failed before mutation");
        draw.fail="clip:";fails(IllegalStateException.class,c::popState,"clip failure follows pop");eq(c.depth(),1,"parent state already published before failed clip");
        draw.fail="glyphs:";var field=c.textState("textinput","widgets","field");field.selected=true;field.text="x";field.cursor=field.selection=1;field.clearSelectionNextFrame=true;c.tooltips.lines(List.of("pending"));
        fails(IllegalStateException.class,()->new SearchWidgets(c,draw,InventorySearch.Theme.LIGHT).textField("field",1,2,30,17,"",false,null),"text painter failure escapes without cleanup");eq(c.depth(),2,"failed field retains child context");check(field.selected&&field.clearSelectionNextFrame,"failed painter does not finish focus clear");check(c.tooltips.pending(),"paint failure precedes hover tooltip clearing");check(c.screen()!=null,"failed field preserves frame identity");
    }
    private static void cullingAndThemes(){
        Draw draw=new Draw();SearchContext c=context(draw);SearchWidgets widgets=new SearchWidgets(c,InventorySearch.Theme.LIGHT);c.replaceClip(0,0,5,5);draw.trace.clear();widgets.panel(30,40,8,9,false);
        eq(draw.trace.stream().filter(value->value.startsWith("fill:")).count(),0L,"fully clipped panel still mutates/resets masks but never submits fill primitives");eq(draw.trace.stream().filter(value->value.startsWith("mask:")).count(),2L,"culling happens inside each fill, after mask construction");check(draw.trace.contains("maskReset"),"successful clipped panel resets mask");
        c.state().cull=false;draw.trace.clear();widgets.panel(30,40,8,9,false);eq(draw.trace.stream().filter(value->value.startsWith("fill:")).count(),6L,"disabled cull permits all panel quads");
        c.state().cull=true;draw.trace.clear();widgets.panel(4,4,8,9,false);check(draw.trace.contains("fill:4,4,8,9,-3750202"),"partially clipped body retains original untrimmed geometry");check(draw.trace.stream().noneMatch(value->value.startsWith("fill:12,")||value.startsWith("fill:3,13,")),"right and bottom borders independently culled");
        c.state().clip=null;c.theme(InventorySearch.Theme.BLUE);draw.trace.clear();widgets.panel(10,20,8,9,false);check(draw.trace.contains("fill:10,20,8,9,"+InventorySearch.Theme.BLUE.main),"persistent helper resolves current owner theme");
        c.theme(InventorySearch.Theme.LIGHT);draw.trace.clear();draw.afterFill=()->c.theme(InventorySearch.Theme.DARK);widgets.panel(10,20,8,9,false);check(draw.trace.contains("fill:10,20,8,9,"+InventorySearch.Theme.DARK.main),"theme changes during first native fill affect later source theme reads");c.end();
    }
}
