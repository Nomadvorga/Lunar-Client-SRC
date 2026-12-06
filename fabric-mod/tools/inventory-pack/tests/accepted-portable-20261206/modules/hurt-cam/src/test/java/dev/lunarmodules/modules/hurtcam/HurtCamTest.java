package dev.lunarmodules.modules.hurtcam;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class HurtCamTest {
    private static int checks;
    private static void check(boolean b,String why) { checks++; if(!b) throw new AssertionError(why); }
    private static void bits(float expected,float value,String why) { check(Float.floatToRawIntBits(expected)==Float.floatToRawIntBits(value),why); }
    public static void main(String[] args) throws Exception {
        HurtCam h=new HurtCam();
        check(HurtCam.ID.equals("HURT_CAM") && HurtCam.MODULE_ID.equals("hurt-cam"),"source identity");
        check(!h.settings.enabled && !h.settings.disableHurtCam && !h.settings.oldCameraTilt,"constructor booleans");
        bits(1,h.intensity(),"disabled neutral");
        h.settings.hurtShakingIntensity(.375f); bits(1,h.intensity(),"disabled ignores configured intensity");
        h.settings.disableHurtCam=true; bits(1,h.intensity(),"disabled ignores disable option");
        h.settings.enabled=true; bits(0,h.intensity(),"enabled disable wins");
        check(h.settings.intensityControlHidden(),"disable hides slider");
        h.settings.disableHurtCam=false; bits(.375f,h.intensity(),"source float unchanged");
        h.settings.hurtShakingIntensity(-1); bits(0,h.intensity(),"lower clamp");
        h.settings.hurtShakingIntensity(3); bits(2,h.intensity(),"upper clamp");
        h.settings.hurtShakingIntensity(Float.NaN); bits(2,h.intensity(),"Float.compare NaN clamps high");
        h.settings.hurtShakingIntensity(Float.NEGATIVE_INFINITY); bits(0,h.intensity(),"negative infinity");
        h.settings.hurtShakingIntensity(-0.0f); bits(0,h.intensity(),"boxed Float negative zero clamp");
        h.settings.oldCameraTilt=true; h.settings.enabled=false;
        check(h.oldCameraTiltOption(),"raw tilt setting has no invented enablement gate");
        Properties p=h.settings.save(); HurtCam copy=new HurtCam(); copy.settings.load(p);
        check(copy.settings.save().equals(p),"all exact keys round trip");
        copy.settings.load(new Properties()); check(copy.settings.oldCameraTilt,"partial load retains value");
        copy.settings.reset(); bits(1,copy.settings.hurtShakingIntensity(),"reset intensity");
        check(!copy.oldCameraTiltOption() && !copy.settings.enabled,"reset booleans");
        check(HurtCam.ALIASES.size()==4 && HurtCam.OLD_CAMERA_TILT_UI_VERSION==16,"aliases and exact unknown UI version ordinal");
        int[] calls={0}; h.attach(module->{ check(module==h,"typed hook binding"); return ()->calls[0]++; });
        boolean duplicate=false; try { h.attach(module->()->{}); } catch(IllegalStateException e) { duplicate=true; }
        check(duplicate,"duplicate attachment rejected"); h.close(); h.close(); check(calls[0]==1,"one cleanup");
        boolean missing=false; try { h.attach(null); } catch(NullPointerException e) { missing=true; } check(missing,"missing installer fails");
        String original=Files.readString(Path.of("evidence/source/HurtCam.java"));
        String bytecode=Files.readString(Path.of("evidence/bytecode/HurtCam.java.javap.txt"));
        check(original.contains("1.0F, 0.0F, 2.0F, 0") && original.contains(".m_26566(16)"),"local source operands");
        check(bytecode.contains("String HURT_CAM") && bytecode.contains("fconst_2"),"original static bytecode retained");
        System.out.println("HurtCamTest PASS: "+checks+" checks; hook truth table and persistence; no native camera execution.");
    }
}
