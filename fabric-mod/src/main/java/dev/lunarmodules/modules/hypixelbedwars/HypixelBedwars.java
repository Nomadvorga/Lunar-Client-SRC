package dev.lunarmodules.modules.hypixelbedwars;

import java.util.*;
import java.util.concurrent.Executor;

/** Parent lifecycle/event ordering recovered from HypixelBedwars.m_17373..17386. */
public final class HypixelBedwars {
    public static final String ID="HYPIXEL_BEDWARS",DATA_PATH="hypixel/bedwars.json";
    public static final class Settings {
        public boolean enabled=true,coloredBeds=true,enablePracticeColor,bwHardcoreHearts=true,bwHideFoodBar,bwHideArmorBar,customTrapAlert,muteAlertSound;
        public PracticeColor practiceBedColor=PracticeColor.WHITE;
        public int alertPrimaryColor=-1,alertSubColor=-1;
    }
    public enum PracticeColor { BLUE,CYAN,GRAY,GREEN,PINK,RED,WHITE,YELLOW;public String id(){return name().toLowerCase(Locale.ROOT);} }
    public record Location(String server,String gametype,String mode,String map,String lobbyname){
        public boolean empty(){return server.isEmpty()&&gametype.isEmpty();}
        public static Location parse(String json){Map<String,Object>o=Json.object(Json.parse(json));return new Location(Json.string(Json.required(o,"server")),Json.string(Json.required(o,"gametype")),(String)o.get("mode"),(String)o.get("map"),(String)o.get("lobbyname"));}
    }
    public record Title(String title,String subtitle){}
    /** Cross-module Titles compositor request, matching m_16476 arguments exactly. */
    public record TitleDraw(Title title,int timer,float x,float y,float width,float height,boolean preview,boolean primary,boolean secondary){}
    public interface Services {
        /** null models a nonexistent data file, not a read failure. */
        String read(String relativePath) throws Exception;
        Executor loader();
        void failure(String operation,Throwable error);
        void submit(Runnable task);
        void reloadChunks();
        String translate(String childId,String key);
        void registerTrapColors(HypixelBedwars module);
        void drawTitle(TitleDraw draw);
    }
    public final Settings settings=new Settings();
    public final Stats stats=new Stats(this);
    public final Height height=new Height(this);
    public final Resources resources=new Resources(this);
    public final Upgrades upgrades=new Upgrades(this);
    public final Team team;
    public final Timers timers;
    public final Beds beds=new Beds(this);
    public final Services services;
    public Location location=new Location("","",null,null,null);
    public boolean hypixel,bedwars,lobby;
    private boolean attempted,oldColored,oldDarken,oldPractice,trap;
    private PracticeColor oldColor;
    private long trapAt=-1;
    volatile Map<String,Object> buildHeights,bedLocations;
    public HypixelBedwars(Services services,int versionIndex,List<UUID> previewIds){this.services=Objects.requireNonNull(services);team=new Team(this,previewIds);timers=new Timers(this,versionIndex);settingsChanged();}
    public List<String> childIds(){return List.of(Stats.ID,Height.ID,Resources.ID,Upgrades.ID,Team.ID,Timers.ID);}
    public void load(){services.registerTrapColors(this);}
    public void effectiveEnabled(boolean enabled){if(enabled&&!attempted){services.loader().execute(()->{try{String s=services.read(DATA_PATH);if(s!=null){Map<String,Object>o=Json.object(Json.parse(s));buildHeights=o.get("build_heights")==null?null:Json.object(o.get("build_heights"));bedLocations=o.get("bed_locations")==null?null:Json.object(o.get("bed_locations"));}}catch(Exception e){services.failure("Load BedWars Data",e);}});attempted=true;}settingsChanged();}
    public boolean attempted(){return attempted;}
    public boolean inGame(){return bedwars&&!lobby;}
    public boolean hardcore(){return settings.enabled&&settings.bwHardcoreHearts&&stats.bedLost;}
    public boolean hideFood(){return settings.enabled&&settings.bwHideFoodBar&&inGame();}
    public boolean hideArmor(){return settings.enabled&&settings.bwHideArmorBar&&inGame();}
    public boolean practice(){return settings.enablePracticeColor&&"BEDWARS_PRACTICE".equals(location.mode);}
    public void settingsChanged(){boolean colored=settings.enabled&&settings.coloredBeds,darken=settings.enabled&&height!=null&&height.options.darkenBlocksAtLimit,practice=colored&&settings.enablePracticeColor;PracticeColor color=practice?settings.practiceBedColor:null;if(colored!=oldColored||practice!=oldPractice||color!=oldColor){reload();beds.recalculate();}else if(darken!=oldDarken)reload();oldColored=colored;oldDarken=darken;oldPractice=practice;oldColor=color;}
    private void reload(){services.submit(services::reloadChunks);}
    public void brand(boolean isHypixel,long now){if(hypixel!=isHypixel){hypixel=isHypixel;if(!hypixel){bedwars=false;lobby=false;}if(settings.enabled){beds.recalculate();stats.location(null,now);resources.location(null);}}}
    public void location(Location value,long now){location=value==null?new Location("","",null,null,null):value;if(value!=null){bedwars=value.gametype.equalsIgnoreCase("BEDWARS");lobby=value.server.contains("lobby");}else bedwars=lobby=false;if(settings.enabled){if(value==null){beds.recalculate();stats.location(null,now);resources.location(null);}else{int oldHeight=height.limit();boolean active=beds.active;int[] order=beds.order;beds.recalculate();beds.selectOrder();height.location(value);boolean bedChanged=beds.consumed&&(active!=beds.active||!Arrays.equals(order,beds.order));boolean heightChanged=height.options.darkenBlocksAtLimit&&oldHeight!=height.limit();if(heightChanged||bedChanged)reload();stats.location(value,now);resources.location(value);}}}
    public void trap(long now){trapAt=now;trap=true;}
    public boolean trapActive(){return trap;}
    public void globalTick(long now,Title title){if(trap){if(now-trapAt<6500)return;if(title==null||title.title.trim().isEmpty()||!title.title.equals("ALARM!!!")&&!title.title.equals("TRAP TRIGGERED!"))trap=false;}}
    public boolean mute(String path,int version){return settings.enabled&&trap&&settings.customTrapAlert&&settings.muteAlertSound&&(version<=1&&path.equals("note.pling")||version>1&&path.equals("block.note_block.pling")||version<=1&&path.equals("mob.endermen.portal")||version>1&&path.equals("entity.enderman.teleport"));}
    public Integer trapColor(String primary,String secondary){if(!settings.enabled||!settings.customTrapAlert||!inGame())return null;if(primary!=null){String s=Hud.strip(primary);if(s.startsWith("TRAP TRIGGERED!")||s.startsWith("ALARM!!!"))return settings.alertPrimaryColor;}if(secondary!=null){String s=Hud.strip(secondary);if(s.startsWith("Your")&&s.endsWith("Trap has been set off!")||s.startsWith("Reveal trap set off by"))return settings.alertSubColor;}return null;}
    public boolean customTitle(boolean titlesEnabled,Title title){return settings.enabled&&settings.customTrapAlert&&inGame()&&(settings.alertPrimaryColor!=-1||settings.alertSubColor!=-1)&&!titlesEnabled&&title!=null&&(trapColor(title.title,null)!=null||trapColor(null,title.subtitle)!=null);}
    public void renderTitle(boolean titlesEnabled,Title title,int timer,int width,int height){if(customTitle(titlesEnabled,title))services.drawTitle(new TitleDraw(title,timer,0,0,width,height,false,true,true));}
    public boolean gate(boolean childEnabled,boolean dispatcherGate){return settings.enabled&&hypixel&&childEnabled&&dispatcherGate;}
}
