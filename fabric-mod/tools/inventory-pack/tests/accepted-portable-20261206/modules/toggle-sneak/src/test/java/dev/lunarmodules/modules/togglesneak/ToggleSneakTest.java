package dev.lunarmodules.modules.togglesneak;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudRenderGate;
import dev.lunarmodules.core.HudSettings;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public final class ToggleSneakTest {
    private static int checks;
    private static final ToggleSneak.Key SPRINT=new ToggleSneak.Key("KEY_LCONTROL"),SNEAK=new ToggleSneak.Key("KEY_LSHIFT");
    private static final class Binding implements ToggleSneak.Binding {
        ToggleSneak.Key key;boolean down;final List<Boolean> writes=new ArrayList<>();
        Binding(ToggleSneak.Key key){this.key=key;}
        public ToggleSneak.Key key(){return key;}public boolean down(){return down;}
        public void setDown(boolean b){down=b;writes.add(b);}
    }
    private static final class Player implements ToggleSneak.Player {
        boolean flying,creative,mSneak,mJump,riding,sneaking,sprinting;float speed=0.07F;double motion=0.3;
        final List<Double> motions=new ArrayList<>();final List<Float> speeds=new ArrayList<>();
        public boolean flying(){return flying;}public boolean creativeMode(){return creative;}
        public float flySpeed(){return speed;}public void setFlySpeed(float f){speed=f;speeds.add(f);}
        public boolean movementSneaking(){return mSneak;}public boolean movementJumping(){return mJump;}
        public double motionY(){return motion;}public void setMotionY(double d){motion=d;motions.add(d);}
        public boolean riding(){return riding;}public boolean sneaking(){return sneaking;}public boolean sprinting(){return sprinting;}
    }
    private static final class Game implements ToggleSneak.Game {
        boolean world=true,replay,hypixel,spectator;ToggleSneak.Screen screen=ToggleSneak.Screen.NONE;
        final Binding sprint=new Binding(SPRINT),sneak=new Binding(SNEAK);Player player=new Player();
        final Set<ToggleSneak.Key> physical=new HashSet<>();
        public boolean worldPresent(){return world;}public boolean replayModActive(){return replay;}
        public ToggleSneak.Screen screen(){return screen;}public boolean hypixel(){return hypixel;}
        public boolean spectatorController(){return spectator;}public ToggleSneak.Binding sprint(){return sprint;}
        public ToggleSneak.Binding sneak(){return sneak;}public boolean physicalDown(ToggleSneak.Key k){return physical.contains(k);}
        public ToggleSneak.Player player(){return player;}
    }
    private record Draw(String kind,String text,float x,float y,float width,float height,int color){}
    private record Gradient(float x,float y,float width,float height,int tl,int tr,int br,int bl){}
    private static class Canvas implements ToggleSneakHud.Canvas {
        final List<Draw> commands=new ArrayList<>();int depth;boolean failIcon;
        final List<ToggleSneakHud.TextureQuad> quads=new ArrayList<>();boolean pipelinePredicate=true;
        final List<Gradient> gradients=new ArrayList<>();
        public float textWidth(String s){return s.length()*5.25F;}
        public float fontHeight(){return 9.0F;}
        public void push(float x,float y,float scale){depth++;commands.add(new Draw("push","",x,y,scale,0,0));}
        public void pop(){depth--;commands.add(new Draw("pop","",0,0,0,0,0));}
        public void fill(float x,float y,float w,float h,int color){commands.add(new Draw("fill","",x,y,w,h,color));}
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if(tl==tr&&tl==br&&tl==bl)fill(x,y,w,h,tl);
            else commands.add(new Draw("gradient","",x,y,w,h,tl));
        }
        public void text(String s,float x,float y,int color,boolean shadow){commands.add(new Draw("text",s,x,y,shadow?1:0,0,color));}
        @Override public float drawText(String s,float x,float y,int c,boolean shadow){text(s,x,y,c,shadow);return (float)Math.floor(x)+textWidth(s)+(shadow?1:0);}
        public double sourceTextureZ(){return 0.375;}
        public boolean sourceTexturePipelinePredicate(){return pipelinePredicate;}
        public void texturedQuad(ToggleSneakHud.TextureQuad quad){
            quads.add(quad);var a=quad.vertices().get(0);var opposite=quad.vertices().get(2);
            commands.add(new Draw("icon",quad.resource(),a.x(),a.y(),opposite.x()-a.x(),opposite.y()-a.y(),a.argb()));
            if(failIcon)throw new IllegalStateException("backend failure");
        }
    }
    private static final ToggleSneakHud.Translations TRANSLATIONS=(path,key,args)->{
        if(!path.equals("settings"))throw new AssertionError("wrong translation path");
        return key.equals("boost")?"boost "+args[0]+"x":key;
    };
    private static HudRenderGate.Frame frame(boolean preview){return new HudRenderGate.Frame(false,false,false,false,false,preview,false,false,false,true);}
    private static ToggleSneak module(AtomicLong clock,boolean deferred){return new ToggleSneak(new ToggleSneak.Version(deferred),clock::get);}
    private static ToggleSneak.Settings options(boolean sprint,boolean sneak,boolean container,boolean boost,int amount){
        return new ToggleSneak.Settings(sprint,false,ToggleSneak.Key.NONE,sneak,false,ToggleSneak.Key.NONE,container,boost,amount,true);
    }
    private static ToggleSneakHud.Settings hudOptions(boolean icon,boolean riding,boolean descending){return new ToggleSneakHud.Settings(icon,"","","",riding,descending);}
    private static void check(boolean b,String m){checks++;if(!b)throw new AssertionError(m);}
    private static void eq(Object a,Object b,String m){check(a.equals(b),m+": "+a+" != "+b);}
    private static void bits(float a,float b,String m){check(Float.floatToIntBits(a)==Float.floatToIntBits(b),m+": "+a+" != "+b);}
    private static boolean tap(ToggleSneak m,Game g,AtomicLong clock,ToggleSneak.Key key,long at,long duration){
        clock.set(at);check(!m.onKeyboard(g,ToggleSneak.Action.DOWN,key),"DOWN does not cancel");clock.set(at+duration);return m.onKeyboard(g,ToggleSneak.Action.UP,key);
    }
    public static void main(String[] args)throws Exception{
        Locale.setDefault(Locale.US); // deterministic fixture; runtime constructor still uses actual default locale
        var f=new Properties();try(var in=Files.newInputStream(Path.of("evidence/fixtures.properties"))){f.load(in);}
        var clock=new AtomicLong(10000);var m=module(clock,false);var g=new Game();
        check(m.enabled()&&m.hud().hudSettings().enabled,"parent and child super(true)");eq(m.settings(),ToggleSneak.Settings.defaults(),"source settings");
        check(!m.state().sprintToggled()&&!m.state().sneakToggled(),"no guessed constructor call to m15329");
        check(m.eventOwners().size()==4&&module(clock,true).eventOwners().size()==5,"exact deferred-version registration");
        m.updateSettings(options(true,true,false,true,4));
        check(tap(m,g,clock,SNEAK,10000,Long.parseLong(f.getProperty("sneak.release.maxMillis"))),"sneak <=200 inclusive");
        check(m.state().sneakToggled()&&g.sneak.down,"immediate sneak toggle");
        check(!tap(m,g,clock,SNEAK,20000,201),"sneak >200 held does not toggle");
        check(tap(m,g,clock,SPRINT,30000,400),"sprint <=400 inclusive");check(m.state().sprintToggled()&&!m.state().sprintHeld(),"UP clears held flag");
        check(!tap(m,g,clock,SPRINT,40000,401),"sprint >400 held does not toggle");
        g.player.flying=true;check(!tap(m,g,clock,SNEAK,50000,1),"no in-flight toggle");g.player.flying=false;
        var state=m.state();g.replay=true;clock.set(60000);m.onKeyboard(g,ToggleSneak.Action.DOWN,SPRINT);eq(m.state(),state,"replay returns before state reset");g.replay=false;
        g.world=false;m.onKeyboard(g,ToggleSneak.Action.UP,SNEAK);eq(m.state(),state,"no-world early return");g.world=true;
        g.screen=ToggleSneak.Screen.OTHER;m.updateSettings(options(true,true,true,true,4));
        check(m.onKeyboard(g,ToggleSneak.Action.DOWN,SNEAK),"container latched sneak key cancellation");
        check(m.state().sneakPressedAt()==0&&m.state().sprintPressedAt()==0&&!m.state().sprintHeld(),"screen resets timers and held state");
        g.hypixel=true;check(!m.onKeyboard(g,ToggleSneak.Action.UP,SNEAK),"Hypixel blocks container cancellation");
        m.onC04420(g,ToggleSneak.Screen.OTHER);check(!g.sneak.down,"screen clears forbidden sneak");
        m.onC04420(g,ToggleSneak.Screen.SOURCE_C00517);check(g.sneak.down,"source C00517 screen exemption");
        g.hypixel=false;m.onC04420(g,ToggleSneak.Screen.OTHER);check(g.sneak.down,"allowed container retains sneak");g.screen=ToggleSneak.Screen.NONE;
        var deferred=module(clock,true);var dg=new Game();deferred.updateSettings(options(false,false,false,true,4));deferred.onC04508(dg);
        check(dg.sprint.writes.equals(List.of(false))&&dg.sneak.writes.equals(List.of(false)),"deferred initial callback writes regardless of flags");
        deferred.updateSettings(options(true,true,false,true,4));check(tap(deferred,dg,clock,SPRINT,70000,1),"deferred tap accepted");
        check(!dg.sprint.down&&!deferred.state().sprintStateApplied(),"deferred input only invalidates latch");deferred.onC04508(dg);check(dg.sprint.down,"deferred callback applies state");
        int writes=dg.sprint.writes.size();deferred.onC04508(dg);check(dg.sprint.writes.size()==writes,"deferred apply once per invalidation");
        var mouse=module(clock,false);var mg=new Game();var mouseKey=new ToggleSneak.Key("KEY_MOUSE1");
        mouse.updateSettings(new ToggleSneak.Settings(true,true,mouseKey,false,false,ToggleSneak.Key.NONE,false,true,4,true));
        clock.set(80000);mouse.onMouse(mg,ToggleSneak.Action.DOWN,0);clock.set(80001);check(mouse.onMouse(mg,ToggleSneak.Action.UP,0),"mouse button+1 mapping");
        check(!mouse.onMouse(mg,ToggleSneak.Action.DOWN,-1),"mouse -1 ignored");
        var same=module(clock,false);var sg=new Game();same.updateSettings(new ToggleSneak.Settings(true,true,SNEAK,true,false,ToggleSneak.Key.NONE,false,true,4,true));
        check(tap(same,sg,clock,SNEAK,90000,1)&&same.state().sneakToggled()&&!same.state().sprintToggled(),"sneak branch priority when bindings coincide");
        var fly=module(clock,false);var fg=new Game();fg.player.flying=true;fg.player.creative=true;fg.player.mSneak=true;fg.player.mJump=true;fg.physical.add(SPRINT);
        fly.onC04564(fg);bits(fg.player.speed,0.05F*4,"exact float fly speed");
        check(Double.doubleToLongBits(fg.player.motions.get(0))==Double.doubleToLongBits(0.3-0.15*4),"descending double operand order");
        check(Double.doubleToLongBits(fg.player.motion)==Double.doubleToLongBits((0.3-0.15*4)+0.15*4),"descending then jumping writes");
        bits(fly.state().originalFlySpeed(),0.07F,"cache original speed once");
        fly.updateSettings(options(true,false,false,false,4));fly.onC04564(fg);bits(fg.player.speed,0.2F,"disabling option while held does not restore");
        fly.setEnabled(false);var preserved=fly.state();fly.onC04564(fg);eq(fly.state(),preserved,"source disable has no cleanup/reset");
        fly.setEnabled(true);fg.physical.clear();fly.onC04564(fg);bits(fg.player.speed,0.07F,"physical release restores cached speed");check(fly.state().originalFlySpeed()==null,"cache cleared after restore");
        fly.updateSettings(options(true,false,false,true,8));fg.player.creative=false;fg.spectator=true;fg.physical.add(SPRINT);fly.onC04564(fg);bits(fg.player.speed,0.4F,"spectator path and max multiplier");
        fly.initializeSprintToggleFromOption();fg.player.flying=false;fg.sprint.down=false;fly.onC04564(fg);check(fg.sprint.down&&!fly.state().wasFlying(),"flight exit reapplies sprint latch");bits(fg.player.speed,0.07F,"flight exit restores speed");
        fg.spectator=false;fg.player.flying=true;fly.onC04564(fg);check(fly.state().originalFlySpeed()==null,"survival flying does not boost");
        var vanillaOverride=module(clock,false);var vg=new Game();vg.player.flying=true;vg.player.creative=true;vg.physical.add(mouseKey);vanillaOverride.updateSettings(new ToggleSneak.Settings(true,true,mouseKey,false,false,ToggleSneak.Key.NONE,false,true,4,true));vanillaOverride.onC04564(vg);check(vg.player.speeds.isEmpty(),"boost uses vanilla sprint key, not override");
        var hm=module(clock,false);var hg=new Game();var h=hm.hud();
        check(h.hudSettings().x==10&&h.hudSettings().y==10&&h.hudSettings().anchor==Anchor.TOP_RIGHT&&!h.hudSettings().background,"HUD constructor offsets/anchor/background");
        eq(h.text(hg,false,TRANSLATIONS),"","idle HUD hidden");eq(h.text(hg,true,TRANSLATIONS),"Sprinting","preview literal");hg.player=null;eq(h.text(hg,true,TRANSLATIONS),"Sprinting","no-player preview");eq(h.text(hg,false,TRANSLATIONS),"","no-player live");hg.player=new Player();
        hg.sprint.down=true;hg.physical.add(SPRINT);eq(h.text(hg,false,TRANSLATIONS),"sprinting (held)","held sprint HUD");hg.physical.clear();eq(h.text(hg,false,TRANSLATIONS),"sprinting (toggled)","toggled sprint HUD");
        hm.updateSettings(options(false,false,false,true,4));eq(h.text(hg,false,TRANSLATIONS),"sprinting (vanilla)","option-disabled vanilla HUD");hg.sprint.down=false;hg.player.sprinting=true;eq(h.text(hg,false,TRANSLATIONS),"sprinting (vanilla)","native vanilla sprint fallback");
        hg.player.sprinting=false;hg.player.flying=true;hg.physical.add(SPRINT);eq(h.text(hg,false,TRANSLATIONS),"flying (boost 4.00x)","DecimalFormat #.00 boost partition");
        hg.sneak.down=true;eq(h.text(hg,false,TRANSLATIONS),"flying descending","descending replaces string and omits boost args");h.updateSettings(hudOptions(false,true,false));eq(h.text(hg,false,TRANSLATIONS),"flying","descending hidden uses base");
        h.updateSettings(hudOptions(false,true,true));hg.player.flying=false;hg.player.riding=true;eq(h.text(hg,false,TRANSLATIONS),"riding dismounting","riding status replaces fly status");
        h.updateSettings(hudOptions(false,false,true));hg.physical.add(SNEAK);eq(h.text(hg,false,TRANSLATIONS),"sneaking (held)","riding label hidden changes dismounting branch");
        h.updateSettings(new ToggleSneakHud.Settings(false,"  fast  ","","",true,true));hg.player.riding=false;hg.sneak.down=false;hg.sprint.down=true;hg.physical.clear();eq(h.text(hg,false,TRANSLATIONS),"  fast   (vanilla)","custom text retains original whitespace");
        h.updateSettings(hudOptions(true,true,true));eq(h.text(hg,false,TRANSLATIONS),"vanilla","icon status remapping");hg.player.flying=true;hg.physical.add(SPRINT);eq(h.text(hg,false,TRANSLATIONS),"vanilla","icon boost remaps to vanilla");
        h.hudSettings().background=true;hg.sneak.down=true;eq(h.text(hg,false,TRANSLATIONS),"descending","background omits partitions and base");
        geometry(clock);configuration(clock);
        var save=m.saveOptions();var clone=module(clock,false);clone.loadOptions(save);eq(clone.settings(),m.settings(),"module sparse config roundtrip");
        clone.overrideSettings(options(false,false,false,false,2));clone.resetOptions();eq(clone.settings(),ToggleSneak.Settings.defaults(),"reset raw options");check(!clone.effectiveSettings().toggleSprint(),"effective override survives reset");clone.overrideSettings(null);
        var oldState=m.state();m.resetOptions();eq(m.state(),oldState,"reset doesn't clear runtime latches");
        var repeated=module(clock,false);var rg=new Game();clock.set(0);
        check(repeated.onKeyboard(rg,ToggleSneak.Action.UP,SPRINT),"zero initial timestamp can toggle on early UP without DOWN");
        check(repeated.onKeyboard(rg,ToggleSneak.Action.UP,SPRINT)&&!repeated.state().sprintToggled(),"source keeps timestamp: repeated UP toggles again");
        clock.set(-1);check(repeated.onKeyboard(rg,ToggleSneak.Action.UP,SPRINT),"negative elapsed time is not normalized");
        var german=new ToggleSneakHud(module(clock,false),Locale.GERMANY);var gg=new Game();gg.player.flying=true;gg.physical.add(SPRINT);
        eq(german.text(gg,false,TRANSLATIONS),"flying (boost 4,00x)","runtime DecimalFormat preserves selected locale");
        clone.loadOptions(Map.of("flyBoostAmount",7));clone.loadOptions(Map.of("flyBoostAmount",9,"toggleSprint","wrong"));
        check(clone.settings().flyBoostAmount()==7&&clone.loadErrors().size()==2,"invalid settings retain prior values and report source codec errors");
        String javap=Files.readString(Path.of("evidence/javap/ToggleSneak.txt"));check(javap.contains("long 200l")&&javap.contains("long 400l")&&javap.contains("double 0.15d"),"original static bytecode fixture evidence");
        System.out.println("ToggleSneakTest PASS: "+checks+" checks; key/state/flight/HUD/geometry/gate/config paths; no native execution");
    }
    private static void geometry(AtomicLong clock){
        var m=module(clock,false);var g=new Game();var h=m.hud();var c=new Canvas();HudSettings s=h.hudSettings();
        g.sprint.down=true;s.brackets=false;s.scale=1.25F;s.anchor=Anchor.BOTTOM_RIGHT;
        var first=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);check(first!=null,"scalar render");
        bits(first.placement().x(),(float)(321/1.25-0-2)+10/1.25F,"first frame old zero width anchor");
        bits(first.placement().y(),(float)(241/1.25-0-2)+10/1.25F,"first frame old zero height anchor");
        check(c.commands.get(0).kind.equals("push")&&c.commands.get(0).x==0&&c.commands.get(0).y==0&&c.commands.get(0).width==1.25F,"shared scale-only absolute dispatcher");
        float priorWidth=first.placement().width();h.updateSettings(hudOptions(true,true,true));c.commands.clear();
        var icon=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);
        bits(icon.placement().x(),(float)(321/1.25-priorWidth-2)+10/1.25F,"scalar to icon keeps previous dimensions");
        bits(icon.placement().height(),33.0F,"font9 plus24 icon height");
        Draw image=c.commands.stream().filter(d->d.kind.equals("icon")).findFirst().orElseThrow();
        Draw text=c.commands.stream().filter(d->d.kind.equals("text")).findFirst().orElseThrow();
        float measured=c.textWidth("toggled");float sourceX=icon.placement().x()+icon.placement().width()/2.0F-measured/2.0F;
        float sourceY=icon.placement().y()+(33.0F/1.88F-9.0F/2.0F+0.5F);
        bits(image.x,sourceX+measured/2.0F-12.0F,"source icon X arithmetic");bits(image.y,sourceY-12.0F,"icon Y offset");
        bits(text.x,sourceX,"absolute text X");bits(text.y,sourceY+12.0F,"icon text +12");check(image.width==24&&image.height==24&&image.text.equals(ToggleSneakHud.SPRINT_ICON),"original texture and 24 square");
        var quad=c.quads.get(0);check(quad.vertices().size()==4&&quad.vertices().stream().allMatch(v->v.z()==0.375&&v.argb()==-1),"portable source mesh and global Z input");
        check(quad.vertices().get(0).u()==0&&quad.vertices().get(0).v()==0&&quad.vertices().get(1).u()==0&&quad.vertices().get(1).v()==1
                &&quad.vertices().get(2).u()==1&&quad.vertices().get(2).v()==1&&quad.vertices().get(3).u()==1&&quad.vertices().get(3).v()==0,"exact UV order TL BL BR TR");
        check(quad.pass().pipeline()==ToggleSneakHud.TexturePipeline.SOURCE_C00372_F00801&&quad.pass().smoothShading()&&quad.pass().bufferSize()==256
                &&quad.pass().drawMode().equals("BATCHED")&&quad.pass().blendState().equals("C_00285.f_00647"),"source pipeline/state identity");
        eq(quad.pass().depthTest(),"NO_DEPTH_TEST","source texture depth state");
        eq(quad.pass().blendFactors(),List.of("SRC_ALPHA","ONE_MINUS_SRC_ALPHA","ONE","ONE_MINUS_SRC_ALPHA"),"source separate alpha blend factors");
        check(quad.pass().uniforms().size()==3&&quad.pass().uniforms().get(2).equals("ColorModulator:VEC4"),"source inherited uniforms");
        c.pipelinePredicate=false;h.render(c,g,TRANSLATIONS,frame(false),true,321,241);check(c.quads.get(c.quads.size()-1).pass().pipeline()==ToggleSneakHud.TexturePipeline.SOURCE_C00372_F00812,"opaque version predicate other pipeline branch");
        g.player.sneaking=true;c.commands.clear();h.render(c,g,TRANSLATIONS,frame(false),true,321,241);check(c.commands.stream().anyMatch(d->d.kind.equals("icon")&&d.text.equals(ToggleSneakHud.SNEAK_ICON)),"asset uses native player sneaking");
        s.background=true;s.border=true;s.borderThickness=0.5F;h.setBackgroundSize(70,20);c.commands.clear();var resized=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);
        bits(resized.placement().x(),(float)(321/1.25-70-2)+10/1.25F,"size callback publishes width before anchor");
        bits(resized.placement().y(),(float)(241/1.25-20-2)+10/1.25F,"callback publishes raw height before icon adds24");bits(resized.placement().height(),44,"fixed20 plus24");
        check(c.commands.get(1).kind.equals("fill")&&c.commands.get(2).kind.equals("fill")&&c.commands.get(6).kind.equals("icon"),"background border icon text order");
        Draw border=c.commands.get(2);bits(border.x,resized.placement().x()-1.0F,"outward 2*thickness");bits(border.width,72,"border expansion");
        h.updateSettings(hudOptions(false,true,true));c.commands.clear();var normal=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);
        bits(normal.placement().y(),(float)(241/1.25-44-2)+10/1.25F,"icon to scalar retains icon previous height");bits(normal.placement().height(),20,"normal height restored");check(c.commands.stream().noneMatch(d->d.kind.equals("icon")),"no stale icon draw");
        g.player.flying=true;g.sneak.down=true;h.updateSettings(hudOptions(true,true,true));c.commands.clear();var descending=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);
        bits(descending.placement().width(),c.textWidth("descending")+8.0F,"descending forces dynamic width even static option true");
        s.border=false;s.background=false;s.brackets=true;g.sneak.down=false;g.player.flying=false;s.bracketColor=0x11223344;s.textColor=0x55667788;c.commands.clear();h.render(c,g,TRANSLATIONS,frame(false),true,321,241);
        List<Draw> segments=c.commands.stream().filter(d->d.kind.equals("text")).toList();check(segments.size()==3&&segments.get(0).text.equals("[")&&segments.get(2).text.equals("]"),"source bracket segmentation");
        bits(segments.get(1).x,(float)Math.floor(segments.get(0).x)+c.textWidth("["),"font endpoint and shadow -1");
        check(segments.get(0).color==0x11223344&&segments.get(1).color==0x55667788,"bracket/text colors");
        s.background=true;s.border=true;s.brackets=false;List<Float> samples=new ArrayList<>();
        HudColor effect=new HudColor(){public boolean animated(){return true;}public int at(float point){samples.add(point);return 0xFF000000|((int)(point*13.0F)&0xFFFFFF);}};
        s.backgroundColorEffect=effect;s.borderColorEffect=effect;c.commands.clear();c.gradients.clear();
        var chroma=h.render(c,g,TRANSLATIONS,frame(false),true,321,241);float cx=chroma.placement().x(),cy=chroma.placement().y(),cw=chroma.placement().width(),ch=chroma.placement().height();
        check(samples.size()==6&&c.gradients.size()==5,"specialized background and four gradient border passes");
        bits(samples.get(0),(cx+cw)+cy,"source first background sample x+w+y");bits(samples.get(1),cx+(cy+cw),"source second background sample x+y+w, deliberately width again");
        float x0=cx-s.borderThickness,y0=cy-s.borderThickness,x1=cx+cw+s.borderThickness,y1=cy+ch+s.borderThickness;
        bits(samples.get(2),x0+y1,"animated border sample bottom-left first");bits(samples.get(3),x1+y1,"animated border sample bottom-right second");
        bits(samples.get(4),x1+y0,"animated border sample top-right third");bits(samples.get(5),x0+y0,"animated border sample top-left fourth");
        s.backgroundColorEffect=null;s.borderColorEffect=null;s.background=false;s.border=false;s.brackets=true;
        var debug=new HudRenderGate.Frame(false,true,false,false,false,false,false,false,false,true);
        check(h.render(c,g,TRANSLATIONS,debug,true,321,241)==null,"F3 gate");
        var replay=new HudRenderGate.Frame(false,false,false,false,false,false,false,true,false,true);
        check(h.render(c,g,TRANSLATIONS,replay,true,321,241)==null,"source metadata has no rewind HUD opt-in");
        var phase=new HudRenderGate.Frame(false,false,false,false,false,false,false,false,true,false);
        check(h.render(c,g,TRANSLATIONS,phase,true,321,241)==null,"ordinary phase filtering");
        check(h.render(c,g,TRANSLATIONS,frame(false),false,321,241)==null,"dynamic child visibility");check(h.render(c,g,TRANSLATIONS,frame(true),false,321,241)!=null,"preview bypasses dynamic visibility");
        c.failIcon=true;boolean threw=false;try{h.render(c,g,TRANSLATIONS,frame(false),true,321,241);}catch(IllegalStateException e){threw=true;}check(threw&&c.depth==0,"matrix pop on backend failure");
        m.setEnabled(false);check(h.render(c,g,TRANSLATIONS,frame(true),true,321,241)==null,"preview still obeys module enabled");
        var fresh=module(clock,false);fresh.hud().updateSettings(hudOptions(true,true,true));HudCanvas unsupported=new HudCanvas(){
            public float textWidth(String s){return 1;}public float fontHeight(){return 9;}public void push(float x,float y,float s){}public void pop(){}
            public void fill(float x,float y,float w,float h,int color){}public void text(String s,float x,float y,int color,boolean shadow){}
        };
        boolean unavailable=false;try{fresh.hud().render(unsupported,g,TRANSLATIONS,frame(true),true,321,241);}catch(UnsupportedOperationException e){unavailable=true;}check(unavailable,"required icon backend fails explicitly");
    }
    private static void configuration(AtomicLong clock){
        var m=module(clock,false);var h=m.hud();check(h.saveOptions().isEmpty()&&h.configuration().saveOptions().isEmpty(),"default child and common config elision");
        h.loadOptions(Map.of("iconMode",true,"sprintingText","Sprint","showRidingText",false));var copy=module(clock,false).hud();copy.loadOptions(h.saveOptions());eq(copy.settings(),h.settings(),"child options roundtrip");
        h.configuration().setScaleNormalization(2.0F);h.configuration().setScaleOption(1.5F);bits(h.hudSettings().scale,0.75F,"raw scale / source normalization");
        h.configuration().loadOptions(Map.of("scale",1.5F,"background",true,"backgroundWidth",80,"backgroundHeight",22,"border",true,"borderThickness",3.0F,
                "textColor",Map.of("value",0x80FF0000,"chroma",true,"chromaSpeed",100,"chromaType","shift")));
        var saved=h.configuration().saveOptions();copy.configuration().setScaleNormalization(2);copy.configuration().loadOptions(saved);eq(copy.configuration().saveOptions(),saved,"full scalar options/color children roundtrip");
        check(h.hudSettings().backgroundSizeRevision()==2,"both native dimension callbacks published");
        boolean context=false;try{h.hudSettings().textColorEffect.at(0);}catch(IllegalStateException e){context=true;}check(context,"chroma requires actual source clock");
        h.configuration().colorContext(321,241,()->0L);check(h.hudSettings().textColorEffect.at(0)==0x80FF0000,"native/replay clock input with shared chroma algorithm");
        h.loadPosition(Map.of());check(h.hudSettings().x==0&&h.hudSettings().y==0,"missing position defaults0 unlike constructor");h.resetOffsets();check(h.hudSettings().x==10&&h.hudSettings().y==10,"offset reset10");
        eq(h.properties().get("x"),20.0F,"export properties x*2");eq(h.savePosition().get("x"),10.0F,"saved raw x");
        h.configuration().resetOptions();check(h.configuration().saveOptions().isEmpty(),"common config reset");h.resetOptions();check(h.saveOptions().isEmpty(),"child config reset");
        h.configuration().loadOptions(Map.of("background",true,"staticBackgroundWidth",false,"backgroundWidth",60));
        check(h.configuration().uiOptions().stream().anyMatch(o->o.id().equals("staticBackgroundWidth")&&!o.hidden()),"function width policy leaves source UI checkbox visible");
        check(h.configuration().uiOptions().stream().anyMatch(o->o.id().equals("backgroundWidth")&&o.hidden()),"width slider still follows raw checkbox");
        h.configuration().loadOptions(Map.of("backgroundWidth",81,"scale",0.1F,"borderThickness",4.0F));
        check(h.hudSettings().backgroundWidth==60&&h.configuration().rawScale()==1.0F&&h.hudSettings().borderThickness==0.5F&&h.configuration().loadErrors().size()==3,"bad common option ranges retain previous values");
        h.loadOptions(Map.of("sprintingText","saved"));h.loadOptions(Map.of("sprintingText",123));eq(h.settings().sprintingText(),"saved","string codec failure retains custom text");check(h.loadErrors().size()==1,"string load error exposed");
    }
}
