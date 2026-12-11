package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.shinypots.ShinyPotsModule;

import java.util.Arrays;

/** Standalone regression checks for source inputs and the live framebuffer evidence's rejection gates. */
public final class ShinyPotsRenderingTest {
    private static int checks;
    public static void main(String[] args) {
        ShinyPotsModule module = new ShinyPotsModule();
        check(module.request((int[]) null).isEmpty(), "disabled rendering must not inspect unavailable tints");
        module.settings.enabled = true;
        check(module.request(new int[]{0xfff82423}).orElseThrow().color() == ShinyPotsModule.DEFAULT_COLOR,
                "default uncolored request must retain recovered purple");
        module.settings.coloredPotions = true;
        for (int alpha : new int[]{0, 1, 12, 127, 255}) {
            int color = alpha << 24 | 0x28a8ff;
            check(module.request(new int[]{color, 0xffff0000}).orElseThrow().color() == color,
                    "1.21.4 first-layer color must retain exact alpha " + alpha);
        }
        check(module.request(new int[0]).orElseThrow().color() == 0, "missing source tint must remain transparent");
        module.settings.glintShape = ShinyPotsModule.GlintShape.BOTTLE;
        module.settings.renderGlintBehindPotion = true;
        module.settings.renderEntireSlot = true;
        ShinyPotsModule restored = new ShinyPotsModule(); restored.load(module.save());
        check(restored.request(new int[]{0x8128a8ff}).equals(module.request(new int[]{0x8128a8ff})),
                "enable, shape, order, slot extent and color policy must survive persistence together");

        int size = PotionPixelComparison.SIZE;
        int[] before = new int[size * size]; Arrays.fill(before, 0xff555555);
        int[] unchanged = before.clone();
        var invisible = PotionPixelComparison.compare(before, unchanged);
        check(!invisible.visible() && invisible.icon() == 0 && invisible.border() == 0 && invisible.redGain() == 0,
                "a successful native draw receipt with unchanged pixels must fail the visibility threshold");
        int[] borderOnly = before.clone();
        for (int x = 0; x < size; x++) borderOnly[x] = 0xff995555;
        var border = PotionPixelComparison.compare(before, borderOnly);
        check(!border.visible() && border.border() == 18 && border.icon() == 0 && border.corners() == 0,
                "slot-border changes cannot be promoted to a visible potion icon");
        int[] bottle = before.clone();
        for (int y = 5; y < 14; y++) for (int x = 5; x < 13; x++) bottle[y * size + x] = 0xff995555;
        var silhouette = PotionPixelComparison.compare(before, bottle);
        check(silhouette.visible() && silhouette.icon() == 72 && silhouette.corners() == 0 && silhouette.border() == 0,
                "visible bottle interior must leave transparent corners and the slot border untouched");
        check(silhouette.redGain() > 0 && silhouette.greenGain() == 0 && silhouette.blueGain() == 0,
                "the evidence must distinguish source healing red from arbitrary changed pixels");
        int[] square = before.clone();
        for (int y = 1; y < size - 1; y++) for (int x = 1; x < size - 1; x++) square[y * size + x] = 0xff995555;
        var squareChange = PotionPixelComparison.compare(before, square);
        check(squareChange.visible() && squareChange.icon() == 256 && squareChange.corners() == 36 && squareChange.border() == 0,
                "square evidence must require pixels outside a bottle silhouette while respecting the 16px icon");
        var wholeSlot = PotionPixelComparison.compare(before, borderOnly);
        check(!wholeSlot.visible() && wholeSlot.border() >= 8 && wholeSlot.icon() < 8,
                "entire-slot evidence must require both border and icon visibility");
        int[] faint = before.clone();
        for (int y = 1; y < size - 1; y++) for (int x = 1; x < size - 1; x++) faint[y * size + x] = 0xff615555;
        var faintChange = PotionPixelComparison.compare(before, faint);
        check(faintChange.icon() == 256 && faintChange.redGain() > 0 && !faintChange.visible(),
                "a nonzero but low-contrast contribution must not prove a visibly shiny potion");
        boolean rejected = false;
        try { PotionPixelComparison.compare(new int[0], unchanged); }
        catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, "missing/empty framebuffer input must never satisfy evidence");
        System.out.println("ShinyPotsRenderingTest: " + checks + " checks passed");
    }
    private static void check(boolean value, String message) {
        checks++;
        if (!value) throw new AssertionError(message);
    }
}
