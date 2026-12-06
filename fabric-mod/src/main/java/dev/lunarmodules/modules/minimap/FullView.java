package dev.lunarmodules.modules.minimap;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** C_02142 pan/zoom/hover/drag controller and C_02143 full-view shell geometry. */
public final class FullView {
    public record Rectangle(float x,float y,float width,float height){}
    public record Controls(Rectangle maximize,Rectangle back,Rectangle addWaypoint,String maximizeTexture,String backTexture){}
    public record Location(double x,double y,double z){}
    public interface Actions {
        void edit(MapMarkers.Waypoint waypoint);
        void remove(MapMarkers.Waypoint waypoint);
        void move(MapMarkers.Waypoint original,Location location);
        void persistWaypoints(); // m_13190 then m_13626, ordered by adapter
        void add(Location location);
        void closeScreen();
    }
    public interface GuiFonts {
        float width(String font,String text); int height(String font);
        float draw(Canvas canvas,String font,String text,float x,float y,int color,boolean centered);
    }
    @FunctionalInterface public interface Crosshair {void draw(Canvas canvas,float x,float y,boolean preview);}
    private final Minimap owner;private final Actions actions;private final GuiFonts fonts;private final Minimap.Translation translation;
    private final FullViewWidgets widgets;
    private float guiGrid=1;
    private float width,height,zoom,panX,panZ,lastX,lastY,pressX=-1,pressY=-1,dragHeight=-1;
    private boolean fullscreen,dragging,pending,pendingX,pendingZ,returnToPlayer=true;
    private int button=-1;private MapMarkers.Hit selected;
    private Map<String,Runnable> contextMenu;
    public FullView(Minimap owner,Actions actions,GuiFonts fonts,Minimap.Translation translation){
        this(owner,actions,fonts,translation,System::currentTimeMillis);
    }
    public FullView(Minimap owner,Actions actions,GuiFonts fonts,Minimap.Translation translation,LongSupplier systemMillis){
        this.owner=Objects.requireNonNull(owner);this.actions=Objects.requireNonNull(actions);this.fonts=Objects.requireNonNull(fonts);this.translation=Objects.requireNonNull(translation);
        widgets=new FullViewWidgets(systemMillis);
    }
    public void initialize(float width,float height,int renderDistance){this.width=width;this.height=height;returnToPlayer=true;wheel(0,renderDistance);}
    /** Supply the native C_02046.m_09537 pixel-grid factor before layout. */
    public void initialize(float width,float height,int renderDistance,float guiGrid){this.guiGrid=guiGrid;initialize(width,height,renderDistance);}
    public boolean fullscreen(){return fullscreen;}public float zoom(){return zoom;}public float panX(){return panX;}public float panZ(){return panZ;}
    public boolean pending(){return pending;}public MapMarkers.Hit selected(){return selected;}
    public Map<String,Runnable> contextMenu(){return contextMenu==null?Map.of():java.util.Collections.unmodifiableMap(contextMenu);}
    public float centerX(){return owner.engine().stats().displayedX()-panX/zoom+8.0f;}
    public float centerZ(){return owner.engine().stats().displayedZ()-panZ/zoom+8.0f;}
    public static double chunkLocal(double position){return position>=0?position%16.0-8.0:position%16.0+8.0;}
    public float fitZoom(int radius){return height/1.5f/(owner.engine().stats().textureHeight()-16.0f*(1.0f-radius/16.0f));}
    private static int radius(int distance){return Math.max(2,Math.min(distance,16));}
    private void resize(int distance){
        if(fullscreen)owner.engine().resize((int)Math.ceil(width/16.0f)+4,(int)Math.ceil(height/16.0f)+4);
        else{int r=Math.max(2,Math.min(14,distance*2));owner.engine().resize(r,r);}
    }
    public boolean wheel(int direction,int distance){
        float amount=.1f*zoom;if(direction>0){zoom+=amount;contextMenu=null;}else if(direction<0){zoom-=amount;contextMenu=null;}
        if(fullscreen)zoom=Math.max(1.1f,Math.min(10,zoom));
        else{int r=radius(distance);zoom=Math.max(fitZoom(r)+.2f,Math.min(10.0f+5.0f*(1.0f-r/16.0f),zoom));}
        return true;
    }
    public void toggle(int renderDistance){fullscreen=!fullscreen;zoom=1;resize(renderDistance);wheel(0,renderDistance);}
    public Controls controls(){float side=height/1.5f,x=(width-side)/2,y=(height-side)/2;
        return new Controls(widgetRectangle(x+30,y+side+30-24,18,18),widgetRectangle(x+6,y+side+30-24,18,18),
                widgetRectangle(x+side-106,y+side+30-24,100,18),fullscreen?"lunar:icons/minimize-16x16.png":"lunar:icons/maximize-16x16.png","lunar:icons/cosmetics/back-40x40.png");}
    private Rectangle widgetRectangle(float x,float y,float w,float h){return new Rectangle(FullViewWidgets.round(x,guiGrid),FullViewWidgets.round(y,guiGrid),w,h);}
    /** Call after the custom screen shell, as C_02046's native child dispatcher does. */
    public void renderControls(Canvas c,float mouseX,float mouseY,boolean pointerAvailable,double globalZ){widgets.controls(c,controls(),fonts,translation,mouseX,mouseY,pointerAvailable,guiGrid,globalZ);}
    /** Native screen dispatch calls button callbacks on pointer down, with strict widget bounds. */
    public boolean controlDown(float mouseX,float mouseY,int renderDistance,Minimap.Frame frame){
        Controls controls=controls();
        if(FullViewWidgets.contains(controls.maximize(),mouseX,mouseY)){toggle(renderDistance);return true;}
        if(FullViewWidgets.contains(controls.back(),mouseX,mouseY)){back();return true;}
        if(FullViewWidgets.contains(controls.addWaypoint(),mouseX,mouseY)){addWaypoint(frame);return true;}
        return false;
    }
    public boolean contextMenuDown(float mouseX,float mouseY){if(contextMenu!=null&&widgets.menuClick(contextMenu,mouseX,mouseY,guiGrid)){contextMenu=null;return true;}return false;}
    public boolean hit(float x,float y){float dx=(owner.engine().stats().textureWidth()*zoom-16f*zoom)/2,dy=(owner.engine().stats().textureHeight()*zoom-16f*zoom)/2;
        return x>=width/2-dx&&x<=width/2+dx&&y>=height/2-dy&&y<=height/2+dy;}
    public void pointerDown(float x,float y,int button,boolean contextMenuConsumed){
        if(contextMenuConsumed){contextMenu=null;return;}
        this.button=button;pressX=x;pressY=y;
        if(selected!=null&&button==1&&selected.kind()==MapMarkers.Kind.WAYPOINT)dragHeight=(float)((MapMarkers.Waypoint)selected.value()).y();
        dragging=hit(x,y);lastX=x;lastY=y;
    }
    public void pointerUp(float x,float y,boolean contextMenuConsumed){
        if(contextMenuConsumed)return;
        if(selected!=null){
            if(button==0&&Math.abs(pressX-x)<2&&Math.abs(pressY-y)<2&&selected.kind()==MapMarkers.Kind.WAYPOINT){
                MapMarkers.Waypoint waypoint=(MapMarkers.Waypoint)selected.value();contextMenu=new LinkedHashMap<>();
                contextMenu.put("edit",()->actions.edit(waypoint));contextMenu.put("remove",()->actions.remove(waypoint));
                widgets.openMenu(x,y,contextMenu.keySet(),guiGrid);
            }else if(button==1&&selected.kind()==MapMarkers.Kind.WAYPOINT){actions.persistWaypoints();dragHeight=-1;}
        }
        button=-1;pressX=pressY=-1;dragging=false;
    }
    private void drag(float x,float y){
        if(!dragging||pending)return;float dx=x-lastX,dz=y-lastY;lastX=x;lastY=y;
        if(selected!=null&&button==1){
            if(selected.kind()==MapMarkers.Kind.WAYPOINT){MapMarkers.Waypoint w=(MapMarkers.Waypoint)selected.value();
                double nx=w.x()+dx/zoom,nz=w.z()+dz/zoom;int ny=dragFloor((int)Math.round(nx),(int)dragHeight,(int)Math.round(nz));
                actions.move(w,new Location(nx,ny,nz));
                selected=new MapMarkers.Hit(MapMarkers.Kind.WAYPOINT,new MapMarkers.Waypoint(w.name(),w.label(),nx,ny,nz,w.visible(),w.shouldRender(),w.rawColor(),w.color(),w.server(),w.world()),9,9);
            }
        }else{panX+=dx;panZ+=dz;}
    }
    public int dragFloor(int x,int y,int z){
        MapSampler.World world=owner.engine().currentWorld();if(world==null)return y;if(y<=world.minBuildHeight())y=world.minBuildHeight()+1;
        MapSampler.Chunk chunk=world.chunk(x>>4,z>>4);if(chunk==null)return y;int lx=x&15,lz=z&15,offset=0;
        if(chunk.block(lx,y,lz).air()&&chunk.block(lx,y-1,lz).air()){
            while(offset<y){if(standing(chunk,lx,y-offset,lz))return y-offset;offset++;}offset=0;
        }
        while(offset<world.maxBuildHeight()||offset>world.maxBuildHeight()+1){
            if(offset>world.maxBuildHeight()+1&&standing(chunk,lx,y-offset,lz))return y-offset;
            if(offset<world.maxBuildHeight()&&standing(chunk,lx,y+offset,lz))return y+offset;offset++;
        }
        return owner.engine().floorHeight(chunk,x,y-1,z)+1;
    }
    private static boolean standing(MapSampler.Chunk chunk,int x,int y,int z){return chunk.block(x,y,z).air()&&!chunk.block(x,y-1,z).air();}
    private void updatePending(){float threshold=8.0f*zoom;boolean x=panX< -threshold||panX>threshold,z=panZ< -threshold||panZ>threshold;
        int dx=(int)Math.ceil(panX/zoom/16.0f)*16,dz=(int)Math.ceil(panZ/zoom/16.0f)*16;MapEngine.Stats s=owner.engine().stats();
        if(!pending){if(x||z){pendingX=x;pendingZ=z;owner.engine().move(s.centerX()+(x?-dx:0),s.centerZ()+(z?-dz:0),false);pending=true;}}
        else if(s.centerX()==s.displayedX()&&s.centerZ()==s.displayedZ()){
            pending=false;if(pendingX){pendingX=false;panX=panX-dx*zoom;}if(pendingZ){pendingZ=false;panZ=panZ-dz*zoom;}
        }
    }
    public void renderMap(Canvas c,float mouseX,float mouseY,Minimap.Frame f,MapMask.Resolution resolution,Crosshair crosshair,boolean customCrosshairEnabled){
        resize(f.renderDistance);drag(mouseX,mouseY);updatePending();MapEngine.Stats s=owner.engine().stats();
        float textureW=s.textureWidth()*zoom,textureH=s.textureHeight()*zoom;MapMarkers.Hit hovered;boolean maskActive=false;c.push();
        try{
            if(!fullscreen){owner.mask().begin(c,resolution);maskActive=true;}
            MapGuiGeometry.corners(c,0,0,width,height,-16777216,f.globalZ);
            c.translate((width-textureW)/2.0,(height-textureH)/2.0,0);c.translate(panX,panZ,0);c.scale(zoom,zoom,1);
            owner.engine().interpolate(f.view,f.partialTicks);owner.drawMap(c,f,false);c.translate(textureW/2.0/zoom,textureH/2.0/zoom,0);
            float mx=centerX()+(mouseX-width/2.0f)/zoom,mz=centerZ()+(mouseY-height/2.0f)/zoom;
            if(f.view!=null){double px=s.displayedX()+owner.engine().offsetX(),pz=s.displayedZ()+owner.engine().offsetZ();
                double dx=(MapEngine.floor(px)&-16)-s.displayedX(),dz=(MapEngine.floor(pz)&-16)-s.displayedZ();
                c.translate(chunkLocal(px)+dx,chunkLocal(pz)+dz,0);mx-=(float)px;mz-=(float)pz;}
            if(f.player!=null)owner.player(c,f.view==null?0:(float)f.view.yaw(),false,owner.settings().playerMarkerSize,f);
            hovered=MapMarkers.draw(owner,c,f,0,hit(mouseX,mouseY)?new MapMarkers.Point(mx,mz):null);
        }finally{c.pop();if(maskActive)owner.mask().end(c);}
        if(!fullscreen){int r=radius(f.renderDistance);float scale=fitZoom(r);
            float x=(width-s.textureWidth()*scale)/2.0f+8*scale,y=(height-s.textureHeight()*scale)/2.0f+8*scale;
            owner.mask().composite(c,x,y,(s.textureWidth()-16)*scale,(s.textureHeight()-16)*scale,1,resolution);}
        c.state(State.M01498);c.state(State.M01245);
        try{
            if(customCrosshairEnabled)Objects.requireNonNull(crosshair,"Required separately owned Crosshair renderer").draw(c,width/2,height/2,false);
            else{c.state(State.BLEND_INVERT);c.state(State.M01248);float x=width/2-7,y=height/2-7;
                // Literal C_09558 operands resolve to width=0, height=16, texture width=16 and color=256.
                // Preserve this degenerate source path instead of inventing a vanilla crosshair.
                c.mesh(new Mesh(Pipeline.F00749_TEXTURE,"minecraft:textures/gui/icons.png",Mode.BATCHED,List.of(
                        new Vertex(x,y+16,0,0,16/256.0f,256),new Vertex(x,y+16,0,0,16/256.0f,256),
                        new Vertex(x,y,0,0,0,256),new Vertex(x,y,0,0,0,256))));}
        }finally{c.state(State.BLEND_SOURCE_ALPHA);}
        if(button==-1||selected==null){selected=hovered;if(selected!=null&&contextMenu==null)tooltip(c,selected,mouseX,mouseY,f.globalZ);}
        if(contextMenu!=null)widgets.menu(c,contextMenu,fonts,translation,mouseX,mouseY,true,guiGrid,f.globalZ);
    }
    private void tooltip(Canvas c,MapMarkers.Hit hit,float x,float y,double z){
        List<String> lines;
        if(hit.kind()==MapMarkers.Kind.WAYPOINT)lines=List.of(translation.translate("waypointTooltip",((MapMarkers.Waypoint)hit.value()).name()).split("\n"));
        else if(hit.kind()==MapMarkers.Kind.MARKER)lines=((MapMarkers.Marker)hit.value()).tooltip();else return;
        float w=0;for(String line:lines)w=Math.max(w,fonts.width("m_13893",line)+8);float px=x+9,py=y+9;
        c.push();try{c.state(State.M01252);c.translate(0,0,10);MapGuiGeometry.fill(c,px,py,w,fonts.height("m_13893")*lines.size()*2+5,5,Integer.MIN_VALUE,true,true,true,true,z);
            int offset=0;for(String line:lines){fonts.draw(c,"m_13893",line,px+4,py+2+offset,-1,false);offset+=fonts.height("m_13893")*2;}
        }finally{c.pop();}
    }
    /** Source custom screen painter; renderControls follows through the child-dispatch phase. */
    public void renderShell(Canvas c,float mouseX,float mouseY,Minimap.Frame f,MapMask.Resolution resolution,Crosshair crosshair,boolean customCrosshairEnabled){
        c.push();try{
            float side=height/1.5f,w=side,x=(width-w)/2,y=(height-side)/2,h=side+30;
            if(!fullscreen){rectangle(c,Pipeline.F00737,x,y+h-30,w,.5f,553648127);
                MapGuiGeometry.fill(c,x,y+h-29.5f,w,28.5f,5,1157627904,false,false,true,false,f.globalZ);
                shellFrame(c,x,y,w,h,f.globalZ);renderMap(c,mouseX,mouseY,f,resolution,crosshair,customCrosshairEnabled);
            }else{renderMap(c,mouseX,mouseY,f,resolution,crosshair,customCrosshairEnabled);float bottom=y+h;h=30;y=bottom-h;
                MapGuiGeometry.fill(c,x,y+1,w,h-2,5,1157627904,false,false,true,false,f.globalZ);shellFrame(c,x,y,w,h,f.globalZ);}
            String text=String.format("%.2f, %.2f, %.2f",centerX(),f.player==null?0.0:f.player.y(),centerZ());
            float used=10+18+5+18,remaining=w-100-10-used,tw=fonts.width("m_13897",text),factor=(w-20-100-18-5-18)/tw;
            if(factor>.75){fonts.draw(c,"m_13896",translation.translate("mapCenter"),x+used+remaining/2,y+h-25,-1,true);
                c.translate(x+used+remaining/2,y+h-15,0);if(factor<1)c.scale(factor,factor,1);fonts.draw(c,"m_13897",text,0,0,-1,true);}
        }finally{c.pop();}
    }
    private void shellFrame(Canvas c,float x,float y,float w,float h,double z){
        MapGuiGeometry.outline(c,x-1,y,w+2,h,4,1073741824,z);MapGuiGeometry.outline(c,x,y+1,w,h-2,3,553648127,z);
        MapGuiGeometry.fill(c,x,y+1,w,h-2,5,Integer.MIN_VALUE,true,true,true,true,z);
    }
    public boolean addWaypoint(Minimap.Frame frame){
        MapSampler.World world=owner.engine().currentWorld();if(world==null)return true;returnToPlayer=false;
        float x=centerX(),z=centerZ();int ix=Math.round(x),iz=Math.round(z);MapSampler.Chunk chunk=world.chunk(ix>>4,iz>>4);
        int fallback=frame.player==null?0:(int)frame.player.y()-1;
        actions.add(new Location(x,owner.engine().floorHeight(chunk,ix,fallback,iz)+1.0,z));return true;
    }
    public void close(MapEngine.ViewEntity player){if(player!=null&&returnToPlayer)owner.engine().move(MapEngine.floor(player.x()),MapEngine.floor(player.z()),false);}
    /** C_02143 dispatches these keys to its explicitly empty close() override. */
    public boolean key(String key){return "KEY_ESCAPE".equals(key)||owner.settings().fullView.equals(key);}
    /** Only the back button's source callback directly displays the null screen. */
    public void back(){actions.closeScreen();}
    public boolean pausesGame(){return false;}
}
