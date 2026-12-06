package dev.lunarmodules.modules.glintcolorizer;

import dev.lunarmodules.core.ChromaColor;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.function.LongSupplier;
import javax.imageio.ImageIO;
import static dev.lunarmodules.modules.glintcolorizer.GlintColorizer.*;

public final class GlintColorizerTest {
    private static int assertions;
    private static void check(boolean ok, String why) { assertions++; if (!ok) throw new AssertionError(why); }
    private static void fails(Runnable run, Class<? extends Throwable> expected, String why) {
        try { run.run(); throw new AssertionError(why); } catch (Throwable failure) { check(expected.isInstance(failure), why + ": " + failure); }
    }
    private record Draw(int argb) {}
    private static final class Trace implements Backend {
        final List<Object> calls = new ArrayList<>();
        @Override public void execute(Command command) { calls.add(command); }
        void draw(int argb) { calls.add(new Draw(argb)); }
        long count(Object value) { return calls.stream().filter(value::equals).count(); }
    }
    private static final class Assets implements Textures {
        int opens, loads, releases, closes; boolean missing, broken, lookupFailure, undecodable;
        BufferedImage uploaded; String loadedId, openedId;
        @Override public Resource resource(String id) {
            opens++; openedId = id;
            if (lookupFailure) throw new IllegalStateException("fixture resource lookup failure");
            if (missing) return null;
            return () -> inputStream();
        }
        private InputStream inputStream() throws Exception {
            if (broken) throw new IOException("fixture decode failure");
            if (undecodable) return new ByteArrayInputStream(new byte[] {1, 2, 3});
            BufferedImage image = new BufferedImage(2, 1, BufferedImage.TYPE_INT_ARGB);
            image.setRGB(0, 0, 0x01102030); image.setRGB(1, 0, 0xFFFF8000);
            ByteArrayOutputStream bytes = new ByteArrayOutputStream(); ImageIO.write(image, "png", bytes);
            return new ByteArrayInputStream(bytes.toByteArray()) { @Override public void close() { closes++; } };
        }
        @Override public boolean loadTexture(String id, BufferedImage image) { loads++; loadedId = id; uploaded = image; return false; }
        @Override public void releaseTexture(String id) { releases++; check(Objects.equals(loadedId, id), "release original resource identity"); }
    }
    private static GlintColorizer module(int sourceVersion, boolean special) { return new GlintColorizer(new Version(sourceVersion, special), new TextureState()); }
    private static Frame frame(LongSupplier millis) { return new Frame(300, 200, () -> 0, millis); }
    private static Event event(Kind kind, Trace t, boolean modern, boolean player) {
        return new Event(kind, t::draw, null, new Entity() {
            public boolean implementsC00777() { return player; }
            public int ticksExisted() { return 10; }
        }, null, modern, .5f, false);
    }
    private static void evidence() throws Exception {
        for (String line : Files.readAllLines(Path.of("evidence/reference-sha256.tsv"))) {
            String[] pair = line.replace("\ufeff", "").split("\t");
            check(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Path.of(pair[1])))).equals(pair[0]), "reference hash " + pair[1]);
        }
        String ledger = Files.readString(Path.of("evidence/ledger.extract.tsv"));
        check(ledger.contains("MISMATCH") && ledger.contains("m_16510") && ledger.contains("122 instructions vs compiled 121"), "mismatch not promoted");
        String bytecode = Files.readString(Path.of("evidence/GlintColorizer.named.javap.txt"));
        check(bytecode.contains("34: invokestatic") && bytecode.contains("java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;") && bytecode.contains("37: invokedynamic"), "actual original missing-resource concatenation");
        check(bytecode.contains("if_icmple") && bytecode.contains("long 4873l"), "darkness boundary and period bytecode");
    }
    private static void defaultsAndGates() {
        GlintColorizer m = module(5, false); Settings s = m.settings(); Trace t = new Trace();
        check(!m.enabled() && s.showGlint && s.useLunarEquation && s.overrideArmorGlint && s.overrideItemGlint, "enable and boolean defaults");
        check(s.itemGlintLunarColor.argb() == -865854977 && s.armorGlintLunar.argb() == -865854977, "lunar colors");
        check(s.itemGlintVanillaColor.argb() == -8372020 && s.armorGlintVanilla.argb() == -8372020 && s.glintColor.argb() == -8372020, "vanilla/hidden color defaults");
        Event e = event(Kind.ITEM, t, false, false); m.onRender(e, null, null, null); check(!e.cancelled && t.calls.isEmpty(), "disabled");
        m.setEnabled(true); e.cancelled = true; m.onRender(e, null, null, null); check(t.calls.isEmpty(), "already cancelled");
        e.cancelled = false; s.showGlint = false; m.onRender(e, null, null, null); check(e.cancelled, "showGlint cancels without any backend");
        check(s.colorsDisabled(), "conditional color UI"); s.showGlint = true;
        e = event(Kind.GUI, t, true, true); m.onRender(e, null, null, null); check(!e.cancelled, "modern context left to native hook");
        e = new Event(Kind.ITEM, null, null, null, null, false, 0, false); m.onRender(e, null, null, null); check(!e.cancelled, "missing draw callback");
        e = event(Kind.EQUIPPED_ARMOR, t, false, false); m.onRender(e, null, null, null); check(!e.cancelled, "nonplayer armor");
        s.overrideItemGlint = false; e = event(Kind.GUI, t, false, true); m.onRender(e, null, null, null); check(!e.cancelled && !m.overridesItem(e), "item override toggle");
        s.overrideArmorGlint = false; check(!m.overridesArmor(event(Kind.EQUIPPED_ARMOR, t, false, true)), "armor override toggle");
        check(new Version(15, false).originalTexture().equals("textures/misc/enchanted_item_glint.png"), "version15 texture");
        check(new Version(16, false).originalTexture().equals("textures/misc/enchanted_glint_item.png"), "version16 texture");
        ItemModel model = new ItemModel() {}; ItemState itemState = new ItemState() {};
        Event payload = new Event(Kind.ITEM, t::draw, model, null, itemState, true, .25f, false);
        check(payload.model == model && payload.itemState == itemState && payload.contextPartialTicks == .25f, "C_00576/C_00468 native identities are retained with source payload roles");
        check(nativeGlintAllowed(new ShaderIntegration(false, true, true, Optional.of(false))), "absent shader integration allows native glint");
        check(nativeGlintAllowed(new ShaderIntegration(true, false, true, Optional.empty())), "no shaders bypasses shadow-pass gate; absent custom-item option is true");
        check(nativeGlintAllowed(new ShaderIntegration(true, true, false, Optional.of(true))), "non-shadow shader pass");
        check(!nativeGlintAllowed(new ShaderIntegration(true, true, true, Optional.of(true))), "shader shadow pass suppresses emission");
        check(!nativeGlintAllowed(new ShaderIntegration(true, false, false, Optional.of(false))), "custom-item useGlint=false suppresses emission");
    }
    private static void itemPass() {
        GlintColorizer m = module(5, false); Trace t = new Trace();
        long[] clock = {1500, 4873}; int[] read = {0};
        m.renderVanillaItem(t, frame(() -> clock[read[0]++]), t::draw, 0x80563412);
        List<Object> expected = List.of(
                new BindTexture("textures/misc/enchanted_item_glint.png"), new TextureParameter(3553, 10241, 9729), new TextureParameter(3553, 10240, 9729), new Blend(768, 1),
                Step.M_01252, Step.M_01245, new DepthMask(false), new DepthFunction(514), Step.M_01241, new MatrixMode(5890), Step.PUSH,
                new Scale(8, 8, 8), new Translate(.0625, 0, 0), new Rotate(-50, 0, 0, 1), new Draw(0x80563412), Step.POP,
                Step.PUSH, new Scale(8, 8, 8), new Translate(-0.0, 0, 0), new Rotate(10, 0, 0, 1), new Draw(0x80563412), Step.POP,
                new MatrixMode(5888), new Blend(770, 771), Step.M_01240, new DepthFunction(515), new DepthMask(true));
        check(t.calls.equals(expected), "complete original m_16506/m_16509 command order, transforms and restoration\n" + t.calls);
        check(read[0] == 2, "two separate system-time queries");
        GlintColorizer special = module(0, true); Trace a = new Trace(); special.renderVanillaItem(a, frame(() -> 1500), a::draw, 0x0B123456);
        check(a.calls.contains(new Scale(.125f, .125f, .125f)) && a.calls.contains(new Translate(4, 0, 0)), "special scale and reciprocal scrolling");
        check(a.count(new Draw(0x05123456)) == 2 && a.calls.get(3).equals(new Blend(770, 1)), "special integer half alpha");
        Trace wrap = new Trace(); m.renderVanillaItem(wrap, frame(() -> -1), wrap::draw, -1);
        float negative = (float) (-1L % 3000L) / 3000.0f / 8.0f;
        check(wrap.calls.contains(new Translate(negative, 0, 0)), "source negative remainder retained");
        fails(() -> m.renderVanillaItem(null, frame(() -> 0), x -> {}, -1), NullPointerException.class, "required render service");
    }
    private static void lunarAndArmor() {
        GlintColorizer m = module(5, false); Assets assets = new Assets(); Trace t = new Trace();
        check(darknessAlpha(0x80800000) == 95 && darknessAlpha(0xFFFFFFFF) == 0, "brightness squared, truncation, integer opacity order");
        m.renderLunarItem(t, assets, frame(() -> 0), t::draw, 0x80800000);
        check(t.count(new Draw(0x5F000000)) == 2 && t.count(new Draw(0x80800000)) == 2, "dark and additive item layers");
        check(t.calls.contains(new BlendSeparate(0, 771, 0, 771)) && t.calls.contains(new BlendSeparate(770, 1, 1, 1)), "lunar equation");
        check(t.calls.get(3) == Step.RAW_GL_PUSH_MATRIX && t.calls.get(t.calls.size() - 1) == Step.RAW_GL_POP_MATRIX, "raw surrounding matrix stack");
        Trace ten = new Trace(); m.renderLunarItem(ten, assets, frame(() -> 0), ten::draw, 0x0A000000);
        check(ten.count(new Draw(0x0A000000)) == 2, "darkness exactly10 omitted");
        Trace eleven = new Trace(); m.renderLunarItem(eleven, assets, frame(() -> 0), eleven::draw, 0x0B000000);
        check(eleven.count(new Draw(0x0B000000)) == 4, "darkness11 included");
        Trace armor = new Trace(); m.renderVanillaArmor(armor, () -> armor.draw(-1), 10.5f, 0x804080FF);
        check(armor.count(new Draw(-1)) == 2 && armor.count(Step.LOAD_IDENTITY) == 3, "armor pass count and texture reset");
        check(armor.calls.contains(new Color4((64 / 255.0f) * .76f, (128 / 255.0f) * .76f, .76f, 128 / 255.0f)), "armor normalized color times .76");
        check(armor.calls.contains(new Rotate(30, 0, 0, 1)) && armor.calls.contains(new Rotate(-30, 0, 0, 1)), "armor rotations");
        check(armor.calls.contains(new Translate(0, 10.5f * .001f * 20, 0)) && armor.calls.contains(new Translate(0, 10.5f * (.001f + .003f) * 20, 0)), "armor float operand order");
        check(armor.count(new Color4(1, 1, 1, 1)) == 2 && armor.calls.get(armor.calls.size() - 1) == Step.M_01247, "armor color and state restore");
        m.setEnabled(true); m.settings().useLunarEquation = false;
        Event event = event(Kind.EQUIPPED_ARMOR, armor, false, true); armor.calls.clear();
        m.onRender(event, frame(() -> 0), armor, null);
        check(event.cancelled && armor.count(new Draw(-1)) == 2, "event callback -1 exact");
        check(armor.calls.contains(new Translate(0, 10.5f * .001f * 20, 0)), "ticks plus partial tick time");
        m.settings().useLunarEquation = true; Trace itemEvent = new Trace(); Event item = event(Kind.GUI, itemEvent, false, false);
        m.onRender(item, frame(() -> 0), itemEvent, assets); check(item.cancelled && itemEvent.calls.stream().anyMatch(x -> x instanceof Draw), "actual item event callback");
        GlintColorizer special = module(0, true); Trace sp = new Trace(); special.renderLunarArmor(sp, new Assets(), frame(() -> 0), () -> sp.draw(-1), 1, 0x0B000000);
        check(sp.calls.contains(new BindTexture("textures/misc/enchanted_item_glint.png")) && sp.calls.contains(new Blend(770, 1)), "special lunar uses original texture for additive phase");
    }
    private static void texturesAndLifecycle() {
        Assets assets = new Assets(); GlintColorizer m = module(5, false);
        check(ALPHA_TEXTURE.equals(m.alphaTexture(assets)) && assets.loads == 1 && assets.closes == 0, "load; source leaves stream ownership with native resource service");
        check(assets.uploaded.getRGB(0, 0) == 0x20202020 && assets.uploaded.getRGB(1, 0) == 0x7F7F7F7F, "mean RGB ignoring original alpha");
        m.alphaTexture(null); check(assets.opens == 1, "one cached attempt, ignored native false load result");
        m.onResourceReload(); m.alphaTexture(assets); check(assets.opens == 1, "disabled reload not subscribed");
        m.setEnabled(true); m.onResourceReload(); m.alphaTexture(assets); check(assets.loads == 2, "<=5 reload rebuilds");
        m.close(); check(assets.releases == 0, "module disable doesn't delete global texture");
        m.textureState().close(); m.textureState().close(); check(assets.releases == 1, "runtime disposal releases once");
        GlintColorizer special = module(0, true); Assets spec = new Assets(); special.alphaTexture(spec);
        check(spec.uploaded.getRGB(0, 0) == 0x20FFFFFF && spec.uploaded.getRGB(1, 0) == 0x7FFFFFFF, "special alpha with white RGB");
        GlintColorizer modern = module(16, false); Assets mod = new Assets(); modern.setEnabled(true); modern.alphaTexture(mod); modern.onResourceReload(); modern.alphaTexture(mod);
        check(mod.opens == 1 && mod.openedId.equals("textures/misc/enchanted_glint_item.png"), ">5 no reload subscriber");
        GlintColorizer missing = module(5, false); Assets no = new Assets(); no.missing = true;
        check(missing.alphaTexture(no) == null && missing.alphaTexture(null) == null && no.opens == 1, "missing resource caches null");
        check(missing.textureState().failure().equals("Couldn't find item glint resource: textures/misc/enchanted_item_glint.png"), "reconciled diagnostic payload");
        no.missing = false; missing.setEnabled(true); missing.onResourceReload(); check(missing.alphaTexture(no) == null && no.loadedId == null, "source reload doesn't recover null identity; exact native null upload target");
        GlintColorizer broken = module(5, false); Assets bad = new Assets(); bad.broken = true;
        check(broken.alphaTexture(bad) == null && broken.textureState().failure().contains("fixture decode failure"), "caught I/O failure");
        GlintColorizer lookup = module(5, false); Assets lookupBad = new Assets(); lookupBad.lookupFailure = true;
        fails(() -> lookup.alphaTexture(lookupBad), IllegalStateException.class, "resource lookup is outside image-read catch");
        check(lookup.textureState().attempted() && ALPHA_TEXTURE.equals(lookup.alphaTexture(null)), "source attempt flag latches before resource lookup failure");
        GlintColorizer decode = module(5, false); Assets invalidImage = new Assets(); invalidImage.undecodable = true;
        fails(() -> decode.alphaTexture(invalidImage), NullPointerException.class, "ImageIO null-result dereference is outside source catch");
        check(decode.textureState().attempted() && decode.textureState().failure() == null, "do not convert null decode result into a caught I/O failure");
        GlintColorizer fallback = module(5, false); fallback.setEnabled(true); Assets unavailable = new Assets(); unavailable.missing = true;
        Trace trace = new Trace(); Event event = event(Kind.ITEM, trace, false, false); fallback.onRender(event, frame(() -> 0), trace, unavailable);
        check(event.cancelled && trace.calls.get(0).equals(new BindTexture("textures/misc/enchanted_item_glint.png")), "actual source vanilla fallback on absent alpha resource");
        fails(() -> module(5, false).alphaTexture(null), NullPointerException.class, "required resource service");
    }
    private static void cosmeticAndConfig() {
        GlintColorizer m = module(0, true); Trace t = new Trace(); m.settings().itemGlintLunarColor = new ColorOption(0x0B000000);
        m.renderLegacyCosmeticLunar(t, new Assets(), frame(() -> 1500), t::draw);
        check(t.count(new Draw(0x0B000000)) == 1 && t.count(new Draw(0x05000000)) == 1, "specialized cosmetic one layer per equation phase");
        check(t.count(new Scale(.25f, .25f, .25f)) == 1 && t.calls.contains(new Translate(2, 0, 0)), "cosmetic does not use item scale");
        t.calls.clear(); m.renderLegacyCosmeticVanilla(t, frame(() -> 1500), t::draw);
        check(t.calls.contains(new BlendSeparate(768, 1, 1, 0)) && t.count(new Draw(new java.awt.Color(.38f, .19f, .608f, 1).getRGB())) == 2, "source vanilla cosmetic equation and default color");
        fails(() -> module(6, false).renderLegacyCosmeticLunar(null, null, null, null), UnsupportedOperationException.class, "cosmetic version gate");
        m.setEnabled(true); m.settings().glintColor = new ColorOption(0x80FF0000, true, 1, ChromaColor.Type.SHIFT);
        Frame cyan = new Frame(300, 200, () -> 5_000_000_000L, () -> 0);
        check(m.nativeGlintColor(cyan) == 0x8000FFFF, "modern native color chroma/time hook");
        Properties saved = m.save(); GlintColorizer copy = module(0, true); copy.load(saved);
        check(saved.equals(copy.save()), "all options including hidden glintColor round trip"); copy.load(new Properties()); check(saved.equals(copy.save()), "missing keys retained");
        copy.resetOptions(); check(!copy.enabled() && copy.settings().glintColor.argb() == -8372020, "reset");
    }
    public static void main(String[] args) throws Exception {
        evidence(); defaultsAndGates(); itemPass(); lunarAndArmor(); texturesAndLifecycle(); cosmeticAndConfig();
        System.out.println("GlintColorizerTest PASS: " + assertions + " source-derived assertions; MISMATCH retained; no native/client execution");
    }
}
