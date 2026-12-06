package dev.lunarmodules.modules.screenshot;

import java.util.ArrayList;
import java.util.List;

/** C_02046's popup helper closure, down to f_00737 triangle batches (BATCHED). */
public final class PopupGeometry {
    private PopupGeometry(){}
    public record Vertex(double x,double y,double z,int argb){}
    private static final double[] COS=new double[8192];
    static {for(int i=0;i<COS.length;i++)COS[i]=Math.cos(i/8192.0F*Math.PI);}
    /** C_04798: float division while populating the table, double remainder then narrowing for lookup. */
    public static double cosine(double angle){int index=(int)(angle/(Math.PI*2)%1.0*16384.0);if(index<0)index+=16384;return index>=8192?-COS[index-8192]:COS[index];}
    public static double sine(double angle){return cosine(angle-(Math.PI/2));}

    public static void background(UploadProgress.Canvas canvas,float x,float y,float width,float height,float radius,int first,int second,int background){
        radius++;
        float diameter=Math.min(radius,Math.min(width,height)),half=diameter/2.0F;
        fill(canvas,x+half,y,width-half*2.0F,height,background);
        fill(canvas,x,y+half,half,height-half*2.0F,background);
        fill(canvas,x+width-half,y+half,half,height-half*2.0F,background);
        arc(canvas,x+half,y+half,half,0.0,2.0,background);
        arc(canvas,x+width-half,y+half,half,0.0,3.0,background);
        arc(canvas,x+half,y+height-half,half,0.0,1.0,background);
        arc(canvas,x+width-half,y+height-half,half,0.0,0.0,background);
        border(canvas,x,y,width,height,radius-1.0F,first);
        border(canvas,x+1.0F,y+1.0F,width-2.0F,height-2.0F,radius-2.25F,second);
    }
    private static void border(UploadProgress.Canvas canvas,float x,float y,float width,float height,float radius,int color){
        double inner=radius-1.0F;
        arc(canvas,x+width-radius+1.0F,y+height-radius+1.0F,radius,inner,0.0,color);
        arc(canvas,x+radius-1.0F,y+height-radius+1.0F,radius,inner,1.0,color);
        arc(canvas,x+radius-1.0F,y+radius-1.0F,radius,inner,2.0,color);
        arc(canvas,x+width-radius+1.0F,y+radius-1.0F,radius,inner,3.0,color);
        horizontal(canvas,x+radius-1.0F,x+width-radius,y+height,color);
        horizontal(canvas,x+radius-1.0F,x+width-radius,y-1.0F,color);
        vertical(canvas,x-1.0F,y+radius-2.0F,y+height-radius+1.0F,color);
        vertical(canvas,x+width,y+radius-2.0F,y+height-radius+1.0F,color);
    }
    private static void arc(UploadProgress.Canvas canvas,double x,double y,double outer,double inner,double quadrant,int color){
        quadrant=(quadrant+4.0)%4.0;
        double start=360.0/4.0*(quadrant+0.0),end=360.0/4.0*(quadrant+1.0-0.0);
        List<Vertex> vertices=new ArrayList<>(60);double z=canvas.sourceZ();
        for(int i=0;i<10;i++){
            double a=start+(end-start)*((double)i/10),b=start+(end-start)*((double)(i+1)/10);
            double ra=-a*Math.PI/180.0,rb=-b*Math.PI/180.0;
            double ix=cosine(ra)*inner,iy=-sine(ra)*inner,jx=cosine(rb)*inner,jy=-sine(rb)*inner;
            double ox=cosine(ra)*outer,oy=-sine(ra)*outer,px=cosine(rb)*outer,py=-sine(rb)*outer;
            vertices.add(new Vertex(x+ix,y+iy,z,color));vertices.add(new Vertex(x+jx,y+jy,z,color));
            vertices.add(new Vertex(x+ox,y+oy,z,color));vertices.add(new Vertex(x+jx,y+jy,z,color));
            vertices.add(new Vertex(x+px,y+py,z,color));vertices.add(new Vertex(x+ox,y+oy,z,color));
        }
        canvas.triangles(List.copyOf(vertices));
    }
    private static void horizontal(UploadProgress.Canvas canvas,float x1,float x2,float y,int color){
        if(x2<x1){float swap=x1;x1=x2;x2=swap;}rectangle(canvas,x1,y,x2+1.0F,y+1.0F,color);
    }
    private static void vertical(UploadProgress.Canvas canvas,float x,float y1,float y2,int color){
        if(y2<y1){float swap=y1;y1=y2;y2=swap;}rectangle(canvas,x,y1+1.0F,x+1.0F,y2,color);
    }
    private static void rectangle(UploadProgress.Canvas canvas,float x1,float y1,float x2,float y2,int color){
        if(x1<x2){float swap=x1;x1=x2;x2=swap;}if(y1<y2){float swap=y1;y1=y2;y2=swap;}
        double z=canvas.sourceZ();canvas.triangles(List.of(new Vertex(x1,y2,z,color),new Vertex(x2,y2,z,color),
                new Vertex(x1,y1,z,color),new Vertex(x2,y2,z,color),new Vertex(x2,y1,z,color),new Vertex(x1,y1,z,color)));
    }
    /** m_09600 uses literal zero Z, unlike arc/line helpers which consume shared C_02046.z. */
    public static void fill(UploadProgress.Canvas canvas,float x,float y,float width,float height,int color){
        float right=x+width,bottom=y+height;
        canvas.triangles(List.of(new Vertex(x,bottom,0.0,color),new Vertex(right,bottom,0.0,color),new Vertex(x,y,0.0,color),
                new Vertex(right,bottom,0.0,color),new Vertex(right,y,0.0,color),new Vertex(x,y,0.0,color)));
    }
}
