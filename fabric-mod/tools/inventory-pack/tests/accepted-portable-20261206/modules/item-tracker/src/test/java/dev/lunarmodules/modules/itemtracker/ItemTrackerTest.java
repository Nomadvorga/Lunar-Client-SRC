package dev.lunarmodules.modules.itemtracker;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import static dev.lunarmodules.modules.itemtracker.ItemTracker.*;

public final class ItemTrackerTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(double expected,double actual,String message){check(Math.abs(expected-actual)<1e-6,message+": "+actual);}
    private static Stack stack(String name,int count){return new Stack(name,name,count);}
    private static Inventory inv(Stack... main){return new Inventory(Arrays.asList(main),List.of(),List.of());}
    private static Tick tick(Inventory inv){return new Tick(true,false,true,false,inv);}
    private static ItemTracker ready(){ItemTracker t=new ItemTracker();t.settings().enabled=true;for(int i=0;i<10;i++)t.tick(tick(inv()));return t;}
    private static void snapshot(ItemTracker t,Inventory inv){t.inventoryChanged();t.tick(tick(inv));}
    private record Draw(String text,float x,float y,int color,boolean shadow){}
    private static final class Canvas implements HudCanvas {
        final List<Draw> draws=new ArrayList<>();final List<float[]> pushes=new ArrayList<>();int depth;boolean fail;
        public float textWidth(String text){return text.length()*4.25f;}public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){pushes.add(new float[]{x,y,scale});depth++;}public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){throw new AssertionError("tracker has no background fill");}
        public void text(String text,float x,float y,int color,boolean shadow){if(fail)throw new IllegalStateException("font fixture failure");draws.add(new Draw(text,x,y,color,shadow));}
    }
    private static void defaultsCallbacksAndParser(){
        ItemTracker t=new ItemTracker();check(!t.settings().enabled&&!t.settings().textShadow&&!t.settings().skyblockOnly,"owner defaults");
        eq(5,t.settings().popupDurationSec(),"duration seconds default");check(t.durationTicks()==100&&t.cooldown()==10&&t.suppressed(),"immediate option callback and initial state");
        check(t.hud().anchor==Anchor.MIDDLE_LEFT&&t.hud().x==10&&t.hud().y==75,"constructor anchor offsets");
        t.settings().setPopupDurationSec(-1);eq(.1f,t.settings().popupDurationSec(),"duration min");check(t.durationTicks()==2,"minimum ticks");
        t.settings().setPopupDurationSec(99);check(t.durationTicks()==600,"duration max");
        t.settings().setPopupDurationSec(.125f);check(t.durationTicks()==3,"Math.round tick conversion");
        check(parseSlot("hotbar:9")==9&&parseSlot("inv:3:9")==36&&parseSlot("offhand")==37,"slot parser ordinary");
        check(parseSlot("boots")==38&&parseSlot("leggings")==39&&parseSlot("chestplate")==40&&parseSlot("helmet")==41,"armor ids");
        check(parseSlot("hotbar")==-1&&parseSlot("inv:1")==-1&&parseSlot("HOTBAR:1")==-1&&parseSlot("hotbar:-3")==-3,"literal parser quirks");
        try{parseSlot("inv:1:2:3");throw new AssertionError("invalid integer accepted");}catch(NumberFormatException expected){checks++;}
        t.settings().addIgnoreSlot("hotbar:1");check(t.ignored(1)&&t.dirty(),"selection callback publishes new members");
        t.settings().removeIgnoreSlot("hotbar:1");check(t.ignored(1)&&t.settings().ignoreSlots().isEmpty(),"remove callback observes old value");
        State state=t.save();t.load(state);check(!t.ignored(1),"reload clears stale ignored slots");check(t.cooldown()==20,"load invokes reset");
        t.settings().addBlacklist("air");State saved=t.save();ItemTracker copy=new ItemTracker();copy.load(saved);check(saved.equals(copy.save()),"typed settings transport round trip");
        t.resetSettings();check(!t.settings().enabled&&t.durationTicks()==100&&t.hud().anchor==Anchor.MIDDLE_LEFT,"reset defaults");
    }
    private static void differencesAndExpiry(){
        ItemTracker t=ready();snapshot(t,inv(stack("Stone",5)));check(t.deltas().isEmpty(),"first snapshot only establishes baseline");
        snapshot(t,inv(stack("STONE",8)));check(t.deltas().get("stone").equals(new Delta(3,100)),"root lowercase and count difference");
        check(t.displayNames().get("stone").equals("Stone"),"name cache keeps first display spelling");
        snapshot(t,inv(stack("Stone",5)));check(t.deltas().isEmpty(),"opposite delta cancels popup");
        snapshot(t,inv(stack("Stone",4)));check(t.deltas().get("stone").amount()==-1,"loss delta");
        t.tick(new Tick(false,false,true,false,null));check(t.deltas().get("stone").duration()==100,"no player pauses popup age");
        for(int i=0;i<99;i++)t.tick(tick(inv()));check(t.deltas().get("stone").duration()==1,"age before equality expiry");
        t.tick(tick(inv()));check(t.deltas().isEmpty(),"exact zero expiry");
        snapshot(t,inv(stack("Stone",6)));check(t.deltas().get("stone").amount()==2,"later baseline retained after expiry");
        t.reset();check(t.cooldown()==20&&!t.dirty()&&t.displayNames().isEmpty()&&t.deltas().isEmpty(),"lifecycle reset");
        ItemTracker ignored=ready();ignored.settings().addIgnoreSlot("hotbar:1");snapshot(ignored,inv(stack("apple",1),null));
        snapshot(ignored,inv(null,stack("apple",1)));check(ignored.deltas().isEmpty(),"same total across ignored slots suppresses changes");
        snapshot(ignored,inv(null,stack("apple",3)));check(ignored.deltas().get("apple").amount()==2,"real total change uses filtered count");
        Stack[] main=new Stack[36];main[35]=stack("iron",2);
        Inventory all=new Inventory(Arrays.asList(main),List.of(stack("iron",3)),List.of(stack("iron",5),stack("iron",7),stack("iron",11),stack("iron",13)));
        ItemTracker slots=ready();slots.settings().addIgnoreSlot("offhand");slots.settings().addIgnoreSlot("helmet");snapshot(slots,inv());snapshot(slots,all);
        check(slots.deltas().get("iron").amount()==25,"main then offhand then armor numbering, null slots still increment");
    }
    private static void eventsAndGates(){
        ItemTracker disabled=new ItemTracker();disabled.inventoryChanged();disabled.tick(tick(inv()));check(disabled.cooldown()==10&&!disabled.dirty(),"disabled events ignored");
        ItemTracker t=ready();snapshot(t,inv());t.inventoryChanged();
        t.tick(new Tick(true,true,true,false,inv(stack("gold",2))));check(t.dirty()&&t.deltas().isEmpty(),"screen defers dirty snapshot");
        t.tick(tick(inv(stack("gold",2))));check(!t.dirty()&&t.deltas().get("gold").amount()==2,"dirty flag consumed without screen");
        t.tick(tick(inv(stack("gold",8))));check(t.deltas().get("gold").amount()==2,"no dirty event means no scan");
        t.settings().skyblockOnly=true;t.tick(new Tick(true,false,false,false,inv()));check(t.suppressed()&&t.deltas().isEmpty(),"skyblock gate clears popups");
        t.inventoryChanged();t.tick(new Tick(true,false,false,true,inv(stack("gold",5))));check(!t.suppressed()&&t.deltas().get("gold").amount()==3,"hidden option bypasses gate and retains prior snapshot");
        t.settings().addBlacklist("gold");check(t.dirty()&&t.deltas().isEmpty(),"blacklist element callback invalidates snapshots");
        t.tick(tick(inv(stack("gold",99))));check(t.deltas().isEmpty(),"callback forces new baseline");
        ItemTracker missing=ready();missing.inventoryChanged();try{missing.tick(new Tick(true,false,true,false,null));throw new AssertionError("missing inventory accepted");}catch(NullPointerException expected){checks++;}
    }
    private static void traversalAndNameCache(){
        InventorySnapshot map=new InventorySnapshot();map.add("Aa",1,2);map.add("BB",2,3);
        check(map.keys().equals(List.of("BB","Aa")),"equal String hash collision visits descending buckets");
        check(new InventorySnapshot(map).keys().equals(List.of("Aa","BB")),"putAll copy reinserts in source traversal order");
        map.remove("Aa");check(map.keys().equals(List.of("BB"))&&map.total("BB")==3,"shift deletion retains colliding key");
        for(int i=0;i<80;i++)map.add("name"+i,i,i);check(map.keys().size()==81,"growth through multiple load thresholds");
        for(int i=0;i<80;i++)map.remove("name"+i);check(map.keys().equals(List.of("BB")),"shrink and deletion wrap");
        ItemTracker ordered=ready();snapshot(ordered,inv());snapshot(ordered,inv(stack("an",1),stack("c0",1)));
        check(new ArrayList<>(ordered.deltas().keySet()).equals(List.of("an","c0")),"new-name popup order follows copied collision table traversal");
        ordered=ready();snapshot(ordered,inv(stack("an",1),stack("c0",1)));snapshot(ordered,inv(stack("c0",2)));
        check(new ArrayList<>(ordered.deltas().keySet()).equals(List.of("c0","an")),"existing-name popup order follows old table before remaining additions");
        ItemTracker t=ready();List<Stack> list=new ArrayList<>();for(int i=0;i<44;i++)list.add(stack("item "+i,1));snapshot(t,new Inventory(list,List.of(),List.of()));
        check(t.displayNames().size()==42&&!t.displayNames().containsKey("item 0")&&!t.displayNames().containsKey("item 1"),"42-entry FIFO eviction");
        list.set(0,null);list.set(1,null);snapshot(t,new Inventory(list,List.of(),List.of()));Canvas c=new Canvas();t.paint(c,0,0,false);
        check(c.draws.stream().anyMatch(d->d.text().contains("Item 0")),"evicted display name uses source capitalization fallback");
        check(capitalize("the end of stone",3).equals("The End of Stone"),"word threshold capitalization");
    }
    private static void renderGeometryAndFormatting(){
        Locale old=Locale.getDefault();try{Locale.setDefault(Locale.US);
            check(formatCount(999).equals("999")&&formatCount(-1234).equals("1.23K")&&formatCount(1_250_000).equals("1.25M"),"count formatting branches");
            check(formatCount(Integer.MIN_VALUE).equals("-2147483648"),"Math.abs overflow retained");
            ItemTracker t=ready();snapshot(t,inv());Stack[] many=new Stack[9];for(int i=0;i<many.length;i++)many[i]=stack("name"+i,i+1);snapshot(t,inv(many));
            Canvas c=new Canvas();t.hud().anchor=Anchor.BOTTOM_RIGHT;t.settings().textShadow=true;
            t.paint(c,1.25f,2.75f,false);check(c.draws.size()==6,"six-row source limit");
            for(int i=0;i<6;i++){eq(1.25,c.draws.get(i).x(),"absolute draw x");eq(2.75-10*i,c.draws.get(i).y(),"bottom anchor upward rows");check(c.draws.get(i).shadow(),"shadow callback");}
            c=new Canvas();t.hud().anchor=Anchor.MIDDLE_LEFT;t.hud().scale=1.5f;HudPlacement p=t.render(c,800,600,false);
            eq(10/1.5f+2,p.x(),"shared signed offset placement");check(c.pushes.size()==1&&c.depth==0,"scale-only dispatch balanced");
            eq(0,c.pushes.get(0)[0],"no origin translation");eq(1.5,c.pushes.get(0)[2],"effective scale");
            c=new Canvas();t.render(c,800,600,true);check(c.draws.size()==2&&c.draws.get(0).text().equals("§7[§a+§7]§a 1 §fCobblestone"),"preview strings");
            eq(10,c.draws.get(1).y()-c.draws.get(0).y(),"preview row spacing");
            c=new Canvas();c.fail=true;try{t.render(c,800,600,true);throw new AssertionError("font failure swallowed");}catch(IllegalStateException expected){check(c.depth==0,"font failure restores matrix");}
            try{t.render(null,800,600,true);throw new AssertionError("missing font accepted");}catch(NullPointerException expected){checks++;}
        }finally{Locale.setDefault(old);}
    }
    public static void main(String[] args){defaultsCallbacksAndParser();differencesAndExpiry();eventsAndGates();traversalAndNameCache();renderGeometryAndFormatting();System.out.println("ItemTrackerTest PASS checks="+checks);}
}
