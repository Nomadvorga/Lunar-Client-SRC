package dev.lunarmodules.modules.coordinates;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudColor;
import java.util.*;

/** Source port of Coordinates and its six child painters; no game singleton access. */
public final class Coordinates {
    public static final String ID = "COORDINATES";
    public enum Mode { VERTICAL("vertical"), HORIZONTAL("horizontal");public final String id;Mode(String id){this.id=id;} }
    public enum ColorOption { LABEL, TEXT, BRACKET, BACKGROUND, BORDER, DIRECTION_AFFECT_X, DIRECTION_AFFECT_Z }
    public enum Child { X, Y, Z, C, DIRECTION, BIOME;
        public String id() { return "COORDINATES_" + name() + "_CHILD"; }
        public String tag() { return switch(this) { case DIRECTION -> "Direction"; case BIOME -> "Biome"; default -> name(); }; }
    }
    public static final class Placement {
        public float x, y, scale = 1;
        public Anchor anchor = Anchor.TOP_LEFT;
        public Placement(float x, float y) { this.x=x; this.y=y; }
    }
    public static final class Settings {
        public boolean enabled = true, showWhileTyping = true, textShadow = true, background = true, border;
        public float borderThickness = .5f; // .5 .. 3
        public int backgroundColor = 1862270976, borderColor = -1627389952;
        public final EnumMap<ColorOption,HudColor> colorEffects=new EnumMap<>(ColorOption.class);
        public Mode mode = Mode.VERTICAL;
        public int copyCoords=0; // KEY_NONE
        public boolean moveChildrenIndividually, decimalCoordinates;
        public final Placement placement = new Placement(10,24);
        public final EnumMap<Child, ChildSettings> children = new EnumMap<>(Child.class);
        public Settings() { for (Child c:Child.values()) children.put(c,new ChildSettings()); }
        public boolean cardinalDirection = true, directionAffect = true, presetBiomeColor = true;
        public int directionAffectXColor=-1, directionAffectZColor=-1;
    }
    public static final class ChildSettings {
        public boolean enabled=true, showLabel=true, background=true, brackets=true, border, textShadow=true;
        // Registered inherited options; this child's painter deliberately ignores static dimensions.
        public boolean staticBackgroundWidth=true,staticBackgroundHeight=true;
        public int backgroundWidth=0,backgroundHeight=10;
        public int labelColor=-1, textColor=-1, bracketColor=-1, backgroundColor=1862270976, borderColor=-1627389952;
        public final EnumMap<ColorOption,HudColor> colorEffects=new EnumMap<>(ColorOption.class);
        public float borderThickness=.5f;
        public final Placement placement=new Placement(0,0);
    }
    public record Player(double x, double minY, double y, double z, float yaw) {}
    public record RenderCounts(int unculled, int maximum) {}
    public record Biome(String name, int presetColor) { public Biome { Objects.requireNonNull(name); } }
    /** Missing services throw at the point their selected content needs them. */
    public interface GameProvider {
        Player player();
        default RenderCounts renderCounts() { throw missing("level renderer counts"); }
        default Biome biome() { throw missing("event-refreshed biome snapshot"); }
        default Float viewYaw() { return null; }
        default String translateBiomeLabel() { throw missing("coordinates.biome translation"); }
    }
    public record Frame(int width,int height,boolean preview,boolean chatOpen,float scaleDivisor,double positionGridFactor) {
        public Frame(int width,int height,boolean preview,boolean chatOpen){this(width,height,preview,chatOpen,1,0);}
        public Frame { if(!(scaleDivisor>0)||!Float.isFinite(scaleDivisor))throw new IllegalArgumentException("scale divisor"); }
    }
    public record Size(float width,float height) {}
    public record Text(String value,float x,float y,int color,boolean shadow) {}
    public record Layout(Child child,float x,float y,float scale,Size size,List<Text> text) {}
    public final Settings settings;
    private Size combinedSize=new Size(0,0);
    private final EnumMap<Child,Size> childSizes=new EnumMap<>(Child.class);
    public Coordinates() { this(new Settings()); }
    public Coordinates(Settings settings) { this.settings=Objects.requireNonNull(settings); }
    public Size combinedSize() { return combinedSize; }
    private static UnsupportedOperationException missing(String s) { return new UnsupportedOperationException("Coordinates provider required: "+s); }
    public String format(double value) {
        return settings.decimalCoordinates ? String.valueOf((int)(value*100.0)/100.0) : String.valueOf(floor(value));
    }
    private static int floor(double v) { int i=(int)v; return v<i?i-1:i; }
    public static String direction(float yaw) {
        float a=yaw%360f; if(a>=180f)a-=360f; if(a< -180f)a+=360f;
        return new String[]{"N","NE","E","SE","S","SW","W","NW"}[floor(((a+180.0+22.5)%360.0)/45.0)];
    }
    /** Copy action uses player Y and Java truncating casts, unlike displayed minY/floor. */
    public String copyText(Player p) { return String.format("X: %s Y: %s Z: %s",(int)p.x,(int)p.y,(int)p.z); }
    public record CopyResult(String clipboard,String notification) {}
    /** The adapter owns key dispatch and clipboard IO; this preserves the original action gates. */
    public Optional<CopyResult> copyAction(boolean replayBlocked,boolean worldPresent,Player player) {
        return replayBlocked||!worldPresent?Optional.empty():Optional.of(new CopyResult(copyText(Objects.requireNonNull(player)),"Copied coordinates to clipboard!"));
    }
    public void matchColors(Child selected) {
        ChildSettings from=settings.children.get(selected);
        for(ChildSettings to:settings.children.values()) { to.labelColor=from.labelColor; to.textColor=from.textColor;
            for(ColorOption option:List.of(ColorOption.LABEL,ColorOption.TEXT)){HudColor effect=from.colorEffects.get(option);if(effect==null)to.colorEffects.remove(option);else to.colorEffects.put(option,effect);} }
    }
    public List<Layout> render(HudCanvas canvas,GameProvider game,Frame frame) {
        Objects.requireNonNull(canvas); Objects.requireNonNull(frame);
        if(!settings.enabled || (!settings.showWhileTyping && frame.chatOpen))return List.of();
        if(!settings.moveChildrenIndividually) {
            if(settings.children.values().stream().noneMatch(c->c.enabled)) { combinedSize=new Size(0,0);return List.of(); }
            return List.of(renderCombined(canvas,game,frame));
        }
        List<Layout> result=new ArrayList<>();
        for(Child child:Child.values()) if(settings.children.get(child).enabled)result.add(renderChild(canvas,game,frame,child));
        return List.copyOf(result);
    }
    private Layout renderCombined(HudCanvas canvas,GameProvider game,Frame frame) {
        boolean x=on(Child.X), y=on(Child.Y), z=on(Child.Z), c=on(Child.C), b=on(Child.BIOME), d=on(Child.DIRECTION);
        Player p=frame.preview?new Player(500,62,62,250,180):Objects.requireNonNull(game.player(),"player");
        RenderCounts counts=c?(frame.preview?new RenderCounts(92,4269):Objects.requireNonNull(game.renderCounts())):null;
        Float view=frame.preview?180f:game.viewYaw(); String dir=direction(view==null?p.yaw:view);
        Placement place=settings.placement; float[] origin=origin(place,combinedSize,frame);
        List<Text> text=new ArrayList<>(); Pen pen=new Pen(canvas,text,settings.textShadow,0,0);
        float w=0,h=0,fh=canvas.fontHeight(); boolean affect=settings.directionAffect;
        float scale=place.scale/frame.scaleDivisor;canvas.push(0,0,scale);
        try {
            // Original aggregate background deliberately uses the previously published dimensions.
            box(canvas,settings.background,settings.border,origin[0],origin[1],combinedSize,new Ink(settings.colorEffects.get(ColorOption.BACKGROUND),settings.backgroundColor),new Ink(settings.colorEffects.get(ColorOption.BORDER),settings.borderColor),settings.borderThickness);
            // C_03277.m_17156 translates only AFTER drawing the absolute background.
            canvas.push(origin[0],origin[1],1);
            try {
            if(settings.mode==Mode.HORIZONTAL) {
                Child first=x?Child.X:y?Child.Y:z?Child.Z:c?Child.C:null;
                float ty=settings.background?3:0; w=5;
                if(!settings.background && first!=null)w=pen.add("(",w,ty,label(first));
                if(x) {
                    w=labelValue(pen,Child.X,format(p.x),w,ty);
                    Ink color=value(Child.X);
                    if(affect&&(dir.contains("W")||dir.contains("E"))) { color=affectColor(true); w=pen.add(dir.contains("W")?" (-)":" (+)",w,ty,color); }
                    if(y||z||c)w=pen.add(", ",w,ty,color);
                }
                if(y) { w=labelValue(pen,Child.Y,format(p.minY),w,ty); if(z||c)w=pen.add(", ",w,ty,value(Child.Y)); }
                if(z) {
                    w=labelValue(pen,Child.Z,format(p.z),w,ty); Ink color=value(Child.Z);
                    if(affect&&(dir.contains("N")||dir.contains("S"))) { color=affectColor(false);w=pen.add(dir.contains("N")?" (-)":" (+)",w,ty,color); }
                    if(c)w=pen.add(", ",w,ty,color);
                }
                if(c)w=labelValue(pen,Child.C,counts.unculled+"/"+counts.maximum,w,ty);
                if(!settings.background && first!=null)w=pen.add(")",w,ty,label(first));
                if(d&&settings.cardinalDirection)w=pen.add((x||y||z||c||b?" ":"")+dir,w,ty,value(Child.DIRECTION));
                h=fh+(settings.background?4:0);
                // Biome is intentionally absent in the original horizontal branch.
            } else {
                h=5; float xy=0,yy=0,zy=0,cy=0,by=0;
                if(x) { w=Math.max(w,labelValue(pen,Child.X,format(p.x),5,h));xy=h;h+=fh+2; }
                if(y) { w=Math.max(w,labelValue(pen,Child.Y,format(p.minY),5,h));yy=h;h+=fh+2; }
                if(z) { w=Math.max(w,labelValue(pen,Child.Z,format(p.z),5,h));zy=h;h+=fh+2; }
                if(c) { w=Math.max(w,labelValue(pen,Child.C,counts.unculled+"/"+counts.maximum,5,h));cy=h;h+=fh+2; }
                if(b) {
                    // Aggregate preview still reads the biome resource, as the source does.
                    Biome biome=Objects.requireNonNull(game.biome()); float bx=5;
                    if(settings.children.get(Child.BIOME).showLabel)bx=pen.add(game.translateBiomeLabel()+": ",bx,h,label(Child.BIOME));
                    // Source bridge draw samples custom biome color at aggregate origin, not at text X/Y.
                    int biomeColor=settings.presetBiomeColor?biome.presetColor:value(Child.BIOME).sample(origin[0]+origin[1]);
                    w=Math.max(w,pen.raw(biome.name,bx,h,biomeColor));by=h;h+=fh+2;
                }
                if(d) {
                    boolean any=x||y||z||c||b;
                    if(any)w+=20;else { w=canvas.textWidth(dir);h=fh+3; }
                    float dx=w-12+3, adjust=any?12-canvas.textWidth(dir):0,dy;
                    if(y)dy=yy;
                    else if(!x&&!z) {
                        if(c)dy=cy;else if(b)dy=by;else { dy=3;dx=3;affect=false; }
                    } else if(x&&z) { dy=xy+(zy-xy)/2;dx-=9; }
                    else { dy=x?xy:zy;affect=false; }
                    if(settings.cardinalDirection)pen.add(dir,dx+adjust/2,dy,value(Child.DIRECTION));
                    if(affect) {
                        float sx=w-canvas.textWidth("-");
                        if(x&&(dir.contains("W")||dir.contains("E")))pen.add(dir.contains("W")?"-":"+",sx,xy,affectColor(true));
                        if(z&&(dir.contains("N")||dir.contains("S")))pen.add(dir.contains("N")?"-":"+",sx,zy,affectColor(false));
                    }
                }
                h+=settings.background?2:8;
            }
            } finally { canvas.pop(); }
        } finally { canvas.pop(); }
        combinedSize=new Size(w!=0?w+5:0,w!=0?h:0);
        return new Layout(null,origin[0],origin[1],scale,combinedSize,List.copyOf(text));
    }
    private Layout renderChild(HudCanvas canvas,GameProvider game,Frame frame,Child child) {
        ChildSettings s=settings.children.get(child); List<Text> text=new ArrayList<>();
        boolean cardinal=settings.cardinalDirection, affect=settings.directionAffect;
        boolean direction=child==Child.DIRECTION, brackets=!s.background&&s.brackets&&(!direction||cardinal);
        String v=direction&& !cardinal&&!affect?"":childValue(game,frame,child);
        float pad=s.background?4:2,fh=canvas.fontHeight();
        boolean showLabel=s.showLabel&&(!direction||cardinal);
        float w=canvas.textWidth(showLabel?child.tag()+": "+v:v);
        if(brackets)w+=9;
        w+=pad*2;
        float h=fh+pad*2;
        if(direction) {
            if(!cardinal&&!affect) { w=0;h=0; }
            else { w=cardinal?canvas.textWidth(v):canvas.textWidth("+");
                if(showLabel)w+=canvas.textWidth("Direction: ");
                if(brackets)w+=9;
                w+=pad*2;
                h=0;if(affect)h+=fh*2+2;
                if(cardinal){h+=fh;if(affect)h+=pad;}
                h+=pad*2; }
        }
        Size size=new Size(w,h); float[] origin=origin(s.placement,childSizes.getOrDefault(child,new Size(0,0)),frame);
        Pen pen=new Pen(canvas,text,s.textShadow,origin[0],origin[1]);
        float scale=s.placement.scale/frame.scaleDivisor;childSizes.put(child,size); canvas.push(0,0,scale);
        try {
            if(w!=0) {
                box(canvas,s.background,s.border,origin[0],origin[1],size,new Ink(s.colorEffects.get(ColorOption.BACKGROUND),s.backgroundColor),new Ink(s.colorEffects.get(ColorOption.BORDER),s.borderColor),s.borderThickness);
                float tx=origin[0]+pad,ty=direction?origin[1]+pad:origin[1]+(h/1.88f-fh/2+.5f);
                float center=origin[0]+w/2;
                if(direction&&affect) {
                    if(v.contains("W")||v.contains("E"))pen.center(v.contains("W")?"-":"+",center,ty,affectColor(true));
                    ty+=fh+pad;
                }
                if(!direction||cardinal) {
                    Ink bracket=new Ink(s.colorEffects.get(ColorOption.BRACKET),s.bracketColor);
                    if(brackets)tx=pen.add("[",tx,ty,bracket);
                    if(showLabel)tx=pen.add(child.tag()+": ",tx,ty,label(child));
                    if(direction)tx=pen.add(v,tx,ty,value(child));
                    else {int color=child==Child.BIOME&&settings.presetBiomeColor?Objects.requireNonNull(game.biome()).presetColor:value(child).sample(0);tx=pen.raw(v,tx,ty,color);}
                    if(brackets)pen.add("]",tx,ty,bracket); ty+=fh+pad;
                }
                // The original direction child uses the X color for both signs.
                if(direction&&affect&&(v.contains("N")||v.contains("S")))pen.center(v.contains("N")?"-":"+",center,ty,affectColor(true));
            }
        } finally { canvas.pop(); }
        return new Layout(child,origin[0],origin[1],scale,size,List.copyOf(text));
    }
    private String childValue(GameProvider game,Frame frame,Child child) {
        if(frame.preview)return switch(child){case X->"500";case Y->"62";case Z->"250";case C->"92/4269";case DIRECTION->"N";case BIOME->"Plains";};
        return switch(child) {
            case X->format(game.player().x);case Y->format(game.player().minY);case Z->format(game.player().z);
            case C->{RenderCounts c=Objects.requireNonNull(game.renderCounts());yield c.unculled+"/"+c.maximum;}
            case BIOME->Objects.requireNonNull(game.biome()).name;case DIRECTION->direction(game.player().yaw);
        };
    }
    private boolean on(Child c) { return settings.children.get(c).enabled; }
    private Ink label(Child c) { ChildSettings s=settings.children.get(c);return new Ink(s.colorEffects.get(ColorOption.LABEL),s.labelColor); }
    private Ink value(Child c) { ChildSettings s=settings.children.get(c);return new Ink(s.colorEffects.get(ColorOption.TEXT),s.textColor); }
    private Ink affectColor(boolean x){ChildSettings s=settings.children.get(Child.DIRECTION);return new Ink(s.colorEffects.get(x?ColorOption.DIRECTION_AFFECT_X:ColorOption.DIRECTION_AFFECT_Z),x?settings.directionAffectXColor:settings.directionAffectZColor);}
    private float labelValue(Pen p,Child c,String v,float x,float y) {
        if(settings.children.get(c).showLabel)x=p.add(c.tag()+": ",x,y,label(c));return p.add(v,x,y,value(c));
    }
    private record Ink(HudColor effect,int fallback){int sample(float position){return effect==null?fallback:effect.at(position);}}
    private record Pen(HudCanvas canvas,List<Text> text,boolean shadow,float metricX,float metricY) {
        float raw(String s,float x,float y,int color){text.add(new Text(s,x-metricX,y-metricY,color,shadow));return canvas.drawText(s,x,y,color,shadow);}
        float add(String s,float x,float y,Ink ink) {
            if(ink.effect!=null&&ink.effect.animated()){for(char ch:s.replaceAll("(?i)\u00a7[0-9A-FK-OR]","").toCharArray()){x=raw(String.valueOf(ch),x,y,alpha(ink.sample(x+y)));if(shadow)x--;}return x;}
            return raw(s,x,y,alpha(ink.sample(x+y)));
        }
        void center(String s,float x,float y,Ink color) { add(s,x-canvas.textWidth(s)/2,y,color); }
        private static int alpha(int color){return (color>>>24)<4?(color&0xffffff)|0x04000000:color;}
    }
    private static void box(HudCanvas c,boolean background,boolean border,float x,float y,Size size,Ink bg,Ink edge,float t) {
        if(!background)return;
        int left=bg.sample((x+size.width)+y),right=bg.sample(x+(y+size.width));
        c.gradient(x,y,size.width,size.height,left,right,right,left);
        if(border) { if(t<.5f||t>3)throw new IllegalArgumentException("borderThickness .5..3");
            float out=t*2;
            // C_02046.m_09606 calculates endpoints before emitting its four quads.
            float leftX=x-out,rightX=x+size.width,outerX=x+size.width+out;
            float topY=y-out,bottomY=y+size.height,outerY=y+size.height+out;
            if(edge.effect!=null&&edge.effect.animated()) {
                // m_12807 materializes all four bounds before m_12803 adds them.
                float x0=x-t,y0=y-t,x1=x+size.width+t,y1=y+size.height+t;
                int tl=edge.sample(x0+y1),tr=edge.sample(x1+y1),br=edge.sample(x1+y0),bl=edge.sample(x0+y0);
                borderQuad(c,leftX,topY,outerX,y,x,y,size,tl,tr,br,bl);borderQuad(c,leftX,bottomY,outerX,outerY,x,y,size,tl,tr,br,bl);
                borderQuad(c,leftX,y,x,bottomY,x,y,size,tl,tr,br,bl);borderQuad(c,rightX,y,outerX,bottomY,x,y,size,tl,tr,br,bl);
            } else {int borderColor=edge.sample(x+y);c.fill(leftX,topY,outerX-leftX,y-topY,borderColor);c.fill(leftX,bottomY,outerX-leftX,outerY-bottomY,borderColor);c.fill(leftX,y,x-leftX,bottomY-y,borderColor);c.fill(rightX,y,outerX-rightX,bottomY-y,borderColor);} }
    }
    private static void borderQuad(HudCanvas c,float x0,float y0,float x1,float y1,float baseX,float baseY,Size s,int tl,int tr,int br,int bl){c.gradient(x0,y0,x1-x0,y1-y0,bilinear(tl,tr,br,bl,(x0-baseX)/s.width,(y0-baseY)/s.height),bilinear(tl,tr,br,bl,(x1-baseX)/s.width,(y0-baseY)/s.height),bilinear(tl,tr,br,bl,(x1-baseX)/s.width,(y1-baseY)/s.height),bilinear(tl,tr,br,bl,(x0-baseX)/s.width,(y1-baseY)/s.height));}
    private static int bilinear(int tl,int tr,int br,int bl,float x,float y){return lerp(lerp(tl,tr,x),lerp(bl,br,x),y);}
    private static int lerp(int a,int b,float t){int out=0;for(int shift=0;shift<32;shift+=8){float x=(a>>>shift&255)*.003921569f,z=(b>>>shift&255)*.003921569f;float v=t>=1?z:t<=0?x:x+(z-x)*t;out|=((int)(v*255+.5f)&255)<<shift;}return out;}
    private static float[] origin(Placement p,Size s,Frame f) {
        if(p.scale<.25f||p.scale>5)throw new IllegalArgumentException("scale .25..5");
        HudPlacement placement=HudPlacement.calculate(p.anchor,f.width,f.height,s.width,s.height,p.x,p.y,p.scale/f.scaleDivisor);
        if(f.positionGridFactor>0)placement=placement.pixelAligned(f.positionGridFactor);
        return new float[]{placement.x(),placement.y()};
    }
}
