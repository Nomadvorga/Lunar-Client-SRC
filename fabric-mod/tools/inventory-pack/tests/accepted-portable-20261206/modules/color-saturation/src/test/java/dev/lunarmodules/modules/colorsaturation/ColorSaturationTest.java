package dev.lunarmodules.modules.colorsaturation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import static dev.lunarmodules.modules.colorsaturation.GpuPipeline.*;
import static dev.lunarmodules.modules.colorsaturation.RecordingGpu.*;

public final class ColorSaturationTest {
    static final class Slot implements ColorSaturation.ShaderSlot {
        String name; boolean active, fail; int loads, stops;
        public boolean shaderActive() { return active; }
        public String shaderGroupName() { return name; }
        public void claimPostEffectSlot(String a, String b, String c) throws IOException {
            loads++; check(a.equals("minecraft:shaders/post/lunar_colorsaturation.json") && b.endsWith("lunar_colorsaturation_core.json") && c.equals("minecraft:lunar_colorsaturation_core"), "load identities");
            if (fail) throw new IOException("load failed"); name = c; active = true;
        }
        public void stopUseShader() { stops++; active = false; name = null; }
    }
    static ColorSaturation.Context context(boolean world, boolean screen, boolean rewind, boolean replayMod, int version, boolean opt, boolean fast) {
        return new ColorSaturation.Context(world, screen, rewind, replayMod, version, opt, fast);
    }
    public static void main(String[] args) throws Exception {
        RecordingGpu gpu = new RecordingGpu(); Slot slot = new Slot(); AtomicLong time = new AtomicLong(20000);
        AtomicReference<ColorSaturation.Context> c = new AtomicReference<>(context(true,true,false,false,5,true,true));
        ArrayDeque<ColorSaturation.Task> tasks = new ArrayDeque<>(); int[] warning = {0};
        ColorSaturation m = new ColorSaturation(gpu,assets(),slot,c::get,tasks::add,
                key -> { check(key.equals("colorSaturationModFastRender"), "translation identity"); warning[0]++; }, time::get, () -> frame(Profile.CORE,853,481,0));
        check(!m.settings().enabled() && !m.settings().grayscale(), "enabled/grayscale defaults");
        for (ColorSaturation.Option option : ColorSaturation.Option.values()) near(m.settings().value(option),option.defaultValue());
        near(m.uniform(ColorSaturation.Option.HUE),0); near(m.uniform(ColorSaturation.Option.SATURATION),.5f);
        m.onRenderOrScreenEvent(); m.render(frame(Profile.CORE,20,10,0)); check(slot.loads == 0 && gpu.commands.isEmpty(), "disabled");
        m.enabled(true); check(m.dirty() && tasks.isEmpty(), "GUI enable marks dirty but does not schedule");
        m.onRenderOrScreenEvent(); check(slot.loads == 1 && !m.dirty() && warning[0] == 0, "dirty bypasses GUI; strict >20000 warning");
        m.render(frame(Profile.CORE,853,481,0));
        check(gpu.draws == 2 && gpu.uniforms.get(0).get(":Saturation").equals(List.of(.5f)), "effect and blit; normalized uniforms");
        int programs = gpu.createdPrograms;
        m.onRenderOrScreenEvent(); check(slot.loads == 1, "owned chain reused");
        m.value(ColorSaturation.Option.SATURATION,10); near(m.uniform(ColorSaturation.Option.SATURATION),.99f);
        m.grayscale(true); near(m.uniform(ColorSaturation.Option.SATURATION),0);
        m.grayscale(false); near(m.uniform(ColorSaturation.Option.SATURATION),.99f);
        m.value(ColorSaturation.Option.HUE,0); near(m.uniform(ColorSaturation.Option.HUE),0);
        failure(() -> m.value(ColorSaturation.Option.CONTRAST,Float.NaN),IllegalArgumentException.class);
        failure(() -> m.value(ColorSaturation.Option.CONTRAST,10.01f),IllegalArgumentException.class);
        time.set(20001); m.onRenderOrScreenEvent(); check(slot.loads == 2 && warning[0] == 1, "warning once threshold passed");
        m.render(frame(Profile.CORE,853,481,0)); check(gpu.createdPrograms == programs * 2, "color option update reloads chain");
        check(gpu.uniforms.get(2).get(":Saturation").equals(List.of(.99f)), "updated uniform after reload");
        time.set(40001); m.value(ColorSaturation.Option.HUE,1); m.onRenderOrScreenEvent(); check(warning[0] == 1, "exactly 20sec suppressed");
        time.set(40002); m.value(ColorSaturation.Option.HUE,2); m.onRenderOrScreenEvent(); check(warning[0] == 2, "20sec+1 warning");
        c.set(context(true,false,false,true,6,true,true)); slot.active = false; slot.name = null;
        m.onRenderOrScreenEvent(); int loads = slot.loads; check(!m.dirty(), "ReplayMod suppresses clean shader load");
        m.value(ColorSaturation.Option.BRIGHTNESS,7); check(tasks.size() == 1, "no GUI schedules callback");
        tasks.remove().run(); check(slot.loads == loads + 1 && warning[0] == 2, "scheduled dirty bypasses ReplayMod and version>5 suppresses warning");
        c.set(context(false,false,false,false,5,true,true)); m.value(ColorSaturation.Option.CONTRAST,8); tasks.remove().run();
        check(m.dirty(), "no-world callback keeps dirty");
        c.set(context(true,true,true,false,5,false,true)); m.value(ColorSaturation.Option.CONTRAST,9); check(tasks.size() == 1, "rewind schedules despite screen");
        tasks.remove().run(); check(!m.dirty() && warning[0] == 2, "absent optional bridge prevents warning");
        // Queued apply reads current world/enabled state at execution, as the original method reference does.
        m.value(ColorSaturation.Option.HUE,3); m.enabled(false);
        check(tasks.size() == 2 && slot.active, "disable schedules stop instead of immediate native call");
        int before = slot.loads; tasks.remove().run(); check(slot.loads == before, "queued apply observes disabled"); tasks.remove().run();
        check(slot.stops == 1 && !slot.active, "scheduled global stop");
        for (String name : List.of("MINECRAFT:SHADERS/POST/LUNAR_COLORSATURATION.JSON", "minecraft:shaders/post/lunar_colorsaturation_core.json", "minecraft:lunar_colorsaturation_core")) {
            slot.name = name; slot.active = true; check(m.ownsShader(), "case insensitive shader aliases");
        }
        Properties saved = m.save(); RecordingGpu gpu2 = new RecordingGpu(); Slot slot2 = new Slot();
        ColorSaturation copy = new ColorSaturation(gpu2,assets(),slot2,c::get,tasks::add,key -> {},time::get, () -> frame(Profile.CORE,853,481,0));
        copy.load(saved); check(copy.save().equals(saved), "config round trip"); copy.reset();
        check(!copy.settings().enabled() && !copy.settings().grayscale(), "reset booleans");
        for (ColorSaturation.Option option : ColorSaturation.Option.values()) near(copy.settings().value(option),option.defaultValue());
        Slot failed = new Slot(); failed.fail = true; c.set(context(true,true,false,false,6,false,false));
        ColorSaturation broken = new ColorSaturation(new RecordingGpu(),assets(),failed,c::get,tasks::add,key -> {},time::get, () -> frame(Profile.CORE,853,481,0));
        broken.enabled(true); failure(broken::onRenderOrScreenEvent,IOException.class);
        check(!broken.dirty(), "failed native load clears dirty before attempt");
        float[] source = {.2f,.4f,.8f,.25f}; float[] identity = ColorSaturation.shade(source,0,.5f,.5f,.5f);
        for (int i=0;i<3;i++) near(identity[i],source[i]); near(identity[3],1);
        float[] gray = ColorSaturation.shade(source,0,0,.5f,.5f);
        float expected = (float)Math.sqrt(.2f*.2f*.299f+.4f*.4f*.587f+.8f*.8f*.114f);
        for(int i=0;i<3;i++) near(gray[i],expected);
        float[] order = ColorSaturation.shade(new float[]{1,0,0,0},0,0,1,0);
        for(int i=0;i<3;i++) near(order[i],1.5f); // contrast first => .5; brightness then adds 1, no output clamp.
        float[] hue = ColorSaturation.shade(new float[]{1,0,0,0},1f/3f,.5f,.5f,.5f);
        near(hue[0],0); near(hue[1],1); near(hue[2],0);
        for (Profile profile : Profile.values()) {
            List<Pass> passes = ColorSaturation.passes(profile); verifyPipeline(passes,profile,false);
            check(passes.get(0).inputs().get(0).filter() == Filter.NATIVE_DEFAULT, "no invented linear filtering");
        }
        verifyVersionSwitch(ColorSaturation.passes(Profile.LEGACY), ColorSaturation.passes(Profile.POST_1_21_6), false);
        String shader = Files.readString(Path.of("evidence/resources/assets/minecraft/shaders/program/lunar_colorsaturation.fsh"));
        check(shader.indexOf("applyHue(outputColor") < shader.indexOf("outputColor.rgb - 0.5") && shader.contains("sqrt(color.r * color.r * 0.299"), "ordered source-derived HSBC fixtures");
        m.close(); copy.close(); broken.close();
        System.out.println("ColorSaturationTest PASS: keys/defaults/normalization/HSBC/grayscale/gates/scheduler/warnings/reset/6 profiles/resize/failure/restoration");
    }
}
