package dev.lunarmodules.modules.waypoints;

import java.util.*;

/** C_04818 projection policy. Matrix transformation remains an explicit JOML primitive boundary. */
public final class Projection {
    public record Vec4(float x,float y,float z,float w) {}
    public record Screen(double x,double y) {}
    @FunctionalInterface public interface Matrix4 {Vec4 transform(Vec4 vector);}
    private final Matrix4 modelView,projection;
    private final double cameraX,cameraY,cameraZ;
    private final int width,height;
    public Projection(Matrix4 modelView,Matrix4 projection,double x,double y,double z,int width,int height){this.modelView=Objects.requireNonNull(modelView,"JOML Matrix4f.transform modelview");this.projection=Objects.requireNonNull(projection,"JOML Matrix4f.transform projection");cameraX=x;cameraY=y;cameraZ=z;this.width=width;this.height=height;}
    public Screen project(double x,double y,double z) {
        Vec4 clip=projection.transform(modelView.transform(new Vec4((float)(x-cameraX),(float)(y-cameraY),(float)(z-cameraZ),1)));
        if(clip.w<=0)return null;
        float nx=clip.x/clip.w,ny=clip.y/clip.w;
        return new Screen((nx+1.0)/2.0*width,(1.0-(ny+1.0)/2.0)*height);
    }
}
