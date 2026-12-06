package dev.lunarmodules.modules.damagetint;

import dev.lunarmodules.core.ChromaColor;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import static dev.lunarmodules.modules.damagetint.DamageTint.*;

public final class DamageTintTest {
    private static int assertions;
    private static void check(boolean ok, String why) { assertions++; if (!ok) throw new AssertionError(why); }
    private static void eq(float a, float b, String why) { check(Float.floatToIntBits(a) == Float.floatToIntBits(b), why + ": " + a + " != " + b); }
    private static void fails(Runnable task, Class<? extends Throwable> kind, String why) {
        try { task.run(); throw new AssertionError(why); } catch (Throwable t) { check(kind.isInstance(t), why + ": " + t); }
    }
    private record Sound(String resource, boolean repeat, float volume) {}
    private static final class Backend implements RenderBackend, SoundBackend {
        final List<Sound> sounds = new ArrayList<>();
        Pipeline pipeline; RenderType renderType; String texture; List<Vertex> vertices; Blit blit;
        public void drawQuad(Pipeline p, RenderType type, String tex, List<Vertex> v) { pipeline = p; renderType = type; texture = tex; vertices = v; }
        public void blitV1216(Blit value) { blit = value; }
        public void playSound(String resource, boolean repeat, float volume) { sounds.add(new Sound(resource, repeat, volume)); }
    }
    private static Player player(float health) { return new Player(health, 20, false, false); }
    private static Frame frame(Player p, int version, boolean world) { return new Frame(p, world, version, 641, 359, new Dimensions(517, 299), 641, 359, () -> 0); }
    private static DamageTint enabled() { DamageTint module = new DamageTint(new State()); module.setEnabled(true); return module; }
    private static void evidence() throws Exception {
        for (String line : Files.readAllLines(Path.of("evidence/reference-sha256.tsv"))) {
            String[] pair = line.replace("\ufeff", "").split("\t");
            String sha = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(pair[1]))));
            check(sha.equals(pair[0]), "reference SHA256 " + pair[1]);
        }
        String source = Files.readString(Path.of("reference/com/moonsworth/lunar/client/p_62/p_09/p_85/DamageTint.java.txt"));
        check(source.contains("17.0F + var3 * 3.0F") && source.contains("f_10557 > 0.5F") && source.contains("~C_04929.m_26624"), "source cadence/tint operands");
        String geometry = Files.readString(Path.of("reference/com/moonsworth/lunar/client/p_13/p_45/C_02046.java.txt"));
        check(geometry.contains("float var12 = 1.0F / var9") && geometry.contains(".m_01191(var2, var3 + var8, var4)"), "native geometry helper captured");
        check(Files.readString(Path.of("evidence/inventory-row.csv")).contains("\"VERIFIED\""), "source status");
        check(Files.readString(Path.of("evidence/DamageTint.named.javap.txt")).contains("ixor"), "original complement bytecode");
    }
    private static void defaultsAndState() {
        DamageTint m = new DamageTint(new State());
        check(!m.enabled() && m.settings().vignetteColor.argb() == -65536 && !m.settings().heartbeatAudio, "defaults");
        eq(m.settings().vignetteIntensity, 1, "intensity default"); eq(m.settings().heartbeatAudioVolume, 1, "volume default");
        check(m.settings().showVignetteBelow == 100, "threshold default");
        eq(m.state().healthFraction(), 1, "source initial health state");
        m.onTick(player(5), false, null); eq(m.state().healthFraction(), 1, "disabled tick subscription");
        check(!m.render(frame(player(5), 29, true), null), "disabled render subscription");
        m.setEnabled(true); m.onTick(player(5), false, null); eq(m.state().healthFraction(), .25f, "tick ratio");
        m.onTick(null, false, null); eq(m.state().healthFraction(), .25f, "null player preserves static ratio");
        m.setEnabled(false); m.setEnabled(true); eq(m.state().healthFraction(), .25f, "disable/enable preserve source static state");
        State shared = m.state(); DamageTint recreated = new DamageTint(shared); eq(recreated.state().healthFraction(), .25f, "explicit per-runtime static sharing");
        m.resetOptions(); eq(m.state().healthFraction(), .25f, "option reset does not reset static ratio");
        m.close(); check(!m.enabled(), "dispose subscription");
    }
    private static void heartbeat() {
        DamageTint m = enabled(); Backend b = new Backend(); m.settings().heartbeatAudio = true; m.settings().heartbeatAudioVolume = .25f;
        check(m.onTick(player(10), false, b), "exact half health sounds");
        check(m.state().heartbeatCountdown() == 47 && b.sounds.equals(List.of(new Sound(HEARTBEAT, false, .25f))), "native one-shot payload and source47 countdown");
        m.onTick(player(9), true, b); check(m.state().heartbeatCountdown() == 47, "pause freezes countdown"); eq(m.state().healthFraction(), .45f, "pause still updates ratio");
        m.settings().heartbeatAudio = false; m.onTick(player(10), false, b); check(m.state().heartbeatCountdown() == 47, "muted freezes countdown");
        m.settings().heartbeatAudio = true;
        m.onTick(new Player(5, 20, true, false), false, b); check(m.state().heartbeatCountdown() == 47, "creative freezes countdown");
        m.onTick(new Player(5, 20, false, true), false, b); check(m.state().heartbeatCountdown() == 47, "spectator freezes countdown");
        for (int i = 0; i < 47; i++) check(!m.onTick(player(10), false, b), "countdown decrements before next zero tick");
        check(m.state().heartbeatCountdown() == 0 && b.sounds.size() == 1, "47 decrements");
        check(m.onTick(player(10), false, b) && b.sounds.size() == 2, "period48 ticks at health10");
        DamageTint high = enabled(); high.settings().heartbeatAudio = true;
        check(!high.onTick(player(11), false, null) && high.state().heartbeatCountdown() == 50, ">half resets countdown before rejecting sound");
        DamageTint dead = enabled(); dead.settings().heartbeatAudio = true;
        check(!dead.onTick(player(0), false, null) && dead.state().heartbeatCountdown() == 17, "zero resets countdown before rejecting sound");
        DamageTint threshold = enabled(); threshold.settings().heartbeatAudio = true; threshold.settings().showVignetteBelow = 25;
        check(!threshold.onTick(player(5), false, null), "exact threshold suppresses heartbeat");
        threshold = enabled(); threshold.settings().heartbeatAudio = true; threshold.settings().showVignetteBelow = 26;
        check(threshold.onTick(player(5), false, b), "below threshold sounds");
        DamageTint unavailable = enabled(); unavailable.settings().heartbeatAudio = true;
        fails(() -> unavailable.onTick(player(5), false, null), NullPointerException.class, "required native sound service");
        DamageTint fractional = enabled(); fractional.settings().heartbeatAudio = true;
        fractional.onTick(player(5.25f), false, b); check(fractional.state().heartbeatCountdown() == 32, "float health truncates 32.75 to32");
    }
    private static void renderGeometry() {
        DamageTint m = enabled(); Backend old = new Backend(); m.settings().showVignetteBelow = 50; m.onTick(player(5), false, null);
        check(m.render(frame(player(20), 29, true), old), "render uses cached ratio, not frame health");
        int tint = 0xFF80FFFF;
        float rw = 1.0f / 641, rh = 1.0f / 359;
        List<Vertex> expected = List.of(new Vertex(0, 359, 0, 0.0f * rw, 359 * rh, tint),
                new Vertex(641, 359, 0, 641 * rw, 359 * rh, tint),
                new Vertex(641, 0, 0, 641 * rw, 0.0f * rh, tint), new Vertex(0, 0, 0, 0.0f * rw, 0.0f * rh, tint));
        check(old.vertices.equals(expected), "quad order, exact reciprocal UV arithmetic, z, complement/truncation");
        check(old.texture.equals(VIGNETTE) && old.renderType.equals(new RenderType("vignette", 256, false, false, false, false, false, false)) && old.pipeline.equals(PIPELINE), "actual render type, buffer size, texture state and resource");
        check(PIPELINE.uniforms().equals(List.of("ModelViewMat:MATRIX4X4", "ProjMat:MATRIX4X4", "ColorModulator:VEC4")), "inherited f_00784/f_00781 native uniforms");
        check(PIPELINE.sourceRgb() == 0 && PIPELINE.destRgb() == 769 && PIPELINE.sourceAlpha() == 0 && PIPELINE.destAlpha() == 769 && !PIPELINE.depthWrite(), "source multiplicative pipeline");
        Backend recent = new Backend(); check(m.render(frame(player(5), 30, true), recent), "version30 native blit branch");
        check(recent.blit.equals(new Blit(PIPELINE, VIGNETTE, 0, 0, 0, 0, 517, 299, 517, 299, tint)) && recent.vertices == null, "exact modern payload uses GUI dimensions");
        check(!m.render(frame(null, 29, true), null) && !m.render(frame(player(5), 29, false), null), "world/player gates");
        check(!m.render(frame(new Player(5, 20, true, false), 29, true), null), "creative render gate");
        check(!m.render(frame(new Player(5, 20, false, true), 29, true), null), "spectator render gate");
        m.onTick(player(10), false, null); check(!m.render(frame(player(5), 29, true), null), "exact threshold suppresses render");
        m.onTick(player(0), false, null); check(!m.render(frame(player(5), 29, true), null), "dead ratio suppresses render");
        m.settings().showVignetteBelow = 0; m.onTick(player(5), false, null); check(!m.render(frame(player(5), 29, true), null), "threshold0 suppresses positive health before divide");
        m.settings().showVignetteBelow = 100; m.settings().vignetteIntensity = 0; Backend zero = new Backend();
        check(m.render(frame(player(5), 29, true), zero) && zero.vertices.get(0).argb() == -1, "intensity0 still submits white multiplicative quad");
        m.settings().vignetteIntensity = 1; m.settings().vignetteColor = new ColorOption(0x010000FF);
        Backend blue = new Backend(); m.render(frame(player(5), 29, true), blue);
        check(blue.vertices.get(0).argb() == 0xFFFFFF40, "picker alpha ignored; blue floor191 then invert64");
        DamageTint negative = enabled(); negative.onTick(player(-1), false, null); Backend clamped = new Backend(); negative.render(frame(player(-1), 29, true), clamped);
        check(clamped.vertices.get(0).argb() == 0xFF00FFFF, "source intensity clamp to1");
        Frame missingGui = new Frame(player(5), true, 30, 641, 359, null, 641, 359, () -> 0);
        fails(() -> m.render(missingGui, recent), NoSuchElementException.class, "absent native GUI context preserves source orElseThrow exception");
        fails(() -> m.render(frame(player(5), 29, true), null), NullPointerException.class, "absent required rendering service");
    }
    private static void numericAndConfig() {
        check(multiplyRgb(0x12345678, 0) == 0x12000000 && multiplyRgb(0x12345678, 1) == 0x12345678, "helper0/1 branches");
        check(multiplyRgb(0x00102030, .5f) == 0x00081018 && multiplyRgb(0x00102030, Float.NaN) == 0, "channel truncation/NaN casts");
        DamageTint nan = enabled(); nan.onTick(new Player(0, 0, false, false), false, null); Backend b = new Backend();
        check(Float.isNaN(nan.state().healthFraction()) && nan.render(frame(player(0), 29, true), b) && b.vertices.get(0).argb() == -1, "source zero-max NaN path retained");
        DamageTint m = enabled(); m.settings().vignetteColor = new ColorOption(0x80FF0000, true, 1, ChromaColor.Type.SHIFT);
        m.onTick(player(5), false, null);
        Frame halfCycle = new Frame(player(5), true, 29, 641, 359, null, 641, 359, () -> 5_000_000_000L);
        Backend chroma = new Backend(); m.render(halfCycle, chroma);
        check(chroma.vertices.get(0).argb() == 0xFFFF4040, "chroma cyan at half-cycle, .75 strength, channel truncation");
        m.settings().heartbeatAudio = true; m.settings().heartbeatAudioVolume = .125f; m.settings().showVignetteBelow = 37;
        Properties saved = m.save(); DamageTint copy = new DamageTint(new State()); copy.load(saved); check(saved.equals(copy.save()), "all settings round trip");
        copy.load(new Properties()); check(saved.equals(copy.save()), "missing keys unchanged"); copy.resetOptions(); check(!copy.enabled() && copy.settings().showVignetteBelow == 100, "reset constructor options");
        copy.settings().showVignetteBelow = 101; fails(copy::save, IllegalArgumentException.class, "threshold upper bound");
        copy.settings().showVignetteBelow = 0; copy.settings().vignetteIntensity = Float.NaN; fails(copy::save, IllegalArgumentException.class, "nonfinite config rejected");
    }
    public static void main(String[] args) throws Exception {
        evidence(); defaultsAndState(); heartbeat(); renderGeometry(); numericAndConfig();
        System.out.println("DamageTintTest PASS: " + assertions + " source-derived assertions; no native/client execution");
    }
}
