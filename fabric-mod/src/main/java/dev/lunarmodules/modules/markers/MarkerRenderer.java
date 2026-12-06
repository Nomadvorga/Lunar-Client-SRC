package dev.lunarmodules.modules.markers;

import java.util.*;
import java.util.function.LongSupplier;
import dev.lunarmodules.modules.markers.Markers.*;
import static dev.lunarmodules.modules.markers.Markers.gray;
import static dev.lunarmodules.modules.markers.Markers.join;

/** C_03267 painter, screen projection policy, hover and C_03268 animation. */
public final class MarkerRenderer {
    public static final String DEFAULT_SKIN="minecraft:textures/skins/wide/steve.png";
    public enum State { NATIVE_01243,NATIVE_01244,NATIVE_01245,ITEM_01491_BEGIN,ITEM_01491_END,MODERN_ITEM_01418 }
    public enum Pipeline { GUI_TRIANGLES_00737,GUI_QUADS_00746 }
    public record Vertex(double x,double y,double z,int argb) {}
    public record TextureVertex(double x,double y,double z,float u,float v,int argb) {}
    public interface Painter {
        void push();void pop();void translate(double x,double y,double z);void scale(float x,float y,float z);void rotate(float degrees,float x,float y,float z);
        void state(State state);float guiScale();float width(Text text);float text(Text text,float x,float y,int argb,boolean shadow);
        void mesh(Pipeline pipeline,List<Vertex> vertices);
        double textureZ();
        /** C_00371.f_00749.get(path), C_00356.BATCHED. */
        void texturedQuad(String path,List<TextureVertex> vertices);
        boolean modernItemPath();void item(MarkerMappings.Item item,int x,int y);
    }
    public record SkinInfo(UUID id,boolean profilePresent,String nativeLocationSkin,String oldSkinManagerLocation) {}
    public interface Assets {
        boolean exists(String resource);List<SkinInfo> playerInfos();boolean worldPlayerShowsHat(UUID id);
    }
    @FunctionalInterface public interface SolidBlock { boolean solid(int x,int y,int z); }
    /** org.joml.Matrix4f.transform(Vector4f), external JOML not bundled in original jar. */
    @FunctionalInterface public interface MatrixTransform { V4 transform(V4 value); }
    public record V4(float x,float y,float z,float w) {}
    public record Point(double x,double y) {}
    public record Projection(Vec3 camera,int width,int height,MatrixTransform model,MatrixTransform projection) {
        public Point project(double x,double y,double z){
            V4 v=new V4((float)(x-camera.x()),(float)(y-camera.y()),(float)(z-camera.z()),1f);
            v=Objects.requireNonNull(model,"org.joml.Matrix4f.transform model").transform(v);
            v=Objects.requireNonNull(projection,"org.joml.Matrix4f.transform projection").transform(v);
            if(v.w<=0f)return null;
            float nx=v.x/v.w,ny=v.y/v.w;
            return new Point((nx+1.0)/2.0*width,(1.0-(ny+1.0)/2.0)*height);
        }
    }
    public record Frame(Vec3 playerPosition,Vec3 renderViewPosition,float renderViewEyeHeight,int renderDistance,int version,
                        int scaledWidth,int scaledHeight,int scaleFactor,Projection projection,SolidBlock blocks) {}
    private final Markers module;private final Marker marker;private final Timer hover;private final Birth birth;
    private Point screen;private float distance;private boolean hovered,visible;private Boolean solid;
    public MarkerRenderer(Markers module,Marker marker,LongSupplier wallTime){this.module=module;this.marker=marker;hover=new Timer(250,true,wallTime);birth=new Birth(wallTime);}
    public boolean hovered(){return hovered;}public boolean visible(){return visible;}public float distance(){return distance;}public Point screen(){return screen;}
    /** Called in C_04371 phase, before the C_04370 overlay pass. */
    public void update(Frame f){
        visible=false;screen=null;if(f.playerPosition==null)return;
        Vec3 p=marker.pos,view=f.renderViewPosition;
        double cx=Math.abs(Math.floor(p.x()/16.0)-Math.floor(view.x()/16.0));
        double cy=Math.abs(Math.floor(p.y()/16.0)-Math.floor(view.y()/16.0));
        double cz=Math.abs(Math.floor(p.z()/16.0)-Math.floor(view.z()/16.0));
        if(Math.max(cx,cz)>f.renderDistance||cy>f.renderDistance)return;
        Point projected=f.projection.project(p.x(),p.y()+(f.version<=5?f.renderViewEyeHeight:0f),p.z());
        if(projected!=null&&!(projected.x>f.scaledWidth)&&!(projected.y>f.scaledHeight)){
            screen=projected;distance=(float)p.distance(f.playerPosition);
            if(solid==null)solid=Objects.requireNonNull(f.blocks,"C_00121 blockAt cached solidity").solid((int)Math.floor(p.x()),(int)Math.floor(p.y()+.5),(int)Math.floor(p.z()));
            visible=true;
        }
    }
    public void render(Painter p,Frame f,Labels labels,Assets assets){
        if(screen==null)return;
        p.push();try{transform(p,f);marker(p,3f);labels(p,3f,labels,assets,f.version);}finally{p.pop();}
    }
    private void transform(Painter p,Frame f){
        double x=(double)Math.round(screen.x*f.scaleFactor)/f.scaleFactor,y=(double)Math.round(screen.y*f.scaleFactor)/f.scaleFactor;
        if(marker.age>1000L){boolean was=hovered;float cx=f.scaledWidth/2f,cy=f.scaledHeight/2f,r=5f/p.guiScale();
            hovered=x>cx-r&&x<cx+r&&y>cy-r&&y<cy+r;hover.reversed=!hovered;
            if(!module.settings.animateMarker||hover.running()||(!was||hovered)&&(was||!hovered)){
                if(!module.settings.animateMarker){hover.reversed=false;hover.stop();}
            }else hover.start();
        }
        p.translate(x,y,0);float gui=p.guiScale();p.scale(1f/gui,1f/gui,1f/gui);
        float scale=module.settings.scale+.05f;scale*=1f+hover.value()*.25f;scale-=distance/325f;scale/=f.scaleFactor;scale*=2f;p.scale(scale,scale,1);
    }
    private void marker(Painter p,float radius){
        p.state(State.NATIVE_01244);float opacity=hover.value();
        if(module.settings.animateMarker){birth.tick();if(birth.main.running()){opacity=birth.opacity*opacity;p.scale(birth.scale,birth.scale,1);}}
        geometry(module.settings,marker.description.flag(),p,radius,opacity);
    }
    public static int alpha(int color,float progress){float a=(color>>24&255)/255f;a+=(1f-a)*progress;return color&0xffffff|(int)(a*255f)<<24;}
    public static void geometry(Settings s,Flag flag,Painter p,float r,float opacity){
        p.push();switch(flag){
            case NORMAL->{p.rotate(45,0,0,1);square(p,r,alpha(s.markerColor,opacity));}
            case DANGER->{p.push();p.translate(-.5,-1.5,0);r*=1.5f;int c=alpha(s.dangerMarkerColor,opacity);
                p.mesh(Pipeline.GUI_TRIANGLES_00737,List.of(new Vertex(-r,r,0,c),new Vertex(r,r,0,c),new Vertex(0,r-Math.sqrt(3.0)*r,0,c)));
                p.translate(-.35f,-1.25,0);p.scale(.65f,.65f,1);p.state(State.NATIVE_01243);p.text(new Literal("!"),0,0,alpha(-1107296256,opacity),false);p.pop();}
            case INFO,INTEREST->{p.push();p.scale(1.25f,1.25f,1);p.rotate(45,0,0,1);square(p,r,alpha(1610612736,opacity*.5f));p.pop();
                p.push();if(flag==Flag.INFO){p.scale(.8f,.8f,1);p.translate(-.5,-3.5,0);}else{p.scale(.65f,.65f,1);p.translate(-2.5,-3.0,0);}
                p.state(State.NATIVE_01243);p.text(new Literal(flag==Flag.INFO?"!":"?"),0,0,alpha(flag==Flag.INFO?s.infoMarkerColor:s.interestMarkerColor,opacity),false);p.pop();}
        }p.pop();
    }
    private static void square(Painter p,float r,int c){p.mesh(Pipeline.GUI_QUADS_00746,List.of(new Vertex(-r,r,0,c),new Vertex(r,r,0,c),new Vertex(r,-r,0,c),new Vertex(-r,-r,0,c)));}
    private boolean show(Visibility option){return option!=Visibility.NEVER&&(option==Visibility.ALWAYS||hovered);}
    private void labels(Painter p,float r,Labels labels,Assets assets,int version){
        Settings s=module.settings;boolean own=show(s.showOwner),desc=show(s.showDescription),dist=show(s.showDistance),coords=show(s.showCoordinates);
        p.push();if(Boolean.TRUE.equals(solid))p.translate(0,r*2f+2f,0);
        else{int rows=0;if(s.compactMode){if(own||desc||dist)rows+=10;}else{if(own)rows+=10;if(desc||dist)rows+=10;}if(coords)rows+=10;p.translate(0,-(r*2f+rows)+2f,0);}
        if(s.compactMode)compact(p,labels,assets,version);else expanded(p,labels,assets,version);
        if(coords){Vec3 v=marker.pos;double x=(int)(v.x()*10.0)/10.0,y=(int)(v.y()*10.0)/10.0,z=(int)(v.z()*10.0)/10.0;center(p,gray("("+x+", "+y+", "+z+")"),s.background,s.textShadow);p.translate(0,10,0);}
        p.pop();
    }
    private void compact(Painter p,Labels labels,Assets assets,int version){
        Settings s=module.settings;boolean own=show(s.showOwner),desc=show(s.showDescription),dist=show(s.showDistance);float width=0,distanceWidth=0,extraWidth=0;Text distanceText=null,extra=null;boolean custom=false;
        if(own)width+=8f;
        if(desc){boolean icon=true;if(marker.description.type()==Type.ENTITY){var entity=module.entity(marker,labels);icon=entityIcon(labels,assets).isPresent();custom=entity.customDisplayName()!=null;if(custom&&icon)extra=join(gray("("),new Legacy(entity.customDisplayName()),gray(")"));else if(!icon)extra=module.label(marker,labels);}
            if(extra!=null)width+=extraWidth=p.width(extra)+4f;if(icon)width+=9.5f;
        }
        if(dist){String value=(int)(distance*10f)/10.0+"m";if(own||desc)value="("+value+")";distanceText=gray(value);width+=distanceWidth=p.width(distanceText);}
        if(s.background)background(p,-width/2f-1f,width/2f+1f);
        p.push();p.translate(-width/2f,-.5,0);p.state(State.NATIVE_01243);
        if(own){p.push();p.scale(.8f,.8f,1);p.translate(1,1,0);head(p,marker.owner,assets,version);p.pop();p.translate(8,0,0);}
        if(desc){if(custom||extra==null){if(marker.description.type()==Type.PLAYER){p.push();p.scale(.8f,.8f,1);p.translate(1,1,0);icon(p,labels,assets,version);p.pop();}else icon(p,labels,assets,version);p.translate(10,0,0);}
            if(extra!=null){p.push();float shift=custom?1.5f:.5f;p.translate(extraWidth/2f-shift,.5,0);center(p,extra,false,s.textShadow);p.pop();p.translate(extraWidth,0,0);}
        }
        if(distanceText!=null){p.translate(distanceWidth/2f-.5f,.5,0);center(p,distanceText,false,s.textShadow);}
        p.pop();p.translate(0,10,0);
    }
    private void expanded(Painter p,Labels labels,Assets assets,int version){
        Settings s=module.settings;boolean bg=s.background,shadow=s.textShadow,dist=show(s.showDistance);
        OwnerDisplay owner=show(s.showOwner)?s.ownerDisplay:null;DescriptionDisplay description=show(s.showDescription)?s.descriptionDisplay:null;
        if(owner==OwnerDisplay.NAME){center(p,join(new Literal(marker.ownerName),new Literal(s.ownerSuffix)),bg,shadow);p.translate(0,10,0);}
        else if(owner==OwnerDisplay.HEAD){p.push();Text suffix=new Literal(s.ownerSuffix);float w=p.width(suffix);p.translate(-(w+8f)/2f,0,0);if(bg)background(p,-1,w+9f);
            p.push();p.scale(.9f,.9f,1);p.translate(1,-.1f,0);head(p,marker.owner,assets,version);p.pop();p.translate(w/2f+8f,0,0);center(p,suffix,false,shadow);p.pop();p.translate(0,10,0);}
        Text distanceText=dist?gray((int)(distance*10f)/10.0+"m"):null;
        if(description==DescriptionDisplay.TEXT||description==DescriptionDisplay.ICON&&marker.description.type()==Type.ENTITY&&entityIcon(labels,assets).isEmpty()){
            Text text=module.label(marker,labels);if(distanceText!=null){distanceText=join(gray(" ("),distanceText,gray(")"));text=join(text,distanceText);}center(p,text,bg,shadow);p.translate(0,10,0);
        }else if(description==DescriptionDisplay.ICON){
            float dw=0,cw=0;Text custom=null;if(distanceText!=null){distanceText=join(gray("("),distanceText,gray(")"));dw=p.width(distanceText);}
            var entity=module.entity(marker,labels);if(entity!=null&&entity.customDisplayName()!=null){custom=join(gray("("),new Legacy(entity.customDisplayName()),gray(")"));cw=p.width(custom)+1f;}
            p.push();p.translate(-(dw+cw+9f)/2f,0,0);if(bg)background(p,-1,dw+cw+12f);
            p.translate(0,-.5,0);icon(p,labels,assets,version);
            if(custom!=null){p.translate(cw/2f+9f,.5,0);center(p,custom,false,shadow);p.translate(cw/2f-9f,0,0);}
            if(distanceText!=null){p.translate(dw/2f+10f,0,0);center(p,distanceText,false,shadow);}p.pop();p.translate(0,10,0);
        }else if(distanceText!=null){center(p,distanceText,bg,shadow);p.translate(0,10,0);}
    }
    private void icon(Painter p,Labels labels,Assets assets,int version){
        Type type=marker.description.type();MarkerMappings.Item item=(type==Type.ITEM||type==Type.BLOCK)?module.item(marker):null;
        if(item!=null){p.state(State.ITEM_01491_BEGIN);if(p.modernItemPath())p.state(State.MODERN_ITEM_01418);p.push();p.scale(.5f,.5f,1);p.item(item,0,0);p.pop();p.state(State.ITEM_01491_END);}
        else if(type==Type.PLAYER&&module.player(marker)!=null)head(p,module.player(marker).id(),assets,version);
        else if(type==Type.ENTITY&&entityIcon(labels,assets).isPresent()){String texture=entityIcon(labels,assets).orElseThrow();p.state(State.NATIVE_01243);p.push();p.scale(.8f,.8f,1);p.translate(2,1,0);texture(p,texture,0,0,8,8,0,0,1,1,-1);p.pop();}
        else{p.push();p.scale(.8f,.8f,1);p.translate(3,1.5,0);p.text(new Literal("?"),0,0,-1,module.settings.textShadow);p.pop();}
    }
    private void head(Painter p,UUID id,Assets assets,int version){
        String skin=DEFAULT_SKIN;boolean fallback=true;List<SkinInfo> infos=Objects.requireNonNull(assets,"native skin/resource service").playerInfos();
        if(infos!=null){SkinInfo info=infos.stream().filter(i->i.profilePresent&&id.equals(i.id)).findFirst().orElse(null);
            if(info!=null){String found=version>=1?info.nativeLocationSkin:info.oldSkinManagerLocation;if(found!=null){skin=found;fallback=found==DEFAULT_SKIN;}}}
        p.state(State.NATIVE_01243);skin(p,skin,0,0,8,8,8,8,64,64,-1);
        if(fallback){p.push();p.scale(.75f,.75f,1);p.translate(2.5,1.5,0);p.text(new Literal("?"),0,0,-1,module.settings.textShadow);p.pop();}
        else if(assets.worldPlayerShowsHat(id))skin(p,skin,0,0,40,8,8,8,64,64,-1);
    }
    private static void texture(Painter p,String path,float x,float y,float w,float h,float u0,float v0,float u1,float v1,int color){double z=p.textureZ();p.texturedQuad(path,List.of(new TextureVertex(x,y,z,u0,v0,color),new TextureVertex(x,y+h,z,u0,v1,color),new TextureVertex(x+w,y+h,z,u1,v1,color),new TextureVertex(x+w,y,z,u1,v0,color)));}
    private static void skin(Painter p,String path,float x,float y,float u,float v,float w,float h,float aw,float ah,int color){float du=1f/aw,dv=1f/ah;p.texturedQuad(path,List.of(new TextureVertex(x,y+h,0,u*du,(v+h)*dv,color),new TextureVertex(x+w,y+h,0,(u+w)*du,(v+h)*dv,color),new TextureVertex(x+w,y,0,(u+w)*du,v*dv,color),new TextureVertex(x,y,0,u*du,v*dv,color)));}
    private void center(Painter p,Text text,boolean bg,boolean shadow){float half=p.width(text)/2f;p.state(State.NATIVE_01245);if(bg)background(p,-half-1f,half+1f);p.state(State.NATIVE_01243);int a=(int)(186f+69f*hover.value());p.text(text,-half+.5f,0,0xffffff|a<<24,shadow);}
    private void background(Painter p,float left,float right){p.state(State.NATIVE_01245);p.state(State.NATIVE_01244);int c=module.settings.backgroundColor;p.mesh(Pipeline.GUI_QUADS_00746,List.of(new Vertex(left,-1,0,c),new Vertex(left,8,0,c),new Vertex(right,8,0,c),new Vertex(right,-1,0,c)));}
    private static final Map<String,String> MOB_ALIASES=Map.of("entityhorse","horse","pigzombie","zombie_pigman","cavespider","cave_spider","lavaslime","magma_cube","enderdragon","ender_dragon","witherboss","wither","mushroomcow","mooshroom","snowman","snow_golem","ozelot","ocelot","villagergolem","iron_golem");
    public Optional<String> entityIcon(Labels labels,Assets assets){var entity=module.entity(marker,labels);if(entity==null||"unknown".equals(entity.typeString()))return Optional.empty();String name=entity.typeString();if(name.contains(":"))name=name.split(":")[1];name=name.toLowerCase(Locale.ROOT);name=MOB_ALIASES.getOrDefault(name,name);String path="lunar:mobs/"+name+".png";return Objects.requireNonNull(assets,"native resource presence service").exists(path)?Optional.of(path):Optional.empty();}
    /** The exact source timer arithmetic, with injectable wall clock independent of replay/game time. */
    static final class Timer {
        final long duration;final boolean ease;final LongSupplier clock;long start;boolean active=true,reversed;
        Timer(long duration,boolean ease,LongSupplier clock){this.duration=duration;this.ease=ease;this.clock=clock;}
        void start(){start=clock.getAsLong();active=true;}void stop(){start=0;active=false;}
        boolean started(){return start!=0;}long remaining(){return start+duration-clock.getAsLong();}
        boolean running(){return start!=0&&remaining()>0;}
        long clampedRemaining(){return Math.min(duration,Math.max(0,remaining()));}
        float value(){if(start==0)return 0;if(remaining()<=0&&active)return reversed?0:1;float value=(float)(duration-remaining())/(float)duration;value=reversed?1f-value:value;return ease?(value<.5?2f*value*value:-1f+(4f-2f*value)*value):value;}
    }
    static final class Birth {
        final Timer main,opacityTimer,scaleTimer;float opacity,scale;
        Birth(LongSupplier clock){main=new Timer(500,false,clock);opacityTimer=new Timer(375,true,clock);scaleTimer=new Timer(250,true,clock);}
        void tick(){if(!main.started()){main.start();if(!opacityTimer.started())opacityTimer.start();}if(main.running()){opacity=opacityTimer.running()?opacityTimer.value()*.5f:1f;if(opacityTimer.started()&&main.clampedRemaining()<=opacityTimer.duration){if(!scaleTimer.started())scaleTimer.start();scale=scaleTimer.value();}}}
    }
}
