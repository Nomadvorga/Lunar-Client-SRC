package dev.lunarmodules.modules.cps;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/** Boundary fixtures from C_02671 and Cps.C_03076.m_15366/m_15428. */
public final class CpsModuleTest {
    private static int checks;
    private static final ClickCounter.Input PLAYING = new ClickCounter.Input(false, true, false);

    public static void main(String[] args) {
        clickEvents();
        expiry();
        settingsAndText();
        render();
        System.out.println("CpsModuleTest: " + checks + " checks passed");
    }

    private static void clickEvents() {
        ClickCounter counter = new ClickCounter();
        counter.onMouse(down(0), PLAYING, 100);
        counter.onMouse(down(0), new ClickCounter.Input(false, true, true), 101);
        counter.onMouse(down(0), new ClickCounter.Input(false, false, false), 102);
        counter.onMouse(new ClickCounter.MouseEvent(0, 7, ClickCounter.Action.DOWN, true), PLAYING, 103);
        check(counter.left(false) == 4, "all DOWN clicks count, including cancellation and absent player");
        check(counter.left(true) == 2, "ignoreCancelled means non-using present player");
        check(counter.acceptedLeft() == 2, "accepted-list accessor");
        counter.onMouse(new ClickCounter.MouseEvent(0, 0, ClickCounter.Action.UP, false), PLAYING, 104);
        counter.onMouse(down(0), new ClickCounter.Input(true, true, false), 104);
        counter.onMouse(down(2), PLAYING, 104);
        check(counter.left(false) == 4, "UP, GUI, and non-primary buttons are ignored");
        counter.onMouse(down(1), new ClickCounter.Input(false, false, true), 104);
        check(counter.right() == 1 && counter.count(false, true) == 1, "right does not require player and is never filtered");
        check(counter.count(true, true) == 2, "selected filtered-left count");
        counter.clearLeft();
        check(counter.left(false) == 0 && counter.left(true) == 2, "native clearLeft leaves accepted list intact");
        counter.clearRight();
        check(counter.right() == 0, "native clearRight");
    }

    private static void expiry() {
        ClickCounter counter = new ClickCounter();
        counter.onMouse(down(0), PLAYING, 0);
        counter.onMouse(down(1), PLAYING, 0);
        counter.onTick(1000);
        check(counter.left(false) == 1 && counter.left(true) == 1 && counter.right() == 1,
                "exactly 1000ms old remains in every list");
        counter.onTick(1001);
        check(counter.left(false) == 0 && counter.left(true) == 0 && counter.right() == 0,
                "1001ms old expires");
        counter.onMouse(down(0), PLAYING, 2000);
        counter.onMouse(down(0), PLAYING, 1000);
        check(counter.left(false) == 2, "queries do not prune or assume ordered wall timestamps");
        counter.onTick(2501);
        check(counter.left(false) == 1 && counter.left(true) == 1, "removeIf expires out-of-order timestamps");
        counter.onTick(1000);
        check(counter.left(false) == 1, "clock moving backwards retains future timestamps");

        ClickCounter perElement = new ClickCounter();
        perElement.onMouse(down(0), PLAYING, 0);
        perElement.onMouse(down(1), PLAYING, 0);
        AtomicInteger reads = new AtomicInteger();
        perElement.onTick(() -> 1000 + reads.getAndIncrement());
        check(reads.get() == 3, "wall time read once per element across three lists");
        check(perElement.left(false) == 1 && perElement.left(true) == 0 && perElement.right() == 0,
                "separate predicate clock samples affect exact boundary");
    }

    private static void settingsAndText() {
        ClickCounter counter = new ClickCounter();
        CpsModule module = new CpsModule(counter, CpsModule.ReplayValues.LIVE, () -> "KPS");
        check(!module.settings.hud.enabled && !module.settings.rightClick(), "disabled native defaults");
        check(module.settings.showCPSText && !module.settings.reverseText && !module.settings.ignoreCancelledClicks,
                "native text/filter defaults");
        check(module.settings.lineColor == -14671840, "native lineColor");
        check(module.settings.hud.x == 10 && module.settings.hud.y == 103
                && module.settings.hud.anchor == Anchor.TOP_LEFT, "native placement defaults");
        check(CpsModule.SIZE.minWidth() == 40 && CpsModule.SIZE.width() == 56 && CpsModule.SIZE.maxWidth() == 62,
                "native background width range");
        equal("CPS", module.getId(), "native ID");
        click(counter, 0, 2);
        click(counter, 1, 3);
        equal("2 KPS", module.text(), "localized label is supplied");
        module.settings.setRightClick(true);
        check(counter.right() == 0, "enabling rightClick clears right list");
        click(counter, 1, 3);
        module.settings.setRightClick(true);
        check(counter.right() == 3, "unchanged option does not emit callback");
        equal("2  3 KPS", module.text(), "two spaces replace the drawn separator");
        module.settings.reverseText = true;
        equal("KPS 2  3", module.text(), "reverse text order");
        module.settings.showCPSText = false;
        equal("2  3", module.text(), "reverse without label has no extra leading space");
        module.settings.reverseText = false;
        equal("2  3", module.text(), "normal without label has no extra trailing space");
        module.settings.setRightClick(false);
        check(counter.right() == 0, "disabling rightClick also clears right list");
        equal("2", module.text(), "single count without label");
        module.settings.ignoreCancelledClicks = true;
        counter.onMouse(down(0), new ClickCounter.Input(false, true, true), 0);
        equal("2", module.text(), "source filter setting");

        List<String> keys = new ArrayList<>();
        CpsModule replay = new CpsModule(counter, (key, live) -> {
            keys.add(key + ":" + live);
            return key.equals("leftCPS") ? 100 : 9;
        }, () -> "CPS");
        equal("100 CPS", replay.text(), "left replay interception");
        check(keys.equals(List.of("leftCPS:3", "rightCPS:0")), "hidden right value is also intercepted");
    }

    private static void render() {
        ClickCounter counter = new ClickCounter();
        CpsModule module = new CpsModule(counter, CpsModule.ReplayValues.LIVE, () -> "CPS");
        module.settings.setRightClick(true);
        click(counter, 0, 1);
        click(counter, 1, 2);
        Canvas canvas = new Canvas();
        TextHudRenderer.Layout layout = module.render(canvas, 320, 240);
        equal("1  2 CPS", layout.text(), "displayed string");
        check(layout.placement().x() == 12 && layout.placement().y() == 105, "native anchor offset");
        check(layout.placement().width() == 56 && layout.placement().height() == 18, "native static geometry");
        check(canvas.texts.equals(List.of("1  2 CPS")), "actual text painted");
        check(canvas.fills.size() == 3, "background then separator shadow and separator");
        Fill shadow = canvas.fills.get(1), line = canvas.fills.get(2);
        near(27.700981, shadow.x, "shadow X from bytecode 2.04F divisor");
        near(26.950981, line.x, "separator X from bytecode");
        check(shadow.y == 110 && line.y == 109.5F, "shadow and line vertical offsets");
        check(line.width == 1 && line.height == 9 && line.color == -14671840, "source separator primitive");
        check(shadow.color == 1862270976, "source shadow color");
        check(canvas.depth == 0 && canvas.pushes == 2, "text and overlay scopes balance");

        module.settings.reverseText = true;
        canvas = new Canvas();
        module.render(canvas, 320, 240);
        near(50.950981, canvas.fills.get(2).x, "reverse label contributes its measured width");
        module.settings.showCPSText = false;
        canvas = new Canvas();
        module.render(canvas, 320, 240);
        near(38.950981, canvas.fills.get(2).x, "reverse hidden label contributes zero");

        List<String> replayKeys = new ArrayList<>();
        CpsModule replay = new CpsModule(counter, (key, live) -> {
            replayKeys.add(key);
            return key.equals("leftCPS") ? 100 : 9;
        }, () -> "CPS");
        replay.settings.setRightClick(true);
        canvas = new Canvas();
        replay.render(canvas, 320, 240);
        equal("100  9 CPS", canvas.texts.get(0), "replay text");
        near(20.950981, canvas.fills.get(2).x, "separator uses live one-digit left width despite replay 100");
        check(replayKeys.equals(List.of("leftCPS", "rightCPS", "leftCPS", "rightCPS")),
                "post-render measurement repeats both replay calls");

        module.settings.reverseText = false;
        module.settings.showCPSText = true;
        module.settings.hud.background = false;
        canvas = new Canvas();
        layout = module.render(canvas, 320, 240);
        equal("[1  0 CPS]", layout.text(), "brackets present without background; shared option cleared right list");
        check(canvas.fills.size() == 2, "only overlay primitives without background");
        near(28.911766, canvas.fills.get(1).x, "separator width uses unbracketed text and bracketed HUD dimensions");
        check(canvas.fills.get(1).y == 105, "no-background separator vertical location");

        module.settings.hud.textShadow = false;
        canvas = new Canvas();
        module.render(canvas, 320, 240);
        check(canvas.fills.size() == 1, "textShadow false removes separator shadow");

        List<Float> samples = new ArrayList<>();
        module.settings.lineColorEffect = position -> { samples.add(position); return 0xFF778899; };
        canvas = new Canvas();
        module.render(canvas, 320, 240);
        check(samples.size() == 2, "source line color has two samples");
        near(134.91177, samples.get(0), "first sample uses width in X");
        near(134.91177, samples.get(1), "second sample uses width, not height, in Y");
        check(canvas.gradients == 1, "color provider reaches gradient primitive");

        module.settings.setRightClick(false);
        canvas = new Canvas();
        module.render(canvas, 320, 240);
        check(canvas.fills.isEmpty() && canvas.pushes == 1, "right disabled skips overlay entirely");
    }

    private static ClickCounter.MouseEvent down(int button) {
        return new ClickCounter.MouseEvent(button, 0, ClickCounter.Action.DOWN, false);
    }
    private static void click(ClickCounter counter, int button, int count) {
        for (int i = 0; i < count; i++) counter.onMouse(down(button), PLAYING, 0);
    }
    private record Fill(float x, float y, float width, float height, int color) {}
    private static final class Canvas implements HudCanvas {
        final List<Fill> fills = new ArrayList<>();
        final List<String> texts = new ArrayList<>();
        int depth, pushes, gradients;
        public float textWidth(String text) { return text.length() * 6.0F; }
        public float fontHeight() { return 9.0F; }
        public void push(float x, float y, float scale) { depth++; pushes++; }
        public void pop() { depth--; }
        public void fill(float x, float y, float w, float h, int color) { fills.add(new Fill(x, y, w, h, color)); }
        public void text(String text, float x, float y, int color, boolean shadow) { texts.add(text); }
        public void gradient(float x, float y, float w, float h, int tl, int tr, int br, int bl) {
            gradients++;
            if (tl != tr || tl != br || tl != bl) throw new AssertionError("unexpected constant test color gradient");
            fill(x, y, w, h, tl);
        }
    }

    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(String expected, String actual, String message) { check(expected.equals(actual), message + ": " + actual); }
    private static void near(double expected, double actual, String message) { check(Math.abs(expected - actual) < 0.0001, message + ": " + actual); }
}
