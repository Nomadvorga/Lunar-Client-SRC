package dev.lunarmodules.modules.screenshot;

import java.util.*;
import java.util.function.LongSupplier;

/** C_03698 plus the iconless/titleless C_02130 base geometry used by its constructor. */
public final class UploadProgress {
    public interface Font {List<String> wrap(String text,float maxWidth);float width(String text);float draw(String text,float x,float y,int color);}
    public interface Canvas {
        default void roundedGradient(float x,float y,float w,float h,float radius,int first,int second,int background){PopupGeometry.background(this,x,y,w,h,radius,first,second,background);}
        default void fill(float x,float y,float width,float height,int argb){PopupGeometry.fill(this,x,y,width,height,argb);}
        default double sourceZ(){return 0.0;}
        /** Native C_00371.f_00737 pipeline, C_00356.BATCHED; no GPU substitute is installed. */
        default void triangles(List<PopupGeometry.Vertex> vertices){throw new UnsupportedOperationException("Native f_00737 triangle batch renderer is required");}
    }
    private final Font body,percent;private final LongSupplier clock;private final List<String> lines;private int progress;private long start,animationStart;private final float width,height;
    public UploadProgress(String message,Font source13894,Font source13892,LongSupplier clock){body=Objects.requireNonNull(source13894);percent=Objects.requireNonNull(source13892);this.clock=Objects.requireNonNull(clock);lines=List.copyOf(body.wrap(message,200.0F-6.0F-8.0F));float w=125.0F;for(String line:lines){float n=body.width(line)+6.0F+6.0F;if(n>w)w=n;}width=w;height=Math.max(20.0F,lines.size()*8+10)+14.0F;}
    public void setProgress(int progress){this.progress=progress;}public int progress(){return progress;}public float width(){return width;}public float height(){return height;}public long startedAt(){return start;}
    public long remaining(){if(progress<100)start=clock.getAsLong();return start+2500L-clock.getAsLong();}public long elapsed(){return clock.getAsLong()-start;}public boolean isDead(){return start!=0L&&elapsed()>=2500L;}
    /** Source's two 250ms animation starts are independent of image/upload work. */
    public float horizontalAnimation(){if(start==0L)start=clock.getAsLong();if(elapsed()<=250L&&animationStart==0L)animationStart=clock.getAsLong();else if(remaining()<=250L&&!animating()&&!isDead())animationStart=clock.getAsLong();if(animating())return remaining()<=250L?fraction()*(10.0F+width):10.0F+width-fraction()*(10.0F+width);return 0.0F;}
    private boolean animating(){return animationStart!=0L&&animationStart+250L-clock.getAsLong()>0L;}private float fraction(){if(animationStart==0L)return 0.0F;long left=animationStart+250L-clock.getAsLong();if(left<=0L)return 1.0F;float t=(float)(250L-left)/250.0F;return t<0.5?2.0F*t*t:-1.0F+(4.0F-2.0F*t)*t;}
    public void render(Canvas canvas,float x,float y){canvas.roundedGradient(x,y,width,height,4.0F,1076176165,553648127,-1358954496);int row=0;for(String line:lines){body.draw(line,x+6.0F,y+6.0F+row,-1);row+=8;}int value=Math.max(0,Math.min(100,progress));float barX=x+2.0F,barY=y+height-10.0F-2.0F,filled=(width-6.0F)*(value/100.0F);canvas.fill(barX,barY,width-4.0F,10.0F,1621271202);canvas.fill(barX+1.0F,barY+1.0F,filled,8.0F,-11561732);String label=value+"%";float center=barX+(width-4.0F)/2.0F;percent.draw(label,center-percent.width(label)/2.0F,barY+1.0F,-1);}
}
