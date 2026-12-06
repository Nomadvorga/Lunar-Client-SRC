package dev.lunarmodules.modules.blockoutline;

import static dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.*;
import static dev.lunarmodules.modules.blockoutline.BlockOutlineGeometry.*;
import static dev.lunarmodules.modules.blockoutline.BlockOutlineSettings.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public final class BlockOutlineTest {
    static int checks;
    static void check(boolean b,String why) { checks++; if(!b) throw new AssertionError(why); }
    static void bits(float a,float b,String why) { check(Float.floatToRawIntBits(a)==Float.floatToRawIntBits(b),why+": "+a+" != "+b); }
    static void equal(double a,double b,String why) { check(Double.doubleToRawLongBits(a)==Double.doubleToRawLongBits(b),why); }
    static final PoseMatrix PM=new PoseMatrix(){};
    static final PoseMatrix OVERLAY_PM=new PoseMatrix(){};
    static final NormalMatrix NM=new NormalMatrix(){};
    static final Pose POSE=new Pose(PM,NM);
    static final Box UNIT=new Box(0,0,0,1,1,1);
    static final Rgba A=new Rgba(.1f,.2f,.3f,.4f), B=new Rgba(.8f,.7f,.6f,.5f);
    record Vertex(double x,double y,double z,Rgba color,int[] integerColor,float nx,float ny,float nz,boolean matrix) { }
    record Segment(double x,double y,double z,double X,double Y,double Z,Rgba first,Rgba second) { }
    static final class RecordingBuffer implements BlockOutline.ModernSegmentLines {
        final Recorder owner; final List<Vertex> vertices=new ArrayList<>(); final List<Segment> segments=new ArrayList<>();
        double x,y,z; float nx,ny,nz; Rgba c; int[] ints; boolean matrix;
        RecordingBuffer(Recorder owner){this.owner=owner;}
        public void position(double x,double y,double z){this.x=x;this.y=y;this.z=z;matrix=false;}
        public void position(PoseMatrix m,float x,float y,float z){check(m==(owner.overlayBuffer==this?OVERLAY_PM:PM),"source-specific pose identity");position(x,y,z);matrix=true;}
        public void color(float r,float g,float b,float a){c=new Rgba(r,g,b,a);ints=null;}
        public void color(int r,int g,int b,int a){ints=new int[]{r,g,b,a};c=null;}
        public void normal(NormalMatrix m,float x,float y,float z){check(m==NM,"normal identity");nx=x;ny=y;nz=z;}
        public void endVertex(){vertices.add(new Vertex(x,y,z,c,ints,nx,ny,nz,matrix));}
        public void end(){owner.calls.add("end");}
        public void defaultColor(Rgba color){owner.calls.add("defaultColor");c=color;}
        public void line(double x,double y,double z,double X,double Y,double Z,Rgba a,Rgba b){segments.add(new Segment(x,y,z,X,Y,Z,a,b));}
    }
    static final class Recorder implements Renderer {
        List<String> calls=new ArrayList<>(); List<RecordingBuffer> buffers=new ArrayList<>(); float partial; boolean native01602=true; RecordingBuffer overlayBuffer; int overlayPoseReads;
        RecordingBuffer buffer(String kind){calls.add(kind);RecordingBuffer b=new RecordingBuffer(this);buffers.add(b);return b;}
        public float partialTicks(){calls.add("partial");return partial;}
        public void shade(Shade s){calls.add("shade:"+s);}
        public void globalColor(float r,float g,float b,float a){check(r==1&&g==1&&b==1&&a==1,"global white");calls.add("white");}
        public void state(StateCall s){calls.add("state:"+s);}
        public boolean query(StateQuery q){calls.add("query:"+q);return native01602;}
        public void blend(Blend a,Blend b){calls.add("blend:"+a+":"+b);}
        public void lineWidth(float w){calls.add("width:"+w);}
        public BlockOutlineBoundary.Buffer legacyLines(Format f){return buffer("legacy:"+f);}
        public ModernLines modernLines(float w,boolean f){check(!f,"source native line flag false");return buffer("modern:"+w);}
        public BlockOutlineBoundary.Buffer quads(Pipeline p,boolean modern){return overlayBuffer=buffer("quads:"+p+":"+modern);}
        public PoseMatrix overlayPose(){overlayPoseReads++;return OVERLAY_PM;}
        public void setup(Pipeline p){calls.add("setup:"+p);} public void clear(Pipeline p){calls.add("clear:"+p);}
    }
    static class TestShape implements Shape {
        Box box; List<Box> boxes; List<Edge> edges; AxisCycle excluded; Shape joined,moved; double mx,my,mz; int boxesReads;
        TestShape(Box b){box=b;boxes=List.of(b);edges=List.of(new Edge(b.minX(),b.minY(),b.minZ(),b.maxX(),b.minY(),b.minZ()));}
        public Box bounds(){return box;} public List<Box> boxes(){boxesReads++;return boxes;} public List<Edge> allEdges(){return edges;}
        public List<Edge> edgesExcluding(AxisCycle a){excluded=a;return edges;}
        public Shape move(double x,double y,double z){mx=x;my=y;mz=z;return moved==null?this:moved;}
        public Shape join(Shape other){joined=other;return this;}
    }
    static final class TestGame implements Game {
        Hit hit=new Hit(true,Side.UP,new Position(10,20,30)); Hit later; int hitReads; OverlayState overlay; World world;
        Camera camera=new Camera(.25,1.5,-2.75);
        public OverlayState overlayMod(){return overlay;}
        public Hit mouseOver(){hitReads++;return later!=null&&hitReads>1?later:hit;}
        public World world(){return world;} public Camera camera(){return camera;}
    }
    static final class SelectionEvent implements Event {
        final Selection selection; final Recorder renderer; boolean cancelled;
        SelectionEvent(Selection s,Recorder r){selection=s;renderer=r;}
        public void cancel(){cancelled=true;} public Selection selection(){return selection;} public Renderer renderer(){return renderer;}
    }
    static BlockOutline enabled(){BlockOutline m=new BlockOutline();m.settings.enabled=true;return m;}
    static SelectionEvent render(BlockOutline m,Selection s,int version,Recorder r,Game game){SelectionEvent e=new SelectionEvent(s,r);m.onSelection(e,version,game,null,JdkMath.SEPARATE);return e;}
    public static void main(String[] args) throws Exception {
        defaultsAndPersistence(); traversalAndColors(); legacyGeometry(); modernGeometry(); overlays(); multiblockAndGates(); evidence();
        System.out.println("BlockOutlineTest PASS: "+checks+" checks; exact command/float fixtures; no original/native execution or pixel-parity assertion.");
    }
    static void defaultsAndPersistence() throws Exception {
        BlockOutline m=new BlockOutline(); BlockOutlineSettings s=m.settings;
        check(!s.enabled&&s.blockOutline&&!s.blockOverlay&&s.blockOutlineAccurate&&s.blockOverlayAccurate,"source constructor booleans");
        check(s.blockOutlineMultiBlock&&s.blockOutlineShowHiddenFoliage&&!s.blockOutlineSide&&!s.showInSpectator,"extra defaults");
        check(s.blockOutlineColor.argb==0x66000000&&s.blockOutlineColorEnd.argb==0x66000000,"outline AWT alpha .4");
        check(s.blockOverlayColor.argb==0x1a000000&&s.blockOverlayColorEnd.argb==0x1a000000,"overlay AWT alpha .1 rounds to26");
        bits(2,s.blockOutlineWidth(),"width2"); bits(1,s.blockOutlineTraversalSpeed(),"outline traversal1");bits(1,s.blockOverlayTraversalSpeed(),"overlay traversal1");
        s.blockOutlineWidth(-1);bits(1,s.blockOutlineWidth(),"width lower");s.blockOutlineWidth(11);bits(10,s.blockOutlineWidth(),"width upper");
        s.blockOutlineTraversalSpeed(0);bits(.15f,s.blockOutlineTraversalSpeed(),"speed lower");s.blockOverlayTraversalSpeed(10);bits(5,s.blockOverlayTraversalSpeed(),"speed upper");
        s.blockOutlineWidth(Float.NaN);bits(10,s.blockOutlineWidth(),"source Float compare NaN high");
        s.blockOutlineMode(OutlineMode.RAINBOW);check(s.blockOutlineColor.chroma&&!s.outlineChromaControlHidden(),"rainbow callback");
        s.blockOutlineMode(OutlineMode.STATIC);check(s.blockOutlineColor.chroma&&s.outlineChromaControlHidden(),"leaving rainbow retains chroma");
        s.blockOverlayMode(OverlayMode.RAINBOW);check(s.blockOverlayColor.chroma,"overlay callback");
        s.blockOverlayMode(OverlayMode.INVERTED);check(s.overlayColorControlHidden()&&s.overlayTraversalControlHidden(),"inverted UI");
        s.blockOutlineMode(OutlineMode.BLEND);check(!s.outlineEndColorControlHidden()&&!s.outlineTraversalControlHidden(),"blend UI");
        Properties p=s.save();BlockOutline copy=new BlockOutline();copy.settings.load(p);check(copy.settings.save().equals(p),"all keys/color child settings round trip");
        copy.settings.load(new Properties());check(copy.settings.save().equals(p),"partial load");
        copy.settings.reset();check(copy.settings.save().equals(new BlockOutlineSettings().save()),"full exact defaults reset");
        check(BlockOutlineSettings.migrateLegacyOverlayValue(0xff123456)==0x3f123456,"C02779 .25 alpha truncation");
        int[] closed={0};m.attach((hooks,priority)->{check(hooks==m&&priority==100,"event priority100");return ()->closed[0]++;});m.close();m.close();check(closed[0]==1,"cleanup once");
        boolean missing=false;try{m.attach(null);}catch(NullPointerException e){missing=true;}check(missing,"missing hooks explicit");
    }
    static void traversalAndColors(){
        BlockOutline m=enabled();Recorder r=new Recorder();
        BlockOutline.Colors c=m.colors(false,r,null);bits(102/255.0f,c.first().a(),"static alpha");check(!c.gradient()&&c.first().equals(c.second()),"static endpoints");
        m.settings.blockOutlineMode(OutlineMode.BLEND);m.settings.blockOutlineColor.argb=0x40000000;m.settings.blockOutlineColorEnd.argb=0xc0ffffff;
        c=m.colors(false,r,null);bits(64/255.0f,c.second().a(),"alphaEnd ignored unless interpolation enabled");check(c.gradient()&&!r.calls.contains("partial"),"stationary blend no partial read");
        m.settings.blockOutlineTraversal=true;m.settings.blockOutlineInterpolateAlpha=true;
        r.partial=.5f;c=m.colors(false,r,null);
        bits(.5f/30.0f,c.first().r(),"source tick+partial divided by30speed");
        float expectedA=64/255.0f+(192/255.0f-64/255.0f)*(.5f/30.0f);bits(expectedA,c.first().a(),"interpolate endpoint alpha");
        for(int i=0;i<30;i++)m.onTraversalEvent();r.partial=0;c=m.colors(false,r,null);bits(1,c.first().r(),"30 ticks endpoint");bits(0,c.second().r(),"opposite endpoint");
        for(int i=0;i<30;i++)m.onTraversalEvent();check(m.outlineTicks()==0&&m.overlayTicks()==0,"60 ticks reset");
        m.settings.blockOutlineTraversalSpeed(.15f);for(int i=0;i<8;i++)m.onTraversalEvent();check(m.outlineTicks()==8,"speed .15 threshold9 before");m.onTraversalEvent();check(m.outlineTicks()==0,"threshold9 wrap");
        m.settings.enabled=false;m.onTraversalEvent();check(m.outlineTicks()==0,"disabled cadence frozen");m.settings.enabled=true;
        m.settings.blockOutlineTraversalSpeed(5);for(int i=0;i<200;i++)m.onTraversalEvent();m.settings.blockOutlineTraversalSpeed(.15f);r.partial=0;
        c=m.colors(false,r,null);bits(0,c.first().r(),"speed changed tick transient clamped lerp");m.onTraversalEvent();check(m.outlineTicks()==0,"new threshold applied next event");
        m.settings.blockOutlineMode(OutlineMode.RAINBOW);m.settings.blockOutlineColor.chroma=false;m.settings.blockOutlineTraversal=false;m.settings.blockOutlineColor.argb=0x80402010;
        c=m.colors(false,r,null);bits(1-64/255.0f,c.second().r(),"rainbow nontraversal complement");bits(128/255.0f,c.second().a(),"rainbow same alpha");
        m.settings.blockOutlineTraversal=true;c=m.colors(false,r,null);check(c.first().equals(c.second()),"rainbow traversal samples offset50, static color returns same");
        m.settings.blockOutlineColor.chroma=true;boolean missing=false;try{m.colors(false,r,null);}catch(NullPointerException e){missing=true;}check(missing,"chroma missing source clock fails");
        int[] clockReads={0};ColorContext context=new ColorContext(320,180,()->{clockReads[0]++;return 0;});m.colors(false,r,context);check(clockReads[0]==7,"separate r/g/b/alpha then r/g/b offset samples");
        m.settings.blockOverlayMode(OverlayMode.DARKEN);c=m.colors(true,r,null);bits(255,c.first().r(),"destination blend source255 retained");
    }
    static void legacyGeometry(){
        Box box=new Box(-2.125,3.25,-4.5,5.75,6.875,7.0625);List<Segment> segments=new ArrayList<>();
        Lines o=(x,y,z,X,Y,Z,a,b)->segments.add(new Segment(x,y,z,X,Y,Z,a,b));
        boxLines(o,null,box,A,B);check(segments.size()==12,"legacy 12 edges");
        Segment first=segments.get(0);equal(-2.125,first.x(),"minX double preserved");equal(5.75,first.X(),"first edge maxX");check(first.first()==A&&first.second()==B,"first colors");
        check(segments.get(4).first()==B&&segments.get(8).first()==A&&segments.get(9).first()==B,"top swap and alternating verticals");
        for(Side side:Side.values()){segments.clear();boxLines(o,side,box,A,B);check(segments.size()==4,"selected face four edges");for(Segment e:segments){check(e.first()!=e.second(),"alternate endpoints");}}
        BlockOutline m=enabled();Recorder r=new Recorder();render(m,new LegacySelection(box),5,r,null);
        check(r.buffers.size()==2&&r.buffers.get(0).vertices.isEmpty()&&r.buffers.get(1).vertices.size()==24,"legacy format rebegin and24 vertices");
        check(r.calls.equals(List.of("shade:SMOOTH","white","legacy:POSITION","query:NATIVE_01602","width:2.0","end","legacy:POSITION_COLOR","query:NATIVE_01602","width:2.0","state:NATIVE_01601","end","state:NATIVE_01600","shade:FLAT")),"actual legacy state order");
        r=new Recorder();r.native01602=false;render(m,new LegacySelection(box),0,r,null);check(!r.calls.contains("state:NATIVE_01600"),"legacy restoration conditional");
        m.settings.blockOutlineSide=true;TestGame game=new TestGame();game.later=new Hit(false,null,null);r=new Recorder();render(m,new LegacySelection(box),5,r,game);check(r.buffers.get(1).vertices.size()==24&&game.hitReads==2,"legacy helper re-reads changed mouse hit");
    }
    static void modernGeometry(){
        BlockOutline m=enabled();m.settings.blockOutlineMultiBlock=false;TestShape shape=new TestShape(UNIT);Recorder r=new Recorder();
        render(m,new ModernSelection(shape,POSE),6,r,null);RecordingBuffer b=r.buffers.get(0);check(b.vertices.size()==2,"native shape edge snapshot used");
        bits(1,b.vertices.get(0).nx(),"edge normal X");bits(0,b.vertices.get(0).ny(),"edge normalY");check(r.calls.contains("state:CONTEXT_01253"),"static accurate normal exit state");
        m.settings.blockOutlineMode(OutlineMode.BLEND);m.settings.blockOutlineColorEnd.argb=0xffffffff;r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);
        check(!r.calls.contains("state:CONTEXT_01253")&&r.calls.get(r.calls.size()-1).equals("shade:FLAT"),"gradient early return does not invent missing state reset");
        bits(0,r.buffers.get(0).vertices.get(0).color().r(),"radial at min");bits((float)(1.0/Math.sqrt(3)),r.buffers.get(0).vertices.get(1).color().r(),"radial diagonal fraction");
        shape.edges=List.of(new Edge(0,0,0,0,0,0));r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);check(Float.isNaN(r.buffers.get(0).vertices.get(0).nx()),"zero edge native normal NaN preserved");
        m.settings.blockOutlineMode(OutlineMode.STATIC);m.settings.blockOutlineSide=true;
        for(Side side:Side.values()){
            shape.edges=List.of(new Edge(0,0,0,1,0,0),new Edge(0,1,0,1,1,0),new Edge(0,0,1,1,0,1));
            TestGame game=new TestGame();game.hit=new Hit(true,side,new Position(0,0,0));r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,game);
            AxisCycle expected=switch(side){case DOWN,UP->AxisCycle.FORWARD;case NORTH,SOUTH->AxisCycle.NONE;case WEST,EAST->AxisCycle.BACKWARD;};check(shape.excluded==expected,"axis cycle exact enum mapping");
            int expectedCount=switch(side){case DOWN,NORTH->4;case UP,SOUTH->2;case WEST,EAST->0;};check(r.buffers.get(0).vertices.size()==expectedCount,"exact side plane equality filter");
        }
        m.settings.blockOutlineAccurate=false;m.settings.blockOutlineSide=false;r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);
        check(r.buffers.get(0).segments.size()==12&&r.calls.contains("defaultColor")&&r.calls.contains("state:CONTEXT_01253"),"inaccurate bounds actual twelve primitives and m01174");
        Rgba radial=radial(A,B,2,2,2,UNIT,JdkMath.SEPARATE);check(radial.r()>B.r(),"source radial ratio is not clamped");
    }
    static void overlays() throws Exception {
        // Hand-copied C_03147.m_16035 vertex/color selectors: X selects red+alpha; Y green; Z blue.
        Recorder r=new Recorder();overlay(r,false,Pipeline.GENERIC,null,UNIT,null,A,B,false,null);
        RecordingBuffer b=r.buffers.get(0);check(b.vertices.size()==24,"box24 quads");
        check(b.vertices.get(0).color().equals(A),"min corner all start components");
        check(b.vertices.get(1).color().equals(new Rgba(A.r(),A.g(),B.b(),A.a())),"second vertex only blue end");
        check(b.vertices.get(6).color().equals(new Rgba(B.r(),A.g(),B.b(),B.a())),"red+alpha dependX");
        equal((double)(float)(0.0-5.0E-4),b.vertices.get(0).x(),"double inflation then float cast");
        int index=0;
        for(String row:Files.readAllLines(Path.of("evidence/fixtures/overlay-selectors.csv"))) {
            if(row.startsWith("#")||row.isBlank())continue;
            String[] columns=row.split(",");int[] v=new int[7];for(int j=0;j<7;j++)v[j]=Integer.parseInt(columns[j]);
            Vertex actual=b.vertices.get(index++);float[] position={(float)(-5.0E-4),(float)(1+5.0E-4)};
            equal(position[v[0]],actual.x(),"golden24 X");equal(position[v[1]],actual.y(),"golden24 Y");equal(position[v[2]],actual.z(),"golden24 Z");
            bits(v[3]==0?A.r():B.r(),actual.color().r(),"golden24 red");bits(v[4]==0?A.g():B.g(),actual.color().g(),"golden24 green");
            bits(v[5]==0?A.b():B.b(),actual.color().b(),"golden24 blue");bits(v[6]==0?A.a():B.a(),actual.color().a(),"golden24 alpha");
        }
        check(index==24,"complete independently transcribed24-vertex fixture");
        check(r.calls.equals(List.of("quads:GENERIC:false","setup:GENERIC","end","clear:GENERIC")),"legacy overlay setup/draw/clear order");
        for(Side side:Side.values()){
            r=new Recorder();overlay(r,false,Pipeline.GENERIC,side,UNIT,null,A,B,false,null);b=r.buffers.get(0);check(b.vertices.size()==4,"side four vertices");
            check(b.vertices.get(0).color().equals(B)&&b.vertices.get(1).color().equals(B)&&b.vertices.get(2).color().equals(A),"source side endpoints first2 end last2 start");
            Vertex v=b.vertices.get(0);double expected=switch(side){case DOWN,NORTH,WEST->-5.0E-4f;default->1.0f+5.0E-4f;};
            double value=switch(side){case DOWN,UP->v.y();case NORTH,SOUTH->v.z();case WEST,EAST->v.x();};equal(expected,value,"face float offset after cast");
        }
        r=new Recorder();overlay(r,true,Pipeline.INVERTED,null,UNIT,null,new Rgba(255,255,255,255),B,false,null);
        check(r.buffers.get(0).vertices.get(0).integerColor()[0]==65025,"modern overlay converts255f*255 without clamp");check(r.calls.size()==1,"modern BATCHED finish does not flush or mutate state");
        check(r.overlayPoseReads==24,"renderer pose acquired for every overlay vertex");
        r=new Recorder();overlay(r,true,Pipeline.GENERIC,Side.SOUTH,UNIT,UNIT,A,B,true,JdkMath.SEPARATE);equal(0,r.buffers.get(0).vertices.get(0).x(),"radial SOUTH minX first, original bytecode1230/1243");
        r=new Recorder();overlay(r,true,Pipeline.GENERIC,Side.SOUTH,UNIT,null,A,B,false,null);equal(0,r.buffers.get(0).vertices.get(0).x(),"ordinary SOUTH minX first");
        r=new Recorder();overlay(r,true,Pipeline.GENERIC,null,UNIT,UNIT,A,B,true,JdkMath.FUSED);check(r.buffers.get(0).vertices.size()==24,"explicit alternative arithmetic policy executes");
        boolean missing=false;try{overlay(new Recorder(),true,Pipeline.GENERIC,null,UNIT,UNIT,A,B,true,null);}catch(NullPointerException ex){missing=true;}check(missing,"accurate radial path refuses unspecified JOML arithmetic");
        BlockOutline m=enabled();m.settings.blockOutline=false;m.settings.blockOverlay=true;m.settings.blockOutlineMultiBlock=false;
        TestShape shape=new TestShape(UNIT);shape.boxes=List.of(new Box(0,0,0,.25,1,1),new Box(.75,0,0,1,1,1));
        r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);check(r.buffers.size()==2&&r.buffers.get(0).vertices.size()==24,"accurate static each AABB");
        m.settings.blockOverlayMode(OverlayMode.BLEND);r=new Recorder();shape.boxesReads=0;render(m,new ModernSelection(shape,POSE),6,r,null);check(r.buffers.size()==2&&shape.boxesReads==2,"accurate multiple AABB radial path and repeated toAabbs");
        shape.boxes=List.of(UNIT);r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);check(r.buffers.size()==1,"accurate single AABB falls through bounds path");
        m.settings.blockOverlayAccurate=false;r=new Recorder();render(m,new ModernSelection(shape,POSE),6,r,null);check(r.buffers.size()==1,"inaccurate overlay bounds");
        m.settings.blockOverlayMode(OverlayMode.INVERTED);r=new Recorder();render(m,new LegacySelection(UNIT),5,r,null);
        check(r.calls.get(0).equals("state:CONTEXT_01245")&&r.calls.get(2).equals("blend:DST_COLOR:ONE_MINUS_DST_COLOR")&&r.calls.get(r.calls.size()-1).equals("state:CONTEXT_01247"),"inverted state exact order");
        m.settings.blockOverlayMode(OverlayMode.DARKEN);r=new Recorder();render(m,new LegacySelection(UNIT),5,r,null);check(r.calls.contains("blend:ONE_MINUS_DST_COLOR:DST_COLOR"),"darken blend reversal");
        check(Pipeline.GENERIC.location(true).equals("core/position_color")&&Pipeline.GENERIC.location(false).equals("core/rendertype_gui_overlay"),"unknown pipeline location predicate explicit");
        PipelineRecipe recipe=Pipeline.GENERIC.recipe(false,Snippet.recoveredFallback(false,false));
        check(recipe.vertexShader().equals("core/gui")&&recipe.fragmentShader().equals("core/gui")&&!recipe.writeDepth(),"f00789 fallback shader and depth write policy");
        check(recipe.uniforms().equals(List.of(new Uniform("ModelViewMat","MATRIX4X4"),new Uniform("ProjMat","MATRIX4X4"),new Uniform("ColorModulator","VEC4"))),"inherited native uniform endpoints");
        check(Snippet.recoveredFallback(false,true).vertexShader().equals("core/rendertype_gui")&&Snippet.recoveredFallback(true,false).vertexShader().equals("core/position_color"),"all fallback shader predicates");
        Snippet inherited=new Snippet("native/vertex","native/fragment",List.of(),List.of("Sampler0"),java.util.Map.of("EXTERNAL","1"),false,true,false,PolygonMode.GL_LINE,1.25f,-.5f);
        PipelineRecipe inheritedRecipe=Pipeline.DARKEN.recipe(true,inherited);
        check(inheritedRecipe.polygonMode()==PolygonMode.GL_LINE&&inheritedRecipe.source01334First()==1.25f&&inheritedRecipe.source01334Second()==-.5f,"retain inherited polygon and m01334 operands");
        check(Boolean.FALSE.equals(inheritedRecipe.cull())&&Boolean.FALSE.equals(inheritedRecipe.writeAlpha())&&inheritedRecipe.samplers().equals(List.of("Sampler0"))&&inheritedRecipe.shaderDefines().get("EXTERNAL").equals("1"),"retain native snippet uniforms/samplers/defines and masks");
        check(Pipeline.INVERTED.sourceAlpha==Blend.DST_COLOR&&Pipeline.DARKEN.destAlpha==Blend.DST_COLOR,"pipeline separate alpha operands");
        m.settings.blockOutline=true;m.settings.blockOverlayMode(OverlayMode.STATIC);r=new Recorder();render(m,new LegacySelection(UNIT),5,r,null);check(r.calls.indexOf("quads:GENERIC:false")<r.calls.indexOf("legacy:POSITION"),"overlay before outline");
    }
    static void multiblockAndGates(){
        BlockOutline m=new BlockOutline();SelectionEvent e=new SelectionEvent(null,null);m.onSelection(e,6,null,null,null);check(!e.cancelled,"disabled event not cancelled and no services read");
        m.settings.enabled=true;m.settings.blockOutline=false;m.settings.blockOverlay=false;m.onSelection(e,6,null,null,null);check(e.cancelled,"enabled cancels vanilla even both passes off");
        m.settings.blockOutlineShowHiddenFoliage=false;TestGame game=new TestGame();game.overlay=new OverlayState(true,true);
        game.world=new World(){public BlockState state(Position p){throw new AssertionError();}public boolean foliage(Position p){return true;}};
        Recorder r=new Recorder();m.settings.blockOutline=true;e=render(m,new LegacySelection(UNIT),5,r,game);check(e.cancelled&&r.calls.isEmpty(),"foliage guard cancels before early return");
        for(OverlayState state:new OverlayState[]{null,new OverlayState(false,true),new OverlayState(true,false)}) {
            game.overlay=state;r=new Recorder();render(m,new LegacySelection(UNIT),5,r,game);check(!r.calls.isEmpty(),"null/disabled/option-off overlay permits foliage drawing");
        }
        TestShape base=new TestShape(UNIT),neighbor=new TestShape(UNIT),moved=new TestShape(UNIT);neighbor.moved=moved;
        List<Position> reads=new ArrayList<>();game=new TestGame();
        game.world=new World(){public boolean foliage(Position p){return false;}public BlockState state(Position p){reads.add(p);return new BlockState(){public Side multiBlockDirection(World w,Position pos){return Side.EAST;}public Shape shape(World w,Position pos){return neighbor;}};}};
        check(BlockOutline.multiBlock(base,game)==base&&base.joined==moved,"native move then shape union result");
        check(reads.equals(List.of(new Position(10,20,30),new Position(11,20,30))),"neighbor integer side addition");
        equal(10.75,neighbor.mx,"neighbor X minus camera double");equal(18.5,neighbor.my,"neighbor Y minus camera");equal(32.75,neighbor.mz,"neighbor Z minus camera");
        TestGame noWorld=new TestGame();check(BlockOutline.multiBlock(base,noWorld)==base&&noWorld.hitReads==0,"null world short circuit");
        noWorld.world=game.world;noWorld.hit=new Hit(false,null,null);check(BlockOutline.multiBlock(base,noWorld)==base,"mouse miss no union");
        boolean missing=false;try{m.onSelection(new SelectionEvent(new LegacySelection(UNIT),null),5,null,null,null);}catch(NullPointerException ex){missing=true;}check(missing,"required native renderer fails");
        // No preview/replay/spectator predicate exists in owner; those flags do not alter these event bodies.
        m=enabled();m.settings.showInSpectator=true;r=new Recorder();render(m,new LegacySelection(UNIT),5,r,null);check(r.buffers.get(1).vertices.size()==24,"spectator raw option does not invent owner gate");
    }
    static void evidence() throws Exception {
        String source=Files.readString(Path.of("evidence/source/C_03147.java"));String owner=Files.readString(Path.of("evidence/source/BlockOutline.java"));
        String bytecode=Files.readString(Path.of("evidence/bytecode/C_03147.java.javap.txt"));
        check(source.contains("5.0E-4F")&&source.contains("org.joml.Math.fma")&&source.contains("bridge$forAllAxisEdgesExclude"),"local exact geometry evidence");
        check(owner.contains("C_04834.MC_VERSION <= 5")&&owner.contains("60.0F * this.blockOutlineTraversalSpeed.get()"),"version and cadence evidence");
        check(bytecode.contains("double 5.0E-4d")&&bytecode.contains("org/joml/Math.fma:(DDD)D"),"original bytecode operands preserved");
    }
}
