package dev.lunarmodules.modules.shulkerpreview;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Original tooltip handler priority 200; data component container cache and exact painter sequence. */
public final class ShulkerPreview {
    public static final String ID="SHULKER_PREVIEW";
    public static final String TEXTURE="minecraft:textures/gui/container/shulker_box.png";
    public static final int TOOLTIP_PRIORITY=200;
    public static final String[] SUPPORT_PREDICATES={"X_00011.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH","X_00011.IHRHCIIRRORCHOCRIHHHCRIRRIOHOO"};
    public final Settings settings=new Settings();
    private final Map<Stack,List<? extends Stack>> cache=new HashMap<>();
    public static final class Settings { public boolean enabled=true,alwaysPreview,coloredShulkerPreview=true; public String previewKey="KEY_TAB"; public boolean previewKeyHidden(){return alwaysPreview;} }
    public interface Text {}
    public interface Stack {
        /** Exact instanceof item-block, optional block, instanceof shulker bridge checks. */
        boolean itemIsBlock(); boolean hasBlock(); boolean blockIsShulker();
        int blockColor(); Text displayName();
        /** Null corresponds to absent C_00273.f_00635 data component. Keep null entries. */
        List<? extends Stack> containerItems();
    }
    public interface Tooltip {
        Stack hovered();int x();int y();void cancelled(boolean value);
    }
    public record TextureVertex(double x,double y,double z,float u,float v,int argb) {}
    /** Every numbered operation names the original matrix/native endpoint; no state guesses. */
    public interface Painter {
        void native01253();void globalTextureZ(double z);
        /** C_00371.f_00749.get(resource), four vertices, C_00356.BATCHED. */
        void texturedQuad(String resource,List<TextureVertex> vertices);
        /** C_00516.bridge$blit$v1_21_6 with C_00372.f_00801. */
        void modernBlit(String resource,int x,int y,int u,int v,int width,int height,int atlasWidth,int atlasHeight,int argb);
        void push();void pop();void native01252();void translate(double x,double y,double z);
        float text(Text name,int x,int y,int argb,boolean shadow);
        void modernText(Text name,int x,int y,int argb,boolean shadow);
        void native01491Begin(); // C_00424.m_01259 + C_00652.m_01854().m_00887
        void native01491End(); // m_00888 + m_01260 + m_01247
        float itemZ();void itemZ(float z);void native01498();
        void item(Stack value,int x,int y,boolean effects);
        void blendSrcAlphaOneMinusSrcAlpha();
    }
    public int cachedStacks(){return cache.size();}
    /** C_04533 lifecycle event, separate from tooltip cancellation. */
    public void onContainerEvent(){cache.clear();}
    public boolean preview(Tooltip event,boolean previewKeyDown,boolean supported,int version,Painter p){
        Objects.requireNonNull(event);
        if(!settings.enabled||!supported)return false;
        Stack stack=event.hovered();
        if(stack==null||!stack.itemIsBlock()||!stack.hasBlock()||!stack.blockIsShulker()||!(settings.alwaysPreview||previewKeyDown))return false;
        List<? extends Stack> items;
        if(cache.containsKey(stack))items=cache.get(stack);
        else{
            List<? extends Stack> captured=stack.containerItems();
            // Original toArray snapshots list structure, retaining the actual stack references.
            items=captured==null?List.of():java.util.Collections.unmodifiableList(new java.util.ArrayList<>(captured));
            cache.put(stack,items);
        }
        Objects.requireNonNull(p,"C_00424 / C_00418 native tooltip painter");
        int x=event.x()+8,y=event.y()-8;
        background(p,x,y,stack,version);items(p,items,x,y);
        event.cancelled(true);return true;
    }
    private void background(Painter p,int x,int y,Stack stack,int version){
        p.native01253();int color=-1;
        if(settings.coloredShulkerPreview){color=stack.blockColor();if(color==-16777216)color=-14342875;}
        p.globalTextureZ(400.0);
        texture(p,version,x,y,0f,0f,256f,74f,color);
        texture(p,version,x,y+74,0f,160f,256f,166f,color);
        p.globalTextureZ(0.0);p.push();p.native01252();p.translate(0,0,400.0);
        if(version>=30)p.modernText(stack.displayName(),x+8,y+6,-1,true);
        else p.text(stack.displayName(),x+8,y+6,-1,true);
        p.pop();
    }
    /** C_02046.m_09553 -> m_09552; modern blit ignores the global legacy texture z. */
    private void texture(Painter p,int version,int x,int y,float u0,float v0,float u1,float v1,int color){
        if(version>=30)p.modernBlit(TEXTURE,x,y,(int)u0,(int)v0,(int)(u1-u0),(int)(v1-v0),256,256,color);
        else{
            float minU=u0/256f,minV=v0/256f,maxU=u1/256f,maxV=v1/256f,w=u1-u0,h=v1-v0;
            p.texturedQuad(TEXTURE,List.of(new TextureVertex(x,y,400,minU,minV,color),new TextureVertex(x,y+h,400,minU,maxV,color),new TextureVertex(x+w,y+h,400,maxU,maxV,color),new TextureVertex(x+w,y,400,maxU,minV,color)));
        }
    }
    private void items(Painter p,List<? extends Stack> items,int x,int y){
        p.native01491Begin();p.push();p.translate(0,0,400.0);
        float z=p.itemZ();p.itemZ(400f);p.native01498();
        for(int i=0;i<items.size();i++){
            Stack item=items.get(i);if(item!=null)p.item(item,x+8+i%9*18,y+20+i/9*18-2,true);
        }
        p.itemZ(z);p.native01491End();p.blendSrcAlphaOneMinusSrcAlpha();p.native01498();p.pop();
    }
}
