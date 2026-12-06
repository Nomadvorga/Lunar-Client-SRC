package dev.lunarmodules.modules.weatherchanger;

import dev.lunarmodules.core.ChromaColor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public final class WeatherChangerTest {
    private static int checks;
    private static void check(boolean b,String m){checks++;if(!b)throw new AssertionError(m);}
    private static WeatherChanger.Settings options(WeatherChanger.Mode mode,float rain,boolean thunder){
        return new WeatherChanger.Settings(mode,rain,WeatherChanger.RainColor.defaults(),thunder,true,1.0F,128.0F,0.0F);
    }
    public static void main(String[] args)throws Exception{
        var f=new Properties();try(var in=Files.newInputStream(Path.of("evidence/fixtures.properties"))){f.load(in);}
        var w=new WeatherChanger();check(!w.enabled(),"source super(false)");check(w.settings().equals(WeatherChanger.Settings.defaults()),"defaults");
        check(w.settings().rainStrength()==Float.parseFloat(f.getProperty("default.rainStrength")),"source rain operand");
        check(w.settings().lightningFreq()==1.0F&&w.settings().lightningRadiusXZ()==128.0F&&w.settings().lightningOffsetY()==0,"source lightning defaults");
        check(w.eventOwners().isEmpty(),"no invented event registration");check(w.saveOptions().isEmpty(),"default elision");
        check(w.rainStrength()==0&&!w.precipitationActive(1),"disabled clear helpers");
        var ids=List.of(f.getProperty("enum.ids").split(","));check(java.util.Arrays.stream(WeatherChanger.Mode.values()).map(WeatherChanger.Mode::id).toList().equals(ids),"source enum order/ids");
        for(var mode:WeatherChanger.Mode.values()){
            w.updateSettings(options(mode,0.0F,false));check(!w.precipitationActive(1),"disabled active gate "+mode);
        }
        w.setEnabled(true);
        for(var mode:WeatherChanger.Mode.values()){
            w.updateSettings(options(mode,0.0F,false));
            for(float natural:new float[]{-1.0F,-0.0F,0.0F,Float.NaN,Float.MIN_VALUE,1.0F,Float.POSITIVE_INFINITY}){
                boolean expected=mode==WeatherChanger.Mode.RAIN||mode==WeatherChanger.Mode.SNOW||mode==WeatherChanger.Mode.NATURAL&&natural>0.0F;
                check(w.precipitationActive(natural)==expected,"source mode predicate "+mode+" / "+natural);
            }
            check(w.rainStrength()==0,"zero option helper "+mode);
        }
        w.updateSettings(options(WeatherChanger.Mode.NATURAL,0.25F,false));w.setEnabled(false);
        check(w.rainStrength()==0.25F,"strength helper has no enabled gate and no natural-value substitution");
        w.updateSettings(options(WeatherChanger.Mode.CLEAR,1.0F,true));
        check(w.uiOptions().stream().filter(o->o.id().equals("rainStrength")||o.id().equals("rainColor")).allMatch(WeatherChanger.UiOption::hidden),"clear hides rain options");
        check(w.uiOptions().stream().filter(o->o.id().equals("thunderStorm")||o.id().equals("lightningFreq")).noneMatch(WeatherChanger.UiOption::hidden),"thunder UI independent of mode");
        w.loadOptions(Map.of("weatherMode","snow","rainStrength",0.5F,"rainColor",Map.of("value",0x80FF0000,"chroma",true,"chromaSpeed",100,"chromaType","shift"),
                "thunderStorm",true,"playThunderSound",false,"lightningFreq",20.0F,"lightningRadiusXZ",512.0F,"lightningOffsetY",-64.0F));
        var settings=w.settings();var saved=w.saveOptions();var copy=new WeatherChanger();copy.loadOptions(saved);
        check(copy.settings().equals(settings),"config color/enum/numeric roundtrip");
        check(((Map<?,?>)saved.get("rainColor")).get("chromaType").equals("shift"),"source lowercase chroma id");
        var effect=settings.rainColor().effect(320,240,()->0L);check(effect.animated()&&effect.at(123)==0x80FF0000,"shared source SHIFT at time0 red+alpha");
        check(WeatherChanger.RainColor.defaults().effect(0,0,()->0).at(99)==-1,"fixed RGB white");
        check(WeatherChanger.Mode.SNOW.displayName((path,key)->path+":"+key).equals("settings:snow"),"translation provider exact path");
        copy.overrideSettings(options(WeatherChanger.Mode.RAIN,1.0F,false));copy.resetOptions();check(copy.settings().equals(WeatherChanger.Settings.defaults()),"saved reset");
        check(copy.effectiveSettings().weatherMode()==WeatherChanger.Mode.RAIN,"reset does not clear effective override");copy.overrideSettings(null);
        check(copy.effectiveSettings().equals(copy.settings()),"remove override");
        boolean unsupported=false;try{copy.renderNativeWeather();}catch(UnsupportedOperationException e){unsupported=e.getMessage().contains("precipitation/lightning");}check(unsupported,"missing native renderer is explicit");
        check(!copy.nativeOptions().enabled()&&copy.nativeOptions().settings().equals(copy.effectiveSettings()),"typed version-consumer snapshot");
        int rejected=0;for(float n:new float[]{-0.01F,1.01F,Float.NaN})try{options(WeatherChanger.Mode.RAIN,n,false);}catch(IllegalArgumentException e){rejected++;}check(rejected==3,"typed range rejection");
        copy.loadOptions(Map.of("weatherMode",2));check(copy.settings().weatherMode()==WeatherChanger.Mode.RAIN,"source ordinal codec input");
        copy.loadOptions(Map.of("rainStrength",0.25F,"rainColor",Map.of("value","-0x7f010000","chroma",true,"chromaType","shift")));
        check(copy.settings().rainColor().argb()==0x80FF0000,"Integer.decode color codec string");
        copy.loadOptions(Map.of("rainStrength",2.0F,"rainColor",Map.of("chromaSpeed",101,"chromaType","SHIFT")));
        check(copy.settings().rainStrength()==0.25F&&copy.loadErrors().size()==3,"invalid numeric and case-sensitive enum retain prior values and report errors");
        check(copy.settings().rainColor().argb()==0x80FF0000&&!copy.settings().rainColor().chroma(),"nested color missing value retains raw color, absent child resets child");
        copy.loadOptions(Map.of("rainColor",Map.of("chroma",true)));copy.loadOptions(Map.of());
        check(copy.settings().rainColor().argb()==-1&&copy.settings().rainColor().chroma(),"absent parent resets color value without visiting chroma children");
        copy.resetOptions();check(copy.settings().equals(WeatherChanger.Settings.defaults()),"explicit full option reset includes color children");
        String original=Files.readString(Path.of("evidence/javap/WeatherChanger.txt"));check(original.contains("float 128.0f")&&original.contains("float -64.0f"),"fixtures retain original static bytecode");
        System.out.println("WeatherChangerTest PASS: "+checks+" checks; source predicates/config/color and explicit native limitation");
    }
}
