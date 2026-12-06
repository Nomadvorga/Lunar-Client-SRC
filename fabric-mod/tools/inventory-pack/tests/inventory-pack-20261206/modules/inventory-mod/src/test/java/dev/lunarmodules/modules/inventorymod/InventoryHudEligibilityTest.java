package dev.lunarmodules.modules.inventorymod;

import dev.lunarmodules.core.*;
import java.lang.reflect.Field;
import java.util.*;

/** C_04336.m_24436 through the actual InventoryHud render entry.
 * Original Lunar classes are static authority only, never runtime inputs. */
public final class InventoryHudEligibilityTest {
    private static int checks;
    private static final HudRenderGate.Frame FRAME=new HudRenderGate.Frame(false,false,false,false,false,false,false,false,false,true);
    private static final class Canvas implements InventoryHud.Canvas {
        final List<String> events=new ArrayList<>();
        public void push(){events.add("push");}public void pop(){events.add("pop");}
        public void translate(double x,double y,double z){events.add("translate");}
        public void scale(float x,float y,float z){events.add("scale");}
        public void texture(InventoryHud.TextureQuad quad){events.add("texture");}
        public void fill(float x,float y,float w,float h,int color){events.add("fill");}
        public void itemState(InventoryHud.ItemState state){events.add("item-state");}
        public void item(InventoryMod.Item item,int x,int y,boolean effects){events.add("item");}
    }
    private record Fixture(InventoryMod owner,InventoryHud hud,InventoryLifecycle.Node node,Canvas canvas){}
    private static Fixture fixture(){
        InventoryMod owner=new InventoryMod(30);owner.setEnabled(true);owner.hud.setEnabled(true);
        InventoryLifecycle lifecycle=owner.initialize();
        return new Fixture(owner,owner.hud,lifecycle.child(InventoryHud.ID),new Canvas());
    }
    private static void eq(Object actual,Object expected,String label){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(label+": "+actual+" != "+expected);}
    private static float dimension(InventoryHud hud,String name){try{Field field=InventoryHud.class.getDeclaredField(name);field.setAccessible(true);return field.getFloat(hud);}catch(ReflectiveOperationException failure){throw new AssertionError(failure);}}
    private static HudPlacement render(Fixture fixture,boolean preview){return render(fixture,FRAME,preview);}
    private static HudPlacement render(Fixture fixture,HudRenderGate.Frame frame,boolean preview){return fixture.hud.render(fixture.canvas,frame,preview,801,601,new InventoryMod.ColorContext(801,601,()->0L));}
    private static void vetoAndVisibility(){
        Fixture f=fixture();f.hud.visible(true);f.hud.showEmpty.set(false);
        f.node.traits().put(InventoryLifecycle.DYNAMIC,()->{f.canvas.events.add("dynamic");return false;});
        eq(render(f,false),null,"dynamic veto rejects actual render");
        eq(f.canvas.events,List.of("dynamic"),"veto precedes all matrix/raster calls");
        eq(dimension(f.hud,"width"),320F,"veto skips width publication by visibility");
        eq(dimension(f.hud,"height"),107F,"veto skips height publication by visibility");
        f.canvas.events.clear();
        f.node.traits().put(InventoryLifecycle.DYNAMIC,()->{f.canvas.events.add("dynamic");return true;});
        eq(render(f,false),null,"eligible dynamic still respects empty visibility");
        eq(f.canvas.events,List.of("dynamic"),"hidden visibility emits nothing");
        eq(dimension(f.hud,"width"),0F,"accepted gate reaches width publication");
        eq(dimension(f.hud,"height"),0F,"accepted gate reaches height publication");
        f.hud.showEmpty.set(true);f.canvas.events.clear();
        eq(render(f,false)!=null,true,"eligible dynamic reaches real painter");
        eq(f.canvas.events.get(0),"dynamic","dynamic is observed before painter");
        eq(Collections.frequency(f.canvas.events,"dynamic"),1,"one dynamic sample per render");
        eq(Collections.frequency(f.canvas.events,"texture"),1,"one background draw");
    }
    private static void previewAndAbsence(){
        Fixture f=fixture();f.hud.showEmpty.set(false);
        f.node.traits().put(InventoryLifecycle.DYNAMIC,()->{throw new AssertionError("preview sampled dynamic");});
        eq(render(f,true)!=null,true,"preview bypasses dynamic predicate");
        eq(Collections.frequency(f.canvas.events,"texture"),1,"preview still reaches own visibility/painter");
        eq(dimension(f.hud,"width"),320F,"preview publishes normal width");
        f.node.traits().remove(InventoryLifecycle.DYNAMIC);f.canvas.events.clear();
        eq(render(f,false),null,"absent capability still respects hidden empty HUD");
        eq(f.canvas.events,List.of(),"absent capability does not invent native observations");
        f.hud.showEmpty.set(true);
        eq(render(f,false)!=null,true,"absent capability permits ordinary visibility");
        eq(Collections.frequency(f.canvas.events,"texture"),1,"absent capability paints normally");
        InventoryMod detached=new InventoryMod(30);detached.setEnabled(true);detached.hud.setEnabled(true);Canvas canvas=new Canvas();
        eq(detached.hud.render(canvas,FRAME,false,801,601,new InventoryMod.ColorContext(801,601,()->0L))!=null,true,"detached compatibility route remains usable");
        eq(Collections.frequency(canvas.events,"texture"),1,"detached route keeps painter");
    }
    private static void earlierGates(){
        Fixture f=fixture();int[] calls={0};f.node.traits().put(InventoryLifecycle.DYNAMIC,()->{calls[0]++;return true;});
        HudRenderGate.Frame debug=new HudRenderGate.Frame(false,true,false,false,false,false,false,false,false,true);
        eq(render(f,debug,false),null,"frame gate rejects before capability");
        eq(calls[0],0,"frame rejection skips dynamic");
        eq(f.canvas.events,List.of(),"frame rejection skips painter");
        HudRenderGate.Frame phase=new HudRenderGate.Frame(false,false,false,false,false,false,false,false,true,true);
        eq(render(f,phase,false),null,"phase gate rejects before capability");
        eq(calls[0],0,"phase rejection skips dynamic");
        f.hud.setEnabled(false);int afterDisable=calls[0];
        eq(render(f,false),null,"disabled HUD rejects before capability");
        eq(calls[0],afterDisable,"disabled render adds no dynamic sample after switch processing");
        eq(f.canvas.events,List.of(),"disabled rejection skips painter");
    }
    private static void failures(){
        for(boolean error:new boolean[]{false,true}){
            Fixture f=fixture();f.hud.visible(true);f.hud.showEmpty.set(false);
            RuntimeException ordinary=new IllegalStateException("dynamic");Error severe=new LinkageError("dynamic");
            Throwable expected=error?severe:ordinary;
            f.node.traits().put(InventoryLifecycle.DYNAMIC,()->{f.canvas.events.add("dynamic");if(error)throw severe;throw ordinary;});
            Throwable actual=null;try{render(f,false);}catch(RuntimeException|Error failure){actual=failure;}
            eq(actual==expected,true,"dynamic failure escapes by identity");
            eq(f.canvas.events,List.of("dynamic"),"dynamic failure precedes painter");
            eq(dimension(f.hud,"width"),320F,"dynamic failure retains width");
            eq(dimension(f.hud,"height"),107F,"dynamic failure retains height");
            f.canvas.events.clear();eq(render(f,true)!=null,true,"preview bypasses failing capability");
            eq(Collections.frequency(f.canvas.events,"texture"),1,"preview renders after bypass");
        }
    }
    public static void main(String[] args){vetoAndVisibility();previewAndAbsence();earlierGates();failures();System.out.println("InventoryHudEligibilityTest: "+checks+" checks PASS; actual render dynamic/preview/visibility ordering and failure cuts, portable observations only");}
}
