package dev.lunarmodules.modules.packorganizer;

import java.util.*;

public final class PackOrganizerTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    public static void main(String[] args){
        var constructed=new PackOrganizer();check(!constructed.enabled()&&constructed.rawEnabled(),"original constructor cache false independently of true setting");
        var p=PackOrganizer.registered();check(p.enabled(),"registered configured default true");check(p.showIncompatible(),"showIncompatible=true");check(!p.recordsRewind(),"m_16532=false");check(p.save().isEmpty(),"default sparse profile");
        check(p.uiOptions().equals(List.of(new PackOrganizer.UiOption("showIncompatible",1))),"m_14855 key/order/minimum VERSION ordinal 1");
        p.setEnabled(false);p.setShowIncompatible(false);check(p.save().equals(Map.of("enabled",false,"options",Map.of("showIncompatible",false))),"raw profile");
        p.override(true,true);check(p.enabled()&&p.showIncompatible(),"effective overrides");check(!p.rawEnabled()&&!p.rawShowIncompatible(),"overrides retain raw");check(p.save().containsKey("enabled"),"override excluded from persistence");
        var q=PackOrganizer.registered();q.load(p.save());check(!q.enabled()&&!q.showIncompatible(),"profile round trip");q.load(Map.of());check(q.enabled()&&q.showIncompatible(),"absent default reset");
        q.setShowIncompatible(false);q.loadOptions(Map.of("showIncompatible","true"));check(!q.showIncompatible(),"malformed bool retains old value");check(q.loadErrors().size()==1,"malformed bool diagnostic");q.loadOptions(Map.of());check(q.showIncompatible(),"missing default");
        q.override(null,false);q.resetOptions();check(!q.showIncompatible()&&q.rawShowIncompatible(),"reset respects override");q.override(null,null);check(q.showIncompatible(),"override removal");
        check(new PackOrganizer.NativeOptions(true,true).equals(q.nativeOptions()),"native snapshot");
        try{q.renderNativePackScreen();throw new AssertionError("missing native screen must fail");}catch(UnsupportedOperationException expected){check(expected.getMessage().contains("C_02725"),"precise absent target");}
        check(System.getProperty("user.dir").replace('\\','/').endsWith("modules/pack-organizer"),"module working directory");
        System.out.println("PackOrganizerTest: "+checks+" checks PASS; original/client/native code not executed");
    }
}
