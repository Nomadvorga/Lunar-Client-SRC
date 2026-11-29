package dev.renderhud.modules.hitbox;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class HitboxEntityFamilyTest {
    @Test
    void preservesOwnerFamilyOrderAndNullHandling() {
        assertNull(HitboxEntityFamily.classify(null));
        assertEquals("player", HitboxEntityFamily.PLAYER.id());
        assertEquals("other", HitboxEntityFamily.OTHER.id());
    }
}
