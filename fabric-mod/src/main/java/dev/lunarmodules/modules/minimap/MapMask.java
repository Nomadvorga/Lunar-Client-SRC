package dev.lunarmodules.modules.minimap;

import java.util.List;
import java.util.Objects;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** C_04841 stencil emulator target lifetime, flush ordering and screen UV arithmetic. */
public final class MapMask implements AutoCloseable {
    public static final String TEXTURE="lunar:stencil_emulator";
    public interface Targets {
        void create(int width,int height,boolean depth);
        void delete();
        void registerAlias(String texture);
        void aliasColorTexture(String texture,boolean flag);
        void override(boolean useMask,boolean flag1,boolean flag2);
    }
    public record Resolution(int framebufferWidth,int framebufferHeight,double exactScaledWidth,double exactScaledHeight,float globalGuiScale) {}
    private final Targets targets;private int width,height;private boolean allocated,alias;private float offsetY;
    public MapMask(Targets targets){this.targets=Objects.requireNonNull(targets,"Missing framebuffer bridge C_00495");}
    public void begin(Canvas canvas,Resolution resolution){
        if(canvas.buffered())canvas.flushBatches();
        if(!allocated||width!=resolution.framebufferWidth()||height!=resolution.framebufferHeight()){
            if(allocated)targets.delete();width=resolution.framebufferWidth();height=resolution.framebufferHeight();
            targets.create(width,height,false);allocated=true;
            if(!alias){targets.registerAlias(TEXTURE);alias=true;}
        }
        targets.aliasColorTexture(TEXTURE,true);targets.override(true,false,true);
    }
    public void end(Canvas canvas){if(canvas.buffered())canvas.flushBatches();targets.override(false,false,true);}
    public void clipRectangle(Canvas c,float x,float y,float w,float h){rectangle(c,Pipeline.F00738,x,y,w,h,-1);}
    public void addOffset(float value){offsetY+=value;} public void subtractOffset(float value){offsetY-=value;}
    public void composite(Canvas c,float x,float y,float w,float h,float scale,Resolution resolution){
        double viewWidth=resolution.exactScaledWidth()/resolution.globalGuiScale(),viewHeight=resolution.exactScaledHeight()/resolution.globalGuiScale();
        float sx=x*scale,sy=(y+offsetY)*scale,sw=w*scale,sh=h*scale;
        float u0=(float)(sx/viewWidth),u1=(float)((sx+sw)/viewWidth),v0=(float)(1-sy/viewHeight),v1=(float)(1-(sy+sh)/viewHeight);
        c.mesh(new Mesh(Pipeline.F00771_MASK,TEXTURE,Mode.BATCHED,List.of(
                new Vertex(x,y,0,u0,v0,-1),new Vertex(x,y+h,0,u0,v1,-1),new Vertex(x+w,y+h,0,u1,v1,-1),new Vertex(x+w,y,0,u1,v0,-1))));
    }
    public void close(){if(allocated){targets.delete();allocated=false;}} // explicit adapter shutdown extension
}
