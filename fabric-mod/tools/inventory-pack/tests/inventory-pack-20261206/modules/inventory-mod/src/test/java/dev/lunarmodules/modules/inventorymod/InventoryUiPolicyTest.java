package dev.lunarmodules.modules.inventorymod;

import java.util.*;
import static dev.lunarmodules.modules.inventorymod.InventoryUiScale.*;

/** Source-operation checks for raw UI scale and shared click-sound state. */
public final class InventoryUiPolicyTest {
    private static int checks;
    private static void eq(Object actual,Object expected,String label){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(label+": "+actual+" != "+expected);}
    private static void fails(Class<? extends Throwable> expected,Runnable action){checks++;try{action.run();}catch(Throwable failure){if(failure.getClass()==expected)return;throw new AssertionError("Wrong failure",failure);}throw new AssertionError("Expected "+expected);}
    private static class Raw implements ResolutionSource {
        Resolution resolution=new Resolution(1920,1080,480,270,480,270,4);Settings settings=new Settings(Mode.OFF,false);
        boolean client=true,manager=true,ready=true,disabled,display=true;int version=6,displayHeight=2160,logicalHeight=1080;Screen screen=Screen.OTHER;
        final List<String> calls=new ArrayList<>();String failure;
        private void mark(String name){calls.add(name);if(name.equals(failure))throw new IllegalStateException(name);}
        public Resolution resolution(){mark("resolution");return resolution;}public boolean clientPresent(){mark("client");return client;}
        public boolean managerPresent(){mark("manager");return manager;}public Settings settings(){mark("settings");return settings;}
        public boolean clientReady(){mark("ready");return ready;}public boolean highDpiDisabled(){mark("disabled");return disabled;}
        public int version(){mark("version");return version;}public boolean displayAvailable(){mark("display");return display;}
        public int displayHeight(){mark("height");return displayHeight;}public int logicalHeight(){mark("logical");return logicalHeight;}
        public Screen screen(){mark("screen");return screen;}
        public boolean unicode(){mark("unicode");return false;}
        public int requestedScale(){mark("requested");return 0;}
    }
    private static void selection(){
        for(Mode mode:Mode.values())for(Screen screen:Screen.values())for(int version:new int[]{5,6,7,30}){
            Raw raw=new Raw();raw.settings=new Settings(mode,false);raw.screen=screen;raw.version=version;
            boolean bypass=mode==Mode.ALL||mode==Mode.MODS&&(screen==Screen.NONE||screen==Screen.MOD_MENU||version>=7&&screen==Screen.SCALE_AWARE);
            eq(scale(raw),bypass?1F:0.5F,"mode/screen/version scale");eq(pixelRatio(raw),bypass?4:2,"derived ratio");
        }
        Raw raw=new Raw();raw.settings=new Settings(Mode.AUTO,false);raw.resolution=new Resolution(1920,1080,320,180,320,180,6);
        eq(scale(raw),4F/6,"AUTO uses four above factor four");raw.ready=false;eq(scale(raw),2F/6,"unready client uses two");
        raw.resolution=null;raw.failure="client";eq(pixelRatio(raw),2,"null resolution short circuits client observation");
        eq(baseScale(raw),1F,"null base resolution");
    }
    private static void dpiAndResolution(){
        Raw raw=new Raw();raw.settings=new Settings(Mode.OFF,true);eq(highDpi(raw),true,"high DPI enabled");eq(displayScale(raw),2.0,"display integer ratio");
        raw.displayHeight=2159;eq(displayScale(raw),1.0,"integer division before max");raw.logicalHeight=0;eq(displayScale(raw),1.0,"invalid logical height");
        raw.calls.clear();raw.display=false;eq(displayScale(raw),1.0,"unavailable display");eq(raw.calls,List.of("display"),"display guard short circuit");
        raw=new Raw();raw.settings=new Settings(Mode.OFF,true);raw.version=5;raw.failure="client";eq(highDpi(raw),false,"old version suppresses client access");
        raw=new Raw();Resolution ordinary=resolution(1920,1080,false,0,raw);eq(ordinary.factor(),4,"vanilla 320x240 loop");eq(ordinary.scaledWidth(),480,"vanilla width");eq(ordinary.scaledHeight(),270,"vanilla height");
        raw.version=5;eq(resolution(960,720,true,0,raw).factor(),2,"old odd unicode factor decrements");raw.version=6;eq(resolution(960,720,true,0,raw).factor(),4,"new odd unicode factor increments");
        eq(resolution(320,240,true,1,raw).factor(),2,"new unicode factor one increments");raw.version=5;eq(resolution(320,240,true,1,raw).factor(),1,"old unicode factor one retained");
        raw=new Raw();raw.settings=new Settings(Mode.OFF,true);Resolution dpi=resolution(1920,1080,false,0,raw);eq(dpi.factor(),4,"DPI multiplies reduced-resolution factor");eq(dpi.exactWidth(),480.0,"DPI restores raw width before division");
        raw=new Raw();Resolution fractional=resolution(1001,751,false,3,raw);eq(fractional.factor(),3,"requested factor");eq(fractional.scaledWidth(),334,"width ceil");eq(fractional.scaledHeight(),251,"height ceil");
        raw.resolution=new Resolution(1,1,1,1,1,1,1);raw.settings=new Settings(Mode.OFF,true);eq(baseScale(raw),Float.POSITIVE_INFINITY,"factor divided by DPI narrows to zero without clamp");eq(pixelRatio(raw),Integer.MAX_VALUE,"infinite ratio follows Java int cast");
    }
    private static final class Sound implements InventoryUiContext.Primitives {
        long now=1000;boolean modern,fail;final List<String> calls=new ArrayList<>();
        public long millis(){calls.add("clock:"+now);return now;}
        public Source scaleSource(){throw new AssertionError("Sound never requests scale");}
        public boolean modernClickSound(){calls.add("variant");return modern;}
        public void playClickSound(boolean value){calls.add("sound:"+value);if(fail)throw new IllegalStateException("sound");now++;}
    }
    private static void sampling(){
        Raw raw=new Raw();raw.disabled=true;
        eq(resolution(1920,1080,raw).factor(),4,"raw resolution arithmetic");
        eq(raw.calls,List.of("disabled","disabled","unicode","requested","disabled"),"dimension/unicode/scale/final-DPI observation order");
        for(String failure:List.of("disabled","unicode","requested")){
            Raw failing=new Raw();failing.disabled=true;failing.failure=failure;
            fails(IllegalStateException.class,()->resolution(1920,1080,failing));
            List<String> expected=switch(failure){case "disabled"->List.of("disabled");case "unicode"->List.of("disabled","disabled","unicode");default->List.of("disabled","disabled","unicode","requested");};
            eq(failing.calls,expected,"raw constructor failure cut "+failure);
        }
        Raw nonstable=new Raw(){int reads;@Override public Resolution resolution(){calls.add("resolution");return ++reads==1?resolution:null;}};
        fails(NullPointerException.class,()->pixelRatio(nonstable));
        eq(nonstable.calls,List.of("resolution","resolution"),"ratio rereads live resolution before scale");
        Raw missingSettings=new Raw();missingSettings.settings=null;
        fails(NullPointerException.class,()->scale(missingSettings));
        eq(missingSettings.calls,List.of("client","manager","settings","resolution","ready","settings"),"null settings falls through then fails in base scale");
        Raw nan=new Raw();nan.resolution=new Resolution(0,0,0,0,0,0,0);nan.settings=new Settings(Mode.OFF,false);
        eq(baseScale(nan),Float.POSITIVE_INFINITY,"zero factor retains infinity");eq(pixelRatio(nan),0,"zero times infinity narrows NaN to zero");
    }
    private static void feedback(){
        Sound one=new Sound();InventoryUiContext.Feedback feedback=new InventoryUiContext.Feedback(one);eq(one.calls,List.of("clock:1000"),"initial timestamp samples current clock");one.calls.clear();
        one.now=1050;feedback.click(one);eq(one.calls,List.of("clock:1050"),"strict fifty suppresses variant/emission");one.calls.clear();
        one.now=1051;one.modern=true;feedback.click(one);eq(one.calls,List.of("clock:1051","variant","sound:true","clock:1052"),"post-emission timestamp");
        Sound two=new Sound();two.now=1102;feedback.click(two);eq(two.calls,List.of("clock:1102"),"shared timestamp suppresses other screen");two.calls.clear();
        two.now=1103;two.fail=true;fails(IllegalStateException.class,()->feedback.click(two));eq(two.calls,List.of("clock:1103","variant","sound:false"),"emission failure skips final clock");two.calls.clear();
        two.fail=false;feedback.click(two);eq(two.calls,List.of("clock:1103","variant","sound:false","clock:1104"),"failed emission retains previous timestamp for retry");
    }
    public static void main(String[] args){selection();dpiAndResolution();sampling();feedback();System.out.println("InventoryUiPolicyTest: "+checks+" checks PASS; local raw scale/DPI/resolution and shared feedback policy, recording primitives only");}
}
