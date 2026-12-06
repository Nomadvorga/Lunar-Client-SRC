package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.core.*;
import java.util.*;
import java.util.concurrent.Executor;
import static dev.lunarmodules.modules.hypixelbedwars.HypixelBedwars.*;
import static dev.lunarmodules.modules.hypixelbedwars.Hud.*;

/** Local fixtures and captured primitives only; no original or native class is loaded. */
public final class HypixelBedwarsTest {
    static int checks;
    static void check(boolean ok,String why){checks++;if(!ok)throw new AssertionError(why);}
    static void eq(Object e,Object a,String why){check(Objects.equals(e,a),why+": "+e+" != "+a);}
    static void near(double e,double a,String why){check(Math.abs(e-a)<.0001,why+": "+e+" != "+a);}
    static void fails(Class<? extends Throwable> type,Runnable action,String why){try{action.run();throw new AssertionError(why);}catch(Throwable e){check(type.isInstance(e),why+": "+e);}}
    static final List<UUID> IDS=List.of(new UUID(0,1),new UUID(0,2),new UUID(0,3));
    static final class Service implements Services {
        String data="{\"build_heights\":{\"lighthouse\":110},\"bed_locations\":{\"map\":{\"Lighthouse\":\"standard\"},\"modes\":{},\"standard\":[0,1,2,3,4,5,6,7],\"default\":[7,6,5,4,3,2,1,0]}}";
        int reads,reloads,registrations;boolean fail;
        final List<Runnable> submitted=new ArrayList<>();final List<String> failures=new ArrayList<>();final List<TitleDraw> titles=new ArrayList<>();
        public String read(String path) throws Exception{eq(DATA_PATH,path,"data path");reads++;if(fail)throw new Exception("fixture");return data;}
        public Executor loader(){return Runnable::run;}
        public void failure(String op,Throwable t){failures.add(op);}
        public void submit(Runnable task){submitted.add(task);}
        public void reloadChunks(){reloads++;}
        public String translate(String id,String key){return key;}
        public void registerTrapColors(HypixelBedwars p){registrations++;}
        public void drawTitle(TitleDraw d){titles.add(d);}
        void drain(){List<Runnable> work=List.copyOf(submitted);submitted.clear();work.forEach(Runnable::run);}
    }
    record Draw(String op,String value,float x,float y,float w,float h,int color){}
    static final class Canvas implements Hud.Canvas {
        final List<Draw> draws=new ArrayList<>();int depth;
        public float textWidth(String s){return Hud.strip(s).length()*4.25f;}
        public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){depth++;draws.add(new Draw("push","",x,y,scale,0,0));}
        public void matrixPush(){depth++;draws.add(new Draw("matrix","",0,0,0,0,0));}
        public void pop(){depth--;check(depth>=0,"balanced pop");}
        public void translate(double x,double y,double z){draws.add(new Draw("translate","",(float)x,(float)y,(float)z,0,0));}
        public void scale(float x,float y,float z){draws.add(new Draw("scale","",x,y,z,0,0));}
        public void rgba(float r,float g,float b,float a){draws.add(new Draw("rgba","",r,g,b,a,0));}
        public void state(State s){draws.add(new Draw("state",s.name(),0,0,0,0,0));}
        public void item(String item,int x,int y){draws.add(new Draw("item",item,x,y,16,16,0));}
        public void skin(String resource,float x,float y,float u,float v,float w,float h,float tw,float th,int color){draws.add(new Draw("skin",resource,x,y,u,v,color));}
        public void fill(float x,float y,float w,float h,int color){draws.add(new Draw("fill","",x,y,w,h,color));}
        public void gradient(float x,float y,float w,float h,int a,int b,int c,int d){draws.add(new Draw("background","",x,y,w,h,a));}
        public void text(String text,float x,float y,int color,boolean shadow){draws.add(new Draw("text",text,x,y,0,shadow?1:0,color));}
        public float drawText(String text,float x,float y,int color,boolean shadow){text(text,x,y,color,shadow);return x+textWidth(text)+.75f;}
        Draw find(String text){return draws.stream().filter(d->d.value.equals(text)).findFirst().orElseThrow(()->new AssertionError("No draw "+text));}
        Draw background(){return draws.stream().filter(d->d.op.equals("background")).findFirst().orElseThrow();}
    }
    static HypixelBedwars create(Service s){return new HypixelBedwars(s,12,IDS);}
    static HypixelBedwars playing(Service s){HypixelBedwars p=create(s);p.effectiveEnabled(true);p.brand(true,100);p.location(new Location("mini1","BEDWARS","BEDWARS_EIGHT_TWO","Lighthouse",null),200);s.drain();return p;}
    static void defaultsAndLifecycle(){
        Service s=new Service();HypixelBedwars p=create(s);
        eq("HYPIXEL_BEDWARS",ID,"parent ID");eq(6,p.childIds().size(),"six persistent children");
        check(p.settings.enabled&&p.settings.coloredBeds&&p.settings.bwHardcoreHearts,"parent true defaults");check(!p.settings.customTrapAlert&&!p.settings.muteAlertSound&&!p.settings.enablePracticeColor,"parent false defaults");
        eq(PracticeColor.WHITE,p.settings.practiceBedColor,"practice color");eq(-1,p.settings.alertPrimaryColor,"title sentinel");
        check(p.stats.options.enabled&&p.height.options.enabled&&p.resources.options.enabled&&p.upgrades.options.enabled&&p.team.options.enabled&&!p.timers.options.enabled,"child defaults");
        eq(Anchor.TOP_RIGHT,p.height.position.anchor,"height anchor");near(140,p.height.position.y,"height offset");near(-115,p.resources.position.x,"resource offset");eq(Anchor.TOP_LEFT,p.timers.position.anchor,"timers anchor");
        p.load();eq(1,s.registrations,"title colors register");p.effectiveEnabled(false);eq(0,s.reads,"disabled no read");p.effectiveEnabled(true);p.effectiveEnabled(true);eq(1,s.reads,"one-shot file read");
        p.brand(true,10);p.location(new Location("mini1","bedwars","BEDWARS_EIGHT_TWO","Lighthouse",null),20);check(p.bedwars&&p.inGame(),"case-insensitive parent game detection");check(!p.beds.active,"bed-color helper exact uppercase game");
        p.location(new Location("mini1","BEDWARS","BEDWARS_EIGHT_TWO","Lighthouse",null),30);eq(110,p.height.limit(),"height data");eq("Lighthouse",p.height.mapName,"map title");check(p.beds.active,"beds active");eq(0,p.beds.order[0],"map alias priority");
        s.drain();int old=s.reloads;p.height.darken(false);s.drain();eq(old+1,s.reloads,"lost receiver calls parent settingsChanged");eq(-1,p.height.limit(),"disabled darkening sentinel");p.height.darken(true);s.drain();eq(old+2,s.reloads,"reenable reload");
        p.settings.bwHideFoodBar=p.settings.bwHideArmorBar=true;check(p.hideFood()&&p.hideArmor(),"in-game overlay hooks");p.stats.bedLost=true;check(p.hardcore(),"hardcore hook");
        p.location(null,40);check(p.location.empty()&&!p.bedwars&&!p.lobby,"null location normalized");check(!p.hideFood(),"food outside game");p.brand(false,50);check(!p.hypixel&&!p.beds.active,"brand reset");
        Service broken=new Service();broken.fail=true;HypixelBedwars b=create(broken);b.effectiveEnabled(true);b.effectiveEnabled(true);eq(1,broken.reads,"failed read no retry");eq(List.of("Load BedWars Data"),broken.failures,"load failure target");
        fails(NullPointerException.class,()->new HypixelBedwars(null,12,IDS),"missing services");fails(IllegalArgumentException.class,()->new HypixelBedwars(new Service(),12,List.of()),"preview UUID inputs required");
    }
    static void trapAndStats(){
        Service s=new Service();HypixelBedwars p=playing(s);p.settings.customTrapAlert=p.settings.muteAlertSound=true;p.settings.alertPrimaryColor=0xff123456;p.trap(1000);
        check(p.mute("note.pling",1)&&!p.mute("note.pling",2),"legacy sound predicate");check(p.mute("block.note_block.pling",2)&&p.mute("entity.enderman.teleport",2),"new sound paths");
        p.globalTick(7499,null);check(p.trapActive(),"minimum alert lifetime");p.globalTick(7500,new Title("ALARM!!!",""));check(p.trapActive(),"title extends lifetime");p.globalTick(7501,new Title("§cALARM!!!",""));check(!p.trapActive(),"raw title comparison source quirk");
        eq(0xff123456,p.trapColor("§cTRAP TRIGGERED!",""),"color strips formatting");eq(-1,p.trapColor(null,"Your Mining Fatigue Trap has been set off!"),"subtitle default sentinel still result");
        p.renderTitle(false,new Title("ALARM!!!",""),5,800,600);eq(new TitleDraw(new Title("ALARM!!!",""),5,0,0,800,600,false,true,true),s.titles.get(0),"exact title compositor payload");p.renderTitle(true,new Title("ALARM!!!",""),5,800,600);eq(1,s.titles.size(),"Titles module gate");
        Stats st=p.stats;Stats.Snapshot armored=new Stats.Snapshot(true,true,true,"Me","",List.of("Me","Other"));
        st.tick(new Stats.Snapshot(true,true,false,"Me","",List.of()),1000);eq(null,st.currentServer,"no armor not active game");st.tick(armored,1100);eq("mini1",st.currentServer,"armor activation");eq(1100L,st.lastStart,"timer activation");
        st.chat("Other was killed by Me.",()->armored,()->2100,Runnable::run);eq(1,st.game.kills,"kill classifier");eq(1,st.session.kills,"session kill");eq(Stats.Event.NONE,st.classify("Other: was killed by Me."),"colon exclusion");
        st.chat("BED DESTRUCTION > Your Bed was destroyed!",()->armored,()->3100,Runnable::run);check(st.bedLost,"bed lost classification");eq(1,st.game.bedLosses,"bed loss count");
        st.chat("Me was killed by Other FINAL KILL!",()->armored,()->3101,Runnable::run);eq(1,st.session.finalDeaths,"final death session");eq(0,st.game.finalDeaths,"final death omits game count");
        int history=st.opponents.size();st.chat("unmatched",()->armored,()->4101,Runnable::run);eq(history,st.opponents.size(),"strict >1000 roster refresh");st.chat("unmatched",()->armored,()->4102,Runnable::run);check(st.opponents.size()>history,"opponent history accumulates");
        st.disconnect(5100);eq(1,st.session.losses,"unfinished disconnect loss");eq(1,st.games,"disconnect increments games");eq(4000L,st.accumulated,"elapsed accumulated");check(!st.active&&st.lastStart==-1,"disconnect timer stop");
        st.winstreak=7;st.resetSession(6000);eq(7,st.winstreak,"session reset retains streak");eq(0,st.games,"session reset games");eq(0L,st.accumulated,"session reset duration");
        eq("01:01",Stats.duration(61000,Locale.US),"duration minutes");eq("1:01:01",Stats.duration(3661000,Locale.US),"duration hours");
        p.location(new Location("lobby1","BEDWARS",null,null,"lobby"),7000);st.joined();st.armorStand("Current Winstreak: 1,234",true,"BED WARS");eq(1234,st.winstreak,"winstreak parse");st.armorStand("Current Winstreak: 9",true,"BED WARS");eq(1234,st.winstreak,"one capture per join");
    }
    static void resourcesAndUpgrades(){
        HypixelBedwars p=playing(new Service());Resources r=p.resources;
        r.scan(new Resources.Inventory(true,List.of(new Resources.Stack("iron_ingot",9),new Resources.Stack("iron_ingot",2),new Resources.Stack("gold_ingot",4)),true,"Ender Chest",List.of(new Resources.Stack("iron_ingot",20),new Resources.Stack("gold_ingot",1))));
        eq(11,r.inventory[0],"inventory sums");eq(9,r.enderChest[0],"chest subtracts player inventory");eq(0,r.enderChest[1],"chest floor zero");r.scan(new Resources.Inventory(false,List.of(),false,null,List.of()));eq(0,r.inventory[0],"absent player clears main only");eq(9,r.enderChest[0],"absent player retains chest");
        r.scan(new Resources.Inventory(true,Arrays.asList(new Resources.Stack("iron_ingot",3),null),false,null,List.of()));eq(3,r.inventory[0],"null stack ignored");
        List<Runnable> tasks=new ArrayList<>();List<Long> delays=new ArrayList<>();Resources.Scheduler scheduler=(task,ms)->{tasks.add(task);delays.add(ms);};r.start(scheduler,()->new Resources.Inventory(false,List.of(),false,null,List.of()));eq(List.of(0L),delays,"schedule initial immediate");tasks.get(0).run();eq(List.of(0L,500L),delays,"500ms recurring");r.screen(false,scheduler,()->null);eq(100L,delays.get(2),"screen delay");
        Upgrades u=p.upgrades;u.tick();eq(Upgrades.Mode.DOUBLES,u.mode,"mode predicate");u.chat("Me purchased Reinforced Armor I",false,"",1000);eq(1,u.purchased.get(u.definitions.get("Reinforced Armor")),"roman purchase");u.chat("Me purchased Reinforced Armor",false,"",1100);eq(2,u.purchased.get(u.definitions.get("Reinforced Armor")),"implicit increment");
        u.chat("Me purchased Mining Fatigue Trap",false,"",1200);eq(List.of("Mining Fatigue"),u.traps,"trap queue");u.chat("Mining Fatigue Trap was set off!",false,"",1300);check(u.traps.isEmpty()&&p.trapActive(),"trigger removes and alerts");u.chat("Me purchased Heal Pool",true,"",1400);check(!u.purchased.containsKey(u.definitions.get("Heal Pool")),"cancelled chat");
        u.options.enabled=false;u.chat("Me purchased Heal Pool",false,"",1401);check(u.purchased.containsKey(u.definitions.get("Heal Pool")),"global listener ignores child enable");u.options.enabled=true;
        u.load("{\"excludedItems\":[\"Forge\",\"unrecognized\"]}");eq(Set.of("Forge"),u.excludedItems,"known exclusion filter");u.load("{\"excludedItems\":[\"Heal Pool\"]}");eq(2,u.excludedItems.size(),"load accumulates exclusions");u.reset();check(u.excludedItems.isEmpty(),"reset exclusions only");check(!u.purchased.isEmpty(),"reset retains purchases");
        eq("Golden Forge",u.label(u.definitions.get("Forge"),1),"Forge source level index");u.options.romanNumerals=true;eq("Reinforced Armor IV",u.label(u.definitions.get("Reinforced Armor"),4),"Roman label");fails(NullPointerException.class,()->u.purchase("Reinforced Armor","XI"),"unknown roman unboxing");
        Canvas c=new Canvas();u.render(c,800,600,false,true);near(0,c.background().w,"previous frame upgrade background");check(c.draws.stream().anyMatch(d->d.value.contains("\u2b06")),"native upgrade arrow literal");check(c.draws.stream().anyMatch(d->d.value.equals(" \u2714")),"native max tick literal");near(140,u.position.width,"upgrade width");eq(0,c.depth,"upgrade balanced matrix");
        u.chat("- Max Team Upgrades",false,"",1500);eq(6,u.purchased.size(),"max excludes DeadShot");
    }
    static void geometryAndTeam(){
        HypixelBedwars p=playing(new Service());Canvas c=new Canvas();Position pos=new Position(0,0,Anchor.TOP_LEFT);Options o=new Options();o.autoAlign=false;
        Line line=new Line(5,text("AB","textColor",-1,o));
        for(Align a:Align.values()){o.alignment=a;c.draws.clear();composite(c,o,pos,List.of(line),800,600);near(a==Align.LEFT?10:a==Align.CENTER?7:5,c.find("AB").x,"composite padding "+a);near(19.5,pos.width,"composite width");near(16,pos.height,"composite height");}
        near(0,c.draws.get(0).x,"scale-only push x");near(0,c.draws.get(0).y,"scale-only push y");
        p.height.position.size(40,30);c.draws.clear();HudPlacement first=p.height.render(c,800,600,false,105.9,true);near(758,first.x(),"previous width placement");near(142,first.y(),"constructor y offset");check(c.background().w>40,"current dimensions background");eq(4,p.height.lines(false,105.9).size(),"height rows");eq(-43691,p.height.lines(false,105.9).get(3).parts().get(1).color(),"integer playerY truncation distance 5");
        p.height.options.style=Height.Style.COMPACT;eq(2,p.height.lines(false,105.9).size(),"compact rows");eq(" §7(§r5§7)",p.height.lines(false,105.9).get(1).parts().get(2).text(),"compact section sign constants");
        near(683,p.resources.position.place(800,600).x(),"resource raw x offset once");
        UUID self=new UUID(0,99),shortId=new UUID(0,10),longId=new UUID(0,11);
        List<Team.Info> info=List.of(new Team.Info("Me",self,"R Me","self"),new Team.Info("Al",shortId,"R Al","skin-al"),new Team.Info("LongName",longId,"R LongName",null));
        Team.Snapshot snap=new Team.Snapshot(true,true,24,self,true,true,true,true,List.of("§cR Red: YOU"),info,Map.of("Me",20,"Al",19,"LongName",30),Map.of(shortId,true));
        Team team=p.team;team.tick(snap);eq(List.of("LongName","Al"),team.members.stream().map(Team.Member::name).toList(),"descending name length");eq(24,team.maxHealth,"max health accumulates");eq(Team.STEVE,team.skin(team.members.get(0),snap,12),"missing skin fallback");eq(Team.STEVE,team.skin(team.members.get(1),snap,0),"version zero fallback");eq("skin-al",team.skin(team.members.get(1),snap,12),"native skin identity");
        for(Team.Mode mode:Team.Mode.values()){team.options.displayMode=mode;c=new Canvas();team.render(c,800,600,false,snap,12,true);eq(0,c.depth,"team balanced "+mode);check(c.draws.stream().anyMatch(d->d.value.contains("\u2764")),"heart constant "+mode);if(mode==Team.Mode.MINIMAL){Draw hp=c.find("15.0"),heart=c.draws.stream().filter(d->d.value.equals("\u2764")&&d.y==26).findFirst().orElseThrow();near(11+(hp.x+c.textWidth("15.0")+.75f)-10,heart.x,"source uses font-returned absolute endpoint");}}
        p.location(new Location("mini1","BEDWARS","BEDWARS_CASTLE","Lighthouse",null),4000);check(!team.visible(false)&&team.visible(true),"castle mode gate preview");team.localPlayerSpawn();eq(20,team.maxHealth,"spawn max reset");
    }
    static void resourceAndStatsGeometry(){
        HypixelBedwars p=playing(new Service());Resources r=p.resources;Canvas c=new Canvas();
        r.position.size(30,12);r.inventory[0]=3;HudPlacement placed=r.render(c,800,600,false,true);
        near(653,placed.x(),"resource placement uses preceding width and -115 once");near(2,placed.y(),"resource top inset");
        near(52.75,c.background().w,"resource measures current text rows");near(56,c.background().h,"resource title plus four rows");eq(0,c.depth,"resource matrix balance");
        r.options.useResourceIcons=r.options.showResourcesInEnderchest=true;c=new Canvas();r.render(c,800,600,true,true);
        near(55.75,c.background().w,"resource icon/chest preview width");near(76,c.background().h,"resource icons have 15px row height");
        eq(4L,c.draws.stream().filter(d->d.op.equals("item")).count(),"four resource icon draws");
        near(4,r.lines(true).get(1).parts().get(1).gap(),"resource icon gap");
        r.options.showTitle=r.options.showIron=r.options.showGold=r.options.showDiamonds=r.options.showEmeralds=false;
        float previous=r.position.width;eq(null,r.render(new Canvas(),800,600,false,true),"all resource rows hidden");near(previous,r.position.width,"empty resource options retain dimensions");
        Stats s=p.stats;s.options.bedwarsSession=s.options.total=s.options.winstreak=s.options.sessionGames=s.options.sessionTime=s.options.gameTime=s.options.avgGameTime=false;
        s.position.size(50,20);c=new Canvas();placed=s.render(c,800,600,1000,Locale.US,true);
        near(748,placed.x(),"stats placement uses previous width");near(44.25,c.background().w,"stats current Game/Finals/Beds/Kills width");near(46,c.background().h,"stats four row composite height");eq(0,c.depth,"stats matrix balance");
        List<Line> lines=s.lines(1000,Locale.US);eq(4,lines.get(0).padding(),"right stats heading padding");eq(0,lines.get(1).padding(),"right stats body padding");
        s.options.showGame=false;s.options.bedwarsSession=true;s.resetSession(1000);
        eq("Resetting.",s.lines(1199,Locale.US).get(1).parts().get(0).text(),"reset first frame interval");
        eq("Resetting..",s.lines(1200,Locale.US).get(1).parts().get(0).text(),"reset second frame inclusive");
        eq("Resetting...",s.lines(1400,Locale.US).get(1).parts().get(0).text(),"reset third frame inclusive");
        check(s.lines(1600,Locale.US).stream().flatMap(l->l.parts().stream()).noneMatch(part->part.text()!=null&&part.text().startsWith("Resetting")),"reset animation expires at 600ms");
        s.session.finals=5;s.session.finalDeaths=2;check(s.lines(1600,Locale.US).stream().flatMap(l->l.parts().stream()).anyMatch(part->"2.50".equals(part.text())),"source float ratio/locale format");
        s.options.finals=s.options.finalsRatio=s.options.kills=s.options.killsRatio=s.options.wins=s.options.winsRatio=false;
        check(s.lines(1600,Locale.US).isEmpty(),"beds-only source group gate intentionally excludes beds");
        p.bedwars=false;eq(null,s.render(new Canvas(),800,600,2000,Locale.US,true),"stats game gate");near(0,s.position.width,"stats invisible resets dimensions");
        p.bedwars=true;p.settings.enabled=false;eq(null,r.render(new Canvas(),800,600,true,true),"parent disables resources");eq(null,p.height.render(new Canvas(),800,600,true,0.0,true),"parent disables height");eq(null,s.render(new Canvas(),800,600,2000,Locale.US,true),"parent disables stats");
    }
    static void timers(){
        HypixelBedwars p=playing(new Service());Timers t=p.timers;eq(1050L,Timers.ticksToMillis(21),"tick double order");eq("now",Timers.duration(-1),"negative duration");eq("1h 0m 1s",Timers.duration(3601000),"zero intermediate units");
        t.message("ADD_TIMER|{\"id\":1,\"name\":\"Diamond\",\"item\":{\"type\":\"BED\"},\"repeating\":false,\"time\":40}",1000,0);Timers.Timer timer=t.timers.get(1L);eq("red_bed",timer.item,"version>=12 bed identity");eq("3s",timer.display(1000),"display +1550");eq(1,t.registeredCount(),"countdown registry");
        t.serverStep(1050);eq(1900L,timer.clock.get(1050),"tick includes first step offset and one full step");eq(1850L,timer.clock.get(5000),"partial clamps to 50ms");t.interval(5000);eq(1,t.timers.size(),"not a wall deadline after tick sync");
        timer.clock.tickSynchronized=false;t.interval(8000);check(t.timers.isEmpty(),"nonrepeating expiry map removal");eq(1,t.registeredCount(),"expired source registry entry intentionally retained");t.clear();eq(1,t.registeredCount(),"clear only reaches map clocks");
        HypixelBedwars p2=playing(new Service());t=p2.timers;
        String add="ADD_TIMER|{\"id\":2,\"name\":\"Repeat\",\"item\":{\"type\":\"diamond\"},\"repeating\":true,\"time\":20}";
        t.message(add,1000,0);Timers.Countdown old=t.timers.get(2L).clock;t.interval(2001);check(old.destroyed&&t.timers.get(2L).clock!=old,"repeat destroys and restarts");eq(1,t.registeredCount(),"repeat registry stable");
        t.message("CHANGE_WORLD|{}",3000,0);t.localPlayerSpawn(4000,0);eq(1,t.timers.size(),"spawn strict >1000");t.localPlayerSpawn(4001,1);check(t.timers.isEmpty(),"spawn clears live map");eq(1,t.cacheSize(1),"cache copied map");
        t.message("SYNC_TIMERS|{\"id\":2,\"time\":40}",4100,2);eq(1450L,t.timers.get(2L).clock.initial,"restore sync minus 550");check(t.sync.isEmpty(),"sync once per restored ID");Timers.Countdown synced=t.timers.get(2L).clock;t.message("SYNC_TIMERS|{\"id\":2,\"time\":100}",4200,3);eq(synced,t.timers.get(2L).clock,"subsequent sync ignored");
        t.message("UPDATE_TIMER|{\"id\":2,\"name\":\"Changed\",\"item\":{\"type\":\"emerald\"},\"repeating\":false,\"time\":100,\"currentTime\":10}",4300,4);eq(500L,t.timers.get(2L).clock.initial,"update uses currentTime");eq("Changed",t.timers.get(2L).name,"update metadata");
        t.options.enabled=true;Canvas c=new Canvas();t.render(c,800,600,false,4300,true,true);eq(0,c.depth,"timers matrix balance");eq("M_01259",c.draws.stream().filter(d->d.op.equals("state")).findFirst().orElseThrow().value,"item pre-state");near(0,c.background().w,"timer previous dimensions");
        t.message("REMOVE_TIMER|{\"id\":2}",4400,5);check(t.timers.isEmpty()&&t.registeredCount()==0,"explicit timer removal destroys");
        t.message(add,5000,6);t.localPlayerSpawn(6000,7);eq(1,t.cacheSize(7),"cache prepared");eq(0,t.cacheSize(7+Timers.CACHE_NANOS),"15min expiration inclusive");
        t.message("REGISTER|{}",6100,8);check(t.timers.isEmpty()&&t.sync.isEmpty(),"register reset");
        t.message(add,6200,9);t.message(add,6201,10);eq(2,t.registeredCount(),"duplicate IDs retain unreachable source clock");
        t.message("REMOVE_ALL_TIMERS|{}",6300,11);check(t.timers.isEmpty()&&t.sync.isEmpty(),"seventh timer command clears live map");eq(1,t.registeredCount(),"remove all reaches only live map clocks");
        t.disconnect();eq(1,t.registeredCount(),"disconnect preserves unreachable original registry clock");
        Timers.Countdown clock=new Timers.Countdown(1000,100);clock.start(200);eq(1000L,clock.value,"start retains old value");eq(100L,clock.correction,"start correction");eq(1050L,clock.get(250),"wall correction applied per get");clock.destroy();eq(1050L,clock.get(10000),"paused value stable");
        Service service=(Service)p2.services;int failures=service.failures.size();t.packet("BLC|T","ADD_TIMER|{}".getBytes(java.nio.charset.StandardCharsets.UTF_8),()->7000,()->10);service.drain();eq(failures+1,service.failures.size(),"malformed native packet logs instead of escaping");
    }
    static final class Model implements Beds.Model {public Optional<String> particleTextureName(){return Optional.of("minecraft:blocks/wool_colored_red");}public Beds.CameraTransforms transforms(){return new Beds.CameraTransforms(){};}}
    static final class Backend implements Beds.Backend,Beds.Builder,Beds.Sprite {
        final List<Beds.Quad> quads=new ArrayList<>();final List<String> textures=new ArrayList<>();int built,breaking;
        public Beds.Sprite sprite(String path){textures.add(path);return this;}
        public Beds.Builder builder(boolean ao,boolean gui,Beds.CameraTransforms tx){check(ao&&!gui&&tx!=null,"model flags and original transforms");return this;}
        public void particle(Beds.Sprite sprite){}public void retextureBreakingFaces(Beds.Model model,Beds.Sprite sprite){breaking++;}
        public void quad(Beds.Quad q,Beds.Sprite sprite){quads.add(q);}public Beds.Model build(){built++;return new Model();}
    }
    static void models(){
        HypixelBedwars p=playing(new Service());Beds b=p.beds;Beds.State head=new Beds.State("head",Beds.Block.BED,2,false),foot=new Beds.State("foot",Beds.Block.BED,1,true),wool=new Beds.State("wool",Beds.Block.WOOL,0,false);
        b.initialize(0,List.of(head,foot),List.of(wool));eq(0,b.stateCount(),"version0 no model registration");b.initialize(1,List.of(head,foot),List.of(wool));eq(3,b.stateCount(),"version>=1 cache states");
        List<Beds.Quad> q=Beds.quads(head,"cloth");eq(5,q.size(),"five faces no legs");eq(new Beds.Vec(0,3,0),q.get(0).from(),"wood bottom plane");eq(new Beds.Vec(16,3,16),q.get(0).to(),"wood plane end");eq(0,q.get(0).rotationY(),"horizontal*90-180");eq(new Beds.Uv(6.25f,2.25f,2.25f,0),q.get(1).uv(),"head UV reversed");
        q=Beds.quads(foot,"cloth");eq(180,q.get(1).uvRotation(),"foot end UV rotation");eq(-90,q.get(0).rotationY(),"foot facing rotation");eq(270,q.get(3).uvRotation(),"left side UV rotation");eq(90,q.get(4).uvRotation(),"right side UV rotation");near(6.25,q.get(2).uv().top(),"foot top UV offset");
        Model original=new Model();Backend backend=new Backend();Beds.Point point=new Beds.Point(10,64,0);Beds.Model model=b.model(point,head,original,backend);eq(5,backend.quads.size(),"model emits five quads");eq(model,b.model(point,head,original,null),"model cache avoids backend");eq(1,backend.built,"one bake");eq(List.of("minecraft:blocks/planks_oak","lunar:bedwars_coloured_beds/yellow"),backend.textures,"octant0 texture selection");
        b.reloadModels();check(b.model(point,head,original,backend)!=model,"reload invalidates only baked models");
        Backend dark=new Backend();b.model(new Beds.Point(0,109,0),wool,original,dark);eq(List.of("lunar:bedwars_height_limit/wool_colored_red"),dark.textures,"height texture basename");eq(0,dark.quads.size(),"dark wool retextures original breaking faces");eq(1,dark.breaking,"native breaking-face transform boundary");
        p.settings.enablePracticeColor=true;p.settings.practiceBedColor=PracticeColor.RED;p.location(new Location("mini2","BEDWARS","BEDWARS_PRACTICE","Lighthouse",null),7000);eq(5,b.color(new Beds.Point(-100,0,100)),"practice ignores octant");
        for(int i=0;i<8;i++){p.settings.enablePracticeColor=false;double angle=Math.toRadians(i*45+10);eq(i,b.color(new Beds.Point((int)(Math.cos(angle)*10000),0,(int)(Math.sin(angle)*10000))),"octant "+i);}
        eq(24,Beds.resources().size(),"8 bed and 16 wool texture identities");eq(original,b.model(null,head,original,null),"missing position original");
    }
    public static void main(String[] args){defaultsAndLifecycle();trapAndStats();resourcesAndUpgrades();geometryAndTeam();resourceAndStatsGeometry();timers();models();System.out.println("HypixelBedwarsTest PASS checks="+checks+"; original/native execution=false; primitives=captured");}
}
