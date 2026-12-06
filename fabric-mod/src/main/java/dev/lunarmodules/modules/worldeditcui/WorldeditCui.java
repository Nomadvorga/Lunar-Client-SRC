package dev.lunarmodules.modules.worldeditcui;

import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Consumer;

/** Portable C_03165/C_03166..80 and WorldeditCui, from the bundled implementation. */
public final class WorldeditCui {
    public static final String ID = "WORLDEDIT_CUI", LEGACY_CHANNEL = "WECUI", CHANNEL = "worldedit:cui";
    public final Settings settings = new Settings();
    private Shape shape = Shape.CUBOID;
    private Selection selection = new Cuboid();
    private final Consumer<Selection> selectionChanged;

    public static final class Settings {
        public boolean enabled;
        public final ColorOption positionOneColor = new ColorOption(0xff0000ff), positionTwoColor = new ColorOption(0xffff0000), outlineColor = new ColorOption(0xff00ff00);
        public Map<String,Object> save() {
            var options=Json.map();for(var entry:Map.of("positionOneColor",positionOneColor,"positionTwoColor",positionTwoColor,"outlineColor",outlineColor).entrySet()){var value=entry.getValue().save();if(!value.isEmpty())options.put(entry.getKey(),value);}return Json.map("enabled",enabled,"options",options);
        }
        public void load(Map<String,?> values) {
            if(values.containsKey("enabled")) enabled=(Boolean)values.get("enabled");
            if(values.get("options") instanceof Map<?,?>){var o=Json.object(values.get("options"));if(o.containsKey("positionOneColor"))positionOneColor.load(o.get("positionOneColor"));if(o.containsKey("positionTwoColor"))positionTwoColor.load(o.get("positionTwoColor"));if(o.containsKey("outlineColor"))outlineColor.load(o.get("outlineColor"));}
        }
    }
    public record Vec3(double x, double y, double z) {
        public Vec3 add(double x, double y, double z) { return new Vec3(this.x+x,this.y+y,this.z+z); }
    }
    public enum Shape {
        CUBOID, ELLIPSOID, CYLINDER, POLYGON2D, POLYHEDRON;
        public Selection create() {
            return switch(this) {
                case CUBOID -> new Cuboid(); case ELLIPSOID -> new Ellipsoid();
                case CYLINDER -> new Cylinder(); case POLYGON2D -> new Polygon2D(); case POLYHEDRON -> new Polyhedron();
            };
        }
    }
    public static class Selection {
        // Source getter exposes the mutable list; index gaps append exactly one point.
        public final List<Vec3> points = new ArrayList<>();
        public Selection add(double x,double y,double z) {points.add(new Vec3(x,y,z));return this;}
        public Selection add2D(double x,double z) {return add(x,-1.0,z);}
        public Selection point(int index,double x,double y,double z) {
            Vec3 value=new Vec3(x,y,z);
            if(index>=points.size())points.add(value);else points.set(index,value);
            return this;
        }
    }
    public interface Volume {long volume(); Volume volume(long value);}
    public static class VolumeSelection extends Selection implements Volume {
        private long volume;
        public long volume(){return volume;}
        public VolumeSelection volume(long value){volume=value;return this;}
    }
    public static final class Cuboid extends VolumeSelection {}
    public static final class Polyhedron extends VolumeSelection {
        public final List<int[]> triangles = new ArrayList<>();
        public Polyhedron triangle(int[] indices){triangles.add(indices);return this;}
    }
    public static class HeightSelection extends Selection {
        public int minimumY, maximumY;
        public HeightSelection heights(int minimum,int maximum){minimumY=minimum;maximumY=maximum;return this;}
    }
    public static final class Polygon2D extends HeightSelection implements Volume {
        private long volume;
        public long volume(){return volume;}
        public Polygon2D volume(long value){volume=value;return this;}
    }
    public static final class Cylinder extends HeightSelection {
        public Vec3 center;
        public double radiusX,radiusZ;
        public Cylinder radii(int x,int z){radiusX=x;radiusZ=z;return this;}
        public Cylinder center(double x,double y,double z){center=new Vec3(x,y,z);return this;}
    }
    public static final class Ellipsoid extends Selection {
        public Vec3 center,extents;
        public Ellipsoid center(Vec3 value){center=value;return this;}
        public Ellipsoid extents(Vec3 value){extents=value;return this;}
    }
    /** All methods are external channel registration/packet primitives, never invoked in tests against a network. */
    public interface Channels {
        void register(String channel);
        void enqueue(String channel, byte[] payload);
    }
    public WorldeditCui(Channels channels, Consumer<Selection> selectionChanged) {
        this.selectionChanged=Objects.requireNonNull(selectionChanged,"selection event sink");
        Objects.requireNonNull(channels,"channel registry").register(LEGACY_CHANNEL);
        channels.register(CHANNEL);
    }
    public Shape shape(){return shape;}
    public Selection selection(){return selection;}

    /** Source global connection listener runs independently of module enablement. */
    public void connected(Set<String> advertised,boolean connectionPresent,
                          boolean OIHOHIIHIRICCOIIHICHCHRRHRCIRR,Channels channels) {
        if((advertised.contains(LEGACY_CHANNEL)||advertised.contains(CHANNEL))&&connectionPresent) {
            Objects.requireNonNull(channels,"connection send queue");
            if(OIHOHIIHIRICCOIIHICHCHRRHRCIRR)channels.enqueue(LEGACY_CHANNEL,"v|3".getBytes(StandardCharsets.UTF_8));
            channels.enqueue(CHANNEL,"v|3".getBytes(StandardCharsets.UTF_8));
        }
    }
    public void receive(String channel,byte[] payload) {
        if(settings.enabled&&(LEGACY_CHANNEL.equals(channel)||CHANNEL.equals(channel)))parse(new String(payload,StandardCharsets.UTF_8));
    }
    /** Deliberately keeps Java split, exception propagation and partial mutation ordering. */
    public void parse(String payload) {
        String[] parts=payload.split("\\|");
        if(parts[0].equalsIgnoreCase("s")) {
            selection=(shape=Shape.valueOf(parts[1].toUpperCase(Locale.ROOT))).create();
            selectionChanged.accept(selection);
        } else if(parts[0].equalsIgnoreCase("p")) {
            selection.point(Integer.parseInt(parts[1]),Double.parseDouble(parts[2]),Double.parseDouble(parts[3]),Double.parseDouble(parts[4]));
            // Polygon2D implements Volume but is NOT a C_03174: do not consume field 5 there.
            if(selection instanceof VolumeSelection volume)volume.volume(Long.parseLong(parts[5]));
            selectionChanged.accept(selection);
        }
    }
    public enum State { M_01244, M_01253, M_01243, M_01252 }
    /** Native matrix/line/GPU/shader calls only; all shape geometry is emitted here. */
    public interface Backend {
        boolean modern();
        void state(State state);
        void depthMask(boolean enabled);
        void pushBasicShader();
        void popShader();
        void push();
        void translate(double x,double y,double z);
        void beginLines(float width,boolean modernThroughWalls);
        void white(float r,float g,float b,float a);
        void color(float r,float g,float b,float a);
        void line(double x1,double y1,double z1,double x2,double y2,double z2);
        void endLines();
        void pop();
    }
    public void render(Backend backend,Vec3 dispatcherPosition,boolean shaders,Consumer<Throwable> printFailure) {
        render(backend,dispatcherPosition,shaders,null,printFailure);
    }
    public void render(Backend backend,Vec3 dispatcherPosition,boolean shaders,ColorOption.Context colors,Consumer<Throwable> printFailure) {
        if(!settings.enabled)return;
        Objects.requireNonNull(backend,"native C_00424 renderer");Objects.requireNonNull(printFailure,"source Throwable printer");
        try {
            if(!backend.modern()) {backend.state(State.M_01244);backend.state(State.M_01253);backend.depthMask(false);}
            else backend.state(State.M_01253);
            if(shaders)backend.pushBasicShader();
            if(selection.points.size()>=2&&shape==Shape.CUBOID&&selection instanceof Cuboid&&dispatcherPosition!=null) {
                start(backend,dispatcherPosition);
                Vec3 a=selection.points.get(0),b=selection.points.get(1);
                box(backend,settings.outlineColor,colors,new Vec3(Math.min(a.x,b.x),Math.min(a.y,b.y),Math.min(a.z,b.z)),
                        new Vec3(Math.max(a.x,b.x)+1.0,Math.max(a.y,b.y)+1.0,Math.max(a.z,b.z)+1.0));
                backend.endLines();backend.pop();
            }
            if(dispatcherPosition!=null) {
                start(backend,dispatcherPosition);int index=0;
                for(Vec3 point:selection.points)box(backend,index++%2==0?settings.positionOneColor:settings.positionTwoColor,colors,point,point.add(1,1,1));
                backend.endLines();backend.pop();
            }
            if(shaders)backend.popShader();
            if(!backend.modern()) {backend.state(State.M_01243);backend.state(State.M_01252);backend.depthMask(true);}
        } catch(Throwable failure) { printFailure.accept(failure); }
        // Original catches Throwable without finally restoration. No invented cleanup here.
    }
    private static void start(Backend b,Vec3 camera) {
        b.push();b.translate(-camera.x,-camera.y,-camera.z);b.beginLines(1.0f,b.modern());b.white(1,1,1,1);
    }
    public static double offsetAwayFromZero(double value,double amount) {return value<=-0.0?value-amount:value+amount;}
    private static void box(Backend b,ColorOption color,ColorOption.Context context,Vec3 a,Vec3 z){
        // C_03178 reads m_12772/73/74/75 in order: four separate source clock samples.
        int argb=(color.at(0,context)&0xff0000)|(color.at(0,context)&0xff00)|
                (color.at(0,context)&0xff)|(color.at(0,context)&0xff000000);
        box(b,argb,a,z);
    }
    /** C_03178.m_16303, including edge direction and order. */
    public static void box(Backend b,int argb,Vec3 a,Vec3 z) {
        b.color((argb>>16&255)/255.0f,(argb>>8&255)/255.0f,(argb&255)/255.0f,(argb>>>24)/255.0f);
        b.line(a.x,a.y,a.z,z.x,a.y,a.z);b.line(z.x,a.y,a.z,z.x,a.y,z.z);
        b.line(a.x,a.y,z.z,a.x,a.y,a.z);b.line(z.x,a.y,z.z,a.x,a.y,z.z);
        b.line(a.x,z.y,a.z,z.x,z.y,a.z);b.line(z.x,z.y,a.z,z.x,z.y,z.z);
        b.line(a.x,z.y,z.z,a.x,z.y,a.z);b.line(z.x,z.y,z.z,a.x,z.y,z.z);
        b.line(a.x,a.y,a.z,a.x,z.y,a.z);b.line(z.x,a.y,a.z,z.x,z.y,a.z);
        b.line(z.x,a.y,z.z,z.x,z.y,z.z);b.line(a.x,a.y,z.z,a.x,z.y,z.z);
    }
}
