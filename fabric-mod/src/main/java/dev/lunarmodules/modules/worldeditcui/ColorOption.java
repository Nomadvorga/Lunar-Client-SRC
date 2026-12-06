package dev.lunarmodules.modules.worldeditcui;

import java.awt.Color;
import java.util.*;
import java.util.function.LongSupplier;
import dev.lunarmodules.core.ChromaColor;

/** C_02748 color state and persistence, with source nanosecond/replay clock supplied explicitly. */
public final class ColorOption {
    public final int defaultValue;
    public int value;
    public boolean chroma;
    public int chromaSpeed=40;
    public ChromaColor.Type chromaType=ChromaColor.Type.WAVE;
    private int synchronizedValue;
    private float red,green,blue,alpha;
    public ColorOption(int value){this.defaultValue=this.value=value;}
    public record Context(int scaledWidth,int scaledHeight,LongSupplier sourceNanos) {public Context{Objects.requireNonNull(sourceNanos);}}
    public int at(float position,Context context) {
        if(!chroma)return value;
        Objects.requireNonNull(context,"animated color viewport/clock");
        sync();float[] hsb=Color.RGBtoHSB((int)(red*255f),(int)(green*255f),(int)(blue*255f),null);
        return new ChromaColor(chromaType,chromaSpeed,alpha,hsb[1],hsb[2],context.scaledWidth,context.scaledHeight,context.sourceNanos).at(position);
    }
    private void sync(){if(synchronizedValue!=value){red=(value>>16&255)/255f;green=(value>>8&255)/255f;blue=(value&255)/255f;alpha=(value>>>24)/255f;synchronizedValue=value;}}
    public void rgba(float r,float g,float b,float a){red=r;green=g;blue=b;alpha=a;value=((int)(a*255f+.5f)&255)<<24|((int)(r*255f+.5f)&255)<<16|((int)(g*255f+.5f)&255)<<8|((int)(b*255f+.5f)&255);synchronizedValue=value;}
    public void randomize(java.util.random.RandomGenerator random){sync();float r=random.nextFloat(),b=random.nextFloat(),g=random.nextFloat();rgba(r,g,b,alpha);}
    public void copy(ColorOption color){value=color.value;chroma=color.chroma;chromaSpeed=color.chromaSpeed;chromaType=color.chromaType;synchronizedValue=~value;sync();}
    /** Module-specific UI color payload; generic option labels/visibility are coordinator UI metadata. */
    public Map<String,Object> ui(){sync();float[] hsb=Color.RGBtoHSB((int)(red*255f),(int)(green*255f),(int)(blue*255f),null);return Json.map("value","#"+String.format("%08x",value<<8|value>>>24),"hex",String.format("%08x",value),"hue",hsb[0],"saturation",hsb[1],"brightness",hsb[2],"alpha",alpha,"chroma",Json.map("chroma",chroma,"chromaSpeed",chromaSpeed,"chromaType",chromaType.name()));}
    public Map<String,Object> save(){var out=Json.map();if(value!=defaultValue)out.put("value",value);if(chroma)out.put("chroma",true);if(chromaSpeed!=40)out.put("chromaSpeed",chromaSpeed);if(chromaType!=ChromaColor.Type.WAVE)out.put("chromaType",chromaType.name().toLowerCase(Locale.ROOT));return out;}
    public void load(Object input) {
        if(input instanceof Map<?,?>) {
            var map=Json.object(input);if(map.get("value")!=null)value=decode(map.get("value"));
            chroma=map.get("chroma")!=null&&Json.bool(map.get("chroma"));
            chromaSpeed=map.get("chromaSpeed")==null?40:(int)Json.number(map.get("chromaSpeed"));
            if(chromaSpeed<1||chromaSpeed>100)chromaSpeed=40;
            chromaType=map.get("chromaType")==null?ChromaColor.Type.WAVE:ChromaColor.Type.valueOf(Json.text(map.get("chromaType")).toUpperCase(Locale.ROOT));
        } else value=decode(input);
    }
    private static int decode(Object input){if(input instanceof Number n)return n.intValue();return Integer.decode(Json.text(input));}
}
