package dev.renderhud.modules.hitbox;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitboxDistanceTest {
    @Test
    void usesInclusiveIntegerBlockCoordinateSquaredDistance() {
        assertTrue(HitboxDistance.withinSquared(0, 0, 0, 3, 4, 0, 5));
        assertFalse(HitboxDistance.withinSquared(0, 0, 0, 3, 4, 1, 5));
    }
}
