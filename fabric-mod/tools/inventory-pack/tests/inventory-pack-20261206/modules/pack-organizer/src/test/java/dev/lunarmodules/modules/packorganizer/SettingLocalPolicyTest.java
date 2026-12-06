package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class SettingLocalPolicyTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){check(Objects.equals(actual,expected),message+": "+actual+" != "+expected);}
    private static void fails(Runnable action){checks++;try{action.run();}catch(IllegalStateException expected){return;}throw new AssertionError("Expected failure");}
    private static final class Context implements SettingControl.Context {
        final List<String> calls=new ArrayList<>();int reads,failAt;
        public long nowMillis(){return 1000;}
        public float pixelRatio(){calls.add("ratio");if(++reads==failAt)throw new IllegalStateException("ratio");return reads%2==1?2:4;}
        public String componentText(String key){return key;}public void clickSound(){}public void reinitializeScreen(){}
    }
    public static void main(String[] args){
        Context context=new Context();BooleanSetting flag=new BooleanSetting("flag",true);flag.hiddenWhen(()->{context.calls.add("height");return false;});
        SettingControl control=flag.control(context);control.layout(1.25f,1.25f,80);
        eq(control.x(),1.5f,"one scale sample for x");eq(control.y(),1.25f,"one scale sample for y");
        eq(context.calls,List.of("height","ratio","ratio"),"height evaluated before rounded coordinates");
        flag.hiddenWhen(()->{throw new IllegalStateException("height");});context.calls.clear();fails(()->control.layout(8,9,90));
        check(control.x()==1.5f&&control.y()==1.25f&&control.width()==80&&control.positioned(),"height exception retains prior geometry");check(context.calls.isEmpty(),"height exception prevents scale observations");
        Context partial=new Context();partial.failAt=2;SettingControl pending=new BooleanSetting("partial",true).control(partial);fails(()->pending.layout(1.25f,8,90));
        check(pending.x()==1.5f&&pending.y()==0&&pending.width()==0&&!pending.positioned(),"y ratio failure retains only already assigned x");
        Context first=new Context();BooleanSetting invalid=new BooleanSetting("bad",true);invalid.hiddenWhen(()->{throw new IllegalStateException("height");});SettingControl empty=invalid.control(first);fails(()->empty.layout(8,9,90));
        check(empty.x()==0&&empty.y()==0&&empty.width()==0&&!empty.positioned()&&first.calls.isEmpty(),"first height failure leaves geometry untouched");
        for(boolean world:List.of(false,true))for(boolean replay:List.of(false,true)){
            List<String> trace=new ArrayList<>();BooleanSetting setting=new BooleanSetting("dirty",true,new BooleanSetting.Effects(){
                public boolean worldPresent(){trace.add("world");return world;}public boolean replaying(){trace.add("replay");return replay;}
                public void broadcast(BooleanSetting s,Boolean value){trace.add("broadcast");}public void dirty(BooleanSetting s){trace.add("dirty");}
            });setting.listen(value->trace.add("listener"));setting.set(false);
            List<String> expected=new ArrayList<>(List.of("listener","broadcast","world"));if(world){expected.add("replay");if(!replay)expected.add("dirty");}eq(trace,expected,"ordinary setter order "+world+"/"+replay);
            trace.clear();setting.set(false);check(trace.isEmpty(),"equal ordinary setter avoids observations");
            setting.silentSet(true);eq(trace,world?List.of("world","dirty"):List.of("world"),"silent setter omits replay observation");
            trace.clear();setting.silentSet(true);check(trace.isEmpty(),"equal silent setter avoids observations");
            setting.set(true,true);expected=new ArrayList<>(List.of("listener","world"));if(world){expected.add("replay");if(!replay)expected.add("dirty");}eq(trace,expected,"forced equal setter still observes state");
        }
        List<String> trace=new ArrayList<>();Setting<Boolean> generic=new Setting<>("generic",new Setting.Codec<>(){public Setting.Result<Boolean> decode(Object o){return Setting.Result.success((Boolean)o);}public Setting.Result<Object> encode(Boolean b){return Setting.Result.success(b);}},"checkbox",true,new Setting.Effects(){
            public boolean worldPresent(){trace.add("world");throw new IllegalStateException("world");}public boolean replaying(){throw new AssertionError("short circuit");}
        });fails(()->generic.set(false));eq(generic.raw(),false,"world failure happens after raw publication");eq(trace,List.of("world"),"generic setting owns same world policy");
        int[] dirty={0},worldReads={0},replayReads={0};PackOrganizer pack=new PackOrganizer(new OwnerLifecycle.Runtime(){public boolean worldPresent(){worldReads[0]++;return false;}public boolean replaying(){replayReads[0]++;throw new AssertionError("absent world");}public void dirtySetting(BooleanSetting s){dirty[0]++;}},new KeyClashes(()->false,()->{}));
        pack.setShowIncompatible(false);pack.enabledSetting.silentSet(false);check(worldReads[0]>=3&&dirty[0]==0&&replayReads[0]==0,"owner effects forward both Boolean settings including forced enabled initialization");
        System.out.println("SettingLocalPolicyTest: "+checks+" checks");
    }
}
