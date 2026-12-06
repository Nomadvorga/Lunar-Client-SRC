package dev.lunarmodules.modules.chunkborders;

import dev.lunarmodules.core.HudColor;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

public final class ChunkBordersTest {
    private static int assertions;
    private static void check(boolean value) { assertions++; if (!value) throw new AssertionError("check " + assertions); }
    private static void eq(Object actual, Object expected) { assertions++; if (!Objects.equals(actual, expected)) throw new AssertionError(actual + " != " + expected); }
    private static void number(double actual, double expected) { assertions++; if (Double.doubleToLongBits(actual) != Double.doubleToLongBits(expected)) throw new AssertionError(actual + " != " + expected); }
    private static void fails(Class<? extends Throwable> type, Runnable action) {
        assertions++; try { action.run(); } catch (Throwable e) { if (type.isInstance(e)) return; throw e; }
        throw new AssertionError("Expected " + type.getName());
    }
    private record Line(ChunkBorders.Pass pass, double x1, double y1, double z1, double x2, double y2, double z2, ChunkBorders.Rgba color) {}
    private static final class Recorder implements ChunkBorders.Backend {
        final List<String> commands = new ArrayList<>();
        final List<Line> lines = new ArrayList<>();
        boolean capability, fail;
        int stack;
        double tx, ty, tz;
        public void disableSource01601() { commands.add("disable01601"); capability = false; }
        public void enableSource01600() { commands.add("enable01600"); capability = true; }
        public void pushMatrix() { commands.add("push"); stack++; }
        public void translate(double x, double y, double z) { commands.add("translate"); tx=x; ty=y; tz=z; }
        public void popMatrix() { commands.add("pop"); stack--; }
        public ChunkBorders.Lines beginLines(ChunkBorders.Pass pass, float width, boolean flag) {
            check(!flag); commands.add("begin:" + pass + ":" + width);
            return new ChunkBorders.Lines() {
                ChunkBorders.Rgba color;
                public void color(ChunkBorders.Rgba value) { color=value; commands.add("color:" + pass); }
                public void line(double a,double b,double c,double d,double e,double f) { coloredLine(a,b,c,d,e,f,color); }
                public void coloredLine(double a,double b,double c,double d,double e,double f,ChunkBorders.Rgba value) {
                    if (fail) throw new IllegalStateException("vertex failure");
                    lines.add(new Line(pass,a,b,c,d,e,f,value));
                }
                public void close() { commands.add("end:" + pass); }
            };
        }
        List<Line> pass(ChunkBorders.Pass pass) { return lines.stream().filter(l -> l.pass == pass).toList(); }
    }
    private static ChunkBorders.Frame frame(int version, double y, int min, int max, ChunkBorders.MatrixPath path) {
        return new ChunkBorders.Frame(new ChunkBorders.Origin(-32.25, y, 32.5), new ChunkBorders.BlockPosition(-17,-1,32),
                p -> { eq(p,new ChunkBorders.BlockPosition(-17,-1,32)); return new ChunkBorders.Chunk(-2,2); },
                new ChunkBorders.BuildHeights() { public int minBuildHeight(){return min;} public int maxBuildHeight(){return max;} }, version,path);
    }
    private static void line(Line a, double... expected) {
        number(a.x1,expected[0]); number(a.y1,expected[1]); number(a.z1,expected[2]);
        number(a.x2,expected[3]); number(a.y2,expected[4]); number(a.z2,expected[5]);
    }
    private static ChunkBorders enabled() { var m=new ChunkBorders(); m.setEnabled(true, v -> check(!v)); return m; }

    private static void defaultsAndGates() {
        var m=new ChunkBorders(); var s=m.settings();
        check(!m.isEnabled()); check(m.isVisible()); check(s.grid && s.innerCorners && s.outerCorners);
        eq(s.toggleChunkBorders,new ChunkBorders.Keybind(0,false,false,false)); number(s.gridSize,1); number(s.gridLineThickness,1);
        number(s.innerCornerThickness,1); number(s.outerCornerThickness,1);
        eq(s.gridColor.at(0),0xffffff00); eq(s.innerChunkCornerColor.at(0),0xff0000ff); eq(s.outerChunkCornerColor.at(0),0xffff0000);
        check(!m.render(frame(8,8,0,16,ChunkBorders.MatrixPath.MODERN),null));
        m.setEnabled(true,v->check(!v)); m.onToggleKeybind();
        check(!m.render(frame(8,8,0,16,ChunkBorders.MatrixPath.MODERN),null));
        m.setEnabled(false,v->check(!v)); m.setEnabled(true,v->check(!v)); check(!m.isVisible());
        m.onToggleKeybind();
        check(!m.render(new ChunkBorders.Frame(null,null,null,null,8,ChunkBorders.MatrixPath.MODERN),null));
        fails(NullPointerException.class,()->m.render(frame(8,8,0,16,ChunkBorders.MatrixPath.MODERN),null));
        final boolean[] setting={false}; final int[] changes={0};
        var settingBridge=new ChunkBorders.EnablementSetting(){public boolean isEnabled(){return setting[0];}public void setEnabled(boolean v){setting[0]=v;changes[0]++;}};
        for(int bits=0;bits<16;bits++) {
            int before=changes[0]; boolean result=m.onF3G((bits&1)!=0,(bits&2)!=0,(bits&4)!=0,(bits&8)!=0,settingBridge);
            eq(result,bits==15); eq(changes[0]-before,bits==15?1:0);
        }
        check(setting[0]); check(!m.onF3G(true,true,true,true,null));
        s.setGridSize(1.49f);number(s.gridSize,1);s.setGridSize(1.5f);number(s.gridSize,2);
        s.setGridSize(-100);number(s.gridSize,1);s.setGridSize(Float.NaN);number(s.gridSize,5);
        s.setGridLineThickness(2.5f);number(s.gridLineThickness,3);
        s.setInnerCornerThickness(Float.NEGATIVE_INFINITY);number(s.innerCornerThickness,1);
        s.setOuterCornerThickness(Float.POSITIVE_INFINITY);number(s.outerCornerThickness,5);
    }
    private static void geometryAndOrder() {
        var m=enabled(); var b=new Recorder();
        check(m.render(frame(7,7.75,0,16,ChunkBorders.MatrixPath.LEGACY),b));
        eq(b.lines.size(),288); eq(b.pass(ChunkBorders.Pass.OUTER_CORNERS).size(),32);
        eq(b.pass(ChunkBorders.Pass.GRID).size(),252); eq(b.pass(ChunkBorders.Pass.INNER_CORNERS).size(),4);
        eq(b.commands,List.of("disable01601","push","translate","begin:OUTER_CORNERS:1.0","color:OUTER_CORNERS","end:OUTER_CORNERS",
                "begin:GRID:1.0","color:GRID","end:GRID","begin:INNER_CORNERS:1.0","color:INNER_CORNERS","end:INNER_CORNERS","pop","enable01600"));
        number(b.tx,32.25); number(b.ty,-7.75); number(b.tz,-32.5); eq(b.stack,0); check(b.capability);
        var outer=b.pass(ChunkBorders.Pass.OUTER_CORNERS);
        line(outer.get(0),-48,0,16,-48,16,16);
        line(outer.get(1),-32,0,16,-32,16,16);
        line(outer.get(2),-32,0,32,-32,16,32);
        line(outer.get(3),-48,0,32,-48,16,32);
        line(outer.get(28),-16,0,48,-16,16,48);
        line(outer.get(31),-16,0,64,-16,16,64);
        var grid=b.pass(ChunkBorders.Pass.GRID);
        line(grid.get(0),-31.5,0,32,-31.5,16,32);
        line(grid.get(1),-32,0,32.5,-32,16,32.5);
        line(grid.get(2),-16,0,32.5,-16,16,32.5);
        line(grid.get(3),-31.5,0,48,-31.5,16,48);
        line(grid.get(120),-16.5,0,32,-16.5,16,32);
        line(grid.get(124),-32,0,32,-16,0,32);
        line(grid.get(251),-32,15.5,48,-16,15.5,48);
        eq(grid.get(124).color,new ChunkBorders.Rgba(0,0,1,1));
        eq(grid.get(128).color,new ChunkBorders.Rgba(1,1,0,1));
        line(b.pass(ChunkBorders.Pass.INNER_CORNERS).get(2),-16,0,48,-16,16,48);
        var modern=new Recorder(); m.render(frame(8,7.75,0,16,ChunkBorders.MatrixPath.MODERN),modern);
        eq(modern.lines.size(),448); eq(modern.pass(ChunkBorders.Pass.OUTER_CORNERS).size(),64);
        var g=modern.pass(ChunkBorders.Pass.GRID); eq(g.size(),376);
        line(g.get(0),-31.5,0,32,-31.5,7.75,32);
        line(g.get(4),-31.5,7.75,32,-31.5,16,32);
        line(g.get(7),-31.5,7.75,48,-31.5,16,48);
        for(double y:new double[]{0,16,-1,17,Double.NaN}) {
            var edge=new Recorder(); m.render(frame(8,y,0,16,ChunkBorders.MatrixPath.MODERN),edge); eq(edge.lines.size(),288);
        }
        for(int mask=0;mask<8;mask++) {
            m.settings().outerCorners=(mask&1)!=0; m.settings().grid=(mask&2)!=0; m.settings().innerCorners=(mask&4)!=0;
            var r=new Recorder(); m.render(frame(7,8,0,16,ChunkBorders.MatrixPath.MODERN),r);
            eq(r.lines.size(),((mask&1)!=0?32:0)+((mask&2)!=0?252:0)+((mask&4)!=0?4:0));
            if ((mask&2)!=0) eq(r.pass(ChunkBorders.Pass.GRID).get(124).color,
                    (mask&4)!=0?new ChunkBorders.Rgba(0,0,1,1):new ChunkBorders.Rgba(1,1,0,1));
        }
    }
    private static void floatStepsColorsAndFailures() {
        var m=enabled(); var s=m.settings(); s.outerCorners=false; s.innerCorners=false; s.gridSize=5;
        var b=new Recorder(); m.render(frame(7,0,-1,2,ChunkBorders.MatrixPath.MODERN),b);
        eq(b.lines.size(),32);
        double[] offsets={2.5,5,7.5,10,12.5,15};
        for(int i=0;i<offsets.length;i++) {
            double n=offsets[i]; int at=i*4;
            line(b.lines.get(at),-32+n,-1,32,-32+n,2,32);
            line(b.lines.get(at+1),-32,-1,32+n,-32,2,32+n);
            line(b.lines.get(at+2),-16,-1,32+n,-16,2,32+n);
            line(b.lines.get(at+3),-32+n,-1,48,-32+n,2,48);
        }
        line(b.lines.get(24),-32,-1,32,-16,-1,32); line(b.lines.get(28),-32,1.5,32,-16,1.5,32);
        s.gridSize=1.1f; b=new Recorder(); m.render(frame(7,0,0,1,ChunkBorders.MatrixPath.MODERN),b);
        number(b.lines.get(0).x1,-32+(double)(1.1f/2.0f));
        s.grid=false; s.innerCorners=true;
        final int[] calls={0}; s.innerChunkCornerColor=pos->{number(pos,0);calls[0]++;return switch(calls[0]){case 1->0x00110000;case 2->0x00002200;case 3->0x00000033;default->0x44000000;};};
        b=new Recorder(); m.render(frame(7,0,0,1,ChunkBorders.MatrixPath.MODERN),b);
        eq(calls[0],4); eq(b.lines.get(0).color,new ChunkBorders.Rgba(17/255.0f,34/255.0f,51/255.0f,68/255.0f));
        s.innerChunkCornerColor=HudColor.constant(-1); b=new Recorder(); b.fail=true; Recorder failing=b;
        fails(IllegalStateException.class,()->m.render(frame(8,0.5,0,1,ChunkBorders.MatrixPath.MODERN),failing));
        eq(b.stack,0); check(b.capability); eq(b.commands.get(b.commands.size()-3),"end:INNER_CORNERS");
        s.grid=true; s.gridSize=0; Recorder invalid=new Recorder();
        fails(IllegalArgumentException.class,()->m.render(frame(7,0,0,16,ChunkBorders.MatrixPath.MODERN),invalid)); check(invalid.commands.isEmpty());
        s.grid=false; s.innerCorners=false; var far=new ChunkBorders.Frame(new ChunkBorders.Origin(16777217.25,1,0),new ChunkBorders.BlockPosition(0,0,0),
                p->new ChunkBorders.Chunk(0,0),new ChunkBorders.BuildHeights(){public int minBuildHeight(){return 0;}public int maxBuildHeight(){return 1;}},7,ChunkBorders.MatrixPath.LEGACY);
        var legacy=new Recorder(); m.render(far,legacy); number(legacy.tx,(double)(float)-16777217.25);
    }
    private static void legacyHelper() {
        final class Native implements LegacyLines.Backend {
            List<String> commands=new ArrayList<>(); boolean capability=true; float x;
            public void beginLines(LegacyLines.Format f){commands.add("begin:"+f);}
            public boolean sourceCapability01602(){commands.add("query");return capability;}
            public void sourceLineWidth01639(float v){commands.add("width:"+v);}
            public void disableSource01601(){commands.add("disable");capability=false;}
            public void enableSource01600(){commands.add("enable");capability=true;}
            public void position(float a,float b,float c){commands.add("pos");x=a;}
            public void color(float a,float b,float c,float d){commands.add("color");}
            public void endVertex(){commands.add("vertex");}
            public void endBuffer(){commands.add("end");}
        }
        var b=new Native(); var l=new LegacyLines(b,2.5f);
        l.color(new ChunkBorders.Rgba(1,0,0,0.5f)); l.line(16777217.25,0,0,16777219.25,1,1); l.close();
        eq(b.commands,List.of("begin:SOURCE_F00680","query","width:2.5","end","begin:SOURCE_F00682","query","pos","color","vertex","pos","color","vertex","width:2.5","disable","end","enable"));
        number(b.x,(double)(float)16777219.25); check(b.capability);
        int size=b.commands.size(); l.close(); eq(size,b.commands.size());
        LegacyLines closed=l; fails(IllegalStateException.class,()->closed.line(0,0,0,0,0,0));
        b=new Native(); b.capability=false; l=new LegacyLines(b,1); l.line(0,0,0,1,1,1); l.close();
        check(!b.capability); check(!b.commands.contains("color")); check(!b.commands.contains("enable"));
    }
    private static void nativeBackendDispatch() {
        final class Legacy implements ChunkBorderBackends.LegacyNative {
            List<String> commands=new ArrayList<>();
            List<List<Float>> positions=new ArrayList<>();
            boolean capability=true;
            int stack;
            float tx;
            public void disableSource01601(){commands.add("disable");capability=false;}
            public void enableSource01600(){commands.add("enable");capability=true;}
            public void pushMatrix(){commands.add("push");stack++;}
            public void translate(float x,float y,float z){commands.add("translate");tx=x;}
            public void popMatrix(){commands.add("pop");stack--;}
            public void beginLines(LegacyLines.Format f){commands.add(f.name());}
            public boolean sourceCapability01602(){commands.add("query");return capability;}
            public void sourceLineWidth01639(float width){commands.add("width:"+width);}
            public void position(float x,float y,float z){commands.add("position");positions.add(List.of(x,y,z));}
            public void color(float r,float g,float b,float a){commands.add("color");}
            public void endVertex(){commands.add("vertex");}
            public void endBuffer(){commands.add("end");}
        }
        var m=enabled();m.settings().grid=false;m.settings().outerCorners=false;
        m.settings().innerCornerThickness=2.5f;
        var legacy=new Legacy();
        m.render(frame(7,8,0,16,ChunkBorders.MatrixPath.LEGACY),ChunkBorderBackends.legacy(legacy));
        eq(legacy.positions,List.of(List.of(-32f,0f,32f),List.of(-32f,16f,32f),
                List.of(-16f,0f,32f),List.of(-16f,16f,32f),List.of(-16f,0f,48f),
                List.of(-16f,16f,48f),List.of(-32f,0f,48f),List.of(-32f,16f,48f)));
        eq(legacy.commands.subList(0,9),List.of("disable","push","translate","SOURCE_F00680","query",
                "width:2.5","end","SOURCE_F00682","query"));
        eq(legacy.commands.subList(legacy.commands.size()-5,legacy.commands.size()),
                List.of("width:2.5","disable","end","pop","enable"));
        eq(Collections.frequency(legacy.commands,"color"),8);eq(Collections.frequency(legacy.commands,"vertex"),8);
        eq(legacy.stack,0);check(legacy.capability);number(legacy.tx,32.25);
        final class Modern implements ChunkBorderBackends.ModernNative {
            List<String> commands=new ArrayList<>();double tx;boolean missing;
            Recorder recorder=new Recorder();
            public void disableSource01601(){commands.add("disable");}
            public void enableSource01600(){commands.add("enable");}
            public void pushMatrix(){commands.add("push");}
            public void translate(double x,double y,double z){commands.add("translate");tx=x;}
            public void popMatrix(){commands.add("pop");}
            public ChunkBorders.Lines beginSource01659(float width,boolean flag){
                commands.add("source01659:"+width+":"+flag);
                return missing?null:recorder.beginLines(ChunkBorders.Pass.INNER_CORNERS,width,flag);
            }
        }
        var modern=new Modern();var f=frame(8,8,0,16,ChunkBorders.MatrixPath.MODERN);
        var far=new ChunkBorders.Frame(new ChunkBorders.Origin(16777217.25,8,32.5),f.localPlayerBlockPosition(),
                f.localPlayerWorld(),f.clientWorld(),8,ChunkBorders.MatrixPath.MODERN);
        m.render(far,ChunkBorderBackends.modern(modern));number(modern.tx,-16777217.25);
        eq(modern.commands,List.of("disable","push","translate","source01659:2.5:false","pop","enable"));
        eq(modern.recorder.lines.size(),8);
        modern.missing=true;fails(NullPointerException.class,()->m.render(far,ChunkBorderBackends.modern(modern)));
        eq(modern.commands.subList(modern.commands.size()-2,modern.commands.size()),List.of("pop","enable"));
        fails(NullPointerException.class,()->ChunkBorderBackends.legacy(null));
        fails(NullPointerException.class,()->ChunkBorderBackends.modern(null));
    }
    private static void evidence() throws Exception {
        for(String row:Files.readAllLines(Path.of("evidence/SHA256SUMS"))) {
            String[] p=row.split("  ",2);
            eq(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(p[1])))),p[0]);
        }
        String source=Files.readString(Path.of("reference/source/ChunkBorders.java"));
        check(source.contains("this.gridSize.get() / 2.0F")); check(source.contains("C_04834.MC_VERSION > 7"));
        check(Files.readString(Path.of("evidence/C_00452.javap.txt")).contains("d2f"));
    }
    public static void main(String[] args) throws Exception {
        defaultsAndGates(); geometryAndOrder(); floatStepsColorsAndFailures(); legacyHelper(); nativeBackendDispatch(); evidence();
        System.out.println("ChunkBordersTest: " + assertions + " assertions passed; source geometry/commands and explicit native boundaries only.");
    }
}
