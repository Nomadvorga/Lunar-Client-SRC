package dev.lunarmodules.modules.inventorymod;

import dev.lunarmodules.core.*;
import java.util.*;

/** Recovered composite painter, deliberately independent of scalar text geometry. */
public final class InventoryHud {
    public static final String ID="INVENTORY_HUD",TEXTURE="textures/gui/container/inventory.png";
    private final InventoryMod parent;private final int version;
    public final Options options=new Options();
    public final Options.Value<Boolean> mcBackground=options.bool("mcBackground",true),showEmpty=options.bool("showEmpty",true),background=options.bool("background",true),grid=options.bool("grid",true),backgroundColor=options.bool("backgroundColor",false);
    public final Options.ColorValue gridColor=options.color("gridColor",Integer.MIN_VALUE),color=options.color("color",-1);
    public final HudSettings settings=new HudSettings();
    public final Options.Value<Float> scale=options.decimal("scale",1.0F,0.25F,5.0F);
    public final HudPositionState position;
    private InventorySettings.Graph settingGraph;
    private final InventoryMod.Item[] items=new InventoryMod.Item[27];
    private boolean empty=true;private float width,height;
    public InventoryHud(InventoryMod parent,int version){this.parent=parent;this.version=version;settings.x=2;settings.y=2;settings.anchor=Anchor.TOP_LEFT;position=new HudPositionState(settings);scale.listen(value->settings.scale=value);}
    public InventorySettings.Graph settingGraph(){if(settingGraph==null)settingGraph=InventorySettings.hud(this);return settingGraph;}
    public void setEnabled(boolean value){if(settings.enabled!=value){settings.enabled=value;parent.childChanged(ID);}}
    public boolean enabled(){return parent.childEnabled(ID,settings.enabled);}
    public void onC04508(List<? extends InventoryMod.Item> inventory){
        // No guard inside the source handler; InventoryLifecycle owns subscription gating.
        if(inventory==null){Arrays.fill(items,null);empty=true;return;}empty=true;
        for(int i=9;i<inventory.size();i++){InventoryMod.Item item=inventory.get(i);if(item!=null&&(item.empty()||item.count()<1))item=null;items[i-9]=item;if(item!=null)empty=false;}
    }
    public boolean empty(){return empty;}public List<InventoryMod.Item> items(){return Collections.unmodifiableList(Arrays.asList(items.clone()));}
    public record Vertex(double x,double y,double z,float u,float v,int argb){}
    public record TextureQuad(String texture,List<Vertex> vertices,String pipeline,String drawMode){public TextureQuad{vertices=List.copyOf(vertices);}}
    public enum ItemState { SOURCE_M01259, SOURCE_M00887, SOURCE_M00888, SOURCE_M01260, SOURCE_M01247 }
    public interface Canvas {
        void push();void pop();void translate(double x,double y,double z);void scale(float x,float y,float z);
        void texture(TextureQuad quad);void fill(float x,float y,float width,float height,int argb);
        void itemState(ItemState state);void item(InventoryMod.Item item,int x,int y,boolean effects);
    }
    public boolean visible(boolean preview){boolean visible=preview||showEmpty.get()||!empty;width=visible?320.0F:0.0F;height=visible?107.0F:0.0F;return visible;}
    public HudPlacement render(Canvas out,HudRenderGate.Frame frame,boolean preview,int vw,int vh,InventoryMod.ColorContext colors){
        if(!HudRenderGate.frameAllowed(frame)||!HudRenderGate.moduleAllowed(frame,enabled(),false,false))return null;
        if(!HudRenderGate.rendererAllowed(frame,false,true))return null;
        InventoryLifecycle lifecycle=parent.lifecycle();
        if(lifecycle==null?!visible(preview):!lifecycle.child(ID).rendererEligible(preview,()->visible(preview)))return null;
        HudPlacement p=HudPlacement.calculate(settings.anchor,vw,vh,width,height,settings.x,settings.y,settings.scale);
        if(settings.positionGridFactor>0)p=p.pixelAligned(settings.positionGridFactor);
        out.push();out.scale(settings.scale,settings.scale,1.0F);renderAt(out,p.x(),p.y(),colors);out.pop();return p;
    }
    private int sample(Options.ColorValue c,InventoryMod.ColorContext ctx){return c.sample(0,ctx.scaledWidth(),ctx.scaledHeight(),ctx.sourceNanos());}
    public void renderAt(Canvas out,float x,float y,InventoryMod.ColorContext ctx){
        out.push();out.translate(Math.round(x),Math.round(y),0.0);
        if(background.get()){
            if(mcBackground.get()){
                int argb=backgroundColor.get()?sample(color,ctx):-570425345;
                out.texture(new TextureQuad(TEXTURE,List.of(new Vertex(0,height,0,0.02734375F,0.53515625F,argb),new Vertex(width,height,0,0.66015625F,0.53515625F,argb),new Vertex(width,0,0,0.66015625F,0.32421875F,argb),new Vertex(0,0,0,0.02734375F,0.32421875F,argb)),"C_00371.f_00749","IMMEDIATE"));
            }else{
                out.fill(0,0,width,height,backgroundColor.get()?sample(color,ctx):Integer.MIN_VALUE);
                if(grid.get()){
                    int argb=sample(gridColor,ctx);
                    out.fill(2,36,317.5F+1.0F-2.0F,1.0F,argb);out.fill(2,height-36.0F,317.5F+1.0F-2.0F,1.0F,argb);
                    for(int i=1;i<9;i++)out.fill(i*35.5F,2.0F+1.0F,1.0F,(height-2.0F)-(2.0F+1.0F),argb);
                }
            }
        }
        if(empty){out.pop();return;}
        for(int i=0;i<items.length;i++){
            InventoryMod.Item item=items[i];if(item==null||item.empty()||item.count()<1)continue;
            out.push();try{int col=i%9,row=i/9;out.scale(2.0F,2.0F,1.0F);out.translate(1.0F+col*17.75F,0.5F+row*18.0F,0.0);
                out.itemState(ItemState.SOURCE_M01259);out.itemState(ItemState.SOURCE_M00887);out.item(item,0,0,true);out.itemState(ItemState.SOURCE_M00888);out.itemState(ItemState.SOURCE_M01260);out.itemState(ItemState.SOURCE_M01247);
            }finally{out.pop();}
        }
        out.pop();
    }
    public List<InventoryMod.UiOption> uiOptions(){return settingGraph().uiOptions();}
}
