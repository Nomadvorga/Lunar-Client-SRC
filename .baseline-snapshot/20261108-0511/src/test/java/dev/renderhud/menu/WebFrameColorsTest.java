package dev.renderhud.menu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WebFrameColorsTest {
    @Test void transparentAndOpaquePixelsRemainCorrect() {
        assertEquals(0, WebFrameColors.straightArgb(0x00123456));
        assertEquals(0xFF123456, WebFrameColors.straightArgb(0xFF123456));
    }
    @Test void originalNativeHalfAlphaBlueDoesNotBecomeDarkFringedOrRed() {
        assertEquals(0x800000FF, WebFrameColors.straightArgb(0x80000080));
        assertEquals(0x80FF0000, WebFrameColors.straightArgb(0x80800000));
        assertEquals(0x80FFFFFF, WebFrameColors.straightArgb(0x80808080));
    }
    @Test void roundedAntialiasedChannelsNeverOverflow() {
        assertEquals(0x40808080, WebFrameColors.straightArgb(0x40202020));
        assertEquals(0x01FFFFFF, WebFrameColors.straightArgb(0x01010101));
        assertEquals(0x40FFFFFF, WebFrameColors.straightArgb(0x40FFFFFF));
    }
}
