package dev.lunarmodules.modules.directionhud;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import java.util.*;
import static dev.lunarmodules.modules.directionhud.DirectionHud.*;

public final class DirectionHudTest {
    private static int checks;
    static void eq(Object a,Object b){checks++;if(!Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
    static void close(float a,float b){checks++;if(Math.abs(a-b)>.0001)throw new AssertionError(a+" != "+b);}
    static void exact(float a,float b){eq(Float.floatToIntBits(a),Float.floatToIntBits(b));}
    record Text(String s,float x,float y,int color){}
    record Push(float x,float y,float scale){}
    record Mark(float x,float y,int depth){}
    static class Canvas implements CompassCanvas {
        int depth,triangles,circles,avatars,icons,rotations;final List<Texture> textures=new ArrayList<>();final List<Text> text=new ArrayList<>();final List<float[]> fills=new ArrayList<>();
        final List<Push> pushes=new ArrayList<>();final List<Integer> textureDepths=new ArrayList<>(),textDepths=new ArrayList<>();final List<Mark> circlePositions=new ArrayList<>(),iconPositions=new ArrayList<>(),avatarPositions=new ArrayList<>(),trianglePositions=new ArrayList<>();
        public float textWidth(String s){return s.length()*6;}public float fontHeight(){return 9;}
        public void push(float x,float y,float scale){pushes.add(new Push(x,y,scale));depth++;}public void pop(){depth--;}
        public void fill(float x,float y,float w,float h,int color){fills.add(new float[]{x,y,w,h});}
        public void text(String s,float x,float y,int color,boolean shadow){text.add(new Text(s,x,y,color));textDepths.add(depth);}
        public void texture(Texture t){textures.add(t);textureDepths.add(depth);}public void rotate(float degrees){rotations++;}
        public void triangle(float x,float y,float s,int color){triangles++;trianglePositions.add(new Mark(x,y,depth));}public void circle(float x,float y,double r,int color){circles++;circlePositions.add(new Mark(x,y,depth));}
        public void avatar(String id,String skin,float x,float y,int color,boolean remote){avatars++;avatarPositions.add(new Mark(x,y,depth));}
        public void externalIcon(String icon,float x,float y,float radius,int color){icons++;iconPositions.add(new Mark(x,y,depth));}
        public void gradient(float x,float y,float w,float h,int tl,int tr,int br,int bl){fill(x,y,w,h,tl);}
    }
    static final class FractionalCanvas extends Canvas {
        public float textWidth(String s){return s.length()*5.375f+.2f;}public float fontHeight(){return 9.375f;}
        float end(String s,float x,boolean shadow){return (float)Math.floor(x)+textWidth(s)+(shadow?1:0)+.1875f;}
        public float drawText(String s,float x,float y,int color,boolean shadow){text(s,x,y,color,shadow);return end(s,x,shadow);}
    }
    static final class Samples implements HudColor {
        final List<Float> positions=new ArrayList<>();final boolean animated;
        Samples(boolean animated){this.animated=animated;}
        public boolean animated(){return animated;}
        public int at(float p){positions.add(p);return 0xff000000|(Float.floatToIntBits(p)&0xffffff);}
    }
    public static void main(String[] args){
        Settings s=new Settings();DirectionHud mod=new DirectionHud(s);Canvas c=new Canvas();Entity player=new Entity(0,0,90),view=new Entity(0,0,-90);
        Frame frame=new Frame(800,600,false,false,player,view);
        eq(s.hudStyle,Style.NORMAL);close(mod.size().width(),280);eq(s.externalMarkers,MarkerPosition.BELOW);
        eq(simpleDirection(0),"S");eq(simpleDirection(22.499),"S");eq(simpleDirection(22.5),"SW");eq(simpleDirection(-22.5),"S");eq(simpleDirection(180),"N");eq(simpleDirection(360),"S");
        close(normalize(-90),270);close(normalize(720),0);close(normalize(-.5f),359.5f);
        MarkerSnapshot markers=new MarkerSnapshot(true,List.of(new Waypoint(0,-10,0x10123456,true,true),new Waypoint(0,10,-1,false,true)),"team",List.of(
            new Teammate("self","team",true,player,null,"skin",-1),new Teammate("other","enemy",false,player,null,"skin",-1),
            new Teammate("remote","team",false,null,new Entity(10,0,0),null,0xff123456)),false,List.of(),true,List.of(new ExternalMarker(0,10,"fixture-icon",-1)));
        Layout l=mod.render(c,frame,()->markers);close(l.x(),260);close(l.y(),19);eq(c.text.get(0).s,"270");close(c.text.get(0).y,3);eq(c.triangles,1);eq(c.textures.size(),3);
        Texture left=c.textures.get(0);close(left.x(),260);close(left.y(),22);close(left.u(),640);close(left.v(),69);close(left.width(),70);close(left.height(),23);eq(left.topLeft(),0x00ffffff);eq(c.circles,1);eq(c.avatars,1);eq(c.icons,1);close(c.fills.get(0)[1],23);close(c.fills.get(0)[3],22);
        close(stripOffset(player,0,-10,280,0,140),140);close(stripOffset(player,0,-10,280,359,140),-139.22223f);
        s.boldDirections=true;s.textShadow=true;c.textures.clear();mod.render(c,frame,()->markers);close(c.textures.get(0).v(),0);
        s.showWaypoints=false; // These booleans affect the round style, not normal.
        int circles=c.circles;mod.render(c,frame,()->markers);eq(c.circles,circles+1);
        s.hudStyle=Style.LEGACY;c.textures.clear();c.text.clear();mod.render(c,new Frame(800,600,false,false,null,new Entity(0,0,180)),null);
        eq(c.textures.size(),2);close(c.textures.get(0).u(),0);close(c.textures.get(0).v(),12);close(c.textures.get(1).v(),36);close(c.text.get(0).x,399.5f);close(c.text.get(1).y,24);
        s.hudStyle=Style.SIMPLE;c.text.clear();mod.render(c,new Frame(800,600,false,false,null,null),null);eq(c.text.get(0).s,"S");close(c.text.get(0).x,397);close(c.text.get(0).y,27.5f);
        eq(mod.render(c,new Frame(800,600,false,true,player,view),null).rendered(),false);eq(mod.render(c,new Frame(800,600,true,true,player,view),null).rendered(),true);
        s.hudStyle=Style.COMPASS;s.showWaypoints=true;c.textures.clear();circles=c.circles;mod.render(c,frame,()->markers);eq(c.textures.size(),2);eq(c.rotations,1);eq(c.circles,circles+1);
        Point north=project(view,0,-10,new Size(128,128));close(north.x(),0);close(north.y(),-62);Point east=project(view,10,0,new Size(128,128));close(east.x(),62);close(east.y(),0);
        mod.render(c,new Frame(800,600,false,false,player,null),null);eq(c.depth,0);
        boolean missing=false;try{mod.render(c,frame,null);}catch(UnsupportedOperationException e){missing=e.getMessage().contains("marker provider");}eq(missing,true);eq(c.depth,0);
        s.background=true;s.border=true;c.fills.clear();mod.render(c,frame,()->markers);close(c.fills.get(1)[0],335);close(c.fills.get(1)[2],130);
        s.hudStyle=Style.NORMAL;s.background=false;s.colorEffects.put(ColorOption.MARKER,pos->0xff000000|Math.round(pos));c.text.clear();mod.render(c,frame,()->markers);eq(c.text.get(0).color,0xff000117);
        s.x=.25f;Layout scaled=mod.render(c,new Frame(800,600,false,false,player,view,2,1),()->markers);close(scaled.x(),661);close(scaled.y(),36);close(scaled.scale(),.5f);
        s.hudStyle=Style.COMPASS;Canvas broken=new Canvas(){public void texture(Texture t){throw new IllegalStateException("fixture texture failure");}};
        try{mod.render(broken,frame,()->markers);throw new AssertionError("expected fixture failure");}catch(IllegalStateException expected){eq(broken.depth,0);}
        s.width=167;boolean range=false;try{mod.render(c,frame,()->markers);}catch(IllegalArgumentException e){range=true;}eq(range,true);
        fractionalTests();System.out.println("DirectionHudTest PASS ("+checks+" assertions)");
    }
    static void fractionalTests(){
        for(Style style:Style.values()){
            Settings s=new Settings();s.hudStyle=style;s.anchor=Anchor.TOP_LEFT;s.x=10.1f;s.y=-3.7f;s.width=280.375f;s.textShadow=true;
            s.background=true;s.border=true;s.borderThickness=.7f;s.waypoints=MarkerPosition.NONE;s.teammates=MarkerPosition.NONE;s.externalMarkers=MarkerPosition.NONE;
            s.showWaypoints=false;s.showTeammates=false;s.showExternalMarkers=false;
            FractionalCanvas c=new FractionalCanvas();Samples bg=new Samples(false),edge=new Samples(true);
            s.colorEffects.put(ColorOption.BACKGROUND,bg);s.colorEffects.put(ColorOption.BORDER,edge);
            Frame f=new Frame(800,600,false,false,new Entity(0,0,45),null);Layout l=new DirectionHud(s).render(c,f,null);
            eq(c.pushes.get(0),new Push(0,0,1));eq(c.depth,0);
            if(style!=Style.LEGACY){assertSamples(bg,edge,l,s.borderThickness);exact(c.fills.get(0)[0],l.x());exact(c.fills.get(0)[1],l.y());}
            else {eq(bg.positions,List.of());eq(edge.positions,List.of());}
            switch(style){
                case NORMAL->{
                    eq(c.pushes.size(),1);eq(c.textDepths,List.of(1));Text heading=c.text.get(0);
                    exact(heading.x,(l.x()+s.width/2)-c.textWidth("45")/2);exact(heading.y,l.y()-c.fontHeight()-7);
                    float a=s.width*.25f,b=s.width-a,middle=l.x()+a;
                    exact(c.textures.get(0).x(),l.x());exact(c.textures.get(0).y(),l.y()+3);exact(c.textures.get(1).x(),middle+b-a);exact(c.textures.get(2).x(),middle);
                    eq(c.textureDepths,List.of(1,1,1));eq(c.trianglePositions,List.of(new Mark(l.x()+s.width/2,l.y()-6,1)));
                }
                case LEGACY->{eq(c.pushes.size(),1);eq(c.textureDepths,List.of(1,1));exact(c.textures.get(0).x(),l.x());exact(c.textures.get(0).y(),l.y());exact(c.text.get(0).x,l.x()+32);exact(c.text.get(1).y,l.y()+5);}
                case SIMPLE->{eq(c.pushes.size(),1);Text text=c.text.get(0);exact(text.x,l.x()+24/2f-c.textWidth("SW")/2);exact(text.y,l.y()+24/2f-c.fontHeight()/2+1);eq(c.textDepths,List.of(1));}
                case COMPASS->{eq(c.pushes,List.of(new Push(0,0,1),new Push(l.x(),l.y(),1),new Push(64,64,1),new Push(-64,-64,1)));eq(c.textureDepths,List.of(2,4));exact(c.textures.get(0).x(),0);exact(c.textures.get(1).x(),0);eq(c.rotations,1);}
            }
        }
        // CENTER is evaluated with absolute X before subtracting half the fractional font width.
        Settings s=new Settings();s.hudStyle=Style.SIMPLE;s.anchor=Anchor.TOP_LEFT;s.x=-19.212f;s.y=-3.7f;s.textShadow=true;
        FractionalCanvas c=new FractionalCanvas();Samples color=new Samples(true);s.colorEffects.put(ColorOption.DIRECTION,color);
        Layout l=new DirectionHud(s).render(c,new Frame(800,600,false,false,null,null),null);float expected=l.x()+12-c.textWidth("S")/2;
        exact(c.text.get(0).x,expected);eq(Float.floatToIntBits(expected)==Float.floatToIntBits(l.x()+(12-c.textWidth("S")/2)),false);
        c=new FractionalCanvas();color.positions.clear();l=new DirectionHud(s).render(c,new Frame(800,600,false,false,new Entity(0,0,45),null),null);
        Text first=c.text.get(0),second=c.text.get(1);exact(second.x,c.end(first.s,first.x,true)-1);eq(color.positions,List.of(first.x+first.y,second.x+second.y));
        // Round compass keeps both source translations and the icon's own local transform.
        s=new Settings();s.hudStyle=Style.COMPASS;s.anchor=Anchor.TOP_LEFT;s.x=10.1f;s.y=-3.7f;s.scale=1.375f;
        Entity viewer=new Entity(0,0,45);MarkerSnapshot markers=new MarkerSnapshot(true,List.of(new Waypoint(0,-10,-1,true,true)),null,
            List.of(new Teammate("fixture",null,false,null,new Entity(10,0,0),null,-1)),false,List.of(),true,List.of(new ExternalMarker(0,10,"fixture-icon",-1)));
        c=new FractionalCanvas();l=new DirectionHud(s).render(c,new Frame(800,600,false,false,viewer,viewer,1.25f,0),()->markers);
        eq(c.pushes.get(0),new Push(0,0,l.scale()));eq(c.pushes.subList(4,6),List.of(new Push(l.x(),l.y(),1),new Push(64,64,1)));
        Point projected=project(viewer,0,10,new Size(128,128));eq(c.pushes.get(6),new Push(projected.x(),projected.y(),1));eq(c.iconPositions,List.of(new Mark(0,0,4)));
        Point north=project(viewer,0,-10,new Size(128,128));eq(c.circlePositions,List.of(new Mark(north.x(),north.y(),3)));eq(c.avatarPositions.get(0).depth,3);eq(c.depth,0);
        // The same external icon translation is required in the otherwise absolute normal style.
        s.hudStyle=Style.NORMAL;c=new FractionalCanvas();l=new DirectionHud(s).render(c,new Frame(800,600,false,false,viewer,viewer),()->markers);
        eq(c.pushes.size(),2);eq(c.iconPositions,List.of(new Mark(0,0,2)));exact(c.circlePositions.get(0).x,(l.x()+s.width/2)+stripOffset(viewer,0,-10,s.width,45,s.width/2));
        exact(c.fills.get(0)[1],(l.y()+3)+1);exact(c.fills.get(0)[3],(l.y()+26)-((l.y()+3)+1));
        exact(c.avatarPositions.get(0).x,(l.x()+s.width/2)+stripOffset(viewer,10,0,s.width-4,45,s.width/2));exact(c.avatarPositions.get(0).y,l.y()-10);
    }
    static void assertSamples(Samples bg,Samples edge,Layout l,float b){
        float x=l.x(),y=l.y(),w=l.size().width(),h=l.size().height();eq(bg.positions,List.of((x+w)+y,x+(y+w)));
        float x0=x-b,y0=y-b,x1=x+w+b,y1=y+h+b;eq(edge.positions,List.of(x0+y1,x1+y1,x1+y0,x0+y0));
    }
}
