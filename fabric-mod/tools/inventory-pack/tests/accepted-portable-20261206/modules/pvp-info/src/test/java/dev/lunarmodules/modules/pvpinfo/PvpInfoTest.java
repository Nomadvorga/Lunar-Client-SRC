package dev.lunarmodules.modules.pvpinfo;

import dev.lunarmodules.core.*;
import java.time.LocalDate;
import java.util.*;
import java.nio.file.*;
import static dev.lunarmodules.modules.pvpinfo.PvpStatistics.Metric.*;

public final class PvpInfoTest {
    private static int checks;
    private static void check(boolean value,String why){checks++;if(!value)throw new AssertionError(why);}
    private static void eq(Object expected,Object actual,String why){check(Objects.equals(expected,actual),why+": "+expected+" != "+actual);}
    private record Draw(String kind,String text,float x,float y,float w,float h,int color){}
    private static final class Canvas implements PvpInfo.Canvas {
        final List<Draw> draws=new ArrayList<>();final List<int[]> gradients=new ArrayList<>();int depth;float endpointAdjustment;boolean failIcon;
        public float textWidth(String text){return text.replaceAll("(?i)§[0-9A-FK-OR]","").length()*6.0f;}
        public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){check(x==0&&y==0,"scale-only push");depth++;}
        public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){draws.add(new Draw("fill","",x,y,w,h,color));}
        public void text(String text,float x,float y,int color,boolean shadow){draws.add(new Draw("text",text,x,y,0,0,color));}
        public float hudDepth(){return -0.125f;}
        public void icon(PvpInfo.IconQuad command){if(failIcon)throw new IllegalStateException("native icon failure");var vertices=command.vertices();check(vertices.get(0).z()==-0.125f&&command.submission().equals("BATCHED"),"native GUI z and batched quad");draws.add(new Draw("icon",command.resource(),vertices.get(0).x(),vertices.get(0).y(),18,18,command.argb()));}
        public float drawText(String text,float x,float y,int color,boolean shadow){text(text,x,y,color,shadow);return x+textWidth(text)+(shadow?1:0)+endpointAdjustment;}
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){gradients.add(new int[]{tl,tr,br,bl});fill(x,y,w,h,tl);}
    }
    private static final PvpInfo.Translations TEXT=new PvpInfo.Translations(){public String text(String id,String key){return key.endsWith("Info")?"T":"L";}public String timePeriod(PvpInfo.TimePeriod period){return "S";}};
    private static final HudRenderGate.Frame FRAME=new HudRenderGate.Frame(false,false,false,false,false,false,false,false,false,true);
    private static final PvpInfo.Version V=new PvpInfo.Version(1,true);
    private static PvpInfo.Pointer pointer(boolean screen,float x,float y){return new PvpInfo.Pointer(screen,x,y);}
    private static PvpInfo.Layout render(PvpInfo.Child c,Canvas canvas,PvpInfo.Pointer pointer){return c.render(canvas,TEXT,V,pointer,320,240,FRAME);}
    public static void main(String[] args)throws Exception{statistics();events();geometryAndHover();rowsAndGates();persistenceAndEffects();evidence();System.out.println("PvpInfoTest PASS "+checks+" source-derived assertions");}
    private static void statistics(){
        LocalDate[] date={LocalDate.of(2026,12,4)};PvpStatistics service=new PvpStatistics(()->date[0]);
        eq("0%",service.session().value(MELEE_ACCURACY).formatted(),"zero ratio");
        service.update(s->{s.value(MELEE_ACCURACY).success();s.value(MELEE_ACCURACY).failure();s.value(MELEE_ACCURACY).failure();s.value(HITS_TAKEN).increment();s.value(LOST_HEALTH).add(1.25f);s.value(LONGEST_COMBO).record(3);s.value(LONGEST_COMBO).record(2);});
        eq("33%",service.session().value(MELEE_ACCURACY).formatted(),"truncated percentage");eq("1.25",service.today().value(LOST_HEALTH).formatted(),"float amount String.valueOf");eq("3",service.session().value(LONGEST_COMBO).formatted(),"max record");
        Map<String,Object> archive=service.save();PvpStatistics loaded=new PvpStatistics(()->date[0]);loaded.initialize(archive);eq("1",loaded.today().value(HITS_TAKEN).formatted(),"load daily");eq("0",loaded.session().value(HITS_TAKEN).formatted(),"session not persisted");
        Map<String,Object> old=new PvpStatistics.Stats().save();old.put("date","2026-11-27");old.put("hits_taken",Map.of("count",7));Map<String,Object> older=new PvpStatistics.Stats().save();older.put("date","2026-11-26");older.put("hits_taken",Map.of("count",11));
        loaded.initialize(Map.of("daily_stats",List.of(old,older)));eq("8",loaded.select(PvpInfo.TimePeriod.WEEK).value(HITS_TAKEN).formatted(),"inclusive minusWeeks(1)");eq("19",loaded.select(PvpInfo.TimePeriod.MONTH).value(HITS_TAKEN).formatted(),"month includes both");eq("19",loaded.select(PvpInfo.TimePeriod.YEAR).value(HITS_TAKEN).formatted(),"year");eq("19",loaded.select(PvpInfo.TimePeriod.ALL_TIME).value(HITS_TAKEN).formatted(),"all time");
        date[0]=date[0].plusDays(1);eq("7",loaded.select(PvpInfo.TimePeriod.WEEK).value(HITS_TAKEN).formatted(),"cached history intentionally excludes previous current day after midnight");
        check(loaded.today().merge(null)==loaded.today(),"null merge identity");service.resetSession();eq("0",service.session().value(HITS_TAKEN).formatted(),"reset session only");eq("1",service.aggregate(LocalDate.of(2026,12,4),LocalDate.of(2026,12,4)).value(HITS_TAKEN).formatted(),"daily survives reset");
    }
    private static void events(){
        PvpStatistics service=new PvpStatistics(()->LocalDate.of(2026,12,4));PvpStatEvents e=new PvpStatEvents(service);
        e.wTap(true);e.attack(PvpStatEvents.Hit.PLAYER);e.attack(PvpStatEvents.Hit.MISS);e.attack(PvpStatEvents.Hit.OTHER_ENTITY);eq("50%",service.session().value(MELEE_ACCURACY).formatted(),"nonplayer ignored");eq("100%",service.session().value(WTAP_ACCURACY).formatted(),"wtap consumed once");
        e.entityFeedback(true,true,14,10);e.entityFeedback(true,true,15,10);e.entityFeedback(true,true,9,10);eq(2,e.combo(),"abs tick difference<=4");e.damage(true,false);eq(2,e.combo(),"other damage source ignored");e.damage(true,true);eq(0,e.combo(),"damage resets combo");eq("2",service.session().value(LONGEST_COMBO).formatted(),"record retained");
        e.health(true,20,17.5f);e.health(true,17.5f,18);e.health(false,20,0);eq("2.5",service.session().value(LOST_HEALTH).formatted(),"lost health difference");eq("0.5",service.session().value(RECOVERED_HEALTH).formatted(),"regenerated difference");
        e.usedItem(true,"minecraft:egg",false,false);e.usedItem(true,"minecraft:snowball",false,false);e.usedItem(true,"minecraft:ender_pearl",true,false);eq("0",service.session().value(PEARLS_USED).formatted(),"creative version predicate");e.usedItem(true,"minecraft:ender_pearl",true,true);eq("1",service.session().value(PEARLS_USED).formatted(),"predicate allows creative");eq("2",service.session().value(EGGS_AND_SNOWBALLS_USED).formatted(),"combined usage");
        e.finishedFood(true,true,"minecraft:enchanted_golden_apple",4.0f);e.potion(true,true,true,true,true,true);eq("1",service.session().value(GAPPLES_USED).formatted(),"golden apple variants");eq("4.0",service.session().value(HUNGER_REPLENISHED).formatted(),"food healing amount");eq("1",service.session().value(POTIONS_USED).formatted(),"healing effect AND predicate");
        e.potion(true,true,true,true,true,List.of(2,6,6),6,true);eq("2",service.session().value(POTIONS_USED).formatted(),"anyMatch counts one healing potion");e.potion(true,true,true,true,true,List.of(6),6,false);e.potion(false,true,true,true,true,List.of(6),6,true);eq("2",service.session().value(POTIONS_USED).formatted(),"native predicate and client world gates");
        e.projectileOwner(1,true,true,4,4,0,0);check(e.ownedProjectile(1),"distance equality4");e.projectileHit(1,false,true,true);e.projectileHit(1,false,true,false);eq("100%",service.session().value(BOW_ACCURACY).formatted(),"hit consumes tracked arrow");e.projectileOwner(2,true,true,4.00001,0,0,0);check(!e.ownedProjectile(2),"outside4 excluded");e.projectileOwner(3,true,true,0,0,0,0);e.projectileRemoved(3,false,true);e.projectileHit(3,false,true,false);eq("100%",service.session().value(BOW_ACCURACY).formatted(),"removed does not count miss");e.projectileOwner(4,true,true,0,0,0,0);e.projectileHit(4,false,true,false);eq("50%",service.session().value(BOW_ACCURACY).formatted(),"miss null collision");
    }
    private static void geometryAndHover(){
        PvpInfo m=new PvpInfo(new PvpStatistics(()->LocalDate.of(2026,12,4)));Canvas canvas=new Canvas();
        check(!m.isEnabled()&&m.timePeriod==PvpInfo.TimePeriod.SESSION&&!m.resetOnWorldChange,"parent defaults");check(m.melee.settings.minimizeStats&&m.melee.settings.autoAlign&&m.melee.minimized(),"child state defaults");eq(50.0f,m.melee.position.x,"source offset50");eq(Anchor.TOP_RIGHT,m.melee.position.anchor,"default anchor");
        m.setEnabled(true);m.melee.position.enabled=true;
        PvpInfo.Layout first=render(m.melee,canvas,pointer(false,0,0));eq(368.0f,first.placement().x(),"first frame anchors previous0");eq(52.0f,first.placement().y(),"top offset2+50");eq(40.0f,first.panelWidth(),"6 + title width30 + padding4");eq(56.0f,first.panelHeight(),"6 + five rows10");eq(58.0f,first.placement().width(),"panel plus18");check(first.minimized()&&canvas.depth==0,"initial minimized balanced stack");eq(2,canvas.draws.size(),"only icon and icon background");eq(408.0f,canvas.draws.get(1).x(),"right icon after panel");
        canvas.draws.clear();PvpInfo.Layout next=render(m.melee,canvas,pointer(true,351,53));eq(310.0f,next.placement().x(),"second frame uses previous58");check(!next.minimized(),"hover icon opens");
        Draw title=canvas.draws.stream().filter(d->d.kind.equals("text")).findFirst().orElseThrow();eq("§lT (S)",title.text(),"actual original constant U+00A7 U+006C");eq(313.0f,title.x(),"right heading includes padding4");eq(55.0f,title.y(),"three pixel panel padding");
        check(!render(m.melee,canvas,pointer(true,340,60)).minimized(),"hover panel persists");check(render(m.melee,canvas,pointer(true,369,60)).minimized(),"leave right side collapses");check(render(m.melee,canvas,pointer(true,350,53)).minimized(),"strict icon edge does not expand");
        m.melee.settings.minimizeStats=false;m.melee.settings.displayIcon=false;m.melee.settings.border=true;canvas.draws.clear();PvpInfo.Layout panel=render(m.melee,canvas,pointer(false,0,0));check(!panel.minimized(),"minimize disabled forces expanded");eq(40.0f,panel.placement().width(),"no icon width");eq(0L,canvas.draws.stream().filter(d->d.kind.equals("icon")).count(),"no icon rendering");
        Draw top=canvas.draws.get(1);eq(309.0f,top.x(),"outside border x-t");eq(51.0f,top.y(),"outside border y-t");eq(42.0f,top.w(),"border thickness*2 outward both sides");eq(1.0f,top.h(),"thickness0.5 produces1");
        m.melee.position.anchor=Anchor.TOP_LEFT;m.melee.settings.autoAlign=false;m.melee.settings.alignment=TextAlignment.CENTER;canvas.draws.clear();render(m.melee,canvas,pointer(false,0,0));Draw centered=canvas.draws.stream().filter(d->d.kind.equals("text")).findFirst().orElseThrow();eq(55.0f,centered.x(),"center measured heading no right padding");
        m.melee.settings.background=false;canvas.draws.clear();render(m.melee,canvas,pointer(false,0,0));check(canvas.draws.stream().noneMatch(d->d.kind.equals("fill")),"border requires background");
        eq(List.of(new PvpInfo.IconVertex(1,2,3,0,0),new PvpInfo.IconVertex(1,20,3,0,1),new PvpInfo.IconVertex(19,20,3,1,1),new PvpInfo.IconVertex(19,2,3,1,0)),PvpInfo.iconGeometry("icon",1,2,3).vertices(),"full UV quad source winding and18px geometry");
    }
    private static void rowsAndGates(){
        PvpInfo m=new PvpInfo(new PvpStatistics(()->LocalDate.of(2026,12,4)));m.setEnabled(true);m.projectile.position.enabled=true;Canvas c=new Canvas();
        eq(5,m.projectile.rows(c,TEXT,V).size(),"projectile heading +4");eq(4,m.projectile.rows(c,TEXT,new PvpInfo.Version(8,false)).size(),"rod predicate hides row");PvpInfo.Row eggs=m.projectile.rows(c,TEXT,V).get(3);eq(" / ",eggs.segments().get(1).text(),"divider exact spaces");eq(-8355712,eggs.segments().get(1).color(),"divider default gray");
        m.projectile.settings.bowAccuracy=false;m.projectile.settings.eggsAndSnowballsUsed=false;m.projectile.settings.pearlsUsed=false;
        check(m.projectile.render(c,TEXT,new PvpInfo.Version(8,true),pointer(false,0,0),320,240,FRAME)==null,"visibility source version>1 independent of row predicate");eq(18.0f,m.projectile.width(),"invalid rows still icon width override");
        m.health.position.enabled=true;m.health.settings.minimizeStats=false;m.health.settings.displayIcon=false;m.health.settings.showTimePeriod=false;m.health.settings.boldTitle=false;
        PvpInfo.Layout health=m.health.render(c,TEXT,V,pointer(false,0,0),320,240,new HudRenderGate.Frame(false,false,false,false,false,true,false,false,false,true));check(health!=null&&health.rows().get(0).segments().get(0).text().equals("T"),"preview uses real stats not fake data");
        check(m.health.render(c,TEXT,V,pointer(false,0,0),320,240,new HudRenderGate.Frame(false,true,false,false,false,false,false,false,false,true))==null,"debug gate");check(m.health.render(c,TEXT,V,pointer(false,0,0),320,240,new HudRenderGate.Frame(false,false,false,false,false,false,false,true,false,true))==null,"rewind no optin");check(m.health.render(c,TEXT,V,pointer(false,0,0),320,240,new HudRenderGate.Frame(false,false,false,false,false,false,false,false,true,false))==null,"special phase gate");
        m.statistics().update(s->s.value(HITS_TAKEN).increment());m.resetOnWorldChange=true;m.worldChanged();eq("0",m.statistics().session().value(HITS_TAKEN).formatted(),"world reset");eq("1",m.statistics().today().value(HITS_TAKEN).formatted(),"world reset leaves daily");m.timePeriod=PvpInfo.TimePeriod.DAY;check(m.resetOnWorldChangeOptionDisabled(),"option disabled outside session");
    }
    private static void persistenceAndEffects(){
        PvpStatistics statistics=new PvpStatistics(()->LocalDate.of(2026,12,4));PvpInfo m=new PvpInfo(statistics);Canvas c=new Canvas();m.setEnabled(true);m.melee.position.enabled=true;
        m.loadOptions(Map.of("timePeriod","allTime","resetOnWorldChange",true));eq(PvpInfo.TimePeriod.ALL_TIME,m.timePeriod,"period load id");eq("allTime",m.saveOptions().get("timePeriod"),"period save id");
        m.melee.loadOptions(Map.of("hitAccuracy",false,"headingColor",7,"alignment","alignCenter","borderThickness",3.0));eq(false,m.melee.saveOptions().get("hitAccuracy"),"child option payload");eq(7,m.melee.settings.headingColor,"color scalar value");eq(TextAlignment.CENTER,m.melee.settings.alignment,"alignment id");
        m.melee.loadPosition(Map.of());eq(0.0f,m.melee.position.x,"load absent x zero");eq(Anchor.TOP_RIGHT,m.melee.position.anchor,"load absent anchor constructor default");m.melee.resetOffsets();eq(100.0f,m.melee.properties().get("x"),"properties double offsets");eq(50.0f,m.melee.savePosition().get("x"),"stored offset raw");
        try{m.melee.scale(0.24f);throw new AssertionError("scale range");}catch(IllegalArgumentException expected){checks++;}try{m.melee.settings.borderThickness(3.01f);throw new AssertionError("border range");}catch(IllegalArgumentException expected){checks++;}
        final List<Map<String,Object>> saved=new ArrayList<>();statistics.update(s->s.value(HITS_TAKEN).increment());statistics.close(new PvpStatistics.Persistence(){public Map<String,?> read(String name){throw new AssertionError("save only");}public void write(String name,Map<String,Object> document){eq("statistics.json",name,"storage name");saved.add(document);}});
        PvpStatistics restored=new PvpStatistics(()->LocalDate.of(2026,12,4));restored.initialize(new PvpStatistics.Persistence(){public Map<String,?> read(String name){return saved.get(0);}public void write(String name,Map<String,Object> document){throw new AssertionError("load only");}});eq("1",restored.today().value(HITS_TAKEN).formatted(),"shutdown persistence roundtrip");
        m.melee.settings.hitAccuracy=true;m.melee.position.anchor=Anchor.TOP_LEFT;m.melee.settings.autoAlign=true;m.melee.settings.minimizeStats=false;m.melee.settings.border=true;m.melee.settings.borderThickness=0.5f;
        List<Float> samples=new ArrayList<>();m.melee.settings.borderEffect=new HudColor(){public boolean animated(){return true;}public int at(float v){samples.add(v);return 0xff000000|(int)v;}};
        c.endpointAdjustment=100;render(m.melee,c,pointer(false,0,0));eq(List.of(160.0f,215.0f,158.0f,103.0f),samples,"chroma border samples full child including icon");
        List<Draw> text=c.draws.stream().filter(d->d.kind.equals("text")).toList();eq(text.get(1).x()+6.0f,text.get(2).x(),"row segments advance measured width, ignore native endpoint");
        List<Float> glyphs=new ArrayList<>();m.melee.settings.border=false;m.melee.settings.headingEffect=new HudColor(){public boolean animated(){return true;}public int at(float v){glyphs.add(v);return 0;}};c.draws.clear();render(m.melee,c,pointer(false,0,0));
        eq(glyphs.get(0)+106.0f,glyphs.get(1),"chroma per-glyph uses actual endpoint minus shadow one");check(c.draws.stream().filter(d->d.kind.equals("text")).allMatch(d->(d.color>>>24)>=4),"text minimum alpha4");
        m.health.position.enabled=true;m.health.position.anchor=Anchor.TOP_LEFT;m.health.scale(2);render(m.health,c,pointer(false,0,0));check(!render(m.health,c,pointer(true,55,55)).minimized(),"scaled icon opens");check(render(m.health,c,pointer(true,120,60)).minimized(),"unscaled panel hover width intentionally preserved");
        c.failIcon=true;try{render(m.health,c,pointer(false,0,0));throw new AssertionError("icon failure");}catch(IllegalStateException expected){eq(0,c.depth,"matrix restored after native failure");}
        PvpInfo fractional=new PvpInfo(new PvpStatistics(()->LocalDate.of(2026,12,4)));fractional.setEnabled(true);fractional.melee.position.enabled=true;
        fractional.melee.position.anchor=Anchor.TOP_LEFT;fractional.melee.position.x=-0.6f;fractional.melee.position.y=-0.6f;fractional.melee.position.positionGridFactor=3;
        PvpInfo.Layout rounded=render(fractional.melee,new Canvas(),pointer(true,(float)(4.0/3.0),2));
        eq((float)(4.0/3.0),rounded.placement().x(),"painter receives float cast of grid-rounded double");check(!rounded.minimized(),"hover retains double4/3 before painter cast, strict float boundary lies inside");
    }
    private static void evidence()throws Exception{check(Files.readString(Path.of("evidence/bytecode/C_04654.javap.txt")).contains("float 3.0f"),"local original panel padding");check(Files.readString(Path.of("evidence/resource-request.json")).contains("d918aa916f73305f327e35e7c4f8059e918e34c550c7f6756a8c8a7898b225f7"),"original icon digest");}
}
