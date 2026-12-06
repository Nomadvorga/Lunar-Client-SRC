package dev.lunarmodules.modules.audiosubtitles;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import java.util.List;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Map;
import java.util.LinkedHashMap;

/** AudioSubtitles.m_17127 and C_03275; no vanilla subtitle expiry/layout is invented. */
public final class AudioSubtitles {
    public static final String ID = "AUDIO_SUBTITLES";
    public static final String SUPPORT_PREDICATE = "X_00011.HIIOHORROIOIHRIIHRHIOORHICRCCO";
    public final Settings settings = new Settings();
    private List<? extends Subtitle> subtitles;
    private int nativeWidth;
    private Vec3 origin, forward, right;
    private float width, height;
    private boolean enabled;

    public static final class Settings {
        public static final float MIN_BORDER_THICKNESS=.5f,MAX_BORDER_THICKNESS=3f;
        public boolean background = true, border, textShadow;
        public int textColor = -1, backgroundColor = -872415232, borderColor = -1627389952;
        public float borderThickness = .5f, scale = 1f, x, y = -25f;
        public Anchor anchor = Anchor.BOTTOM_RIGHT;
        public double positionGridFactor;
        public ColorChannels textChannels;
        public ColorEffect backgroundEffect,borderEffect;
        public boolean backgroundColorHidden(){return !background;}
        public boolean borderColorHidden(){return !border;}
    }
    public record Vec3(double x, double y, double z) {
        Vec3 subtract(Vec3 v) { return new Vec3(x+-v.x, y+-v.y, z+-v.z); }
    }
    /** Native components stay intact, including styles and translated content. */
    public interface Text {}
    public record Literal(String value) implements Text {}
    public interface Subtitle { Text text(); long aliveTime(); Vec3 location(); }
    /** Both C_00675 native methods require the actual version implementation. */
    public interface NativeVectors { Vec3 normalize(Vec3 value); double dot(Vec3 a,Vec3 b); }
    @FunctionalInterface public interface Warning { void show(String translationKey); }
    public interface ColorChannels { float red(float offset); float green(float offset); float blue(float offset); }
    public interface ColorEffect {int at(float offset);boolean animated();}
    public record Vertex(double x,double y,double z,int argb) {}
    public interface Painter {
        void push(); void pop(); void scale(float x,float y,float z); void translate(double x,double y,double z);
        /** C_00371.f_00737, C_00356.BATCHED, ordered colored triangle vertices. */
        void triangles(List<Vertex> vertices);
        float width(Text text);
        float text(Text text,float x,float y,int argb,boolean shadow);
    }
    public record Frame(boolean supported, boolean nativeShowSubtitles, boolean preview,
                        double notificationDisplayTime, int version, double viewportWidth,
                        double viewportHeight, boolean dispatcherAllows, NativeVectors vectors) {}
    public record Layout(HudPlacement placement,float width,float height,int drawn,boolean visible) {}
    private static final List<Subtitle> PREVIEW = List.of(preview("Subtitle 1"),preview("Subtitle 2"),preview("Subtitle 3"));
    private static Subtitle preview(String s) { return new Subtitle() {
        public Text text(){return new Literal(s);} public long aliveTime(){return 0;} public Vec3 location(){return null;}
    }; }
    public boolean enabled() { return enabled; }
    /** Original callback clears captured native state on both enable and disable. */
    public void setEnabled(boolean value,boolean nativeShowSubtitles,Warning warning) {
        enabled=value; clear();
        if(value&&!nativeShowSubtitles) Objects.requireNonNull(warning,"enableAudioSubtitles warning service").show("enableAudioSubtitles");
    }
    public void capture(List<? extends Subtitle> value,int maximumWidth,Vec3 origin,Vec3 forward,Vec3 right) {
        subtitles=value; nativeWidth=maximumWidth; this.origin=origin; this.forward=forward; this.right=right;
    }
    private void clear(){subtitles=null;nativeWidth=0;origin=forward=right=null;}
    public void resetPosition(){settings.x=0;settings.y=-25;settings.anchor=Anchor.BOTTOM_RIGHT;}
    /** C_04309.load: missing offsets become zero, independently of constructor reset. */
    public void loadPosition(Map<String,?> values){
        Anchor found=values.get("position")==null?null:Anchor.fromId(values.get("position").toString());
        settings.anchor=found==null?Anchor.BOTTOM_RIGHT:found;
        settings.x=number(values.get("x"));settings.y=number(values.get("y"));
    }
    private static float number(Object value){return value==null?0:value instanceof Number n?n.floatValue():Float.parseFloat(value.toString());}
    public Map<String,Object> savePosition(){
        Map<String,Object> out=new LinkedHashMap<>();if(settings.x!=0)out.put("x",settings.x);if(settings.y!=0)out.put("y",settings.y);
        if(settings.x!=0||settings.y!=0||settings.anchor!=Anchor.BOTTOM_RIGHT)out.put("position",settings.anchor.id());return out;
    }
    public Map<String,Object> positionProperties(){Map<String,Object> out=new LinkedHashMap<>();out.put("x",settings.x*2f);out.put("y",settings.y*2f);out.put("scale",settings.scale);out.put("position",settings.anchor.id());return out;}
    public float width(){return width;} public float height(){return height;}
    public static int brightness(double ageRatio){return ageRatio<0?255:(int)Math.floor(ageRatio>1?75:255+ageRatio*-180);}
    public Layout render(Painter p,Frame f) {
        Objects.requireNonNull(p);Objects.requireNonNull(f);
        if(!f.nativeShowSubtitles){width=height=0;return new Layout(null,0,0,0,false);}
        if(!enabled||!f.supported||!f.dispatcherAllows||(!f.preview&&(subtitles==null||subtitles.isEmpty())))
            return new Layout(null,width,height,0,false);
        HudPlacement placement=HudPlacement.calculate(settings.anchor,f.viewportWidth,f.viewportHeight,width,height,settings.x,settings.y,settings.scale);
        if(settings.positionGridFactor>0) placement=placement.pixelAligned(settings.positionGridFactor);
        List<? extends Subtitle> list=f.preview?PREVIEW:subtitles;
        width=f.preview?80f:nativeWidth;
        height=9*list.size()+.5f;
        double duration=f.notificationDisplayTime*3000.0;
        float x=placement.x(),y=placement.y();int drawn=0;
        p.push();p.scale(settings.scale,settings.scale,1);
        if(settings.background){
            int left=sample(settings.backgroundEffect,settings.backgroundColor,x+width+y);
            int right=sample(settings.backgroundEffect,settings.backgroundColor,x+(y+width));
            gradient(p,x,y,width,height,left,right,right,left);
            if(settings.border)border(p,x,y,width,height);
        }
        p.push();p.translate(1.0,.5f+height,0.0);
        float offset=0;
        for(Subtitle subtitle:list){
            double side,front;
            if(!f.preview){
                Vec3 location=subtitle.location();if(location==null)continue;
                NativeVectors vectors=Objects.requireNonNull(f.vectors,"C_00675.bridge$normalize()/bridge$dotProduct native vector service");
                Vec3 unit=vectors.normalize(location.subtract(Objects.requireNonNull(origin)));
                side=-vectors.dot(Objects.requireNonNull(right),unit);front=-vectors.dot(Objects.requireNonNull(forward),unit);
                if(f.version>=20){side*=-1;front*=-1;}
            }else{front=1;side=0;}
            int b=brightness(subtitle.aliveTime()/duration);
            ColorChannels c=settings.textChannels;
            int red=(int)((c==null?((settings.textColor>>16)&255)/255f:c.red(offset))*b);
            int green=(int)((c==null?((settings.textColor>>8)&255)/255f:c.green(offset))*b);
            int blue=(int)((c==null?(settings.textColor&255)/255f:c.blue(offset))*b);
            offset+=10f;
            int color=0xff000000|red<<16|green<<8|blue;
            p.translate(0,-9,0);
            if(front<=.5){
                if(side>0){Text arrow=new Literal(">");p.text(arrow,x+width-p.width(arrow)-1f,y,color,settings.textShadow);}
                else if(side<0)p.text(new Literal("<"),x,y,color,settings.textShadow);
            }
            Text text=subtitle.text();p.text(text,x+width/2f-p.width(text)/2f,y,color,settings.textShadow);drawn++;
        }
        p.pop();p.pop();
        return new Layout(placement,width,height,drawn,true);
    }
    private static int sample(ColorEffect effect,int color,float offset){return effect==null?color:effect.at(offset);}
    private void border(Painter p,float x,float y,float w,float h){
        float t=settings.borderThickness*2f;ColorEffect effect=settings.borderEffect;
        int[] colors;
        if(effect==null||!effect.animated())colors=new int[]{settings.borderColor};
        else{
            float b=settings.borderThickness,x0=x-b,y0=y-b,x1=x+w+b,y1=y+h+b;
            colors=new int[]{effect.at(x0+y1),effect.at(x1+y1),effect.at(x1+y0),effect.at(x0+y0)};
        }
        float x0=x-t,x1=x,x2=x+w,x3=x+w+t,y0=y-t,y1=y,y2=y+h,y3=y+h+t;
        float[][] positions={{x0,y0},{x0,y1},{x3,y1},{x3,y1},{x3,y0},{x0,y0},{x0,y2},{x0,y3},{x3,y3},{x3,y3},{x3,y2},{x0,y2},{x0,y1},{x0,y2},{x1,y2},{x1,y2},{x1,y1},{x0,y1},{x2,y1},{x2,y2},{x3,y2},{x3,y2},{x3,y1},{x2,y1}};
        List<Vertex> vertices=new ArrayList<>(24);
        for(float[] at:positions)vertices.add(new Vertex(at[0],at[1],0,colors.length==1?colors[0]:bilinear(colors[0],colors[1],colors[2],colors[3],(at[0]-x)/w,(at[1]-y)/h)));
        p.triangles(List.copyOf(vertices));
    }
    private static void gradient(Painter p,float x,float y,float w,float h,int a,int b,int c,int d){
        p.push();float x1=x+w,y1=y+h,x0=Math.min(x,x1),y0=Math.min(y,y1);x1=Math.max(x,x1);y1=Math.max(y,y1);
        p.triangles(List.of(new Vertex(x0,y1,0,a),new Vertex(x1,y1,0,b),new Vertex(x0,y0,0,d),new Vertex(x0,y0,0,d),new Vertex(x1,y1,0,b),new Vertex(x1,y0,0,c)));p.pop();
    }
    private static int bilinear(int tl,int tr,int br,int bl,float x,float y){return lerp(lerp(tl,tr,x),lerp(bl,br,x),y);}
    private static int lerp(int start,int end,float amount){int result=0;for(int shift=0;shift<32;shift+=8){float a=(start>>>shift&255)*.003921569f,b=(end>>>shift&255)*.003921569f;float value=amount>=1?b:amount<=0?a:a+(b-a)*amount;result|=((int)(value*255f+.5f)&255)<<shift;}return result;}
}
