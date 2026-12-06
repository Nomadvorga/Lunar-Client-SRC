package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class PackScreenRenderTest {
    private static int checks;
    private static void check(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    private static int index(PackHostFixture f,String prefix){for(int i=0;i<f.events.size();i++)if(f.events.get(i).startsWith(prefix))return i;throw new AssertionError("missing "+prefix+" in "+f.events);}
    public static void commandOrder(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());
        var root=new PackHostFixture.View(f,PackHostFixture.bool("root"),30,false);var off=new PackHostFixture.View(f,PackHostFixture.bool("off"),10,false);var active=new PackHostFixture.View(f,PackHostFixture.bool("active"),10,false);
        s.roots().addAll(List.of(root,off));s.layout(10,20,200,140);off.layout(25,1000,100);active.layout(500,500,40);s.active(active);s.scroll().contentHeight(300);s.scroll().scroll(-5);f.clear();s.render(f,30,50,true);
        check(index(f,"host-panel:")<index(f,"host-text:TITLE:"),"background before title");check(index(f,"texture:"+PackSettingsScreen.RESET_ICON)<index(f,"search-background"),"reset before search");
        check(index(f,"search-background")<index(f,"push")&&index(f,"push")<index(f,"current-screen")&&index(f,"current-screen")<index(f,"scale-source"),"outer push and observation order");
        check(index(f,"scissor:")<index(f,"translate:0.0:-5.0:0.0")&&index(f,"translate:0.0:-5.0:0.0")<index(f,"view-render:root"),"clip before scroll transform before roots");
        check(root.renders==1&&off.renders==0&&active.renders==1,"cull roots but always render active");check(index(f,"view-render:root:55.0:true")<index(f,"view-render:active:55.0:true"),"translated input and active order");
        check(index(f,"view-render:active")<index(f,"fill:204.0:47.0:4.0:100.0:540884285"),"scroll overlay after active");check(index(f,"scissor-enabled:false")<index(f,"view-tooltip:root:50.0"),"tooltips after clipping ends with physical mouse y");
        check(f.depth==0&&f.offset.value()==0&&!f.clips.active(),"normal render balances shared state");
        f.clear();s.render(f,18,28,true);check(f.events.stream().filter(e->e.startsWith("icon:"+PackSettingsScreen.BACK_ICON)).count()==2,"back icon is emitted twice on hover");
    }
    public static void failureOrder(){
        for(String failure:List.of("current-screen","scale-source","scissor","translate","view-render","pop","scissor-enabled:false")){
            PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());var root=new PackHostFixture.View(f,PackHostFixture.bool("failure"),30,false);s.roots().add(root);s.layout(0,0,200,120);s.scroll().scroll(-7);s.scroll().contentHeight(300);f.clear();f.fail=failure;
            try{s.render(f,20,40,true);throw new AssertionError("expected "+failure);}catch(IllegalStateException expected){checks++;}
            check(f.events.stream().noneMatch(e->e.startsWith("view-tooltip")),"failure stops tooltip "+failure);
            if(failure.equals("current-screen")||failure.equals("scale-source")){check(f.depth==1&&!f.clips.active()&&f.offset.value()==0,"observation failure preserves outer push");}
            if(failure.equals("scissor")){check(f.depth==1&&f.clips.depth()==1&&f.offset.value()==0,"scissor emission fails after clip publication");}
            if(failure.equals("translate")||failure.equals("view-render")||failure.equals("pop")){check(f.depth==2&&f.clips.depth()==1&&f.offset.value()==-7,"no invented finally unwind "+failure);}
            if(failure.equals("scissor-enabled:false")){check(f.depth==1&&f.clips.depth()==0&&f.offset.value()==0,"clip pop removes before native disable failure");}
        }
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());s.layout(0,0,200,120);s.search().text("abc");s.search().selection(0);f.clear();f.fail="selection";try{s.render(f,0,0,false);throw new AssertionError("selection failure");}catch(IllegalStateException expected){checks++;}check(f.events.contains("selection-begin")&&!f.events.contains("selection-end")&&f.depth==0,"text selection failure stops before host push");
    }
    public static void clip(){
        PackHostFixture f=new PackHostFixture();f.flush=true;f.clips.push(f,10,20,30,50,1.5f,100);check(Arrays.equals(f.clips.current(),new int[]{15,75,30,45}),"clip bottom origin and float-to-int arithmetic");
        f.clips.push(f,40,80,45,90,1,100);check(Arrays.equals(f.clips.current(),new int[]{40,75,5,-55}),"intersection preserves negative extent");int[] second=f.clips.pop(f);check(Arrays.equals(second,new int[]{40,75,5,-55}),"pop returns exact stored rectangle");
        int[] first=f.clips.pop(f);check(!f.clips.active(),"pop disables on empty");f.clear();f.clips.restore(f,first);check(f.events.equals(List.of("version","end-batch","scissor-enabled:true","scissor:15:75:30:45")),"restore version-gated batch before enable and publication");
        f.clear();f.fail="scissor";try{f.clips.push(f,0,0,1,1,1,100);throw new AssertionError();}catch(IllegalStateException expected){checks++;}check(f.clips.depth()==2,"native failure retains pushed clip");
        f.fail="";f.clips.pop(f);f.clips.pop(f);try{f.clips.pop(f);throw new AssertionError();}catch(IndexOutOfBoundsException expected){checks++;}
    }
    public static void resetAnimation(){
        PackHostFixture f=new PackHostFixture();PackSettingsScreen s=f.screen(PackHostFixture.pack());s.layout(0,0,200,120);f.clear();s.render(f,s.resetX()+1,s.resetY()+1,true);check(f.events.contains("texture:"+PackSettingsScreen.RESET_ICON+":179.0:7.0:12.0:12.0:-1493172225"),"reset hover begins at alpha .65");
        f.time=1062;f.clear();s.render(f,s.resetX()+1,s.resetY()+1,true);int clocks=Collections.frequency(f.events,"clock");check(clocks==3,"hover animation independently observes active/check/value clocks");
        f.time=1200;f.clear();s.render(f,0,0,false);check(Collections.frequency(f.events,"clock")==4,"hover exit starts and samples independent clocks");
    }
    public static void main(String[] args){commandOrder();failureOrder();clip();resetAnimation();System.out.println("PackScreenRenderTest: "+checks+" checks passed");}
}
