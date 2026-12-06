package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public final class SearchContextTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){try{action.run();throw new AssertionError(message+": did not fail");}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    private record Key(boolean sourceM01705,boolean firstNativePredicate,boolean secondNativePredicate) implements InventorySearch.KeyEvent{}
    public static void main(String[] args){
        states();queues();mouse();focusAndScroll();tooltips();failures();overlay();
        check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/inventory-mod"),"module cwd");
        System.out.println("SearchContextTest: "+checks+" checks PASS; keyed input/focus/scroll and failure ordering, no native editing");
    }
    private static void states(){
        SearchContext c=new SearchContext(()->0);Object screen=new Object();c.startInput("A",screen,0,0,false);
        eq(c.depth(),1,"one default context state");check(c.state().mouseEnabled&&c.state().drawText&&c.state().cull,"source state defaults");
        c.state().cull=false;c.state().source13687=true;c.state().clip=new Rect(1,2,3,4);c.coordinateScale(1.25,2.5,3.75);c.source13691("HeLLo");c.pushState();
        check(c.state().cull,"copy retains original f13694=f13687 quirk");eq(c.state().clip,new Rect(1,2,3,4),"clip copied");eq(c.state().source13691,"hello","locale-root context string");
        c.coordinateScale(2,3,4);eq(c.state().scaleX,2.5,"child logical scale x");eq(c.state().scaleY,7.5,"child logical scale y");eq(c.state().scaleZ,15.0,"child logical scale z");
        c.popState();check(!c.state().cull,"parent cull retained on pop");eq(c.state().scaleX,1.25,"parent double scale retained");
        fails(IllegalStateException.class,()->c.startInput("B",new Object(),0,0,false),"double start fails before replacing identity");check(c.screen()==screen,"double-start screen unchanged");eq(c.key(),"A","double-start context unchanged");
        c.endInput();check(c.screen()==null&&c.key()==null&&c.depth()==0,"end clears frame identities and stack");fails(IllegalStateException.class,c::endInput,"end without start fails");
        c.startInput("null-screen",null,0,0,false);eq(c.key(),"null-screen","null screen publishes other state");fails(IllegalStateException.class,c::endInput,"null screen retains original end sentinel failure");
        c.startInput("C",new Object(),0,0,false);c.popState();check(c.state()==null,"root state can be popped without invented guard");fails(NoSuchElementException.class,c::popState,"empty stack pop is native deque failure");c.endInput();
    }
    private static void queues(){
        SearchContext c=new SearchContext(()->0);var first=c.textState("textinput","A","first");var second=c.textState("textinput","A","second");first.selected=second.selected=true;
        var key=new Key(true,false,false);check(c.queueKey("A",key),"enqueue returns any selected state in supplied key");check(!c.queueKey("B",key),"unfocused context still queues but returns false");
        c.startInput("A",new Object(),0,0,true);eq(c.keys(),List.of(key),"ready keys route by context key");List<String> trace=new ArrayList<>();
        InventorySearch.NativeInput editor=new InventorySearch.NativeInput(){public void handleMousePressOnState(InventorySearch.TextState s,int b,int x,int y){}public void handleKeyEventOnState(InventorySearch.TextState s,InventorySearch.KeyEvent e){trace.add(s==first?"first":"second");s.text+="x";s.cursor=s.selection=s.text.length();}};
        c.prepareTextField("first",10,10,100,10,"",false,editor);c.prepareTextField("second",10,30,100,10,"",false,editor);
        eq(trace,List.of("first"),"first selected widget consumes full ready queue");eq(first.text,"x","first text native observation published");eq(second.text,"","later selected widget receives no consumed events");check(c.keys().isEmpty(),"present ready list cleared");
        c.endInput();c.startInput("B",new Object(),0,0,true);check(c.keys().isEmpty(),"unconsumed other-context ready data is discarded by next start swap");
        List<InventorySearch.KeyEvent> empty=c.keys();empty.add(key);check(c.keys().isEmpty(),"missing key returns fresh mutable lists, not inserted map entries");c.endInput();
        check(c.textState("a-b","K","c")==c.textState("a","K","b-c"),"source composite field key retains hyphen collisions");
        c.removeTextContext("A");check(!c.anySelected("A"),"remove text context drops all selected states");check(c.textState("textinput","A","first")!=first,"lookup after removal creates a fresh state");
    }
    private static void mouse(){
        SearchContext c=new SearchContext(()->0);check(!c.press("A",10,10,2),"button2 returns before inspecting previous regions");check(!c.press("A",10,10,0),"initial pre-start list empty");
        c.startInput("A",new Object(),0,0,false);c.click(10,20,30,40);c.endInput();
        fails(NullPointerException.class,()->c.press("A",10,20,0),"first frame replaces previous regions with absent map value, retaining source failure");
        c.startInput("A",new Object(),0,0,false);c.click(10,20,30,40);c.endInput();
        check(c.press("different key",40,60,0),"press ignores key and uses current helper's previous hit regions with inclusive edge");check(c.release("B",40,60,1),"release may use different button and routes to supplied key");check(c.source13752(),"captured release publishes item-helper f13752 marker");
        c.startInput("B",new Object(),40,60,false);c.state().mouseEnabled=false;eq(c.click(10,20,30,40),null,"disabled mouse does not consume queued click");
        c.state().mouseEnabled=true;c.state().clip=new Rect(0,0,39,60);eq(c.click(10,20,30,40),null,"clip excludes right-edge queued click");c.state().clip=null;
        eq(c.click(10,20,30,40),new InventorySearch.MousePress(40,60,1),"eligible widget consumes routed click once");eq(c.click(10,20,30,40),null,"second widget cannot consume same click");check(c.hover(40,60,0,0),"hover includes zero-size edges");c.endInput();
        SearchContext replacement=new SearchContext(()->0);replacement.startInput("X",new Object(),0,0,true);check(replacement.press("X",-999,-999,-1),"replacement context accepts negative button and outside press");check(replacement.release("X",0,0,-1),"source only rejects buttons greater than1");replacement.endInput();
    }
    private static void focusAndScroll(){
        AtomicLong time=new AtomicLong(1000);SearchContext c=new SearchContext(time::get);c.select("textinput","A","first");var state=c.textState("textinput","A","first");
        state.text="abcdef";state.scroll=2;state.cursor=3;state.selection=5;
        c.startInput("A",new Object(),12,12,true);var frame=c.prepareTextField("first",10,10,100,10,"Search",false,null);eq(frame.display(),"c\u00a79de\u00a7rf","selection display retains scroll and literal span");check(frame.bar(),"cursor before end requests vertical bar");
        c.tooltips.lines(List.of("pending"));c.finishTextField(frame,10,10,100,10,false);check(!c.tooltips.pending(),"hover clears pending tooltips after widget paint");c.endInput();
        check(!c.release("other",0,0,0),"uncaptured release returns false but publishes release flag");
        c.startInput("A",new Object(),0,0,true);check(state.clearSelectionNextFrame,"next start defers focus clear on every selected field in active context");
        frame=c.prepareTextField("first",10,10,100,10,"Search",false,null);check(state.selected,"focus remains selected through prepare/paint");c.finishTextField(frame,10,10,100,10,false);check(!state.selected&&!state.clearSelectionNextFrame,"focus cleared only at field finish");c.endInput();
        c.startInput("A",new Object(),0,0,true);c.press("A",12,12,0);c.release("A",12,12,0);c.endInput();
        state.selected=true;c.startInput("A",new Object(),0,0,true);List<String> trace=new ArrayList<>();
        InventorySearch.NativeInput editor=new InventorySearch.NativeInput(){public void handleMousePressOnState(InventorySearch.TextState s,int button,int x,int y){trace.add("mouse:"+x+","+y);check(s.clearSelectionNextFrame,"native mouse runs before pending focus flag reset");}public void handleKeyEventOnState(InventorySearch.TextState s,InventorySearch.KeyEvent e){trace.add("key:"+s.selected);}};
        frame=c.prepareTextField("first",10,10,100,10,"",false,editor);eq(trace,List.of("mouse:8,2"),"selected native click +6 offset");check(!state.clearSelectionNextFrame&&state.selected,"consumed click cancels deferred clear");c.endInput();
        c.queueKey("A",new Key(true,true,true));c.queueKey("A",new Key(true,false,false));c.startInput("A",new Object(),0,0,true);c.state().drawText=false;
        c.prepareTextField("first",10,10,100,10,"",false,editor);eq(trace,List.of("mouse:8,2","key:false","key:false"),"deselect predicate runs before native edit, remaining events still delivered even with drawing disabled");eq(c.lastKey(),1000L,"native key time published even while drawing disabled");c.endInput();
        state.text="";state.selected=false;eq(SearchContext.display("Search",state,true,false),"\u00a77Search","unfocused placeholder");
    }
    private static void failures(){
        AtomicLong time=new AtomicLong(1000);SearchContext c=new SearchContext(time::get);c.select("textinput","A","field");var state=c.textState("textinput","A","field");
        var event=new Key(true,true,true);c.queueKey("A",event);c.startInput("A",new Object(),0,0,true);
        InventorySearch.NativeInput editor=new InventorySearch.NativeInput(){public void handleMousePressOnState(InventorySearch.TextState s,int b,int x,int y){}public void handleKeyEventOnState(InventorySearch.TextState s,InventorySearch.KeyEvent e){s.text="mutated";throw new IllegalStateException("synthetic");}};
        fails(IllegalStateException.class,()->c.prepareTextField("field",1,2,100,10,"",false,editor),"native editor failure escapes");
        check(!state.selected,"deselection precedes native failure");eq(state.text,"mutated","native partial mutation retained");eq(c.keys(),List.of(event),"ready key list not cleared after failure");eq(c.lastKey(),0L,"timestamp after failing native call not published");eq(state.width,100,"field dimensions published before input failure");c.endInput();
        c.startInput("A",new Object(),0,0,true);state.selected=true;state.text="x";state.scroll=3;state.cursor=state.selection=3;state.clearSelectionNextFrame=true;
        fails(IndexOutOfBoundsException.class,()->c.prepareTextField("field",0,0,2,3,"",false,null),"invalid scroll retains source substring failure");check(state.selected&&state.clearSelectionNextFrame,"display failure precedes deferred focus clear");c.endInput();
    }
    private static void tooltips(){
        SearchContext c=new SearchContext(()->0);List<Object> lines=new ArrayList<>(List.of("line"));Object item=new Object();
        c.tooltips.item(item);check(c.tooltips.item()==item&&c.tooltips.lines()==null,"item tooltip retains identity");c.tooltips.lines(lines);check(c.tooltips.lines()==lines&&c.tooltips.item()==null,"lines replace item without copying");
        lines.add("later");eq(c.tooltips.lines().size(),2,"pending lines remain live");c.startInput("tooltips",new Object(),500,500,true);
        check(c.tooltips.lines()==lines,"input start does not clear pending tooltip");var field=c.prepareTextField("field",10,20,30,10,"",false,null);c.finishTextField(field,10,20,30,10,false);check(c.tooltips.lines()==lines,"outside field preserves tooltip");
        c.tooltips.item(item);c.tooltips.lines(null);check(!c.tooltips.pending(),"null lines also clear item");c.tooltips.lines(lines);c.tooltips.item(null);check(!c.tooltips.pending(),"null item also clears lines");
        c.tooltips.lines(lines);c.endInput();check(c.tooltips.lines()==lines,"input end is not tooltip render/clear");
        c.startInput("tooltips",new Object(),6,16,true);c.state().drawText=false;field=c.prepareTextField("field",10,20,30,10,"",false,null);c.finishTextField(field,10,20,30,10,false);check(!c.tooltips.pending(),"inclusive expanded field edge clears even with drawing disabled");c.endInput();
        c.tooltips.item(item);c.startInput("tooltips",new Object(),10,20,true);c.state().clip=new Rect(100,100,200,200);field=c.prepareTextField("field",10,20,30,10,"",false,null);c.finishTextField(field,10,20,30,10,false);check(c.tooltips.item()==item,"clip-rejected hover preserves pending item");c.endInput();
    }
    private static void overlay(){
        InventoryMod mod=new InventoryMod(6,()->1000,()->1000);mod.setEnabled(true);InventorySearch search=mod.search;search.setEnabled(true);search.scale.set(InventorySearch.Scale.LARGE);search.onC04420(true,true,false);
        search.context.tooltips.lines(List.of("pending"));var draw=new InventoryModTest.Draw();var layout=search.render(draw,null,800,600,2,"Search",327,573);eq(layout.x(),216,"scaled overlay logical x");eq(layout.y(),380,"scaled overlay logical y");check(!search.context.tooltips.pending(),"normal overlay passes scaled mouse observations into tooltip clearing");eq(draw.depth,0,"keyed overlay native frame balanced");eq(search.context.depth(),0,"keyed overlay context stack cleared");
        search.open();check(search.events.key(new Key(true,false,false)),"selected overlay queues native input");
        InventorySearch.NativeInput editor=new InventorySearch.NativeInput(){public void handleMousePressOnState(InventorySearch.TextState state,int b,int x,int y){}public void handleKeyEventOnState(InventorySearch.TextState state,InventorySearch.KeyEvent event){state.text="hidden";state.cursor=state.selection=6;search.context.state().drawText=false;}};
        draw=new InventoryModTest.Draw();layout=search.render(draw,editor,800,600,2,"Search");eq(layout.query(),"hidden","disabled field drawing still publishes edited query");check(draw.commands.stream().noneMatch(value->value.startsWith("text:")||value.startsWith("glyphs:")),"disabled drawing suppresses field primitives after native editing");
        search.context.removeTextContext("InvSearchOverlay");draw=new InventoryModTest.Draw();layout=search.render(draw,null,800,600,2,"Search");eq(layout.query(),"","overlay paints and publishes freshly keyed state after context removal");check(draw.commands.stream().anyMatch(value->value.startsWith("glyphs:\u00a77Search:")),"fresh context gets placeholder rather than stale detached field");
        search.context.select("textinput","InvSearchOverlay","InvSearchOverlay-search");search.events.key(new Key(true,false,false));var failedDraw=new InventoryModTest.Draw();
        InventorySearch.NativeInput fail=new InventorySearch.NativeInput(){public void handleMousePressOnState(InventorySearch.TextState state,int b,int x,int y){}public void handleKeyEventOnState(InventorySearch.TextState state,InventorySearch.KeyEvent event){throw new IllegalStateException("synthetic native editor");}};
        fails(IllegalStateException.class,()->search.render(failedDraw,fail,800,600,2,"Search"),"normal overlay exposes native editor failure");eq(search.context.depth(),2,"failed overlay retains original unpopped context stack");eq(failedDraw.depth,1,"failed overlay retains pushed native matrix");check(search.context.screen()==fail,"failed overlay does not invent end/identity cleanup");
    }
}
