package dev.lunarmodules.modules.minimap;

import dev.lunarmodules.core.HudColor;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** C_03084/85/86 marker geometry and C_03088/89/90 filtering, in their original provider order. */
public final class MapMarkers {
    private MapMarkers() {}
    public record Point(float x,float y) {}
    @FunctionalInterface public interface NativeDistance { double to(double x,double y,double z); }
    public record Entity(double x,double y,double z,double yaw,boolean sameAsPlayer,boolean invisibleToPlayer,
                         boolean removed,int ticksExisted,boolean living,boolean excluded00767,boolean playerLike,
                         String type,String skin,int primaryEggColor,int secondaryEggColor,NativeDistance distance) {
        public Entity {Objects.requireNonNull(distance,"Native C_00746.m_02116 distance bridge required");}
    }
    public record Waypoint(String name,String label,double x,double y,double z,boolean visible,boolean shouldRender,
                           int rawColor,HudColor color,String server,String world) {
        public Waypoint {Objects.requireNonNull(name);Objects.requireNonNull(label);if(color==null)color=HudColor.constant(rawColor);}
    }
    public enum Flag { NORMAL,DANGER,INFO,INTEREST }
    /** Animation comes from the separately owned Markers module. Its snapshot/tick service is a cross-module input. */
    public record Marker(double x,double z,Flag flag,float opacity,boolean animate,boolean animationActive,
                         float animationOpacity,float animationScale,int normalColor,int dangerColor,int infoColor,int interestColor,
                         List<String> tooltip) {
        public Marker {tooltip=List.copyOf(tooltip);}
    }
    public enum Kind { ENTITY,WAYPOINT,MARKER }
    public record Hit(Kind kind,Object value,float width,float height) {}
    private static final Map<String,String> ALIASES=Map.of("entityhorse","horse","pigzombie","zombie_pigman","cavespider","cave_spider",
            "lavaslime","magma_cube","enderdragon","ender_dragon","witherboss","wither","mushroomcow","mooshroom",
            "snowman","snow_golem","ozelot","ocelot","villagergolem","iron_golem");
    public static Hit draw(Minimap owner,Canvas c,Minimap.Frame f,float rotation,Point mouse){
        if(f.player==null||owner.engine().currentWorld()==null)return null;
        MapEngine engine=owner.engine();MapEngine.Stats s=engine.stats();Minimap.Settings o=owner.settings();
        int radius=Math.max(s.radiusX(),s.radiusZ());float maxDistance=radius*16*(radius*16);Hit[] selected={null};
        if(o.entityMarkerType!=Minimap.EntityMarker.NONE&&!f.serverDataPresent)for(Entity e:f.entities){
            if(e.sameAsPlayer()||e.invisibleToPlayer()||e.removed()||e.ticksExisted()<=2||!e.living()||e.excluded00767()
                    ||!(e.distance().to(s.displayedX(),e.y(),s.displayedZ())<=maxDistance)||!(Math.abs(e.y()-f.player.y())<20.0))continue;
            project(engine,e.x(),e.z(),o.entityMarkerSize,o.entityMarkerSize,mouse,selected,new Hit(Kind.ENTITY,e,o.entityMarkerSize,o.entityMarkerSize),
                    (x,z)->entity(owner,c,f,e,rotation,x,z));
        }
        if(f.waypointsEnabled)for(Waypoint w:f.waypoints){double dx=w.x()-s.displayedX(),dz=w.z()-s.displayedZ();
            if(!w.visible()||!w.shouldRender()||!(dx*dx+dz*dz<=maxDistance))continue;
            project(engine,w.x(),w.z(),9,9,mouse,selected,new Hit(Kind.WAYPOINT,w,9,9),(x,z)->{
                String label=w.name().isEmpty()?" ":w.name().substring(0,1).toUpperCase();
                c.push();try{c.translate(x,z,0);c.rotate(-rotation,0,0,1);c.translate(-c.textWidth(label)/2.0f,-4,0);
                    c.text(label,0,0,w.rawColor(),o.compassShadow);}finally{c.pop();}
            });
        }
        if(f.markersEnabled)for(Marker m:f.markers){double dx=m.x()-s.displayedX(),dz=m.z()-s.displayedZ();if(!(dx*dx+dz*dz<=maxDistance))continue;
            project(engine,m.x(),m.z(),8,8,mouse,selected,new Hit(Kind.MARKER,m,8,8),(x,z)->{
                c.push();try{c.translate(x,z,0);c.rotate(-rotation,0,0,1);c.scale(1.5f,1.5f,1);c.state(State.M01248);c.state(State.M01245);
                    c.state(State.M01244);float opacity=m.opacity();if(m.animate()&&m.animationActive()){opacity=m.animationOpacity()*opacity;c.scale(m.animationScale(),m.animationScale(),1);}
                    marker(c,m,2,opacity);
                }finally{c.pop();}
            });
        }
        return selected[0];
    }
    private static void project(MapEngine engine,double x,double z,float w,float h,Point mouse,Hit[] selected,Hit hit,java.util.function.BiConsumer<Float,Float> draw){
        engine.project(x,z,(px,pz)->{draw.accept(px,pz);if(mouse!=null&&mouse.x()>=px-w/2&&mouse.x()<=px+w/2&&mouse.y()>=pz-h/2&&mouse.y()<=pz+h/2)selected[0]=hit;});
    }
    private static void entity(Minimap owner,Canvas c,Minimap.Frame f,Entity e,float angle,float x,float z){
        Minimap.Settings o=owner.settings();c.push();try{
            c.translate(x,z,0);c.rotate(-angle,0,0,1);
            if(e.playerLike()&&f.serverDataPresent)return;
            boolean rotates=o.entityMarkerType==Minimap.EntityMarker.TRIANGLE;if(rotates)c.push();
            try{
                if(rotates){c.rotate(angle,0,0,1);c.rotate((float)e.yaw(),0,0,1);}
                float size=o.entityMarkerSize;
                int primary=(e.primaryEggColor()==-1?0:e.primaryEggColor())&0xffffff|(int)(o.entityMarkerOpacity*255f)<<24;
                int secondary=(e.secondaryEggColor()==-1?0:e.secondaryEggColor())&0xffffff|(int)(o.entityMarkerOpacity*255f)<<24;
                switch(o.entityMarkerType){
                    case CIRCLE->{if(o.entityMarkerShadow)circle(c,0,0,size+.5f,secondary);circle(c,0,0,size,primary);}
                    case TRIANGLE->{float h=size/5f*8f;if(o.entityMarkerShadow)triangle(c,size+.5f,h+.5f,secondary);triangle(c,size,h,primary);}
                    case HEAD->{String type=e.type();if(type!=null||e.playerLike()){
                        if(!e.playerLike()&&f.legacyEntityAliasPredicate&&ALIASES.containsKey(type))type=ALIASES.get(type);
                        String resource=e.playerLike()?e.skin():"lunar:mobs/"+type+".png";
                        if(resource!=null){int alpha=(int)(Math.max(0f,Math.min(1f,1f-(float)Math.abs(e.y()-f.player.y())/20f))*255f);
                            int color=0xffffff|alpha<<24;float factor=o.entityMarkerSize/10.0f*2.0f;c.push();try{
                                c.scale(factor,factor,1);c.translate(-4,-4,0);
                                if(e.playerLike())skin(c,resource,0,0,color,true);else texture(c,resource,-4,-4,8,8,0,0,1,1,color,f.globalZ);
                            }finally{c.pop();}}
                    }}
                    case NONE->{}
                }
            }finally{if(rotates)c.pop();}
        }finally{c.pop();}
    }
    static int opacity(int color,float value){float alpha=(color>>24&255)/255.0f;alpha+=(1.0f-alpha)*value;return color&0xffffff|(int)(alpha*255f)<<24;}
    private static void square(Canvas c,float size,int color){c.mesh(new Mesh(Pipeline.F00746,null,Mode.IMMEDIATE,List.of(v(-size,size,0,color),v(size,size,0,color),v(size,-size,0,color),v(-size,-size,0,color))));}
    static void marker(Canvas c,Marker m,float size,float alpha){
        c.push();try{switch(m.flag()){
            case NORMAL->{c.rotate(45,0,0,1);square(c,size,opacity(m.normalColor(),alpha));}
            case DANGER->{c.push();try{c.translate(-.5,-1.5,0);size*=1.5f;int color=opacity(m.dangerColor(),alpha);
                c.mesh(new Mesh(Pipeline.F00737,null,Mode.IMMEDIATE,List.of(v(-size,size,0,color),v(size,size,0,color),v(0,size-Math.sqrt(3.0)*size,0,color))));
                c.translate(-.35f,-1.25,0);c.scale(.65f,.65f,1);c.state(State.M01243);c.text("!",0,0,opacity(-1107296256,alpha),false);
            }finally{c.pop();}}
            case INFO,INTEREST->{c.push();try{c.scale(1.25f,1.25f,1);c.rotate(45,0,0,1);square(c,size,opacity(1610612736,alpha*.5f));}finally{c.pop();}
                c.push();try{boolean info=m.flag()==Flag.INFO;c.scale(info?.8f:.65f,info?.8f:.65f,1);c.translate(info?-.5:-2.5,info?-3.5:-3,0);
                    c.state(State.M01243);c.text(info?"!":"?",0,0,opacity(info?m.infoColor():m.interestColor(),alpha),false);
                }finally{c.pop();}}
        }}finally{c.pop();}
    }
}
