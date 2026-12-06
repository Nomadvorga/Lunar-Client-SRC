package dev.lunarmodules.modules.minimap;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudPositionState;
import dev.lunarmodules.core.HudSettings;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Consumer;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** Original Minimap owner and C_03080 composite HUD; native calls end at typed primitives. */
public final class Minimap implements AutoCloseable {
    public static final String ID="MINIMAP";
    public enum Shape { SQUARE, CIRCLE }
    public enum PlayerMarker { NONE, CIRCLE, TRIANGLE, CROSS, HEAD }
    public enum EntityMarker { NONE, CIRCLE, TRIANGLE, HEAD }
    public static final class Settings {
        public int mapWidth=8,mapHeight=8;
        public float mapZoom=1,borderThickness=1,playerMarkerSize=5,entityMarkerOpacity=1,entityMarkerSize=1;
        public Shape mapShape=Shape.SQUARE;
        public boolean rotateWithPlayer=true,fitTextToWidth=true,border=true,compass=true,compassShadow=true,
                entityMarkerShadow=true,showCoordinates=true,presetBiomeColor=true,showAmPm=true,showDistantWaypoints=true;
        public boolean showBiome,showClock,militaryTime;
        public PlayerMarker playerMarkerType=PlayerMarker.TRIANGLE;
        public EntityMarker entityMarkerType=EntityMarker.HEAD;
        public int borderColor=-1627389952,compassColor=-1,playerMarkerColor=-16776961;
        public String fullView="KEY_NONE";
        public void setMapWidth(int value){mapWidth=Math.max(1,Math.min(16,value));}
        public void setMapHeight(int value){mapHeight=Math.max(1,Math.min(16,value));}
        public void setMapZoom(float value){mapZoom=clamp(value,1,2);}
        public void setBorderThickness(float value){borderThickness=clamp(value,1,5);}
        public void setPlayerMarkerSize(float value){playerMarkerSize=clamp(value,1,10);}
        public void setEntityMarkerSize(float value){entityMarkerSize=clamp(value,1,10);}
        public void setEntityMarkerOpacity(float value){entityMarkerOpacity=clamp(value,0,1);}
        private static float clamp(float value,float min,float max){return Math.max(min,Math.min(max,value));}
        void validate(){setMapWidth(mapWidth);setMapHeight(mapHeight);setMapZoom(mapZoom);setBorderThickness(borderThickness);
            setPlayerMarkerSize(playerMarkerSize);setEntityMarkerSize(entityMarkerSize);setEntityMarkerOpacity(entityMarkerOpacity);}
    }
    /** Effects are shared source-aware color samplers; settings store the original constant defaults. */
    public static final class Effects { public HudColor border,compass,player; }
    public record Biome(String name,int color) {}
    @FunctionalInterface public interface Translation { String translate(String key,Object... arguments); }
    public static final class Frame {
        public MapEngine.ViewEntity view,player;
        public String playerSkin;
        public int renderDistance=8,mcVersion;
        public float partialTicks;
        public boolean serverDataPresent,legacyEntityAliasPredicate,fullViewOpen,overlay05478;
        public Biome biome;
        public List<MapMarkers.Entity> entities=List.of();
        public List<MapMarkers.Waypoint> waypoints=List.of();
        public List<MapMarkers.Marker> markers=List.of();
        public boolean waypointsEnabled,markersEnabled;
        public double globalZ;
    }
    public record Footer(String text,Integer color) {}
    private Settings settings=new Settings();
    private final Effects effects=new Effects();
    private final HudSettings hud=new HudSettings();
    private final HudPositionState position;
    private final MapEngine engine; private final MapMask mask; private final Translation translation;
    private final Consumer<Throwable> failures;
    private final Queue<MapSampler.Chunk> changed=new ConcurrentLinkedDeque<>();
    private boolean enabled;private float width,height;private int dimension=Integer.MIN_VALUE;private String worldTime="";
    public Minimap(MapEngine engine,MapMask mask,Translation translation,Consumer<Throwable> failures){
        this.engine=Objects.requireNonNull(engine);this.mask=Objects.requireNonNull(mask);this.translation=Objects.requireNonNull(translation);
        this.failures=Objects.requireNonNull(failures);hud.x=0;hud.y=0;hud.anchor=Anchor.TOP_RIGHT;position=new HudPositionState(hud);
    }
    public Settings settings(){return settings;}public Effects effects(){return effects;}public HudSettings hud(){return hud;}
    public MapEngine engine(){return engine;}public MapMask mask(){return mask;}
    public float width(){return width;}public float height(){return height;}public boolean enabled(){return enabled;}
    public boolean positionLocked(){return !settings.rotateWithPlayer;}
    public void setEnabled(boolean value){if(enabled==value)return;enabled=value;if(value)engine.setup();else engine.clear();}
    public void chunkLoaded(MapSampler.Chunk chunk){if(enabled)changed.add(Objects.requireNonNull(chunk));}
    public void chunkUnloaded(MapSampler.Chunk chunk){if(enabled)engine.unloaded(chunk);}
    public void blockChanged(MapSampler.World world,int x,int y,int z){
        if(enabled&&world!=null){MapSampler.Chunk chunk=world.chunk(x>>4,z>>4);if(chunk!=null)changed.add(chunk);}
    }
    /** C_04576 drains owner chunk events before processing the texture queue. */
    public void renderTick(){if(!enabled)return;while(!changed.isEmpty())engine.changed(changed.remove());engine.flush();}
    public void worldReset(){if(enabled)engine.reset();}
    public void dimensionChanged(MapSampler.World next){if(enabled){engine.reset();dimension=next==null?Integer.MIN_VALUE:next.dimension();}}
    public void saveDimension(MapSampler.World world){if(enabled&&world!=null)try{engine.save(world.dimension());}catch(IOException e){failures.accept(e);}}
    public void profileOpened(RegionCodec.Storage storage){if(enabled)engine.openStorage(storage);}
    public void profileClosed(){
        if(!enabled)return;try{if(dimension!=Integer.MIN_VALUE)engine.closeStorage(dimension);}catch(IOException e){failures.accept(e);}
        finally{dimension=Integer.MIN_VALUE;}
    }
    public boolean fullViewKey(Runnable showScreen){if(enabled){Objects.requireNonNull(showScreen).run();return true;}return false;}
    public void tickTime(long dayTime){
        if(!enabled)return;int day=(int)(dayTime/24000L);
        int hour=((int)((double)((int)((dayTime-day*24000L)/1000L)))+6)%24;
        int minute=(int)(dayTime%1000L/1000.0*60.0);String text;
        if(settings.militaryTime)text=String.format("%02d",hour)+":"+String.format("%02d",minute);
        else {int h=hour%12;if(h==0)h=12;text=String.format("%02d",h)+":"+String.format("%02d",minute);
            if(settings.showAmPm)text+=hour>=12?" PM":" AM";}
        worldTime=translation.translate("worldTime",day,text);
    }
    public String worldTime(){return worldTime;}
    public float zoom(int mapWidth,int mapHeight,int radius){
        float base=settings.mapZoom;if(settings.rotateWithPlayer&&settings.mapShape==Shape.SQUARE)base=Math.max(base,1.0f);
        float result=base+4.5f*(1.0f-radius/14.0f);
        float w=(engine.stats().textureWidth()-16)*result,h=(engine.stats().textureHeight()-16)*result;
        float sx=mapWidth/w,sy=mapHeight/h,max=Math.max(sx,sy);if(max>1.0f)result*=max;return result;
    }
    public HudPlacement render(Canvas canvas,int viewportWidth,int viewportHeight,boolean preview,Frame frame,MapMask.Resolution resolution){
        HudPlacement p=HudPlacement.calculate(hud.anchor,viewportWidth,viewportHeight,width,height,hud.x,hud.y,hud.scale);
        if(hud.positionGridFactor>0)p=p.pixelAligned(hud.positionGridFactor);
        if((!enabled&&!preview)||frame.fullViewOpen||frame.overlay05478)return p;
        canvas.push();try{canvas.scale(hud.scale,hud.scale,hud.scale);paint(canvas,p.x(),p.y(),frame,resolution);}finally{canvas.pop();}return p;
    }
    public void paint(Canvas c,float x,float y,Frame f,MapMask.Resolution resolution){
        Objects.requireNonNull(c,"Native C_00424/C_00536 render primitives required");
        boolean rotates=settings.rotateWithPlayer&&f.view!=null;int radius=Math.max(2,Math.min(14,f.renderDistance*2));
        engine.resize(radius,radius);int w=settings.mapWidth*16,h=settings.mapShape==Shape.SQUARE?settings.mapHeight*16:w;
        float z=zoom(w,h,radius);width=w;height=h+footerHeight(c);float halfW=w/2.0f,halfH=h/2.0f;
        c.push();boolean maskActive=false;
        try{
            mask.begin(c,resolution);maskActive=true;mask.clipRectangle(c,x,y,w,h);c.translate(x+halfW,y+halfH,0);
            c.push();try{
                if(rotates)c.rotate((float)(180.0-f.view.yaw()),0,0,1);
                c.scale(z,z,1);engine.interpolate(f.view,f.partialTicks);drawMap(c,f,true);
                MapMarkers.draw(this,c,f,rotates?(float)(180.0-f.view.yaw()):0,null);
            }finally{c.pop();}
            if(settings.mapShape==Shape.CIRCLE)ring(c,0,0,halfW,0,-1,true);
            mask.end(c);maskActive=false;
            if(f.mcVersion>=33){if(settings.mapShape==Shape.SQUARE)rectangle(c,Pipeline.F00741,-halfW,-halfH,w,h,-16777216);else shapeCircle(c,halfW,-16777216);}
            c.push();try{c.translate(-(x+halfW),-(y+halfH),0);mask.composite(c,x,y,w,h,hud.scale,resolution);}finally{c.pop();}
            if(f.player!=null)player(c,f.view==null?0:(float)f.view.yaw(),rotates,settings.playerMarkerSize,f);
            if(settings.border){
                if(settings.mapShape==Shape.SQUARE){
                    HudColor color=effects.border;int[] colors;
                    if(color!=null&&color.animated()){
                        float b=settings.borderThickness,x0=x-b,y0=y-b,x1=x+width+b,y1=y+height+b;
                        colors=new int[]{color.at(x0+y1),color.at(x1+y1),color.at(x1+y0),color.at(x0+y0)};
                    }else colors=new int[]{sample(color,settings.borderColor,0)};
                    border(c,-halfW,-halfH,w,h,settings.borderThickness,colors);
                }else ring(c,0,0,halfW,halfW-settings.borderThickness,sample(effects.border,settings.borderColor,0),false);
            }
            if(settings.showDistantWaypoints){distant(c,f);c.state(State.M01498);}
            if(settings.compass)compass(c,f);
        }finally{if(maskActive)mask.end(c);c.pop();}
        Footer coordinates=null,biome=null,clock=settings.showClock?new Footer(worldTime,null):null;
        if(settings.showCoordinates)coordinates=new Footer(f.view==null?String.format("%.2f, %.2f, %.2f",0f,0f,0f)
                :String.format("%.2f, %.2f, %.2f",f.view.x(),f.view.y(),f.view.z()),null);
        if(settings.showBiome){Biome b=Objects.requireNonNull(f.biome,"Original biome provider C_02674 required");biome=new Footer(b.name(),settings.presetBiomeColor?b.color():null);}
        footer(c,x,y+h+3.0f,w,coordinates,clock,biome);
    }
    /** C_03082.m_15509; full-view and HUD share this texture and interpolation path. */
    void drawMap(Canvas c,Frame f,boolean centered){
        if(f.view==null)return;engine.updatePlayerChunk(f.view);MapEngine.Stats s=engine.stats();
        c.push();try{
            float x=(int)(s.radiusX()/2.0f)*16,y=(int)(s.radiusZ()/2.0f)*16;
            if(centered){c.translate(-x+16,-y+16,0);c.translate(-engine.offsetX(),-engine.offsetZ(),0);}
            rectangle(c,Pipeline.F00737,0,0,s.textureWidth(),s.textureHeight(),-16777216);
            texture(c,MapEngine.TEXTURE,0,0,s.textureWidth(),s.textureHeight(),0,0,1,1,-1,f.globalZ);
        }finally{c.pop();}
    }
    public void player(Canvas c,float yaw,boolean rotates,float size,Frame f){
        boolean rotation=settings.playerMarkerType==PlayerMarker.TRIANGLE;if(rotation)c.push();
        try{
            if(rotation)c.rotate(rotates?180.0f:yaw,0,0,1);
            int color=sample(effects.player,settings.playerMarkerColor,0);
            switch(settings.playerMarkerType){
                case CIRCLE->circle(c,0,0,size,color);
                case TRIANGLE->triangle(c,size,size/5.0f*8.0f,color);
                case CROSS->{boolean adjust=f.mcVersion>=8&&size!=1.0f;if(adjust)c.translate(2.5,0,0);
                    try{c.lines(size,color,new double[]{-5,0,0,5,0,0,0,-5,0,0,5,0});}finally{if(adjust)c.translate(-2.5,0,0);}}
                case HEAD->{if(f.player!=null&&f.playerSkin!=null){c.state(State.M01498);skin(c,f.playerSkin,-4,-4,-1,true);}}
                case NONE->{}
            }
        }finally{if(rotation)c.pop();}
    }
    int footerHeight(Canvas c){int lines=(settings.showCoordinates?1:0)+(settings.showBiome?1:0)+(settings.showClock?1:0);
        int h=lines*(c.fontHeight()+1);return h==0?0:h+1;}
    void footer(Canvas c,float x,float y,float fitWidth,Footer... lines){
        for(Footer line:lines)if(line!=null){float textWidth=c.componentWidth(line.text(),line.color());c.push();try{
            c.translate(x+width/2.0f,y,0);
            if(textWidth>fitWidth&&settings.fitTextToWidth){float factor=fitWidth/textWidth;c.scale(factor,factor,1);y+=(c.fontHeight()+1)*factor;}
            else y+=c.fontHeight()+.5f;
            c.component(line.text(),line.color(),-textWidth/2.0f-.5f,0,-1,true,false);
        }finally{c.pop();}}
    }
    boolean inside(double x,double z,float angle,double margin){
        double rx=settings.mapWidth/2.0f*16.0f+margin,rz=settings.mapHeight/2.0f*16.0f+margin;
        int w=settings.mapWidth*16,h=settings.mapShape==Shape.SQUARE?settings.mapHeight*16:w;float zoom=zoom(w,h,engine.stats().radiusZ());x*=zoom;z*=zoom;
        if(settings.mapShape!=Shape.SQUARE)return x*x+z*z<=rx*rx;
        double cos=Math.cos(angle),sin=Math.sin(angle),tx=x*cos-z*sin,tz=x*sin+z*cos;return tx>=-rx&&tx<=rx&&tz>=-rz&&tz<=rz;
    }
    private void distant(Canvas c,Frame f){
        float yaw=f.view==null?0:(float)f.view.yaw();float mapHeight=height-footerHeight(c);
        double px=engine.stats().displayedX()+engine.offsetX(),pz=engine.stats().displayedZ()+engine.offsetZ();
        float angle=settings.rotateWithPlayer?(float)Math.toRadians(yaw):(float)Math.PI;
        for(MapMarkers.Waypoint waypoint:f.waypoints)if(waypoint.visible()&&waypoint.shouldRender()&&!inside(waypoint.x()-px,waypoint.z()-pz,-angle,6)){
            float dx=(float)(waypoint.x()-px),dz=(float)(waypoint.z()-pz),a=(float)Math.atan2(dz,dx)-angle;
            if(settings.mapShape==Shape.CIRCLE)circleLabel(c,waypoint.label(),width/2-1,(float)(a+Math.PI),waypoint.color(),waypoint.color().at(0),settings.compassShadow);
            else {a=(float)Math.toDegrees(a)-90;a+=45;a=(a%360+360)%360;edgeLabel(c,waypoint.label(),a%90/90,a,mapHeight,waypoint.color(),waypoint.color().at(0),settings.compassShadow);}
        }
    }
    private void compass(Canvas c,Frame f){
        float h=height-footerHeight(c),yaw=f.view==null?0:(float)f.view.yaw();HudColor effect=effects.compass;int color=settings.compassColor;
        if(!settings.rotateWithPlayer){float halfFont=c.fontHeight()/2.0f;
            centerText(c,"N",0,-h/2-halfFont,effect,color,settings.compassShadow);centerText(c,"W",-width/2,-halfFont,effect,color,settings.compassShadow);
            centerText(c,"S",0,h/2+1-halfFont,effect,color,settings.compassShadow);centerText(c,"E",width/2,-halfFont,effect,color,settings.compassShadow);
        }else if(settings.mapShape==Shape.CIRCLE){float radius=width/2;
            circleLabel(c,"N",radius-1,(float)Math.toRadians(-yaw+90),effect,color,settings.compassShadow);
            circleLabel(c,"E",radius-1,(float)Math.toRadians(-yaw+180),effect,color,settings.compassShadow);
            circleLabel(c,"S",radius-1,(float)Math.toRadians(-yaw+270),effect,color,settings.compassShadow);
            circleLabel(c,"W",radius-1,(float)Math.toRadians(-yaw),effect,color,settings.compassShadow);
        }else{float a=-yaw;a+=45;a-=180;a=(a%360+360)%360;float t=a%90/90;
            edgeLabel(c,"N",t,a,h,effect,color,settings.compassShadow);edgeLabel(c,"E",t,a+90,h,effect,color,settings.compassShadow);
            edgeLabel(c,"S",t,a+180,h,effect,color,settings.compassShadow);edgeLabel(c,"W",t,a+270,h,effect,color,settings.compassShadow);}
    }
    void edgeLabel(Canvas c,String text,float fraction,float angle,float h,HudColor effect,int color,boolean shadow){
        float halfW=width/2,halfH=h/2;angle=(angle%360+360)%360;float x,y;
        if(angle<90){x=-halfW+fraction*width;y=-halfH-4;}else if(angle<180){x=halfW;y=-halfH-4+fraction*h;}
        else if(angle<270){x=halfW-fraction*width;y=halfH-4;}else{x=-halfW;y=halfH-4-fraction*h;}
        centerText(c,text,x,y,effect,color,shadow);
    }
    void circleLabel(Canvas c,String text,float radius,float angle,HudColor effect,int color,boolean shadow){
        float x=(float)(radius*FastMath.cos(angle)-c.textWidth(text)/2.0f),y=(float)(radius*FastMath.sin(angle)-c.fontHeight()/2.0f);
        c.text(text,x,y,sample(effect,color,0),shadow);
    }
    static int sample(HudColor effect,int base,float at){return effect==null?base:effect.at(at);}
    static int alphaFloor(int color){return (color>>>24)<4?color&0xffffff|4<<24:color;}
    static void centerText(Canvas c,String text,float x,float y,HudColor effect,int color,boolean shadow){
        colorText(c,text,x-c.textWidth(text)/2.0f,y,effect,color,shadow);
    }
    static float colorText(Canvas c,String text,float x,float y,HudColor effect,int color,boolean shadow){
        if(effect!=null&&effect.animated()){
            for(char glyph:c.unformatted(text).toCharArray()){x=c.text(String.valueOf(glyph),x,y,alphaFloor(effect.at(x+y)),shadow);if(shadow)x--;}
            return x;
        }
        return c.text(text,x,y,alphaFloor(sample(effect,color,x+y)),shadow);
    }
    /** Typed option transport retaining source keys; original JSON/codec framework remains adapter-owned. */
    public Map<String,Object> save(){
        Map<String,Object> result=new LinkedHashMap<>();result.put("enabled",enabled);
        for(Field field:Settings.class.getFields())try{Object v=field.get(settings);result.put(field.getName(),v instanceof Enum<?> e?e.name().toLowerCase(java.util.Locale.ROOT):v);}catch(IllegalAccessException e){throw new AssertionError(e);}
        result.put("hud",position.save(hud));result.put("scale",hud.scale);return result;
    }
    public void load(Map<String,?> values){
        Settings next=new Settings();
        for(Field field:Settings.class.getFields()){Object value=values.get(field.getName());if(value==null)continue;try{
            if(field.getType()==int.class)field.setInt(next,((Number)value).intValue());else if(field.getType()==float.class)field.setFloat(next,((Number)value).floatValue());
            else if(field.getType()==boolean.class)field.setBoolean(next,(Boolean)value);else if(field.getType()==String.class)field.set(next,(String)value);
            else if(field.getType()==Shape.class)field.set(next,Shape.valueOf(value.toString().toUpperCase(java.util.Locale.ROOT)));
            else if(field.getType()==PlayerMarker.class)field.set(next,PlayerMarker.valueOf(value.toString().toUpperCase(java.util.Locale.ROOT)));
            else if(field.getType()==EntityMarker.class)field.set(next,EntityMarker.valueOf(value.toString().toUpperCase(java.util.Locale.ROOT)));
        }catch(IllegalAccessException e){throw new AssertionError(e);}}
        next.validate();settings=next;Object data=values.get("hud");Map<String,Object> coordinates=new LinkedHashMap<>();
        if(data instanceof Map<?,?> map)map.forEach((k,v)->coordinates.put(k.toString(),v));position.load(hud,coordinates);
        hud.scale=values.get("scale") instanceof Number n?n.floatValue():1;
        setEnabled(Boolean.TRUE.equals(values.get("enabled")));
    }
    public void resetSettings(){settings=new Settings();hud.anchor=Anchor.TOP_RIGHT;position.resetOffsets(hud);hud.scale=1;}
    public void close(){engine.close();mask.close();}
}
