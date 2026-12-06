package dev.lunarmodules.modules.togglesneak;

import dev.lunarmodules.core.ChromaColor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudSettings;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.LongSupplier;

/** Source C_04309/C_04338 options, separate from position and child-specific options. */
public final class HudConfiguration {
    public record ColorOption(int value, boolean chroma, int chromaSpeed, ChromaColor.Type chromaType) {
        public ColorOption {
            if (chromaSpeed < 1 || chromaSpeed > 100) throw new IllegalArgumentException("chromaSpeed outside 1..100");
            Objects.requireNonNull(chromaType);
        }
        static ColorOption plain(int color) { return new ColorOption(color, false, 40, ChromaColor.Type.WAVE); }
    }
    public record UiOption(String id, String parent, boolean hidden) {}
    private final HudSettings hud;
    private final Map<String,ColorOption> colors = new LinkedHashMap<>();
    private final Map<String,Integer> defaultColors = Map.of("textColor",-1,"bracketColor",-1,
            "backgroundColor",1862270976,"borderColor",-1627389952);
    private float rawScale=1.0F, scaleNormalization=1.0F;
    private float scaledWidth,scaledHeight;
    private LongSupplier sourceNanos;
    private List<String> loadErrors=List.of();

    HudConfiguration(HudSettings hud) {
        this.hud=hud;
        defaultColors.forEach((id,color)->colors.put(id,ColorOption.plain(color)));
    }
    public float rawScale() { return rawScale; }
    public List<String> loadErrors() { return loadErrors; }
    /** C_04336.m_21893 is version/UI policy, supplied by the actual adapter. */
    public void setScaleNormalization(float normalization) {
        if (!(normalization>0) || !Float.isFinite(normalization)) throw new IllegalArgumentException("Positive source scale normalization required");
        scaleNormalization=normalization; hud.scale=rawScale/normalization;
    }
    public void setScaleOption(float value) {
        rawScale=Math.max(0.25F,Math.min(5.0F,value)); hud.scale=rawScale/scaleNormalization;
    }
    /** Source nanosecond provider must implement the real replay-time policy of C_04834.m_26247. */
    public void colorContext(float width,float height,LongSupplier nanos) {
        scaledWidth=width;scaledHeight=height;sourceNanos=Objects.requireNonNull(nanos);
    }
    public ColorOption color(String id) { return Objects.requireNonNull(colors.get(id),"Unknown color option "+id); }
    public void setColor(String id,ColorOption option) {
        if(!colors.containsKey(id))throw new IllegalArgumentException("Unknown color option "+id);
        colors.put(id,Objects.requireNonNull(option));
        HudColor effect=option.chroma()?new HudColor(){
            @Override public boolean animated(){return true;}
            @Override public int at(float point){
                if(sourceNanos==null)throw new IllegalStateException("Chroma requires source/replay nanos and scaled resolution");
                float r=(option.value()>>>16&255)/255.0F,g=(option.value()>>>8&255)/255.0F,b=(option.value()&255)/255.0F;
                float[] hsb=Color.RGBtoHSB((int)(r*255.0F),(int)(g*255.0F),(int)(b*255.0F),null);
                return new ChromaColor(option.chromaType(),option.chromaSpeed(),(option.value()>>>24&255)/255.0F,
                        hsb[1],hsb[2],scaledWidth,scaledHeight,sourceNanos).at(point);
            }
        }:null;
        switch(id){
            case "textColor"->{hud.textColor=option.value();hud.textColorEffect=effect;}
            case "bracketColor"->{hud.bracketColor=option.value();hud.bracketColorEffect=effect;}
            case "backgroundColor"->{hud.backgroundColor=option.value();hud.backgroundColorEffect=effect;}
            case "borderColor"->{hud.borderColor=option.value();hud.borderColorEffect=effect;}
            default->throw new IllegalArgumentException(id);
        }
    }
    public List<UiOption> uiOptions(){
        boolean bg=hud.background;
        // m_24276(null) returns ANY for a function: UI still shows the checkbox even
        // though the non-null render text resolves the function and ignores that value.
        return List.of(new UiOption("scale",null,false),new UiOption("textShadow",null,false),
                new UiOption("brackets",null,bg),new UiOption("background",null,false),
                new UiOption("staticBackgroundWidth","background",!bg),
                new UiOption("staticBackgroundHeight","background",!bg),
                new UiOption("backgroundWidth","background",!bg||!hud.staticBackgroundWidth),
                new UiOption("backgroundHeight","background",!bg||!hud.staticBackgroundHeight),
                new UiOption("border","background",!bg),new UiOption("borderThickness","border",!bg||!hud.border),
                new UiOption("textColor",null,false),new UiOption("bracketColor",null,!hud.brackets),
                new UiOption("backgroundColor",null,!bg),new UiOption("borderColor",null,!hud.border));
    }
    public Map<String,Object> saveOptions(){
        Map<String,Object> m=new LinkedHashMap<>();
        put(m,"scale",rawScale,1.0F);put(m,"background",hud.background,false);put(m,"brackets",hud.brackets,true);
        put(m,"staticBackgroundWidth",hud.staticBackgroundWidth,true);put(m,"staticBackgroundHeight",hud.staticBackgroundHeight,true);
        put(m,"backgroundWidth",hud.backgroundWidth,56);put(m,"backgroundHeight",hud.backgroundHeight,18);
        put(m,"border",hud.border,false);put(m,"textShadow",hud.textShadow,true);put(m,"borderThickness",hud.borderThickness,0.5F);
        colors.forEach((id,c)->{
            Map<String,Object> color=new LinkedHashMap<>();
            put(color,"value",c.value(),defaultColors.get(id));put(color,"chroma",c.chroma(),false);
            put(color,"chromaSpeed",c.chromaSpeed(),40);put(color,"chromaType",c.chromaType().name().toLowerCase(java.util.Locale.ROOT),"wave");
            if(!color.isEmpty())m.put(id,color);
        });
        return m;
    }
    public void loadOptions(Map<String,?> m){
        OptionLoad load=new OptionLoad();
        setScaleOption(load.read(m,"scale",1.0F,rawScale,v->OptionLoad.decimal(v,0.25F,5.0F)));
        hud.background=load.read(m,"background",false,hud.background,OptionLoad::bool);
        hud.brackets=load.read(m,"brackets",true,hud.brackets,OptionLoad::bool);
        hud.staticBackgroundWidth=load.read(m,"staticBackgroundWidth",true,hud.staticBackgroundWidth,OptionLoad::bool);
        hud.staticBackgroundHeight=load.read(m,"staticBackgroundHeight",true,hud.staticBackgroundHeight,OptionLoad::bool);
        int width=load.read(m,"backgroundWidth",56,hud.backgroundWidth,v->OptionLoad.integer(v,50,80));
        int height=load.read(m,"backgroundHeight",18,hud.backgroundHeight,v->OptionLoad.integer(v,10,22));
        if(hud.backgroundWidth!=width)hud.setBackgroundSize(width,hud.backgroundHeight);
        if(hud.backgroundHeight!=height)hud.setBackgroundSize(hud.backgroundWidth,height);
        hud.border=load.read(m,"border",false,hud.border,OptionLoad::bool);
        hud.textShadow=load.read(m,"textShadow",true,hud.textShadow,OptionLoad::bool);
        hud.borderThickness=load.read(m,"borderThickness",0.5F,hud.borderThickness,v->OptionLoad.decimal(v,0.5F,3.0F));
        defaultColors.forEach((id,def)->setColor(id,parseColor(m.get(id),def,colors.get(id),load)));
        loadErrors=load.errors();
    }
    public void resetOptions(){defaultColors.forEach((id,color)->setColor(id,ColorOption.plain(color)));loadOptions(Map.of());}
    private static ColorOption parseColor(Object v,int defaultValue,ColorOption old,OptionLoad load){
        if(v==null)return new ColorOption(defaultValue,old.chroma(),old.chromaSpeed(),old.chromaType());
        if(!(v instanceof Map<?,?> m)){
            int value=load.read(Map.of("value",v),"value",defaultValue,old.value(),OptionLoad::color);
            return new ColorOption(value,old.chroma(),old.chromaSpeed(),old.chromaType());
        }
        return new ColorOption(m.get("value")==null ? old.value() : load.read(m,"value",defaultValue,old.value(),OptionLoad::color),
                load.read(m,"chroma",false,old.chroma(),OptionLoad::bool),
                load.read(m,"chromaSpeed",40,old.chromaSpeed(),v2->OptionLoad.integer(v2,1,100)),
                load.read(m,"chromaType",ChromaColor.Type.WAVE,old.chromaType(),v2->{
                    if(v2 instanceof Number)return ChromaColor.Type.values()[OptionLoad.integer(v2,0,1)];
                    if("wave".equals(v2))return ChromaColor.Type.WAVE;
                    if("shift".equals(v2))return ChromaColor.Type.SHIFT;
                    throw new IllegalArgumentException("Unknown chromaType "+v2);
                }));
    }
    private static void put(Map<String,Object> m,String k,Object v,Object d){if(!v.equals(d))m.put(k,v);}
}
