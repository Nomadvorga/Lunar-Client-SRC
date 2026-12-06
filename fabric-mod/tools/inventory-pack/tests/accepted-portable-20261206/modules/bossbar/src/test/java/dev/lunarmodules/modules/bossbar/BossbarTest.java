package dev.lunarmodules.modules.bossbar;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static dev.lunarmodules.modules.bossbar.Bossbar.*;

/** Fixtures cite original C_03062 methods, not a running client. Run from the module directory. */
public final class BossbarTest {
    private static int checks;
    private static void check(boolean value, String reason) {
        checks++;
        if (!value) throw new AssertionError(reason);
    }
    private static Boss boss(String id, boolean named, int ttl) {
        return new Boss(id, named ? Optional.of(new PlainText(id)) : Optional.empty(), ttl,
                new BarState(.5f, .25f, 123, "PURPLE", "PROGRESS"));
    }
    private static Input input(List<Boss> bosses, int version) {
        return new Input(bosses, version, new ReplayGate(false, false, false, true), 0x123456, 2);
    }
    private record Texture(String resource, float x, float y, int u, int v, int width, int height, int color) {}
    private record DrawnText(Text text, float x, float y, int color, boolean shadow) {}
    private record DrawnBar(Boss boss, float x, float y, float r, float g, float b) {}
    private static final class Recording implements Canvas {
        final List<Texture> textures = new ArrayList<>();
        final List<DrawnText> texts = new ArrayList<>();
        final List<DrawnBar> bars = new ArrayList<>();
        final List<Placement> transforms = new ArrayList<>();
        int pushes, pops, resets;
        double z;
        boolean failBar;
        @Override public float textWidth(Text text) { return ((PlainText)text).value().length() * 6; }
        @Override public double positionGridFactor() { return 2; }
        @Override public void push() { pushes++; }
        @Override public void pop() { pops++; }
        @Override public void transform(float x, float y, float scale) { transforms.add(new Placement(x, y, scale)); }
        @Override public void depth(double value) { z = value; }
        @Override public void text(Text t, float x, float y, int c, boolean s) { texts.add(new DrawnText(t, x, y, c, s)); }
        @Override public void texture(String r, float x, float y, int u, int v, int w, int h, int c) {
            textures.add(new Texture(r, x, y, u, v, w, h, c));
        }
        @Override public void bossBar(Boss b, float x, float y, float r, float g, float blue) {
            if (failBar) throw new IllegalStateException("bridge unavailable");
            bars.add(new DrawnBar(b, x, y, r, g, blue));
        }
        @Override public void resetColor() { resets++; }
    }
    public static void main(String[] args) throws Exception {
        Path refs = args.length == 0 ? Path.of("modules-deobf/modules/bossbar/refs") : Path.of(args[0], "refs");
        if (args.length == 0 && !Files.isDirectory(refs)) refs = Path.of("refs");
        String original = Files.readString(refs.resolve("original-renderer.javap.txt"));
        check(original.contains("float 19.0f") && original.contains("float 16.0f"), "original stride and reported height evidence");
        check(original.contains("sipush        182") && original.contains("bipush        79"), "original texture evidence");
        Settings settings = new Settings(1);
        check(settings.enabled && settings.renderBar && settings.renderBossText && !settings.customBossBar && settings.useMinecraftGUIScale && settings.anchor == dev.lunarmodules.core.Anchor.TOP_CENTER, "constructor defaults");
        check(settings.barColor == -898574 && new Settings(2).barColor == -1, "version-dependent original color");
        Bossbar module = new Bossbar(settings);
        check(module.size().equals(new Size(182, 16)), "initial HUD size");
        Boss permanent = boss("permanent", true, -1), absent = boss("absent", false, -1);
        Boss once = boss("once", false, 1), expired = boss("expired", true, 0), invalid = boss("invalid", true, -2);
        Input input = input(List.of(permanent, absent, once, expired, invalid), 1);
        check(module.prepare(input, false), "selection nonempty");
        check(module.selected().equals(List.of(permanent, once)), "m_15236 precedence permits unnamed positive TTL");
        check(once.remainingFrames() == 0 && permanent.remainingFrames() == -1, "TTL decrement in selection");
        check(module.prepare(input, false) && module.selected().equals(List.of(permanent)), "zero TTL removed next prepare");
        settings.renderBar = false;
        Boss unnamed = boss("unnamed", false, 3);
        module.prepare(input(List.of(unnamed, permanent), 1), false);
        check(module.selected().equals(List.of(permanent)) && unnamed.remainingFrames() == 3, "nameless bar not aged with bars off");
        settings.renderBossText = false;
        check(module.prepare(input(List.of(permanent), 1), false), "both options off still allows named selection");
        boolean[] cancelled = {false};
        module.interceptVanilla(v -> cancelled[0] = v);
        check(cancelled[0], "enabled handler cancels vanilla even if both paints off");
        settings.enabled = false; cancelled[0] = false;
        module.interceptVanilla(v -> cancelled[0] = v);
        check(!cancelled[0], "disabled handler absent");
        settings.enabled = true; settings.renderBar = true; settings.renderBossText = true;

        // m_15234: two backgrounds and a 183px full foreground, with no clamp to 182.
        Recording preview = new Recording();
        Boss sample = boss("sample", true, 2);
        module.prepare(input(List.of(sample), 18), true);
        module.paintPrepared(preview, input(List.of(sample), 18), 10, 20, true, STATIC_COLORS);
        check(sample.remainingFrames() == 2, "preview never ages live data");
        check(preview.textures.size() == 3 && preview.textures.get(0).equals(preview.textures.get(1)), "double background pass");
        Texture fill = preview.textures.get(2);
        check(fill.width == 183 && fill.u == 0 && fill.v == 79 && fill.y == 29 && fill.resource.equals(VANILLA_ICONS), "preview texture coordinates");
        check(preview.texts.get(0).x == 68 && preview.texts.get(0).color == 0x123456 && preview.texts.get(0).shadow, "font centering, bridge text color and shadow");
        check(module.size().equals(new Size(182, 18)), "preview changes reported height");
        Recording modern = new Recording();
        module.paintPrepared(modern, input(List.of(), 19), 0, 0, true, STATIC_COLORS);
        check(modern.textures.get(0).resource.equals(ICONS) && modern.textures.get(0).color == -1, "modern preview atlas and tint");
        settings.customBossBar = true; settings.barColor = 0xff123456;
        Recording custom = new Recording();
        module.paintPrepared(custom, input(List.of(), 1), 2, 3, true, (key, color, position) -> {
            check(position == 5 && key.equals("barColor"), "custom preview spatial color"); return color;
        });
        check(custom.textures.get(0).resource.equals(ICONS) && custom.textures.get(0).color == 0xff123456, "custom preview tint");

        Boss first = boss("A", true, -1), second = boss("B", true, -1);
        module.prepare(input(List.of(first, second), 22), false);
        Recording live = new Recording();
        module.paintPrepared(live, input(List.of(), 22), 5, 7, false, STATIC_COLORS);
        check(live.bars.size() == 2 && live.bars.get(0).y == 16 && live.bars.get(1).y == 35, "19px live stride");
        check(live.bars.get(0).boss.bar().progress() == .5f && live.bars.get(0).boss.bar().previousProgress() == .25f, "progress is passed losslessly to required bridge");
        check(live.bars.get(0).r == 0x12 / 255f && live.bars.get(0).g == 0x34 / 255f && live.bars.get(0).b == 0x56 / 255f, "RGB decomposition");
        check(live.z == -600 && live.pushes == live.pops && module.size().height() == 32, "version depth and 16px reported height");
        for (int version : new int[]{21, 30, 31}) {
            Recording draw = new Recording();
            module.paintPrepared(draw, input(List.of(), version), 0, 0, false, STATIC_COLORS);
            check(draw.z == (version == 21 ? 0 : version == 30 ? (double).015f : 1.5), "version depth " + version);
        }
        for (boolean replay : new boolean[]{false, true}) for (boolean ui : new boolean[]{false, true})
            for (boolean hide : new boolean[]{false, true}) for (boolean option : new boolean[]{false, true}) {
                ReplayGate gate = new ReplayGate(replay, ui, hide, option);
                check(gate.allowsRendering() == (!replay || !ui || option != hide), "replay gate truth table");
            }
        Recording hidden = new Recording();
        module.paintPrepared(hidden, new Input(List.of(), 31, new ReplayGate(true, true, false, false), -1, 1), 0, 0, false, STATIC_COLORS);
        check(hidden.pushes == 0 && hidden.bars.isEmpty(), "replay exclusion before painting");
        Placement p = module.placement(400, 200, input(List.of(), 1));
        check(p.scale() == .5f && p.x() == 309 && p.y() == 4, "original top-center 2px inset plus GUI-divided offset");
        settings.anchor = dev.lunarmodules.core.Anchor.BOTTOM_CENTER_L;
        Placement bottom = module.placement(400, 200, input(List.of(), 1));
        check(bottom.x() == 248 && bottom.y() == 368, "original bottom-center-left 30px offset and 2px bottom inset");
        settings.anchor = dev.lunarmodules.core.Anchor.TOP_CENTER;
        Recording broken = new Recording(); broken.failBar = true;
        try { module.paintPrepared(broken, input(List.of(), 31), 0, 0, false, STATIC_COLORS); throw new AssertionError("missing bridge must fail"); }
        catch (IllegalStateException expected) { check(broken.pushes == broken.pops, "matrix restored on bridge failure"); }

        Settings frameSettings = new Settings(31);
        frameSettings.anchor = dev.lunarmodules.core.Anchor.MIDDLE_CENTER;
        frameSettings.x = .25f; frameSettings.y = .25f;
        frameSettings.useMinecraftGUIScale = false; frameSettings.customBossBar = true;
        Bossbar frames = new Bossbar(frameSettings);
        Recording frameDraw = new Recording();
        Input frameInput = input(List.of(first, second), 31);
        List<Float> phases = new ArrayList<>();
        ColorSource clock = (key, configured, position) -> { phases.add(position); return configured; };
        frames.render(frameDraw, () -> frameInput, false, 400, 200, clock);
        check(frameDraw.bars.get(0).x == 109.5f && frameDraw.bars.get(0).y == 101.5f,
                "first render uses initial 182x16 dimensions and host half-pixel grid");
        check(phases.equals(List.of(202f, 202f, 202f, 221f, 221f, 221f)),
                "three RGB samples per row keep absolute aligned coordinates and 19px stride");
        frames.render(frameDraw, () -> frameInput, false, 400, 200, STATIC_COLORS);
        check(frameDraw.bars.get(2).y == 93.5f && frameDraw.transforms.equals(List.of(new Placement(0, 0, 1), new Placement(0, 0, 1))),
                "next render anchors against retained 32px height and scales without translating the color phase");
        frameSettings.useMinecraftGUIScale = true;
        Recording gui = new Recording();
        frames.render(gui, () -> frameInput, false, 400, 200, STATIC_COLORS);
        check(gui.bars.get(0).x == 310 && gui.bars.get(0).y == 194 && gui.transforms.get(0).scale() == .5f,
                "Minecraft GUI mode uses integer alignment instead of the host half-pixel grid");
        geometryAudit();
        System.out.println("BossbarTest: " + checks + " checks passed; native progress painter remains an adapter boundary.");
    }

    private static void geometryAudit() {
        Settings settings = new Settings(31);
        Bossbar module = new Bossbar(settings);
        check(settings.x == 0 && settings.y == 1 && settings.scale == 1
                && Settings.MIN_SCALE == .5f && Settings.MAX_SCALE == 1.5f,
                "C_03062 constructor offsets and custom scale limits");
        check(module.placement(400, 200, input(List.of(), 31)).equals(new Placement(309, 4, .5f)),
                "default top-center origin retains edge2, y1 and GUI divisor before first render");
        settings.useMinecraftGUIScale = false;
        settings.scale = 1.25f; settings.x = 7.5f; settings.y = -3.75f;
        // C_04309 original switch, with retained 182x16 and a 320x160 unscaled viewport.
        float[][] positions = {{8,-1}, {75,-1}, {142,-1}, {8,69}, {75,69}, {142,69},
                {8,139}, {14,139}, {136,139}, {142,139}};
        dev.lunarmodules.core.Anchor[] anchors = dev.lunarmodules.core.Anchor.values();
        for (int i = 0; i < anchors.length; i++) {
            settings.anchor = anchors[i];
            check(module.placement(400, 200, input(List.of(), 31))
                    .equals(new Placement(positions[i][0], positions[i][1], 1.25f)),
                    "source anchor/offset arithmetic at noninteger scale: " + anchors[i]);
        }
        settings.anchor = dev.lunarmodules.core.Anchor.TOP_LEFT;
        Recording preview = new Recording();
        module.render(preview, () -> input(List.of(), 31), true, 400, 200, STATIC_COLORS);
        check(preview.transforms.equals(List.of(new Placement(0, 0, 1.25f)))
                && preview.textures.get(0).equals(new Texture(ICONS, 8, 8, 0, 74, 182, 5, -1))
                && preview.textures.get(2).equals(new Texture(ICONS, 8, 8, 0, 79, 183, 5, -1)),
                "scale-only dispatcher keeps absolute atlas coordinates and y+9 without scalar padding");
        check(preview.texts.equals(List.of(new DrawnText(new PlainText("EnderDragon"), 66, -1, 0x123456, true))),
                "preview text uses x+(retainedWidth/2-fontWidth/2) with no scalar baseline adjustment");
        check(module.size().equals(new Size(182, 18)), "preview geometry retained on persistent instance");
        module.prepare(input(List.of(boss("A", true, -1), boss("BB", true, -1)), 31), false);
        Recording live = new Recording();
        module.paintPrepared(live, input(List.of(), 31), 10.25f, -2.5f, false, STATIC_COLORS);
        check(live.bars.get(0).x == 10.25f && live.bars.get(0).y == 6.5f
                && live.bars.get(1).y == 25.5f && live.texts.get(0).y == -2.5f && live.texts.get(1).y == 16.5f,
                "live fractional origins, bar/text gap and 19px row spacing survive unchanged");
        check(live.texts.get(0).x == 98.25f && live.texts.get(1).x == 95.25f
                && module.size().equals(new Size(182, 32)),
                "live names center individually while reported height stays 16 per boss");
    }
}
