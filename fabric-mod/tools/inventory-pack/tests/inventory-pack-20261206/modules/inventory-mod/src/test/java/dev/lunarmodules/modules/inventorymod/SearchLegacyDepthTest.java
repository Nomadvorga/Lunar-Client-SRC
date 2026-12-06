package dev.lunarmodules.modules.inventorymod;

import java.lang.reflect.Proxy;
import java.util.*;

/** C_03873 legacy dispatch is max=29; item callers add no version>=6 guard.
 * Backend barrier calls below count dispatch wrappers, not GPU effects. */
public final class SearchLegacyDepthTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String label){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(label+": "+actual+" != "+expected);}
    private static void fails(Runnable action){checks++;try{action.run();}catch(IllegalStateException expected){return;}throw new AssertionError("Expected native callback failure");}
    private static final Rect BOUNDS=Rect.sized(20,20,16,16);
    private static final SearchRuntime.Input INPUT=new SearchRuntime.Input(){
        public boolean mouseButtonDown(int button){return false;}public boolean shiftDown(){return false;}
        public long systemTime(){return 1000L;}public Object currentScreen(){return null;}
    };
    private static final class Item implements SearchDrag.Stack {
        public boolean empty(){return false;}public int count(){return 1;}public void count(int count){}
        public int maxCount(){return 64;}public Item copy(){return new Item();}
        public boolean itemEqual(SearchDrag.Stack other){return other instanceof Item;}public Object tag(){return null;}
        public String displayName(){return "depth item";}public List<String> tooltip(){return List.of();}
        public boolean damaged(){return false;}public int damage(){return 0;}public int maxDamage(){return 100;}
    }
    private static final class Recorder {
        float z;int barriers,lights;String failure;final List<Float> itemZ=new ArrayList<>();final List<String> calls=new ArrayList<>();
        final SearchCanvas.Backend backend=(SearchCanvas.Backend)Proxy.newProxyInstance(SearchLegacyDepthTest.class.getClassLoader(),new Class<?>[]{SearchCanvas.Backend.class},(proxy,method,args)->{
            switch(method.getName()){
                case "stringWidth":return (float)((String)args[0]).length()*6F;
                case "fontHeight":return 9F;
                case "translateZ":z+=(Float)args[0];calls.add("z:"+args[0]);break;
                case "sourceDepthBarrier":barriers++;calls.add("barrier");if("barrier".equals(failure))throw new IllegalStateException("barrier");break;
                case "legacyItemLighting":lights++;calls.add("lighting");break;
                case "item":itemZ.add(z);calls.add("item");if("item".equals(failure))throw new IllegalStateException("item");break;
                case "toString":return "LegacyDepthRecorder";
                case "hashCode":return System.identityHashCode(proxy);
                case "equals":return proxy==args[0];
                default:if(method.getReturnType()!=void.class)throw new AssertionError("Unexpected observation: "+method.getName());
            }
            return null;
        });
    }
    private static SearchContext start(int version,Recorder recorder){
        SearchContext context=new SearchContext(()->1000L);
        SearchCanvas canvas=new SearchCanvas(recorder.backend,version<=29?SearchCanvas.Primitive.LEGACY_BUFFER:SearchCanvas.Primitive.NATIVE_GUI,version,1F,800,600);
        context.start("depth",new Object(),-1000,-1000,true,canvas,new SearchRuntime(version,800,600,800,600,1D,INPUT,null,context.events));
        return context;
    }
    private static void overlap(){
        for(int version:new int[]{1,5,6,28,29,30,31}){
            Recorder recorder=new Recorder();SearchContext context=start(version,recorder);SearchItems items=new SearchItems(context,new SearchItemFeatures());
            eq(items.item(new Item(),20,20,false,false),-1,"first item hit");eq(items.item(new Item(),20,20,false,false),-1,"second item hit");
            boolean legacy=version<=29;float base=version<=5?35F:-100F;
            eq(recorder.itemZ,legacy?List.of(base,base+70F):List.of(base,base),"overlap Z at version "+version);
            eq(context.depthAt(BOUNDS),legacy?140F:0F,"stored spatial depth at version "+version);
            eq(recorder.barriers,legacy?2:0,"legacy wrapper dispatch count");eq(recorder.lights,version<=5?2:0,"separate old lighting gate");eq(recorder.z,0F,"successful matrices restored");
            context.end();eq(context.screen(),null,"frame identity cleared");eq(context.depth(),0,"frame stack cleared");
        }
    }
    private static void spatialAndReset(){
        Recorder recorder=new Recorder();SearchContext context=start(5,recorder);SearchItems items=new SearchItems(context,new SearchItemFeatures());
        items.item(new Item(),20,20,false,false);items.item(new Item(),200,200,false,false);items.item(new Item(),21,21,false,false);
        eq(recorder.itemZ,List.of(35F,35F,105F),"only intersecting paints accumulate");eq(context.depthAt(BOUNDS),140F,"overlap retained");
        eq(context.depthAt(Rect.sized(200,200,16,16)),70F,"distant paint independent");
        context.end();SearchCanvas next=new SearchCanvas(recorder.backend,SearchCanvas.Primitive.LEGACY_BUFFER,5,1F,800,600);
        context.start("next",new Object(),-1000,-1000,true,next,new SearchRuntime(5,800,600,800,600,1D,INPUT,null,context.events));
        eq(context.depthAt(BOUNDS),0F,"next frame recreates depth tree");context.end();
    }
    private static void failureCuts(){
        for(int version:new int[]{5,29,30})for(String stage:List.of("item","barrier")){
            if(version==30&&stage.equals("barrier"))continue;
            Recorder recorder=new Recorder();SearchContext context=start(version,recorder);context.addDepth(BOUNDS,11F);recorder.failure=stage;
            fails(()->new SearchItems(context,new SearchItemFeatures()).item(new Item(),20,20,false,false));
            float base=version<=5?35F:-100F,depth=version<=29?11F:0F;
            eq(context.depthAt(BOUNDS),depth,"failure precedes caller's depth addition");
            eq(recorder.z,stage.equals("item")?depth+base:depth,"source has no failure matrix cleanup");
            eq(recorder.barriers,stage.equals("barrier")?1:0,"failed item skips barrier");
            eq(context.key(),"depth","failure retains frame key");eq(context.depth(),1,"failure retains logical frame");
        }
    }
    public static void main(String[] args){overlap();spatialAndReset();failureCuts();System.out.println("SearchLegacyDepthTest: "+checks+" checks PASS; source-derived legacy spatial state and failure cuts, no native GPU execution");}
}
