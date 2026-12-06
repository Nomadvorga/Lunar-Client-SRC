package dev.lunarmodules.modules.timechanger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public final class TimeChangerTest {
    private static int checks;
    private static final class World implements TimeChanger.World {
        int dimension,resets; final List<String> calls=new ArrayList<>();
        public int dimensionId(){return dimension;}
        public void setWorldTime(long t,boolean immediate){calls.add(t+":"+immediate);}
        public void resetWorldTime(){resets++;}
    }
    private static final class Keys implements TimeChanger.Keys {
        final Set<TimeChanger.Key> down=new HashSet<>();boolean control,screen;
        public boolean down(TimeChanger.Key key){return down.contains(key);}
        public boolean controlDown(){return control;}
        public boolean screenOpen(){return screen;}
        void press(String name){down.add(new TimeChanger.Key(name));}
    }
    private static void check(boolean b,String message){checks++;if(!b)throw new AssertionError(message);}
    private static void eq(Object a,Object b,String m){check(a.equals(b),m+": "+a+" != "+b);}
    private static TimeChanger.Settings options(int time,boolean real,boolean passage,int speed,TimeChanger.Sky sky){
        var d=TimeChanger.Settings.defaults();return new TimeChanger.Settings(time,63,real,d.increaseTime(),d.decreaseTime(),passage,speed,sky);
    }
    public static void main(String[] args)throws Exception{
        Properties fixtures=new Properties();try(var in=Files.newInputStream(Path.of("evidence/fixtures.properties"))){fixtures.load(in);}
        var t=new TimeChanger(36,()->10000L,ZoneId.of("UTC"));var w=new World();var keys=new Keys();
        eq(t.settings(),TimeChanger.Settings.defaults(),"source defaults");check(!t.enabled(),"super(false)");
        check(t.eventOwners().size()==5&&new TimeChanger(5).eventOwners().size()==4,"fog registration version >5");
        check(t.recordsOptionsForRewind(),"inherited option recording policy");
        t.onC04508(w,keys);t.onC04591(w);check(w.calls.isEmpty(),"disabled listeners do not run");
        boolean[] cancelled={false};double[] horizon={-7};t.onC04579(v->cancelled[0]=v);t.onC04592(v->horizon[0]=v);
        check(!cancelled[0]&&horizon[0]==-7,"disabled packet/horizon untouched");
        String[] ins=fixtures.getProperty("configured.inputs").split(","),outs=fixtures.getProperty("configured.expected").split(",");
        for(int i=0;i<ins.length;i++){t.setTime(Integer.parseInt(ins[i]),null);eq(t.configuredWorldTime(),Integer.parseInt(outs[i]),"single-subtraction fixture");}
        t.resetOptions(null);t.setEnabled(true,w);eq(w.calls,List.of("6000:true"),"enable immediate flag");
        t.setEnabled(true,w);check(w.calls.size()==1,"repeated enabled not lifecycle transition");
        t.initializeUi(w);eq(w.calls.get(1),"6000:true","m_12599 invokes listener immediately");
        w.calls.clear();keys.press("KEY_RBRACKET");t.onC04508(w,keys);t.onC04508(w,keys);
        eq(w.calls,List.of("6100:true","6100:false","6200:true","6200:false"),"held keys poll each delivery and notify before final apply");
        keys.press("KEY_LBRACKET");w.calls.clear();t.onC04508(w,keys);
        eq(w.calls,List.of("6300:true","6200:true","6200:false"),"increase before decrease");
        keys.screen=true;w.calls.clear();t.onC04508(w,keys);eq(w.calls,List.of("6200:false"),"keybind screen gate");
        keys.screen=false;keys.down.clear();t.updateSettings(options(23990,false,true,20,TimeChanger.Sky.DEFAULT),w);w.calls.clear();
        t.onC04508(w,keys);eq(w.calls,List.of("18000:true","18000:true","18000:false"),"clamp max callback then wrap callback then final apply");
        // At 24000, configuredWorldTime is 18000; at 0 it is also 18000, but both option notifications occur.
        eq(t.settings().timeChangerTime(),0,"passage wraps >=max");
        t.updateSettings(options(24000,false,true,0,TimeChanger.Sky.DEFAULT),null);t.onC04508(null,keys);eq(t.settings().timeChangerTime(),0,"zero speed still wraps max");
        t.setTime(-100,null);eq(t.settings().timeChangerTime(),0,"programmatic minimum clamp");t.setTime(25000,null);eq(t.settings().timeChangerTime(),24000,"programmatic maximum clamp");
        t.onC04579(v->cancelled[0]=v);t.onC04592(v->horizon[0]=v);check(cancelled[0]&&horizon[0]==63,"packet cancellation and horizon override");
        w.calls.clear();t.onC04591(w);eq(w.calls,List.of("18000:false"),"event world, deferred apply");t.onC04591(null);
        float[] fog={-1,-1,-1};TimeChanger.C04553 f=(r,g,b)->{fog[0]=r;fog[1]=g;fog[2]=b;};
        t.updateSettings(options(12000,false,false,1,TimeChanger.Sky.NETHER),null);t.onC04553(w,f);
        check(Float.floatToIntBits(fog[0])==Float.floatToIntBits(Float.parseFloat(fixtures.getProperty("nether.red"))),"exact Nether red");
        check(fog[1]==Float.parseFloat(fixtures.getProperty("nether.green"))&&fog[2]==fog[1],"exact Nether green/blue");
        w.dimension=1;fog[0]=-1;t.onC04553(w,f);check(fog[0]==-1,"overworld-only fog");w.dimension=0;
        t.updateSettings(options(12000,false,false,1,TimeChanger.Sky.END),null);t.onC04553(w,f);
        check(fog[0]==Float.parseFloat(fixtures.getProperty("end.red"))&&fog[1]==Float.parseFloat(fixtures.getProperty("end.green")),"End fog literals");
        var old=new TimeChanger(5);old.updateSettings(options(12000,false,false,1,TimeChanger.Sky.END),null);old.setEnabled(true,null);fog[0]=-1;old.onC04553(w,f);check(fog[0]==-1,"unregistered old fog hook");
        t.setEnabled(false,w);check(w.resets==1,"reset only version >=36");old.setEnabled(false,w);check(w.resets==1,"no old-version reset");
        var v35=new TimeChanger(35);v35.setEnabled(true,null);v35.setEnabled(false,w);check(w.resets==1,"version35 no reset");
        String[] hours=fixtures.getProperty("realtime.utc.hours").split(","),times=fixtures.getProperty("realtime.expected").split(",");
        for(int i=0;i<hours.length;i++){
            long at=Instant.parse("2026-12-04T"+String.format("%02d",Integer.parseInt(hours[i]))+":00:00Z").toEpochMilli();
            eq(new TimeChanger(36,()->at,ZoneId.of("UTC")).realTime(),Integer.parseInt(times[i]),"local Date hour <=0 fixture");
        }
        AtomicLong clock=new AtomicLong(Instant.parse("2026-12-04T06:30:00Z").toEpochMilli());
        var real=new TimeChanger(36,clock::get,ZoneId.of("UTC"));eq(real.realTime(),24500,"06:30 is above24000, no modulo");
        long first=clock.get();clock.set(first+3599);eq(real.realTime(),24500,"cache strict <3600");eq(real.lastRealTimeUpdate(),first,"cache unchanged");
        clock.set(first+3600);eq(real.realTime(),24500,"truncation at whole second");eq(real.lastRealTimeUpdate(),first+3600,"3600ms refresh");
        clock.set(first-10000);eq(real.realTime(),24500,"backward wall clock retains cache");
        eq(new TimeChanger(36,()->0L,ZoneId.of("UTC")).realTime(),0,"initial epoch-zero cache branch");
        long tz=Instant.parse("2026-12-04T01:00:00Z").toEpochMilli();eq(new TimeChanger(36,()->tz,ZoneId.of("Asia/Tokyo")).realTime(),4000,"local zone, not UTC");
        real.updateSettings(options(1000,true,true,20,TimeChanger.Sky.DEFAULT),null);real.setEnabled(true,null);int before=real.settings().timeChangerTime();real.onC04508(null,new Keys());eq(real.settings().timeChangerTime(),before,"real time inhibits passage");
        check(real.uiOptions().stream().filter(o->o.id().equals("timeChangerTime")||o.id().equals("timePassage")).allMatch(TimeChanger.UiOption::hidden),"real-time UI hide predicates");
        real.loadOptions(Map.of("speed",20,"overworldSky","end","increaseTime",Map.of("value","KEY_A","shift",true)),null);
        Map<String,Object> saved=real.saveOptions();var copy=new TimeChanger(36);copy.loadOptions(saved,null);eq(copy.settings(),real.settings(),"sparse config roundtrip");
        var forced=options(5000,false,false,1,TimeChanger.Sky.NETHER);real.overrideSettings(forced,null);check(!real.saveOptions().equals(Map.of("timeChangerTime",5000)),"effective overrides not persisted");real.resetOptions(null);eq(real.effectiveSettings(),forced,"reset leaves source option override");real.overrideSettings(null,null);eq(real.settings(),TimeChanger.Settings.defaults(),"reset source defaults");
        eq(TimeChanger.migrateLegacyOptions(Map.of("timeChangerTime",-12000)).get("timeChangerTime"),12000,"explicit C02778 migration +24000");
        var modifier=new TimeChanger(36);modifier.loadOptions(Map.of("increaseTime",Map.of("value","KEY_A","shift",true,"control",true,"alt",true)),null);modifier.setEnabled(true,null);
        var mk=new Keys();mk.press("KEY_A");modifier.onC04508(null,mk);eq(modifier.settings().timeChangerTime(),12000,"missing modifiers suppress");mk.press("KEY_LSHIFT");mk.press("KEY_LMENU");mk.control=true;modifier.onC04508(null,mk);eq(modifier.settings().timeChangerTime(),12100,"all required modifiers");
        var invalid=new TimeChanger(36);invalid.loadOptions(Map.of("timeChangerTime",5000,"speed",4),null);
        invalid.loadOptions(Map.of("timeChangerTime",24001,"speed",-1,"horizonYLevel",64,"overworldSky","END"),null);
        eq(invalid.settings().timeChangerTime(),5000,"codec rejects out-of-range time without clamping raw value");
        eq(invalid.settings().speed(),4,"invalid speed retains previous raw option");check(invalid.loadErrors().size()==4,"each codec error is reported");
        invalid.loadOptions(Map.of(),null);eq(invalid.settings(),TimeChanger.Settings.defaults(),"missing options reset to defaults");
        final long[] reads={0};long base=Instant.parse("2026-12-04T07:00:00Z").toEpochMilli();
        var changing=new TimeChanger(36,()->{long call=reads[0]++;return base+(call==0?0:call==1?60000:61000);},ZoneId.of("UTC"));
        eq(changing.realTime(),1016,"refresh date uses second clock read, with integer truncation");eq(changing.lastRealTimeUpdate(),base+61000,"cache timestamp uses third clock read");eq(reads[0],3L,"exactly three reads on refresh");
        changing.setEnabled(true,null);changing.setEnabled(false,null);eq(changing.cachedRealTime(),1016,"lifecycle does not clear clock cache");
        var loadOrder=new TimeChanger(36,()->base,ZoneId.of("UTC"));var lw=new World();loadOrder.setEnabled(true,lw);lw.calls.clear();
        loadOrder.loadOptions(Map.of("timeChangerTime",1000,"useRealTime",true),lw);
        eq(lw.calls,List.of("19000:true"),"time load callback observes previous useRealTime option");
        String javap=Files.readString(Path.of("evidence/javap/TimeChanger.txt"));check(javap.contains("long 3600l")&&javap.contains("18000"),"local original javap fixtures available");
        System.out.println("TimeChangerTest PASS: "+checks+" checks; world/time/key/fog/config/version branches; no original execution");
    }
}
