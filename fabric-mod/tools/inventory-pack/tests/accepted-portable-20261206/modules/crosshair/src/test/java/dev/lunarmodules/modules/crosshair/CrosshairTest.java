package dev.lunarmodules.modules.crosshair;

import dev.lunarmodules.api.HudCanvas;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CrosshairTest {
    private static int assertions;
    private static void check(boolean condition,String label){assertions++;if(!condition)throw new AssertionError(label);}
    private static void equal(Object a,Object b,String label){check(a.equals(b),label+": "+a+" != "+b);}
    private static final class Canvas implements HudCanvas {
        float x,y,scale;int depth;
        public float textWidth(String value){return value.length()*6;}
        public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){this.x=x;this.y=y;this.scale=scale;depth++;}
        public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){throw new AssertionError("bitmap approximated with rectangle");}
        public void text(String value,float x,float y,int color,boolean shadow){throw new AssertionError("crosshair text");}
    }
    private record Draw(String name,float x,float y,float w,float h,int color,Crosshair.Blend blend){}
    private static final class Textures implements Crosshair.TextureServices {
        List<String> upload=new ArrayList<>(),deleted=new ArrayList<>();List<Draw> draw=new ArrayList<>();
        List<Runnable> workers=new ArrayList<>(),render=new ArrayList<>();
        public void upload(String name,BufferedImage pixels){upload.add(name+":"+pixels.getWidth());}
        public void delete(String name){deleted.add(name);}
        public void draw(HudCanvas c,String name,float x,float y,float w,float h,int color,Crosshair.Blend blend){draw.add(new Draw(name,x,y,w,h,color,blend));}
        public void worker(Runnable work){workers.add(work);}
        public void renderThread(Runnable work){render.add(work);}
        void complete(){List.copyOf(workers).forEach(Runnable::run);workers.clear();List.copyOf(render).forEach(Runnable::run);render.clear();}
    }
    private static Crosshair.Player player(float health,int ticks,int version,float swing){
        return new Crosshair.Player(true,false,true,health,false,true,false,ticks,72000,version,swing);
    }
    private static Crosshair.Frame frame(long now,Crosshair.Player player){return new Crosshair.Frame(801,601,2,now,
        new Crosshair.Visibility(false,false,false,false,false,0,false),player,Crosshair.Target.none());}
    private static int pixels(BufferedImage image){int count=0;for(int x=0;x<image.getWidth();x++)for(int y=0;y<image.getHeight();y++)if(image.getRGB(x,y)!=0)count++;return count;}
    /** Crosshair.m_16230 center; C_03158.m_16188..91 quad, scale and backing offsets. */
    private static void spacingAudit() {
        Canvas c=new Canvas();Textures t=new Textures();Crosshair m=new Crosshair(t);m.enabled=true;
        Crosshair.Child child=m.child(Crosshair.State.NORMAL);
        child.settings.crosshairOutline=true;
        Crosshair.Frame even=new Crosshair.Frame(800,600,2,1000,frame(0,player(20,0,6,0)).visibility(),player(20,0,6,0),Crosshair.Target.none());
        m.render(c,even);t.complete();t.draw.clear();m.render(c,even);
        equal(c.x,400f,"even viewport center x without HUD edge inset");equal(c.y,300f,"even viewport center y");
        equal(t.draw.get(0),new Draw("lunar:custom_crosshair_crosshair_normal",-18,-18,37,37,-1,Crosshair.Blend.VANILLA_INVERT),"main floor18/ceil19 quad");
        equal(t.draw.get(1),new Draw("lunar:custom_crosshair_crosshair_normal_outline",-19,-19,39,39,-2013265920,Crosshair.Blend.NORMAL),"outline extends one unit on each side");
        equal(c.x+c.scale*t.draw.get(0).x(),382f,"main left screen edge");
        equal(c.x+c.scale*(t.draw.get(0).x()+t.draw.get(0).w()),419f,"main right is19 beyond center");
        child.settings.crosshairOutline=false;child.settings.customScale=true;
        for(Crosshair.Scale scale:Crosshair.Scale.values()) {
            child.settings.crosshairScale=scale;t.draw.clear();m.render(c,frame(1001,player(20,0,6,0)));
            equal(c.scale,scale.scale/2f,"custom scale over GUI scale "+scale);
            check(Math.abs(c.x*c.scale-401)<.0001f&&Math.abs(c.y*c.scale-301)<.0001f,"custom scale keeps rounded center "+scale);
            equal(child.scale(even,true),scale.scale/2f,"preview custom scale divided by2 "+scale);
        }
        child.settings.customScale=false;
        Crosshair.Frame gui3=new Crosshair.Frame(800,600,3,1002,even.visibility(),even.player(),even.target());
        equal(child.scale(gui3,false),1f,"ordinary scale ignores GUI ratio unless custom");
        equal(child.scale(gui3,true),1.5f,"preview GUI scale divided by2");
        child.render(c,gui3,17.25f,31.5f,true);
        equal(c.x*c.scale,17.25f,"preview source x remains fixed under scale");equal(c.y*c.scale,31.5f,"preview source y remains fixed under scale");
        child.settings.crosshairDot=false;child.settings.crosshairThickness=2;
        child.settings.crosshairWidth=2;child.settings.crosshairHeight=1;child.settings.crosshairGap=1;
        BufferedImage image=child.image();
        equal(pixels(image),108,"two6x6 horizontal and two3x6 vertical arms");
        check(image.getRGB(44,53)==-1&&image.getRGB(49,58)==-1,"negative arm floor2/gap3 bounds");
        check(image.getRGB(62,53)==-1&&image.getRGB(67,58)==-1,"positive arm ceil3/gap3 bounds");
        check(image.getRGB(43,53)==0&&image.getRGB(50,53)==0&&image.getRGB(61,53)==0&&image.getRGB(68,53)==0,"horizontal arm edge clipping");
        check(image.getRGB(53,47)==-1&&image.getRGB(58,49)==-1&&image.getRGB(53,62)==-1&&image.getRGB(58,64)==-1,"vertical arm bounds");
        m.close();equal(c.depth,0,"spacing audit balances transforms");
    }
    public static void main(String[] args) {
        equal(CrosshairBitmap.PRESETS.size(),14,"preset count");
        for(String preset:CrosshairBitmap.PRESETS){boolean[] bitmap=CrosshairBitmap.decode(preset);check(bitmap.length==1369,"37² decode");
            check(Arrays.equals(bitmap,CrosshairBitmap.decode(CrosshairBitmap.encode(bitmap))),"preset codec round trip "+preset);}
        boolean[] empty=new boolean[1369];equal(CrosshairBitmap.encode(empty),"LCCH-1-AA","empty code");
        empty[18+18*37]=true;equal(CrosshairBitmap.encode(empty),"LCCH-1-AQ","center low bit");
        boolean[] banned=CrosshairBitmap.decode(CrosshairBitmap.BANNED.get(0));check(CrosshairBitmap.banned(banned),"banned match");
        for(int i=0;i<3;i++)banned[i]=!banned[i];check(CrosshairBitmap.banned(banned),"three differences permitted");
        banned[3]=!banned[3];check(!CrosshairBitmap.banned(banned),"four differences rejected");
        check(CrosshairBitmap.decode("WRONG-1-AA")==null,"prefix reject");check(CrosshairBitmap.decode("LCCH-x-AA")==null,"numeric reject");
        boolean bad=false;try{CrosshairBitmap.decode("LCCH-1-!");}catch(IllegalArgumentException expected){bad=true;}check(bad,"original Base64 exception");
        Textures textures=new Textures();Canvas canvas=new Canvas();Crosshair module=new Crosshair(textures);
        Crosshair.Child normal=module.child(Crosshair.State.NORMAL);
        check(!module.enabled&&normal.settings.enabled&&!module.child(Crosshair.State.ENEMY).settings.enabled,"enable defaults");
        BufferedImage image=normal.image();equal(image.getWidth(),111,"simple backing resolution");equal(pixels(image),153,"four 12x3 arms plus 3x3 dot");
        check(image.getRGB(54,54)==-1&&image.getRGB(56,56)==-1,"center dot bounds");
        normal.settings.crosshairWidth=0;normal.settings.crosshairHeight=0;normal.settings.dotSize=1;
        equal(pixels(normal.image()),1,"dot size one special");
        normal.settings.dotSize=2;equal(pixels(normal.image()),4,"even dot");
        normal.settings.crosshairMode=Crosshair.Mode.CUSTOM;normal.bitmap(empty,0);equal(pixels(normal.image()),1,"custom bitmap");
        normal.settings.crosshairOutline=true;BufferedImage outline=normal.outlineImage();equal(outline.getWidth(),975,"39x25 outline");
        equal(outline.getRGB(487,487),0,"outline subtract center");check(pixels(outline)>0,"outline has actual pixels");
        normal.settings.crosshairMode=Crosshair.Mode.SIMPLE;normal.settings.crosshairWidth=4;normal.settings.crosshairHeight=4;normal.settings.dotSize=3;
        module.enabled=true;normal.settings.crosshairOutline=false;normal.reload(1000);
        check(module.render(canvas,frame(1000,player(20,0,6,0))),"normal render");
        equal(canvas.x,401f,"odd width rounding");equal(canvas.y,301f,"odd height rounding");
        equal(textures.draw.get(0).blend(),Crosshair.Blend.VANILLA_INVERT,"vanilla blend");
        equal(textures.draw.get(0).w(),37f,"main quad width");
        normal.settings.healthColorShift=true;normal.settings.healthShiftThreshold=5;
        textures.draw.clear();module.render(canvas,frame(1001,player(5,0,6,0)));equal(textures.draw.get(0).blend(),Crosshair.Blend.VANILLA_INVERT,"health equal threshold");
        textures.draw.clear();module.render(canvas,frame(1001,player(4.999f,0,6,0)));equal(textures.draw.get(0).color(),-65536,"health strict less");
        normal.settings.customScale=true;normal.settings.crosshairScale=Crosshair.Scale.LARGE;
        normal.settings.crosshairDynamicBow=true;normal.settings.crosshairDynamicAttack=true;
        equal(normal.scale(frame(0,player(20,10,6,.25f)),false),2.75f,"new bow plus attack");
        equal(normal.scale(frame(0,player(20,71990,5,0)),false),2f,"old bow subtracts max duration");
        textures.draw.clear();module.render(canvas,frame(1002,player(20,10,6,.25f)));
        equal(canvas.x*canvas.scale,401f,"dynamic scale keeps screen center");
        module.child(Crosshair.State.ENEMY).settings.enabled=true;module.child(Crosshair.State.FRIENDLY).settings.enabled=true;
        equal(module.select(new Crosshair.Target(Crosshair.TargetKind.PLAYER,true,true,false)),Crosshair.State.FRIENDLY,"friend overrides invisibility");
        equal(module.select(new Crosshair.Target(Crosshair.TargetKind.PLAYER,false,true,false)),Crosshair.State.NORMAL,"invisible player not enemy");
        equal(module.select(new Crosshair.Target(Crosshair.TargetKind.PLAYER,false,false,false)),Crosshair.State.ENEMY,"visible player enemy");
        equal(module.select(new Crosshair.Target(Crosshair.TargetKind.LIVING,false,true,true)),Crosshair.State.ENEMY,"hostile mob ignores invisibility");
        equal(module.select(new Crosshair.Target(Crosshair.TargetKind.LIVING,false,false,false)),Crosshair.State.FRIENDLY,"passive mob");
        check(!module.visible(new Crosshair.Visibility(true,false,false,false,false,0,false)),"HUD cache gate");
        check(!module.visible(new Crosshair.Visibility(false,true,true,false,false,0,false)),"replay entity hidden");
        check(!module.visible(new Crosshair.Visibility(false,false,false,true,false,0,false)),"screen gate");
        check(module.visible(new Crosshair.Visibility(false,false,true,true,true,0,false)),"replay bypasses screen/hud gates");
        check(!module.visible(new Crosshair.Visibility(false,false,false,false,false,1,false)),"F5 hidden");
        check(module.visible(new Crosshair.Visibility(false,false,false,false,false,1,true)),"show in F5");
        normal.settings.visibleInSpectator=false;
        Crosshair.Player spectator=new Crosshair.Player(true,true,true,20,false,false,false,0,0,6,0);
        check(!module.render(canvas,frame(1003,spectator)),"spectator option");normal.settings.visibleInSpectator=true;
        // Generate once, then check the delayed reload on an already uploaded outline.
        normal.settings.crosshairOutline=true;normal.reload(2000);module.render(canvas,frame(2500,player(20,0,6,0)));
        equal(textures.workers.size(),1,"outline queued");textures.complete();
        textures.draw.clear();module.render(canvas,frame(2500,player(20,0,6,0)));equal(textures.draw.size(),2,"outline texture draw");
        normal.reload(3000);textures.draw.clear();module.render(canvas,frame(3499,player(20,0,6,0)));equal(textures.draw.size(),1,"outline hidden during 500ms debounce");
        module.render(canvas,frame(3500,player(20,0,6,0)));equal(textures.workers.size(),1,"outline exactly 500ms");textures.complete();
        Crosshair.Child friendly=module.child(Crosshair.State.FRIENDLY);friendly.settings.enabled=false;friendly.copyFromNormal(4000);
        check(!friendly.settings.enabled,"copy keeps feature enabled setting");equal(friendly.settings.dotSize,normal.settings.dotSize,"copy options");
        var saved=normal.save();friendly.load(saved,5000);equal(friendly.save(),saved,"child config");
        Textures cloneTextures=new Textures();Crosshair clone=new Crosshair(cloneTextures);
        clone.load(module.save(),5000);equal(clone.save(),module.save(),"parent and three children config");clone.close();
        normal.settings.crosshairColorVanilla=false;normal.settings.healthColorShift=false;
        normal.settings.colorEffect=pos->{check(pos==0,"crosshair chroma sample position");return 0xFF123456;};
        friendly.copyFromNormal(5001);
        check(friendly.settings.colorEffect==normal.settings.colorEffect,"copy includes shared color sampler");
        textures.draw.clear();module.render(canvas,frame(5001,player(20,0,6,0)));
        equal(textures.draw.get(0).color(),0xFF123456,"shared HudColor used");
        normal.reload(6000);module.render(canvas,frame(6500,player(20,0,6,0)));
        int uploadsBefore=textures.upload.size();module.close();textures.complete();
        equal(textures.upload.size(),uploadsBefore,"reset cancels pending outline upload");
        module.close();check(!textures.deleted.isEmpty(),"texture lifecycle deletion");check(canvas.depth==0,"balanced canvas");
        spacingAudit();System.out.println("CrosshairTest PASS "+assertions+" assertions");
    }
}
