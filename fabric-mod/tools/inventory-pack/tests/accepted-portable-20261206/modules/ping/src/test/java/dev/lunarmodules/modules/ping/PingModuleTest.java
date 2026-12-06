package dev.lunarmodules.modules.ping;

import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.UUID;

/** Expected fixtures follow original javap and Ping/PingHud/PingNametag method evidence. */
public final class PingModuleTest {
    private static int assertions;
    private static final UUID SELF = UUID.fromString("00000000-0000-4000-8000-000000000001");
    private static final UUID OTHER = UUID.fromString("00000000-0000-4000-8000-000000000002");
    private static final PingModule.Labels LABELS = () -> " ms";

    public static void main(String[] args) {
        sampling();
        spikes();
        formattingAndHud();
        colorSampling();
        rightAnchor();
        absoluteCoordinates();
        fractionalBounds();
        nametags();
        queuedProbe();
        System.out.println("PingModuleTest: " + assertions + " assertions passed");
    }

    private static void sampling() {
        PingModule ping = new PingModule();
        Environment env = new Environment();
        eq(false, ping.settings.enabled);
        eq(true, ping.hud.settings.hud.enabled);
        eq(false, ping.nametag.settings.enabled);
        eq("averaged", PingModule.Mode.AVERAGE.id());
        eq(-1, ping.displayedPing());
        env.ping = 100;
        ping.onTimerEvent(env, env, PingModule.ReplayValues.live(), 0);
        eq(1, env.requests);
        eq(100, ping.displayedPing());
        eq(List.of(100), ping.state().pendingSamples());
        env.ping = 150;
        for (int i = 0; i < 20; i++) ping.onTimerEvent(env, env, PingModule.ReplayValues.live(), 1000);
        eq(1, env.requests);
        eq(20, ping.state().timerCounter());
        ping.onTimerEvent(env, env, PingModule.ReplayValues.live(), 2000);
        eq(2, env.requests);
        eq(150, ping.displayedPing());
        nextSample(ping, env, 100, 3000);
        eq(116, ping.state().average()); // (100+150+100)/3 truncates
        eq(List.of(), ping.state().pendingSamples());
        ping.settings.pingMode = PingModule.Mode.AVERAGE;
        nextSample(ping, env, 400, 4000);
        eq(116, ping.displayedPing());
        ping.settings.averageSamples = 2;
        nextSample(ping, env, 200, 5000);
        eq(300, ping.displayedPing()); // separate batch [400,200], not a moving window
        eq(List.of(), ping.state().pendingSamples());

        PingModule zero = new PingModule();
        env = new Environment();
        env.ping = 0;
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 0);
        eq(0, zero.displayedPing());
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 1);
        eq(1, env.requests);
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 2);
        eq(2, env.requests);
        env.ping = -1;
        env.latencies.put(SELF, 72);
        zero.clear();
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 3);
        eq(72, zero.displayedPing());
        env.latencies.put(SELF, 0);
        zero.clear();
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 4);
        eq(-1, zero.displayedPing());
        eq(List.of(), zero.state().pendingSamples());
        int attempts = env.requests;
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 5);
        eq(attempts + 1, env.requests); // negative/unknown retries each event
        env.available = false;
        zero.onTimerEvent(env, env, PingModule.ReplayValues.live(), 6);
        eq(attempts + 1, env.requests);
        env.available = true;
        List<String> keys = new ArrayList<>();
        zero.onTimerEvent(env, env, (module, key, value) -> { keys.add(module + "/" + key); return 88; }, 7);
        eq(88, zero.displayedPing());
        eq(List.of("PING/ping"), keys);
        zero.settings.averageSamples = 2;
        zero.settings.pingMode = PingModule.Mode.AVERAGE;
        zero.clear();
        nextSample(zero, env, Integer.MAX_VALUE, 8);
        nextSample(zero, env, Integer.MAX_VALUE - 2L, 9);
        eq(-2, zero.displayedPing()); // original IADD overflow is retained
    }

    private static void spikes() {
        PingModule ping = new PingModule();
        Environment env = new Environment();
        env.ping = 100;
        ping.onTick(env, 0);
        eq(-1, ping.displayedPing());
        ping.clear();
        eq(100, ping.state().previousRawPing()); // clear omits this field in original bytecode
        env.ping = 120;
        ping.onTick(env, 100);
        eq(20, ping.state().spikePercent());
        eq(120, ping.displayedPing());
        eq(List.of(), ping.state().pendingSamples());
        ping.settings.pingSpikeDetection = true;
        eq("120 ms (+20%)", ping.format(120, true, null, LABELS).plainText());
        eq(-28416, ping.format(120, true, null, LABELS).runs().get(1).argb());
        env.ping = 121;
        ping.onTick(env, 5099);
        eq(20, ping.state().spikePercent());
        eq(120, ping.displayedPing()); // a subthreshold raw update doesn't replace latest
        ping.onTick(env, 5100);
        eq(-1, ping.state().spikePercent());
        eq(-1L, ping.state().spikeTime());
        env.ping = 242;
        ping.onTick(env, 5200);
        eq(100, ping.state().spikePercent());
        eq(-65536, ping.format(242, true, null, LABELS).runs().get(1).argb());
        env.ping = 121;
        ping.onTick(env, 5300);
        eq(-50, ping.state().spikePercent());
        eq("121 ms (-50%)", ping.format(121, true, null, LABELS).plainText());
        eq("121 ms", ping.format(121, false, null, LABELS).plainText());
        ping.onDisconnect();
        eq(-1, ping.displayedPing());
        eq(121, ping.state().previousRawPing());

        PingModule denominator = new PingModule();
        env.ping = 0;
        denominator.onTick(env, 0);
        env.ping = 100;
        denominator.onTick(env, 1);
        eq(-1, denominator.state().spikePercent());
        denominator.settings.mediumSpikeThreshold = 1;
        denominator.settings.pingSpikeDetection = true;
        env.ping = 99;
        denominator.onTick(env, 2);
        eq(-1, denominator.state().spikePercent()); // -1% collides with the source sentinel
        eq("99 ms", denominator.format(99, true, null, LABELS).plainText());
    }

    private static void formattingAndHud() {
        PingModule ping = new PingModule();
        eq("... ms", ping.format(-1, true, null, LABELS).plainText());
        eq("42 ms", ping.format(42, true, null, LABELS).plainText());
        int[] input = {-1, 0, 64, 65, 119, 120, 249, 250};
        int[] colors = {-171, -11141291, -11141291, -171, -171, -43691, -43691, -5636096};
        for (int i = 0; i < input.length; i++) eq(colors[i], ping.numberColor(input[i]));
        ping.settings.dynamicPingColor = false;
        eq(-171, ping.numberColor(0));
        eq(0xff123456, ping.format(42, true, 0x00123456, LABELS).runs().get(0).argb());
        ping.settings.pingShowMs = false;
        eq("...", ping.format(-2, true, null, LABELS).plainText());
        ping.settings.pingShowMs = true;

        RecordingCanvas canvas = new RecordingCanvas();
        var layout = ping.hud.render(canvas, LABELS, (module, key, value) -> 50, 800, 600);
        eq("Ping: 50 ms", layout.text().plainText());
        eq(56.0f, layout.placement().width());
        eq(74.0f, layout.nextWidth()); // 8 padding + 11 glyphs * 6
        eq(5.0f, layout.textY());
        eq(-5.0f, layout.textX()); // original centers using previous width 56
        eq(0, canvas.depth);
        ping.hud.settings.hud.background = false;
        ping.hud.settings.hud.border = true;
        canvas.fills.clear();
        layout = ping.hud.render(canvas, LABELS, (module, key, value) -> 50, 800, 600);
        eq("[Ping: 50 ms]", layout.text().plainText());
        eq(0.0f, layout.textX());
        eq(1.0f, layout.textY());
        eq(82.0f, layout.nextWidth());
        eq(10.0f, layout.nextHeight());
        eq(4, canvas.fills.size()); // border survives background=false
        eq(71.0f, canvas.fills.get(0).x());
        ping.settings.showPingPrefix = false;
        ping.hud.settings.iconMode = true;
        ping.hud.settings.overridePingTextColor = true;
        ping.hud.settings.pingTextColor = 0x00123456;
        ping.hud.settings.dynamicIconColor = true;
        canvas.fills.clear();
        layout = ping.hud.render(canvas, LABELS, (module, key, value) -> 300, 800, 600);
        eq("[300 ms]", layout.text().plainText());
        eq(3, layout.activeBars());
        eq(18.0f, layout.textY());
        eq(28.0f, layout.nextHeight());
        eq(14, canvas.fills.size()); // four border quads + five shadow/main pairs
        eq(0xff123456, layout.text().runs().get(1).argb());
        eq(1.0f, canvas.fills.get(5).width()); // local units under the original 2x bar transform
        eq(2.0f, canvas.fills.get(5).height());
        eq(-171, canvas.fills.get(5).color());
        eq(-10461088, canvas.fills.get(13).color());
        int[] pings = {-1, 0, 149, 150, 299, 300, 599, 600, 999, 1000};
        int[] bars = {0, 5, 5, 4, 4, 3, 3, 2, 2, 1};
        for (int i = 0; i < pings.length; i++) eq(bars[i], PingHud.activeBars(pings[i]));
    }

    private static void nametags() {
        PingModule ping = new PingModule();
        Environment env = new Environment();
        List<PingModule.RichText> lines = new ArrayList<>();
        var other = new PingNametag.Player(OTHER, "Steve", null, false, false);
        var event = new PingNametag.Event(false, other, lines);
        eq(true, ping.nametag.onNametag(event, env, false, LABELS));
        eq("Ping: 0 ms", lines.get(0).plainText()); // source's absent player-info branch
        env.latencies.put(OTHER, -20);
        lines.clear();
        ping.nametag.onNametag(event, env, false, LABELS);
        eq("Ping: 0 ms", lines.get(0).plainText());
        ping.nametag.settings.pingAbove = false;
        env.latencies.put(OTHER, 85);
        ping.nametag.onNametag(event, env, false, LABELS);
        eq("Ping: 85 ms", lines.get(0).plainText());
        eq(2, lines.size());
        eq(false, ping.nametag.onNametag(new PingNametag.Event(true, other, lines), env, false, LABELS));
        eq(false, ping.nametag.onNametag(new PingNametag.Event(false,
                new PingNametag.Player(OTHER, "Steve", null, false, true), lines), env, false, LABELS));
        eq(false, ping.nametag.onNametag(new PingNametag.Event(false,
                new PingNametag.Player(OTHER, "Steve", "npc-red", false, false), lines), env, false, LABELS));
        ping.settings.pingPrefix = "   ";
        lines.clear();
        ping.nametag.onNametag(event, env, false, LABELS);
        eq("85 ms", lines.get(0).plainText());
        lines.clear();
        ping.nametag.onNametag(new PingNametag.Event(false,
                new PingNametag.Player(SELF, "Me", null, true, true), lines), env, false, LABELS);
        eq("... ms", lines.get(0).plainText()); // own custom-name obfuscation doesn't suppress
        RecordingCanvas canvas = new RecordingCanvas();
        eq(46.0f, PingHud.draw(canvas, lines.get(0), 10, 20, true));
        eq("... ms", canvas.draws.get(0));
    }

    private static void colorSampling() {
        PingModule ping = new PingModule();
        ping.hud.settings.iconMode = true;
        ping.hud.settings.hud.background = false;
        ping.hud.settings.hud.brackets = false;
        List<Float> positions = new ArrayList<>();
        ping.hud.settings.pingIconColorEffect = position -> {
            positions.add(position); return 0xff000000 | (int) position;
        };
        RecordingCanvas canvas = new RecordingCanvas();
        ping.hud.render(canvas, LABELS, (id, key, value) -> 50, 800, 600);
        eq(List.of(10f, 7f, 8f, 5f, 12f, 8f, 10f, 6f, 14f, 9f, 12f, 7f,
                16f, 10f, 14f, 8f, 18f, 11f, 16f, 9f), positions);
        Gradient main = canvas.gradients.get(1);
        eq(0.0f, main.x());
        eq(5.0f, main.y());
        eq(0xff000008, main.tl());
        eq(0xff000005, main.tr());
        Gradient shadow = canvas.gradients.get(0);
        eq(1.0f, shadow.x());
        eq(6.0f, shadow.y());
        eq(0xff000002, shadow.tl());
        eq(0xff000001, shadow.tr());

        PingModule dynamic = new PingModule();
        dynamic.hud.settings.iconMode = true;
        dynamic.hud.settings.dynamicIconColor = true;
        dynamic.hud.settings.hud.border = true;
        dynamic.settings.lowPingNumberColorEffect = position -> 0xff000000 | (int) position;
        List<Float> borderPositions = new ArrayList<>();
        dynamic.hud.settings.hud.borderColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { borderPositions.add(position); return 0xff000000 | (int) position; }
        };
        List<Float> backgroundPositions = new ArrayList<>();
        dynamic.hud.settings.hud.backgroundColorEffect = position -> {
            backgroundPositions.add(position); return 0xff123456;
        };
        canvas = new RecordingCanvas();
        var layout = dynamic.hud.render(canvas, LABELS, (id, key, value) -> 50, 800, 600);
        eq(List.of(216f, 216f), backgroundPositions); // 72 + 56 + 88
        eq(List.of(178f, 235f, 216f, 159f), borderPositions);
        eq(15, canvas.gradients.size()); // background, four border quads, ten bar quads
        eq(-11141291, layout.text().runs().get(1).argb()); // text still uses get(), not chroma
        eq(0xff000008, canvas.gradients.get(6).tl());
    }

    private static void queuedProbe() {
        List<Runnable> jobs = new ArrayList<>();
        int[] calls = {0};
        var requests = new PingModule.QueuedPingRequests(jobs::add, server -> { calls[0]++; throw new UnknownHostException("fixture"); });
        requests.enqueue(() -> 20);
        eq(0, calls[0]);
        eq(1, jobs.size());
        jobs.get(0).run();
        eq(1, calls[0]);
    }

    private static void rightAnchor() {
        PingModule ping = new PingModule();
        ping.settings.showPingPrefix = ping.settings.pingShowMs = false;
        ping.hud.settings.hud.anchor = Anchor.TOP_RIGHT;
        ping.hud.settings.hud.x = ping.hud.settings.hud.y = 0;
        ping.hud.settings.hud.background = ping.hud.settings.hud.brackets = false;
        RecordingCanvas canvas = new RecordingCanvas();
        var first = ping.hud.render(canvas, LABELS, (id, key, value) -> 7, 800, 600);
        eq(742.0f, first.placement().x()); // Ping's constructor explicitly starts at width 56
        eq(56.0f, first.placement().width());
        eq(7.0f, first.nextWidth());
        eq(791.0f, ping.hud.render(canvas, LABELS, (id, key, value) -> 7, 800, 600).placement().x());
        var changed = ping.hud.render(canvas, LABELS, (id, key, value) -> 120, 800, 600);
        eq(791.0f, changed.placement().x());
        eq(19.0f, changed.nextWidth());
        eq(779.0f, ping.hud.render(canvas, LABELS, (id, key, value) -> 120, 800, 600).placement().x());
    }

    /** C_04309 scale-only dispatcher + C_03163 absolute font origins, for every general offset. */
    private static void absoluteCoordinates() {
        float[][] offsets = {{0.125f, -23.875f, 1.25f, 0}, {-31.375f, 14.125f, 0.75f, 0}, {13.25f, -8.75f, 1.5f, 2}};
        for (Anchor anchor : Anchor.values()) for (float[] offset : offsets) {
            for (boolean background : new boolean[] {false, true}) for (boolean icon : new boolean[] {false, true}) {
                PingModule ping = new PingModule();
                ping.settings.pingPrefix = "P ";
                ping.settings.pingShowMs = false;
                var hud = ping.hud.settings.hud;
                hud.anchor = anchor;
                hud.x = offset[0]; hud.y = offset[1]; hud.scale = offset[2]; hud.positionGridFactor = offset[3];
                hud.background = background;
                hud.textShadow = !icon;
                ping.hud.settings.iconMode = icon;
                RecordingCanvas canvas = new RecordingCanvas();
                canvas.glyphWidth = 5.55f;
                canvas.quantized = true;
                float oldWidth = 56, oldHeight = 18;
                for (int value : new int[] {7, 120, 120}) {
                    canvas.clear();
                    HudPlacement source = HudPlacement.calculate(anchor, 853, 487, oldWidth, oldHeight,
                            offset[0], offset[1], offset[2]);
                    if (offset[3] > 0) source = source.pixelAligned(offset[3]);
                    var layout = ping.hud.render(canvas, LABELS, (id, key, live) -> value, 853, 487);
                    eq(source, layout.placement());
                    eq(new Push(0, 0, offset[2]), canvas.pushes.get(0));
                    float x = !background && !icon ? source.x()
                            : source.x() + oldWidth / 2.0f - layout.nextWidth() / 2.0f + 4.0f;
                    float y = source.y() + (icon ? 18.0f : background ? 5.0f : 1.0f);
                    eq(x, canvas.textCalls.get(0).x());
                    eq(y, canvas.textCalls.get(0).y());
                    float prefixWidth = canvas.textWidth("P ") + (background ? 0 : canvas.textWidth("["));
                    int numberIndex = background ? 1 : 2;
                    eq(x + prefixWidth, canvas.textCalls.get(numberIndex).x());
                    eq(y, canvas.textCalls.get(numberIndex).y());
                    Draw first = canvas.textCalls.get(0);
                    eq((float) (int) (first.x() + canvas.textWidth(first.text())) + (hud.textShadow ? 1 : 0), first.end());
                    if (background) {
                        eq(source.x(), canvas.gradients.get(0).x());
                        eq(source.y(), canvas.gradients.get(0).y());
                        eq(oldWidth, canvas.gradients.get(0).width());
                    }
                    if (icon) {
                        eq(List.of(new BarPush(source.x() + oldWidth / 2.0f, source.y())), canvas.barPushes);
                        int start = background ? 1 : 0;
                        for (int bar = 0; bar < 5; bar++) {
                            Gradient shadow = canvas.gradients.get(start + bar * 2);
                            Gradient main = canvas.gradients.get(start + bar * 2 + 1);
                            eq((float) (bar * 2), main.x());
                            eq((float) (5 - bar), main.y());
                            eq(1.0f, main.width());
                            eq((float) (2 + bar), main.height());
                            eq(main.x() + 1, shadow.x());
                            eq(main.y() + 1, shadow.y());
                        }
                    } else eq(List.of(), canvas.barPushes);
                    eq(0, canvas.depth);
                    oldWidth = layout.nextWidth(); oldHeight = layout.nextHeight();
                }
            }
        }
    }

    private static void fractionalBounds() {
        PingModule ping = new PingModule();
        ping.settings.showPingPrefix = ping.settings.pingShowMs = false;
        var hud = ping.hud.settings.hud;
        hud.x = 0.125f; hud.y = -23.875f; hud.scale = 1.25f;
        hud.border = true; hud.borderThickness = 0.7f;
        List<Float> border = new ArrayList<>(), background = new ArrayList<>();
        hud.borderColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { border.add(position); return 0xff123456; }
        };
        hud.backgroundColorEffect = position -> { background.add(position); return -1; };
        RecordingCanvas canvas = new RecordingCanvas();
        canvas.glyphWidth = 5.55f;
        var layout = ping.hud.render(canvas, LABELS, (id, key, value) -> 50, 853, 487);
        var p = layout.placement();
        float x0 = p.x() - 0.7f, y0 = p.y() - 0.7f;
        float x1 = p.x() + p.width() + 0.7f, y1 = p.y() + p.height() + 0.7f;
        eq(List.of(x0 + y1, x1 + y1, x1 + y0, x0 + y0), border);
        eq(false, Float.valueOf(x0 + y1).equals(p.x() - 0.7f + p.y() + p.height() + 0.7f));
        eq(List.of((p.x() + p.width()) + p.y(), p.x() + (p.y() + p.width())), background);
        float sourceX = p.x() + p.width() / 2 - layout.nextWidth() / 2 + 4;
        eq(sourceX, canvas.textCalls.get(0).x());
        eq(false, Float.valueOf(sourceX).equals(p.x() + layout.textX()));
        float t = 1.4f, left = p.x() - t, right = p.x() + p.width() + t;
        float top = p.y() - t, bottom = p.y() + p.height() + t;
        eq(new Fill(left, top, right - left, p.y() - top, 0xff123456), canvas.fills.get(1));
        eq(new Fill(left, p.y() + p.height(), right - left, bottom - (p.y() + p.height()), 0xff123456), canvas.fills.get(2));
        eq(new Fill(left, p.y(), p.x() - left, p.y() + p.height() - p.y(), 0xff123456), canvas.fills.get(3));
        eq(new Fill(p.x() + p.width(), p.y(), right - (p.x() + p.width()), p.y() + p.height() - p.y(), 0xff123456), canvas.fills.get(4));
        hud.borderColorEffect = null;
        canvas.clear();
        PingPainter.border(canvas, hud, p);
        eq(List.of(new Fill(left, top, right - left, p.y() - top, hud.borderColor),
                new Fill(left, p.y() + p.height(), right - left, bottom - (p.y() + p.height()), hud.borderColor),
                new Fill(left, p.y(), p.x() - left, p.y() + p.height() - p.y(), hud.borderColor),
                new Fill(p.x() + p.width(), p.y(), right - (p.x() + p.width()), p.y() + p.height() - p.y(), hud.borderColor)), canvas.fills);
    }

    private static void nextSample(PingModule ping, Environment env, long value, long now) {
        env.ping = value;
        int before = env.requests;
        for (int i = 0; i < 122 && env.requests == before; i++) ping.onTimerEvent(env, env, PingModule.ReplayValues.live(), now);
        if (env.requests == before) throw new AssertionError("No sample requested");
    }
    private static void eq(Object expected, Object actual) {
        assertions++;
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    private static final class Environment implements PingModule.NetworkProvider, PingModule.PingRequests {
        long ping;
        boolean available = true;
        int requests;
        final Map<UUID, Integer> latencies = new HashMap<>();
        public PingModule.ServerData currentServer() { return available ? () -> ping : null; }
        public UUID localPlayerId() { return SELF; }
        public OptionalInt playerLatency(UUID id) { return latencies.containsKey(id) ? OptionalInt.of(latencies.get(id)) : OptionalInt.empty(); }
        public void enqueue(PingModule.ServerData server) { requests++; }
    }
    private record Fill(float x, float y, float width, float height, int color) {}
    private record Gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) {}
    private record Draw(String text, float x, float y, float end) {}
    private record Push(float x, float y, float scale) {}
    private record BarPush(float centerX, float y) {}
    private static final class RecordingCanvas implements PingHud.IconCanvas {
        final List<Fill> fills = new ArrayList<>();
        final List<Gradient> gradients = new ArrayList<>();
        final List<String> draws = new ArrayList<>();
        final List<Draw> textCalls = new ArrayList<>();
        final List<Push> pushes = new ArrayList<>();
        final List<BarPush> barPushes = new ArrayList<>();
        float glyphWidth = 6;
        boolean quantized;
        int depth;
        void clear() { fills.clear(); gradients.clear(); draws.clear(); textCalls.clear(); pushes.clear(); barPushes.clear(); }
        public float textWidth(String text) { return text.length() * glyphWidth; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; pushes.add(new Push(x, y, scale)); }
        public void pushPingBars(float centerX, float y) { depth++; barPushes.add(new BarPush(centerX, y)); }
        public void pop() { depth--; }
        public void fill(float x, float y, float width, float height, int color) { fills.add(new Fill(x, y, width, height, color)); }
        public void gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) {
            gradients.add(new Gradient(x, y, width, height, tl, tr, br, bl));
            if (tl == tr && tr == br && br == bl) fill(x, y, width, height, tl);
        }
        public void text(String text, float x, float y, int color, boolean shadow) {
            draws.add(text);
            float end = x + textWidth(text);
            if (quantized) end = (int) end;
            textCalls.add(new Draw(text, x, y, end + (shadow ? 1 : 0)));
        }
        public float drawText(String text, float x, float y, int color, boolean shadow) {
            text(text, x, y, color, shadow);
            return textCalls.get(textCalls.size() - 1).end();
        }
    }
}
