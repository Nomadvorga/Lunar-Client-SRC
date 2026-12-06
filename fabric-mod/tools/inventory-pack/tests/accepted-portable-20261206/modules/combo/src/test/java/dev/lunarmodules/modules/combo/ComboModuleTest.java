package dev.lunarmodules.modules.combo;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Fixtures derived from original m_19840/m_19841/m_19843 bytecode branches. */
public final class ComboModuleTest {
    private static int checks;
    private static final class Player implements ComboModule.PlayerEntity {
        // Every wrapper compares equal; source identity comparisons must still distinguish them.
        public boolean equals(Object other) { return other instanceof Player; }
        public int hashCode() { return 1; }
    }
    private static final class Mob implements ComboModule.Entity {}
    private static final Player TARGET = new Player();

    public static void main(String[] args) {
        statusEvents();
        hurtAndTimeout();
        replayAndRender();
        System.out.println("ComboModuleTest: " + checks + " checks passed");
    }

    private static ComboModule module() {
        return new ComboModule((key, arguments) -> key + Arrays.toString(arguments));
    }
    private static ComboModule.PlayerSnapshot player(ComboModule.Entity target, int time, int age, boolean hurt) {
        return new ComboModule.PlayerSnapshot(target, time, age, hurt);
    }
    private static void status(ComboModule module, ComboModule.Entity target, int time, int age, int status) {
        module.onEntityStatus(new ComboModule.EntityStatus(target, (byte) status), player(TARGET, time, age, false));
    }

    private static void statusEvents() {
        ComboModule module = module();
        check(!module.settings.hud.enabled, "native disabled default");
        check(module.settings.hud.x == -10 && module.settings.hud.y == 90
                && module.settings.hud.anchor == Anchor.TOP_RIGHT, "native placement defaults");
        check(ComboModule.SIZE.minWidth() == 46 && ComboModule.SIZE.maxWidth() == 62, "native width range");
        equal("COMBO", module.getId(), "native ID");
        status(module, TARGET, 0, 0, 2);
        check(module.combo() == 0, "initial zero attacker timestamp is already deduplicated");
        status(module, new Mob(), 1, 1, 2);
        check(module.combo() == 0 && module.lastAttackerTick() == 0, "non-player entity ignored");
        status(module, new Player(), 1, 1, 2);
        check(module.combo() == 0, "equal but distinct player wrapper does not match identity");
        module.onEntityStatus(new ComboModule.EntityStatus(TARGET, (byte) 2), null);
        module.onEntityStatus(new ComboModule.EntityStatus(TARGET, (byte) 2), player(null, 1, 1, false));
        check(module.combo() == 0, "missing local player or missing last attacker ignored");

        status(module, TARGET, 10, 14, 2);
        check(module.combo() == 1 && module.lastAttackerTick() == 10, "minus-four tick boundary counts");
        status(module, TARGET, 10, 10, 2);
        check(module.combo() == 1, "same attacker timestamp counted once");
        status(module, TARGET, 20, 16, 0);
        check(module.combo() == 2, "plus-four boundary counts even status byte zero");
        status(module, TARGET, 30, 35, 99);
        check(module.combo() == 2 && module.lastAttackerTick() == 30, "outside-window timestamp is remembered");
        status(module, TARGET, 30, 30, 2);
        check(module.combo() == 2, "remembered rejected timestamp cannot later count");
        status(module, TARGET, 40, 35, -1);
        check(module.combo() == 2, "plus-five outside boundary rejected");
        status(module, TARGET, 41, 41, -1);
        check(module.combo() == 3, "negative status byte also unfiltered");

        ComboModule overflow = module();
        status(overflow, TARGET, Integer.MIN_VALUE, 0, 2);
        check(overflow.combo() == 1, "Math.abs MIN_VALUE remains negative and passes <=4");
        status(overflow, TARGET, Integer.MIN_VALUE + 1, Integer.MAX_VALUE, 2);
        check(overflow.combo() == 2, "subtraction retains Java int overflow");
    }

    private static void hurtAndTimeout() {
        ComboModule module = module();
        status(module, TARGET, 1, 1, 2);
        module.onTick(null);
        module.onTick(player(TARGET, 1, 1, false));
        check(module.combo() == 1, "normal/missing-player tick retains count");
        module.onTick(player(TARGET, 1, 1, true));
        check(module.combo() == 0 && module.lastAttackerTick() == 1, "hurt resets count but retains timestamp");
        status(module, TARGET, 1, 1, 2);
        check(module.combo() == 0, "hurt does not reset deduplication");
        status(module, TARGET, 2, 2, 2);
        module.onTimeoutEvent(player(TARGET, 2, 81, false));
        check(module.combo() == 1 && !module.timeoutToggle(), "79 tick age does not toggle");
        module.onTimeoutEvent(player(TARGET, 2, 82, false));
        check(module.combo() == 1 && module.timeoutToggle(), "80 tick age first event only arms toggle");
        module.onTimeoutEvent(null);
        module.onTimeoutEvent(player(TARGET, 100, 100, false));
        check(module.timeoutToggle() && module.combo() == 1, "null/recent attacker does not disarm pending toggle");
        status(module, TARGET, 3, 3, 2);
        check(module.combo() == 2 && module.timeoutToggle(), "counting a fresh hit does not reset timeout toggle");
        module.onTimeoutEvent(player(null, 0, 0, false));
        check(module.combo() == 0 && !module.timeoutToggle(), "second qualifying event clears count and toggles off");
        check(module.lastAttackerTick() == 3, "timeout never resets deduplication timestamp");
        status(module, TARGET, 4, 4, 2);
        module.onTimeoutEvent(player(null, 0, 0, false));
        check(module.combo() == 1 && module.timeoutToggle(), "absent attacker qualifies irrespective of age");
        module.onTick(player(TARGET, 4, 4, true));
        check(module.combo() == 0 && module.timeoutToggle(), "hurt leaves armed timeout toggle intact");
    }

    private static void replayAndRender() {
        List<String> intercepted = new ArrayList<>();
        ComboModule module = new ComboModule((key, live) -> {
            intercepted.add(key + ":" + live);
            return 12;
        }, (key, arguments) -> key.equals("noCombo") ? "NONE" : arguments[0] + " HITS");
        equal("12 HITS", module.text(), "replay value is translated before rendering");
        check(intercepted.equals(List.of("combo:0")), "exact replay key and live input");
        check(module.combo() == 0, "replay substitution does not mutate live state");
        Canvas canvas = new Canvas();
        TextHudRenderer.Layout layout = module.render(canvas, 320, 240);
        equal("12 HITS", layout.text(), "background hides brackets");
        // C_04309.m_24295 places before C_04338.m_15191 updates dimensions.
        check(layout.placement().x() == 308 && layout.placement().y() == 92, "first frame anchors with initial zero width");
        check(layout.placement().width() == 56 && layout.placement().height() == 18, "static geometry");
        check(canvas.fills.size() == 1 && canvas.fills.get(0).color == 1862270976, "real background draw");
        check(canvas.texts.equals(List.of("12 HITS")), "real translated text draw");
        check(canvas.depth == 0, "balanced canvas scope");
        canvas = new Canvas();
        layout = module.render(canvas, 320, 240);
        check(layout.placement().x() == 252, "next frame anchors with previous 56-pixel width");

        ComboModule noCombo = new ComboModule((key, live) -> 0, (key, arguments) -> {
            check(key.equals("noCombo") && arguments.length == 0, "zero selects noCombo without arguments");
            return "NONE";
        });
        status(noCombo, TARGET, 10, 10, 2);
        equal("NONE", noCombo.text(), "replay zero overrides a nonzero live combo");
        module.settings.hud.background = false;
        canvas = new Canvas();
        layout = module.render(canvas, 320, 240);
        equal("[12 HITS]", layout.text(), "bracket rendering");
        check(canvas.texts.equals(List.of("[", "12 HITS", "]")), "bracket and body render path");
        check(canvas.fills.isEmpty(), "unbacked HUD has no rectangle");
        check(layout.placement().width() == 54, "unbacked measured width");
        check(layout.placement().x() == 252, "width change retains previous frame anchor for this draw");
        layout = module.render(new Canvas(), 320, 240);
        check(layout.placement().x() == 254, "next frame anchors with previous 54-pixel width");
    }

    private record Fill(float x, float y, float width, float height, int color) {}
    private static final class Canvas implements HudCanvas {
        final List<Fill> fills = new ArrayList<>();
        final List<String> texts = new ArrayList<>();
        int depth;
        public float textWidth(String text) { return text.length() * 6.0F; }
        public float fontHeight() { return 9.0F; }
        public void push(float x, float y, float scale) { depth++; }
        public void pop() { depth--; }
        public void fill(float x, float y, float w, float h, int color) { fills.add(new Fill(x, y, w, h, color)); }
        public void text(String text, float x, float y, int color, boolean shadow) { texts.add(text); }
    }
    private static void check(boolean value, String message) { checks++; if (!value) throw new AssertionError(message); }
    private static void equal(String expected, String actual, String message) { check(expected.equals(actual), message + ": " + actual); }
}
