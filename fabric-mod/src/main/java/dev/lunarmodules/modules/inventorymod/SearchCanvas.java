package dev.lunarmodules.modules.inventorymod;

import java.util.*;

/** C_03889/C_02046 clipping and C_04114 quad construction, at native draw boundaries. */
public final class SearchCanvas implements InventorySearch.Canvas {
    public enum Primitive { LEGACY_BUFFER, NATIVE_GUI }
    public enum State { SOURCE_M01257,SOURCE_M01244,GL_SMOOTH,SOURCE_M01243,SOURCE_M01256,SOURCE_M01498 }
    public record Vertex(double x,double y,double z,int argb){}
    public record Scissor(int x,int y,int width,int height){}
    public interface Backend {
        void push();void pop();void scale(float x,float y);void flush();
        void scissorEnabled(boolean enabled);void scissor(Scissor rect);
        void nativeClip(int left,int top,int right,int bottom);void nativeClipEnd();
        void nativeFill(int left,int top,int right,int bottom,int argb);
        void state(State state);void quad(List<Vertex> vertices,String pipeline,String drawMode);
        float stringWidth(String text);float fontHeight();void text(String text,int x,int y,int color,boolean shadow);
        void translateZ(float amount);void sourceDepthBarrier();
        /** C_04833 fields have no Java consumer; their native consumer is an integration target. */
        void sourcePanelMask(Rect scaledBounds,boolean sourceF16005,boolean sourceF16007);
        default void scale3(float x,float y,float z){if(z!=1.0F)throw new UnsupportedOperationException("native three-axis scale");scale(x,y);}
        default void tooltip(List<?> lines,int x,int y){throw new UnsupportedOperationException("native tooltip draw");}
        default void deferredTooltipLines(List<?> lines,int x,int y){throw new UnsupportedOperationException("native deferred line tooltip");}
        default void deferredTooltipItem(Object item,int x,int y){throw new UnsupportedOperationException("native deferred item tooltip");}
        default void renderDeferred(int x,int y){throw new UnsupportedOperationException("native deferred element draw");}
        default void item(SearchDrag.Stack stack,int x,int y){throw new UnsupportedOperationException("native item draw");}
        default void legacyItemLighting(){throw new UnsupportedOperationException("native legacy item lighting");}
        default void icon(String resource,int x,int y,int width,int height,int argb){throw new UnsupportedOperationException("native icon draw");}
        default void translate(float x,float y){throw new UnsupportedOperationException("native XY translation");}
    }
    private final Backend backend;private final Primitive primitive;private final float framebufferScale;private final int scaledWidth,scaledHeight,version;
    private final Deque<Frame> frames=new ArrayDeque<>();private final List<Scissor> scissors=new ArrayList<>();
    private Rect clip;private double clipScaleX=1,clipScaleY=1,coordinateScaleX=1,coordinateScaleY=1;private boolean installed;
    /** The C_03887 buffer belongs to the helper, independently of the native canvas. */
    static final class FillBuffer {final List<Vertex> vertices=new ArrayList<>();Rect bounds;boolean filling;}
    private FillBuffer batch=new FillBuffer();private DepthTree depths;
    private boolean managedDepth;
    private Rect sourceMask;
    private record Frame(Rect clip,double scaleX,double scaleY,double coordinateScaleX,double coordinateScaleY){}
    public SearchCanvas(Backend backend,Primitive primitive,int version,float framebufferScale,int scaledWidth,int scaledHeight){this(backend,primitive,version,framebufferScale,scaledWidth,scaledHeight,List.of());}
    /** Incoming entries are the already-intersected framebuffer rectangles from C_02046's stack. */
    public SearchCanvas(Backend backend,Primitive primitive,int version,float framebufferScale,int scaledWidth,int scaledHeight,List<Scissor> incomingScissors){this.backend=Objects.requireNonNull(backend,"native GUI/GPU/font backend");this.primitive=Objects.requireNonNull(primitive);this.version=version;this.framebufferScale=framebufferScale;this.scaledWidth=scaledWidth;this.scaledHeight=scaledHeight;scissors.addAll(incomingScissors);depths=new DepthTree(scaledWidth,scaledHeight,0.0F);}
    public void push(){flush();if(frames.isEmpty()&&!managedDepth)depths=new DepthTree(scaledWidth,scaledHeight,0.0F);backend.push();frames.push(new Frame(clip,clipScaleX,clipScaleY,coordinateScaleX,coordinateScaleY));}
    void depths(DepthTree tree){depths=tree;managedDepth=true;}
    void attach(FillBuffer buffer){batch=buffer;managedDepth=true;}
    void detach(){batch=new FillBuffer();managedDepth=false;}
    public void scale3(float x,float y,float z){backend.scale3(x,y,z);}
    public void translateZ(float z){backend.translateZ(z);}public void depthBarrier(){backend.sourceDepthBarrier();}
    public void tooltip(List<?> lines,int x,int y){backend.tooltip(lines,x,y);}
    public void deferredTooltipLines(List<?> lines,int x,int y){backend.deferredTooltipLines(lines,x,y);}
    public void deferredTooltipItem(Object item,int x,int y){backend.deferredTooltipItem(item,x,y);}
    public void renderDeferred(int x,int y){backend.renderDeferred(x,y);}
    public void item(SearchDrag.Stack stack,int x,int y){backend.item(stack,x,y);}
    public void legacyItemLighting(){backend.legacyItemLighting();}
    public void icon(String resource,int x,int y,int width,int height,int argb){backend.icon(resource,x,y,width,height,argb);}
    public float fontHeight(){return backend.fontHeight();}
    public void glyphs(String text,int x,int y,boolean shadow){backend.text(text,x,y,-1,shadow);}
    public void matrixPush(){backend.push();}
    public void matrixPop(){backend.pop();}
    public void matrixScale(float x,float y){backend.scale(x,y);}
    public void matrixTranslate(float x,float y){backend.translate(x,y);}
    void logicalState(SearchContext.State state){coordinateScaleX=state.scaleX;coordinateScaleY=state.scaleY;logicalCull=state.cull;}
    private boolean logicalCull=true;
    public void pop(){if(frames.isEmpty())throw new IllegalStateException("UI state stack underflow");flush();Frame f=frames.pop();clip=f.clip();clipScaleX=f.scaleX();clipScaleY=f.scaleY();coordinateScaleX=f.coordinateScaleX();coordinateScaleY=f.coordinateScaleY();applyClip();backend.pop();}
    public void scale(float x,float y){flush();backend.scale(x,y);}
    /** C_03879.m_22279 changes logical culling coordinates independently of the native matrix. */
    public void coordinateScale(double x,double y){coordinateScaleX*=x;coordinateScaleY*=y;}
    public void clip(int x,int y,int width,int height,double scale){Rect next=Rect.sized(x,y,width,height);Rect result=clip==null?next:clip.intersect(next);clipState(result==null?new Rect(-5000,-5000,0,0):result,scale,scale);}
    public void clipState(Rect value,double scaleX,double scaleY){clip=value;clipScaleX=scaleX;clipScaleY=scaleY;applyClip();}
    public void clearClip(){clip=null;applyClip();}
    private void applyClip(){
        flush();if(installed){if(primitive==Primitive.LEGACY_BUFFER)popScissor();else backend.nativeClipEnd();installed=false;}
        if(clip!=null){if(primitive==Primitive.NATIVE_GUI)backend.nativeClip(clip.left(),clip.top(),clip.right(),clip.bottom());else{Rect r=clip.scaled(clipScaleX,clipScaleY);int h=r.bottom()-r.top(),w=r.right()-r.left(),y=scaledHeight-r.bottom();int sx=(int)(r.left()*framebufferScale),sy=(int)(y*framebufferScale),sw=(int)(w*framebufferScale),sh=(int)(h*framebufferScale);if(scissors.isEmpty())backend.scissorEnabled(true);else{Scissor p=scissors.get(scissors.size()-1);int left=Math.max(p.x(),sx),right=Math.min(p.x()+p.width(),sx+sw),bottom=Math.max(p.y(),sy),top=Math.min(p.y()+p.height(),sy+sh);sx=left;sy=bottom;sw=right-left;sh=top-bottom;}Scissor s=new Scissor(sx,sy,sw,sh);scissors.add(s);backend.scissor(s);}installed=true;}
    }
    private void popScissor(){scissors.remove(scissors.size()-1);if(scissors.isEmpty())backend.scissorEnabled(false);else backend.scissor(scissors.get(scissors.size()-1));}
    public Rect clip(){return clip;}public int depth(){return frames.size();}
    public void fill(int x,int y,int width,int height,int argb){
        int left=clip==null?0:clip.left(),top=clip==null?0:clip.top(),right=clip==null?(int)(scaledWidth/coordinateScaleX):clip.right(),bottom=clip==null?(int)(scaledHeight/coordinateScaleY):clip.bottom();
        if(!managedDepth&&logicalCull&&(x+width<left||y+height<top||x>right||y>bottom))return;
        if(primitive==Primitive.NATIVE_GUI){backend.nativeFill(x,y,x+width,y+height,argb);return;}
        // C_04114.m_23212/11/13. Float operands precede promotion to double.
        float fx=x,fy=y,fw=width,fh=height;
        if(!batch.filling){batch.filling=true;backend.state(State.SOURCE_M01257);backend.state(State.SOURCE_M01244);backend.state(State.GL_SMOOTH);batch.vertices.clear();}
        batch.vertices.addAll(List.of(new Vertex(fx,fy+fh,0,argb),new Vertex(fx+fw,fy+fh,0,argb),new Vertex(fx+fw,fy,0,argb),new Vertex(fx,fy,0,argb)));
        if(version>5&&version<29){Rect bounds=Rect.sized(x,y,width,height);batch.bounds=batch.bounds==null?bounds:batch.bounds.union(bounds);}
    }
    /** C_03887.m_22387: contiguous fills share one buffer and one depth region. */
    public void flush(){
        if(batch.filling){
            batch.filling=false;List<Vertex> vertices=List.copyOf(batch.vertices);Rect bounds=batch.bounds;
            // C_04114 clears its builder reference only after native submission
            // returns, and before restoring the three following native states.
            Runnable draw=()->{backend.quad(vertices,"C_00371.f_00747","IMMEDIATE");batch.vertices.clear();backend.state(State.SOURCE_M01243);backend.state(State.SOURCE_M01256);backend.state(State.SOURCE_M01498);};
            if(version>5&&version<29){drawDepth(bounds,draw);batch.bounds=null;}else draw.run();
        }
    }
    private void drawDepth(Rect bounds,Runnable draw){float z=depths.query(bounds);backend.translateZ(z);draw.run();backend.sourceDepthBarrier();backend.translateZ(-z);depths.add(bounds,depths.query(bounds)+0.0F);}
    public void panelMask(int x,int y,int width,int height,boolean f16005,boolean f16007,double scale){sourceMask=Rect.sized(x,y,width,height).scaled(scale,scale);backend.sourcePanelMask(sourceMask,f16005,f16007);}
    public void panelMask(int x,int y,int width,int height,boolean f16005,boolean f16007,double scaleX,double scaleY){sourceMask=Rect.sized(x,y,width,height).scaled(scaleX,scaleY);backend.sourcePanelMask(sourceMask,f16005,f16007);}
    public void panelMaskFlags(boolean first,boolean second){backend.sourcePanelMask(sourceMask,first,second);}
    public void resetPanelMask(){sourceMask=null;backend.sourcePanelMask(null,true,false);}
    public int textWidth(String text){return (int)backend.stringWidth(text);}
    public void text(String text,int x,int y,boolean shadow,float scale){
        if(scale<0.001)return;flush();
        Runnable draw=()->{backend.push();backend.scale(scale,scale);backend.text(text,(int)(x/scale),(int)(y/scale),-1,shadow);backend.pop();};
        if(primitive==Primitive.LEGACY_BUFFER&&version>=6&&version<=29)drawDepth(Rect.sized(x,y,(int)Math.ceil(textWidth(text)*scale),(int)Math.ceil(backend.fontHeight()*scale)),draw);else draw.run();
    }
}
