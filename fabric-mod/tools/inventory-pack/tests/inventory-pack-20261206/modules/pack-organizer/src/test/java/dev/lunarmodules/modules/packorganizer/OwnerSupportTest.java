package dev.lunarmodules.modules.packorganizer;

import java.util.*;
import java.util.concurrent.atomic.*;

public final class OwnerSupportTest {
    private static int checks;
    private static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    private static void eq(Object actual,Object expected,String message){checks++;if(!Objects.equals(actual,expected))throw new AssertionError(message+": "+actual+" != "+expected);}
    public static void main(String[] args){
        PanelState panel=new PanelState();panel.firstScroll(1.5f);panel.secondScroll(-2.5f);panel.reset(true);panel.index(4);Map<String,Object> output=new LinkedHashMap<>();panel.save(output);eq(output,Map.of("panelIndex",4),"only panel index persisted");panel.load(Map.of());eq(panel.index(),0,"absent panel index resets");check(panel.reset()&&panel.firstScroll()==1.5f&&panel.secondScroll()==-2.5f,"panel transient values untouched by load");
        FeatureDisplay display=new FeatureDisplay("small","large",()->"Pack",false,0);display.load(Map.of("seen",true,"lastModified",15));display.load(Map.of());output.clear();display.save(output);eq(output,Map.of("seen",true,"lastModified",15L),"display absent fields retain state");
        List<Object> draw=new ArrayList<>();display.render(new FeatureDisplay.Canvas(){public float width(String text){eq(text,"Pack","display measures supplied fallback");return 19.0f;}public void text(String text,float x,float y,int color,boolean shadow){draw.addAll(List.of(text,x,y,color,shadow));}},10.0f,20.0f,50.0f,30.0f,0,0,false);
        eq(draw,List.of("Pack",25.5f,35.0f,-1,true),"fallback font advance center and source baseline");eq(display.smallTexture(),"small","small texture retained independently");eq(display.largeTexture(),"large","large texture retained independently");
        PackOrganizer profile=PackOrganizer.registered();profile.owner().traits().get(OwnerTraits.PANEL).index(7);profile.owner().traits().get(OwnerTraits.DISPLAY).seen(true);eq(profile.save(),Map.of("panelIndex",7,"seen",true),"native traits participate in profile persistence");

        AtomicInteger resets=new AtomicInteger(),reads=new AtomicInteger();AtomicBoolean available=new AtomicBoolean(true),active=new AtomicBoolean(true),enabled=new AtomicBoolean(true);KeyClashes clashes=new KeyClashes(available::get,resets::incrementAndGet);
        List<Set<KeyClashes.Descriptor>> chordBadges=new ArrayList<>(),vanillaBadges=new ArrayList<>();AtomicReference<KeyClashes.Key> chordKey=new AtomicReference<>(new KeyClashes.Key("KEY_A",true,false,false));
        KeyClashes.Binding chord=new KeyClashes.Binding(KeyClashes.Kind.CHORD,"chord",()->"Chord",()->{reads.incrementAndGet();return chordKey.get();},enabled::get,()->false,active::get,()->false,chordBadges::add);
        KeyClashes.Binding vanilla=new KeyClashes.Binding(KeyClashes.Kind.VANILLA,"vanilla",()->"Vanilla",()->new KeyClashes.Key("KEY_A"),()->true,()->false,()->true,()->false,vanillaBadges::add);
        clashes.chords.add(chord);clashes.vanilla.add(vanilla);clashes.refresh();eq(reads.get(),4,"source reads chord fields through four get calls");eq(resets.get(),1,"full key refresh resets native bindings");check(chordBadges.get(0).size()==1&&vanillaBadges.get(0).size()==1,"modifier-aware groups separated");
        chordKey.set(new KeyClashes.Key("KEY_A"));clashes.refresh();check(chordBadges.get(1)==vanillaBadges.get(1),"badge consumers share live group set");eq(chordBadges.get(1).size(),2,"matching native and Lunar keys grouped");eq(clashes.names(),Map.of("chord","Chord","vanilla","Vanilla"),"translated names stored by descriptor id");
        enabled.set(false);clashes.refresh();eq(chordBadges.get(chordBadges.size()-1),Set.of(),"stale disabled binding receives empty badges");eq(vanillaBadges.get(vanillaBadges.size()-1).size(),1,"stale removal updates shared peer set");eq(clashes.discovered().get(chord),new KeyClashes.Key("KEY_NONE"),"stale binding remains discovered with NONE key");
        available.set(false);int before=resets.get();clashes.refresh();eq(resets.get(),before,"unavailable game short circuits refresh");
        System.out.println("OwnerSupportTest: "+checks+" checks");
    }
}
