package dev.lunarmodules.modules.packorganizer;

/** Used C_02046 scale policy and C_04817 resolution arithmetic. Native code
 * supplies display/settings/screen observations, not a chosen scale. */
public final class SettingScale {
    public enum Mode { AUTO, OFF, MODS, ALL }
    public enum Screen { NONE, MOD_MENU, SCALE_AWARE, OTHER }
    public record Settings(Mode mode,boolean highDpi) { }
    public interface Source {
        Resolution resolution();
        boolean clientPresent();
        boolean managerPresent();
        Settings settings();
        boolean clientReady();
        boolean highDpiDisabled();
        int version();
        boolean displayAvailable();
        int displayHeight();
        int logicalHeight();
        Screen screen();
    }
    public record Resolution(int width,int height,int scaledWidth,int scaledHeight,
                             double exactWidth,double exactHeight,int factor) { }
    private SettingScale(){ }
    public static double displayScale(Source source){
        return source.displayAvailable()&&source.displayHeight()>0&&source.logicalHeight()>0
            ?Math.max(1,source.displayHeight()/source.logicalHeight()):1.0;
    }
    public static boolean highDpi(Source source){
        return !source.highDpiDisabled()&&source.version()>5&&source.clientPresent()&&source.managerPresent()
            ?source.settings().highDpi():false;
    }
    public static float baseScale(Source source){
        if(source.resolution()==null)return 1.0f;
        float size=2.0f;
        if(source.clientReady()&&source.settings().mode()==Mode.AUTO&&source.resolution().factor()>4)size=4.0f;
        float dpi=highDpi(source)?(float)displayScale(source):1.0f;
        return size/(int)(source.resolution().factor()/dpi);
    }
    public static float scale(Source source){
        if(source.clientPresent()&&source.managerPresent()){
            Settings settings=source.settings();
            if(settings!=null){
                Mode mode=settings.mode();
                if(mode==Mode.ALL)return 1.0f;
                if(mode==Mode.MODS&&(source.screen()==Screen.NONE||source.screen()==Screen.MOD_MENU
                    ||source.version()>=7&&source.screen()==Screen.SCALE_AWARE))return 1.0f;
            }
        }
        return baseScale(source);
    }
    public static int pixelRatio(Source source){
        return source.resolution()==null?2:(int)(source.resolution().factor()*scale(source));
    }
    public static Resolution resolution(int width,int height,boolean unicode,int requestedScale,Source source){
        int scaledWidth=(int)(width/(highDpi(source)?displayScale(source):1.0));
        int scaledHeight=(int)(height/(highDpi(source)?displayScale(source):1.0));
        int factor=1,limit=requestedScale==0?1000:requestedScale;
        while(factor<limit&&scaledWidth/(factor+1)>=320&&scaledHeight/(factor+1)>=240)factor++;
        if(unicode&&factor%2!=0){if(source.version()>=6)factor++;else if(factor!=1)factor--;}
        if(highDpi(source)){factor=(int)(factor*displayScale(source));scaledWidth=width;scaledHeight=height;}
        double exactWidth=(double)scaledWidth/factor,exactHeight=(double)scaledHeight/factor;
        return new Resolution(width,height,ceil(exactWidth),ceil(exactHeight),exactWidth,exactHeight,factor);
    }
    private static int ceil(double value){int truncated=(int)value;return value>truncated?truncated+1:truncated;}
}
