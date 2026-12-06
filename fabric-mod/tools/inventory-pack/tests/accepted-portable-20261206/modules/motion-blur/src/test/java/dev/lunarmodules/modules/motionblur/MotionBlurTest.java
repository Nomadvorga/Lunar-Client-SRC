package dev.lunarmodules.modules.motionblur;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static dev.lunarmodules.modules.motionblur.GpuPipeline.*;
import static dev.lunarmodules.modules.motionblur.RecordingGpu.*;

public final class MotionBlurTest {
    static final class Slot implements MotionBlur.ShaderSlot {
        String name; boolean active, fail; int loads, stops;
        public boolean shaderActive() { return active; }
        public String shaderGroupName() { return name; }
        public void claimPostEffectSlot(String a, String b, String c) throws IOException {
            loads++; check(a.equals("minecraft:shaders/post/lunar_motionblur.json") && b.endsWith("lunar_motionblur_core.json") && c.equals("minecraft:lunar_motionblur_core"), "literal load IDs");
            if (fail) throw new IOException("load failed"); name = c; active = true;
        }
        public void stopUseShader() { stops++; active = false; name = null; }
    }
    static MotionBlur.Context context(boolean world, boolean screen, boolean rewind, boolean recorded, boolean replayMod) {
        return new MotionBlur.Context(world, screen, rewind, recorded, replayMod);
    }
    public static void main(String[] args) throws Exception {
        RecordingGpu gpu = new RecordingGpu(); Slot slot = new Slot(); MotionBlur m = new MotionBlur(gpu, assets(), slot, () -> frame(Profile.CORE,853,481,0));
        check(!m.settings().enabled() && m.settings().value() == 5 && m.settings().type() == MotionBlur.Type.V3, "original defaults");
        MotionBlur.Context normal = context(true,false,false,false,false);
        m.onRenderEvent(normal); m.render(frame(Profile.CORE, 10, 10, 0)); check(slot.loads == 0 && gpu.commands.isEmpty(), "disabled listener/render");
        m.enabled(true); m.onRenderEvent(context(false,false,false,false,false)); check(slot.loads == 0, "world absent");
        m.onRenderEvent(context(true,true,false,false,false)); check(slot.loads == 0, "screen gate");
        m.onRenderEvent(context(true,false,false,false,true)); check(slot.loads == 0, "ReplayMod suppresses clean apply");
        m.onRenderEvent(normal); check(slot.loads == 1 && m.ownsShader(), "initial load");
        m.render(frame(Profile.CORE, 853, 481, 0)); check(gpu.draws == 3, "history effect and two blits");
        check(gpu.uniforms.get(0).get(":Phosphor").equals(List.of(.5f,2f,0f)), "V3 vec3 uniform");
        m.onRenderEvent(normal); check(slot.loads == 1, "owned effect is not reloaded");
        m.value(10, context(true,true,false,false,false)); check(m.dirty(), "GUI option defers");
        m.onRenderEvent(context(true,true,false,false,true)); check(!m.dirty(), "dirty bypasses both GUI and ReplayMod gate");
        m.render(frame(Profile.CORE, 853, 481, 0)); check(gpu.uniforms.get(0).get(":Phosphor").equals(List.of(1f,2f,0f)), "deferred uniform propagated without history reset");
        m.type(MotionBlur.Type.V1, normal); m.render(frame(Profile.CORE,853,481,0));
        near(gpu.uniforms.get(0).get(":Phosphor").get(0), .99f); check(gpu.uniforms.get(0).get(":Phosphor").get(1) == 0, "V1 exact ID");
        near(MotionBlur.phosphor(1, MotionBlur.Type.V1), .72f);
        near(MotionBlur.phosphor(10, MotionBlur.Type.V2), 1f-.99f); near(MotionBlur.phosphor(1, MotionBlur.Type.V2), .9f);
        near(MotionBlur.phosphor(10, MotionBlur.Type.V3), 1);
        failure(() -> m.value(0,normal), IllegalArgumentException.class);
        slot.active = false; slot.name = null;
        m.onRenderEvent(context(true,true,true,false,false)); check(slot.loads == 2, "recorded screen overrides live screen");
        slot.active = false; slot.name = null;
        m.onRenderEvent(context(true,false,true,true,false)); check(slot.loads == 2, "recorded GUI suppresses load");
        for (String name : List.of("MINECRAFT:SHADERS/POST/LUNAR_MOTIONBLUR.JSON", "minecraft:shaders/post/lunar_motionblur_core.json", "minecraft:lunar_motionblur_core", "minecraft:lunar_motionblur_core_v1_12_5")) {
            slot.active = true; slot.name = name; check(m.ownsShader(), "all literal case-insensitive aliases");
        }
        slot.name = "minecraft:some-other-shader"; m.enabled(false); check(slot.stops == 1, "disable stops active global shader even if foreign");
        MotionBlur copy = new MotionBlur(new RecordingGpu(),assets(),new Slot(), () -> frame(Profile.CORE,853,481,0)); copy.load(m.save(),context(false,true,false,false,false));
        check(copy.save().equals(m.save()), "config round trip"); copy.reset(context(false,true,false,false,false)); check(copy.settings().value() == 5 && copy.settings().type() == MotionBlur.Type.V3, "reset");
        Slot failureSlot = new Slot(); failureSlot.fail = true; MotionBlur broken = new MotionBlur(new RecordingGpu(),assets(),failureSlot, () -> frame(Profile.CORE,853,481,0));
        broken.enabled(true); failure(() -> broken.onRenderEvent(normal),IOException.class); check(!broken.dirty(), "source clears dirty before failed load");
        failureSlot.fail = false; broken.onRenderEvent(normal); check(failureSlot.loads == 2, "clean failure retries by absent shader");
        float[] current = {.2f,.4f,.6f,.1f}, previous = {.8f,.6f,.4f,1};
        float[] v1 = MotionBlur.shade(current,previous,.72f,MotionBlur.Type.V1); near(v1[0],.8f*.72f); near(v1[2],.6f);
        float[] v2 = MotionBlur.shade(current,previous,.25f,MotionBlur.Type.V2); near(v2[0],.65f); near(v2[3],1);
        float[] v3 = MotionBlur.shade(current,previous,.5f,MotionBlur.Type.V3); near(v3[0],.8f*.475f+.2f*.525f);
        previous[3] = .2f; near(MotionBlur.shade(current,previous,1,MotionBlur.Type.V3)[0],.2f);
        for (Profile p : Profile.values()) {
            List<Pass> passes = MotionBlur.passes(p); verifyPipeline(passes,p,true);
            check(passes.get(1).output().endsWith("previous") && passes.get(2).output().equals("minecraft:main"), "history updated before presentation");
        }
        verifyVersionSwitch(MotionBlur.passes(Profile.LEGACY), MotionBlur.passes(Profile.POST_1_21_6), true);
        broken.invalidate(); check(broken.dirty(), "resource invalidation marks pending"); broken.onRenderEvent(normal);
        String shader=Files.readString(Path.of("evidence/resources/assets/minecraft/shaders/program/lunar_motionblur.fsh"));
        check(shader.contains("PrevTexel.a - 0.325") && shader.contains("factor * 0.95"), "V3 fixture operands from original shader");
        m.close(); copy.close(); broken.close();
        System.out.println("MotionBlurTest PASS: defaults/3 algorithms/uniforms/screens/rewind/ReplayMod/dirty/reset/6 profiles/history/resize/failures/restoration");
    }
}
