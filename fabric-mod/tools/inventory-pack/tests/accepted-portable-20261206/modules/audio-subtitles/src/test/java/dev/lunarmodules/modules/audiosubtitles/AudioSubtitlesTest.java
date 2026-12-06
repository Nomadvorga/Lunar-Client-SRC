package dev.lunarmodules.modules.audiosubtitles;

import java.util.*;
import dev.lunarmodules.modules.audiosubtitles.AudioSubtitles.*;

public final class AudioSubtitlesTest {
    static int checks;
    static void check(boolean value,String message){checks++;if(!value)throw new AssertionError(message);}
    static void eq(double actual,double expected,String message){check(Math.abs(actual-expected)<.0001,message+": "+actual+" != "+expected);}
    record Draw(Text text,float x,float y,int color,boolean shadow){}
    record Rect(float x,float y,float w,float h,int color){}
    static final class Capture implements Painter {
        final List<Draw> draws=new ArrayList<>();final List<List<Vertex>> meshes=new ArrayList<>();final List<double[]> translations=new ArrayList<>();final List<float[]> scales=new ArrayList<>();int depth;
        public void push(){depth++;}public void pop(){depth--;check(depth>=0,"matrix underflow");}
        public void scale(float x,float y,float z){scales.add(new float[]{x,y,z});}public void translate(double x,double y,double z){translations.add(new double[]{x,y,z});}
        public void triangles(List<Vertex> vertices){meshes.add(vertices);}
        public float width(Text text){return text instanceof Literal s?s.value().length()*4.25f:13.75f;}
        public float text(Text text,float x,float y,int color,boolean shadow){draws.add(new Draw(text,x,y,color,shadow));return x+width(text)+.125f;}
    }
    static Subtitle subtitle(String name,long age,Vec3 location){return new Subtitle(){public Text text(){return new Literal(name);}public long aliveTime(){return age;}public Vec3 location(){return location;}};}
    static Frame frame(boolean preview,int version,NativeVectors vectors){return new Frame(true,true,preview,1,version,321,181,true,vectors);}
    public static void main(String[] args){
        AudioSubtitles module=new AudioSubtitles();check(!module.enabled(),"source super(false)");
        check(module.settings.background&&!module.settings.border&&!module.settings.textShadow,"defaults");
        check(module.settings.backgroundColor==-872415232&&module.settings.borderColor==-1627389952,"ARGB defaults");
        check(module.settings.anchor==dev.lunarmodules.core.Anchor.BOTTOM_RIGHT,"constructor anchor");eq(module.settings.y,-25,"constructor y");
        Capture p=new Capture();check(!module.render(p,frame(true,19,null)).visible(),"disabled gate");
        List<String> warnings=new ArrayList<>();module.setEnabled(true,false,warnings::add);check(warnings.equals(List.of("enableAudioSubtitles")),"native setting warning");
        Layout first=module.render(p,frame(true,19,null));eq(first.width(),80,"preview native width");eq(first.height(),27.5,"three lines 9*n+.5");
        eq(first.placement().x(),319,"first previous width zero");eq(first.placement().y(),154,"first previous height zero + -25");
        eq(p.translations.get(0)[0],1,"native translate x");eq(p.translations.get(0)[1],28,"native translate .5+height");
        eq(p.draws.get(0).x(),319+40-42.5/2,"center arithmetic");check(p.draws.get(0).color()==-1,"preview white");check(p.depth==0,"balanced matrices");
        Layout second=module.render(new Capture(),frame(true,19,null));eq(second.placement().x(),239,"previous-frame width");eq(second.placement().y(),126.5,"previous-frame height");
        module.settings.scale=1.5f;module.settings.border=true;Capture bordered=new Capture();module.render(bordered,frame(true,19,null));check(bordered.meshes.size()==2&&bordered.meshes.get(1).size()==24,"background triangles and border batch24 vertices");eq(bordered.meshes.get(1).get(2).x()-bordered.meshes.get(1).get(0).x(),82,"2*thickness expansion each side");eq(bordered.meshes.get(1).get(1).y()-bordered.meshes.get(1).get(0).y(),1,"outer border thickness");eq(bordered.scales.get(0)[0],1.5,"scale-only dispatcher");
        module.settings.scale=1;module.settings.border=false;
        List<Subtitle> nativeList=new ArrayList<>(List.of(subtitle("skip",0,null),subtitle("sound",1500,new Vec3(1,0,0))));
        module.capture(nativeList,61,new Vec3(0,0,0),new Vec3(0,0,1),new Vec3(1,0,0));
        NativeVectors unit=new NativeVectors(){public Vec3 normalize(Vec3 v){return v;}public double dot(Vec3 a,Vec3 b){return a.x()*b.x()+a.y()*b.y()+a.z()*b.z();}};
        Capture old=new Capture();Layout oldLayout=module.render(old,frame(false,19,unit));eq(oldLayout.height(),18.5,"null-location entries still reserve height");check(oldLayout.drawn()==1&&old.draws.size()==2,"null location skips before line translation");
        check(((Literal)old.draws.get(0).text()).value().equals("<"),"pre20 negative side arrow");check(old.draws.get(1).color()==0xffa5a5a5,"half duration 165 brightness, alpha forced ff");
        check(old.translations.size()==2,"skip consumes no translate or color offset");
        Capture modern=new Capture();Layout modernLayout=module.render(modern,frame(false,20,unit));check(((Literal)modern.draws.get(0).text()).value().equals(">"),"version20 both dot signs reverse");
        eq(modern.draws.get(0).x(),modernLayout.placement().x()+61-4.25-1,"arrow right width/native gap");
        check(brightnessCases(),"fade source endpoints and NaN");
        nativeList.clear();check(!module.render(new Capture(),frame(false,20,unit)).visible(),"capture retains native list reference");
        module.capture(List.of(subtitle("needNormalize",0,new Vec3(1,0,0))),40,new Vec3(0,0,0),new Vec3(0,0,1),new Vec3(1,0,0));
        try{module.render(new Capture(),frame(false,20,null));throw new AssertionError("missing normalize accepted");}catch(NullPointerException expected){check(expected.getMessage().contains("normalize"),"explicit native normalization boundary");}
        module.setEnabled(false,true,null);module.setEnabled(true,true,null);check(!module.render(new Capture(),frame(false,20,unit)).visible(),"enable callback clears state");
        module.render(new Capture(),new Frame(true,false,true,1,20,321,181,true,null));eq(module.width(),0,"native subtitles off zero width even preview");eq(module.height(),0,"native subtitles off zero height");
        module.settings.x=17;module.settings.y=8;module.resetPosition();eq(module.settings.y,-25,"reset constructor offset");
        check(!module.render(new Capture(),new Frame(false,true,true,1,20,321,181,true,null)).visible(),"unknown supported predicate kept explicit");
        module.loadPosition(Map.of());eq(module.settings.y,0,"load missing y differs from reset -25");check(module.savePosition().isEmpty(),"zero offsets/default anchor omit position persistence");
        module.loadPosition(Map.of("x","3.25","y",-7.5,"position","topLeft"));eq(module.settings.x,3.25,"load numeric string x");eq(module.settings.y,-7.5,"load number y");
        check(module.settings.anchor==dev.lunarmodules.core.Anchor.TOP_LEFT,"load source anchor id");check(module.positionProperties().get("x").equals(6.5f)&&module.positionProperties().get("y").equals(-15f),"export position properties double offsets");
        check(module.savePosition().equals(Map.of("x",3.25f,"y",-7.5f,"position","topLeft")),"save raw offsets distinct from properties");
        module.loadPosition(Map.of("position","invalid"));check(module.settings.anchor==dev.lunarmodules.core.Anchor.BOTTOM_RIGHT,"invalid anchor falls back to constructor anchor");
        module.resetPosition();check(module.savePosition().equals(Map.of("y",-25f,"position","bottomRight")),"reset persists constructor nonzero y and anchor");
        List<Float> samples=new ArrayList<>();module.settings.backgroundEffect=new ColorEffect(){public boolean animated(){return true;}public int at(float offset){samples.add(offset);return 0xff102030;}};
        List<Float> borderSamples=new ArrayList<>();int[] corners={0xffff0000,0xff00ff00,0xff0000ff,0xffffffff};
        module.settings.borderEffect=new ColorEffect(){public boolean animated(){return true;}public int at(float offset){borderSamples.add(offset);return corners[(borderSamples.size()-1)%4];}};
        module.settings.border=true;Capture colors=new Capture();Layout colored=module.render(colors,frame(true,20,null));float bx=colored.placement().x(),by=colored.placement().y();
        check(samples.equals(List.of(bx+80f+by,bx+(by+80f))),"background preserves both width-based chroma sample expressions");
        check(borderSamples.equals(List.of(bx-.5f+(by+27.5f+.5f),bx+80f+.5f+(by+27.5f+.5f),bx+80f+.5f+(by-.5f),bx-.5f+(by-.5f))),"border samples expand by thickness instead of mesh expansion2t");
        check(colors.meshes.get(1).get(0).argb()==corners[0]&&colors.meshes.get(1).get(4).argb()==corners[1],"border clamps outer interpolation to source corner colors");
        module.settings.background=false;Capture noBackground=new Capture();module.render(noBackground,frame(true,20,null));check(noBackground.meshes.isEmpty(),"border draw remains nested under background");
        check(module.settings.backgroundColorHidden()&&!module.settings.borderColorHidden(),"source color UI conditions are independent");
        check(!module.render(new Capture(),new Frame(true,true,true,1,20,321,181,false,null)).visible(),"caller retains native HUD dispatcher gate");
        System.out.println("AudioSubtitlesTest PASS: "+checks+" source-derived assertions");
    }
    static boolean brightnessCases(){return AudioSubtitles.brightness(-.1)==255&&AudioSubtitles.brightness(0)==255&&AudioSubtitles.brightness(.5)==165&&AudioSubtitles.brightness(1)==75&&AudioSubtitles.brightness(2)==75&&AudioSubtitles.brightness(Double.NaN)==0;}
}
