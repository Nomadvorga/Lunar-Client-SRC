package dev.lunarmodules.modules.inventorymod;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class SearchCanvasTest {
    private static int checks;
    private static void check(boolean condition,String message){checks++;if(!condition)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    static class Backend implements SearchCanvas.Backend {
        final List<String> calls=new ArrayList<>();final List<List<SearchCanvas.Vertex>> batches=new ArrayList<>();
        final List<SearchCanvas.Scissor> scissors=new ArrayList<>();int matrices;
        public void push(){matrices++;calls.add("push");}public void pop(){matrices--;calls.add("pop");}
        public void scale(float x,float y){calls.add("scale:"+x+","+y);}public void flush(){calls.add("flush");}
        public void scissorEnabled(boolean value){calls.add("scissor:"+value);}public void scissor(SearchCanvas.Scissor rect){scissors.add(rect);}
        public void nativeClip(int l,int t,int r,int b){calls.add("clip:"+l+","+t+","+r+","+b);}public void nativeClipEnd(){calls.add("clipEnd");}
        public void nativeFill(int l,int t,int r,int b,int color){calls.add("fill:"+l+","+t+","+r+","+b+","+color);}
        public void state(SearchCanvas.State state){calls.add(state.name());}
        public void quad(List<SearchCanvas.Vertex> vertices,String pipeline,String drawMode){eq(pipeline,"C_00371.f_00747","source fill pipeline");eq(drawMode,"IMMEDIATE","source fill draw mode");batches.add(vertices);calls.add("quad");}
        public float stringWidth(String text){return text.length()*6.75F;}public float fontHeight(){return 9.5F;}
        public void text(String text,int x,int y,int color,boolean shadow){calls.add("text:"+text+":"+x+","+y+","+color+","+shadow);}
        public void translateZ(float amount){calls.add("z:"+amount);}public void sourceDepthBarrier(){calls.add("depthBarrier");}
        public void sourcePanelMask(Rect rect,boolean a,boolean b){calls.add("mask:"+rect+":"+a+","+b);}
        public void item(SearchDrag.Stack stack,int x,int y){calls.add("item:"+x+","+y);}
        public void tooltip(List<?> lines,int x,int y){calls.add("tooltip:"+x+","+y);}
    }
    public static void main(String[] args){
        depth();clipping();incomingScissors();scaledCulling();batching();contextClipping();fullFrame();ownedBuffer();overlay();fillFailures();
        check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/inventory-mod"),"module cwd");
        System.out.println("SearchCanvasTest: "+checks+" checks PASS; static-source spatial/batch/scissor fixtures");
    }
    private static void depth(){
        DepthTree tree=new DepthTree(11,9,0);eq(tree.query(Rect.sized(2,2,1,1)),0.0F,"empty baseline");
        tree.add(Rect.sized(0,0,2,2),3);eq(tree.query(Rect.sized(2,2,1,1)),3.0F,"inclusive touching edge");
        eq(tree.query(Rect.sized(3,3,1,1)),0.0F,"nonintersection baseline");
        tree.add(Rect.sized(-5,-5,5,5),8);eq(tree.query(Rect.sized(-6,-6,1,1)),8.0F,"outside list touching edge");
        eq(tree.max(),8.0F,"global maximum");
        for(int i=0;i<8;i++)tree.add(Rect.sized(i,4,0,0),10+i);
        eq(tree.query(Rect.sized(0,0,11,9)),17.0F,"subdivision retains maximum");
        eq(tree.query(Rect.sized(7,4,0,0)),17.0F,"odd dimension subdivision query");
        eq(new DepthTree(4,4,-2).query(Rect.sized(10,10,1,1)),Float.MIN_VALUE,"source positive MIN_VALUE sentinel");
        eq(DepthTree.withoutResolution(0).query(Rect.sized(1919,1079,1,1)),0.0F,"source fallback1920x1080");
    }
    private static void clipping(){
        Backend b=new Backend();var c=new SearchCanvas(b,SearchCanvas.Primitive.LEGACY_BUFFER,5,2.5F,800,600);
        c.push();c.clip(-3,-5,7,14,0.5);
        eq(b.scissors.get(0),new SearchCanvas.Scissor(-2,1490,7,15),"edge casts precede framebuffer conversion");
        c.push();c.clip(0,0,2,2,1.5);eq(c.clip(),Rect.sized(0,0,2,2),"logical clip intersection");
        c.pop();eq(b.scissors.get(b.scissors.size()-1),new SearchCanvas.Scissor(-2,1490,7,15),"pop restores prior scale and scissor");
        c.pop();eq(c.depth(),0,"stack balanced");check(b.calls.contains("scissor:false"),"final scissor disable");
        try{c.pop();throw new AssertionError("underflow");}catch(IllegalStateException expected){check(expected.getMessage().contains("underflow"),"underflow explicit");}
        b=new Backend();c=new SearchCanvas(b,SearchCanvas.Primitive.NATIVE_GUI,30,2,800,600);
        c.push();c.clip(2,3,4,5,1.5);check(b.calls.contains("clip:2,3,6,8"),"native clip is unscaled");
        c.clip(40,40,2,2,1);eq(c.clip(),new Rect(-5000,-5000,0,0),"original disjoint sentinel retains zero right/bottom endpoints");
        check(b.calls.contains("clip:-5000,-5000,0,0"),"sentinel native endpoints from C_03889 static initializer");
        int before=b.calls.size();c.fill(40,40,2,2,-1);eq(b.calls.size(),before,"fully clipped fill culled");
        c.fill(-1,-1,0,0,-1);check(b.calls.contains("fill:-1,-1,-1,-1,-1"),"original sentinel remains a large negative-coordinate rectangle");c.pop();
        check(b.calls.contains("clipEnd"),"native clip teardown");
    }
    private static void batching(){
        for(int version:new int[]{5,6,28,29,30}){
            Backend b=new Backend();var c=new SearchCanvas(b,SearchCanvas.Primitive.LEGACY_BUFFER,version,1,800,600);
            c.push();c.fill(2,3,4,5,11);c.fill(10,20,2,3,12);
            eq(b.batches.size(),0,"fill remains buffered v"+version);c.text("ab",7,9,true,0.5F);
            eq(b.batches.size(),1,"text flushes single fill batch v"+version);eq(b.batches.get(0).size(),8,"two quads in one batch");
            eq(b.batches.get(0).subList(0,4),List.of(new SearchCanvas.Vertex(2,8,0,11),new SearchCanvas.Vertex(6,8,0,11),new SearchCanvas.Vertex(6,3,0,11),new SearchCanvas.Vertex(2,3,0,11)),"quad order");
            check(b.calls.contains("text:ab:14,18,-1,true"),"text integer division by scale");
            eq(b.calls.stream().filter("depthBarrier"::equals).count(),(version>=6&&version<=28)?2L:version==29?1L:0L,"source distinct fill/text version gates");
            c.pop();eq(b.matrices,0,"native matrices balanced");
            eq(b.calls.stream().filter("SOURCE_M01257"::equals).count(),1L,"batch begin once");
            eq(b.calls.stream().filter("SOURCE_M01498"::equals).count(),1L,"batch end state once");
            int count=b.calls.size();c.text("hidden",1,1,false,0.0009F);eq(b.calls.size(),count,"small text scale ignored");
        }
        Backend b=new Backend();var c=new SearchCanvas(b,SearchCanvas.Primitive.NATIVE_GUI,29,1,800,600);
        c.push();c.fill(2,3,4,5,17);check(b.calls.contains("fill:2,3,6,8,17"),"native fill endpoints");
        c.text("x",1,1,false,1);c.pop();check(!b.calls.contains("depthBarrier"),"native path bypasses legacy depth tracker");
        eq(b.batches.size(),0,"native path has no legacy quads");
    }
    private static void incomingScissors(){
        Backend b=new Backend();var incoming=new SearchCanvas.Scissor(10,20,60,80);
        var c=new SearchCanvas(b,SearchCanvas.Primitive.LEGACY_BUFFER,5,1,100,100,List.of(incoming));
        c.push();c.clip(0,0,50,100,1);
        eq(b.scissors.get(0),new SearchCanvas.Scissor(10,20,40,80),"intersect incoming framebuffer scissor");
        check(!b.calls.contains("scissor:true"),"existing scissor stays enabled");
        c.push();c.clip(15,10,20,30,1);c.pop();c.pop();
        eq(b.scissors.get(b.scissors.size()-1),incoming,"restore incoming scissor after all frames");
        check(!b.calls.contains("scissor:false"),"incoming stack remains enabled");
        c.push();c.clip(90,90,5,5,1);c.pop();
        eq(b.scissors.get(b.scissors.size()-1),incoming,"incoming stack survives another frame");
    }
    private static void scaledCulling(){
        Backend b=new Backend();var c=new SearchCanvas(b,SearchCanvas.Primitive.NATIVE_GUI,30,1,800,600);
        c.push();c.coordinateScale(0.5,0.25);c.fill(1000,1000,4,4,1);
        check(b.calls.contains("fill:1000,1000,1004,1004,1"),"fractional UI scale enlarges logical viewport");
        c.push();c.coordinateScale(4,8);int before=b.calls.size();c.fill(401,0,1,1,2);c.fill(0,301,1,1,2);
        eq(b.calls.size(),before,"independent cumulative x/y scales cull outside");
        c.fill(400,300,0,0,3);check(b.calls.contains("fill:400,300,400,300,3"),"touching viewport edge is visible");
        c.pop();c.fill(1000,1000,4,4,4);check(b.calls.contains("fill:1000,1000,1004,1004,4"),"pop restores logical scales");
        c.pop();before=b.calls.size();c.fill(1000,1000,4,4,5);eq(b.calls.size(),before,"outer pop restores identity scale");
    }
    private static void contextClipping(){
        Backend b=new Backend();var canvas=new SearchCanvas(b,SearchCanvas.Primitive.LEGACY_BUFFER,5,2,800,600);SearchContext context=new SearchContext(()->0);
        context.startInput("A",new Object(),0,0,true,canvas);context.coordinateScale(1.5,2.25,1);context.replaceClip(2,3,10,11);
        var parent=new SearchCanvas.Scissor(6,1138,30,50);eq(b.scissors.get(b.scissors.size()-1),parent,"separate x/y casts before framebuffer conversion");
        canvas.fill(2,3,2,2,-1);context.pushState();eq(b.batches.size(),1,"logical context push drains queued fills");context.replaceClip(3,4,5,6);canvas.fill(3,4,1,1,-2);context.popState();eq(b.batches.size(),2,"logical context pop drains child's fills");eq(b.scissors.get(b.scissors.size()-1),parent,"context pop restores parent scissor and both scales");eq(b.matrices,0,"logical context stack owns no native matrices");
        canvas.panelMask(2,3,10,11,true,false,1.5,2.25);check(b.calls.contains("mask:Rect[left=3, top=6, right=18, bottom=31]:true,false"),"panel mask uses independent x/y edge casts");
        context.endInput();
    }
    private static void fullFrame(){
        Backend b=new Backend();SearchCanvas canvas=new SearchCanvas(b,SearchCanvas.Primitive.LEGACY_BUFFER,6,1,100,60);SearchContext context=new SearchContext(()->0);
        SearchRuntime runtime=new SearchRuntime(6,100,60,100,60,1,new SearchRuntime.Input(){public boolean mouseButtonDown(int button){return false;}},new SearchRuntime.Components(){public List<?> tooltip(Object item){return List.of("tip");}public String legacy(Object component){return component.toString();}public float width(Object component){return 10;}public SearchEvents.TooltipPart tooltipPart(Object component){throw new AssertionError("lazy event conversion");}},context.events);
        context.start("full",new Object(),20,20,true,canvas,runtime);context.coordinateScale(2,3,1);context.replaceClip(0,0,40,40);int scissorCount=b.scissors.size();
        context.addDepth(Rect.sized(10,10,16,16),70);new SearchWidgets(context,canvas,InventorySearch.Theme.LIGHT).left("ab",10,10,true,0.5F);
        check(b.calls.contains("z:70.0"),"text shares context depth state");eq(b.scissors.size(),scissorCount,"raw text matrices do not reinstall clips");eq(canvas.depth(),0,"raw matrices do not create convenience frames");eq(b.matrices,0,"raw text matrix balanced");
        b.calls.clear();context.tooltips.lines(List.of("tip"));context.end();eq(b.calls,List.of("z:0.0","push","scale:0.5,0.33333334","tooltip:40,60","pop","depthBarrier","z:-0.0"),"end tooltip uses raw matrices without synthetic flush/clip operations");
        context.start("next",new Object(),0,0,true,canvas,runtime);eq(context.depthAt(Rect.sized(10,10,16,16)),0F,"full next start replaces shared depth tree");context.state().cull=false;check(!context.culled(1000,1000,1,1),"logical cull flag bypasses viewport");canvas.fill(1000,1000,1,1,-1);context.end();check(b.batches.stream().anyMatch(batch->batch.stream().anyMatch(vertex->vertex.x()==1000)),"backend does not recull a locally permitted fill");
    }
    private static void ownedBuffer(){
        SearchContext context=new SearchContext(()->0);Backend first=new Backend(),second=new Backend();SearchCanvas a=new SearchCanvas(first,SearchCanvas.Primitive.LEGACY_BUFFER,5,1,100,60),b=new SearchCanvas(second,SearchCanvas.Primitive.LEGACY_BUFFER,5,1,100,60);
        SearchFrameTest.Draw observations=new SearchFrameTest.Draw();SearchRuntime runtime=SearchFrameTest.runtime(5,new SearchFrameTest.Input(observations.commands),new SearchFrameTest.Components(observations.commands),context.events);
        context.start("null",null,0,0,true,a,runtime);a.fill(2,3,4,5,11);
        try{context.end();throw new AssertionError("null sentinel");}catch(IllegalStateException expected){checks++;}
        eq(first.batches.size(),0,"null-screen sentinel fails before helper fill end");
        context.start("replacement",new Object(),0,0,true,b,runtime);b.fill(8,9,1,2,12);context.end();
        eq(first.batches.size(),0,"old canvas does not own the retained helper buffer");eq(second.batches.size(),1,"next canvas drains the same persistent helper buffer");eq(second.batches.get(0).size(),8,"pending fills survive replacement start with null sentinel");eq(second.batches.get(0).get(0),new SearchCanvas.Vertex(2,8,0,11),"first retained quad remains before new quad");
    }
    private static void overlay(){
        for(int version:new int[]{5,6,29,30}){
            Backend backend=new Backend();SearchCanvas canvas=new SearchCanvas(backend,version>=30?SearchCanvas.Primitive.NATIVE_GUI:SearchCanvas.Primitive.LEGACY_BUFFER,version,1,800,600);InventoryMod owner=new InventoryMod(version,()->1000,()->1000);owner.setEnabled(true);InventorySearch search=owner.search;search.setEnabled(true);search.onC04420(true,true,false);search.scale.set(InventorySearch.Scale.LARGE);search.setQuery("2+2");
            InventorySearch.Layout layout=search.render(canvas,null,800,600,2,"Search",300,300);eq(layout.scale(),1.5,"source scale v"+version);eq(canvas.depth(),0,"overlay uses no convenience canvas frame v"+version);eq(backend.matrices,0,"actual native overlay/text matrices balance v"+version);eq(backend.calls.subList(0,2),List.of("push","scale:1.5,1.5"),"raw outer native matrix precedes source helper traversal v"+version);check(search.context.screen()==null&&search.context.depth()==0,"source frame clears only after successful ends v"+version);
            int nativeText=backend.calls.indexOf("text:2+2:"+(layout.x()+1)+","+(layout.y()+1)+",-1,true");check(nativeText>=0,"field routes glyphs at unscaled source coordinates inside outer native scale v"+version);check(backend.calls.stream().anyMatch(value->value.startsWith("text: = 4:")),"calculator uses recovered local text helper v"+version);
        }
        Backend backend=new Backend(){@Override public void text(String text,int x,int y,int color,boolean shadow){super.text(text,x,y,color,shadow);throw new IllegalStateException("glyph failure");}};SearchCanvas canvas=new SearchCanvas(backend,SearchCanvas.Primitive.LEGACY_BUFFER,6,1,800,600);InventoryMod owner=new InventoryMod(6,()->1000,()->1000);owner.setEnabled(true);owner.search.setEnabled(true);owner.search.onC04420(true,true,false);
        try{owner.search.render(canvas,null,800,600,2,"Search");throw new AssertionError("glyph failure");}catch(IllegalStateException expected){checks++;}eq(backend.matrices,2,"failed source text painter leaves both native overlay and text matrices pushed");eq(canvas.depth(),0,"failure still creates no convenience frames");eq(owner.search.context.depth(),3,"failure retains root, overlay and field logical states");check(owner.search.context.screen()!=null,"failed glyph does not trigger invented finally cleanup");
    }
    private static void fillFailures(){
        SearchCanvas.FillBuffer buffer=new SearchCanvas.FillBuffer();boolean[] failQuad={true},failBegin={false};int[] submissions={0};
        Backend backend=new Backend(){@Override public void quad(List<SearchCanvas.Vertex> vertices,String pipeline,String mode){submissions[0]++;if(failQuad[0])throw new IllegalStateException("quad");super.quad(vertices,pipeline,mode);}@Override public void state(SearchCanvas.State state){if(failBegin[0]&&state==SearchCanvas.State.SOURCE_M01257)throw new IllegalStateException("begin");if(state==SearchCanvas.State.SOURCE_M01243)eq(buffer.vertices.size(),0,"builder reference clears before state restoration");super.state(state);}};
        SearchCanvas canvas=new SearchCanvas(backend,SearchCanvas.Primitive.LEGACY_BUFFER,6,1,100,60);canvas.attach(buffer);canvas.fill(2,3,4,5,11);
        try{canvas.flush();throw new AssertionError("quad failure");}catch(IllegalStateException expected){checks++;}check(!buffer.filling&&buffer.vertices.size()==4,"failed native submission clears filling flag but retains source builder storage");eq(buffer.bounds,Rect.sized(2,3,4,5),"failed submission retains aggregate bounds");canvas.flush();eq(submissions[0],1,"cleared filling flag prevents implicit retry");
        failBegin[0]=true;try{canvas.fill(20,20,1,1,12);throw new AssertionError("begin failure");}catch(IllegalStateException expected){checks++;}check(buffer.filling&&buffer.vertices.size()==4,"failed begin publishes filling but has not replaced prior builder storage");failBegin[0]=false;failQuad[0]=false;canvas.fill(30,30,1,1,13);canvas.flush();eq(backend.batches.get(0).size(),8,"continued fill uses retained source builder after failed begin in recording primitive model");eq(buffer.bounds,null,"successful draw/depth update finally clears bounds");
        SearchContext context=new SearchContext(()->0);Backend broken=new Backend(){@Override public void quad(List<SearchCanvas.Vertex> vertices,String pipeline,String mode){super.quad(vertices,pipeline,mode);throw new IllegalStateException("frame quad");}};SearchCanvas painter=new SearchCanvas(broken,SearchCanvas.Primitive.LEGACY_BUFFER,6,1,100,60);List<String> inputTrace=new ArrayList<>();SearchFrameTest.Input input=new SearchFrameTest.Input(inputTrace);SearchRuntime runtime=SearchFrameTest.runtime(6,input,new SearchFrameTest.Components(inputTrace),context.events);context.start("end-failure",new Object(),0,0,true,painter,runtime);context.drag.releasePending(true);painter.fill(1,1,2,2,7);
        try{context.end();throw new AssertionError("frame failure");}catch(IllegalStateException expected){checks++;}check(context.screen()!=null&&context.depth()==1&&context.drag.releasePending(),"failed fill helper leaves frame identities and later drag marker published");eq(inputTrace,List.of(),"failed fill end skips all drag physical observations");context.end();eq(broken.batches.size(),1,"explicit end retry does not replay failed native batch");eq(inputTrace,List.of("mouse:0","mouse:1"),"end retry reaches physical observations in source short-circuit order");check(context.screen()==null&&!context.drag.releasePending(),"identities clear only after all remaining end callbacks succeed");
    }
}
