package dev.renderhud.deobfuscated.postprocessing.world;

import java.util.Arrays;

/** Standalone adversarial checks for the pixel gates; supplies no pixels to the live client scenes. */
public final class WorldStylePixelsTest {
    private static final int WIDTH = 240, HEIGHT = 160, BACKGROUND = 0xff686868;
    private static final WorldStylePixels.Area AREA = new WorldStylePixels.Area(0, 0, WIDTH, HEIGHT, 0);
    private static int checks;

    public static void main(String[] args) {
        var baseline = blank();
        var first = rectangle(baseline, 50, 25, 170, 125, 1, WorldStylePixels.COLOR_A);
        var second = rectangle(baseline, 50, 25, 170, 125, 1, WorldStylePixels.COLOR_B);
        var wide = rectangle(baseline, 49, 24, 171, 126, 3, WorldStylePixels.COLOR_B);
        check(WorldStylePixels.recolor(baseline, first, second, AREA).passes(60),
                "same visible line geometry must accept a real A-to-B recolor");
        var growth = WorldStylePixels.width(baseline, second, wide, AREA);
        check(growth.thicker(60) && growth.wide() > growth.thin() * 2.8 && growth.retained() == 1,
                "a three-pixel stroke must add nearby requested-color pixels around the original one-pixel line");
        check(!WorldStylePixels.recolor(baseline, first, first, AREA).passes(60),
                "a saved new color with unchanged native pixels must fail");
        check(!WorldStylePixels.width(baseline, second, second, AREA).thicker(60),
                "a saved new width with unchanged native pixels must fail");
        check(!WorldStylePixels.recolor(baseline, baseline, baseline, AREA).passes(60),
                "disabled or invisible painters cannot pass with successful owner updates");
        check(!WorldStylePixels.width(baseline, baseline, wide, AREA).thicker(60),
                "the minimum-width frame must itself visibly contain the requested line color");
        check(WorldStylePixels.colored(second, second, WorldStylePixels.COLOR_B, AREA) == 0,
                "preexisting scenery matching the requested RGB must not count as painted pixels");

        var wrongColor = rectangle(baseline, 50, 25, 170, 125, 1, 0xffff8000);
        check(!WorldStylePixels.recolor(baseline, first, wrongColor, AREA).passes(60),
                "changed pixels of an unrelated RGB cannot prove the requested color");
        var moved = rectangle(baseline, 70, 25, 190, 125, 1, WorldStylePixels.COLOR_B);
        check(!WorldStylePixels.recolor(baseline, first, moved, AREA).passes(60),
                "requested RGB in a different projected position must fail the fixed-geometry recolor");
        check(!WorldStylePixels.width(baseline, second, moved, AREA).thicker(60),
                "moving a line must not masquerade as increasing its thickness");
        var remote = rectangle(wide, 190, 25, 225, 125, 4, WorldStylePixels.COLOR_B);
        check(!WorldStylePixels.width(baseline, second, remote, AREA).thicker(60),
                "additional disconnected colored geometry must fail nearby-pixel coverage");
        var stale = rectangle(second, 20, 25, 35, 125, 1, WorldStylePixels.COLOR_A);
        check(!WorldStylePixels.recolor(baseline, first, stale, AREA).passes(60),
                "leftover old-color lines must fail even when enough new-color pixels are visible");
        var thickerColorChange = rectangle(baseline, 49, 24, 171, 126, 3, WorldStylePixels.COLOR_B);
        check(!WorldStylePixels.recolor(baseline, first, thickerColorChange, AREA).passes(60),
                "a color-only update must preserve approximate visible coverage");
        var changedBackground = copy(wide);
        Arrays.fill(changedBackground.pixels(), 0, WIDTH * 12, 0xffa8a8a8);
        check(!WorldStylePixels.width(baseline, second, changedBackground, AREA).thicker(60),
                "changing background or camera exposure must fail the independent background gate");

        var antialiased = copy(second);
        for (int i = 0; i < antialiased.pixels().length; i++) if (antialiased.pixels()[i] == WorldStylePixels.COLOR_B)
            antialiased.pixels()[i] = 0xff20df90;
        check(WorldStylePixels.recolor(baseline, first, antialiased, AREA).passes(60),
                "reasonable antialiasing/fog must retain RGB and geometry evidence");
        var smallDepthLoss = copy(wide);
        for (int y = 25; y < 29; y++) for (int x = 48; x < 53; x++) smallDepthLoss.pixels()[y * WIDTH + x] = BACKGROUND;
        check(WorldStylePixels.width(baseline, second, smallDepthLoss, AREA).thicker(60),
                "a few occluded or antialiased fragments must not defeat genuine stroke growth");
        var region = new WorldStylePixels.Area(45, 20, 175, 130, 0);
        var outside = rectangle(second, 190, 25, 225, 125, 4, WorldStylePixels.COLOR_B);
        check(!WorldStylePixels.width(baseline, second, outside, region).thicker(60),
                "unrelated HUD pixels outside the selected world region must not prove wider lines");
        var center = rectangle(baseline, 115, 75, 125, 85, 2, WorldStylePixels.COLOR_B);
        check(WorldStylePixels.colored(baseline, center, WorldStylePixels.COLOR_B,
                        new WorldStylePixels.Area(0, 0, WIDTH, HEIGHT, 12)) == 0,
                "the excluded vanilla crosshair must not count as world geometry");

        var shortCrosshair = crosshair(2, 1);
        var longCrosshair = crosshair(12, 1);
        var thickCrosshair = crosshair(12, 3);
        check(WorldStylePixels.width(baseline, shortCrosshair, longCrosshair, AREA).longer(16, 12),
                "horizontal arm-width growth must increase the horizontal span with the vertical span retained");
        check(!WorldStylePixels.width(baseline, longCrosshair, thickCrosshair, AREA).longer(16, 12),
                "thickness growth must not substitute for the crosshair's independent arm-width control");
        check(WorldStylePixels.width(baseline, longCrosshair, thickCrosshair, AREA).thicker(16),
                "the crosshair thickness control must add nearby colored coverage");
        check(!WorldStylePixels.width(baseline, shortCrosshair, shortCrosshair, AREA).longer(16, 12),
                "a dead crosshair-width callback must fail despite a valid texture draw");

        rejects(() -> new WorldStylePixels.Frame(0, HEIGHT, new int[0]), "empty captures must be rejected");
        rejects(() -> new WorldStylePixels.Frame(WIDTH, HEIGHT, new int[10]), "partial captures must be rejected");
        rejects(() -> WorldStylePixels.recolor(baseline, first,
                new WorldStylePixels.Frame(1, 1, new int[1]), AREA), "resizing between paired captures must be rejected");
        System.out.println("WorldStylePixelsTest: " + checks + " checks passed");
    }

    private static WorldStylePixels.Frame blank() {
        int[] pixels = new int[WIDTH * HEIGHT]; Arrays.fill(pixels, BACKGROUND);
        return new WorldStylePixels.Frame(WIDTH, HEIGHT, pixels);
    }
    private static WorldStylePixels.Frame copy(WorldStylePixels.Frame frame) {
        return new WorldStylePixels.Frame(frame.width(), frame.height(), frame.pixels().clone());
    }
    private static WorldStylePixels.Frame rectangle(WorldStylePixels.Frame baseline, int left, int top,
                                                     int right, int bottom, int stroke, int color) {
        var frame = copy(baseline);
        for (int y = top; y < bottom; y++) for (int x = left; x < right; x++)
            if (x < left + stroke || x >= right - stroke || y < top + stroke || y >= bottom - stroke)
                frame.pixels()[y * WIDTH + x] = color;
        return frame;
    }
    private static WorldStylePixels.Frame crosshair(int width, int thickness) {
        var frame = blank();
        int cx = WIDTH / 2, cy = HEIGHT / 2;
        for (int t = -(thickness / 2); t <= thickness / 2; t++) {
            for (int n = 3; n < 3 + width * 2; n++) {
                frame.pixels()[(cy + t) * WIDTH + cx - n] = WorldStylePixels.COLOR_B;
                frame.pixels()[(cy + t) * WIDTH + cx + n] = WorldStylePixels.COLOR_B;
            }
            for (int n = 3; n < 15; n++) {
                frame.pixels()[(cy - n) * WIDTH + cx + t] = WorldStylePixels.COLOR_B;
                frame.pixels()[(cy + n) * WIDTH + cx + t] = WorldStylePixels.COLOR_B;
            }
        }
        return frame;
    }
    private static void rejects(Runnable action, String message) {
        boolean rejected = false;
        try { action.run(); } catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, message);
    }
    private static void check(boolean value, String message) {
        checks++;
        if (!value) throw new AssertionError(message);
    }
}
