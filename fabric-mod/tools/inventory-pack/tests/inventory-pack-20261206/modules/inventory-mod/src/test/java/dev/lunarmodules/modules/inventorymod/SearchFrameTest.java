package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.function.Consumer;

/** Synthetic native primitives only; no client classes, profiles or worlds. */
public final class SearchFrameTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String message){try{action.run();throw new AssertionError(message);}catch(IllegalStateException expected){checks++;}}
    static class Draw extends InventoryModTest.Draw {
        String fail;
        void mark(String value){commands.add(value);if(fail!=null&&value.startsWith(fail))throw new IllegalStateException(value);}
        @Override public void flush(){mark("flush");}
        @Override public void push(){mark("push");depth++;}
        @Override public void pop(){mark("pop");depth--;}
        @Override public void scale3(float x,float y,float z){mark("scale3:"+x+","+y+","+z);}
        @Override public void matrixTranslate(float x,float y){mark("xy:"+x+","+y);}
        @Override public void matrixScale(float x,float y){mark("scale:"+x+","+y);}
        @Override public void translateZ(float z){mark("z:"+z);}
        @Override public void depthBarrier(){mark("barrier");}
        @Override public void tooltip(List<?> lines,int x,int y){mark("tooltip:"+lines+":"+x+","+y);}
        @Override public void deferredTooltipLines(List<?> lines,int x,int y){mark("deferLines:"+lines+":"+x+","+y);}
        @Override public void deferredTooltipItem(Object item,int x,int y){mark("deferItem:"+item+":"+x+","+y);}
        @Override public void renderDeferred(int x,int y){mark("deferred:"+x+","+y);}
        @Override public void item(SearchDrag.Stack stack,int x,int y){mark("item:"+x+","+y+":"+stack.count());}
        @Override public void legacyItemLighting(){mark("lighting");}
        @Override public void icon(String resource,int x,int y,int w,int h,int color){mark("icon:"+resource+":"+x+","+y+","+w+","+h+","+color);}
    }
    static class Input implements SearchRuntime.Input {
        final List<String> trace;boolean left,right,shift;long time;Object screen;
        Input(List<String> trace){this.trace=trace;}
        public boolean mouseButtonDown(int button){trace.add("mouse:"+button);return button==0?left:right;}
        public boolean shiftDown(){trace.add("shift");return shift;}
        public long systemTime(){trace.add("time");return time;}
        public Object currentScreen(){trace.add("current");return screen;}
    }
    static class Components implements SearchRuntime.Components {
        List<?> lines=List.of("line");final List<String> trace;String fail;
        Components(List<String> trace){this.trace=trace;}
        public List<?> tooltip(Object item){trace.add("resolve:"+item);if("resolve".equals(fail))throw new IllegalStateException();return lines;}
        public String legacy(Object component){trace.add("legacy:"+component);return component.toString();}
        public float width(Object component){trace.add("width:"+component);if("width".equals(fail))throw new IllegalStateException();return component.toString().length()*6.25F;}
        public SearchEvents.TooltipPart tooltipPart(Object component){trace.add("part:"+component);return new SearchEvents.TextPart(){public Object component(){return component;}public float width(){return Components.this.width(component);}};}
    }
    static SearchRuntime runtime(int version,Input input,Components components,SearchEvents events){return new SearchRuntime(version,100,60,100.5,60.5,2,input,components,events);}
    public static void main(String[] args){lifecycle();matrices();tooltips();failures();events();cache();System.out.println("SearchFrameTest: "+checks+" checks PASS; owned thirteen-helper, tooltip and failure traces");}
    private static void lifecycle(){
        eq(SearchContext.helperOrder().stream().map(Enum::name).toList(),List.of("CACHE","CLIP","TOOLTIPS","TEXT","FILLS","FIELDS","ITEMS","SLOTS","PANELS","BUTTONS","MOUSE","KEYS","DEPTH"),"source helper order");
        SearchContext c=new SearchContext(()->0);Draw draw=new Draw();Input input=new Input(draw.commands);Components components=new Components(draw.commands);
        List<SearchContext.FrameHelper> identities=new ArrayList<>(c.helpers());
        eq(identities.stream().map(SearchContext.FrameHelper::sourceClass).toList(),List.of("C_03882","C_03889","C_03884","C_03886","C_03887","C_03890","C_03885","C_03888","C_03880","C_03881","C_03875","C_03874","C_03873"),"thirteen owned instances constructed in source order");
        check(identities.stream().allMatch(helper->helper.owner()==c),"all helpers retain actual owner identity");
        Object screen=new Object();c.start("frame",screen,90,50,true,draw,runtime(6,input,components,c.events));c.coordinateScale(2,3,1);
        c.addDepth(Rect.sized(0,0,10,10),70);eq(c.depthAt(Rect.sized(1,1,1,1)),70F,"frame depth stored");
        fails(()->c.start("nested",new Object(),0,0,true,draw,runtime(6,input,components,c.events)),"double start guard");eq(c.screen(),screen,"double start leaves original identity");
        c.tooltips.lines(List.of("abc","d"));c.drag.releasePending(true);input.left=true;c.end();
        check(draw.commands.indexOf("tooltip:[abc, d]:137,50")<0,"placement does not bypass screen clamping");
        int tooltip=-1,mouse=draw.commands.indexOf("mouse:0");for(int i=0;i<draw.commands.size();i++)if(draw.commands.get(i).startsWith("tooltip:"))tooltip=i;
        check(tooltip>=0&&tooltip<mouse,"tooltip precedes drag physical observation");eq(draw.commands.get(mouse-1),"flush","frame fill helper precedes drag end");
        check(!draw.commands.contains("mouse:1"),"left physical observation short circuits right");check(c.drag.releasePending(),"physical pressed retains marker independent of captured press");check(c.screen()==null&&c.key()==null&&c.depth()==0,"final identities clear after all ends");
        c.start("next",new Object(),0,0,true,draw,runtime(6,input,components,c.events));eq(c.depthAt(Rect.sized(1,1,1,1)),0F,"last start helper resets depth");input.left=false;c.end();check(!c.drag.releasePending(),"later physical release clears marker");
        eq(c.helpers(),identities,"same thirteen helper objects survive frames");
        fails(c::end,"end guard");
    }
    private static void matrices(){
        SearchContext c=new SearchContext(()->0);Draw draw=new Draw();Input input=new Input(draw.commands);Components components=new Components(draw.commands);
        c.start("matrices",new Object(),0,0,true,draw,runtime(6,input,components,c.events));c.coordinateScale(2,3,4);draw.commands.clear();
        c.translate(16777217.0,-Double.MAX_VALUE);c.scale(Float.NaN,-0.0F);
        eq(draw.commands,List.of("flush","xy:1.6777216E7,-Infinity","flush","scale:NaN,-0.0"),"flush precedes raw native matrices and double translation narrows before invocation");
        eq(c.state().scaleX,2.0,"native scale leaves logical x unchanged");eq(c.state().scaleY,3.0,"native scale leaves logical y unchanged");eq(c.depth(),1,"raw transforms do not push logical states");
        draw.commands.clear();draw.fail="flush";fails(()->c.translate(1,2),"fill-flush failure blocks raw translation");eq(draw.commands,List.of("flush"),"failed flush invokes no matrix operation");draw.fail=null;c.end();
    }
    private static void tooltips(){
        SearchContext c=new SearchContext(()->0);Draw draw=new Draw();Input input=new Input(draw.commands);Components parts=new Components(draw.commands);
        c.start("tips",new Object(),99,59,true,draw,runtime(5,input,parts,c.events));c.tooltips.item("item");parts.lines=List.of("\u00a7a  ");c.end();check(draw.commands.stream().noneMatch(value->value.startsWith("tooltip")),"blank formatted singleton suppressed");
        draw.commands.clear();c.events.on(SearchEvents.Tooltip.class,event->{draw.commands.add("event");event.parts(List.of(new SearchEvents.TooltipPart(){public float width(){return 900;}},new SearchEvents.TextPart(){public float width(){return 5;}public Object component(){return "changed";}}));});
        c.start("tips",new Object(),99,59,true,draw,runtime(5,input,parts,c.events));parts.lines=List.of("old");c.tooltips.item("item");c.end();
        check(draw.commands.contains("tooltip:[changed]:31,59"),"modified event filters nontext parts and measures filtered components");check(draw.commands.indexOf("part:old")<draw.commands.indexOf("event"),"native conversion before actual listener");
        draw.commands.clear();c.start("tips",new Object(),-100,-100,true,draw,runtime(5,input,parts,c.events));c.tooltips.lines(List.of());c.end();check(draw.commands.contains("tooltip:[]:-9,15"),"explicit empty list draws and clamps");check(!draw.commands.contains("event"),"explicit components bypass item tooltip event");
        draw.commands.clear();c.start("tips",new Object(),3,7,true,draw,runtime(30,input,parts,c.events));c.coordinateScale(2,3,4);c.tooltips.item("future");c.end();
        eq(draw.commands,List.of("push","scale3:0.5,0.33333334,0.25","deferItem:future:6,21","deferred:6,21","pop","flush"),"modern deferred calls no legacy measurement/event/fill preflush");
    }
    private static void failures(){
        for(String stage:List.of("resolve","width","tooltip:","deferred:","flush")){
            SearchContext c=new SearchContext(()->0);Draw draw=new Draw();Input input=new Input(draw.commands);Components components=new Components(draw.commands);int version=stage.equals("deferred:")?30:5;
            c.start("failure",new Object(),1,2,true,draw,runtime(version,input,components,c.events));c.tooltips.item("item");c.drag.releasePending(true);
            if(stage.equals("resolve")||stage.equals("width"))components.fail=stage;else draw.fail=stage;
            fails(c::end,"end failure escapes: "+stage);check(c.screen()!=null&&c.key().equals("failure")&&c.depth()==1,"failed end retains frame: "+stage);
            check(c.drag.releasePending(),"earlier failure skips drag end: "+stage);check(!draw.commands.contains("mouse:0"),"earlier failure skips physical observations: "+stage);
            eq(c.tooltips.pending(),stage.equals("resolve")||stage.equals("deferred:"),"pending publication boundary: "+stage);
            if(stage.equals("tooltip:")||stage.equals("deferred:"))eq(draw.depth,1,"draw failure retains native push");
        }
    }
    private static void events(){
        SearchEvents bus=new SearchEvents();List<String> trace=new ArrayList<>();
        eq(bus.post(String.class,()->{throw new AssertionError("unused factory");}),null,"no listeners skips construction");
        Consumer<String> later=value->trace.add("later");Consumer<String> first=value->{trace.add("first");bus.on(String.class,later);};
        bus.on(String.class,value->trace.add("last"),0);bus.on(String.class,first,200);bus.post(String.class,()->"event");eq(trace,List.of("first","last","later"),"queued new listener sees current event after snapshot");
        trace.clear();bus.off(String.class,first);bus.post(String.class,()->"again");eq(trace,List.of("later","last"),"deferred registration committed with descending priorities");
        bus.on(Integer.class,value->{throw new IllegalStateException("listener");});eq(bus.post(Integer.class,()->5),5,"normal listener failure does not replace event");eq(bus.drainFailures().size(),1,"listener error retained without external logging");
        SearchEvents nested=new SearchEvents();List<String> operations=new ArrayList<>();
        Consumer<Integer> late=value->{operations.add("pending:"+value);nested.on(Integer.class,next->operations.add("tooLate:"+next));};
        nested.on(String.class,value->{nested.on(Integer.class,late);eq(nested.post(Integer.class,()->7),null,"pending-only event remains local to m_25163, post returns original null");});
        nested.post(String.class,()->"outer");eq(operations,List.of("pending:7"),"late additions skip the current delivery after current-size index assignment");
        operations.clear();nested.post(Integer.class,()->8);eq(operations,List.of("pending:8","tooLate:8","tooLate:8"),"skipped addition is committed and next pending registration delivered");
        SearchEvents errors=new SearchEvents(false);errors.on(String.class,value->{throw new AbstractMethodError("snapshot");});eq(errors.post(String.class,()->"x"),"x","snapshot catches Throwable independently of pending-error policy");eq(errors.drainFailures().size(),1,"snapshot linkage failure recorded");
    }
    private static void cache(){
        SearchCache cache=new SearchCache();cache.start();cache.begin(null,0,0,1,1);cache.finish(null);check(!cache.supported()&&cache.nesting()==0,"original unsupported cache gate prevents mutations and null equals");
        SearchCache.Surface surface=new SearchCache.Surface("id",10,20);surface.dirty=false;int[] reads={0};surface.position(1,2,10,20,()->{reads[0]++;return 0;});eq(reads[0],1,"equal surface samples scale once");check(!surface.dirty,"unchanged surface stays clean");
        surface.position(2,3,30,20,()->{reads[0]++;return 2;});eq(reads[0],2,"size difference skips condition scale read");check(surface.dirty&&surface.width==30&&surface.x()==2,"surface mutation order");
        SearchCache.Surface kept=cache.use("context","kept",10,10),removed=cache.use("context","removed",20,20);cache.start();eq(cache.use("context","kept",99,99),kept,"existing metadata retains surface identity/dimensions");cache.end("context");eq(cache.get("context","removed"),null,"end evicts unused metadata");eq(cache.get("context","kept"),kept,"used metadata survives end");
        cache.use("context","context",1,1);cache.remove("context","kept");eq(cache.get("context","kept"),kept,"id removal quirk leaves requested surface");eq(cache.get("context","context"),null,"id removal quirk removes context-named map key");cache.remove("context");eq(cache.get("context","kept"),null,"context removal deletes all entries");
    }
}
