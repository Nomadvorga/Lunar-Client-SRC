package dev.lunarmodules.modules.hypixelbedwars;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.*;
import java.util.*;

/** C_04342/C_04649..55 composites and C_04309 placement; native drawing only at Canvas. */
public final class Hud {
    private Hud() {}
    public enum Align { LEFT, CENTER, RIGHT }
    public enum State { M_01259, ITEM_LIGHTING_ON, ITEM_LIGHTING_OFF, M_01260, M_01247 }
    public interface Canvas extends HudCanvas {
        void matrixPush();
        void translate(double x,double y,double z);
        void scale(float x,float y,float z);
        void rgba(float red,float green,float blue,float alpha);
        void state(State state);
        void item(String registryIdentity,int x,int y);
        void skin(String resource,float x,float y,float u,float v,float width,float height,float textureWidth,float textureHeight,int color);
    }
    public static class Options {
        public boolean enabled=true,textShadow=true,background=true,border,autoAlign=true;
        public float borderThickness=.5f;
        public Align alignment=Align.LEFT;
        public int titleColor=-171,textColor=-1,numberColor=-11141291,dividerColor=-8355712;
        public int backgroundColor=1862270976,borderColor=-1627389952;
        public final Map<String,HudColor> effects=new HashMap<>();
    }
    public static final class Position {
        public float x,y,scale=1,width,height;
        public Anchor anchor;
        public double gridFactor;
        public Position(float x,float y,Anchor anchor){this.x=x;this.y=y;this.anchor=anchor;}
        public HudPlacement place(int width,int height){HudPlacement p=HudPlacement.calculate(anchor,width,height,this.width,this.height,x,y,scale);return gridFactor>0?p.pixelAligned(gridFactor):p;}
        public void size(float width,float height){this.width=width;this.height=height;}
    }
    public static Align alignment(Options o,Position p){if(!o.autoAlign)return o.alignment;return switch(p.anchor){case TOP_LEFT,MIDDLE_LEFT,BOTTOM_LEFT->Align.LEFT;case TOP_RIGHT,MIDDLE_RIGHT,BOTTOM_RIGHT->Align.RIGHT;default->Align.CENTER;};}
    public record Part(String text,String item,float gap,String colorKey,int color,boolean shadow) {
        public float width(Canvas c){return text!=null?c.textWidth(text):item!=null?16:gap;}
        public float height(){return item!=null?15:10;}
        public void draw(Canvas c,Options o,float x,float y){if(text!=null)Hud.text(c,o,colorKey,text,x,y,color,shadow);else if(item!=null)c.item(item,(int)x,(int)y-2);}
    }
    public record Line(int padding,List<Part> parts) {
        public Line(int padding,Part...parts){this(padding,List.of(parts));}
        public float width(Canvas c){float w=0;for(Part p:parts)w+=p.width(c);return w+padding;}
        public float height(){float h=0;for(Part p:parts)h=Math.max(h,p.height());return h;}
        void draw(Canvas c,Options o,float x,float y){float h=height();for(Part p:parts){p.draw(c,o,x,y+(h-p.height())/2);x+=p.width(c);}}
    }
    public static Part text(String value,String key,int color,Options o){return new Part(value,null,0,key,color,o.textShadow);}
    public static Part item(String identity){return new Part(null,identity,0,null,0,false);}
    public static Part gap(int width){return new Part(null,null,width,null,0,false);}
    public static HudPlacement composite(Canvas c,Options o,Position position,List<Line> lines,int vw,int vh){
        if(lines==null||lines.isEmpty())return null;
        HudPlacement p=position.place(vw,vh);float width=6;int height=6;
        for(Line line:lines){height=(int)(height+line.height());width=Math.max(width,6+line.width(c));}
        c.push(0,0,p.scale());try{
            background(c,o,p.x(),p.y(),width,height,o.background&&o.border);
            float y=p.y()+3;Align align=alignment(o,position);
            for(Line line:lines){float x=switch(align){case LEFT->p.x()+3+line.padding;case CENTER->p.x()+3+(width-6)/2-line.width(c)/2+line.padding/2;case RIGHT->p.x()+3+width-6-line.width(c);};line.draw(c,o,x,y);y+=line.height();}
            position.size(width,height);
        }finally{c.pop();}return p;
    }
    public static float text(Canvas c,Options o,String key,String text,float x,float y,int color,boolean shadow){
        HudColor effect=o.effects.get(key);if(effect==null||!effect.animated())return c.drawText(text,x,y,alpha(effect==null?color:effect.at(x+y)),shadow);
        for(char ch:strip(text).toCharArray()){x=c.drawText(String.valueOf(ch),x,y,alpha(effect.at(x+y)),shadow);if(shadow)x--;}
        return x;
    }
    public static String strip(String s){return s.replaceAll("(?i)\u00a7[0-9A-FK-OR]","");}
    private static int alpha(int c){return (c>>>24)<4?c&0xffffff|4<<24:c;}
    public static void background(Canvas c,Options o,float x,float y,float w,float h,boolean border){
        if(o.background){HudColor f=o.effects.get("backgroundColor");int a=f==null?o.backgroundColor:f.at(x+w+y),b=f==null?o.backgroundColor:f.at(x+y+w);c.gradient(x,y,w,h,a,b,b,a);}
        if(!border)return;float t=o.borderThickness*2;HudColor f=o.effects.get("borderColor");
        int color=f==null?o.borderColor:f.at(x+y);
        if(f==null||!f.animated()){c.fill(x-t,y-t,w+t*2,t,color);c.fill(x-t,y+h,w+t*2,t,color);c.fill(x-t,y,t,h,color);c.fill(x+w,y,t,h,color);}
        else{float b=o.borderThickness;int tl=f.at(x-b+y+h+b),tr=f.at(x+w+b+y+h+b),br=f.at(x+w+b+y-b),bl=f.at(x-b+y-b);quad(c,x-t,y-t,w+2*t,t,x,y,w,h,tl,tr,br,bl);quad(c,x-t,y+h,w+2*t,t,x,y,w,h,tl,tr,br,bl);quad(c,x-t,y,t,h,x,y,w,h,tl,tr,br,bl);quad(c,x+w,y,t,h,x,y,w,h,tl,tr,br,bl);}
    }
    private static void quad(Canvas c,float x,float y,float w,float h,float bx,float by,float bw,float bh,int tl,int tr,int br,int bl){c.gradient(x,y,w,h,bilinear(tl,tr,br,bl,(x-bx)/bw,(y-by)/bh),bilinear(tl,tr,br,bl,(x+w-bx)/bw,(y-by)/bh),bilinear(tl,tr,br,bl,(x+w-bx)/bw,(y+h-by)/bh),bilinear(tl,tr,br,bl,(x-bx)/bw,(y+h-by)/bh));}
    private static int bilinear(int a,int b,int c,int d,float x,float y){return lerp(lerp(a,b,x),lerp(d,c,x),y);}
    private static int lerp(int a,int b,float t){int out=0;for(int s=0;s<32;s+=8){float u=(a>>>s&255)*.003921569f,v=(b>>>s&255)*.003921569f;float n=t>=1?v:t<=0?u:u+(v-u)*t;out|=((int)(n*255+.5f)&255)<<s;}return out;}
}
