package dev.lunarmodules.modules.hitcolor;

import dev.lunarmodules.core.ChromaColor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import static dev.lunarmodules.modules.hitcolor.HitColor.*;

public final class HitColorTest {
    private static int checks;
    static void check(boolean b,String why) { checks++; if(!b) throw new AssertionError(why); }
    static void bits(float a,float b,String why) { check(Float.floatToRawIntBits(a)==Float.floatToRawIntBits(b),why); }
    static final class RegistryState implements Registry {
        boolean suppress,overlayEnabled=true; HitColor module; public OverlayState overlayMod(){return new OverlayState(overlayEnabled,suppress);} public HitColor hitColor(){return module;}
    }
    static final class Event implements ArmorEvent {
        RenderKind kind=RenderKind.EQUIPPED_ARMOR; LivingEntity entity; boolean cancelled;
        public RenderKind kind(){return kind;} public LivingEntity entity(){return entity;} public void cancel(){cancelled=true;}
    }
    public static void main(String[] args) throws Exception {
        HitColor h=new HitColor(); RegistryState registry=new RegistryState(); registry.module=h;
        check(!h.settings.enabled && h.settings.shouldColorArmor,"default flags");
        check(h.settings.hitArmorColor==0x66990000 && h.settings.chromaSpeed()==40 && !h.settings.chroma,"quantized float constructor and chroma defaults");
        check(HitColor.ID.equals("HIT_COLOR") && ARMOR_EVENT_PRIORITY==130,"source identity/priority");
        int original=0x12345678;
        check(packedColor(original,null,null)==original,"null client passthrough");
        check(packedColor(original,()->null,null)==original,"null registry passthrough");
        check(packedColor(original,()->registry,null)==original,"disabled passthrough");
        registry.module=null; check(packedColor(original,()->registry,null)==original,"absent module passthrough");
        registry.suppress=true; check(packedColor(original,()->registry,null)==0xff000000,"overlay override precedes absent module");
        bits(1,h.red(.2f,registry,null),"suppressed red"); bits(1,h.green(.3f,registry,null),"suppressed green");
        bits(1,h.blue(.4f,registry,null),"suppressed blue"); bits(0,h.alpha(.5f,registry,null),"suppressed alpha");
        registry.suppress=false; registry.module=h;
        registry.suppress=true;registry.overlayEnabled=false;check(packedColor(original,()->registry,null)==original,"disabled OverlayMod ignores suppress option");registry.overlayEnabled=true;registry.suppress=false;
        bits(.2f,h.red(.2f,registry,null),"disabled float passthrough");
        check(h.convertedColor(null)==0xb20000ff,"private source fallback alpha77 ->178 ABGR");
        h.settings.enabled=true;
        check(packedColor(original,()->registry,null)==0x99000099,"default alpha inversion and R/B swap");
        bits(153/255.0f,h.red(0,registry,null),"default red"); bits(102/255.0f,h.alpha(0,registry,null),"default alpha");
        h.settings.hitArmorColor=0x12345678; check(h.convertedColor(null)==0xed785634,"asymmetric bytes fixture");
        h.settings.hitArmorColor=0x00112233; check(h.convertedColor(null)==0xff332211,"alpha zero inversion");
        h.settings.hitArmorColor=0xff112233; check(h.convertedColor(null)==0x00332211,"alpha255 inversion");
        Event e=new Event(); int[] deathReads={0};
        e.entity=new LivingEntity(){public int hurtTime(){return 1;}public float deathTime(){deathReads[0]++;return 0;}};
        h.onArmorRender(e); check(e.cancelled && deathReads[0]==0,"hurt short circuit and equipped cancellation");
        for(RenderKind kind:RenderKind.values()) for(int hurt:new int[]{-1,0,1}) for(float death:new float[]{-1,0,Float.MIN_VALUE,Float.NaN}) {
            Event test=new Event(); test.kind=kind; test.entity=new LivingEntity(){public int hurtTime(){return hurt;}public float deathTime(){return death;}};
            h.onArmorRender(test); check(test.cancelled==(kind==RenderKind.EQUIPPED_ARMOR && (hurt>0 || death>0)),"armor control-flow fixture");
        }
        e=new Event(); h.onArmorRender(e); check(!e.cancelled,"null entity");
        e.entity=new LivingEntity(){public int hurtTime(){return 1;}public float deathTime(){return 1;}};
        h.settings.shouldColorArmor=false; h.onArmorRender(e); check(!e.cancelled,"armor setting off");
        h.settings.shouldColorArmor=true; h.settings.enabled=false; h.onArmorRender(e); check(!e.cancelled,"disabled listener");
        h.settings.enabled=true; h.settings.chroma=true; h.settings.hitArmorColor=0x66ff0000;
        ColorContext clock=new ColorContext(320,180,()->0L); h.settings.chromaType=ChromaColor.Type.SHIFT;
        check(h.settings.sample(0,clock)==0x66ff0000,"deterministic SHIFT sample");
        h.settings.chromaSpeed(0); check(h.settings.chromaSpeed()==1,"chroma lower"); h.settings.chromaSpeed(101); check(h.settings.chromaSpeed()==100,"chroma upper");
        boolean missing=false; try { h.red(0,registry,null); } catch(NullPointerException ex){missing=true;} check(missing,"animated color requires actual time/resolution");
        missing=false; try { h.alpha(0,null,clock); } catch(NullPointerException ex){missing=true;} check(missing,"float hook keeps required registry");
        Properties saved=h.settings.save(); HitColor copy=new HitColor(); copy.settings.load(saved); check(copy.settings.save().equals(saved),"all setting fields persist");
        copy.settings.reset(); check(copy.settings.hitArmorColor==0x66990000 && !copy.settings.enabled && !copy.settings.chroma,"reset exact defaults");
        int[] closes={0}; h.attach((module,priority)->{check(module==h && priority==130,"hook installation priority");return ()->closes[0]++;}); h.close(); h.close(); check(closes[0]==1,"cleanup once");
        check(Files.readString(Path.of("evidence/source/HitColor.java")).contains("255 - C_04929.m_26595(var1)"),"local fixture origin");
        check(Files.readString(Path.of("evidence/bytecode/HitColor.java.javap.txt")).contains("sipush        130"),"static priority evidence");
        System.out.println("HitColorTest PASS: "+checks+" checks; color hooks and armor cancellation; native game consumers unexecuted.");
    }
}
