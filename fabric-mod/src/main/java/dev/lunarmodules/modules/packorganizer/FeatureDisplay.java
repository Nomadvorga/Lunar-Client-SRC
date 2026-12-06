package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.function.Supplier;

/** C_04289: supplied texture identities, independent seen/lastModified state,
 * and the original text fallback (it does not paint the supplied textures). */
public final class FeatureDisplay implements ProfileLifecycle.Component {
    public interface Canvas {
        float width(String text);
        void text(String text,float x,float y,int argb,boolean shadow);
    }
    private final Object smallTexture,largeTexture;
    private final Supplier<String> thumbnail;
    private boolean seen;
    private long lastModified;
    public FeatureDisplay(Object smallTexture,Object largeTexture,Supplier<String> thumbnail,boolean seen,long lastModified){
        if(thumbnail==null)throw new NullPointerException("thumbnailSupplier is marked non-null but is null");
        this.smallTexture=smallTexture;this.largeTexture=largeTexture;this.thumbnail=thumbnail;this.seen=seen;this.lastModified=lastModified;
    }
    public Object smallTexture(){return smallTexture;}
    public Object largeTexture(){return largeTexture;}
    public boolean seen(){return seen;}
    public void seen(boolean value){seen=value;}
    public long lastModified(){return lastModified;}
    public void lastModified(long value){lastModified=value;}
    public int priority(){return 1000;}
    public void render(Canvas canvas,float x,float y,float width,float height,float ignoredOne,float ignoredTwo,boolean ignoredThree){
        String text=thumbnail.get();float advance=canvas.width(text);
        float textX=x+width/2.0f-advance/2.0f;
        canvas.text(text,textX,y+height/2.0f,-1,true);
    }
    public void load(Map<String,?> input){
        if(input.containsKey("seen"))seen=ProfileValues.booleanValue(input.get("seen"));
        if(input.containsKey("lastModified"))lastModified=ProfileValues.longValue(input.get("lastModified"));
    }
    public void save(Map<String,Object> output){if(seen)output.put("seen",true);if(lastModified!=0L)output.put("lastModified",lastModified);}
}
