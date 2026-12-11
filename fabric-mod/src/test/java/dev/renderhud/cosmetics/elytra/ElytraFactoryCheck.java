package dev.renderhud.cosmetics.elytra;

import java.util.Arrays;

import static dev.renderhud.cosmetics.elytra.CloakElytraPolicy.*;

/** Standalone focused assertions; test-only Java2D is an oracle for the source's BufferedImage steps. */
public final class ElytraFactoryCheck {
    private static int assertions;

    public static void main(String[] args) {
        imageFormats(); mapping(); policies(); animation();
        System.out.println("ElytraFactoryCheck passed: " + assertions + " assertions (portable pixels/policies; test-only AWT oracle)");
    }

    private static void imageFormats() {
        byte[] rgba = {(byte)0x12,(byte)0x34,(byte)0x56,(byte)0x78, (byte)0xfe,(byte)0xdc,(byte)0xba,(byte)0x98};
        ElytraImage image = ElytraImage.fromRgba(2, 1, rgba);
        equal(image.pixel(0, 0), 0x78123456); equal(image.pixel(1, 0), 0x98fedcba);
        check(Arrays.equals(rgba, image.rgba()), "RGBA channels round trip without premultiplication");
        rgba[0] = 0; equal(image.pixel(0, 0), 0x78123456);
        int[] copy = image.argb(); copy[0] = 0; equal(image.pixel(0, 0), 0x78123456);
        int[] input = {0x12345678}; image = new ElytraImage(1, 1, input); input[0] = 0;
        equal(image.pixel(0, 0), 0x12345678);
        expect(IllegalArgumentException.class, () -> new ElytraImage(2, 2, new int[3]));
        expect(IllegalArgumentException.class, () -> ElytraImage.fromRgba(1, 2, new byte[7]));
        expect(IndexOutOfBoundsException.class, () -> new ElytraImage(1, 1, new int[1]).rows(1, 1));
    }

    private static void mapping() {
        ElytraImage source = fixture(22, 17, false);
        int[] before = source.argb();
        var result = CloakElytraConverter.convertStatic(source);
        equal(result.frameWidth(), 64); equal(result.frameHeight(), 32); equal(result.sourceScale(), 1);
        equal(result.image().pixel(36, 2), source.pixel(1, 1));
        equal(result.image().pixel(35, 9), source.pixel(0, 8));
        equal(result.image().pixel(31, 0), source.pixel(8, 0));
        equal(result.image().pixel(22, 11), source.pixel(12, 10));
        equal(result.image().pixel(22, 16), source.pixel(12, 15));
        equal(result.image().pixel(42, 2), 0); equal(result.image().pixel(45, 9), 0);
        equal(result.image().pixel(36, 13), 0); equal(result.image().pixel(37, 15), 0);
        equal(result.image().pixel(39, 17), 0); equal(result.image().pixel(40, 17), source.pixel(5, 16));
        equal(result.image().pixel(23, 11), 0); equal(result.image().pixel(46, 2), 0);
        equal(result.image().pixel(0, 0), 0); equal(result.image().pixel(63, 31), 0);
        check(Arrays.equals(before, source.argb()), "Factory leaves input pixels intact");
        same(result.image(), OriginalElytraReference.pixels(OriginalElytraReference.convert(source, 1, 1, false)));
        for (int scale : new int[]{1,2,8,9,11,16,32,33}) {
            ElytraImage animated = fixture(22 * scale, 17 * scale * 3, true);
            var converted = CloakElytraConverter.convertAnimated(animated, 3);
            try {
                same(converted.image(), OriginalElytraReference.pixels(OriginalElytraReference.convert(animated, scale, 3, true)));
            } catch (AssertionError failure) { throw new AssertionError("Animated scale " + scale + ": " + failure.getMessage(), failure); }
            equal(converted.frameCount(), 3);
            equal(converted.frameWidth(), scale <= 8 ? 64 * scale : 704);
            equal(converted.frameHeight(), scale <= 8 ? 32 * scale : 352);
            check(Arrays.equals(converted.frameForAnimation(4).argb(), converted.frame(1).argb()), "Original frame lookup modulo");
        }
        for (int scale : new int[]{1,3}) {
            ElytraImage full = fixture(64 * scale, 32 * scale, true);
            var converted = CloakElytraConverter.convertStatic(full);
            equal(converted.sourceScale(), scale);
            same(converted.image(), OriginalElytraReference.pixels(OriginalElytraReference.convert(full, scale, 1, false)));
        }
        // Original integer frame stride discards any bottom remainder.
        source = fixture(22, 35, false);
        same(CloakElytraConverter.convertAnimated(source, 2).image(),
                OriginalElytraReference.pixels(OriginalElytraReference.convert(source, 1, 2, true)));
        expect(IllegalArgumentException.class, () -> CloakElytraConverter.convertAnimated(fixture(22, 17, false), 0));
        expect(IllegalArgumentException.class, () -> CloakElytraConverter.convertStatic(fixture(10, 17, false)));
        expect(IllegalArgumentException.class, () -> CloakElytraConverter.convertAnimated(fixture(44, 17, false), 1));
        expect(IndexOutOfBoundsException.class, () -> result.frame(1));
    }

    private static void policies() {
        check(DEFAULT_SHOW_CLOAK_ON_ELYTRA, "Original option defaults true");
        for (int bits = 0; bits < 64; bits++) {
            Inputs input = new Inputs((bits & 1) != 0, (bits & 2) != 0, (bits & 4) != 0,
                    (bits & 8) != 0, (bits & 16) != 0, (bits & 32) != 0);
            boolean eligible = bits == 31;
            check((eligibility(input) == Eligibility.ELIGIBLE) == eligible, "Eligibility combination " + bits);
            check(action(input, true) == (eligible ? Action.USE_CONVERTED_TEXTURE : Action.KEEP_ORIGINAL_TEXTURE), "Ready policy " + bits);
            check(action(input, false) == (eligible ? Action.REQUEST_CONVERSION : Action.KEEP_ORIGINAL_TEXTURE), "Loading policy " + bits);
        }
        check(convertedResource("other:cosmetics/cloaks/test.webp").equals("lunar:elytra_cosmetics/cloaks/test.webp"), "Original generated resource path");
        check(vanillaTemplate(25).equals("minecraft:textures/entity/elytra.png"), "Old vanilla template");
        check(vanillaTemplate(26).equals("minecraft:textures/entity/equipment/wings/elytra.png"), "New vanilla template");
    }

    private static void animation() {
        var animation = new CloakElytraAnimation(CloakElytraAnimation.decodeVertical(
                "{\"animation\":{\"frametime\":4,\"width\":704,\"height\":544}}", 704), 5440);
        equal(animation.frameCount(), 10); equal(animation.frame(), 0);
        equal(animation.update(199), 0); equal(animation.update(200), 1);
        equal(animation.update(200), 1); equal(animation.update(10000), 2);
        equal(animation.update(10199), 2); equal(animation.update(10200), 3);
        for (long now = 10400; now <= 11600; now += 200) animation.update(now);
        equal(animation.frame(), 0);
        equal(animation.update(0), 0); // Backward wall clock does not advance.
        var first = new CloakElytraAnimation(CloakElytraAnimation.vertical(17, 1), 34);
        equal(first.update(1_000_000), 1); // Original lastUpdated starts at zero, not at construction.
        var custom = new CloakElytraAnimation(new CloakElytraAnimation.Metadata() {
            public int frameHeight() { return 17; }
            public int defaultFrameTicks() { return 4; }
            public int sequenceLength() { return 2; }
            public int frameIndex(int slot) { return 1 - slot; }
            public boolean hasFrameTime(int index) { return index == 1; }
            public int frameTicks(int index) { return 2; }
        }, 34);
        equal(custom.frame(), 1); equal(custom.update(99), 1); equal(custom.update(100), 0);
        equal(custom.update(299), 0); equal(custom.update(300), 1);
        expect(UnsupportedOperationException.class, () -> CloakElytraAnimation.decodeVertical("{\"animation\":{\"height\":17,\"frames\":[1,0]}}", 22));
        expect(UnsupportedOperationException.class, () -> CloakElytraAnimation.decodeVertical("{\"animation\":{\"height\":17,\"width\":11}}", 22));
        expect(UnsupportedOperationException.class, () -> CloakElytraAnimation.decodeVertical("{\"animation\":{\"height\":17,\"interpolate\":true}}", 22));
    }

    static ElytraImage fixture(int width, int height, boolean alpha) {
        int[] pixels = new int[width * height];
        int[] alphas = {0,1,2,63,127,128,129,254,255};
        for (int y = 0; y < height; y++) for (int x = 0; x < width; x++)
            pixels[y * width + x] = (alpha ? alphas[(x + y) % alphas.length] : 255) << 24
                    | ((x * 43 + y * 11) & 255) << 16 | ((x * 17 + y * 31) & 255) << 8 | (x * 7 + y * 5) & 255;
        return new ElytraImage(width, height, pixels);
    }

    static void same(ElytraImage actual, ElytraImage expected) {
        if (actual.width() != expected.width() || actual.height() != expected.height()) throw new AssertionError("Image size mismatch");
        int[] a = actual.argb(), e = expected.argb();
        for (int i = 0; i < a.length; i++) if (a[i] != e[i]) throw new AssertionError("Pixel mismatch at " + i % actual.width() + "," + i / actual.width()
                + ": expected " + Integer.toHexString(e[i]) + ", actual " + Integer.toHexString(a[i]));
        assertions++;
    }
    static void check(boolean condition, String label) { if (!condition) throw new AssertionError(label); assertions++; }
    static void equal(int actual, int expected) { check(actual == expected, "Expected " + expected + ", actual " + actual); }
    static void expect(Class<? extends Throwable> type, Runnable operation) {
        try { operation.run(); } catch (Throwable failure) { check(type.isInstance(failure), "Expected " + type + ", actual " + failure); return; }
        throw new AssertionError("Expected " + type);
    }
}
