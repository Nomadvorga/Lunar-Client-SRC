package dev.lunarmodules.modules.directionhud;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudColor;
import java.util.*;

/** All four original compass styles with explicit texture/marker rendering services. */
public final class DirectionHud {
    public static final String ID="DIRECTION_HUD";
    public enum Style {
        NORMAL("normal"), LEGACY("legacy"), SIMPLE("simple"), COMPASS("realCompass");
        public final String id; Style(String id){this.id=id;}
    }
    public enum MarkerPosition { ABOVE, BELOW, NONE;public String id(){return name();} }
    public enum ColorOption { BORDER, BACKGROUND, DIRECTION, MARKER }
    public static final class Settings {
        public boolean enabled=true,background,border,showWithTab,textShadow,boldDirections;
        public Style hudStyle=Style.NORMAL;
        public float width=280,borderThickness=.5f,x=0,y=17,scale=1;
        public Anchor anchor=Anchor.TOP_CENTER;
        public boolean showMarker=true,showMarkerValue=true,showTeammates=true,showWaypoints=true,showExternalMarkers=true;
        public int borderColor=-1627389952,backgroundColor=1862270976,directionColor=-1,markerColor=-1;
        public final EnumMap<ColorOption,HudColor> colorEffects=new EnumMap<>(ColorOption.class);
        public MarkerPosition teammates=MarkerPosition.ABOVE,waypoints=MarkerPosition.ABOVE,externalMarkers=MarkerPosition.BELOW;
    }
    public record Entity(double x,double z,double yaw) {}
    public record Frame(int width,int height,boolean preview,boolean tabVisible,Entity player,Entity viewEntity,float scaleDivisor,double positionGridFactor) {
        public Frame(int width,int height,boolean preview,boolean tabVisible,Entity player,Entity viewEntity){this(width,height,preview,tabVisible,player,viewEntity,1,0);}
        public Frame { if(!(scaleDivisor>0)||!Float.isFinite(scaleDivisor))throw new IllegalArgumentException("scale divisor"); }
    }
    public record Waypoint(double x,double z,int color,boolean visible,boolean shouldRender) {}
    /** A user without a live entity can use the last advertised position and avatar ID. */
    public record Teammate(String userId,String team,boolean self,Entity entity,Entity advertisedPosition,String skin,int color) {}
    public record ExternalMarker(double x,double z,String icon,int color) {}
    public record MarkerSnapshot(boolean waypointsEnabled,List<Waypoint> waypoints,String localTeam,List<Teammate> users,
                                 boolean teamViewEnabled,List<Teammate> teamView,boolean externalEnabled,List<ExternalMarker> external) {
        public MarkerSnapshot { waypoints=List.copyOf(waypoints);users=List.copyOf(users);teamView=List.copyOf(teamView);external=List.copyOf(external); }
    }
    public interface MarkerProvider { MarkerSnapshot markers(); }
    /** Texture corners are TL,TR,BR,BL. Atlas dimensions zero select the original 256 atlas helper. */
    public record Texture(String resource,float x,float y,float u,float v,float width,float height,float atlasWidth,float atlasHeight,
                          int topLeft,int topRight,int bottomRight,int bottomLeft) {}
    public interface CompassCanvas extends HudCanvas {
        void texture(Texture texture);
        void rotate(float degrees);
        void triangle(float centerX,float y,float size,int color);
        /** Original m_09583 uses a 30-segment disk and quantized fastSin/fastCos. */
        void circle(float centerX,float centerY,double radius,int color);
        /** Same origin/dimensions as the original skin/avatar helper; adapter owns the texture lookup. */
        void avatar(String userId,String skin,float x,float y,int color,boolean remoteUser);
        void externalIcon(String icon,float x,float y,float radius,int color);
    }
    public record Size(float width,float height) {}
    public record Point(float x,float y) {}
    public record Layout(float x,float y,float scale,Size size,double yaw,boolean rendered) {}
    public final Settings settings;
    public DirectionHud(){this(new Settings());}
    public DirectionHud(Settings settings){this.settings=Objects.requireNonNull(settings);}
    public Size size(){return switch(settings.hudStyle){case NORMAL->new Size(settings.width,29);case LEGACY->new Size(65,12);case SIMPLE->new Size(24,24);case COMPASS->new Size(128,128);};}
    public Layout render(CompassCanvas c,Frame f,MarkerProvider markers) {
        validate();Size size=size();Point pos=origin(f,size);
        double yaw=f.viewEntity!=null?f.viewEntity.yaw:f.player!=null?f.player.yaw:0;
        float scale=settings.scale/f.scaleDivisor;
        if(!settings.enabled||(!f.preview&&!settings.showWithTab&&f.tabVisible))return new Layout(pos.x,pos.y,scale,size,yaw,false);
        c.push(0,0,scale);
        try {
            if(settings.hudStyle!=Style.LEGACY&&settings.background)box(c,size,pos.x,pos.y);
            switch(settings.hudStyle) {
                case NORMAL->normal(c,f,markers,yaw,pos.x,pos.y);
                case LEGACY->legacy(c,yaw,pos.x,pos.y);
                case SIMPLE->{String d=simpleDirection(yaw);coloredText(c,d,pos.x+size.width/2-c.textWidth(d)/2,pos.y+size.height/2-c.fontHeight()/2+1,ColorOption.DIRECTION,settings.directionColor,settings.textShadow);}
                case COMPASS->compass(c,f,markers,yaw,size,pos.x,pos.y);
            }
        } finally { c.pop(); }
        return new Layout(pos.x,pos.y,scale,size,yaw,true);
    }
    public static float normalize(float yaw){float v=yaw-(float)Math.floor(yaw/360f)*360f;return v==360?0:v;}
    public static String simpleDirection(double yaw){return new String[]{"S","SW","W","NW","N","NE","E","SE"}[(int)Math.floor(yaw*4/180+.5)&7];}
    private void normal(CompassCanvas c,Frame f,MarkerProvider provider,double yaw,float x,float y) {
        float heading=normalize((float)yaw),width=settings.width;
        if(settings.showMarkerValue)center(c,Integer.toString((int)heading),x+width/2,y-c.fontHeight()-7,sample(ColorOption.MARKER,settings.markerColor,x+y),settings.textShadow);
        int row=(settings.boldDirections?23:69)-(settings.textShadow?23:0);
        if(settings.showMarker)c.triangle(x+width/2,y-6,6,sample(ColorOption.MARKER,settings.markerColor,x+y));
        float a=width*.25f,b=width-a,middleX=x+a,u=(heading/360f*(966f-218f)+218f)-(b-a)/2-a;
        u++;
        c.texture(new Texture("lunar:icons/compass-modern.png",x,y+3,u,row,a,23,1186,122,0x00ffffff,-1,-1,0x00ffffff));
        c.texture(new Texture("lunar:icons/compass-modern.png",middleX+b-a,y+3,u+b,row,a,23,1186,122,-1,0x00ffffff,0x00ffffff,-1));
        c.texture(new Texture("lunar:icons/compass-modern.png",middleX,y+3,u+a,row,b-a,23,1186,122,-1,-1,-1,-1));
        if(settings.waypoints==MarkerPosition.NONE&&settings.teammates==MarkerPosition.NONE&&settings.externalMarkers==MarkerPosition.NONE)return;
        MarkerSnapshot m=requireMarkers(provider);
        if(f.player!=null&&m.waypointsEnabled&&settings.waypoints!=MarkerPosition.NONE)for(Waypoint w:m.waypoints)if(w.visible&&w.shouldRender) {
            float offset=stripOffset(f.player,w.x,w.z,width,heading,width/2);
            c.circle((x+width/2)+offset,y+(settings.waypoints==MarkerPosition.ABOVE?-4:33),3,0xff000000|(w.color&0xffffff));
        }
        if(settings.teammates!=MarkerPosition.NONE) {
            for(Teammate t:eligible(m))normalTeammate(c,f.player,t,heading,x,y);
            if(m.teamViewEnabled)for(Teammate t:m.teamView)normalTeammate(c,f.player,t,heading,x,y);
        }
        if(m.externalEnabled&&settings.externalMarkers!=MarkerPosition.NONE)for(ExternalMarker e:m.external) {
            Entity player=Objects.requireNonNull(f.player,"Normal external markers require player");
            external(c,e,(x+width/2)+stripOffset(player,e.x,e.z,width,heading,width/2),y+(settings.externalMarkers==MarkerPosition.ABOVE?-4:33));
        }
    }
    private void normalTeammate(CompassCanvas c,Entity player,Teammate t,float heading,float x,float y) {
        Entity position=t.entity!=null?t.entity:t.advertisedPosition;if(position==null)return;
        Objects.requireNonNull(player,"Normal teammates require player");
        float mx=x+settings.width/2+stripOffset(player,position.x,position.z,settings.width-4,heading,settings.width/2);
        float lineX=mx+4,top=y+3,bottom=y+26;
        top+=1;c.fill(lineX,top,lineX+1-lineX,bottom-top,0xff000000|(t.color&0xffffff));
        if(t.entity==null||t.skin!=null)c.avatar(t.userId,t.skin,mx,y+(settings.teammates==MarkerPosition.ABOVE?-10:29),t.color,t.entity==null);
    }
    /** Original float differences, one wrap on each side, and width/2 threshold for teammates. */
    public static float stripOffset(Entity viewer,double x,double z,float span,float heading,float threshold) {
        float dx=(float)(viewer.x-x),dz=(float)(viewer.z-z);
        float bearing=(float)(Math.atan2(dz,dx)*180/Math.PI+90);
        float offset=span*bearing/360-span*heading/360;
        if(offset>threshold)offset-=span;if(offset< -threshold)offset+=span;return offset;
    }
    private void legacy(CompassCanvas c,double yaw,float x,float y) {
        int index=(int)Math.floor((float)(yaw*256.0/360+.5))&255;
        int u=index<128?index:index-128,row=index<128?0:12;
        int directionColor=sample(ColorOption.DIRECTION,settings.directionColor,x+y);
        tex(c,"lunar:icons/compass.png",x,y,u,row,65,12,0,0,-1);
        tex(c,"lunar:icons/compass.png",x,y,u,row+24,65,12,0,0,0xff000000|(directionColor&0xffffff));
        if(settings.showMarker) { coloredText(c,"|",x+32,y+1,ColorOption.MARKER,settings.markerColor,false);coloredText(c,"|",x+32,y+5,ColorOption.MARKER,settings.markerColor,false); }
    }
    private void compass(CompassCanvas c,Frame f,MarkerProvider provider,double yaw,Size size,float x,float y) {
        // Preserve C_03101's own origin/center/rotation/negative-center transforms.
        c.push(x,y,1);
        try {
            tex(c,"lunar:icons/round-compass.png",0,0,0,0,size.width,size.height,size.width,size.height,-1);
            c.push(size.width/2,size.height/2,1);
            try {
                c.rotate((float)yaw);c.push(-size.width/2,-size.height/2,1);
                try {tex(c,"lunar:icons/round-compass-pointer.png",0,0,0,0,size.width,size.height,size.width,size.height,-1);}
                finally {c.pop();}
            } finally {c.pop();}
        } finally {c.pop();}
        if(f.viewEntity==null)return;
        if(!settings.showWaypoints&&!settings.showTeammates&&!settings.showExternalMarkers)return;
        MarkerSnapshot m=requireMarkers(provider);c.push(x,y,1);
        try {
            c.push(size.width/2,size.height/2,1);
            try {
            if(settings.showWaypoints&&m.waypointsEnabled)for(Waypoint w:m.waypoints)if(w.visible&&w.shouldRender) {
                Point p=project(f.viewEntity,w.x,w.z,size);c.circle(p.x,p.y,3,w.color);
            }
            if(settings.showTeammates) {
                for(Teammate t:eligible(m))compassTeammate(c,f.viewEntity,t,size);
                if(m.teamViewEnabled)for(Teammate t:m.teamView)compassTeammate(c,f.viewEntity,t,size);
            }
            if(settings.showExternalMarkers&&m.externalEnabled)for(ExternalMarker e:m.external) {
                Point p=project(f.viewEntity,e.x,e.z,size);external(c,e,p.x,p.y);
            }
            } finally {c.pop();}
        } finally {c.pop();}
    }
    private static void external(CompassCanvas c,ExternalMarker e,float x,float y) {
        c.push(x,y,1);
        try {c.externalIcon(e.icon,0,0,2.5f,e.color);}finally {c.pop();}
    }
    private void compassTeammate(CompassCanvas c,Entity viewer,Teammate t,Size size) {
        Entity pos=t.entity!=null?t.entity:Objects.requireNonNull(t.advertisedPosition,"Compass remote teammate position");
        Point p=project(viewer,pos.x,pos.z,size);
        if(t.entity==null||t.skin!=null)c.avatar(t.userId,t.skin,p.x,p.y,t.color,t.entity==null);
    }
    private static List<Teammate> eligible(MarkerSnapshot m) {
        return m.users.stream().filter(t->!t.self&&(t.team==null||m.localTeam==null||t.team.equals(m.localTeam))).toList();
    }
    private static MarkerSnapshot requireMarkers(MarkerProvider provider) {
        if(provider==null)throw new UnsupportedOperationException("Direction HUD requires a marker provider (including explicit disabled/empty categories)");
        return Objects.requireNonNull(provider.markers(),"marker snapshot");
    }
    private static final double[] COS=new double[8192];
    static {for(int i=0;i<COS.length;i++)COS[i]=Math.cos((double)((float)i/8192f)*Math.PI);}
    public static double fastCos(double radians) {
        int i=(int)((radians/(Math.PI*2))%1.0*16384);if(i<0)i+=16384;return i>=8192?-COS[i-8192]:COS[i];
    }
    public static Point project(Entity viewer,double x,double z,Size s) {
        double angle=Math.atan2(viewer.z-z,viewer.x-x)-Math.PI/2;
        return new Point((float)((s.width/2-2)*fastCos(angle-Math.PI/2)),(float)((s.height/2-2)*-fastCos(angle)));
    }
    private static void tex(CompassCanvas c,String r,float x,float y,float u,float v,float w,float h,float aw,float ah,int color) {
        c.texture(new Texture(r,x,y,u,v,w,h,aw,ah,color,color,color,color));
    }
    private static int textColor(int color){return (color>>>24)<4?(color&0xffffff)|0x04000000:color;}
    private int sample(ColorOption option,int fallback,float position){HudColor effect=settings.colorEffects.get(option);return effect==null?fallback:effect.at(position);}
    private void coloredText(HudCanvas c,String text,float x,float y,ColorOption option,int fallback,boolean shadow) {
        HudColor effect=settings.colorEffects.get(option);
        if(effect!=null&&effect.animated()){for(char ch:text.replaceAll("(?i)\u00a7[0-9A-FK-OR]","").toCharArray()){x=c.drawText(String.valueOf(ch),x,y,textColor(effect.at(x+y)),shadow);if(shadow)x--;}}
        else c.text(text,x,y,textColor(sample(option,fallback,x+y)),shadow);
    }
    private static void center(HudCanvas c,String s,float x,float y,int color,boolean shadow){c.text(s,x-c.textWidth(s)/2,y,textColor(color),shadow);}
    private void box(HudCanvas c,Size s,float x,float y) {
        int left=sample(ColorOption.BACKGROUND,settings.backgroundColor,(x+s.width)+y),right=sample(ColorOption.BACKGROUND,settings.backgroundColor,x+(y+s.width));
        c.gradient(x,y,s.width,s.height,left,right,right,left);if(!settings.border)return;float t=settings.borderThickness;
        float out=t*2;HudColor effect=settings.colorEffects.get(ColorOption.BORDER);
        float leftX=x-out,rightX=x+s.width,outerX=x+s.width+out;
        float topY=y-out,bottomY=y+s.height,outerY=y+s.height+out;
        if(effect!=null&&effect.animated()) {
            float x0=x-t,y0=y-t,x1=x+s.width+t,y1=y+s.height+t;
            int tl=effect.at(x0+y1),tr=effect.at(x1+y1),br=effect.at(x1+y0),bl=effect.at(x0+y0);
            borderQuad(c,leftX,topY,outerX,y,x,y,s,tl,tr,br,bl);borderQuad(c,leftX,bottomY,outerX,outerY,x,y,s,tl,tr,br,bl);
            borderQuad(c,leftX,y,x,bottomY,x,y,s,tl,tr,br,bl);borderQuad(c,rightX,y,outerX,bottomY,x,y,s,tl,tr,br,bl);
        } else {int color=sample(ColorOption.BORDER,settings.borderColor,x+y);c.fill(leftX,topY,outerX-leftX,y-topY,color);c.fill(leftX,bottomY,outerX-leftX,outerY-bottomY,color);c.fill(leftX,y,x-leftX,bottomY-y,color);c.fill(rightX,y,outerX-rightX,bottomY-y,color);}
    }
    private static void borderQuad(HudCanvas c,float x0,float y0,float x1,float y1,float baseX,float baseY,Size s,int tl,int tr,int br,int bl){c.gradient(x0,y0,x1-x0,y1-y0,bilinear(tl,tr,br,bl,(x0-baseX)/s.width,(y0-baseY)/s.height),bilinear(tl,tr,br,bl,(x1-baseX)/s.width,(y0-baseY)/s.height),bilinear(tl,tr,br,bl,(x1-baseX)/s.width,(y1-baseY)/s.height),bilinear(tl,tr,br,bl,(x0-baseX)/s.width,(y1-baseY)/s.height));}
    private static int bilinear(int tl,int tr,int br,int bl,float x,float y){return lerp(lerp(tl,tr,x),lerp(bl,br,x),y);}
    private static int lerp(int a,int b,float t){int out=0;for(int shift=0;shift<32;shift+=8){float x=(a>>>shift&255)*.003921569f,z=(b>>>shift&255)*.003921569f;float v=t>=1?z:t<=0?x:x+(z-x)*t;out|=((int)(v*255+.5f)&255)<<shift;}return out;}
    private Point origin(Frame f,Size s) {
        HudPlacement placement=HudPlacement.calculate(settings.anchor,f.width,f.height,s.width,s.height,settings.x,settings.y,settings.scale/f.scaleDivisor);
        if(f.positionGridFactor>0)placement=placement.pixelAligned(f.positionGridFactor);
        return new Point(placement.x(),placement.y());
    }
    private void validate(){if(settings.width<168||settings.width>448)throw new IllegalArgumentException("width 168..448");
        if(settings.scale<.25f||settings.scale>5)throw new IllegalArgumentException("scale .25..5");
        if(settings.borderThickness<.5f||settings.borderThickness>3)throw new IllegalArgumentException("borderThickness .5..3");}
}
