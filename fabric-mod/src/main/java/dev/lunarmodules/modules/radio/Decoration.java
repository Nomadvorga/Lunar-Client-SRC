package dev.lunarmodules.modules.radio;
import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.HudColor;
/** C_02748.m_12801 and C_02046.m_09606/7, including extrapolated corner colors. */
final class Decoration {
    private Decoration(){}
    static void background(HudCanvas c,float x,float y,float w,float h,HudColor color){int a=color.at((x+w)+y),b=color.at(x+(y+w));c.gradient(x,y,w,h,a,b,b,a);}
    static void border(HudCanvas c,float x,float y,float w,float h,float thickness,HudColor color){float t=thickness*2.0f;int[] colors=color.animated()?new int[]{color.at((x-thickness)+(y+h+thickness)),color.at((x+w+thickness)+(y+h+thickness)),color.at((x+w+thickness)+(y-thickness)),color.at((x-thickness)+(y-thickness))}:new int[]{color.at(0)};quad(c,x,y,w,h,colors,x-t,y-t,x+w+t,y);quad(c,x,y,w,h,colors,x-t,y+h,x+w+t,y+h+t);quad(c,x,y,w,h,colors,x-t,y,x,y+h);quad(c,x,y,w,h,colors,x+w,y,x+w+t,y+h);}
    private static void quad(HudCanvas c,float x,float y,float w,float h,int[] colors,float x0,float y0,float x1,float y1){c.gradient(x0,y0,x1-x0,y1-y0,sample(x,y,w,h,colors,x0,y0),sample(x,y,w,h,colors,x1,y0),sample(x,y,w,h,colors,x1,y1),sample(x,y,w,h,colors,x0,y1));}
    private static int sample(float x,float y,float w,float h,int[] colors,float px,float py){if(colors.length==1)return colors[0];float a=(px-x)/w,b=(py-y)/h;return mix(mix(colors[0],colors[1],a),mix(colors[3],colors[2],a),b);}
    private static int mix(int a,int b,float t){int result=0;for(int shift:new int[]{16,8,0,24}){float x=(a>>shift&255)*.003921569f,z=(b>>shift&255)*.003921569f;int value=(int)((x+(z-x)*t)*255.0f+.5f);result|=(value&255)<<shift;}return result;}
}
