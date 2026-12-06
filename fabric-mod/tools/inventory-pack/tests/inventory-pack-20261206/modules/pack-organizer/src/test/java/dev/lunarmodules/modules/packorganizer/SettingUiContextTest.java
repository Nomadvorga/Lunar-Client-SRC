package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class SettingUiContextTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    private static final class Primitives implements SettingUiContext.Primitives {
        long time;boolean modern=true,resettable,fail;final Deque<Long> times=new ArrayDeque<>();final List<String> calls=new ArrayList<>();
        public long nowMillis(){calls.add("clock");return times.isEmpty()?time:times.removeFirst();}public SettingScale.Source scaleSource(){return new SettingScaleTest.Source();}
        public String componentText(String key){calls.add("text:"+key);return key.toUpperCase();}public boolean modernClickSound(){calls.add("variant");return modern;}
        public void playClickSound(boolean modern){calls.add("sound:"+modern);if(fail)throw new IllegalStateException("sound");}
        public boolean resettableScreen(){calls.add("screen");return resettable;}public void initializeScreen(){calls.add("init");}
    }
    public static void main(String[] args){
        Primitives p=new Primitives();SettingUiContext.Feedback feedback=new SettingUiContext.Feedback(p);SettingUiContext context=new SettingUiContext(p,feedback);eq(p.calls,List.of("clock"),"shared timestamp sampled at feedback initialization");p.calls.clear();
        p.time=50;context.clickSound();eq(p.calls,List.of("clock"),"exact 50ms guard suppresses sound and version lookup");p.calls.clear();p.times.addAll(List.of(51L,70L));context.clickSound();eq(p.calls,List.of("clock","variant","sound:true","clock"),"successful sound reads post-emission timestamp");
        p.calls.clear();p.time=120;context.clickSound();eq(p.calls,List.of("clock"),"guard uses second clock read");
        Primitives other=new Primitives();other.time=121;other.modern=false;SettingUiContext second=new SettingUiContext(other,feedback);second.clickSound();eq(other.calls,List.of("clock","variant","sound:false","clock"),"shared feedback and legacy variant");
        other.calls.clear();other.time=0;second.clickSound();eq(other.calls,List.of("clock"),"clock rollback remains suppressed");
        p.calls.clear();p.time=200;p.fail=true;try{context.clickSound();throw new AssertionError("Expected failure");}catch(IllegalStateException expected){checks++;}eq(p.calls,List.of("clock","variant","sound:true"),"failed emission does not take second timestamp");
        p.fail=false;p.calls.clear();p.time=172;context.clickSound();eq(p.calls,List.of("clock","variant","sound:true","clock"),"failed emission does not advance shared timestamp");
        p.calls.clear();context.reinitializeScreen();eq(p.calls,List.of("screen"),"nonresettable screen skips init");p.calls.clear();p.resettable=true;context.reinitializeScreen();eq(p.calls,List.of("screen","init"),"resettable screen init");eq(context.pixelRatio(),2.0f,"context routes through raw-state scale policy");eq(context.componentText("on"),"ON","component translation forwarded");
        Primitives initialized=new Primitives();initialized.time=1000;SettingUiContext atLoad=new SettingUiContext(initialized,new SettingUiContext.Feedback(initialized));initialized.calls.clear();initialized.time=1050;atLoad.clickSound();eq(initialized.calls,List.of("clock"),"first sound guard is relative to initialization, not epoch zero");
        System.out.println("SettingUiContextTest: "+checks+" checks");
    }
}
