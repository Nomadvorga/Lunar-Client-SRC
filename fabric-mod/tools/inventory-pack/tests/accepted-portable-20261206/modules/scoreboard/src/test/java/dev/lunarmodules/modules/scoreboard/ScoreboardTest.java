package dev.lunarmodules.modules.scoreboard;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import static dev.lunarmodules.modules.scoreboard.Scoreboard.*;

public final class ScoreboardTest {
    private static int checks;
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static Score score(String name) { return new Score(name, new Component(name == null ? "null" : name), new Component("99"), new Component("9")); }
    private record Obj(Text displayName, List<Score> sortedScores, Team formatter) implements Objective {
        @Override public Team team(String player) { return formatter; }
    }
    private static final class TestBoard implements Board {
        Objective normal, colored;
        Integer color;
        boolean throwColored;
        final List<Integer> calls = new ArrayList<>();
        @Override public Integer localTeamColorIndex() { return color; }
        @Override public Objective objectiveInDisplaySlot(int slot) {
            calls.add(slot);
            if (slot != 1 && throwColored) throw new ArrayIndexOutOfBoundsException(slot);
            return slot == 1 ? normal : colored;
        }
    }
    private static Input input(Board board, int version, boolean legacy, boolean nick, boolean hide, boolean hypixel) {
        return new Input(true, board, legacy, version, nick, hide, hypixel, new ReplayGate(false, false, false, true), null);
    }
    private record Fill(float x, float y, float w, float h, int color) {}
    private record Draw(Text text, float x, float y, boolean shadow) {}
    private record Quad(float x, float y, float w, float h, int tl, int tr, int br, int bl) {}
    private static final class Recording implements Canvas {
        final List<Fill> fills = new ArrayList<>();
        final List<Draw> draws = new ArrayList<>();
        final List<Placement> transforms = new ArrayList<>();
        int pushes, pops, resets;
        int font = 9;
        final List<Fill> gradients = new ArrayList<>();
        final List<Quad> quads = new ArrayList<>();
        @Override public float textWidth(Text t) { return t.plainText().length() * 6; }
        @Override public float textWidth(String t) { return t.length() * 6; }
        @Override public int fontHeight() { return font; }
        @Override public double positionGridFactor() { return 1; }
        @Override public void push(float x, float y, float scale) { pushes++; transforms.add(new Placement(x, y, scale)); }
        @Override public void pop() { pops++; }
        @Override public void fill(float x, float y, float w, float h, int c) { fills.add(new Fill(x, y, w, h, c)); }
        @Override public void text(Text t, float x, float y, int c, boolean shadow) { draws.add(new Draw(t, x, y, shadow)); }
        @Override public void resetColor() { resets++; }
        @Override public void gradient(float x, float y, float w, float h, int tl, int tr, int br, int bl) {
            gradients.add(new Fill(x, y, w, h, tl));
            quads.add(new Quad(x, y, w, h, tl, tr, br, bl));
            if (tl == tr && tl == br && tl == bl) fills.add(new Fill(x, y, w, h, tl));
        }
    }
    public static void main(String[] args) throws Exception {
        Path refs = args.length == 0 ? Path.of("modules-deobf/modules/scoreboard/refs") : Path.of(args[0], "refs");
        if (args.length == 0 && !Files.isDirectory(refs)) refs = Path.of("refs");
        String owner = Files.readString(refs.resolve("original-owner.javap.txt"));
        String renderer = Files.readString(refs.resolve("original-renderer.javap.txt"));
        String mapping = Files.readString(refs.resolve("mapping-unit.tiny"));
        // Four original static accessors all return inherited mc; the ledger's two renamed methods are not logic.
        long accessors = owner.lines().filter(line -> line.startsWith("  static com.moonsworth.") && line.contains("(com.moonsworth.")).count();
        check(accessors == 4, "original method set contains four mc accessors");
        check(mapping.contains("m_16181") && mapping.contains("m_16182"), "mismatch methods resolved through mapping");
        check(renderer.contains("Iterables.skip") && renderer.contains("bridge$getSortedScores"), "original list/trim evidence");
        Settings settings = new Settings();
        check(settings.enabled && !settings.numbers && !settings.hideScoreboard && !settings.textShadow && !settings.border, "original booleans");
        check(settings.backgroundColor == 0x50000000 && settings.headerColor == 0x50000000 && settings.borderColor == 0x9f000000 && settings.borderThickness == .5f, "original color and border defaults");
        Scoreboard module = new Scoreboard(settings);
        Obj normal = new Obj(new Component("T"), List.of(score("A")), null);
        Obj colored = new Obj(new Component("Colored"), List.of(score("B")), null);
        TestBoard board = new TestBoard(); board.normal = normal; board.colored = colored; board.color = 2;
        check(module.prepare(input(board, 5, false, false, false, false), false) && module.selectedObjective() == colored && board.calls.equals(List.of(5)), "team color uses 3+index");
        board.calls.clear();
        check(module.prepare(input(board, 0, true, false, false, false), false) && module.selectedObjective() == normal && board.calls.equals(List.of(1)), "special legacy uses slot 1");
        board.calls.clear(); board.throwColored = true;
        check(module.prepare(input(board, 5, false, false, false, false), false) && module.selectedObjective() == normal && board.calls.equals(List.of(5, 1)), "invalid colored slot falls back");
        board.color = null; board.calls.clear();
        check(module.prepare(input(board, 5, false, false, false, false), false) && board.calls.equals(List.of(1)), "no team uses normal slot");
        board.normal = null;
        check(!module.prepare(input(board, 5, false, false, false, false), false), "no objective invisible");
        settings.hideScoreboard = true;
        check(!module.prepare(input(board, 5, false, false, false, false), true), "hideScoreboard precedes preview bypass");
        settings.hideScoreboard = false;
        check(!module.prepare(new Input(false, null, false, 5, false, false, false, new ReplayGate(false, false, false, true), null), true), "font gate precedes preview");
        check(module.prepare(input(null, 5, false, false, false, false), true), "preview bypasses board gate");

        Recording canvas = new Recording(); Input live = input(board, 5, false, false, false, false);
        Layout layout = module.measure(canvas, normal, live);
        check(layout.size().equals(new Size(32, 19)) && layout.rows().get(0).y() == 10, "bytecode width includes ': ' and measured score; baseline=height-font");
        module.paint(canvas, layout, 10, 20, STATIC_COLORS);
        check(canvas.fills.equals(List.of(new Fill(10, 20, 32, 9, 0x50000000), new Fill(10, 29, 32, 10, 0x50000000))), "separate header/body geometry and unmodified alpha");
        check(canvas.draws.size() == 3 && canvas.draws.get(0).x == 12 && canvas.draws.get(0).y == 30, "name first at inset 2");
        check(canvas.draws.get(1).text == normal.sortedScores().get(0).drawnScore() && canvas.draws.get(1).x == 36, "drawn score bridge differs from measurement bridge");
        check(canvas.draws.get(2).x == 23 && canvas.draws.get(2).y == 21 && !canvas.draws.get(2).shadow, "title centered above last row");
        check(canvas.resets == 1, "reset follows each name");
        settings.numbers = true;
        Layout hiddenNumbers = module.measure(new Recording(), normal, live);
        check(hiddenNumbers.size().width() == 23, "numbers=true subtracts capped 9 when rows wider");
        Recording hiddenDraw = new Recording(); module.paint(hiddenDraw, hiddenNumbers, 0, 0, STATIC_COLORS);
        check(hiddenDraw.draws.size() == 2, "numbers=true suppresses scores");
        Obj wideTitle = new Obj(new Component("1234567890"), List.of(score("A")), null);
        check(module.measure(new Recording(), wideTitle, live).size().width() == 66, "numbers=true title-dominated width gets +4");
        settings.numbers = false;
        List<Score> scores = new ArrayList<>(); scores.add(score(null)); scores.add(score("#hidden"));
        for (int i = 0; i < 18; i++) scores.add(score("P" + i));
        Layout trimmed = module.measure(new Recording(), new Obj(new Component("T"), scores, null), live);
        check(trimmed.rows().size() == 13 && trimmed.rows().get(0).score().playerName().equals("P5"), "original unfiltered count skips 5 of 18 names");
        check(trimmed.rows().get(0).y() > trimmed.rows().get(12).y(), "original sorted order painted from bottom upward");
        List<Score> pathological = new ArrayList<>();
        for (int i = 0; i < 16; i++) pathological.add(score("P" + i));
        for (int i = 0; i < 50; i++) pathological.add(score("#hidden" + i));
        Layout empty = module.measure(new Recording(), new Obj(new Component("T"), pathological, null), live);
        Recording emptyDraw = new Recording(); module.paint(emptyDraw, empty, 0, 0, STATIC_COLORS);
        check(empty.rows().isEmpty() && empty.size().height() == 10 && emptyDraw.draws.isEmpty() && emptyDraw.fills.isEmpty(), "skip beyond filtered list yields no title or backgrounds");
        settings.border = true; settings.textShadow = true;
        Recording border = new Recording(); module.paint(border, layout, 0, 0, STATIC_COLORS);
        check(border.gradients.subList(2, 6).equals(List.of(new Fill(-1, -1, 34, 1, 0x9f000000), new Fill(-1, 19, 34, 1, 0x9f000000),
                new Fill(-1, 0, 1, 19, 0x9f000000), new Fill(32, 0, 1, 19, 0x9f000000))) && border.draws.get(0).shadow,
                "original border extends outward at 2*thickness; text shadow path");
        check(Scoreboard.colorAt(0, 0, 10, 10, new int[]{0xff000000, 0xffffffff}, 5, 0) == 0xff808080, "original channel rounding");
        check(Scoreboard.colorAt(0, 0, 10, 10, new int[]{1, 2, 3, 4}, -1, 11) == 4, "original border corner interpolation clamps outer vertices");
        Placement place = module.placement(400, 200);
        check(place.x() == 366 && place.y() == 90.5f, "middle-right placement with 2px inset");
        List<Float> phases = new ArrayList<>();
        ColorSource chroma = new ColorSource() {
            @Override public int sample(String key, int configured, float phase) {
                phases.add(phase);
                return 0xff000000 | phases.size();
            }
            @Override public boolean animated(String key) { return true; }
        };
        Recording animated = new Recording();
        new Scoreboard(settings).paint(animated, layout, 10, 20, chroma);
        check(phases.equals(List.of(62f, 62f, 71f, 71f, 30f, 31f, 30f, 29f)),
                "original two-call backgrounds and border samples from previous 0x0 dimensions");
        check(animated.quads.get(0).equals(new Quad(10, 20, 32, 9, 0xff000001, 0xff000002, 0xff000002, 0xff000001)),
                "same-position samples remain independent for an advancing color clock");

        Component leaf = new Component("12/31/26");
        Component middle = new Component("", List.of(leaf), 0x123456, true);
        Component lobby = new Component("12/31/26 L12", List.of(middle), -1, false);
        check(module.formatName(null, lobby, input(board, 5, false, true, true, true)) == middle, "legacy lobby tree strips to first child");
        check(module.formatName(null, lobby, input(board, 6, false, true, true, true)) == leaf, "modern lobby tree strips another level");
        check(module.formatName(null, lobby, input(board, 6, false, true, true, false)) == lobby, "server gate");
        Component name = new Component("Name");
        check(module.formatName(player -> lobby, name, input(board, 6, false, true, true, true)) == leaf, "team formatting precedes lobby stripping");
        check(module.formatName(null, new Component("30/31/26 L12"), input(board, 6, false, true, true, true)).plainText().startsWith("30"), "literal regex excludes leading 3 month");
        try { module.formatName(null, new Component("12/31/26 L12"), input(board, 6, false, true, true, true)); throw new AssertionError("malformed component must fail"); }
        catch (IndexOutOfBoundsException expected) { checks++; }
        for (boolean replay : new boolean[]{false, true}) for (boolean ui : new boolean[]{false, true})
            for (boolean hide : new boolean[]{false, true}) for (boolean option : new boolean[]{false, true})
                check(new ReplayGate(replay, ui, hide, option).allowsRendering() == (!replay || !ui || option != hide), "replay truth table");
        int[] previewCalls = {0};
        PreviewFactory factory = (id, title, names, score) -> {
            previewCalls[0]++;
            check(id.equals("Lunar Client") && title.equals("\u00a7c\u00a7bLunar\u00a7r \u00a7lClient") && names.size() == 4 && score == 0, "original preview inputs");
            return normal;
        };
        Input preview = new Input(true, null, false, 5, false, false, false, new ReplayGate(false, false, false, true), factory);
        Recording previewCanvas = new Recording();
        Placement before = module.placement(400, 200);
        check(before.x() == 366 && before.y() == 90.5f, "persistent previous dimensions retained before render");
        check(module.render(previewCanvas, () -> preview, true, 400, 200, STATIC_COLORS) != null && previewCalls[0] == 1 && previewCanvas.pushes == previewCanvas.pops, "native preview factory and balanced paint");
        check(previewCanvas.draws.get(0).x == 368 && previewCanvas.draws.get(0).y == 101,
                "render aligns retained half-pixel middle anchor to original integer pixel grid");
        settings.anchor = dev.lunarmodules.core.Anchor.BOTTOM_CENTER_R;
        check(module.placement(400, 200).x() == 170 && module.placement(400, 200).y() == 179, "source alternate anchor arithmetic");
        Input blocked = new Input(true, null, false, 5, false, false, false, new ReplayGate(true, true, false, false), factory);
        check(module.render(new Recording(), () -> blocked, true, 400, 200, STATIC_COLORS) == null && previewCalls[0] == 1, "replay excludes preview before constructing native data");
        Settings frameSettings = new Settings();
        Scoreboard frames = new Scoreboard(frameSettings);
        board.normal = normal; board.color = null;
        Recording frameDraw = new Recording();
        frames.render(frameDraw, () -> live, false, 400, 200, STATIC_COLORS);
        frames.render(frameDraw, () -> live, false, 400, 200, STATIC_COLORS);
        check(frameDraw.draws.get(0).x == 400 && frameDraw.draws.get(0).y == 110
                && frameDraw.draws.get(3).x == 368 && frameDraw.draws.get(3).y == 101,
                "first frame uses 0x0 and next frame uses retained 32x19, rather than current measurement");
        frameSettings.anchor = dev.lunarmodules.core.Anchor.TOP_LEFT;
        check(frames.placement(400, 200).equals(new Placement(2, 2, 1)),
                "original fconst_2 defaults survive the incomplete recovered switch");
        geometryAudit();
        System.out.println("ScoreboardTest: " + checks + " checks passed; original method-set mismatch explicitly audited.");
    }

    private static void geometryAudit() {
        Settings settings = new Settings();
        Scoreboard module = new Scoreboard(settings);
        check(settings.x == 0 && settings.y == 0 && settings.scale == 1
                && settings.anchor == dev.lunarmodules.core.Anchor.MIDDLE_RIGHT
                && Settings.MIN_SCALE == .25f && Settings.MAX_SCALE == 5,
                "C_03156 constructor origin, anchor and inherited scale limits");
        check(module.size().equals(new Size(0, 0))
                && module.placement(400, 200).equals(new Placement(398, 100, 1)),
                "constructor retains zero dimensions until a completed paint");
        Input input = input(null, 31, false, false, false, false);
        Recording metrics = new Recording();
        Obj single = new Obj(new Component("T"), List.of(score("A")), null);
        Layout singleLayout = module.measure(metrics, single, input);
        check(module.size().equals(new Size(0, 0)), "measure does not overwrite prior dimensions");
        module.paint(metrics, singleLayout, 0, 0, STATIC_COLORS);
        settings.scale = 1.25f; settings.x = 7.5f; settings.y = -3.75f;
        // C_04309 original switch with retained 32x19, including distinct bottom-center anchors.
        float[][] positions = {{8,-1}, {150,-1}, {292,-1}, {8,67.5f}, {150,67.5f}, {292,67.5f},
                {8,136}, {164,136}, {136,136}, {292,136}};
        dev.lunarmodules.core.Anchor[] anchors = dev.lunarmodules.core.Anchor.values();
        for (int i = 0; i < anchors.length; i++) {
            settings.anchor = anchors[i];
            check(module.placement(400, 200).equals(new Placement(positions[i][0], positions[i][1], 1.25f)),
                    "source anchor/offset arithmetic at noninteger scale: " + anchors[i]);
        }
        settings.anchor = dev.lunarmodules.core.Anchor.TOP_LEFT;
        TestBoard board = new TestBoard(); board.normal = single;
        Recording scaled = new Recording();
        module.render(scaled, () -> input(board, 31, false, false, false, false), false, 400, 200, STATIC_COLORS);
        check(scaled.transforms.equals(List.of(new Placement(0, 0, 1.25f)))
                && scaled.draws.get(0).x == 10 && scaled.draws.get(0).y == 9
                && scaled.draws.get(2).x == 21 && scaled.draws.get(2).y == 0,
                "scale-only dispatcher emits absolute name/score/title coordinates");

        Settings plain = new Settings();
        Scoreboard rows = new Scoreboard(plain);
        Recording tallFont = new Recording(); tallFont.font = 11;
        Obj three = new Obj(new Component("T"), List.of(score("A"), score("BB"), score("CCC")), null);
        Layout layout = rows.measure(tallFont, three, input);
        rows.paint(tallFont, layout, 12.25f, 6.5f, STATIC_COLORS);
        check(layout.size().equals(new Size(44, 43)) && layout.rows().stream().map(Row::y).toList().equals(List.of(32f, 21f, 10f)),
                "rows use native font height, bottom-up order and fixed +10 height");
        check(tallFont.fills.equals(List.of(new Fill(12.25f, 4.5f, 44, 11, 0x50000000),
                new Fill(12.25f, 15.5f, 44, 32, 0x50000000))),
                "nonstandard font retains source header/body -1 offsets without normalizing their extents");
        check(tallFont.draws.get(0).x == 14.25f && tallFont.draws.get(0).y == 38.5f
                && tallFont.draws.get(2).y == 27.5f && tallFont.draws.get(4).y == 16.5f
                && tallFont.draws.get(5).x == 50.25f && tallFont.draws.get(6).x == 31.25f
                && tallFont.draws.get(6).y == 5.5f,
                "native row spacing, 2px name inset, score edge and title origin survive fractional coordinates");
        Recording thick = new Recording();
        Scoreboard.paintBorder(thick, 10.25f, 20.5f, 32, 19, 1.25f, new int[]{0x12345678});
        check(thick.gradients.equals(List.of(new Fill(7.75f, 18, 37, 2.5f, 0x12345678),
                new Fill(7.75f, 39.5f, 37, 2.5f, 0x12345678), new Fill(7.75f, 20.5f, 2.5f, 19, 0x12345678),
                new Fill(42.25f, 20.5f, 2.5f, 19, 0x12345678))),
                "fractional border expansion is exactly 2*thickness and preserves four-quad ownership");

        plain.border = true;
        List<String> calls = new ArrayList<>();
        Recording staticBorder = new Recording();
        rows.paint(staticBorder, layout, 0, 0, (key, configured, phase) -> { calls.add(key); return 0xffabcdef; });
        check(calls.equals(List.of("headerColor", "headerColor", "backgroundColor", "backgroundColor"))
                && staticBorder.quads.get(2).tl == plain.borderColor,
                "non-chroma border uses configured get() without invoking the spatial color sampler");
        List<Float> phases = new ArrayList<>();
        ColorSource chroma = new ColorSource() {
            @Override public boolean animated(String key) { return true; }
            @Override public int sample(String key, int configured, float phase) { phases.add(phase); return configured; }
        };
        new Scoreboard(plain).paint(new Recording(), singleLayout, 16777216f, -16777216f, chroma);
        check(phases.subList(4, 8).equals(List.of(0f, 0f, 0f, 0f)),
                "chroma endpoint grouping matches original fadd/fsub order before cancellation");
    }
}
