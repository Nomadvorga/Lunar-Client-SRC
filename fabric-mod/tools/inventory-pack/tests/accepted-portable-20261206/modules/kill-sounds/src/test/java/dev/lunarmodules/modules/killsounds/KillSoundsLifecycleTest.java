package dev.lunarmodules.modules.killsounds;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import static dev.lunarmodules.modules.killsounds.KillSoundsTest.*;
import static dev.lunarmodules.modules.killsounds.KillSounds.*;
import static dev.lunarmodules.modules.killsounds.KillEvents.*;

public final class KillSoundsLifecycleTest {
    static void classifications(){
        Fixture fixture=new Fixture();fixture.file("generated.wav",12);fixture.module.refresh();
        for(Type type:Type.values()){Settings settings=fixture.module.settings(type);settings.enabled=true;settings.volume(10+type.ordinal()*10);}
        long[] time={1};KillPatterns patterns=new KillPatterns(()->time[0]);patterns.reload(RULES,(message,error)->{});
        List<Runnable> main=new ArrayList<>();KillEvents events=new KillEvents(fixture.module,patterns,()->time[0],main::add,GEOMETRY);
        Player local=new Player(new UUID(0,1),null,null,"Local",0,UNIT);
        Player target=new Player(new UUID(0,2),null,null,"Target123",0,UNIT);
        KillPatterns.Message chat=new KillPatterns.Message("Target123 was killed by Local",false,null,List.of());
        for(Weapon weapon:Weapon.values()){
            events.remember(target,weapon);events.onChat(()->local,chat,false,null);main.remove(0).run();
            int expected=switch(weapon){case MELEE->20;case ARROW->30;case ROD->40;case THROWABLE->50;};
            eq(expected/100F,fixture.played.get(fixture.played.size()-1).volume(),"distinct classified volume "+weapon);
        }
        Projectile rod=new Projectile(1,Weapon.ROD,new Vec(0,0,0),new Vec(0,0,0),UNIT);
        events.onProjectileAdded(rod,true,null);events.onProjectileEntityHit(rod,target,List.of());
        events.onChat(()->local,chat,false,null);main.remove(0).run();
        eq(.3F,fixture.played.get(fixture.played.size()-1).volume(),"direct projectile entity-hit branch always ARROW");
        events.onProjectileAdded(rod,true,null);events.onProjectileRemoved(rod,List.of(target));
        events.onChat(()->local,chat,false,null);main.remove(0).run();
        eq(.4F,fixture.played.get(fixture.played.size()-1).volume(),"removal vicinity classifies ROD");
        events.onMelee(true,new Player(target.id(),null,null,target.entityDisplayName(),1,UNIT));
        events.onChat(()->local,chat,false,null);main.remove(0).run();
        eq(.1F,fixture.played.get(fixture.played.size()-1).volume(),"hurtTime!=0 prevents melee classification");
        events.remember(target,Weapon.THROWABLE);time[0]+=14_999_999_999L;
        events.onChat(()->local,chat,false,null);main.remove(0).run();
        eq(.5F,fixture.played.get(fixture.played.size()-1).volume(),"hit remains valid one ns before15sec");
        events.remember(target,Weapon.MELEE);events.onWorldChange();
        events.onChat(()->local,chat,false,null);main.remove(0).run();
        eq(.1F,fixture.played.get(fixture.played.size()-1).volume(),"world change clears cached hits");
        events.onTitle("VICTORY!","BEDWARS");eq(.6F,fixture.played.get(fixture.played.size()-1).volume(),"BEDWARS_WIN enum order/volume");
        int count=fixture.played.size();
        Player duplicate=new Player(local.id(),"Local","Unused","Local",0,UNIT);
        events.onChat(()->duplicate,chat,false,null);main.remove(0).run();
        eq(count+2,fixture.played.size(),"source does not deduplicate local aliases");
    }
    static void loading(){
        KillPatterns patterns=new KillPatterns(()->0L);List<Runnable> background=new ArrayList<>();List<String> errors=new ArrayList<>();
        Path common=Path.of("generated-common");
        patterns.startup(common,path->{eq(common.resolve("kill-sound-chat-patterns.json"),path,"exact pattern file");return RULES;},background::add,(message,error)->errors.add(message));
        eq(0,patterns.ruleCount(),"initial pattern read queued to background");background.remove(0).run();eq(1,patterns.ruleCount(),"background pattern initialization");
        patterns.load(common,path->{throw new IOException("fixture");},(message,error)->errors.add(message));
        eq(0,patterns.ruleCount(),"file failure clears previously loaded rules before read");eq(List.of("Loading KillSounds chat patterns"),errors,"pattern file failure reported");
        patterns.reload("[{\"patterns\":[\"(?:<target>)?X\",\"<target>\"],\"type\":\"ALL\",\"gameTypes\":[]}]",(message,error)->{});
        eq(Optional.of("Xtarget"),patterns.parse("Local",new KillPatterns.Message("Xtarget",false,null,List.of()),false,null),"unmatched optional named group allows later pattern");
        Fixture fixture=new Fixture();fixture.file("generated.wav",1);fixture.module.refresh();
        fixture.module.settings(Type.BOW_KILL).volume(37);
        Map<String,Object> invalid=Map.of("KILL_SOUND_BOW_KILL_CHILD",Map.of("enabled",true,"options",Map.of("volume",101,"soundFileName","generated.wav")));
        fixture.module.load(invalid);eq(37,fixture.module.settings(Type.BOW_KILL).volume(),"out-of-range saved volume rejected");
        check(fixture.errors.stream().anyMatch(message->message.contains("volume")),"invalid option diagnosed");
        fixture.module.load(Map.of());eq(100,fixture.module.settings(Type.BOW_KILL).volume(),"missing saved volume resets default");
        eq(120F,BUTTON_WIDTH,"native folder/preview button width");
        eq("openSoundFolder",OPEN_FOLDER_KEY,"folder translation/action key");eq("previewSoundButton",PREVIEW_KEY,"preview translation/action key");
    }
    public static void main(String[] args){int before=checks;classifications();loading();System.out.println("KillSoundsLifecycleTest PASS: "+(checks-before)+" checks; exact classification, cache boundary, and pattern initialization.");}
}
