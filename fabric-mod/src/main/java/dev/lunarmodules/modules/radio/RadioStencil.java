package dev.lunarmodules.modules.radio;

import java.util.List;
import java.util.Objects;

/** C_04841 offscreen target lifetime and exact mask/composite vertices. */
public final class RadioStencil implements AutoCloseable {
    public static final String TEXTURE="lunar:stencil_emulator";
    public interface Target {}
    public interface Texture {}
    public record Vertex(double x,double y,float u,float v,int color) {}
    public record Pipeline(String shader,String primitive,String sourceBlend,String destinationBlend,
                           String sourceAlphaBlend,String destinationAlphaBlend,boolean depthTest,
                           boolean nativeBoolean01331,boolean viewOffsetLayering) {}
    public interface Backend {
        boolean flushRequired();void flush();
        int mainTargetWidth();int mainTargetHeight();
        Target createTarget(int width,int height,boolean depth);
        void deleteTarget(Target target);
        Texture registerTexture(String resource);
        void bindColorTexture(Texture texture,Target target,boolean trueArgument);
        void overrideTarget(Target target,boolean falseArgument,boolean trueArgument);
        boolean maskUsesPositionColorShader();
        boolean compositeUsesViewOffsetLayering();
        void maskTriangles(Pipeline pipeline,List<Vertex> vertices);
        void compositeQuad(Pipeline pipeline,String texture,List<Vertex> vertices);
    }
    private Target target;private Texture texture;private int width,height;private float yOffset;private Backend owner;
    public void begin(Backend backend){
        Objects.requireNonNull(backend);if(owner!=null&&owner!=backend)throw new IllegalStateException("Stencil backend changed while resources are alive");owner=backend;
        if(backend.flushRequired())backend.flush();int w=backend.mainTargetWidth(),h=backend.mainTargetHeight();
        if(target==null||width!=w||height!=h){if(target!=null)backend.deleteTarget(target);target=backend.createTarget(w,h,false);width=w;height=h;if(texture==null)texture=backend.registerTexture(TEXTURE);}
        backend.bindColorTexture(texture,target,true);backend.overrideTarget(target,false,true);
    }
    public void mask(Backend backend,float x,float y,float w,float h){double x0=x,y0=y,x1=x0+(double)w,y1=y0+(double)h;Pipeline pipeline=new Pipeline(backend.maskUsesPositionColorShader()?"core/position_color":"core/rendertype_gui","TRIANGLES","ZERO","ZERO","ZERO","ZERO",false,false,true);backend.maskTriangles(pipeline,List.of(new Vertex(x0,y1,0,0,-1),new Vertex(x1,y1,0,0,-1),new Vertex(x0,y0,0,0,-1),new Vertex(x1,y1,0,0,-1),new Vertex(x1,y0,0,0,-1),new Vertex(x0,y0,0,0,-1)));}
    public void end(Backend backend){if(backend.flushRequired())backend.flush();backend.overrideTarget(null,false,true);}
    public void composite(Backend backend,float x,float y,float w,float h,float hudScale,float guiScale,double sourceScaledWidth,double sourceScaledHeight){
        double vw=sourceScaledWidth/guiScale,vh=sourceScaledHeight/guiScale;float sx=x*hudScale,sy=(y+yOffset)*hudScale,sw=w*hudScale,sh=h*hudScale;
        float u0=(float)(sx/vw),u1=(float)((sx+sw)/vw),v0=(float)(1.0-sy/vh),v1=(float)(1.0-(sy+sh)/vh);
        Pipeline pipeline=new Pipeline("core/position_tex_color","QUADS","ONE","ONE_MINUS_SRC_ALPHA","ONE","ONE_MINUS_SRC_ALPHA",false,false,backend.compositeUsesViewOffsetLayering());
        backend.compositeQuad(pipeline,TEXTURE,List.of(new Vertex(x,y,u0,v0,-1),new Vertex(x,y+h,u0,v1,-1),new Vertex(x+w,y+h,u1,v1,-1),new Vertex(x+w,y,u1,v0,-1)));
    }
    public void addYOffset(float amount){yOffset+=amount;}public void subtractYOffset(float amount){yOffset-=amount;}
    /** Original helper deletes only on resize. This explicit host-disposal API releases the owned target. */
    @Override public void close(){if(target!=null){owner.deleteTarget(target);target=null;}}
}
