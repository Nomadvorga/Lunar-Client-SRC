package dev.lunarmodules.modules.inventorymod;

import java.util.*;

public final class SearchDragTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> type,Runnable work,String message){try{work.run();throw new AssertionError(message+": did not fail");}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    static class Stack implements SearchDrag.Stack {
        int count,max=64;String item="a";Object tag;
        Stack(int count){this.count=count;}
        public boolean empty(){return count==0;}public int count(){return count;}public void count(int value){count=value;}public int maxCount(){return max;}
        public Stack copy(){Stack value=new Stack(count);value.max=max;value.item=item;value.tag=tag;return value;}
        public boolean itemEqual(SearchDrag.Stack other){return item.equals(((Stack)other).item);}public Object tag(){return tag;}
    }
    static class Slot implements SearchDrag.Slot {
        final int number,index;Stack stack;int limit=64;final List<String> reads=new ArrayList<>();
        Slot(int number,int index,int count){this.number=number;this.index=index;stack=new Stack(count);}
        public Stack stack(){return stack;}public SearchDrag.Inventory inventory(){return ()->limit;}
        public int number(){reads.add("number");return number;}public int index(){reads.add("index");return index;}
        public int hashCode(){return number;}
    }
    record Click(int slot,int button,SearchDrag.Click type){}
    static class Screen implements SearchDrag.Screen {
        Stack cursor=new Stack(11);final List<Click> clicks=new ArrayList<>();int failAt;
        public Stack cursor(){return cursor;}
        public void clickSlot(int slot,int button,SearchDrag.Click type){clicks.add(new Click(slot,button,type));if(clicks.size()==failAt)throw new IllegalStateException("native click");}
    }
    public static void main(String[] args){acceptance();redistribution();release();context();
        check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/inventory-mod"),"module cwd");
        System.out.println("SearchDragTest: "+checks+" checks");
    }
    private static void acceptance(){
        SearchDrag drag=new SearchDrag();Stack cursor=new Stack(11);Slot slot=new Slot(1,9,54);
        check(drag.accepts(null,null,false),"null slot accepts null cursor");check(drag.accepts(new Slot(2,10,0),null,false),"empty slot accepts null cursor");
        check(!drag.accepts(slot,cursor,false),"occupied capacity includes full cursor count");check(drag.accepts(slot,cursor,true),"ignore flag omits cursor count");
        slot.stack.count=53;check(drag.accepts(slot,cursor,false),"inclusive cursor max boundary");slot.stack.max=1;check(drag.accepts(slot,cursor,false),"capacity uses cursor maximum");
        slot.stack.item="other";check(!drag.accepts(slot,cursor,true),"item equality first");slot.stack.item="a";
        check(drag.tagsEqual(null,null),"both null tags stacks");check(!drag.tagsEqual(null,cursor),"one null stack");
        cursor.tag="x";check(!drag.tagsEqual(slot.stack,cursor),"null/non-null tags mismatch");slot.stack.tag=new String("x");check(drag.tagsEqual(slot.stack,cursor),"tag value equality");
        slot.stack.tag="y";check(!drag.accepts(slot,cursor,true),"different tags reject");cursor.tag=null;check(!drag.tagsEqual(slot.stack,cursor),"non-null/null tags mismatch");
        slot.stack.tag=null;slot.stack.count=Integer.MAX_VALUE;cursor.count=1;check(drag.accepts(slot,cursor,false),"int addition retains overflow");
        SearchDrag.Stack failing=new Stack(1){public Object tag(){throw new IllegalStateException("tag");}};
        check(!drag.tagsEqual(null,failing),"null stack guard skips tag reads");fails(IllegalStateException.class,()->drag.tagsEqual(failing,cursor),"tag failure propagates");
        List<String> reads=new ArrayList<>();Stack first=new Stack(1){public Object tag(){reads.add("first");return "x";}},second=new Stack(1){public Object tag(){reads.add("second");return "x";}};
        check(drag.tagsEqual(first,second),"live tag observations compare equal");eq(reads,List.of("first","first","first","second"),"tag predicates retain repeated getter/short-circuit order");
    }
    private static void redistribution(){
        SearchDrag drag=new SearchDrag();Screen screen=new Screen();Slot a=new Slot(1,101,0),b=new Slot(2,102,0);List<String> observations=new ArrayList<>();
        drag.hover(a,new Object(),()->{throw new AssertionError();},()->{throw new AssertionError();});check(!drag.dragging(),"non-container ignores hover");
        drag.hover(a,screen,()->{observations.add("primary");return true;},()->{throw new AssertionError("primary short circuit");});
        check(drag.dragging(),"first hover begins drag");eq(drag.remaining(),-1,"single-slot has no remainder preview");
        drag.hover(b,screen,()->{throw new AssertionError("already dragging");},()->false);eq(observations,List.of("primary"),"buttons sampled only at drag start");
        eq(drag.remaining(),1,"float floor across two slots");eq(drag.preview(a,a.stack,screen).stack().count(),5,"even split preview");eq(a.stack.count,0,"preview leaves slot unchanged");eq(screen.cursor.count,11,"preview leaves cursor unchanged");
        a.limit=3;drag.recompute(screen);eq(drag.remaining(),3,"inventory limit clamps each subtraction");var preview=drag.preview(a,a.stack,screen);eq(preview.stack().count(),3,"preview inventory cap");eq(preview.countLabel(),"\u00a7e3","yellow cap label");
        a.stack.count=63;check(drag.preview(a,a.stack,screen).stack()==a.stack,"incompatible selected slot returns original stack");check(!drag.contains(a),"invalidated member removed");eq(drag.remaining(),-1,"one remaining slot hides remainder");
        SearchDrag right=new SearchDrag();right.hover(a=new Slot(3,103,0),screen,()->false,()->true);right.hover(b=new Slot(4,104,0),screen,()->false,()->false);eq(right.remaining(),9,"right drag assigns one per slot");eq(right.preview(b,b.stack,screen).stack().count(),1,"right drag preview");
        Stack raw=new Stack(7);right.distribute(2,raw,4);eq(raw.count,11,"unknown mode leaves count then adds existing");
        SearchDrag none=new SearchDrag();raw.count=7;none.distribute(0,raw,0);eq(raw.count,Integer.MAX_VALUE,"empty-set float division keeps floor bridge saturation");
        raw.count=-5;right.distribute(0,raw,0);eq(raw.count,-3,"floor before cast for negative synthetic count");
        raw.count=16777217;right.distribute(0,raw,0);eq(raw.count,8388608,"float widening loses low integer bit before division");
        check(SearchDrag.floor(Float.NaN)==0,"owned floor NaN compatibility");check(SearchDrag.floor(Float.NEGATIVE_INFINITY)==2147483648.0F,"owned floor negative infinity keeps int underflow; native extreme-input parity unverified");
        List<Float> operands=new ArrayList<>();SearchDrag nativeFloor=new SearchDrag(value->{operands.add(value);return 4.75F;});raw.count=7;nativeFloor.distribute(0,raw,3);eq(operands,List.of(Float.POSITIVE_INFINITY),"empty membership still calls actual floor boundary with float division result");eq(raw.count,7,"native float result casts before existing count addition");
        screen.cursor.max=3;b.limit=2;preview=right.preview(b,b.stack,screen);eq(preview.stack().count(),1,"right preview count precedes cap checks");
        SearchDrag capped=new SearchDrag();Slot c=new Slot(5,105,0),d=new Slot(6,106,0);c.limit=2;capped.hover(c,screen,()->true,()->false);capped.hover(d,screen,()->false,()->false);
        preview=capped.preview(c,c.stack,screen);eq(preview.stack().count(),2,"item cap then inventory cap");eq(preview.countLabel(),"\u00a7e2","later inventory cap overwrites item cap label");
        Screen tiny=new Screen();tiny.cursor.count=1;SearchDrag one=new SearchDrag();one.hover(c,tiny,()->true,()->false);one.hover(d,tiny,()->false,()->false);eq(one.slotCount(),1,"cursor count must be strictly greater than existing membership");
        SearchDrag broken=new SearchDrag();fails(IllegalStateException.class,()->broken.hover(c,tiny,()->{throw new IllegalStateException("button");},()->false),"button observation failure");check(broken.dragging()&&broken.slotCount()==0,"button failure follows drag flag and clear, before membership");
    }
    private static SearchDrag two(Screen screen,Slot a,Slot b,boolean right){SearchDrag drag=new SearchDrag();drag.hover(a,screen,()->!right,()->right);drag.hover(b,screen,()->false,()->false);return drag;}
    private static void release(){
        Screen screen=new Screen();Slot a=new Slot(1,101,0),b=new Slot(2,102,0);SearchDrag drag=two(screen,a,b,false);
        drag.end(screen,6,()->{throw new AssertionError("no release reads no pressed");});eq(screen.clicks.size(),0,"no release does nothing");check(drag.dragging(),"ongoing drag retained");
        drag.releasePending(true);drag.end(screen,6,()->false);eq(screen.clicks.get(0),new Click(-999,0,SearchDrag.Click.QUICK_CRAFT),"begin quick craft");eq(screen.clicks.get(3),new Click(-999,2,SearchDrag.Click.QUICK_CRAFT),"end quick craft");
        eq(new HashSet<>(screen.clicks.subList(1,3)),Set.of(new Click(101,1,SearchDrag.Click.QUICK_CRAFT),new Click(102,1,SearchDrag.Click.QUICK_CRAFT)),"modern slot indices");eq(a.reads,List.of("number","index"),"modern still observes number first");
        check(!drag.dragging()&&!drag.releasePending()&&drag.slotCount()==0,"successful release clears after final click");
        screen=new Screen();a=new Slot(3,103,0);b=new Slot(4,104,0);drag=two(screen,a,b,true);drag.releasePending(true);drag.end(screen,5,()->true);
        eq(screen.clicks.get(0).button(),4,"right craft mode shift");eq(screen.clicks.get(3).button(),6,"right craft end stage");eq(a.reads,List.of("number"),"legacy number only");check(drag.releasePending()&&!drag.dragging(),"pressed retains marker but clears drag");
        Screen retainedScreen=screen;drag.end(screen,5,()->false);eq(retainedScreen.clicks.size(),4,"retained marker does not recraft after clearing");check(!drag.releasePending(),"later unpressed clears marker");
        drag.hover(a,screen,()->false,()->false);drag.hover(b,screen,()->false,()->false);eq(drag.preview(a,a.stack,screen).stack().count(),1,"neither physical button preserves prior right-drag mode");
        Screen failedScreen=new Screen();SearchDrag failed=two(failedScreen,new Slot(5,105,0),new Slot(6,106,0),false);failed.releasePending(true);failedScreen.failAt=2;
        fails(IllegalStateException.class,()->failed.end(failedScreen,6,()->{throw new AssertionError("failure before pressed");}),"middle native click failure");check(failed.dragging()&&failed.releasePending()&&failed.slotCount()==2,"click failure retains pending drag/membership");
        Screen pressedFailure=new Screen();SearchDrag afterClicks=two(pressedFailure,new Slot(7,107,0),new Slot(8,108,0),false);afterClicks.releasePending(true);
        fails(IllegalArgumentException.class,()->afterClicks.end(pressedFailure,6,()->{throw new IllegalArgumentException();}),"pressed observation failure");eq(pressedFailure.clicks.size(),4,"all clicks precede pressed read");check(afterClicks.dragging()&&afterClicks.slotCount()==2&&afterClicks.releasePending(),"pressed failure retains state too");
    }
    private static void context(){
        SearchContext context=new SearchContext(()->0);Screen screen=new Screen();context.startInput("drag",screen,0,0,true);
        check(context.press("unused",0,0,0),"replacement captures press");check(context.release("drag",0,0,0),"captured release queues");check(context.source13752()&&context.drag.releasePending(),"context release marker is actual drag marker");
        context.drag.hover(new Slot(1,101,0),screen,()->true,()->false);context.drag.hover(new Slot(2,102,0),screen,()->true,()->false);context.endDrag(6,()->false);
        eq(screen.clicks.size(),4,"context finalizes local drag");check(!context.source13752(),"drag clears observed marker");check(context.screen()==screen,"helper end retains frame identities");context.endInput();
        context.startInput("drag",screen,0,0,true);check(!context.release("drag",0,0,0),"uncaptured release returns false");check(!context.source13752(),"uncaptured release does not set drag marker");context.endInput();
    }
}
