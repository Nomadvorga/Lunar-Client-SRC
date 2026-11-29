package dev.renderhud.modules.hitbox;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitboxLinePatternTest {
    @Test
    void preservesRecoveredFactorsAndMasks() {
        assertEquals(1, HitboxLinePattern.SOLID.factor());
        assertEquals(65535, HitboxLinePattern.SOLID.mask());
        assertEquals(3, HitboxLinePattern.DASHED.factor());
        assertEquals(65280, HitboxLinePattern.DASHED.mask());
        assertEquals(1, HitboxLinePattern.DOTTED.factor());
        assertEquals(43690, HitboxLinePattern.DOTTED.mask());
    }

    @Test
    void appliesFactorBeforeMaskBitSelection() {
        assertTrue(HitboxLinePattern.SOLID.visible(0));
        assertTrue(HitboxLinePattern.DASHED.visible(24));
        assertTrue(HitboxLinePattern.DOTTED.visible(1));
    }
}
