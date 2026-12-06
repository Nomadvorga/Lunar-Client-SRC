package dev.lunarmodules.modules.keystrokes;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class KeystrokesTest {
    private static int assertions;
    private static void check(boolean condition,String label){assertions++;if(!condition)throw new AssertionError(label);}
    private static void equal(Object a,Object b,String label){check(a.equals(b),label+": "+a+" != "+b);}
    private record Fill(float x,float y,float w,float h,int color){}
    private record Gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){}
    private static final class Canvas implements HudCanvas {
        int depth;List<float[]> pushes=new ArrayList<>();List<Fill> fill=new ArrayList<>();List<String> text=new ArrayList<>();
        List<Gradient> gradients=new ArrayList<>();
        public float textWidth(String value){return value.length()*6;}
        public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){depth++;pushes.add(new float[]{x,y,scale});}
        public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){fill.add(new Fill(x,y,w,h,color));}
        public void text(String value,float x,float y,int color,boolean shadow){text.add(value+"@"+x+","+y+":"+color+":"+shadow);}
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){
            gradients.add(new Gradient(x,y,w,h,tl,tr,br,bl));
            if(tl==tr&&tl==br&&tl==bl)fill(x,y,w,h,tl);
        }
    }
    private static final class Input implements Keystrokes.Input {
        boolean down,screen,replayOverride;
        public Keystrokes.Binding binding(Keystrokes.Key key){return new Keystrokes.Binding(key.name(),key.name(),"key."+key.name());}
        public Keystrokes.Binding customBinding(String key){return key.equals("KEY_NONE")?null:new Keystrokes.Binding(key,key,"unused");}
        public boolean physicalPressed(String key){return down;}
        public boolean screenOpen(){return screen;}
        public boolean interceptPressed(String description,boolean physical){return replayOverride||physical;}
        public int clicksPerSecond(boolean left){return left?7:3;}
        public String translatedMouseLabel(boolean left){return left?"LMB":"RMB";}
        public String cpsLabel(){return "CPS";}
    }
    private static final class Services implements KeyAnimations.RenderServices {
        int triangles,rounded,textures;String skin;
        List<float[]> uv=new ArrayList<>();
        public void triangle(HudCanvas c,float x,float y,float x2,float y2,float x3,float y3,int color){triangles++;}
        public void rounded(HudCanvas c,float x,float y,float w,float h,float radius,int color){rounded++;check(radius>=0,"round radius");}
        public String skin(){return skin;}
        public boolean showHat(){return true;}
        public void texture(HudCanvas c,String resource,float x,float y,float w,float h,float u,float v,float u2,float v2){textures++;uv.add(new float[]{u,v,u2,v2});}
    }
    private static Keystrokes.Box box(Keystrokes.Layout layout,String id){return layout.boxes().stream().filter(value->value.id().equals("KEYSTROKE_KEY_"+id)).findFirst().orElseThrow();}
    private static void render(Keystrokes module,Canvas c,Services services,Input input,long wall,long now){
        module.render(c,services,input,Keystrokes.STATIC_COLORS,wall,now,new Random(1),10,46);
    }
    /** Constructor, row, label and contour fixtures: Keystrokes.C_03387, C_03392, C_03390. */
    private static void spacingAudit() {
        Canvas c=new Canvas();Services s=new Services();Input input=new Input();Keystrokes m=new Keystrokes();
        equal(m.settings.x,10f,"parent constructor x");equal(m.settings.y,46f,"parent constructor y");
        equal(m.settings.scale,1f,"parent constructor scale");equal(m.settings.position,Anchor.TOP_LEFT,"parent constructor anchor");
        float[][] defaults={{29,46},{10,65},{29,65},{48,65},{10,84},{10,94},{38.5f,94}};
        for(Keystrokes.Key key:Keystrokes.Key.values()) {
            Keystrokes.Child child=m.child(key);float[] expected=defaults[key.ordinal()];
            equal(child.x,expected[0],key+" reset x");equal(child.y,expected[1],key+" reset y");
            equal(child.scale,1f,key+" default scale");equal(child.position,Anchor.TOP_LEFT,key+" default anchor");
        }
        // Disabled rows still contribute their one-pixel separators and zero-height children to bounds.
        float[] heights={3,39,21,57,12,48,30,66};
        for(int mask=0;mask<8;mask++) {
            m.settings.keyStrokesMovement=(mask&1)!=0;m.settings.keyStrokesClicks=(mask&2)!=0;m.settings.keyStrokesSpacebar=(mask&4)!=0;
            Keystrokes.Layout layout=m.measure(c,input);
            equal(layout.width(),56f,"all visibility masks keep width "+mask);equal(layout.height(),heights[mask],"row gaps "+mask);
        }
        m.settings.keyStrokesMovement=true;m.settings.keyStrokesClicks=true;m.settings.keyStrokesSpacebar=true;m.settings.enabled=true;
        m.settings.scale=2;m.child(Keystrokes.Key.W).scale=3;
        m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1000,1000000000L,new Random(1),800,600,1);
        equal(c.pushes.get(0)[0],7f,"TOP_LEFT scale2 keeps edge2 then x10/2");
        equal(c.pushes.get(0)[1],25f,"TOP_LEFT scale2 keeps edge2 then y46/2");
        equal(c.pushes.get(0)[2],2f,"group scale");equal(c.pushes.get(1)[2],1f,"group ignores independent child scale");
        equal(c.pushes.get(1)[0],19f,"one-pixel group column gap stays inside scale");
        check(c.text.contains("W@6.0,5.5:-1:false"),"label center plus source baseline1, without scalar baseline padding");
        m.settings.leftCPS=true;c.text.clear();render(m,c,s,input,1001,1001000000L);
        check(c.text.contains("7 CPS@7.916666,18.333332:-1:false"),"CPS scale .6 and bottom offset +2");
        check(c.text.contains("LMB@4.75,2.25:-1:false"),"CPS moves main label to quarter height");
        m.settings.leftCPS=false;m.settings.textShadow=true;c.fill.clear();render(m,c,s,input,1002,1002000000L);
        check(c.fill.contains(new Fill(56/2f-56/6f+1,4,56/3f,1,0xFF3F3F3F)),"jump shadow offset +1,+1 and quarter RGB");
        m.settings.textShadow=false;m.settings.border=true;c.fill.clear();render(m,c,s,input,1003,1003000000L);
        Fill[] contour={new Fill(-1,19,1,47,-1),new Fill(56,19,1,47,-1),new Fill(-1,66,58,1,-1),
            new Fill(-1,18,19.5f,1,-1),new Fill(37,18,20,1,-1),new Fill(18,-1,1,20,-1),
            new Fill(37,-1,1,20,-1),new Fill(19,-1,19,1,-1)};
        for(Fill band:contour)check(c.fill.contains(band),"outer specialized contour "+band);
        m.settings.innerBorder=true;m.settings.borderThickness=.5f;c.fill.clear();render(m,c,s,input,1004,1004000000L);
        check(c.fill.contains(new Fill(18,-1,20,1,-1)),"inner half-pixel setting extends one pixel");
        m.settings.borderThickness=3;c.fill.clear();render(m,c,s,input,1005,1005000000L);
        check(c.fill.contains(new Fill(13,-6,30,6,-1)),"inner max thickness extends six pixels");
        m.settings.innerBorder=false;m.settings.keyStrokesMovement=false;m.settings.borderThickness=1;
        c.fill.clear();render(m,c,s,input,1006,1006000000L);
        check(c.fill.contains(new Fill(-2,0,60,2,-1)),"without movement outer contour delegates to doubled border");
        m.settings.keystrokesMode=Keystrokes.Mode.INDIVIDUAL;
        Keystrokes.Child w=m.child(Keystrokes.Key.W);w.options.boxSize=10;
        m.child(Keystrokes.Key.A).options.boxSize=12;m.child(Keystrokes.Key.S).options.boxSize=16;
        m.child(Keystrokes.Key.D).options.boxSize=20;m.child(Keystrokes.Key.SPACE).options.boxSize=24;
        m.resetBuiltinPositions();
        equal(w.x,23f,"individual W uses left child's width");equal(m.child(Keystrokes.Key.D).x,40f,"individual D sums left/back widths and two gaps");
        equal(m.child(Keystrokes.Key.SPACE).y,78f,"space follows max movement height");
        equal(m.child(Keystrokes.Key.MOUSE2).x,47.5f,"right mouse reset follows space width, not left mouse width");
        equal(m.child(Keystrokes.Key.MOUSE2).y,91f,"mouse follows space half-height plus gap");
        w.options.border=true;w.options.borderThickness=1;w.scale=2;w.x=10;w.y=46;
        for(Keystrokes.Key key:Keystrokes.Key.values())if(key!=Keystrokes.Key.W)m.child(key).enabled=false;
        c.pushes.clear();c.fill.clear();m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1007,1007000000L,new Random(1),800,600,2);
        equal(c.pushes.get(0)[0],7f,"individual uses own scale for offset");equal(c.pushes.get(0)[2],2f,"individual child scale");
        check(c.fill.contains(new Fill(-2,-2,14,2,-1)),"individual border extends outside measured box");
        float[][] anchors={{7,25},{200,25},{393,25},{7,168},{200,168},{393,168},{7,311},{225,311},{175,311},{393,311}};
        for(Anchor anchor:Anchor.values()) {
            w.position=anchor;c.pushes.clear();
            m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1007,1007000000L,new Random(1),800,600,2);
            equal(c.pushes.get(0)[0],anchors[anchor.ordinal()][0],"source scale2 anchor x "+anchor);
            equal(c.pushes.get(0)[1],anchors[anchor.ordinal()][1],"source scale2 anchor y "+anchor);
        }
        w.position=Anchor.TOP_LEFT;w.x=10.6f;w.y=46.6f;c.pushes.clear();
        m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1007,1007000000L,new Random(1),800,600,2);
        equal(c.pushes.get(0)[0],7.5f,"pixel grid aligns scaled x to halves");equal(c.pushes.get(0)[1],25.5f,"pixel grid aligns scaled y to halves");
        w.x=10;w.y=46;List<Float> borderSamples=new ArrayList<>();
        Keystrokes.Colors probe=new Keystrokes.Colors() {
            public int sample(Keystrokes.KeyOptions options,String name,int argb,float position){if(name.equals("borderColor"))borderSamples.add(position);return argb;}
            public boolean chroma(Keystrokes.KeyOptions options,String name){return name.equals("borderColor");}
        };
        m.renderAtViewport(c,s,input,probe,1007,1007000000L,new Random(1),800,600,2);
        equal(borderSamples,List.of(42f,54f,42f,30f),"border chroma uses resolved7,25 origin with thickness1, not raw10,46");
        Keystrokes.Child custom=m.addCustom();custom.enabled=true;custom.position=Anchor.TOP_RIGHT;custom.x=0;custom.customText="A";
        m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1008,1008000000L,new Random(1),800,600,1);
        m.settings.keystrokesMode=Keystrokes.Mode.GROUPED;m.settings.keyStrokesClicks=false;m.settings.keyStrokesSpacebar=false;
        m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1009,1009000000L,new Random(1),800,600,1);
        m.settings.keystrokesMode=Keystrokes.Mode.INDIVIDUAL;c.pushes.clear();
        m.renderAtViewport(c,s,input,Keystrokes.STATIC_COLORS,1010,1010000000L,new Random(1),800,600,1);
        equal(c.pushes.get(c.pushes.size()-1)[0],798f,"hidden grouped parent still clears custom child previous width");
        equal(c.depth,0,"spacing audit balances transforms");
    }
    public static void main(String[] args) {
        KeyTimer half=new KeyTimer(KeyTimer.Kind.HALF,.5,1000000000L);
        equal(half.value(1250000000L),.5f,"half midpoint");check(!half.done(1499999900L)&&half.done(1500000000L),"half exact end");
        check(half.done(1499999999L),"original float conversion rounds one nanosecond early to one");
        KeyTimer full=new KeyTimer(KeyTimer.Kind.FULL,.5,1000000000L);
        equal(full.phase(1125000000L),.5f,"full first quarter");equal(full.value(1250000000L),1f,"full apex");
        equal(full.phase(1375000000L),1.5f,"full last quarter phase");equal(full.value(1375000000L),.5f,"full mirrored");
        check(full.done(1500000000L),"full exact end");
        KeyTimer synced=new KeyTimer(KeyTimer.Kind.SYNCED,.5,1000000000L);synced.press(1000000000L);
        equal(synced.value(1125000000L),.5f,"sync press");synced.release(1125000000L);
        equal(synced.phase(1125000000L),1.5f,"sync release offset");equal(synced.value(1187500000L),.25f,"sync continues fade");
        check(synced.done(1250000000L),"sync release completion");
        equal(KeyAnimations.Timing.LINEAR.compute(.25f),.15625f,"linear cubic Y, not identity");
        equal(KeyAnimations.Timing.EASE_IN.compute(.25f),KeyAnimations.Timing.EASE_OUT.compute(.25f),"original identical cubic Y options");
        Canvas c=new Canvas();Services services=new Services();Input input=new Input();Keystrokes module=new Keystrokes();
        check(!module.settings.enabled&&!module.settings.animate&&module.child(Keystrokes.Key.W).options.animate,"parent/child animation defaults");
        Keystrokes.Layout grouped=module.measure(c,input);equal(grouped.width(),56f,"group width 3x18+2");equal(grouped.height(),66f,"group height 18+1+18+1+9+1+18");
        equal(box(grouped,"W"),new Keystrokes.Box("KEYSTROKE_KEY_W",19,0,18,18,true),"forward layout");
        equal(box(grouped,"SPACE"),new Keystrokes.Box("KEYSTROKE_KEY_SPACE",0,38,56,9,true),"space layout");
        equal(box(grouped,"MOUSE2"),new Keystrokes.Box("KEYSTROKE_KEY_MOUSE2",28.5f,48,27.5f,18,true),"mouse layout");
        module.settings.keyStrokesMovement=false;Keystrokes.Layout compact=module.measure(c,input);
        equal(box(compact,"SPACE").y(),2f,"disabled movement retains row separators");equal(compact.height(),30f,"disabled hidden movement affects bounds");
        module.settings.keyStrokesMovement=true;module.settings.enabled=true;module.settings.leftCPS=true;
        render(module,c,services,input,1000,1000000000L);check(c.text.stream().anyMatch(value->value.startsWith("7 CPS@")),"left CPS string");
        check(c.fill.stream().anyMatch(value->value.x()==(56/2f-56/6f)&&value.y()==3&&value.w()==56/3f&&value.h()==1),"jump bar exact geometry");
        input.down=true;c.fill.clear();render(module,c,services,input,2000,2000000000L);
        equal(c.fill.get(0).color(),1862270976,"press fade starts at background");
        c.fill.clear();render(module,c,services,input,2075,2075000000L);equal(c.fill.get(0).color(),1879048191,"75ms fade exact end");
        input.screen=true;render(module,c,services,input,2100,2100000000L);check(!module.child(Keystrokes.Key.W).pressed(),"screen suppresses physical key");
        input.replayOverride=true;render(module,c,services,input,2101,2101000000L);check(module.child(Keystrokes.Key.W).pressed(),"replay provider overrides physical/screen gate");
        input.down=false;input.screen=false;input.replayOverride=false;
        module.settings.useArrows=true;c.text.clear();render(module,c,services,input,2200,2200000000L);
        check(c.text.stream().anyMatch(value->value.startsWith("▲@")),"arrows source glyph");
        module.settings.keystrokesMode=Keystrokes.Mode.INDIVIDUAL;
        Keystrokes.Child custom=module.addCustom();equal(custom.id(),"KEYSTROKE_KEY_1_CUSTOM","custom id");check(!custom.enabled,"custom initially disabled");
        custom.enabled=true;custom.customText="A";
        equal(box(module.measure(c,input),"1_CUSTOM").width(),18f,"short custom label box");
        custom.customText="ABC";equal(box(module.measure(c,input),"1_CUSTOM").width(),36f,"wide custom label adds full box");
        custom.customText="  ";equal(custom.label(input),"NONE","whitespace falls back");
        custom.customText=" padded ";equal(custom.label(input)," padded ","custom label keeps whitespace");
        module.child(Keystrokes.Key.SPACE).options.boxSize=20;module.child(Keystrokes.Key.MOUSE1).options.boxSize=10;
        module.resetBuiltinPositions();equal(module.child(Keystrokes.Key.MOUSE2).x,41.5f,"individual position uses space size");
        equal(box(module.measure(c,input),"MOUSE1").width(),15.5f,"mouse individual own size");
        module.settings.boxSize=30;module.settings.backgroundColor=99;module.copyOptions(module.child(Keystrokes.Key.MOUSE1));
        equal(module.child(Keystrokes.Key.MOUSE1).options.boxSize,10f,"copyOptions excludes boxSize");
        equal(module.child(Keystrokes.Key.MOUSE1).options.backgroundColor,99,"copyOptions color");
        module.child(Keystrokes.Key.W).options.duration=.1f;module.child(Keystrokes.Key.A).options.duration=.9f;
        module.applyToAll(module.child(Keystrokes.Key.W),List.of("duration"));equal(module.child(Keystrokes.Key.A).options.duration,.9f,"original applyToAll self-copy quirk");
        Keystrokes clone=new Keystrokes();clone.load(module.save());equal(clone.save(),module.save(),"config round trip all children");
        clone.load(Map.of("KEYSTROKE_KEY_bad_CUSTOM",Map.of(),"KEYSTROKE_KEY_7_CUSTOM",Map.of("customText","seven")));
        equal(clone.customChildren().size(),1,"invalid custom id skipped");equal(clone.addCustom().number,8,"max custom id plus one");
        // Animation geometry boundaries are copied from C_03360..78, not snapshots of this implementation.
        services.triangles=0;new KeyAnimations(KeyAnimations.Animation.TRIANGULATE,0).render(c,services,18,18,.675f,-1,0,new Random(1));
        equal(services.triangles,5,"triangulate strict .675 threshold");services.triangles=0;
        new KeyAnimations(KeyAnimations.Animation.TRIANGULATE,0).render(c,services,18,18,Math.nextUp(.675f),-1,0,new Random(1));
        equal(services.triangles,6,"triangulate next float");
        services.textures=0;services.skin="minecraft:skin";
        new KeyAnimations(KeyAnimations.Animation.HEAD_FILL,0).render(c,services,18,18,.5f,0,0,new Random(1));
        equal(services.textures,2,"skin plus hat textures");equal(services.uv.get(0)[0],.125f,"face U");equal(services.uv.get(1)[0],.625f,"hat U");
        services.skin=null;services.textures=0;new KeyAnimations(KeyAnimations.Animation.HEAD_FILL,0).render(c,services,18,18,.5f,0,0,new Random(1));
        equal(services.textures,0,"original absent skin gate");
        c.fill.clear();KeyAnimations sand=new KeyAnimations(KeyAnimations.Animation.SAND,0);
        sand.render(c,services,18,18,1,-1,10000000,new Random(1));equal(c.fill.size(),0,"sand strict >10ms");
        sand.render(c,services,18,18,0,-1,10000001,new Random(1));equal(c.fill.size(),1,"sand one grain and ignores timer t");
        services.skin="skin";
        for(KeyAnimations.Animation animation:KeyAnimations.Animation.values()) {
            KeyAnimations geometry=new KeyAnimations(animation,0);
            for(float t:new float[]{0,.125f,.25f,.5f,.675f,.75f,.875f,1})geometry.render(c,services,27.5f,18,t,-1,20000001,new Random(1));
        }
        Keystrokes animated=new Keystrokes();animated.settings.enabled=true;animated.settings.animate=true;input.down=true;
        render(animated,c,services,input,3000,3000000000L);equal(animated.child(Keystrokes.Key.W).activeAnimations(),1,"stacked press creates instance");
        input.down=false;render(animated,c,services,input,3100,3100000000L);equal(animated.child(Keystrokes.Key.W).activeAnimations(),1,"stacked release does not add");
        input.down=true;render(animated,c,services,input,3200,3200000000L);equal(animated.child(Keystrokes.Key.W).activeAnimations(),2,"stacked second press");
        render(animated,c,services,input,3700,3700000000L);equal(animated.child(Keystrokes.Key.W).activeAnimations(),0,"stacked done instances removed");
        equal(Keystrokes.hsb(0xFFFF0000,0xFF0000FF,.5f),0xFFFF00FF,"shortest hue path");
        Keystrokes positioned=new Keystrokes();positioned.settings.enabled=true;
        positioned.settings.position=dev.lunarmodules.core.Anchor.TOP_RIGHT;
        c.pushes.clear();positioned.renderAtViewport(c,services,input,Keystrokes.HUD_COLORS,4000,4000000000L,new Random(1),800,600,1);
        equal(c.pushes.get(0)[0],808f,"first grouped anchor uses zero previous width");
        c.pushes.clear();positioned.renderAtViewport(c,services,input,Keystrokes.HUD_COLORS,4001,4001000000L,new Random(1),800,600,1);
        equal(c.pushes.get(0)[0],752f,"group anchor retains width 56");
        positioned.settings.keystrokesMode=Keystrokes.Mode.INDIVIDUAL;
        Keystrokes.Child forward=positioned.child(Keystrokes.Key.W);
        forward.position=dev.lunarmodules.core.Anchor.TOP_RIGHT;forward.x=0;forward.y=0;
        c.pushes.clear();positioned.renderAtViewport(c,services,input,Keystrokes.HUD_COLORS,4002,4002000000L,new Random(1),800,600,1);
        equal(c.pushes.get(0)[0],798f,"grouped children retained zero dimensions");
        c.pushes.clear();positioned.renderAtViewport(c,services,input,Keystrokes.HUD_COLORS,4003,4003000000L,new Random(1),800,600,1);
        equal(c.pushes.get(0)[0],780f,"individual retains its own previous width");
        forward.options.colorEffects.put("backgroundColor",dev.lunarmodules.core.HudColor.constant(0xFF123456));
        forward.options.animate=true;input.down=false;c.fill.clear();
        positioned.renderAtViewport(c,services,input,Keystrokes.HUD_COLORS,4100,4100000000L,new Random(1),800,600,1);
        equal(c.fill.get(0).color(),0xFF123456,"shared HudColor option bridge");
        // C_03389's border delegates to m_09606, whose apparent thickness doubles.
        Keystrokes borders=new Keystrokes();borders.settings.enabled=true;borders.settings.border=true;borders.settings.innerBorder=true;
        c.fill.clear();render(borders,c,services,input,4200,4200000000L);
        check(c.fill.contains(new Fill(17,-2,22,2,-1)),"inner border has 2px top band for configured 1px");
        spacingAudit();check(c.depth==0,"canvas balance");System.out.println("KeystrokesTest PASS "+assertions+" assertions");
    }
}
