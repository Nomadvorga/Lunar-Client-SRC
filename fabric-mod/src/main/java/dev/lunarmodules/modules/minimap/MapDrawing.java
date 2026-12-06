package dev.lunarmodules.modules.minimap;

import java.util.ArrayList;
import java.util.List;

/** Recovered C_02046 primitives; native pipeline identities are retained rather than guessed GL implementations. */
public final class MapDrawing {
    private MapDrawing() {}
    public enum Pipeline { F00736, F00737, F00738, F00741, F00746, F00748, F00749_TEXTURE, F00771_MASK }
    public enum Mode { BATCHED, IMMEDIATE }
    public enum State { M01498, M01248, M01245, M01243, M01244, M01252,
        BLEND_INVERT, BLEND_SOURCE_ALPHA }
    public record Vertex(double x, double y, double z, float u, float v, int color) {}
    public record Mesh(Pipeline pipeline, String texture, Mode mode, List<Vertex> vertices) {
        public Mesh { vertices = List.copyOf(vertices); }
    }
    public interface Canvas {
        void push(); void pop(); void translate(double x, double y, double z); void scale(float x, float y, float z);
        void rotate(float angleDegrees, float x, float y, float z);
        void state(State state);
        void mesh(Mesh mesh);
        void lines(float width, int color, double[] endpoints);
        float textWidth(String text); int fontHeight(); String unformatted(String text);
        /** Must return the actual font bridge endpoint, including its own rounding. */
        float text(String text, float x, float y, int argb, boolean shadow);
        float componentWidth(String text, Integer color);
        float component(String text, Integer color, float x, float y, int argb, boolean shadow, boolean flag);
        boolean buffered(); void flushBatches(); boolean circleEndBatchRequired(); void endBatch(Pipeline pipeline);
    }
    public static final class FastMath {
        private static final double[] COS = new double[8192];
        static { for (int i = 0; i < 8192; i++) COS[i] = Math.cos(i / 8192.0f * Math.PI); }
        public static double cos(double value) {
            int i = (int)(value / (Math.PI * 2) % 1.0 * 16384.0);
            if (i < 0) i += 16384;
            return i >= 8192 ? -COS[i - 8192] : COS[i];
        }
        public static double sin(double value) { return cos(value - Math.PI / 2); }
    }
    public static Vertex v(double x, double y, double z, int color) { return new Vertex(x, y, z, 0, 0, color); }
    public static void rectangle(Canvas c, Pipeline p, float x, float y, float width, float height, int color) {
        float right = x + width, bottom = y + height;
        c.mesh(new Mesh(p, null, Mode.BATCHED, List.of(v(x,bottom,0,color),v(right,bottom,0,color),v(x,y,0,color),
                v(right,bottom,0,color),v(right,y,0,color),v(x,y,0,color))));
    }
    public static void texture(Canvas c, String resource, float x, float y, float width, float height,
                               float u0, float v0, float u1, float v1, int color, double z) {
        c.mesh(new Mesh(Pipeline.F00749_TEXTURE, resource, Mode.BATCHED, List.of(
                new Vertex(x,y,z,u0,v0,color),new Vertex(x,y+height,z,u0,v1,color),
                new Vertex(x+width,y+height,z,u1,v1,color),new Vertex(x+width,y,z,u1,v0,color))));
    }
    public static void skin(Canvas c, String texture, float x, float y, int color, boolean overlay) {
        List<Vertex> vertices = new ArrayList<>();
        for (int layer = 0; layer < (overlay ? 2 : 1); layer++) {
            float u0 = (layer == 0 ? 8 : 40) * .015625f, u1 = (layer == 0 ? 16 : 48) * .015625f;
            vertices.add(new Vertex(x,y+8,0,u0,16*.015625f,color)); vertices.add(new Vertex(x+8,y+8,0,u1,16*.015625f,color));
            vertices.add(new Vertex(x+8,y,0,u1,8*.015625f,color)); vertices.add(new Vertex(x,y,0,u0,8*.015625f,color));
        }
        c.mesh(new Mesh(Pipeline.F00749_TEXTURE, texture, Mode.BATCHED, vertices));
    }
    public static void triangle(Canvas c, float width, float height, int color) {
        float x = width / 2f, y = height / 2f;
        c.mesh(new Mesh(Pipeline.F00736,null,Mode.BATCHED,List.of(v(-x,-y,0,color),v(0,y,0,color),v(x,-y,0,color))));
    }
    public static void circle(Canvas c, double x, double y, double radius, int color) {
        List<Vertex> vertices = new ArrayList<>(); vertices.add(v(x,y,1,color));
        double tau = Math.PI * 2, step = tau / 30.0;
        for (double a = -step; a < tau; a += step) vertices.add(v(x+radius*FastMath.cos(-a),y+radius*FastMath.sin(-a),10,color));
        c.mesh(new Mesh(Pipeline.F00748,null,Mode.BATCHED,vertices));
        if (c.buffered() && c.circleEndBatchRequired()) c.endBatch(Pipeline.F00748);
    }
    /** C_09581 ring or C_09582 circle-outside-square mask. */
    public static void ring(Canvas c, double x, double y, double outer, double inner, int color, boolean outside) {
        double step = Math.PI * 2 / 64, px = FastMath.cos(0), py = FastMath.sin(0);
        double oldOuter = outside ? outer / Math.max(Math.abs(px), Math.abs(py)) + .5 : outer;
        List<Vertex> vertices = new ArrayList<>(); c.push();
        try {
            c.translate(x,y,0);
            for (int i = 0; i < 64; i++) {
                double a = (i+1)*step, nx = FastMath.cos(-a), ny = FastMath.sin(-a);
                double newOuter = outside ? outer / Math.max(Math.abs(FastMath.cos(a)),Math.abs(FastMath.sin(a))) + .5 : outer;
                double r = outside ? outer : inner;
                vertices.add(v(px*r,py*r,0,color)); vertices.add(v(px*oldOuter,py*oldOuter,0,color)); vertices.add(v(nx*newOuter,ny*newOuter,0,color));
                vertices.add(v(nx*newOuter,ny*newOuter,0,color)); vertices.add(v(nx*r,ny*r,0,color)); vertices.add(v(px*r,py*r,0,color));
                px=nx; py=ny; oldOuter=newOuter;
            }
            c.mesh(new Mesh(outside?Pipeline.F00738:Pipeline.F00737,null,Mode.BATCHED,vertices));
        } finally { c.pop(); }
    }
    public static void shapeCircle(Canvas c, float radius, int color) {
        double step = Math.PI * 2 / 64; List<Vertex> vertices = new ArrayList<>(); c.push();
        try {
            c.translate(0,0,0);
            for (int i=0;i<64;i++) {
                double a=i*step; double x=FastMath.cos(-a),y=FastMath.sin(-a); a+=step;
                vertices.add(v(0,0,0,color));vertices.add(v(x*radius,y*radius,0,color));
                vertices.add(v(FastMath.cos(-a)*radius,FastMath.sin(-a)*radius,0,color));
            }
            c.mesh(new Mesh(Pipeline.F00741,null,Mode.BATCHED,vertices));
        } finally {c.pop();}
    }
    public static void border(Canvas c,float x,float y,float width,float height,float thickness,int[] colors) {
        float d=thickness*2,x0=x-d,x1=x,x2=x+width,x3=x+width+d,y0=y-d,y1=y,y2=y+height,y3=y+height+d;
        float[][] points={{x0,y0},{x0,y1},{x3,y1},{x3,y1},{x3,y0},{x0,y0},
                {x0,y2},{x0,y3},{x3,y3},{x3,y3},{x3,y2},{x0,y2},
                {x0,y1},{x0,y2},{x1,y2},{x1,y2},{x1,y1},{x0,y1},
                {x2,y1},{x2,y2},{x3,y2},{x3,y2},{x3,y1},{x2,y1}};
        List<Vertex> vertices=new ArrayList<>();
        for(float[] p:points){float u=(p[0]-x)/width,t=(p[1]-y)/height;
            int color=colors.length==1?colors[0]:lerp(lerp(colors[0],colors[1],u),lerp(colors[3],colors[2],u),t);
            vertices.add(v(p[0],p[1],0,color));}
        c.mesh(new Mesh(Pipeline.F00737,null,Mode.BATCHED,vertices));
    }
    static int lerp(int first,int second,float t){
        int result=0;for(int shift=0;shift<32;shift+=8){float a=(first>>>shift&255)*.003921569f,b=(second>>>shift&255)*.003921569f;
            float f=t>=1?b:t<=0?a:a+(b-a)*t;result|=((int)(f*255f+.5f)&255)<<shift;}return result;
    }
}
