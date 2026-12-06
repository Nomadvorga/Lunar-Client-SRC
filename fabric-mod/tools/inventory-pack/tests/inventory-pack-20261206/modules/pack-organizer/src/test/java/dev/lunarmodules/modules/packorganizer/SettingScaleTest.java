package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class SettingScaleTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    static final class Source implements SettingScale.Source {
        SettingScale.Resolution resolution;boolean client=true,manager=true,ready=true,disabled,highDpi,display=true;int version=7,displayHeight=2160,logicalHeight=1080;
        SettingScale.Mode mode=SettingScale.Mode.OFF;SettingScale.Screen screen=SettingScale.Screen.OTHER;
        public SettingScale.Resolution resolution(){return resolution;}public boolean clientPresent(){return client;}public boolean managerPresent(){return manager;}
        public SettingScale.Settings settings(){return new SettingScale.Settings(mode,highDpi);}public boolean clientReady(){return ready;}
        public boolean highDpiDisabled(){return disabled;}public int version(){return version;}public boolean displayAvailable(){return display;}public int displayHeight(){return displayHeight;}public int logicalHeight(){return logicalHeight;}public SettingScale.Screen screen(){return screen;}
    }
    public static void main(String[] args){
        Source source=new Source();eq(SettingScale.pixelRatio(source),2,"no resolution default ratio");eq(SettingScale.baseScale(source),1.0f,"no resolution base");
        source.resolution=SettingScale.resolution(1920,1080,false,0,source);eq(source.resolution.factor(),4,"vanilla auto factor constrained by height");eq(source.resolution.scaledWidth(),480,"scaled width");eq(source.resolution.scaledHeight(),270,"scaled height");eq(SettingScale.pixelRatio(source),2,"fixed lunar baseline");
        source.resolution=SettingScale.resolution(3840,2160,false,0,source);eq(source.resolution.factor(),9,"large auto factor");source.mode=SettingScale.Mode.AUTO;eq(SettingScale.pixelRatio(source),4,"AUTO caps baseline at four above factor four");source.ready=false;eq(SettingScale.pixelRatio(source),2,"AUTO client readiness gate");source.ready=true;
        for(SettingScale.Mode mode:SettingScale.Mode.values())for(SettingScale.Screen screen:SettingScale.Screen.values())for(int version:new int[]{5,6,7}){
            source.mode=mode;source.screen=screen;source.version=version;
            int expected=mode==SettingScale.Mode.ALL||mode==SettingScale.Mode.MODS&&(screen==SettingScale.Screen.NONE||screen==SettingScale.Screen.MOD_MENU||version>=7&&screen==SettingScale.Screen.SCALE_AWARE)?9:mode==SettingScale.Mode.AUTO?4:2;
            eq(SettingScale.pixelRatio(source),expected,"mode/screen/version "+mode+"/"+screen+"/"+version);
        }
        source.mode=SettingScale.Mode.OFF;source.version=7;source.highDpi=true;source.resolution=SettingScale.resolution(1921,1081,false,0,source);
        eq(source.resolution.factor(),4,"DPI multiplies computed factor");eq(source.resolution.scaledWidth(),481,"ceil exact width");eq(source.resolution.exactHeight(),270.25,"exact fractional height");eq(SettingScale.pixelRatio(source),4,"DPI affects local denominator");
        source.highDpi=false;source.version=5;eq(SettingScale.resolution(320,240,true,1,source).factor(),1,"legacy unicode keeps one");eq(SettingScale.resolution(1280,960,true,3,source).factor(),2,"legacy unicode decrements odd scale");source.version=6;eq(SettingScale.resolution(320,240,true,1,source).factor(),2,"modern unicode increments even beyond display minimum");eq(SettingScale.resolution(1280,960,true,3,source).factor(),4,"modern unicode increments requested odd scale");
        for(boolean client:List.of(false,true))for(boolean manager:List.of(false,true))for(boolean disabled:List.of(false,true))for(int version:new int[]{5,6}){
            source.client=client;source.manager=manager;source.disabled=disabled;source.version=version;source.highDpi=true;
            eq(SettingScale.highDpi(source),client&&manager&&!disabled&&version>5,"high DPI raw gates");
        }
        source.client=source.manager=true;source.disabled=false;source.version=7;source.highDpi=false;source.mode=SettingScale.Mode.OFF;
        source.resolution=new SettingScale.Resolution(1,1,1,1,1,1,0);eq(SettingScale.baseScale(source),Float.POSITIVE_INFINITY,"zero denominator remains source infinity");eq(SettingScale.pixelRatio(source),0,"zero times infinity casts NaN to zero");
        source.displayHeight=1619;eq(SettingScale.displayScale(source),1.0,"DPI uses integer height division");source.displayHeight=2161;eq(SettingScale.displayScale(source),2.0,"DPI truncates fractional ratio");source.logicalHeight=0;eq(SettingScale.displayScale(source),1.0,"invalid logical height fallback");source.logicalHeight=1080;source.displayHeight=-1;eq(SettingScale.displayScale(source),1.0,"invalid display height fallback");source.displayHeight=2160;source.display=false;eq(SettingScale.displayScale(source),1.0,"no native display fallback");
        System.out.println("SettingScaleTest: "+checks+" checks");
    }
}
