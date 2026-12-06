package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.util.*;
import java.util.function.Supplier;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** Inventory counter and the original 500/100 ms scheduling policy. */
public final class Resources {
    public static final String ID="HYPIXEL_BEDWARS_RESOURCE_COUNTER_CHILD";
    private static final String[] ITEMS={"iron_ingot","gold_ingot","diamond","emerald"},NAMES={"Iron","Gold","Diamonds","Emeralds"};
    public static final class Settings extends Options {public boolean showTitle=true,useResourceIcons,showResourcesInEnderchest,showIron=true,showGold=true,showDiamonds=true,showEmeralds=true;}
    public record Stack(String item,int size){}
    public record Inventory(boolean playerPresent,List<Stack> main,boolean containerScreen,String containerTitle,List<Stack> slots){}
    public interface Scheduler {void schedule(Runnable task,long milliseconds);}
    public final Settings options=new Settings();
    public final Position position=new Position(-115,0,Anchor.TOP_RIGHT);
    public final int[] inventory=new int[4],enderChest=new int[4];
    public boolean active;
    private final HypixelBedwars parent;
    Resources(HypixelBedwars parent){this.parent=parent;}
    public void start(Scheduler scheduler,Supplier<Inventory> snapshot){Objects.requireNonNull(scheduler);Objects.requireNonNull(snapshot);Runnable task=new Runnable(){public void run(){scan(snapshot);scheduler.schedule(this,500);}};scheduler.schedule(task,0);}
    public void screen(boolean closing,Scheduler scheduler,Supplier<Inventory> snapshot){if(closing)scan(snapshot);else scheduler.schedule(()->scan(snapshot),100);}
    private void scan(Supplier<Inventory> snapshot){if(active){Arrays.fill(inventory,0);try{scanAfterReset(snapshot.get());}catch(Exception ignored){/* Original intentionally retains partial counts. */}}}
    public void scan(Inventory input){scan(()->input);}
    private void scanAfterReset(Inventory input){if(input.playerPresent){count(input.main,inventory);if(input.containerScreen&&input.containerTitle!=null&&(input.containerTitle.equals("Ender Chest")||input.containerTitle.equals("container.enderchest"))){Arrays.fill(enderChest,0);count(input.slots,enderChest);for(int i=0;i<4;i++)enderChest[i]=Math.max(0,enderChest[i]-inventory[i]);}}}
    private void count(List<Stack> items,int[] counts){for(Stack item:items)if(item!=null)for(int i=0;i<4;i++)if(ITEMS[i].equals(item.item)){counts[i]+=item.size;break;}}
    public void location(HypixelBedwars.Location location){if(parent.hypixel){HypixelBedwars.Location l=location==null?parent.location:location;active=parent.bedwars&&l!=null&&l.map()!=null;if(!active)Arrays.fill(enderChest,0);}}
    public List<Line> lines(boolean preview){List<Line> out=new ArrayList<>();int pad=alignment(options,position)==Align.LEFT?4:0;if(options.showTitle)out.add(new Line(0,text("\u00a7lResources","titleColor",options.titleColor,options)));boolean[] show={options.showIron,options.showGold,options.showDiamonds,options.showEmeralds};int[] sample={37,12,4,0},chest={32,1,0,4};for(int i=0;i<4;i++)if(show[i]){List<Part> parts=new ArrayList<>();if(options.useResourceIcons){parts.add(item(ITEMS[i]));parts.add(gap(4));}else parts.add(text(NAMES[i]+": ","textColor",options.textColor,options));parts.add(text(""+(preview?sample[i]:inventory[i]),"numberColor",options.numberColor,options));if(options.showResourcesInEnderchest){parts.add(text(" + ","dividerColor",options.dividerColor,options));parts.add(text(""+(preview?chest[i]:enderChest[i]),"numberColor",options.numberColor,options));}out.add(new Line(pad,parts));}return out;}
    public HudPlacement render(Canvas c,int width,int height,boolean preview,boolean dispatcherGate){if(!parent.gate(options.enabled,dispatcherGate))return null;if(!(preview?parent.bedwars:active)){position.size(0,0);return null;}if(!options.showTitle&&!options.showIron&&!options.showGold&&!options.showDiamonds&&!options.showEmeralds)return null;return composite(c,options,position,lines(preview),width,height);}
}
