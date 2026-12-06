package dev.lunarmodules.modules.blockoutline;

import static dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.*;
import java.util.List;
import java.util.Objects;

/** C_03147 geometry. Positions, color operand order, offsets, winding and native matrix endpoints are retained. */
public final class BlockOutlineGeometry {
    private BlockOutlineGeometry() { }
    public record Rgba(float r,float g,float b,float a) { }
    @FunctionalInterface public interface Lines { void line(double x1,double y1,double z1,double x2,double y2,double z2,Rgba first,Rgba second); }
    public static void boxLines(Lines out, Side side, Box b, Rgba a, Rgba z) {
        if (side != null) {
            switch (side) {
                case DOWN -> ring(out,b.minX(),b.maxX(),b.minY(),b.minZ(),b.maxZ(),a,z);
                case UP -> ring(out,b.minX(),b.maxX(),b.maxY(),b.minZ(),b.maxZ(),a,z);
                case NORTH, SOUTH -> {
                    double zz = side == Side.NORTH ? b.minZ() : b.maxZ();
                    out.line(b.maxX(),b.maxY(),zz,b.maxX(),b.minY(),zz,a,z);
                    out.line(b.maxX(),b.minY(),zz,b.minX(),b.minY(),zz,z,a);
                    out.line(b.minX(),b.minY(),zz,b.minX(),b.maxY(),zz,a,z);
                    out.line(b.minX(),b.maxY(),zz,b.maxX(),b.maxY(),zz,z,a);
                }
                case WEST, EAST -> {
                    double xx = side == Side.WEST ? b.minX() : b.maxX();
                    out.line(xx,b.minY(),b.maxZ(),xx,b.minY(),b.minZ(),a,z);
                    out.line(xx,b.minY(),b.minZ(),xx,b.maxY(),b.minZ(),z,a);
                    out.line(xx,b.maxY(),b.minZ(),xx,b.maxY(),b.maxZ(),a,z);
                    out.line(xx,b.maxY(),b.maxZ(),xx,b.minY(),b.maxZ(),z,a);
                }
            }
            return;
        }
        ring(out,b.minX(),b.maxX(),b.minY(),b.minZ(),b.maxZ(),a,z);
        ring(out,b.minX(),b.maxX(),b.maxY(),b.minZ(),b.maxZ(),z,a);
        out.line(b.minX(),b.minY(),b.minZ(),b.minX(),b.maxY(),b.minZ(),a,z);
        out.line(b.maxX(),b.minY(),b.minZ(),b.maxX(),b.maxY(),b.minZ(),z,a);
        out.line(b.maxX(),b.minY(),b.maxZ(),b.maxX(),b.maxY(),b.maxZ(),a,z);
        out.line(b.minX(),b.minY(),b.maxZ(),b.minX(),b.maxY(),b.maxZ(),z,a);
    }
    private static void ring(Lines o,double x,double X,double y,double z,double Z,Rgba a,Rgba b) {
        o.line(x,y,z,X,y,z,a,b); o.line(X,y,z,X,y,Z,b,a);
        o.line(X,y,Z,x,y,Z,a,b); o.line(x,y,Z,x,y,z,b,a);
    }
    public static AxisCycle excludedAxis(Side side) {
        return switch (side) { case DOWN,UP -> AxisCycle.FORWARD; case NORTH,SOUTH -> AxisCycle.NONE; case WEST,EAST -> AxisCycle.BACKWARD; };
    }
    private static boolean onSide(Edge e,Side side,Box b) {
        return switch (side) {
            case DOWN -> e.y1() == b.minY() && e.y2() == b.minY();
            case UP -> e.y1() == b.maxY() && e.y2() == b.maxY();
            case NORTH -> e.z1() == b.minZ() && e.z2() == b.minZ();
            case SOUTH -> e.z1() == b.maxZ() && e.z2() == b.maxZ();
            case WEST -> e.x1() == b.minX() && e.x2() == b.minX();
            case EAST -> e.x1() == b.maxX() && e.x2() == b.maxX();
        };
    }
    public static Rgba radial(Rgba a,Rgba b,double x,double y,double z,Box bounds,JomlPrimitives math) {
        Objects.requireNonNull(math, "org.joml scalar primitive policy is required for accurate gradients");
        double t = math.length(x-bounds.minX(),y-bounds.minY(),z-bounds.minZ()) /
                math.length(bounds.maxX()-bounds.minX(),bounds.maxY()-bounds.minY(),bounds.maxZ()-bounds.minZ());
        // Subtractions are FLOAT, then widened for the (DDD)D JOML fma call, then narrowed.
        return new Rgba((float)math.fma(b.r-a.r,t,a.r), (float)math.fma(b.g-a.g,t,a.g),
                (float)math.fma(b.b-a.b,t,a.b), (float)math.fma(b.a-a.a,t,a.a));
    }
    public static void shapeLines(ModernLines out,Pose pose,Shape shape,Side side,Rgba a,Rgba b,boolean gradient,JomlPrimitives math) {
        Box bounds = side != null || gradient ? shape.bounds() : null;
        List<Edge> edges = side == null ? shape.allEdges() : shape.edgesExcluding(excludedAxis(side));
        for (Edge e : edges) {
            if (side != null && !onSide(e,side,bounds)) continue;
            float nx=(float)(e.x2()-e.x1()), ny=(float)(e.y2()-e.y1()), nz=(float)(e.z2()-e.z1());
            float length=(float)Math.sqrt(nx*nx + ny*ny + nz*nz);
            nx/=length; ny/=length; nz/=length;
            Rgba first=gradient ? radial(a,b,e.x1(),e.y1(),e.z1(),bounds,math) : a;
            modernVertex(out,pose,e.x1(),e.y1(),e.z1(),first,nx,ny,nz);
            Rgba second=gradient ? radial(a,b,e.x2(),e.y2(),e.z2(),bounds,math) : b;
            modernVertex(out,pose,e.x2(),e.y2(),e.z2(),second,nx,ny,nz);
        }
    }
    private static void modernVertex(ModernLines out,Pose pose,double x,double y,double z,Rgba c,float nx,float ny,float nz) {
        out.position(pose.position(),(float)x,(float)y,(float)z); out.color(c.r,c.g,c.b,c.a);
        out.normal(pose.normal(),nx,ny,nz); out.endVertex();
    }

    // Each triplet selects min(0)/max(1). This is the exact 24-vertex order in m_16033/m_16035.
    private static final int[][] CUBE = {
        {0,0,0},{0,0,1},{0,1,1},{0,1,0}, {0,1,1},{0,0,1},{1,0,1},{1,1,1},
        {1,0,1},{1,0,0},{1,1,0},{1,1,1}, {1,1,0},{1,0,0},{0,0,0},{0,1,0},
        {0,0,0},{1,0,0},{1,0,1},{0,0,1}, {0,1,0},{0,1,1},{1,1,1},{1,1,0}
    };
    private static int[][] face(Side side) {
        return switch (side) {
            case DOWN -> new int[][]{{1,0,0},{1,0,1},{0,0,1},{0,0,0}};
            case UP -> new int[][]{{0,1,0},{0,1,1},{1,1,1},{1,1,0}};
            case NORTH -> new int[][]{{1,1,0},{1,0,0},{0,0,0},{0,1,0}};
            case SOUTH -> new int[][]{{0,1,1},{0,0,1},{1,0,1},{1,1,1}};
            case WEST -> new int[][]{{0,1,1},{0,1,0},{0,0,0},{0,0,1}};
            case EAST -> new int[][]{{1,0,1},{1,0,0},{1,1,0},{1,1,1}};
        };
    }
    /** C_03147.m_16035/36 or m_16033 for each component box of a multi-AABB shape. */
    public static void overlay(Renderer renderer,boolean modern,Pipeline pipeline,Side side,Box box,
                               Box gradientBounds,Rgba a,Rgba b,boolean radial,JomlPrimitives math) {
        Box expanded=side==null ? box.inflate(5.0E-4) : box;
        float[] xs={(float)expanded.minX(),(float)expanded.maxX()};
        float[] ys={(float)expanded.minY(),(float)expanded.maxY()};
        float[] zs={(float)expanded.minZ(),(float)expanded.maxZ()};
        if (side!=null) {
            switch(side) {
                case DOWN -> ys[0]-=5.0E-4f; case UP -> ys[1]+=5.0E-4f;
                case NORTH -> zs[0]-=5.0E-4f; case SOUTH -> zs[1]+=5.0E-4f;
                case WEST -> xs[0]-=5.0E-4f; case EAST -> xs[1]+=5.0E-4f;
            }
        }
        Buffer out=Objects.requireNonNull(renderer.quads(pipeline,modern),"quad buffer");
        int[][] vertices=side==null ? CUBE : face(side);
        for(int i=0;i<vertices.length;i++) {
            int[] p=vertices[i]; float x=xs[p[0]],y=ys[p[1]],z=zs[p[2]];
            Rgba color;
            if(radial) color=radial(a,b,x,y,z,gradientBounds,math);
            else if(side!=null) color=i<2 ? b : a;
            else color=new Rgba(p[0]==0 ? a.r:b.r,p[1]==0 ? a.g:b.g,p[2]==0 ? a.b:b.b,p[0]==0 ? a.a:b.a);
            if(modern) {
                out.position(Objects.requireNonNull(renderer.overlayPose(),"renderer overlay pose"),x,y,z);
                // C_00336.m_01197 truncates; no rounding/clamping, even for source 255.0f colors.
                out.color((int)(color.r*255.0f),(int)(color.g*255.0f),(int)(color.b*255.0f),(int)(color.a*255.0f));
            } else { out.position(x,y,z); out.color(color.r,color.g,color.b,color.a); }
            out.endVertex();
        }
        if(!modern) { renderer.setup(pipeline); out.end(); renderer.clear(pipeline); }
        // Modern C_00336.m_01206(BATCHED) is intentionally empty: buffer owner flushes later.
    }
}
