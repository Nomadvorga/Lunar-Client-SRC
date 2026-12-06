package dev.lunarmodules.modules.packdisplay;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;

/** Source C_02748 / C_02046 painting policies used by the two composite pack HUDs. */
final class PackPainter {
    private PackPainter() {}
    static int color(HudColor effect, int fallback, float position) { return effect == null ? fallback : effect.at(position); }
    static int textAlpha(int color) { return (color >>> 24) < 4 ? (color & 0xffffff) | 0x04000000 : color; }

    static void text(PackDisplayModule.Canvas canvas, String text, float x, float y, int base,
                     HudColor effect, HudSettings hud, boolean brackets) {
        boolean animated = effect != null && effect.animated();
        if (!brackets && !animated) {
            canvas.legacyText(text,x,y,textAlpha(color(effect,base,x+y)),hud.textShadow);
            return;
        }
        if (brackets && effect != null && effect == hud.bracketColorEffect) {
            canvas.legacyText(text,x,y,textAlpha(effect.at(x+y)),hud.textShadow);
            return;
        }
        String plain = text.replaceAll("(?i)§[0-9A-FK-OR]", "");
        float cursor = x;
        for (int i = 0; i < plain.length(); i++) {
            boolean bracket = brackets && (i == 0 || i == plain.length() - 1);
            String segment;
            if (brackets && !bracket && !animated) {
                segment = text.substring(1,text.length()-1);
                i += plain.length()-3;
            } else segment = String.valueOf(plain.charAt(i));
            int color = bracket ? color(hud.bracketColorEffect,hud.bracketColor,cursor+y) : color(effect,base,cursor+y);
            cursor = canvas.legacyText(segment,cursor,y,textAlpha(color),hud.textShadow);
            if (hud.textShadow) cursor--;
        }
    }

    static void background(HudCanvas canvas, float x, float y, float width, float height, HudSettings hud) {
        // m_12801 passes width instead of height to its second sample endpoint.
        int left = color(hud.backgroundColorEffect,hud.backgroundColor,x+width+y);
        int right = color(hud.backgroundColorEffect,hud.backgroundColor,x+y+width);
        canvas.gradient(x,y,width,height,left,right,right,left);
        if (!hud.border) return;
        float thickness = hud.borderThickness * 2.0f;
        HudColor effect = hud.borderColorEffect;
        if (effect == null || !effect.animated()) {
            int color = color(effect,hud.borderColor,0);
            canvas.fill(x-thickness,y-thickness,width+thickness*2,thickness,color);
            canvas.fill(x-thickness,y+height,width+thickness*2,thickness,color);
            canvas.fill(x-thickness,y,thickness,height,color);
            canvas.fill(x+width,y,thickness,height,color);
            return;
        }
        float b = hud.borderThickness;
        // m_12807 stores these bounds before m_12803 adds the sample pairs.
        // Preserve the float association, including fractional mover coordinates.
        float x0 = x-b, y0 = y-b;
        float x1 = x+width+b, y1 = y+height+b;
        int tl = effect.at(x0+y1);
        int tr = effect.at(x1+y1);
        int br = effect.at(x1+y0);
        int bl = effect.at(x0+y0);
        quad(canvas,x-thickness,y-thickness,width+2*thickness,thickness,x,y,width,height,tl,tr,br,bl);
        quad(canvas,x-thickness,y+height,width+2*thickness,thickness,x,y,width,height,tl,tr,br,bl);
        quad(canvas,x-thickness,y,thickness,height,x,y,width,height,tl,tr,br,bl);
        quad(canvas,x+width,y,thickness,height,x,y,width,height,tl,tr,br,bl);
    }
    private static void quad(HudCanvas canvas,float x,float y,float w,float h,float ox,float oy,float bw,float bh,
                             int tl,int tr,int br,int bl) {
        canvas.gradient(x,y,w,h,bilinear(tl,tr,br,bl,(x-ox)/bw,(y-oy)/bh),
                bilinear(tl,tr,br,bl,(x+w-ox)/bw,(y-oy)/bh),
                bilinear(tl,tr,br,bl,(x+w-ox)/bw,(y+h-oy)/bh),
                bilinear(tl,tr,br,bl,(x-ox)/bw,(y+h-oy)/bh));
    }
    private static int bilinear(int tl,int tr,int br,int bl,float x,float y) {
        return lerp(lerp(tl,tr,x),lerp(bl,br,x),y);
    }
    private static int lerp(int start,int end,float amount) {
        int result=0;
        for(int shift=0;shift<32;shift+=8) {
            float a=(start>>>shift&255)*0.003921569f, b=(end>>>shift&255)*0.003921569f;
            float value=amount>=1?b:amount<=0?a:a+(b-a)*amount;
            result|=((int)(value*255.0f+0.5f)&255)<<shift;
        }
        return result;
    }
}
