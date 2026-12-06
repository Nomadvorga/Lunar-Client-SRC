package dev.lunarmodules.modules.minimap;

import java.util.ArrayList;
import java.util.List;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** C_02046 rounded fills and outlines used by full-view shell and hover tooltips. */
final class MapGuiGeometry {
    private MapGuiGeometry(){}
    static void arc(Canvas c,double x,double y,double outer,double inner,double quadrant,int color,double z){
        quadrant=(quadrant+4)%4;double start=90*quadrant,end=90*(quadrant+1);List<Vertex> points=new ArrayList<>();
        for(int i=0;i<10;i++){
            double a=start+(end-start)*((double)i/10),b=start+(end-start)*((double)(i+1)/10);a=-a*Math.PI/180;b=-b*Math.PI/180;
            double xi=FastMath.cos(a)*inner,yi=-FastMath.sin(a)*inner,xj=FastMath.cos(b)*inner,yj=-FastMath.sin(b)*inner;
            double xo=FastMath.cos(a)*outer,yo=-FastMath.sin(a)*outer,xp=FastMath.cos(b)*outer,yp=-FastMath.sin(b)*outer;
            points.add(v(x+xi,y+yi,z,color));points.add(v(x+xj,y+yj,z,color));points.add(v(x+xo,y+yo,z,color));
            points.add(v(x+xj,y+yj,z,color));points.add(v(x+xp,y+yp,z,color));points.add(v(x+xo,y+yo,z,color));
        }
        c.mesh(new Mesh(Pipeline.F00737,null,Mode.BATCHED,points));
    }
    static void fill(Canvas c,float x,float y,float w,float h,float radius,int color,boolean tl,boolean tr,boolean bl,boolean br,double z){
        radius=Math.min(radius,Math.min(w,h));float r=radius/2;
        rectangle(c,Pipeline.F00737,x+r,y,w-r*2,h,color);rectangle(c,Pipeline.F00737,x,y+r,r,h-r*2,color);
        rectangle(c,Pipeline.F00737,x+w-r,y+r,r,h-r*2,color);
        if(tl)arc(c,x+r,y+r,r,0,2,color,z);else rectangle(c,Pipeline.F00737,x,y,r,r,color);
        if(tr)arc(c,x+w-r,y+r,r,0,3,color,z);else rectangle(c,Pipeline.F00737,x+w-r,y,r,r,color);
        if(bl)arc(c,x+r,y+h-r,r,0,1,color,z);else rectangle(c,Pipeline.F00737,x,y+h-r,r,r,color);
        if(br)arc(c,x+w-r,y+h-r,r,0,0,color,z);else rectangle(c,Pipeline.F00737,x+w-r,y+h-r,r,r,color);
    }
    static void corners(Canvas c,float x1,float y1,float x2,float y2,int color,double z){
        if(x1<x2){float v=x1;x1=x2;x2=v;}if(y1<y2){float v=y1;y1=y2;y2=v;}
        c.mesh(new Mesh(Pipeline.F00737,null,Mode.BATCHED,List.of(v(x1,y2,z,color),v(x2,y2,z,color),v(x1,y1,z,color),
                v(x2,y2,z,color),v(x2,y1,z,color),v(x1,y1,z,color))));
    }
    static void horizontal(Canvas c,float x1,float x2,float y,int color,double z){if(x2<x1){float v=x1;x1=x2;x2=v;}corners(c,x1,y,x2+1,y+1,color,z);}
    static void vertical(Canvas c,float x,float y1,float y2,int color,double z){if(y2<y1){float v=y1;y1=y2;y2=v;}corners(c,x,y1+1,x+1,y2,color,z);}
    static void outline(Canvas c,float x,float y,float w,float h,float r,int color,double z){
        arc(c,x+w-r+1,y+h-r+1,r,r-1,0,color,z);arc(c,x+r-1,y+h-r+1,r,r-1,1,color,z);
        arc(c,x+r-1,y+r-1,r,r-1,2,color,z);arc(c,x+w-r+1,y+r-1,r,r-1,3,color,z);
        horizontal(c,x+r-1,x+w-r,y+h,color,z);horizontal(c,x+r-1,x+w-r,y-1,color,z);
        vertical(c,x-1,y+r-2,y+h-r+1,color,z);vertical(c,x+w,y+r-2,y+h-r+1,color,z);
    }
}
