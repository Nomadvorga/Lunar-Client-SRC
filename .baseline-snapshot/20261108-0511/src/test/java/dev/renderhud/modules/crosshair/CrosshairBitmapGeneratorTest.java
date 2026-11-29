package dev.renderhud.modules.crosshair;

import org.junit.jupiter.api.Test;
import java.awt.image.BufferedImage;
import static org.junit.jupiter.api.Assertions.*;

class CrosshairBitmapGeneratorTest {
    @Test void simpleUsesNative111BitmapAndExactDefaultPixels() {
        var settings = new CrosshairSettings();
        BufferedImage image = CrosshairBitmapGenerator.bitmap(settings);
        assertEquals(111, image.getWidth()); assertEquals(111, image.getHeight());
        assertEquals(0xFFFFFFFF, image.getRGB(55, 55));
        assertEquals(0xFFFFFFFF, image.getRGB(49, 55));
        assertEquals(0xFFFFFFFF, image.getRGB(48, 55));
        assertEquals(0xFFFFFFFF, image.getRGB(42, 55));
        assertEquals(0, image.getRGB(41, 55));
    }
    @Test void customUsesNative37BitmapAndOutlineIs975Pixels() {
        var settings = new CrosshairSettings(); settings.mode = CrosshairSettings.Mode.CUSTOM; settings.customBitmap[18 + 18 * 37] = true;
        assertEquals(37, CrosshairBitmapGenerator.bitmap(settings).getWidth());
        settings.outline = true;
        assertEquals(975, CrosshairBitmapGenerator.outline(settings).getWidth());
    }
}
