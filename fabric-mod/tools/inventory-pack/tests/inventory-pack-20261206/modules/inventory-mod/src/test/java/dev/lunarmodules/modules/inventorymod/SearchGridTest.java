package dev.lunarmodules.modules.inventorymod;

import java.util.*;

public final class SearchGridTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Runnable action,String message){try{action.run();throw new AssertionError(message);}catch(IllegalStateException expected){checks++;}}
    static class Stack implements SearchItemFeatures.Data {
        int count,max=64,damage,maxDamage=100;boolean damaged;String name="Item",kind="kind";Object tag;List<String> tooltip=List.of("lore");List<SearchItemFeatures.Component> lore=List.of();Map<String,String> custom=new HashMap<>();
        Stack(int count){this.count=count;}
        public boolean empty(){return count<=0;}public int count(){return count;}public void count(int value){count=value;}public int maxCount(){return max;}
        public Stack copy(){Stack copy=new Stack(count);copy.max=max;copy.name=name;copy.kind=kind;copy.tag=tag;copy.damage=damage;copy.maxDamage=maxDamage;copy.damaged=damaged;copy.lore=lore;copy.custom=custom;return copy;}
        public boolean itemEqual(SearchDrag.Stack other){return kind.equals(((Stack)other).kind);}public Object tag(){return tag;}
        public String displayName(){return name;}public List<String> tooltip(){return tooltip;}public boolean damaged(){return damaged;}public int damage(){return damage;}public int maxDamage(){return maxDamage;}
        public List<SearchItemFeatures.Component> loreComponents(){return lore;}public SearchItemFeatures.CustomData customData(){return custom==null?null:key->custom.get(key);}
    }
    static class Slot implements SearchDrag.Slot {
        final int number,index;Stack stack;int limit=64;final List<String> trace;
        Slot(int number,int index,int count,List<String> trace){this.number=number;this.index=index;stack=new Stack(count);this.trace=trace;}
        public Stack stack(){return stack;}public SearchDrag.Inventory inventory(){return ()->limit;}
        public int number(){trace.add("number:"+number);return number;}public int index(){trace.add("index:"+index);return index;}
    }
    static class Screen implements SearchDrag.Screen {
        Stack cursor=new Stack(0);List<Slot> slots=new ArrayList<>();final List<String> trace;int lower=27;String fail;boolean failSlots;
        Screen(List<String> trace){this.trace=trace;}
        public Stack cursor(){trace.add("cursor");return cursor;}
        public void clickSlot(int slot,int button,SearchDrag.Click type){String value="click:"+slot+","+button+","+type;trace.add(value);if(fail!=null&&value.contains(fail))throw new IllegalStateException(value);}
        public int lowerChestSize(){trace.add("lower");return lower;}public List<Slot> inventorySlots(){trace.add("slots");if(failSlots)throw new IllegalStateException("slots");return slots;}public boolean playerInventory(){trace.add("player");return true;}public void hoveredSlot(SearchDrag.Slot slot){trace.add("hover:"+((Slot)slot).number);}
    }
    static class Draw extends SearchFrameTest.Draw {
        @Override public void panelMaskFlags(boolean first,boolean second){mark("maskFlags:"+first+","+second);}
        @Override public float fontHeight(){return 9F;}
        @Override public void glyphs(String text,int x,int y,boolean shadow){mark("glyphs:"+text+":"+x+","+y+","+shadow);}
    }
    static final class Fixture {
        final SearchContext c=new SearchContext(()->1000);final Draw draw=new Draw();final Screen screen=new Screen(draw.commands);final SearchFrameTest.Input input=new SearchFrameTest.Input(draw.commands);
        final SearchFrameTest.Components components=new SearchFrameTest.Components(draw.commands);final SearchItemFeatures features=new SearchItemFeatures(()->0);final InventoryMod mod=new InventoryMod(6,()->0,()->0);final int version;
        Fixture(int version){this.version=version;input.screen=screen;}
        void start(int x,int y){c.start("grid",screen,x,y,true,draw,new SearchRuntime(version,800,600,800,600,2,input,components,c.events));}
        SearchGrid grid(){return new SearchGrid(c,InventorySearch.Theme.LIGHT,mod,new InventoryMod.ColorContext(800,600,()->0),features);}
        SearchItems items(){return new SearchItems(c,features);}
        Slot add(int number,int index,int count){Slot slot=new Slot(number,index,count,draw.commands);screen.slots.add(slot);return slot;}
        void queue(int x,int y,int button){start(x,y);c.press("grid",x,y,button);c.release("grid",x,y,button);c.end();draw.commands.clear();}
    }
    public static void main(String[] args){items();cursor();itemGrid();slotGrid();previewReentry();persistentGrid();clicks();buttons();features();observationFailures();System.out.println("SearchGridTest: "+checks+" checks PASS; local item/grid/cursor/button paths");}
    private static void items(){
        Fixture f=new Fixture(26);f.start(21,21);Stack item=new Stack(3);item.name="\u00a7aEmerald";item.damaged=true;item.damage=25;
        f.c.state().source13691="zzz";f.c.events.on(SearchEvents.Count.class,event->{f.draw.commands.add("countListener");event.text("many");});
        f.c.events.on(SearchEvents.Durability.class,event->{f.draw.commands.add("damageListener");event.value(-0.5);});
        eq(f.items().item(item,20,20,true,false),-1,"item without queued click");
        check(f.c.tooltips.item()==item,"hover publishes original stack identity");check(f.draw.commands.contains("glyphs:\u00a7fmany:13,29,true"),"count event changes text and width");
        check(f.draw.commands.contains("fill:20,20,16,16,-1728053248"),"search mismatch overlays item");check(f.draw.commands.contains("fill:22,33,-6,1,-65536"),"negative durability width retained; hue lower clamped");
        check(f.draw.commands.indexOf("countListener")<f.draw.commands.indexOf("damageListener"),"count event precedes health event");eq(f.c.depthAt(Rect.sized(20,20,16,16)),70F,"item advances shared depth by70");
        check(SearchItems.matches(item,"emer",false),"casefold/format strip name");check(!SearchItems.matches(item,"EMER",true),"query is caller-lowercased, not normalized again");
        f.c.tooltips.clear();f.c.end();
        Fixture bad=new Fixture(6);bad.start(0,0);bad.draw.fail="item:";fails(()->bad.items().item(new Stack(1),10,10,false,false),"native item error");
        check(bad.draw.commands.contains("z:-100.0")&&!bad.draw.commands.contains("z:100.0")&&!bad.draw.commands.contains("barrier"),"item failure retains source translated state without cleanup");eq(bad.c.depthAt(Rect.sized(10,10,16,16)),0F,"failed item does not advance depth");
        Fixture old=new Fixture(5);old.start(0,0);old.items().item(new Stack(1),10,10,false,false);check(old.draw.commands.contains("lighting")&&old.draw.commands.contains("z:35.0")&&old.draw.commands.contains("z:-35.0"),"legacy lighting/Z path");old.c.end();
        Fixture disabled=new Fixture(6);disabled.start(0,0);disabled.c.state().drawText=false;disabled.items().item(new Stack(1),0,0,false,false);check(disabled.c.tooltips.pending(),"disabled drawing still publishes tooltip");check(disabled.draw.commands.stream().noneMatch(value->value.startsWith("item:")),"disabled draw gate");disabled.c.tooltips.clear();disabled.c.end();
    }
    private static void cursor(){
        Fixture f=new Fixture(6);Slot a=f.add(0,100,0),b=f.add(1,101,0);f.screen.cursor.count=2;f.start(30,40);f.c.drag.hover(a,f.screen,()->true,()->false);f.c.drag.hover(b,f.screen,()->true,()->false);eq(f.c.drag.remaining(),0,"distributed all cursor units");
        f.draw.commands.clear();f.items().cursor();check(f.draw.commands.contains("item:22,32:1"),"zero remainder paints a one-count copy");check(f.draw.commands.contains("glyphs:\u00a7e0:33,41,true"),"yellow zero overlay uses cursor coordinates");
        eq(f.screen.cursor.count,2,"cursor preview does not mutate native original");eq(f.c.depth(),1,"cursor logical state popped");check(!f.c.tooltips.pending(),"cursor suppresses own tooltip");check(f.c.theme()==InventorySearch.Theme.LIGHT,"cursor count drawing leaves owner theme intact");f.c.end();
        Fixture bad=new Fixture(6);bad.screen.cursor.count=1;bad.start(10,20);bad.draw.fail="item:";fails(()->bad.items().cursor(),"cursor failure");eq(bad.c.depth(),2,"cursor failure keeps disabled child state");check(!bad.c.state().mouseEnabled&&!bad.c.state().source13687,"cursor flags mutate before painter");
    }
    private static void itemGrid(){
        Fixture f=new Fixture(5);f.start(700,500);List<Stack> items=new ArrayList<>();for(int i=0;i<10;i++)items.add(new Stack(1));f.grid().items("Title",10,20,items,false);
        check(f.draw.commands.contains("fill:10,20,164,32,-3750202"),"grid height preserves integer 18*n/9+2 plus10");
        int first=-1,lastPanel=-1,count=0;for(int i=0;i<f.draw.commands.size();i++){String value=f.draw.commands.get(i);if(value.startsWith("item:")){if(first<0)first=i;count++;}if(value.startsWith("fill:"))lastPanel=i;}
        eq(count,10,"all items drawn");check(lastPanel<first,"item grid completes all slot backgrounds before first item");check(f.draw.commands.contains("item:12,50:1"),"partial second row position");
        check(f.draw.commands.contains("maskFlags:false,true"),"first pass mask flags");f.c.end();
    }
    private static void slotGrid(){
        Fixture f=new Fixture(6);Slot slot=f.add(7,107,1);f.queue(3,3,1);f.start(3,3);f.grid().slots(null,0,0,f.screen.slots,true,true);
        check(f.draw.commands.contains("click:27,1,PICKUP"),"modern player slots use list index plus lower chest size");
        check(f.draw.commands.indexOf("number:7")<f.draw.commands.indexOf("lower"),"number read retained before remapping");check(f.draw.commands.contains("hover:7"),"hovered slot published");f.c.end();
        Fixture lock=new Fixture(6);Slot locked=lock.add(8,108,1);lock.mod.setEnabled(true);lock.mod.locking.setLocked(999,true);lock.features.protectionEnabled=true;locked.stack.custom.put("uuid","abc");lock.features.protectedItems.add("abc");lock.start(700,500);lock.grid().slots(null,0,0,lock.screen.slots,true,true);
        check(lock.draw.commands.stream().anyMatch(value->value.startsWith("icon:"+SearchGrid.LOCK+":12,2,6,6,")),"logical offhand lock icon offset");check(lock.draw.commands.stream().anyMatch(value->value.startsWith("icon:"+SearchGrid.PROTECT+":2,2,6,6,")),"protected item overlay reads owned profile set");lock.c.end();
        Fixture drag=new Fixture(6);Slot a=drag.add(1,11,0),b=drag.add(2,12,0);drag.screen.cursor.count=8;drag.c.drag.hover(a,drag.screen,()->true,()->false);drag.c.drag.hover(b,drag.screen,()->true,()->false);a.limit=2;drag.start(700,500);drag.grid().slots(null,30,40,drag.screen.slots,true,false);
        check(drag.draw.commands.contains("glyphs:\u00a7e2:41,49,true"),"preview label uses grid origin rather than slot origin");drag.c.end();
    }
    private static void clicks(){
        Fixture f=new Fixture(6);Slot a=f.add(9,109,1),b=f.add(10,110,2);f.screen.cursor.count=1;f.input.time=1000;SearchRuntime runtime=new SearchRuntime(6,800,600,800,600,1,f.input,f.components,f.c.events);
        f.c.drag.click(a,0,0,true,f.screen.slots,f.screen,runtime);f.draw.commands.clear();f.input.time=1249;f.c.drag.click(a,1,0,true,f.screen.slots,f.screen,runtime);check(f.draw.commands.contains("click:27,1,PICKUP_ALL"),"same-identity 249ms double click");check(f.draw.commands.indexOf("time")<f.draw.commands.indexOf("shift"),"time predicate before double-click shift");
        f.input.time=2000;f.c.drag.click(a,0,0,true,f.screen.slots,f.screen,runtime);f.input.time=2250;f.draw.commands.clear();f.c.drag.click(a,0,0,true,f.screen.slots,f.screen,runtime);check(f.draw.commands.contains("click:27,0,PICKUP")&&!f.draw.commands.contains("click:27,0,PICKUP_ALL"),"250ms excludes double click");
        f.input.time=2200;f.input.shift=true;f.draw.commands.clear();f.c.drag.click(a,1,0,true,f.screen.slots,f.screen,runtime);check(f.draw.commands.contains("click:27,1,QUICK_MOVE")&&f.draw.commands.contains("click:28,1,QUICK_MOVE"),"backward clock shift double-click scans matching grid in row order");
        f.input.shift=false;f.input.time=4000;f.screen.fail="PICKUP";fails(()->f.c.drag.click(b,0,1,false,f.screen.slots,f.screen,runtime),"click failure");
        f.screen.fail=null;f.input.time=100;f.draw.commands.clear();f.c.drag.click(b,0,1,false,f.screen.slots,f.screen,runtime);check(f.draw.commands.contains("click:10,0,PICKUP_ALL"),"failed ordinary click published remembered slot/stack but retained previous timestamp");
    }
    private static void persistentGrid(){
        Fixture f=new Fixture(5);SearchGrid grid=f.grid();SearchWidgets persistent=new SearchWidgets(f.c,f.draw,InventorySearch.Theme.LIGHT);Slot slot=f.add(3,13,2);f.start(700,500);grid.items("First",0,0,List.of(slot.stack),false);f.c.end();
        Draw second=new Draw();SearchFrameTest.Input input=new SearchFrameTest.Input(second.commands);SearchFrameTest.Components components=new SearchFrameTest.Components(second.commands);input.screen=f.screen;f.draw.commands.clear();
        f.c.start("second",f.screen,700,500,true,second,new SearchRuntime(5,800,600,800,600,2,input,components,f.c.events));
        f.c.theme(InventorySearch.Theme.BLUE);grid.items("Second",0,0,List.of(slot.stack),true);grid.slots(null,20,20,f.screen.slots,false,false);persistent.line(40,40,8);f.c.end();
        eq(f.draw.commands,List.of(),"persistent helpers never paint into prior frame canvas, including compatibility constructor");check(second.commands.contains("glyphs:\u00a78Second:2,2,false"),"title helper resolves current owner canvas");check(second.commands.contains("item:22,22:2"),"slot/item helpers share current frame canvas");check(second.commands.contains("fill:20,20,164,4,"+InventorySearch.Theme.BLUE.main),"item count glyphs do not reset the live owner theme before the later slot panel");
    }
    private static void previewReentry(){
        Fixture f=new Fixture(6);Slot a=f.add(1,11,0),b=f.add(2,12,0);f.screen.cursor.count=8;f.c.drag.hover(a,f.screen,()->true,()->false);f.c.drag.hover(b,f.screen,()->true,()->false);f.start(700,500);
        f.screen.cursor=new Stack(8){boolean reentered;@Override public boolean empty(){if(!reentered){reentered=true;f.c.drag.releasePending(true);f.c.drag.end(f.screen,6,()->false);f.c.drag.hover(a,f.screen,()->true,()->false);}return super.empty();}};
        f.draw.commands.clear();f.grid().slots(null,0,0,f.screen.slots,true,false);
        eq(f.c.drag.slotCount(),1,"native cursor observation reenters to a single retained slot");check(f.draw.commands.stream().noneMatch(value->value.startsWith("item:")),"source size==1 return aborts grid before painting current item");check(!f.draw.commands.contains("slots")&&!f.draw.commands.contains("current"),"aborted grid skips icon/current-screen observations and later slots");f.c.end();
    }
    private static void buttons(){
        Fixture f=new Fixture(5);f.start(10,10);f.input.left=true;SearchWidgets widgets=new SearchWidgets(f.c,f.draw,InventorySearch.Theme.LIGHT);widgets.button("abc",10,10,31,11);
        check(f.draw.commands.contains("glyphs:abc:14,9,false"),"center button preserves float and pre-scale integer arithmetic: "+f.draw.commands);check(f.draw.commands.contains("fill:10,10,31,11,-7697782"),"pressed inset background");
        f.draw.commands.clear();f.c.state().drawText=false;widgets.button(null,10,10,10,10);check(f.draw.commands.contains("mouse:0"),"disabled drawing still observes physical input");check(f.draw.commands.stream().noneMatch(value->value.startsWith("fill")),"disabled button retains input and suppresses paint");f.c.end();
    }
    private static void features(){
        long[] clock={0};SearchItemFeatures features=new SearchItemFeatures(()->clock[0]);Stack item=new Stack(1);item.lore=List.of(new SearchItemFeatures.Component("LEGENDARY",0xFFAA00,true,List.of()));eq(features.rarityColor(item),0x66FFAA00,"rarity color/float alpha");
        item.lore=List.of();eq(features.rarityColor(item),0x66FFAA00,"one-second access cache retains mutable item result");clock[0]=999_999_999;features.rarityColor(item);clock[0]=1_999_999_999;eq(features.rarityColor(item),-1,"expire after access uses inclusive one second");
        eq(SearchItemFeatures.petRarity("{\"tier\":\"VERY SPECIAL\"}"),SearchItemFeatures.Rarity.VERY_SPECIAL,"rarity enum order");eq(SearchItemFeatures.petRarity("{tier:'LEGENDARY'}"),SearchItemFeatures.Rarity.LEGENDARY,"owned lenient JSON reader");eq(SearchItemFeatures.petRarity("{\"tier\":null}"),SearchItemFeatures.Rarity.NONE,"null tier guarded");
        item.custom.clear();item.lore=List.of(new SearchItemFeatures.Component("",0xFFAA00,true,List.of(new SearchItemFeatures.Component("LEGENDARY",null,null,List.of()))));eq(features.rarity(item),SearchItemFeatures.Rarity.NONE,"default matcher does not inherit parent style");
        item.lore=List.of(new SearchItemFeatures.Component("LEGENDARY LEGENDARY",0xFFAA00,true,List.of()));eq(features.rarity(item),SearchItemFeatures.Rarity.NONE,"single pattern requires exactly one successful regex occurrence");
        item.lore=List.of(new SearchItemFeatures.Component("",null,null,List.of(new SearchItemFeatures.Component("LEGENDARY",0xFFAA00,true,List.of()))));eq(features.rarity(item),SearchItemFeatures.Rarity.LEGENDARY,"matcher traverses actual styled children");
        item.count=0;item.custom.put("uuid","protected");features.protectedItems.add("protected");check(!features.protectedItem(item)&&!features.protectedItem(null),"UUID lookup short circuits null/empty stacks");
    }
    private static void observationFailures(){
        Fixture f=new Fixture(6);Slot slot=f.add(7,107,1);f.queue(3,3,0);f.start(3,3);f.features.iconsVisible=false;f.screen.failSlots=true;SearchGrid grid=f.grid();fails(()->grid.slots(null,0,0,f.screen.slots,true,false),"logical-slot observation fails even with icons disabled");check(f.draw.commands.contains("current")&&f.draw.commands.contains("slots"),"logical slot is observed before icon visibility predicate");check(!f.draw.commands.contains("hover:7")&&f.draw.commands.stream().noneMatch(value->value.startsWith("click:")),"observation failure precedes hovered slot publication and native click");check(f.c.tooltips.item()==slot.stack,"earlier item tooltip publication remains after logical-slot failure");f.screen.failSlots=false;f.draw.commands.clear();grid.slots(null,0,0,f.screen.slots,true,false);check(f.draw.commands.contains("hover:7")&&f.draw.commands.stream().noneMatch(value->value.startsWith("click:")),"item helper already consumed the queued click before failing later observation");f.c.tooltips.clear();f.c.end();
        Fixture cursor=new Fixture(6);cursor.screen.cursor.count=1;cursor.start(10,20);cursor.draw.commands.clear();cursor.draw.fail="flush";fails(()->cursor.items().cursor(),"cursor push flush failure");eq(cursor.draw.commands,List.of("cursor","flush"),"native cursor is read before flush/copy of logical state");eq(cursor.c.depth(),1,"failed cursor push leaves root stack intact");check(cursor.c.state().mouseEnabled&&cursor.c.state().source13687,"cursor flags follow successful push only");cursor.draw.fail=null;cursor.c.end();
    }
}
