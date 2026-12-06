package dev.lunarmodules.modules.blockoutline;

import java.util.List;
import java.util.Map;

/** Required version services at the actual source bridge boundary. No shape/drawing fallback. */
public final class BlockOutlineBoundary {
    private BlockOutlineBoundary() { }
    public enum Side {
        DOWN(0,-1,0), UP(0,1,0), NORTH(0,0,-1), SOUTH(0,0,1), WEST(-1,0,0), EAST(1,0,0);
        public final int x,y,z; Side(int x,int y,int z) { this.x=x; this.y=y; this.z=z; }
    }
    public enum AxisCycle { NONE, FORWARD, BACKWARD }
    public record Box(double minX,double minY,double minZ,double maxX,double maxY,double maxZ) {
        public Box inflate(double d) { return new Box(minX-d,minY-d,minZ-d,maxX+d,maxY+d,maxZ+d); }
    }
    public record Edge(double x1,double y1,double z1,double x2,double y2,double z2) { }
    public record Position(int x,int y,int z) { public Position add(Side s) { return new Position(x+s.x,y+s.y,z+s.z); } }
    public record Camera(double x,double y,double z) { }
    public record Hit(boolean block, Side side, Position position) { }
    public interface Shape {
        Box bounds(); List<Box> boxes(); List<Edge> allEdges();
        /** Original bridge$forAllAxisEdgesExclude enum semantics/order, supplied by the version's voxel implementation. */
        List<Edge> edgesExcluding(AxisCycle cycle);
        Shape move(double x,double y,double z); Shape join(Shape other);
    }
    public interface BlockState { Side multiBlockDirection(World world, Position position); Shape shape(World world, Position position); }
    public interface World { BlockState state(Position position); boolean foliage(Position position); }
    public record OverlayState(boolean enabled,boolean hideFoliage) { }
    public interface Game {
        /** Null represents the source utility's absent client, registry, or OverlayMod. */
        OverlayState overlayMod(); Hit mouseOver(); World world(); Camera camera();
    }
    public interface PoseMatrix { }
    public interface NormalMatrix { }
    public record Pose(PoseMatrix position, NormalMatrix normal) { }
    public sealed interface Selection permits LegacySelection, ModernSelection { }
    /** Legacy selection box is already in the coordinate system of the original render event. */
    public record LegacySelection(Box box) implements Selection { }
    public record ModernSelection(Shape shape, Pose pose) implements Selection { }
    public interface Event { void cancel(); Selection selection(); Renderer renderer(); }
    public enum Shade { SMOOTH, FLAT }
    public enum Blend { SRC_ALPHA, ONE_MINUS_SRC_ALPHA, DST_COLOR, ONE_MINUS_DST_COLOR }
    /** IDs are intentional: native implementation names/semantics are absent from the supplied original JAR. */
    public enum StateCall { CONTEXT_01245, CONTEXT_01247, CONTEXT_01252, CONTEXT_01253, NATIVE_01600, NATIVE_01601 }
    public enum StateQuery { NATIVE_01602 }
    public enum Format { POSITION, POSITION_COLOR }
    public enum Pipeline {
        GENERIC("lunar_block_overlay_generic", Blend.SRC_ALPHA, Blend.ONE_MINUS_SRC_ALPHA),
        INVERTED("lunar_block_overlay_inverted", Blend.DST_COLOR, Blend.ONE_MINUS_DST_COLOR),
        DARKEN("lunar_block_overlay_darken", Blend.ONE_MINUS_DST_COLOR, Blend.DST_COLOR);
        public final String name; public final Blend sourceColor, destColor, sourceAlpha, destAlpha;
        Pipeline(String name, Blend source, Blend dest) { this.name=name; sourceColor=sourceAlpha=source; destColor=destAlpha=dest; }
        /** m_01296 is pipeline LOCATION, not a vertex/fragment shader override. */
        public String location(boolean sourcePredicateHRCICCIHHCRCROOIHHCIIHRHOIHOOI) {
            return sourcePredicateHRCICCIHHCRCROOIHHCIIHRHOIHOOI ? "core/position_color" : "core/rendertype_gui_overlay";
        }
        public String depthFunction() { return "LEQUAL_DEPTH_TEST"; }
        public String layering() { return "VIEW_OFFSET_Z_LAYERING"; }
        public int bufferSize() { return 256; }
        public boolean writeDepth() { return false; }
        public PipelineRecipe recipe(boolean locationPredicate,Snippet snippet) {
            return new PipelineRecipe(location(locationPredicate),snippet.vertexShader(),snippet.fragmentShader(),
                    snippet.uniforms(),snippet.samplers(),snippet.shaderDefines(),"POSITION_COLOR","QUADS","LEQUAL_DEPTH_TEST",false,snippet.cull(),
                    snippet.writeColor(),snippet.writeAlpha(),snippet.polygonMode(),snippet.source01334First(),snippet.source01334Second(),sourceColor,destColor,sourceAlpha,destAlpha,
                    "VIEW_OFFSET_Z_LAYERING",256,false,false,false);
        }
    }
    public record Uniform(String name,String type) { }
    public enum PolygonMode {
        GL_POINT(6912),GL_LINE(6913),GL_FILL(6914);
        public final int glId;PolygonMode(int glId){this.glId=glId;}
    }
    /** f_00789 is supplied by the version on versions defining vanilla snippets; otherwise use the recovered recipe below. */
    public record Snippet(String vertexShader,String fragmentShader,List<Uniform> uniforms,List<String> samplers,Map<String,String> shaderDefines,
                          Boolean cull,Boolean writeColor,Boolean writeAlpha,PolygonMode polygonMode,float source01334First,float source01334Second) {
        public Snippet { uniforms=List.copyOf(uniforms);samplers=List.copyOf(samplers);shaderDefines=Map.copyOf(shaderDefines); }
        public static Snippet recoveredFallback(boolean sourcePredicateICIIRCRHICHIOCIRHCRIOOHRCRHHRR,
                                                boolean sourcePredicateHHIRICIHRRCHCHHICCRHHIRCRORIHC) {
            String shader=sourcePredicateICIIRCRHICHIOCIRHCRIOOHRCRHHRR ? "core/position_color" :
                    (sourcePredicateHHIRICIHRRCHCHHICCRHHIRCRORIHC ? "core/rendertype_gui" : "core/gui");
            return new Snippet(shader,shader,List.of(new Uniform("ModelViewMat","MATRIX4X4"),
                    new Uniform("ProjMat","MATRIX4X4"),new Uniform("ColorModulator","VEC4")),List.of(),Map.of(),null,null,null,null,0.0f,0.0f);
        }
    }
    /** Null Boolean properties retain source builder defaults; adapters must not substitute guesses. */
    public record PipelineRecipe(String location,String vertexShader,String fragmentShader,List<Uniform> uniforms,List<String> samplers,Map<String,String> shaderDefines,
                                 String vertexFormat,String primitive,String depthFunction,boolean writeDepth,
                                 Boolean cull,Boolean writeColor,Boolean writeAlpha,
                                 PolygonMode polygonMode,float source01334First,float source01334Second,
                                 Blend sourceColor,Blend destColor,Blend sourceAlpha,Blend destAlpha,
                                 String layering,int bufferSize,boolean source01283Arg4,boolean source01283Arg5,boolean affectsOutline) { }
    public interface Buffer {
        void position(double x,double y,double z);
        void position(PoseMatrix pose,float x,float y,float z);
        void color(float r,float g,float b,float a);
        void color(int r,int g,int b,int a);
        void normal(NormalMatrix normal,float x,float y,float z);
        void endVertex(); void end();
    }
    public interface ModernLines extends Buffer { }
    public interface Renderer {
        float partialTicks(); void shade(Shade shade); void globalColor(float r,float g,float b,float a);
        void state(StateCall call); boolean query(StateQuery query); void blend(Blend source,Blend dest);
        void lineWidth(float width);
        Buffer legacyLines(Format format);
        /** Exact absent C_00471.C_00473.m_01659(context,width,false). Per-vertex geometry stays portable. */
        ModernLines modernLines(float width, boolean sourceFlag);
        Buffer quads(Pipeline pipeline, boolean modern);
        /** C_00336.m_01209 uses the renderer context's current pose, independently of selection-event pose. */
        PoseMatrix overlayPose();
        void setup(Pipeline pipeline); void clear(Pipeline pipeline);
    }
    /** External org.joml scalar methods are absent. Select their verified runtime arithmetic explicitly. */
    public interface JomlPrimitives {
        double length(double x,double y,double z);
        double fma(double a,double b,double c);
    }
    /** Explicit JDK policies for deterministic fixtures; adapter must establish which matches its JOML. */
    public enum JdkMath implements JomlPrimitives {
        SEPARATE { public double fma(double a,double b,double c) { return a*b+c; } },
        FUSED { public double fma(double a,double b,double c) { return Math.fma(a,b,c); } };
        public double length(double x,double y,double z) { return Math.sqrt(fma(x,x,fma(y,y,z*z))); }
    }
}
