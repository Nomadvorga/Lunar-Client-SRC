package dev.renderhud.cosmetics.particle;

/** Float ordering follows javax.vecmath, used by the original particle runtime. */
public final class ParticleMath {
    private ParticleMath() { }
    public record Vec3(double x, double y, double z) {
        public static final Vec3 ZERO = new Vec3(0,0,0);
        public Vec3 add(Vec3 b) { return new Vec3(x+b.x,y+b.y,z+b.z); }
        public Vec3 subtract(Vec3 b) { return new Vec3(x-b.x,y-b.y,z-b.z); }
        public Vec3 scale(double s) { return new Vec3(x*s,y*s,z*s); }
    }
    public record Matrix(float m00,float m01,float m02,float m10,float m11,float m12,float m20,float m21,float m22) {
        public static final Matrix IDENTITY = new Matrix(1,0,0,0,1,0,0,0,1);
        public Vec3 transform(Vec3 v) {
            float x=(float)v.x,y=(float)v.y,z=(float)v.z;
            return new Vec3(m00*x+m01*y+m02*z,m10*x+m11*y+m12*z,m20*x+m21*y+m22*z);
        }
    }
    static float[] normalize(float x,float y,float z) {
        float n=(float)(1.0/Math.sqrt(x*x+y*y+z*z));
        return new float[]{x*n,y*n,z*n};
    }
    static Vec3 direction(Vec3 point, Vec3 center, float factor) {
        double x=point.x-center.x,y=point.y-center.y,z=point.z-center.z;
        double len=Math.sqrt(x*x+y*y+z*z);
        if(len<=0)return Vec3.ZERO;
        double n=1.0/len;
        return new Vec3((float)(x*n*factor),(float)(y*n*factor),(float)(z*n*factor));
    }
    static float lerp(float a,float b,float t) { return a+(b-a)*t; }
    static double lerp(double a,double b,double t) { return a+(b-a)*t; }
    static double hermite(double a,double b,double c,double d,double t) {
        double p=-.5*a+1.5*b-1.5*c+.5*d,q=a-2.5*b+2*c-.5*d,r=-.5*a+.5*c;
        return ((p*t+q)*t+r)*t+b;
    }
}
