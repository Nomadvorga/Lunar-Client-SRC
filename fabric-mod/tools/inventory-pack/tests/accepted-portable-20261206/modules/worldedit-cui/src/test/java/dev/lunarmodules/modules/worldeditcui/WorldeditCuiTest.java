package dev.lunarmodules.modules.worldeditcui;

import java.util.*;
import java.nio.charset.StandardCharsets;
import dev.lunarmodules.modules.worldeditcui.WorldeditCui.*;

public final class WorldeditCuiTest {
    static int assertions;
    static void check(boolean condition,String message){assertions++;if(!condition)throw new AssertionError(message);}
    static void eq(Object a,Object b){check(Objects.equals(a,b),"expected "+b+" got "+a);}
    static void fails(Class<? extends Throwable> type,Runnable action){try{action.run();}catch(Throwable e){check(type.isInstance(e),"wrong failure "+e);return;}throw new AssertionError("missing "+type);}
    static final class ChannelLog implements Channels {
        final List<String> calls=new ArrayList<>();
        public void register(String channel){calls.add("register:"+channel);}
        public void enqueue(String channel,byte[] bytes){calls.add(channel+":"+new String(bytes,StandardCharsets.UTF_8));}
    }
    static final class Draw implements Backend {
        boolean modern,explode;final List<String> calls=new ArrayList<>();final List<double[]> edges=new ArrayList<>();final List<float[]> colors=new ArrayList<>();
        public boolean modern(){return modern;}
        public void state(State s){calls.add(s.name());}public void depthMask(boolean value){calls.add("depth:"+value);}
        public void pushBasicShader(){calls.add("shader+");}public void popShader(){calls.add("shader-");}
        public void push(){calls.add("push");}public void pop(){calls.add("pop");}
        public void translate(double x,double y,double z){calls.add("translate:"+x+","+y+","+z);}
        public void beginLines(float width,boolean modern){calls.add("lines:"+width+":"+modern);}
        public void white(float r,float g,float b,float a){calls.add("white");}
        public void color(float r,float g,float b,float a){colors.add(new float[]{r,g,b,a});}
        public void line(double x,double y,double z,double X,double Y,double Z){if(explode)throw new AssertionError("GPU failure");edges.add(new double[]{x,y,z,X,Y,Z});}
        public void endLines(){calls.add("end");}
    }
    public static void main(String[] args){
        ChannelLog channels=new ChannelLog();List<Selection> events=new ArrayList<>();WorldeditCui module=new WorldeditCui(channels,events::add);
        eq(channels.calls,List.of("register:WECUI","register:worldedit:cui"));check(!module.settings.enabled,"disabled default");eq(module.shape(),Shape.CUBOID);check(module.selection() instanceof Cuboid,"initial cuboid");
        eq(module.settings.positionOneColor.value,0xff0000ff);eq(module.settings.positionTwoColor.value,0xffff0000);eq(module.settings.outlineColor.value,0xff00ff00);
        for(boolean conn:List.of(false,true))for(boolean legacy:List.of(false,true))for(String advertised:List.of("none","WECUI","worldedit:cui")){
            channels.calls.clear();module.connected(Set.of(advertised),conn,legacy,channels);eq(channels.calls,conn&&!advertised.equals("none")?(legacy?List.of("WECUI:v|3","worldedit:cui:v|3"):List.of("worldedit:cui:v|3")):List.of());
        }
        module.receive("WECUI","s|ellipsoid".getBytes(StandardCharsets.UTF_8));eq(module.shape(),Shape.CUBOID);
        module.settings.enabled=true;module.receive("unrelated","s|ellipsoid".getBytes(StandardCharsets.UTF_8));eq(module.shape(),Shape.CUBOID);
        Locale before=Locale.getDefault();try{Locale.setDefault(Locale.forLanguageTag("tr-TR"));module.parse("S|ellipsoid");eq(module.shape(),Shape.ELLIPSOID);}finally{Locale.setDefault(before);}
        for(Shape shape:Shape.values()){
            module.parse("s|"+shape.name().toLowerCase(Locale.ROOT));Selection old=module.selection();int eventCount=events.size();module.parse("p|99|1.5|-2|3|17");eq(old.points.size(),1);eq(old.points.get(0),new Vec3(1.5,-2,3));eq(events.size(),eventCount+1);
            if(old instanceof VolumeSelection v)eq(v.volume(),17L);else if(old instanceof Volume v)eq(v.volume(),0L);
            module.parse("s|"+shape);check(old!=module.selection(),"selection replacement");eq(module.selection().points.size(),0);
        }
        module.parse("s|cuboid");int eventCount=events.size();fails(NumberFormatException.class,()->module.parse("p|0|4|5|6|broken"));eq(module.selection().points,List.of(new Vec3(4,5,6)));eq(events.size(),eventCount);
        fails(ArrayIndexOutOfBoundsException.class,()->module.parse("p|1|7|8|9|"));eq(module.selection().points.size(),2);
        fails(IndexOutOfBoundsException.class,()->module.parse("p|-1|0|0|0|2"));fails(IllegalArgumentException.class,()->module.parse("s|invalid"));eq(module.shape(),Shape.CUBOID);
        module.parse("ignored");eq(events.size(),eventCount);module.parse("p|0|-1|2|-3|999");eq(((Volume)module.selection()).volume(),999L);
        module.parse("p|1|2|4|1|1000");Draw draw=new Draw();List<Throwable> errors=new ArrayList<>();module.render(draw,new Vec3(10,20,30),true,errors::add);check(errors.isEmpty(),"render errors");eq(draw.edges.size(),36);
        double[][] expected={{-1,2,-3,3,2,-3},{3,2,-3,3,2,2},{-1,2,2,-1,2,-3},{3,2,2,-1,2,2},{-1,5,-3,3,5,-3},{3,5,-3,3,5,2},{-1,5,2,-1,5,-3},{3,5,2,-1,5,2},{-1,2,-3,-1,5,-3},{3,2,-3,3,5,-3},{3,2,2,3,5,2},{-1,2,2,-1,5,2}};
        for(int i=0;i<expected.length;i++)check(Arrays.equals(draw.edges.get(i),expected[i]),"cuboid edge "+i);
        eq(draw.calls.subList(0,8),List.of("M_01244","M_01253","depth:false","shader+","push","translate:-10.0,-20.0,-30.0","lines:1.0:false","white"));eq(draw.calls.subList(draw.calls.size()-4,draw.calls.size()),List.of("shader-","M_01243","M_01252","depth:true"));
        check(Arrays.equals(draw.colors.get(0),new float[]{0,1,0,1}),"outline green");check(Arrays.equals(draw.colors.get(1),new float[]{0,0,1,1}),"first blue");check(Arrays.equals(draw.colors.get(2),new float[]{1,0,0,1}),"second red");
        for(Shape shape:Shape.values()){
            module.parse("s|"+shape);module.selection().add(1,2,3).add(4,5,6).add(7,8,9);draw=new Draw();draw.modern=true;module.render(draw,new Vec3(0,0,0),false,errors::add);eq(draw.edges.size(),shape==Shape.CUBOID?48:36);eq(draw.calls.get(0),"M_01253");check(draw.calls.contains("lines:1.0:true"),"modern line flag");check(!draw.calls.contains("depth:true"),"modern has no legacy restoration");check(Arrays.equals(draw.colors.get(draw.colors.size()-1),new float[]{0,0,1,1}),"alternating third marker");
        }
        Draw broken=new Draw();broken.explode=true;module.render(broken,new Vec3(0,0,0),true,errors::add);eq(errors.size(),1);check(errors.get(0) instanceof AssertionError,"catch Throwable");check(!broken.calls.contains("shader-"),"source no finally");
        draw=new Draw();module.render(draw,null,true,errors::add);eq(draw.edges.size(),0);check(draw.calls.contains("shader-"),"shader restored without camera");
        Selection generic=new Selection();generic.add2D(1,2).point(10,3,4,5);eq(generic.points,List.of(new Vec3(1,-1,2),new Vec3(3,4,5)));generic.point(0,6,7,8);eq(generic.points.get(0),new Vec3(6,7,8));
        Cylinder cylinder=new Cylinder().radii(2,3).center(4,5,6);cylinder.heights(-10,40);eq(cylinder.radiusX,2d);eq(cylinder.radiusZ,3d);eq(cylinder.minimumY,-10);eq(cylinder.maximumY,40);eq(cylinder.center,new Vec3(4,5,6));
        Ellipsoid ellipsoid=new Ellipsoid().center(new Vec3(1,2,3)).extents(new Vec3(4,5,6));eq(ellipsoid.extents,new Vec3(4,5,6));Polyhedron poly=new Polyhedron();int[] indices={0,2,1};poly.triangle(indices);check(poly.triangles.get(0)==indices,"source array alias");
        eq(WorldeditCui.offsetAwayFromZero(0,.1),-.1);eq(WorldeditCui.offsetAwayFromZero(1,.1),1.1);
        module.settings.outlineColor.value=0x80402010;module.settings.outlineColor.chroma=true;module.settings.outlineColor.chromaSpeed=77;String json=Json.write(module.settings.save());WorldeditCui other=new WorldeditCui(new ChannelLog(),s->{});other.settings.load(Json.object(Json.parse(json)));eq(other.settings.outlineColor.value,0x80402010);eq(other.settings.outlineColor.chromaSpeed,77);check(other.settings.outlineColor.chroma,"chroma roundtrip");
        fails(NullPointerException.class,()->other.settings.outlineColor.at(0,null));int animated=other.settings.outlineColor.at(0,new ColorOption.Context(320,240,()->0));eq(animated>>>24,128);
        module.parse("s|cuboid");module.selection().add(0,0,0).add(1,1,1);module.settings.positionOneColor.chroma=module.settings.positionTwoColor.chroma=true;java.util.concurrent.atomic.AtomicInteger clockReads=new java.util.concurrent.atomic.AtomicInteger();module.render(new Draw(),new Vec3(0,0,0),false,new ColorOption.Context(320,240,()->clockReads.getAndIncrement()*1_000_000_000L),errors::add);eq(clockReads.get(),12);
        module.settings.enabled=false;draw=new Draw();module.render(draw,null,false,errors::add);check(draw.calls.isEmpty(),"disabled render");fails(NullPointerException.class,()->new WorldeditCui(null,s->{}));
        System.out.println("WorldeditCuiTest: "+assertions+" assertions passed");
    }
}
