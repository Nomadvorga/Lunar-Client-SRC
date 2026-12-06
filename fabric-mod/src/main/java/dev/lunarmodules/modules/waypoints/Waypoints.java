package dev.lunarmodules.modules.waypoints;

import java.util.*;
import java.util.function.*;
import java.util.random.RandomGenerator;
import dev.lunarmodules.modules.waypoints.Waypoint.*;

/** Waypoints event policy and recovered label/beacon/block geometry. */
public final class Waypoints {
    public static final String ID="WAYPOINTS";
    public final Settings settings=new Settings();
    public boolean visible=true;
    private long lastDeath;
    private final List<Label> labels=new ArrayList<>();
    private final WaypointManager manager;
    public Waypoints(WaypointManager manager){this.manager=Objects.requireNonNull(manager);}
    public static final class Settings {
        public boolean enabled=true,waypointBeams=true,boxBorder=true,highlightWaypointBlock=true,waypointShowDistance=true;
        public boolean deathWaypoint=true,limitDeathWaypoints=true,addWaypointsFromChat=true,confirmDelete=true;
        public boolean textShadow,onlyShowWhenLookingNear,showIcons;
        public float boxPadding=4,highlightWaypointBlockLineWidth=4,labelScale=1,iconScale=1.5f;
        public int maxDeathWaypoints=3;
        public String addWaypoint="N",toggleWaypoints="M";
        public Map<String,Object> save(){return Json.map("enabled",enabled,"options",Json.map("waypointBeams",waypointBeams,"boxBorder",boxBorder,"boxPadding",boxPadding,"highlightWaypointBlock",highlightWaypointBlock,"highlightWaypointBlockLineWidth",highlightWaypointBlockLineWidth,"waypointShowDistance",waypointShowDistance,"textShadow",textShadow,"deathWaypoint",deathWaypoint,"limitDeathWaypoints",limitDeathWaypoints,"maxDeathWaypoints",maxDeathWaypoints,"onlyShowWhenLookingNear",onlyShowWhenLookingNear,"showIcons",showIcons,"labelScale",labelScale,"iconScale",iconScale,"addWaypointsFromChat",addWaypointsFromChat,"confirmDelete",confirmDelete,"addWaypoint",addWaypoint,"toggleWaypoints",toggleWaypoints));}
        public void load(Map<String,Object> input){enabled=b(input,"enabled",true);var o=input.get("options") instanceof Map<?,?>?Json.object(input.get("options")):Map.<String,Object>of();waypointBeams=b(o,"waypointBeams",true);boxBorder=b(o,"boxBorder",true);highlightWaypointBlock=b(o,"highlightWaypointBlock",true);waypointShowDistance=b(o,"waypointShowDistance",true);deathWaypoint=b(o,"deathWaypoint",true);limitDeathWaypoints=b(o,"limitDeathWaypoints",true);addWaypointsFromChat=b(o,"addWaypointsFromChat",true);confirmDelete=b(o,"confirmDelete",true);textShadow=b(o,"textShadow",false);onlyShowWhenLookingNear=b(o,"onlyShowWhenLookingNear",false);showIcons=b(o,"showIcons",false);boxPadding=n(o,"boxPadding",4,1,8);highlightWaypointBlockLineWidth=n(o,"highlightWaypointBlockLineWidth",4,1.5f,7.5f);labelScale=n(o,"labelScale",1,.1f,2);iconScale=n(o,"iconScale",1.5f,.1f,3);maxDeathWaypoints=(int)n(o,"maxDeathWaypoints",3,1,20);if(o.get("addWaypoint")!=null)addWaypoint=Json.text(o.get("addWaypoint"));if(o.get("toggleWaypoints")!=null)toggleWaypoints=Json.text(o.get("toggleWaypoints"));}
        static boolean b(Map<String,Object> o,String k,boolean d){return o.get(k)==null?d:Json.bool(o.get(k));}
        static float n(Map<String,Object> o,String k,float d,float min,float max){if(o.get(k)==null)return d;float v=(float)Json.number(o.get(k));return Float.isFinite(v)&&v>=min&&v<=max?v:d;}
    }
    public record Entity(double x,double y,double z,float eyeHeight,float headYaw,float pitch,double boundingMinY) {}
    /** C_01912.m_08639 is external world/replay identity policy, never guessed from a label. */
    public record Context(boolean suppressed,boolean worldPresent,int dimension,String server,Predicate<String> worldMatches,
                          boolean skyBlockModule,SkyBlock skyBlockLocation,Entity view,Entity player,
                          Vec3 camera,int minimumBuildHeight,boolean shaders,boolean beaconIntegration,
                          ColorOption.Context colors) {
        public Context {Objects.requireNonNull(server);Objects.requireNonNull(worldMatches);}
    }
    public record Label(Projection.Screen position,Waypoint waypoint) {}
    public List<Label> labels(){return List.copyOf(labels);}
    public boolean shouldRender(Waypoint w,Context c){return !c.suppressed&&c.worldPresent&&c.worldMatches.test(w.world)&&(w.dimension==-999||c.dimension==w.dimension)&&(w.skyBlockWaypoint||w.server.equals(c.server))&&(!w.skyBlockWaypoint||c.skyBlockModule)&&(!w.skyBlockWaypoint||c.skyBlockLocation==w.skyBlockLocation)&&(!w.deathWaypoint||settings.deathWaypoint);}
    public List<Waypoint> filtered(Context c){
        if(c.view==null||c.suppressed)return List.of();var out=new ArrayList<>(manager.waypoints);
        out.removeIf(w->{if(w.visible&&shouldRender(w,c)){if(w.distance==-1)w.distance=distance(w,c.view);return false;}return true;});return out;
    }
    public void tick(Context c){if(!settings.enabled||c.view==null)return;for(Waypoint w:new ArrayList<>(manager.waypoints))if(w.visible&&shouldRender(w,c))w.distance=distance(w,c.view);}
    public void toggle(){visible=!visible;}
    public void addKey(boolean playerPresent,Runnable openAddScreen){if(playerPresent)Objects.requireNonNull(openAddScreen).run();}
    public void death(Context c,String world,String translatedPrefix,boolean serverHandles,LongSupplier milliseconds,RandomGenerator random){
        if(!settings.enabled)return;
        if(milliseconds.getAsLong()-lastDeath>=1000){lastDeath=milliseconds.getAsLong();Entity p=Objects.requireNonNull(c.player);Waypoint w=new Waypoint(translatedPrefix+manager.totalDeaths.getAndIncrement(),new Vec3(p.x,p.boundingMinY,p.z),world,c.server,milliseconds.getAsLong());w.dimension=c.dimension;w.handledByServer=serverHandles;w.deathWaypoint=true;w.renderConfig=new RenderConfig();w.renderConfig.color.randomize(Objects.requireNonNull(random));manager.add(w);trimDeaths();}
    }
    public void maximumDeaths(int value){if(value<1||value>20)throw new IllegalArgumentException("maxDeathWaypoints [1,20]");settings.maxDeathWaypoints=value;trimDeaths();}
    public void trimDeaths(){if(settings.limitDeathWaypoints){List<Waypoint> deaths=manager.waypoints.stream().filter(w->w.deathWaypoint).sorted(Comparator.comparingLong(w->w.addedAtMs)).toList();int excess=deaths.size()-settings.maxDeathWaypoints;for(int i=0;i<excess;i++)manager.remove(deaths.get(i));}}
    public enum Batch {BEACON_F_00762,BLOCK_F_00765}
    public enum State {M_01245,M_01247,M_01498}
    /** Exact native matrix/font/GPU primitives. A backend must implement every requested primitive. */
    public interface Backend {
        void push();void pop();void translate(double x,double y,double z);void scale(float x,float y,float z);
        void state(State state);void basicShader(boolean push);void beacon(boolean begin);
        void select(Batch batch);void begin();void vertex(double x,double y,double z,float r,float g,float b,float a);
        void packedVertex(double x,double y,double z,int argb);void endBatched();
        void beginLines(float width,boolean throughWalls);void lineColor(int argb);void line(double x,double y,double z,double x2,double y2,double z2);void endLines();
        float textWidth(String text);float currentUiScale();float drawText(String text,float x,float y,int argb,boolean shadow);
        void rectangle(float x,float y,float width,float height,int argb);
    }
    public void world(Context c,Projection projection,Backend b){
        if(!settings.enabled)return;labels.clear();if(!visible)return;
        List<Waypoint> list=filtered(c);
        for(Waypoint w:list)if(w.renderConfig.showText&&(!settings.onlyShowWhenLookingNear||lookingNear(Objects.requireNonNull(c.player),w))){Projection.Screen s=Objects.requireNonNull(projection,"C_04818 projection matrices").project(w.location.x(),w.location.y()+2,w.location.z());if(s!=null)labels.add(new Label(s,w));}
        if(settings.waypointBeams){Objects.requireNonNull(b,"C_00424 beacon backend");if(c.shaders)b.basicShader(true);if(c.beaconIntegration)b.beacon(true);for(Waypoint w:list)beam(b,w,c);if(c.beaconIntegration)b.beacon(false);if(c.shaders)b.basicShader(false);b.state(State.M_01498);}
    }
    public void overlay(Context c,double displayScale,Backend b){if(!settings.enabled)return;for(Label label:labels)label(b,label,c,displayScale);}
    public void blocks(Context c,Backend b){if(!settings.enabled)return;for(Waypoint w:filtered(c))if(settings.highlightWaypointBlock&&w.effectiveConfig().highlightBlock){Objects.requireNonNull(b,"C_04228 block backend");Vec3 cam=Objects.requireNonNull(c.camera);b.push();b.translate(-cam.x(),-cam.y(),-cam.z());int x=(int)Math.floor(w.location.x()),y=(int)Math.floor(w.location.y()-1),z=(int)Math.floor(w.location.z());block(b,x,y,z,x+1,y+1,z+1,0x22000000|w.effectiveConfig().color.at(0,c.colors)&0xffffff,settings.highlightWaypointBlockLineWidth);b.pop();}}
    private void label(Backend b,Label label,Context c,double ds){
        Objects.requireNonNull(b,"C_00536 native font");Waypoint w=label.waypoint;String text=w.name.isBlank()?"":w.name;
        if(settings.waypointShowDistance&&w.effectiveConfig().showDistance)text+=(w.name.isBlank()?"":" ")+"["+(int)w.distance+"m]";
        float half=round(ds,b.textWidth(text)/2f);b.push();b.translate(round(ds,label.position.x()),round(ds,label.position.y()),0);float ui=b.currentUiScale();b.scale(1f/ui,1f/ui,1f/ui);float ls=settings.labelScale;b.scale(ls,ls,ls);
        float pad=settings.boxPadding,x=-half-pad,y=-pad,width=half*2f+pad*2f,height=8f+pad*2f,rx=round(ds,x),ry=round(ds,y);
        int color=w.effectiveConfig().color.at(0,c.colors);float fade=(float)Math.max(0,Math.min(10,distance(w,Objects.requireNonNull(c.player))-4))/10f;
        int bg=(int)(.4f*fade*255f)<<24,border=(int)(fade*255f)<<24|color&0xffffff;
        if(settings.boxBorder)bordered(b,rx,y,width,height,.5f,border,bg);else b.rectangle(rx,ry,width,height,bg);
        int fg=(int)Math.max(4f,fade*255f)<<24|0xffffff;b.state(State.M_01245);b.drawText(text,-half,0,fg,settings.textShadow);b.state(State.M_01247);
        if(settings.showIcons){float scale=settings.iconScale;b.scale(1f/ls,1f/ls,1f/ls);b.scale(scale,scale,scale);String first=Character.toString(Character.toUpperCase(text.charAt(0)));float h=round(ds,b.textWidth(first)/2f),iw=h*2f+pad*2f,iy=y-height,ix=-h-pad;if(settings.boxBorder){iy-=.5f;bordered(b,ix,iy,iw,height,.5f,border,bg);}else b.rectangle(ix,iy,iw,height,bg);b.state(State.M_01245);b.drawText(first,-h,-height,fg,settings.textShadow);b.state(State.M_01247);}
        b.pop();
    }
    static void bordered(Backend b,float x,float y,float w,float h,float t,int border,int fill){b.rectangle(x,y,w,h,fill);b.rectangle(x-t,y-t,w+t*2f,t,border);b.rectangle(x-t,y+h,w+t*2f,t,border);b.rectangle(x-t,y,t,h,border);b.rectangle(x+w,y,t,h,border);}
    public static float round(double scale,double value){return (float)(Math.round(value*scale)/scale);}
    public static double distance(Waypoint w,Entity e){double x=w.location.x()-e.x,y=w.location.y()-e.y,z=w.location.z()-e.z;return Math.sqrt(x*x+y*y+z*z);}
    public static float wrap(float value){value%=360;if(value>=180)value-=360;if(value< -180)value+=360;return value;}
    public static boolean lookingNear(Entity player,Waypoint w){double x=w.location.x()-player.x,y=w.location.y()-player.y-player.eyeHeight+2,z=w.location.z()-player.z,h=Math.sqrt(x*x+z*z);float yaw=wrap((float)Math.toDegrees(Math.atan2(-x,z))),pitch=(float)-Math.toDegrees(Math.atan2(y,h));return Math.abs(wrap(yaw-wrap(player.headYaw)))<=20&&Math.abs(pitch-player.pitch)<=20;}
    private static final double[] COS=new double[8192];
    static {for(int i=0;i<COS.length;i++)COS[i]=Math.cos(i/8192f*Math.PI);}
    public static double cos(double angle){int i=(int)(angle/(Math.PI*2)%1*16384);if(i<0)i+=16384;return i>=8192?-COS[i-8192]:COS[i];}
    public static double sin(double angle){return cos(angle-Math.PI/2);}
    private static void v(Backend b,float x,float y,float z,float r,float g,float blue,float a){b.vertex(x,y,z,r,g,blue,a);}
    public static void beam(Backend b,Waypoint w,Context c){
        Vec3 camera=Objects.requireNonNull(c.camera);b.push();double x=(float)w.location.x()-camera.x(),z=(float)w.location.z()-camera.z();b.translate((float)x,(float)-camera.y(),(float)z);b.select(Batch.BEACON_F_00762);
        RenderConfig cfg=w.effectiveConfig();int color=cfg.color.at(0,c.colors);float r=(color>>16&255)/255f,g=(color>>8&255)/255f,blue=(color&255)/255f;
        if(cfg.showBeam){float bottom=.75f,top=0,height=(float)Math.max(w.location.y(),Math.min(Math.abs(c.minimumBuildHeight)+Objects.requireNonNull(c.player).y+50,256)),alpha=.6f*((float)Math.max(0,Math.min(60,w.distance-4))/60f),angle=(float)(Math.PI*2)/20,step=(top-bottom)/1,dy=height/1,radius=bottom,y=c.minimumBuildHeight;
            b.begin();for(int i=0;i<20;i++){float s=(float)sin(i*angle),co=(float)cos(i*angle),ns=(float)sin((i+1)*angle),nc=(float)cos((i+1)*angle);v(b,s*(radius+step),y+dy,co*(radius+step),r,g,blue,alpha);v(b,s*radius,y,co*radius,r,g,blue,alpha);v(b,ns*radius,y,nc*radius,r,g,blue,alpha);}b.endBatched();}
        if(!cfg.highlightBlock){b.select(Batch.BEACON_F_00762);b.translate(0,(float)(w.location.y()+.001f),0);ring(b,.85f,.78f,52,r,g,blue,.85f);}b.pop();
    }
    public static void ring(Backend b,float outer,float inner,int segments,float r,float g,float blue,float alpha){float a=0,step=-(float)((Math.PI*2)/segments),x=0,z=0;b.begin();for(int i=0;i<segments;i++){float c=(float)cos(a),s=(float)sin(a),nc=(float)cos(a+step),ns=(float)sin(a+step);a+=step;v(b,x+c*inner,0,z+s*inner,r,g,blue,alpha);v(b,x+c*outer,0,z+s*outer,r,g,blue,alpha);v(b,x+nc*inner,0,z+ns*inner,r,g,blue,alpha);v(b,x+nc*inner,0,z+ns*inner,r,g,blue,alpha);v(b,x+c*outer,0,z+s*outer,r,g,blue,alpha);v(b,x+nc*outer,0,z+ns*outer,r,g,blue,alpha);}b.endBatched();}
    private static final int[] FILL={0,2,4,6,5,7,1,3,6,4,2,0,3,1,7,5,2,6,7,3,2,3,7,6,0,4,5,1,0,1,5,4,0,2,1,3,5,7,4,6,3,1,2,0,6,4,7,5};
    private static final int[] EDGES={0,4,4,5,5,1,0,1,2,6,6,7,7,3,2,3,0,2,4,6,1,3,5,7};
    public static void block(Backend b,double x,double y,double z,double X,double Y,double Z,int color,float width){b.select(Batch.BLOCK_F_00765);b.begin();for(int mask:FILL)b.packedVertex((mask&4)==0?x:X,(mask&2)==0?y:Y,(mask&1)==0?z:Z,color);b.endBatched();b.beginLines(width,true);b.lineColor(0xff000000|color);for(int i=0;i<EDGES.length;i+=2){int a=EDGES[i],e=EDGES[i+1];b.line((a&4)==0?x:X,(a&2)==0?y:Y,(a&1)==0?z:Z,(e&4)==0?x:X,(e&2)==0?y:Y,(e&1)==0?z:Z);}b.endLines();}
    public record DisplayScale(int width,int height,double exactWidth,double exactHeight,int scaledWidth,int scaledHeight,int factor) {
        public static DisplayScale calculate(int width,int height,int guiScale,boolean unicode,int version,boolean custom,double customScale){int w=(int)(width/(custom?customScale:1)),h=(int)(height/(custom?customScale:1)),factor=1,target=guiScale==0?1000:guiScale;while(factor<target&&w/(factor+1)>=320&&h/(factor+1)>=240)factor++;if(unicode&&factor%2!=0){if(version>=6)factor++;else if(factor!=1)factor--;}if(custom){factor=(int)(factor*customScale);w=width;h=height;}double ew=(double)w/factor,eh=(double)h/factor;return new DisplayScale(width,height,ew,eh,ceil(ew),ceil(eh),factor);}
        static int ceil(double value){int n=(int)value;return value>n?n+1:n;}
    }
}
