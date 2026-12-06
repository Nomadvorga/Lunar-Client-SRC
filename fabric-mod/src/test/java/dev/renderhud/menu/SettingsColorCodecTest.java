package dev.renderhud.menu;

import dev.renderhud.deobfuscated.settings.SettingsColorCodec;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SettingsColorCodecTest {
    @Test void hexKeepsExplicitAlphaAndRgbBecomesOpaque() {
        assertEquals(0x10203040, SettingsColorCodec.decode(0, "#10203040"));
        assertEquals(0xFFAABBCC, SettingsColorCodec.decode(0, "aabbcc"));
        assertEquals(0x80000000, SettingsColorCodec.decode(0, "0x80000000"));
    }
    @Test void hsvAndOpacityEditsRetainOtherComponents() {
        assertEquals(0x8000FF00, SettingsColorCodec.decode(0x80FF0000, "{\"hue\":0.3333333333333333}"));
        assertEquals(0x4000FF00, SettingsColorCodec.decode(0x8000FF00, "{\"opacity\":0.25}"));
        assertEquals(0x80FFFFFF, SettingsColorCodec.decode(0x80FF0000, "{\"saturation\":0}"));
        assertEquals(0x80000000, SettingsColorCodec.decode(0x80FF0000, "{\"brightness\":0}"));
    }
    @Test void invalidInputCannotTurnIntoAnUnintendedColor() {
        for (String invalid : new String[]{"", "123", "FFFFFFFFF", "not-a-color", "{\"hue\":2}",
                "{\"opacity\":-1}", "{\"unknown\":0.5}", "{\"brightness\":\"NaN\"}"})
            assertThrows(RuntimeException.class, () -> SettingsColorCodec.decode(0xFF112233, invalid), invalid);
    }
}
