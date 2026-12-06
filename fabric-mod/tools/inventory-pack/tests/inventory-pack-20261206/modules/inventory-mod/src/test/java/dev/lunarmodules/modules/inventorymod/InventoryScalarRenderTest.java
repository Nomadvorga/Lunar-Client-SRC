package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import static dev.lunarmodules.modules.inventorymod.InventoryControls.*;

/** Focused source arithmetic/short-circuit tests with primitive font/draw inputs. */
public final class InventoryScalarRenderTest {
    private static int checks;
    private static void check(boolean ok,String message){checks++;if(!ok)throw new AssertionError(message);}
    private static void eq(Object a,Object b,String message){check(Objects.equals(a,b),message+": "+a+" != "+b);}
    private static void fails(Class<? extends Throwable> type,Runnable action,String message){try{action.run();throw new AssertionError("no failure: "+message);}catch(Throwable error){check(type.isInstance(error),message+": "+error);}}
    private static Context context(InventoryControlsTest.PrimitivePort p){return new Context(p,new Labels(){public String setting(String key){return key;}public String component(String key){return key;}});}
    public static void main(String[] args){trim();textGeometry();arrows();keys();reset();colorEditor();System.out.println("InventoryScalarRenderTest: "+checks+" checks PASS; per-character trim, font endpoint, signed arrow animation, key mutation failures, reset geometry and color editor cuts");}
    private static void trim(){
        List<String> measured=new ArrayList<>();
        var p=new InventoryControlsTest.PrimitivePort(){@Override public float textWidth(Font font,String text){measured.add(text);return text.equals("§")?-1:text.equals("~")?0:4;}};
        eq(InventoryScalarControls.trim(p,Font.F07357,"ab~c",8),"ab","strict width loop excludes trailing zero-width char");
        eq(measured,List.of("a","b"),"font observes one character at a time");measured.clear();
        eq(InventoryScalarControls.trim(p,Font.F07357,"§labc",9),"§la","bold adds one after a measured glyph");
        eq(measured,List.of("§","l","a","b"),"first overflowing glyph is measured");measured.clear();
        eq(InventoryScalarControls.trim(p,Font.F07357,"abcd",8,true),"cd","reverse assembly keeps original order");
        eq(measured,List.of("d","c"),"reverse font observations");
        eq(InventoryScalarControls.trim(p,Font.F07357,"a",Float.NaN),"","NaN loop condition");
    }
    private static void textGeometry(){
        var p=new InventoryControlsTest.PrimitivePort();p.scale=1.5F;p.endpointOffset=2.25F;var c=context(p);
        var f=new InventoryTextField(c,Font.F07357,"placeholder",17,23);f.layout(0.4F,0.4F,40,14);f.set("ab");f.cursor(1);f.editing(true);p.calls.clear();p.draws.clear();f.paint(2,2);
        eq(f.x(),2F/3,"field x uses original float round/scale");
        check(p.calls.get(0).equals("round:"+f.x()+":"+f.y()+":40.0:14.0:6.0:17"),"outer chrome radius is five plus one and uses color");
        eq(p.calls.subList(1,3),List.of("outline","outline"),"two chrome outlines precede text");
        float top=f.y()+3;
        check(p.draws.contains("text:b:"+(f.x()+4+4+2.25F+1)+":"+top+":-1862270977"),"text suffix uses returned font endpoint plus source offset");
        check(p.calls.get(p.calls.size()-1).equals("cursor:ibeam"),"I-beam follows successful text rendering");
        p.throwOn="outline";p.calls.clear();fails(IllegalStateException.class,()->f.paint(2,2),"chrome failure");eq(p.calls.size(),2,"first outline failure prevents later outline, glyphs and cursor");
        List<Float> scales=new ArrayList<>(List.of(2F,4F,8F,16F));var changing=new InventoryControlsTest.PrimitivePort(){@Override public float scale(){return scales.remove(0);}};
        var editor=new InventoryTextControl(context(changing),"");editor.layout(0.3F,0.3F,40,14);
        eq(editor.field().x(),0.25F,"wrapper geometry precedes field x sampling");eq(editor.field().y(),0.3125F,"field samples y scale separately");check(scales.isEmpty(),"four independent wrapper/field scale samples");
    }
    private static void arrows(){
        var p=new InventoryControlsTest.PrimitivePort();var value=new Options().enumeration("enum",InventorySearch.Position.BOTTOM_MIDDLE,Enum::name);var control=new InventoryScalarControls.Enumeration(context(p),value,null);control.layout(0.24F,0.24F,200);value.set(null);
        check(!control.press(-10,-10,0),"miss does not read enum ordinal");fails(NullPointerException.class,()->control.press(141,1,0),"hit reads current ordinal");value.reset();
        p.draws.clear();control.paint(141,1,true);String texture="texture:lunar:icons/settings/arrow-left-18x18.png:142.25:2.25:9.0:9.0:";
        check(p.draws.contains(texture+0x8000FFFF),"arrow starts at signed source alpha128");p.time+=63;control.paint(141,1,true);
        int packed=0x80808080;int expected=(128+(int)(packed*0.5F)&255)<<24|65535;
        check(p.draws.contains(texture+expected),"mid-hover uses packed signed color, not normalized alpha");p.time+=125;p.draws.clear();control.paint(141,1,true);check(p.draws.contains(texture+0x8000FFFF),"completed white packed integer preserves source alpha128");
        value.listenLater(next->{throw new IllegalStateException("listener");});var before=value.raw();fails(IllegalStateException.class,()->control.press(141,1,0),"enum listener failure");check(value.raw()!=before,"enum raw publication precedes listener failure");
    }
    private static void keys(){
        eq(Input.Key.KEY_LMENU.displayName(),"LALT","source MENU name replacement");
        eq(InventoryScalarControls.bindingText(new Input.Binding(true,true,true,Input.Key.KEY_X)),"CTRL + X","display uses one modifier with control priority");
        var p=new InventoryControlsTest.PrimitivePort();var value=new Options().binding("key",new Input.Binding(Input.Key.KEY_L));var key=new InventoryScalarControls.Key(context(p),value,null);key.layout(0,0,150);key.paint(0,0,false);key.press(70,5,0);
        check(p.draws.stream().anyMatch(s->s.startsWith("text:L:")&&s.endsWith(":536870912")),"button shadow draw is retained");
        value.listenLater(next->{throw new IllegalStateException("listener");});fails(IllegalStateException.class,()->key.key('x',Input.Key.KEY_X),"key listener failure");check(key.editing()&&value.get().key()==Input.Key.KEY_X,"key listener fails before editing clears");eq(key.text(),"?","failed ordinary key leaves old label");
        fails(IllegalStateException.class,()->key.press(1000,1000,4),"mouse listener failure");check(!key.editing()&&value.get().key()==Input.Key.KEY_MOUSE5,"mouse path clears editing before publication");eq(key.text(),"?","failed mouse path does not refresh label");
    }
    private static void reset(){
        var p=new InventoryControlsTest.PrimitivePort();var value=new Options().integer("n",1,0,9);var numeric=new InventoryScalarControls.Numeric(context(p),value,null);numeric.layout(0,0,240);value.set(2);p.draws.clear();numeric.paint(0,0,false);
        check(p.draws.contains("texture:lunar:icons/settings/reset-18x18.png:232.0:4.0:6.0:6.0:"+0xA6FFFFFF),"reset uses inset one, six-pixel texture and rounded alpha166");
        value.set(1);check(numeric.press(232,4,0),"default reset remains hittable after layout even when not painted");eq(value.get(),1,"default reset guard preserves value");
    }
    private static void colorEditor(){
        var p=new InventoryControlsTest.PrimitivePort();p.scale=1.5F;var value=new Options().color("color",0x80402010);var control=new InventoryColorControl(context(p),value,null);control.layout(0.3F,0.3F,350);control.paint(-1,-1,false);control.press(290,5,0);
        check(control.editing(),"header opens the inherited editor");p.calls.clear();p.draws.clear();control.paint(-1,-1,false);
        int outer=p.calls.indexOf("round:"+control.editor().field().x()+":"+control.editor().field().y()+":45.0:10.0:6.0:544831865");
        check(outer>0&&p.calls.subList(outer+1,outer+3).equals(List.of("outline","outline")),"color editor delegates full common chrome");
        check(p.draws.stream().noneMatch(s->s.startsWith("text:#")),"display wrapper text is not substituted for the field");
        p.calls.clear();p.throwOn="outline";fails(IllegalStateException.class,()->control.paint(-1,-1,false),"color editor chrome failure");check(p.calls.stream().noneMatch(s->s.startsWith("texture:")),"field failure prevents color swatch and reset primitives");p.throwOn=null;
        control.release(-10,-10,0);check(control.editing(),"release publishes requested=false before update clears active");eq(control.recent().size(),1,"hex close records current sampled color");
        control.update();check(!control.editing(),"color update clears active after repeat-key primitive");
        control.layout(10.3F,20.3F,350);control.press(300,24,0);p.throwOn="repeat:false";fails(IllegalStateException.class,()->control.key(' ',Input.Key.KEY_RETURN),"repeat primitive failure precedes close callback");check(control.editing(),"failed Return preserves active editor");
    }
}
