package dev.lunarmodules.modules.menublur;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;
import static dev.lunarmodules.modules.menublur.GpuPipeline.*;
import static dev.lunarmodules.modules.menublur.RecordingGpu.*;

public final class MenuBlurTest {
    static class ParentScreen {}
    static final class ChildScreen extends ParentScreen {}
    static final class Slot implements MenuBlur.ShaderSlot {
        boolean active, fail, missing; int loads, stops, missingMessages;
        public boolean shaderActive() { return active; }
        public boolean shaderGroupPresent() { return !missing; }
        public void missingShaderGroup(String module, String message) { check(module.equals("MenuBlur") && message.equals("Missing shaderGroup!"), "exact missing-group diagnostic"); missingMessages++; }
        public void claimPostEffectSlot(String a, String b, String c) throws IOException {
            check(a.equals("minecraft:shaders/post/menu_blur.json") && b.endsWith("menu_blur_core.json") && c.equals("minecraft:menu_blur_core"), "literal load identities");
            loads++; if (fail) throw new IOException("load failed"); active = true;
        }
        public void stopUseShader() { stops++; active = false; }
    }
    public static void main(String[] args) throws Exception {
        AtomicLong time = new AtomicLong(1000); RecordingGpu gpu = new RecordingGpu(); Slot slot = new Slot();
        MenuBlur module = new MenuBlur(gpu, assets(), slot, time::get, () -> frame(Profile.CORE,853,481,0));
        check(module.settings().enabled() && module.settings().blurStrength() == 4 && module.needsLoad(), "constructor defaults");
        for (MenuBlur.Category c : MenuBlur.Category.values()) check(module.settings().screen(c).enabled(), "screen toggle default");
        check(module.settings().screen(MenuBlur.Category.LUNAR).background() == 0, "Lunar background default");
        check(module.settings().screen(MenuBlur.Category.INVENTORY).background() == 1862270976, "inventory background default");
        module.render(frame(Profile.CORE, 853, 481, 0)); check(gpu.commands.isEmpty(), "not loaded => no GPU work");
        module.update(); check(slot.loads == 1 && !module.needsLoad(), "first update loads"); near(module.progress(), 0);
        time.set(1062); module.update(); near(module.progress(), (float) Math.pow(62 / 125.0f, 2));
        time.set(1124); module.update(); float last = module.progress(); near(last, (float) Math.pow(124 / 125.0f, 2));
        time.set(1125); module.update(); near(module.progress(), last);
        module.render(frame(Profile.CORE, 853, 481, 0)); check(gpu.draws == 4, "core three blur passes and blit");
        near(gpu.uniforms.get(0).get(":Progress").get(0), last);
        check(gpu.uniforms.get(0).get(":Radius").equals(List.of(4.0f)), "setting overrides graph Radius=12");
        module.blurStrength(20); module.render(frame(Profile.CORE, 853, 481, 0));
        check(slot.loads == 1 && gpu.uniforms.get(0).get(":Radius").equals(List.of(20.0f)), "live radius without reload");
        module.blurStrength(0); failure(() -> module.blurStrength(21), IllegalArgumentException.class);
        module.settings().screen(MenuBlur.Category.INVENTORY).registeredClasses().add(ParentScreen.class);
        check(module.matches(MenuBlur.Category.INVENTORY, new ChildScreen()), "superclass screen classification");
        check(!module.matches(MenuBlur.Category.LUNAR, new ChildScreen()), "unregistered screen");
        failure(() -> module.matchesAny(null), NullPointerException.class);
        module.settings().screen(MenuBlur.Category.INVENTORY).background(0xff804020);
        check(module.background(new ChildScreen()).orElseThrow() == 0x8f603018, "persistent alpha cap then .75 per-channel truncation");
        near(module.settings().screen(MenuBlur.Category.INVENTORY).alpha(), .75f);
        var inventory = module.settings().screen(MenuBlur.Category.INVENTORY);
        inventory.background(0xffff0000); inventory.chroma(true,40,dev.lunarmodules.core.ChromaColor.Type.WAVE);
        MenuBlur.ColorContext colors = new MenuBlur.ColorContext(853,481,() -> 0L);
        double period = (101.0f - 40) / 100.0f;
        int chroma = java.awt.Color.HSBtoRGB((float)((1334 * (2.0E7 * period)) / (1.0E10 * period) % 1.0),1,1);
        int expectedChroma = 143 << 24 | (int)((chroma >> 16 & 255)*.75f) << 16 | (int)((chroma >> 8 & 255)*.75f) << 8 | (int)((chroma & 255)*.75f);
        check(module.background(new ChildScreen(),colors).orElseThrow() == expectedChroma, "source WAVE position/time arithmetic and alpha truncation");
        failure(() -> module.background(new ChildScreen()),NullPointerException.class);
        inventory.chroma(false,40,dev.lunarmodules.core.ChromaColor.Type.WAVE);
        module.screenChanged(null); check(module.needsLoad() && slot.stops == 1, "screen-close unload");
        check(module.progress() == last, "expired timer is not reset by source stop branch");
        time.set(2000); module.update(); time.set(2062); module.update(); module.stop(); near(module.progress(), 0);
        check(module.startTime() == 0, "running stop resets timer");
        module.enabled(false); int loads = slot.loads; module.update(); module.render(frame(Profile.CORE, 1, 1, 0));
        check(slot.loads == loads, "disabled dispatch");
        module.enabled(true);
        int[] fill = new int[5];
        MenuBlur.BackgroundCanvas canvas = (x, y, w, h, argb) -> { fill[0]++; fill[1]=(int)x; fill[2]=(int)y; fill[3]=(int)w; fill[4]=(int)h; };
        module.consumeLunar(new MenuBlur.LunarConsumer(false, false, false, false, null, 20, 10), canvas); check(fill[0] == 0, "world gate");
        module.consumeLunar(new MenuBlur.LunarConsumer(true, false, false, false, null, 853, 481), canvas);
        check(fill[0] == 1 && fill[1] == 0 && fill[2] == 0 && fill[3] == 853 && fill[4] == 481, "actual background coordinates");
        module.consumeLunar(new MenuBlur.LunarConsumer(true, true, true, true, new ChildScreen(), 20, 10), canvas);
        check(!module.needsLoad() && fill[0] == 1, "recorded matching screen permits blur and suppresses fill");
        module.consumeLunar(new MenuBlur.LunarConsumer(true, true, true, false, new ChildScreen(), 20, 10), canvas);
        check(module.needsLoad(), "rewind permission denied stops shader");
        module.consumeLegacyLunar(new MenuBlur.LegacyLunarConsumer(false, false, false, false, false, 41, 23), canvas, null);
        check(fill[0] == 2 && fill[3] == 41 && fill[4] == 23, "legacy GUI consumer");
        module.browserTransition(false, true, false); check(module.needsLoad(), "browser transition cleanup");
        module.settings().screen(MenuBlur.Category.LUNAR).enabled(false); // literal lowercase comparison misses constructor's "Lunar"
        module.update(); check(!module.needsLoad(), "Lunar option toggle has no invented stop callback");
        Properties saved = module.save(); check(saved.getProperty("blurLunarBackground.chromaType").equals("wave"), "source chroma enum ID");
        MenuBlur second = new MenuBlur(new RecordingGpu(), assets(), new Slot(), time::get, () -> frame(Profile.CORE,853,481,0));
        second.load(saved); check(second.save().equals(saved), "exact option-key round trip"); second.reset();
        check(second.settings().enabled() && second.settings().blurStrength() == 4, "reset defaults");
        failure(() -> new MenuBlur(null, assets(), slot, time::get, () -> frame(Profile.CORE,853,481,0)), NullPointerException.class);
        Slot failed = new Slot(); failed.fail = true; MenuBlur unavailable = new MenuBlur(new RecordingGpu(), assets(), failed, time::get, () -> frame(Profile.CORE,853,481,0));
        failure(unavailable::update, IOException.class); check(unavailable.needsLoad() && unavailable.startTime() == time.get(), "load failure retains retry and starts timer");
        Slot missingGroup = new Slot(); missingGroup.missing = true; RecordingGpu noGroupGpu = new RecordingGpu();
        MenuBlur noGroup = new MenuBlur(noGroupGpu, assets(), missingGroup, time::get, () -> frame(Profile.CORE,853,481,0));
        noGroup.update(); check(!noGroup.needsLoad() && missingGroup.missingMessages == 1 && noGroupGpu.createdPrograms == 0, "missing group reports, no fabricated uniforms");
        long noGroupStart = noGroup.startTime(); noGroup.close(); check(noGroup.startTime() == noGroupStart, "no Progress handles => stop does not reset source timer");
        int beforeInvalidation = slot.loads; module.invalidate(); check(module.needsLoad(), "resource invalidation");
        module.update(); check(slot.loads == beforeInvalidation + 1, "resource invalidation reloads at next update");
        float[] a = {.1f,.2f,.3f,.2f}, b = {.4f,.5f,.6f,.5f}, c = {.7f,.8f,.9f,.8f};
        near(MenuBlur.shade(List.of(a,b,c), 4, .25f, Profile.LEGACY)[3], 1.5f);
        near(MenuBlur.shade(List.of(a,b,c), 4, .25f, Profile.CORE)[3], 1);
        near(MenuBlur.shade(List.of(a,b,c), 4, .25f, Profile.POST_1_21_2)[3], .5f);
        near(MenuBlur.shade(List.of(a), 0, 1, Profile.CORE)[0], .1f);
        for (Profile p : Profile.values()) {
            List<Pass> passes = MenuBlur.passes(p); verifyPipeline(passes, p, false);
            check(passes.size() == 4 && (p == Profile.LEGACY ? passes.get(3).program().fragment() != null : passes.get(3).program().fragment() == null), "source pass variants");
            check(passes.get(0).uniforms().get(0).values().equals(List.of(1f,0f)) && passes.get(1).uniforms().get(0).values().equals(List.of(0f,1f)), "horizontal then vertical");
            check(passes.get(0).inputs().get(0).filter() == (p == Profile.LEGACY ? Filter.NATIVE_DEFAULT : p == Profile.CORE ? Filter.NATIVE_USE_LINEAR_FILTER : Filter.LINEAR), "exact source filter declaration");
        }
        verifyVersionSwitch(MenuBlur.passes(Profile.LEGACY), MenuBlur.passes(Profile.POST_1_21_6), false);
        String shader = Files.readString(Path.of("evidence/resources/assets/minecraft/shaders/program/menu_blur.fsh"));
        check(shader.contains("floor(Radius * Progress)") && shader.contains("totalAlpha)"), "shader-derived radius and alpha fixtures");
        module.close(); second.close();
        System.out.println("MenuBlurTest PASS: settings/timing/screens/replay/graphs/shader math/6 profiles/resize/reload/failure/state restoration");
    }
}
