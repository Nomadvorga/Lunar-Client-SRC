package dev.lunarmodules.modules.inventorymod;

import dev.lunarmodules.core.*;
import java.util.*;

/** C_04309.m_24295's outer (s,s,1), through actual Inventory slot drawing.
 * Matrix recording verifies orchestration, not native rendering or pixels. */
public final class InventoryHudTransformTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String label){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(label+": "+actual+" != "+expected);}
    private record Item(int slot) implements InventoryMod.Item {
        public boolean empty(){return false;}public int count(){return 1;}
        public String displayName(){return "slot "+slot;}public List<String> tooltip(){return List.of();}
    }
    private record Matrix(float x,float y,float z,double tx,double ty,double tz){
        Matrix scale(float sx,float sy,float sz){return new Matrix(x*sx,y*sy,z*sz,tx,ty,tz);}
        Matrix translate(double dx,double dy,double dz){return new Matrix(x,y,z,tx+x*dx,ty+y*dy,tz+z*dz);}
    }
    private record Draw(InventoryMod.Item item,Matrix matrix,int x,int y,boolean effects){}
    private static final Matrix IDENTITY=new Matrix(1,1,1,0,0,0);
    private static final class Canvas implements InventoryHud.Canvas {
        final Deque<Matrix> stack=new ArrayDeque<>();Matrix current=IDENTITY;
        final List<List<Float>> scales=new ArrayList<>();final List<Draw> draws=new ArrayList<>();
        boolean failItem;
        public void push(){stack.push(current);}public void pop(){current=stack.pop();}
        public void translate(double x,double y,double z){current=current.translate(x,y,z);}
        public void scale(float x,float y,float z){scales.add(List.of(x,y,z));current=current.scale(x,y,z);}
        public void texture(InventoryHud.TextureQuad quad){}public void fill(float x,float y,float w,float h,int color){}
        public void itemState(InventoryHud.ItemState state){}
        public void item(InventoryMod.Item item,int x,int y,boolean effects){draws.add(new Draw(item,current,x,y,effects));if(failItem)throw new IllegalStateException("item");}
    }
    private static final HudRenderGate.Frame FRAME=new HudRenderGate.Frame(false,false,false,false,false,false,false,false,false,true);
    private static InventoryHud hud(float scale,List<Integer> occupied){
        InventoryMod mod=new InventoryMod(30);mod.setEnabled(true);InventoryHud hud=mod.hud;hud.setEnabled(true);hud.scale.set(scale);
        List<InventoryMod.Item> slots=new ArrayList<>(Collections.nCopies(36,null));for(int slot:occupied)slots.set(slot,new Item(slot));
        hud.onC04508(slots);hud.showEmpty.set(false);hud.settings.positionGridFactor=2D;return hud;
    }
    private static HudPlacement render(InventoryHud hud,Canvas out,boolean preview){return hud.render(out,FRAME,preview,801,601,new InventoryMod.ColorContext(801,601,()->0L));}
    private static void items(){
        List<Integer> slots=List.of(9,17,18,35);
        for(float scale:new float[]{0.25F,0.5F,1F,1.5F,2F,5F}){
            InventoryHud hud=hud(scale,slots);Canvas out=new Canvas();HudPlacement placement=render(hud,out,false);
            eq(placement!=null,true,"ordinary HUD reached");eq(out.scales.get(0),List.of(scale,scale,1F),"source outer transform preserves Z");
            eq(out.draws.size(),slots.size(),"ordinary slots reach item boundary");eq(out.scales.size(),slots.size()+1,"one outer and one scale per item");
            for(int i=0;i<slots.size();i++){
                int slot=slots.get(i),index=slot-9;Draw draw=out.draws.get(i);
                eq(draw.item(),new Item(slot),"slot order/identity");eq(out.scales.get(i+1),List.of(2F,2F,1F),"inner painter scale unchanged");
                eq(draw.matrix().x(),scale*2F,"cumulative item X");eq(draw.matrix().y(),scale*2F,"cumulative item Y");eq(draw.matrix().z(),1F,"cumulative item Z");
                double tx=scale*Math.round(placement.x())+(scale*2F)*(1F+index%9*17.75F);
                double ty=scale*Math.round(placement.y())+(scale*2F)*(0.5F+index/9*18F);
                eq(draw.matrix().tx(),tx,"item column translation");eq(draw.matrix().ty(),ty,"item row translation");eq(draw.matrix().tz(),0D,"item Z translation");
                eq(draw.x(),0,"item primitive X");eq(draw.y(),0,"item primitive Y");eq(draw.effects(),true,"item effects");
            }
            eq(out.stack.isEmpty(),true,"success restores matrix stack");eq(out.current,IDENTITY,"success restores all matrix components");
        }
    }
    private static void visibilityAndFailure(){
        InventoryHud empty=hud(2F,List.of());Canvas hidden=new Canvas();eq(render(empty,hidden,false),null,"empty hidden HUD");eq(hidden.scales,List.of(),"hidden HUD has no transform");
        Canvas preview=new Canvas();eq(render(empty,preview,true)!=null,true,"preview shows empty HUD");eq(preview.scales,List.of(List.of(2F,2F,1F)),"preview preserves outer Z");eq(preview.draws,List.of(),"empty preview draws no items");eq(preview.current,IDENTITY,"preview matrix restored");
        InventoryHud hud=hud(2F,List.of(9));Canvas failure=new Canvas();failure.failItem=true;checks++;
        try{render(hud,failure,false);throw new AssertionError("Expected item failure");}catch(IllegalStateException expected){eq(expected.getMessage(),"item","primitive failure propagated");}
        eq(failure.draws.get(0).matrix().z(),1F,"Z preserved even at failing primitive");
        eq(failure.stack.size(),2,"item finally restores only its own matrix");eq(failure.current.x(),2F,"failure retains outer X scale");eq(failure.current.z(),1F,"failure retains unit Z");
    }
    public static void main(String[] args){items();visibilityAndFailure();System.out.println("InventoryHudTransformTest: "+checks+" checks PASS; ordinary slot rendering, outer XY-only scale, placement and failure retention; recording matrices only");}
}
