package dev.lunarmodules.modules.minimap;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;
import static dev.lunarmodules.modules.minimap.MapDrawing.*;

/** C_02050/66/84/87 default widget paths used by C_02143, including C_02036's 125ms colors. */
final class FullViewWidgets {
    private final LongSupplier clock;
    private final ColorTransition[] outlines=new ColorTransition[3],fills=new ColorTransition[3];
    private final Map<String,ColorTransition> menuHover=new LinkedHashMap<>();
    private float menuX,menuY;
    FullViewWidgets(LongSupplier clock){
        this.clock=Objects.requireNonNull(clock);
        for(int i=0;i<3;i++){
            outlines[i]=new ColorTransition(1076176165,1076176165);
            fills[i]=new ColorTransition(553648127,i==2?1174405119:1358954495);
        }
    }
    static float round(float value,float grid){return Math.round(value*grid)/grid;}
    static boolean contains(FullView.Rectangle r,float x,float y){return x>r.x()&&x<r.x()+r.width()&&y>r.y()&&y<r.y()+r.height();}
    static void background(Canvas c,FullView.Rectangle r,float radius,int outline,int fill,double z){
        radius++;
        MapGuiGeometry.fill(c,r.x(),r.y(),r.width(),r.height(),radius,fill,true,true,true,true,z);
        MapGuiGeometry.outline(c,r.x(),r.y(),r.width(),r.height(),radius-1,outline,z);
        MapGuiGeometry.outline(c,r.x()+1,r.y()+1,r.width()-2,r.height()-2,radius-2.25f,553648127,z);
    }
    void controls(Canvas c,FullView.Controls controls,FullView.GuiFonts fonts,Minimap.Translation translation,
                  float mouseX,float mouseY,boolean pointerAvailable,float grid,double z){
        FullView.Rectangle[] rectangles={controls.maximize(),controls.back(),controls.addWaypoint()};
        String[] textures={controls.maximizeTexture(),controls.backTexture()};
        for(int i=0;i<3;i++){
            FullView.Rectangle r=rectangles[i];boolean hover=pointerAvailable&&contains(r,mouseX,mouseY);
            background(c,r,4,outlines[i].color(hover),fills[i].color(hover),z);
            // C_02028.m_09421's tooltip frame has no text in these three default widgets.
            c.push();try{c.translate(0,0,10);}finally{c.pop();}
            if(i<2)texture(c,textures[i],round(r.x()+r.width()/2-4,grid),round(r.y()+r.height()/2-4,grid),8,8,0,0,1,1,-1711276033,z);
            else{
                String text=translation.translate("addWaypoint").toUpperCase().replace(""," ").trim();
                float x=r.x()+r.width()/2-fonts.width("m_13895",text)/2,y=r.y()+r.height()/2-fonts.height("m_13895");
                fonts.draw(c,"m_13895",text,x+1,y+1,536870912,false);
                fonts.draw(c,"m_13895",text,x,y,-4275267,false);
            }
        }
    }
    void openMenu(float x,float y,Iterable<String> keys,float grid){
        menuX=round(x+2,grid);menuY=round(y,grid);menuHover.clear();
        for(String key:keys)menuHover.put(key,new ColorTransition(0,1157627904));
    }
    private FullView.Rectangle menuRow(int row,float grid){return new FullView.Rectangle(round(menuX+1,grid),round(menuY+4+row*10,grid),98,10);}
    void menu(Canvas c,Map<String,Runnable> entries,FullView.GuiFonts fonts,Minimap.Translation translation,
              float mouseX,float mouseY,boolean pointerAvailable,float grid,double z){
        if(entries.isEmpty())return;
        background(c,new FullView.Rectangle(menuX,menuY,100,entries.size()*10+8),6,1076176165,-820175587,z);
        int index=0;
        for(String key:entries.keySet()){
            FullView.Rectangle r=menuRow(index++,grid);boolean hover=pointerAvailable&&contains(r,mouseX,mouseY);
            ColorTransition color=menuHover.get(key);if(color==null)throw new IllegalStateException("Context menu was not initialized");
            rectangle(c,Pipeline.F00737,r.x(),r.y(),r.width(),r.height(),color.color(hover));
            String text=translation.translate(translation.translate(key));float y=r.y()+r.height()/2-fonts.height("m_13892");
            fonts.draw(c,"m_13901",text,r.x()+5,y,536870912,false);
            fonts.draw(c,"m_13901",text,r.x()+4,y-1,-538778910,false);
            if(hover){
                float w=fonts.width("m_13892",text);
                background(c,new FullView.Rectangle(mouseX+8,mouseY+6,w+10,14),4,1076176165,-1879048192,z);
                fonts.draw(c,"m_13892",text,mouseX+12.5f,mouseY+9,-1,false);
            }
        }
    }
    boolean menuClick(Map<String,Runnable> entries,float x,float y,float grid){
        int index=0;for(Runnable action:entries.values())if(contains(menuRow(index++,grid),x,y)){action.run();return true;}return false;
    }
    /** Reversal starts the full original endpoint-to-endpoint transition; it does not retarget from the current color. */
    private final class ColorTransition {
        final int first,second;boolean selected;long start;
        ColorTransition(int first,int second){this.first=first;this.second=second;}
        int color(boolean value){
            if(value!=selected){selected=value;start=clock.getAsLong();}
            long remaining=start+125L-clock.getAsLong();
            if(start==0||remaining<=0)return value?second:first;
            float t=(float)(125L-remaining)/125.0f;int from=selected?first:second,to=selected?second:first,result=0;
            for(int shift=0;shift<32;shift+=8){int channel=(int)Math.abs(t*(to>>shift&255)+(1-t)*(from>>shift&255));result|=(channel&255)<<shift;}
            return result;
        }
    }
}
