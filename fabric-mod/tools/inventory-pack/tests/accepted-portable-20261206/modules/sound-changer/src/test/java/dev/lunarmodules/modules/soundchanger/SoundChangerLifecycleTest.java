package dev.lunarmodules.modules.soundchanger;

import java.nio.file.Path;
import java.util.*;
import static dev.lunarmodules.modules.soundchanger.SoundChanger.*;
import static dev.lunarmodules.modules.soundchanger.SoundChangerTest.*;

public final class SoundChangerLifecycleTest {
    static void migrations(){
        Path path=Path.of("generated","sound_settings.txt");
        for(int version:new int[]{0,1,22,23,24,25,26,27}){
            SoundChanger module=module();Fs fs=new Fs();errors.clear();
            fs.data.put(path,"{\"version\":"+version+",\"minecraft:entity.player.hurt\":\"31\"}");
            module.load(Map.of("enabled",true),path,fs,true,(id,volume)->{},diagnostics);
            equal(version<=23?31:100,module.option(STEP),"V23 conversion boundary "+version);
        }
        SoundChanger module=module();Fs fs=new Fs();
        fs.data.put(path,"{\"minecraft:entity.player.hurt_nr\":20,\"minecraft:entity.player.hurt\":90}");
        module.load(Map.of(),path,fs,true,(id,v)->{},diagnostics);
        equal(20,module.option(STEP),"V0 legacy field overwrites newer spelling exactly as original");
        fs.data.put(path,"{\"options\":{},\"minecraft:entity.player.hurt_nr\":30}");
        module.load(Map.of(),path,fs,true,(id,v)->{},diagnostics);
        equal(100,module.option(STEP),"presence of options suppresses root _nr migration");
        fs.data.put(path,"{\"version\":26,\"minecraft:entity.player.hurt\":51}");
        module.load(Map.of("enabled",true),path,fs,true,(id,v)->{},diagnostics);
        for(String value:List.of("101","-1","\"2\"","true","{}")){
            errors.clear();fs.data.put(path,"{\"version\":26,\"minecraft:entity.player.hurt\":"+value+"}");
            module.load(Map.of("enabled",true),path,fs,true,(id,v)->{},diagnostics);
            equal(51,module.option(STEP),"invalid intRange input preserves prior value: "+value);
            check(errors.stream().anyMatch(x->x.contains(STEP.toString())),"codec failure isolated");
        }
        fs.data.put(path,"{\"version\":26,\"minecraft:entity.player.hurt\":31.9}");
        module.load(Map.of("enabled",true),path,fs,true,(id,v)->{},diagnostics);
        equal(31,module.option(STEP),"Codec.INT uses Number.intValue before range check");
        fs.data.put(path,"{\"version\":-1}");
        fails(IndexOutOfBoundsException.class,()->module.load(Map.of(),path,fs,true,(id,v)->{},diagnostics));
    }
    static void orderAndCache(){
        SoundChanger module=module();module.enabled=true;
        List<Location> actual=new ArrayList<>();module.onSoundReload(true,(id,v)->actual.add(id));
        List<Location> expected=new ArrayList<>();for(Group root:module.groups())leaves(root,expected);
        equal(expected,actual,"reload callbacks follow sorted group preorder");
        MappingCache cache=new MappingCache();int[] reads={0};
        Mappings first=cache.get(true,()->{reads[0]++;return MAPPING;},diagnostics);
        check(first==cache.get(true,()->{throw new AssertionError("Should be cached");},diagnostics),"modern cache identity");
        cache.get(false,()->{reads[0]++;return MAPPING;},diagnostics);
        equal(2,reads[0],"separate modern/legacy caches");
        MappingCache missing=new MappingCache();Mappings empty=missing.get(true,()->null,diagnostics);
        check(empty==missing.get(true,()->MAPPING,diagnostics),"missing resource result cached, no invented reload");
        check(errors.contains("Couldn't find the sound mappings file: lunar:sound_mod/sound_mappings.json"),"missing bundled asset retains original warning");
        errors.clear();MappingCache broken=new MappingCache();
        Mappings failed=broken.get(false,()->{throw new IllegalArgumentException("fixture resource");},diagnostics);
        equal(List.of("Loading SoundMappings"),errors,"resource exceptions reported at original mapping boundary");
        check(failed==broken.get(false,()->MAPPING,diagnostics),"resource exception also caches empty mappings");
        fails(NullPointerException.class,()->new MappingCache().get(true,null,diagnostics));
    }
    static void leaves(Group group,List<Location> output){for(Node node:group.children()){if(node instanceof Group child)leaves(child,output);else output.add(((VolumeOption)node).location());}}
    public static void main(String[] args){int before=checks;migrations();orderAndCache();System.out.println("SoundChangerLifecycleTest PASS: "+(checks-before)+" checks; migration versions and callback order.");}
}
