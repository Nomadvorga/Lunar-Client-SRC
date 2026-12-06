package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.util.*;
import java.util.regex.*;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** Upgrade cost tables, ordered purchases/trap queue, and global priority-one chat listener. */
public final class Upgrades {
    public static final String ID="HYPIXEL_BEDWARS_UPGRADE_DISPLAY_CHILD";
    private static final List<String> ROMAN=List.of("I","II","III","IV","V","VI","VII","VIII","IX","X"),FORGE=List.of("Iron","Golden","Emerald","Molten");
    private static final Pattern UPGRADE=Pattern.compile("\\w{1,16} (?:purchased|unlocked) (?<name>[\\w\\s]+?)(?: (?<level>[IVXLCDM]+))?"),BUY_TRAP=Pattern.compile("^\\w{1,16} (?:purchased|unlocked) ([a-zA-Z0-9-]+(?: [a-zA-Z0-9-]+)*) (?:Trap|trap)$"),REMOVE_TRAP=Pattern.compile("^Removed ([a-zA-Z0-9-]+(?: [a-zA-Z0-9-]+)*) (?:Trap|trap) from the queue!$"),TRIGGER=Pattern.compile("([a-zA-Z0-9-]+(?: [a-zA-Z0-9-]+)*)\\s+(?:Trap|trap) (?:was set off!|set off by .+)$"),ELIMINATED=Pattern.compile("TEAM ELIMINATED > (Red|Blue|Green|Yellow|Aqua|White|Pink|Gray) Team has been eliminated!");
    public enum Mode { SOLO,DOUBLES,OTHER }
    public record Upgrade(String name,String effect,int[] costsSoloDoubles,int[] costsTeams){public int tiers(){return costsSoloDoubles.length;}@Override public boolean equals(Object o){return o instanceof Upgrade u&&name.equals(u.name);}@Override public int hashCode(){return Objects.hash(name);}}
    public static final class Settings extends Options {public boolean hideWhenNoUpgrades=true,displayUpgradeCost=true,showUpgrades=true,showTraps=true,effectNames,romanNumerals;public int upgradesTitleColor=-171,upgradeTextColor=-1,trapsTitleColor=-171,trapsTextColor=-1,upgradeCostColor=-12211035,maxUpgradeCostColor=-13447886;}
    public final Settings options=new Settings();
    public final Position position=new Position(0,0,Anchor.TOP_LEFT);
    public final Set<String> excludedItems=new HashSet<>();
    public final List<String> traps=new ArrayList<>();
    public final Map<String,Upgrade> definitions=new HashMap<>();
    public final Map<Upgrade,Integer> purchased=new LinkedHashMap<>();
    /** Original constructor populates this unused preview map in HashMap iteration order. */
    public final Map<Upgrade,Integer> preview=new LinkedHashMap<>();
    public Mode mode=Mode.SOLO;
    public String server;
    private final HypixelBedwars parent;
    Upgrades(HypixelBedwars parent){this.parent=parent;define("Sharpened Swords","sharpness",new int[]{4},new int[]{8});define("Reinforced Armor","protection",new int[]{2,4,8,16},new int[]{5,10,20,30});define("Maniac Miner","haste",new int[]{2,4},new int[]{4,6});define("Forge","resources",new int[]{2,4,6,8},new int[]{4,8,12,16});define("Heal Pool","regeneration",new int[]{1},new int[]{3});define("Cushioned Boots","featherFalling",new int[]{1,2},new int[]{2,4});define("DeadShot","damage",new int[]{3,5,7,10},new int[]{3,5,7,10});definitions.values().stream().limit(3).forEach(u->preview.put(u,1));}
    private void define(String name,String effect,int[] small,int[] teams){definitions.put(name,new Upgrade(name,effect,small,teams));}
    public void clear(){traps.clear();purchased.clear();}
    public String save(){return Json.write(Map.of("excludedItems",new ArrayList<>(excludedItems)));}
    public void load(String text){Map<String,Object>o=Json.object(Json.parse(text));if(o.containsKey("excludedItems"))for(Object v:Json.array(o.get("excludedItems"))){String name=Json.string(v);if(definitions.containsKey(name))excludedItems.add(name);}}
    public void reset(){excludedItems.clear();}
    public void displayed(String upgrade,boolean show){if(show)excludedItems.remove(upgrade);else excludedItems.add(upgrade);}
    public void tick(){if(parent.inGame()){HypixelBedwars.Location l=parent.location;if(l!=null){if(!Objects.equals(server,l.server())){server=l.server();clear();}if(l.mode()!=null){String m=l.mode().toLowerCase(Locale.ROOT);if(m.contains("_eight_one"))mode=Mode.SOLO;else if(m.contains("_eight_two"))mode=Mode.DOUBLES;else if(m.contains("_four_three")||m.contains("_four_four")||m.contains("_two_four"))mode=Mode.OTHER;}}}}
    public void purchase(String name,String roman){Upgrade u=definitions.get(name);if(u==null){parent.services.failure("Invalid bedwars upgrade "+name,null);return;}int tier;if(roman!=null&&!roman.isEmpty()){int i=ROMAN.indexOf(roman);Integer value=i<0?null:i+1;tier=value;}else tier=purchased.getOrDefault(u,0)+1;purchased.put(u,tier);}
    /** This listener is global, gated by inGame and cancellation rather than the child option. */
    public void chat(String message,boolean cancelled,String ownDisplayName,long now){if(cancelled||!parent.inGame())return;if(mode==Mode.SOLO&&message.equals("You have been eliminated!"))clear();else if(message.trim().equals("- Max Team Upgrades")){for(Upgrade u:definitions.values())if(!u.name.equals("DeadShot"))purchased.put(u,u.tiers());}else{Matcher m=BUY_TRAP.matcher(message);if(m.matches())traps.add(m.group(1));else{m=UPGRADE.matcher(message);if(m.matches()){String name=m.group("name").trim();if(name.toLowerCase(Locale.ROOT).contains("forge"))name="Forge";if(definitions.containsKey(name)){String level=m.group("level");if(level!=null)level=level.replaceAll("\\s","").trim();purchase(name,level);}}else{if(mode!=Mode.SOLO){m=ELIMINATED.matcher(message);if(m.matches()){if(!ownDisplayName.isEmpty()){char color=ownDisplayName.charAt(0);if(color=='S')color='G';if(color==m.group(1).charAt(0))clear();}return;}}m=TRIGGER.matcher(message);if(m.matches()){traps.remove(m.group(1));parent.trap(now);}else{m=REMOVE_TRAP.matcher(message);if(m.matches())traps.remove(m.group(1));}}}}}
    public String label(Upgrade u,int level){String name=options.effectNames?parent.services.translate(ID,u.effect):u.name;if(u.name.equals("Forge")){if(level>=FORGE.size())level=FORGE.size()-1;return FORGE.get(level)+" "+name;}return u.tiers()==1?name:name+" "+(options.romanNumerals?(level>=1&&level<=10?ROMAN.get(level-1):null):level);}
    public boolean visible(boolean preview){if(!parent.bedwars){position.size(0,0);return false;}if(preview)return options.showUpgrades||options.showTraps;if(!parent.inGame()||parent.location.empty())return false;return !(options.hideWhenNoUpgrades&&purchased.isEmpty()&&traps.isEmpty())&&(options.showUpgrades||options.showTraps);}
    private String tr(String key){return parent.services.translate(ID,key);}
    private void draw(Canvas c,String key,String text,float x,float y,int color){Hud.text(c,options,key,text,x,y,color,options.textShadow);}
    public HudPlacement render(Canvas c,int vw,int vh,boolean preview,boolean dispatcherGate){if(!parent.gate(options.enabled,dispatcherGate)||!visible(preview))return null;HudPlacement p=position.place(vw,vh);c.push(0,0,p.scale());try{background(c,options,p.x(),p.y(),position.width,position.height,options.border);float originalY=p.y(),x=p.x()+3,y=p.y()+3;int step=(int)c.fontHeight()+1;if(options.showUpgrades){draw(c,"upgradesTitleColor","\u00a7l"+tr("upgrades"),x,y,options.upgradesTitleColor);y+=step;if(purchased.isEmpty()){draw(c,"upgradeTextColor",tr("none"),x,y,options.upgradeTextColor);y+=step;}else for(var e:purchased.entrySet()){Upgrade u=e.getKey();if(!excludedItems.contains(u.name)){int level=e.getValue();draw(c,"upgradeTextColor",label(u,level),x,y,options.upgradeTextColor);y+=step;if(options.displayUpgradeCost){y-=step;if(level<u.tiers()){int cost=(mode==Mode.SOLO||mode==Mode.DOUBLES?u.costsSoloDoubles:u.costsTeams)[level];draw(c,"upgradeCostColor",cost+" \u2b06",x+(cost>9?115:120),y,options.upgradeCostColor);}else draw(c,"maxUpgradeCostColor"," \u2714",x+115,y,options.maxUpgradeCostColor);y+=step;}}}}
        if(options.showTraps){y+=3;draw(c,"trapsTitleColor","\u00a7l"+tr("traps"),x,y,options.trapsTitleColor);y+=step;if(traps.isEmpty()){draw(c,"trapsTextColor",tr("none"),x,y,options.trapsTextColor);y+=step;}else for(String trap:traps){draw(c,"trapsTextColor",trap+" Trap",x,y,options.trapsTextColor);y+=step;}}position.size(140,Math.round(y-originalY+1));}finally{c.pop();}return p;}
}
