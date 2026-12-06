package dev.lunarmodules.modules.markers;

import dev.lunarmodules.modules.markers.Markers.*;

/** C_02282 WebOSR input/callback policy; native browser itself is an external service. */
public final class MarkerWheel {
    public static final String ROUTE="/marker_wheel";
    public static final boolean OPTION_10261=true,OPTION_10262=false;
    private Object releasedKey;
    @FunctionalInterface public interface Screen {void close();}

    /** Pass stable bridge key tokens: original comparisons are reference identity. */
    public void input(Object key,Object configuredKey,boolean wheelActive,int action,Screen screen){
        releasedKey=null;
        if(wheelActive&&configuredKey==key&&action==0){releasedKey=key;screen.close();}
    }
    /** CallbackJS("mark"): close first; force or matching last release places the marker. */
    public boolean mark(Flag flag,Boolean force,Object configuredKey,Markers module,Session session,
                        MarkerRaycast.World world,Effects effects,Translation translation,Screen screen){
        if(flag==null||session==null||!session.worldPresent())return false;
        screen.close();
        if(force||releasedKey==configuredKey){
            boolean placed=module.place(flag,session,world,effects,translation);
            releasedKey=null;
            return placed;
        }
        return false;
    }
}
