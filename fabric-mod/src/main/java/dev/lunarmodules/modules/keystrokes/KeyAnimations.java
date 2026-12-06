package dev.lunarmodules.modules.keystrokes;

import dev.lunarmodules.api.HudCanvas;
import java.util.BitSet;
import java.util.random.RandomGenerator;

/** All nineteen original geometry implementations, including stateful Sand and skin UVs. */
public final class KeyAnimations {
    public enum Animation {
        FILL("Fill"), SMOOTH_FILL("Smooth Fill"), RIPPLE("Ripple"), COLLAPSE("Collapse"),
        ZIPPER("Zipper"), TRIANGULATE("Triangulate"), SPIRAL("Spiral"), SAND("Sand"),
        CIRCULAR_FILL("Circular Fill"), MULTI_SQUARE_FILL("Multi Square Fill"), HEAD_FILL("Head Fill"),
        CROSS_COLLAPSE("Cross Collapse"), CROSS_GROW("Cross Grow"), HORIZONTAL_COLLAPSE("Horizontal Collapse"),
        HORIZONTAL_GROW("Horizontal Grow"), VERTICAL_COLLAPSE("Vertical Collapse"), VERTICAL_GROW("Vertical Grow"),
        DIAGONAL_COLLAPSE("Diagonal Collapse"), DIAGONAL_GROW("Diagonal Grow");
        public final String id;
        Animation(String id) { this.id = id; }
    }
    public enum Timing {
        EASE("ease", .1f, 1), LINEAR("linear", 0, 1), EASE_IN("ease_in", 0, 1),
        EASE_OUT("ease_out", 0, 1), EASE_IN_OUT("ease_in_out", 0, 1);
        public final String id;
        private final float y1, y2;
        Timing(String id, float y1, float y2) { this.id=id; this.y1=y1; this.y2=y2; }
        // Original computes the cubic's Y at t directly; it does not invert the X curve.
        public float compute(float t) {
            double value = (1-t)*(1-t)*3*t*(double)y1 + (1-t)*3*t*t*(double)y2 + t*t*t;
            return KeyTimer.clamp((float)value,0,1);
        }
    }
    public interface RenderServices {
        void triangle(HudCanvas canvas, float x1, float y1, float x2, float y2, float x3, float y3, int argb);
        /** Original m_09621 round-rectangle geometry, not a square fallback. */
        void rounded(HudCanvas canvas, float x, float y, float width, float height, float radius, int argb);
        /** Actual current player skin, or null when the original player/skin is absent. */
        String skin();
        boolean showHat();
        void texture(HudCanvas canvas, String resource, float x, float y, float width, float height,
                     float minU, float minV, float maxU, float maxV);
    }
    private final Animation animation;
    private final BitSet sand = new BitSet(64);
    private long sandTime;
    private int sandCount;
    public KeyAnimations(Animation animation, long nowNanos) { this.animation=animation; sandTime=nowNanos; }
    public void render(HudCanvas c, RenderServices service, float w, float h, float t,
                       int color, long now, RandomGenerator random) {
        float a = w*t, b = h*t, dx=(w-a)/2, dy=(h-b)/2;
        switch (animation) {
            case FILL -> c.fill(dx,dy,a,b,color);
            case SMOOTH_FILL -> service.rounded(c,dx,dy,a,b,
                t > .5 ? Math.min(a,b)/2*(1-t)/.5f : Math.min(a,b)/2,color);
            case RIPPLE -> service.rounded(c,dx,dy,a,b,Math.min(a,b)/2,color);
            case COLLAPSE -> {
                c.fill(0,0,a/2,h,color); c.fill(w-a/2,0,a/2,h,color);
                c.fill(a/2,0,w-a,b/2,color); c.fill(a/2,h-b/2,w-a,b/2,color);
            }
            case HORIZONTAL_COLLAPSE -> { c.fill(0,0,a/2,h,color); c.fill(w-a/2,0,a/2,h,color); }
            case HORIZONTAL_GROW -> c.fill(dx,0,a,h,color);
            case VERTICAL_COLLAPSE -> { c.fill(0,0,w,b/2,color); c.fill(0,h-b/2,w,b/2,color); }
            case VERTICAL_GROW -> c.fill(0,dy,w,b,color);
            case CROSS_COLLAPSE -> {
                if (t == 1) c.fill(0,0,w,h,color);
                else {
                    c.fill(0,0,a/2,b/2,color); c.fill(w-a/2,0,a/2,b/2,color);
                    c.fill(0,h-b/2,a/2,b/2,color); c.fill(w-a/2,h-b/2,a/2,b/2,color);
                }
            }
            case CROSS_GROW -> {
                c.fill(dx,0,a,h,color);
                if (t != 1) { c.fill(0,dy,(w-a)/2,b,color); c.fill(w-(w-a)/2,dy,(w-a)/2,b,color); }
            }
            case MULTI_SQUARE_FILL -> {
                c.fill(0,0,w/2*t,h/2,color); c.fill(w/2,0,w/2,h/2*t,color);
                c.fill(w-w/2*t,h/2,w/2*t,h/2,color); c.fill(0,h-h/2*t,w/2,h/2*t,color);
            }
            case DIAGONAL_COLLAPSE -> {
                service.triangle(c,0,0,0,b,a,0,color); service.triangle(c,w,h-b,w-a,h,w,h,color);
            }
            case DIAGONAL_GROW -> {
                float x=(1-t)*w,y=(1-t)*h;
                service.triangle(c,x,0,w,h-y,w,0,color); service.triangle(c,0,h,w-x,h,0,y,color);
                if (t != 1) {
                    service.triangle(c,x,0,0,y,w,h-y,color); service.triangle(c,0,y,w-x,h,w,h-y,color);
                }
            }
            case CIRCULAR_FILL -> {
                service.triangle(c,w/2,h/2,clamp(w*t*4,0,w),0,0,0,color);
                if (t > .25f) service.triangle(c,w/2,h/2,w,clamp(h*(t-.25f)*4,0,h),w,0,color);
                if (t > .5f) service.triangle(c,w/2,h/2,w-clamp(w*(t-.5f)*4,0,w),h,w,h,color);
                if (t > .75f) service.triangle(c,w/2,h/2,0,h-clamp(h*(t-.75f)*4,0,h),0,h,color);
            }
            case TRIANGULATE -> {
                // The source deliberately uses .675, not .625, for the sixth wedge.
                float[] gates={-1,.125f,.25f,.375f,.5f,.675f,.75f,.875f};
                float[][] corners={{0,-h/2},{w/2,-h/2},{w/2,0},{w/2,h/2},
                    {0,h/2},{-w/2,h/2},{-w/2,0},{-w/2,-h/2}};
                for (int i=0;i<8;i++) if (t > gates[i]) {
                    float[] previous=corners[(i+7)%8], next=corners[i];
                    service.triangle(c,w/2,h/2,w/2+next[0],h/2+next[1],w/2+previous[0],h/2+previous[1],color);
                }
            }
            case HEAD_FILL -> {
                String skin=service.skin();
                if (skin != null) {
                    service.texture(c,skin,dx,dy,a,b,.125f,.125f,.25f,.25f);
                    if (service.showHat()) service.texture(c,skin,dx,dy,a,b,.625f,.125f,.75f,.25f);
                }
            }
            case ZIPPER -> zipper(c,w,h,t,color);
            case SPIRAL -> spiral(c,w,h,t,color);
            case SAND -> sand(c,w,h,color,now,random);
        }
    }
    private static float clamp(float value,float min,float max) { return KeyTimer.clamp(value,min,max); }
    private static void zipper(HudCanvas c,float w,float h,float t,int color) {
        boolean horizontal=w/1.5 > h;
        float remaining=horizontal?w:h,x=0,y=0;
        int strips=(int)(8f+(horizontal?w/h:h/w));
        float step=remaining/strips, unit=1f/strips;
        for(int i=0;i<strips;i++) {
            float progress=clamp(t/(unit*(i+1)),0,1);
            if(horizontal) {
                float thickness=h*progress/2;
                c.fill(x,y,Math.min(step,remaining),thickness,color);
                c.fill(x,h-thickness,Math.min(step,remaining),thickness,color); x+=step;
            } else {
                float thickness=w*progress/2;
                c.fill(x,y,thickness,Math.min(step,remaining),color);
                c.fill(w-thickness,y,thickness,Math.min(step,remaining),color); y+=step;
            }
            remaining-=step;
        }
    }
    private static void spiral(HudCanvas c,float w,float h,float t,int color) {
        float columns=5*Math.round(w/h),rows=5;
        float sx=w/columns,sy=h/rows;
        int cw=(int)columns,ch=(int)rows,total=cw*ch,remaining=(int)Math.ceil(total*t),initial=remaining,x=0,y=0;
        for(int side=0;remaining>0;side++) {
            int used=initial-remaining;
            switch(side%4) {
                case 0 -> {
                    float p=clamp((t-(float)used/total)/((float)cw/total),0,1);
                    c.fill(x*sx,y*sy,cw*p*sx,sy,color); y++;ch--;remaining-=cw;
                }
                case 1 -> {
                    float p=clamp((t-(float)used/total)/((float)ch/total),0,1);
                    c.fill((x+cw-1)*sx,y*sy,sx,ch*p*sy,color); cw--;remaining-=ch;
                }
                case 2 -> {
                    float p=clamp((t-(float)used/total)/((float)cw/total),0,1);
                    c.fill(x*sx,(y+ch-1)*sy,cw*p*sx,sy,color); ch--;remaining-=cw;
                }
                case 3 -> {
                    float p=clamp((t-(float)used/total)/((float)ch/total),0,1);
                    c.fill(x*sx,y*sy,sx,ch*p*sy,color); x++;cw--;remaining-=ch;
                }
            }
        }
    }
    private void sand(HudCanvas c,float w,float h,int color,long now,RandomGenerator random) {
        while(now-sandTime > 10000000L) {
            for(int x=0;x<8;x++) for(int y=0;y<8;y++) if(sand.get(y*8+x) && y != 0) {
                if(!sand.get((y-1)*8+x)) { sand.set((y-1)*8+x);sand.clear(y*8+x); }
                else if(x>0 && !sand.get((y-1)*8+x-1)) { sand.set((y-1)*8+x-1);sand.clear(y*8+x); }
                else if(x<7 && !sand.get((y-1)*8+x+1)) { sand.set((y-1)*8+x+1);sand.clear(y*8+x); }
            }
            if(sandCount<64) {
                int x=random.nextInt(2)+3;
                if(sand.get(56+x)) do { x=random.nextInt(8); } while(sand.get(56+x));
                sand.set(56+x);sandCount++;
            }
            sandTime+=10000000L;
        }
        // Original rotates 180 degrees around Z after scaling the 8x8 grid.
        for(int x=0;x<8;x++) for(int y=0;y<8;y++) if(sand.get(y*8+x))
            c.fill((7-x)*w/8,(7-y)*h/8,w/8,h/8,color);
    }
}
