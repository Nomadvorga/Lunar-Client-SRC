package dev.lunarmodules.modules.coordinates;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import java.util.*;
import static dev.lunarmodules.modules.coordinates.Coordinates.*;

public final class CoordinatesTest {
    private static int checks;
    private static void eq(Object a,Object b){checks++;if(!Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
    private static void close(float a,float b){checks++;if(Math.abs(a-b)>.0001)throw new AssertionError(a+" != "+b);}
    private static void exact(float actual,float expected){eq(Float.floatToIntBits(actual),Float.floatToIntBits(expected));}
    record Draw(String value,float x,float y,int color,int depth){}
    record Push(float x,float y,float scale){}
    record Quad(float x,float y,float width,float height,int tl,int tr,int br,int bl){}
    static class Canvas implements HudCanvas {
        final List<float[]> fills=new ArrayList<>();final List<Draw> draws=new ArrayList<>();final List<Push> pushes=new ArrayList<>();final List<Quad> quads=new ArrayList<>();int depth;float extra;
        public float textWidth(String s){return s.length()*6;}
        public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){pushes.add(new Push(x,y,scale));depth++;}
        public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int argb){fills.add(new float[]{x,y,w,h});}
        public void text(String s,float x,float y,int argb,boolean shadow){draws.add(new Draw(s,x,y,argb,depth));}
        public float drawText(String s,float x,float y,int color,boolean shadow){text(s,x,y,color,shadow);return x+textWidth(s)+extra;}
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){quads.add(new Quad(x,y,w,h,tl,tr,br,bl));fill(x,y,w,h,tl);}
        void clear(){fills.clear();draws.clear();pushes.clear();quads.clear();}
    }
    static final class FractionalCanvas extends Canvas {
        public float textWidth(String s){return s.length()*5.375f+(s.length()>3?.2f:0);}
        public float fontHeight(){return 9.375f;}
        float end(String s,float x,boolean shadow){return (float)Math.floor(x)+textWidth(s)+(shadow?1:0)+.1875f;}
        public float drawText(String s,float x,float y,int color,boolean shadow){text(s,x,y,color,shadow);return end(s,x,shadow);}
    }
    static final class Samples implements HudColor {
        final List<Float> positions=new ArrayList<>();final boolean animated;
        Samples(boolean animated){this.animated=animated;}
        public boolean animated(){return animated;}
        public int at(float p){positions.add(p);return 0xff000000|(Float.floatToIntBits(p)&0xffffff);}
    }
    static final GameProvider GAME=new GameProvider(){
        public Player player(){return new Player(-.01,63.25,64,20.999,90);}
        public RenderCounts renderCounts(){return new RenderCounts(17,321);}
        public Biome biome(){return new Biome("Test Biome",0xff123456);}
        public String translateBiomeLabel(){return "Translated Biome";}
        public Float viewYaw(){return -90f;}
    };
    static String text(Layout l){return l.text().stream().map(Text::value).reduce("",String::concat);}
    static void only(Settings s,Child... children){s.children.values().forEach(c->c.enabled=false);for(Child c:children)s.children.get(c).enabled=true;}
    public static void main(String[] args){
        Settings s=new Settings();Coordinates mod=new Coordinates(s);Canvas c=new Canvas();Frame frame=new Frame(800,600,false,false);
        eq(mod.format(-.01),"-1");eq(mod.format(1.999),"1");s.decimalCoordinates=true;
        eq(mod.format(-.009),"0.0");eq(mod.format(-1.239),"-1.23");eq(mod.format(1e20),"2.147483647E7");
        eq(mod.copyText(GAME.player()),"X: 0 Y: 64 Z: 20");
        eq(mod.copyAction(true,true,GAME.player()),Optional.empty());eq(mod.copyAction(false,false,null),Optional.empty());eq(mod.copyAction(false,true,GAME.player()).orElseThrow().notification(),"Copied coordinates to clipboard!");
        eq(direction(0),"S");eq(direction(180),"N");eq(direction(-180),"N");eq(direction(22.499f),"S");eq(direction(22.5f),"SW");eq(direction(-157.5f),"NE");eq(direction(720),"S");
        s.decimalCoordinates=false;only(s,Child.X,Child.Y,Child.Z,Child.C,Child.DIRECTION,Child.BIOME);
        Layout vertical=mod.render(c,GAME,frame).get(0);
        eq(text(vertical).contains("17/321"),true);eq(text(vertical).contains("Translated Biome: Test Biome"),true);
        eq(text(vertical).contains("E"),true);eq(vertical.text().stream().filter(t->t.value().equals("Test Biome")).findFirst().orElseThrow().color(),0xff123456);
        close(c.fills.get(0)[2],0);close(c.fills.get(0)[3],0);close(vertical.size().height(),62);
        c.fills.clear();mod.render(c,GAME,frame);close(c.fills.get(0)[2],vertical.size().width());
        only(s,Child.X,Child.C,Child.DIRECTION,Child.BIOME);s.mode=Mode.HORIZONTAL;s.background=false;
        Layout horizontal=mod.render(c,GAME,frame).get(0);eq(text(horizontal),"(X: -1 (+), C: 17/321) E");close(horizontal.size().height(),9);
        // Horizontal biome does not need a biome service; it affects the cardinal's leading space.
        GameProvider noBiome=new GameProvider(){public Player player(){return GAME.player();}public RenderCounts renderCounts(){return GAME.renderCounts();}public Float viewYaw(){return -90f;}};
        mod.render(c,noBiome,frame);
        only(s,Child.C);s.moveChildrenIndividually=true;s.children.get(Child.C).background=false;
        Layout child=mod.render(c,GAME,frame).get(0);eq(text(child),"[C: 17/321]");close(child.size().width(),67);close(child.size().height(),13);
        close(child.text().get(0).y(),13/1.88f-9/2f+.5f);
        only(s,Child.DIRECTION);s.directionAffectXColor=0xff123400;s.directionAffectZColor=0xff432100;
        GameProvider north=new GameProvider(){public Player player(){return new Player(0,0,0,0,180);}};
        Layout compassChild=mod.render(c,north,frame).get(0);eq(text(compassChild),"Direction: N-");
        eq(compassChild.text().get(compassChild.text().size()-1).color(),0xff123400);close(compassChild.size().height(),41);
        s.cardinalDirection=false;s.directionAffect=false;Layout empty=mod.render(c,null,frame).get(0);close(empty.size().width(),0);
        s.showWhileTyping=false;eq(mod.render(c,null,new Frame(800,600,false,true)),List.of());
        s.showWhileTyping=true;s.moveChildrenIndividually=false;only(s,Child.C);s.background=true;s.border=true;s.mode=Mode.VERTICAL;
        c.fills.clear();mod.render(c,GAME,frame);eq(c.fills.size(),5);close(c.fills.get(1)[0],11);close(c.fills.get(1)[1],25);
        only(s);eq(mod.render(c,null,frame),List.of());eq(mod.combinedSize(),new Size(0,0));
        only(s,Child.C);boolean missing=false;try{mod.render(c,new GameProvider(){public Player player(){return GAME.player();}},frame);}catch(UnsupportedOperationException e){missing=e.getMessage().contains("counts");}eq(missing,true);eq(c.depth,0);
        // Original uses the bridge's returned end coordinate, including adapter-specific advances.
        s.mode=Mode.HORIZONTAL;s.background=false;c.extra=1;Layout advanced=mod.render(c,GAME,frame).get(0);close(advanced.size().width(),80);
        only(s,Child.X);s.mode=Mode.VERTICAL;s.background=true;c.extra=0;
        s.children.get(Child.X).colorEffects.put(ColorOption.LABEL,pos->0xff000000|Math.round(pos));
        Layout colored=mod.render(c,GAME,frame).get(0);eq(colored.text().get(0).color(),0xff00000a);
        s.children.get(Child.X).colorEffects.put(ColorOption.TEXT,pos->0xff000000|Math.round(pos));s.moveChildrenIndividually=true;
        Layout rawChild=mod.render(c,GAME,frame).get(0);eq(rawChild.text().get(1).color(),0xff000000);
        s.moveChildrenIndividually=false;s.placement.x=10.25f;
        Layout scaled=mod.render(c,GAME,new Frame(800,600,false,false,2,1)).get(0);close(scaled.scale(),.5f);close(scaled.x(),23);close(scaled.y(),50);
        Canvas broken=new Canvas(){public void text(String text,float x,float y,int color,boolean shadow){throw new IllegalStateException("fixture draw failure");}};
        try{mod.render(broken,GAME,frame);throw new AssertionError("expected fixture failure");}catch(IllegalStateException expected){eq(broken.depth,0);}
        fractionalTests();System.out.println("CoordinatesTest PASS ("+checks+" assertions)");
    }
    static void fractionalTests(){
        Frame frame=new Frame(800,600,false,false);
        // Aggregate background is absolute; only its text is translated into local coordinates.
        for(Mode mode:Mode.values()){
            Settings s=new Settings();only(s,Child.X);s.mode=mode;s.placement.anchor=Anchor.TOP_RIGHT;s.placement.x=10.1f;s.placement.y=-3.7f;s.border=true;s.borderThickness=.7f;
            Samples bg=new Samples(false),edge=new Samples(true),label=new Samples(false);
            s.colorEffects.put(ColorOption.BACKGROUND,bg);s.colorEffects.put(ColorOption.BORDER,edge);s.children.get(Child.X).colorEffects.put(ColorOption.LABEL,label);
            Coordinates m=new Coordinates(s);FractionalCanvas c=new FractionalCanvas();Layout previous=m.render(c,GAME,frame).get(0);
            c.clear();bg.positions.clear();edge.positions.clear();label.positions.clear();Layout l=m.render(c,GAME,frame).get(0);
            eq(c.pushes,List.of(new Push(0,0,1),new Push(l.x(),l.y(),1)));eq(c.depth,0);
            exact(previous.x(),798+s.placement.x);exact(l.x(),(float)(800.0-previous.size().width()-2)+s.placement.x);
            exact(c.quads.get(0).x,l.x());exact(c.quads.get(0).y,l.y());exact(c.quads.get(0).width,previous.size().width());exact(c.quads.get(0).height,previous.size().height());
            Draw first=c.draws.get(0),value=c.draws.get(1);exact(first.x,5);exact(first.y,mode==Mode.VERTICAL?5:3);eq(first.depth,2);
            exact(value.x,c.end(first.value,first.x,s.textShadow));eq(label.positions,List.of(first.x+first.y));
            assertSamples(bg,edge,l.x(),l.y(),previous.size().width(),previous.size().height(),s.borderThickness);
        }
        // Every independent child passes absolute floats to the font; returned advances stay absolute.
        for(Child child:Child.values()){
            Settings s=new Settings();only(s,child);s.moveChildrenIndividually=true;
            ChildSettings cs=s.children.get(child);cs.placement.x=10.1f;cs.placement.y=-3.7f;cs.placement.scale=1.375f;
            Samples labelColor=new Samples(false);cs.colorEffects.put(ColorOption.LABEL,labelColor);
            FractionalCanvas c=new FractionalCanvas();Coordinates m=new Coordinates(s);Layout l=m.render(c,GAME,new Frame(800,600,false,false,1.25f,0)).get(0);
            eq(c.pushes,List.of(new Push(0,0,l.scale())));eq(c.depth,0);Draw label=c.draws.stream().filter(d->d.value.equals(child.tag()+": ")).findFirst().orElseThrow(),value=c.draws.get(c.draws.indexOf(label)+1);
            float ty=child==Child.DIRECTION?l.y()+4+(c.fontHeight()+4):l.y()+(l.size().height()/1.88f-c.fontHeight()/2+.5f);
            exact(label.x,l.x()+4);exact(label.y,ty);eq(label.depth,1);exact(value.x,c.end(label.value,label.x,cs.textShadow));
            eq(labelColor.positions,List.of(label.x+label.y));
            if(child!=Child.DIRECTION)exact(l.size().width(),c.textWidth(child.tag()+": "+value.value)+8);
            else {Draw sign=c.draws.stream().filter(d->d.value.equals("-")).findFirst().orElseThrow();exact(sign.x,(l.x()+l.size().width()/2)-c.textWidth("-")/2);}
        }
        // Bounds and samples must not be reassociated into origin + size +/- thickness.
        Settings s=new Settings();only(s,Child.X);s.moveChildrenIndividually=true;ChildSettings cs=s.children.get(Child.X);
        cs.placement.x=10.1f;cs.placement.y=-3.7f;cs.border=true;cs.borderThickness=.7f;
        Samples bg=new Samples(false),edge=new Samples(true);cs.colorEffects.put(ColorOption.BACKGROUND,bg);cs.colorEffects.put(ColorOption.BORDER,edge);
        FractionalCanvas c=new FractionalCanvas();Layout l=new Coordinates(s).render(c,GAME,frame).get(0);
        assertSamples(bg,edge,l.x(),l.y(),l.size().width(),l.size().height(),cs.borderThickness);
        eq(Float.floatToIntBits(edge.positions.get(3))==Float.floatToIntBits((l.x()+l.y())-2*cs.borderThickness),false);
        exact(c.quads.get(1).x,l.x()-2*cs.borderThickness);exact(c.quads.get(1).width,(l.x()+l.size().width()+2*cs.borderThickness)-(l.x()-2*cs.borderThickness));
        // Animated labels use each quantized returned advance, subtracting shadow once per glyph.
        cs.background=false;cs.brackets=true;Samples label=new Samples(true);cs.colorEffects.put(ColorOption.LABEL,label);
        c.clear();l=new Coordinates(s).render(c,GAME,frame).get(0);Draw bracket=c.draws.get(0);float cursor=c.end("[",bracket.x,cs.textShadow);
        for(int i=0;i<3;i++){Draw glyph=c.draws.get(i+1);exact(glyph.x,cursor);exact(label.positions.get(i),cursor+glyph.y);cursor=c.end(glyph.value,cursor,cs.textShadow)-1;}
        exact(c.draws.get(4).x,cursor);
        // Independent placement uses the preceding size, even though the box uses the new size.
        cs.background=true;cs.placement.anchor=Anchor.TOP_RIGHT;cs.colorEffects.clear();Coordinates placed=new Coordinates(s);c.clear();
        Layout first=placed.render(c,GAME,frame).get(0);exact(first.x(),798+cs.placement.x);float previousWidth=first.size().width();c.clear();
        Layout second=placed.render(c,GAME,frame).get(0);exact(second.x(),(float)(800.0-previousWidth-2)+cs.placement.x);exact(c.quads.get(0).x,second.x());
    }
    static void assertSamples(Samples bg,Samples edge,float x,float y,float w,float h,float b){
        eq(bg.positions,List.of((x+w)+y,x+(y+w)));
        float x0=x-b,y0=y-b,x1=x+w+b,y1=y+h+b;
        eq(edge.positions,List.of(x0+y1,x1+y1,x1+y0,x0+y0));
    }
}
