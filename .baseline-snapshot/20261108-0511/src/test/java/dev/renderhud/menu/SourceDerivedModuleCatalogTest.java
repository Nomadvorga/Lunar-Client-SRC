package dev.renderhud.menu;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SourceDerivedModuleCatalogTest {
    @Test
    void firstBatchContainsOnlyTheFiveSelectedNonServerModules() {
        assertEquals(List.of("lighting", "crosshair", "chunk-borders", "cooldowns", "hitbox"),
                SourceDerivedModuleCatalog.firstBatch().stream().map(SourceDerivedModuleCatalog.Module::id).toList());
    }

    @Test
    void lightingKeepsExactApolloDefaultsAndBounds() {
        var module = SourceDerivedModuleCatalog.lighting();
        assertEquals(List.of("enabled", "full-bright", "brightness-boost"),
                module.options().stream().map(SourceDerivedModuleCatalog.Option::id).toList());
        assertEquals(true, module.option("enabled").defaultValue());
        assertEquals(true, module.option("full-bright").defaultValue());
        var boost = module.option("brightness-boost");
        assertEquals(1.0, boost.min());
        assertEquals(10.0, boost.max());
        assertEquals(1.0f, boost.defaultValue());
    }

    @Test
    void everyBatchModuleUsesTheExactApolloNodeIds() {
        assertEquals(List.of("enabled", "full-bright", "brightness-boost"),
                SourceDerivedModuleCatalog.lighting().options().stream()
                        .map(SourceDerivedModuleCatalog.Option::id).toList());
        assertEquals(List.of("enabled", "crosshair-thickness", "crosshair-size", "crosshair-gap",
                        "crosshair-dot", "crosshair-outline", "outline-thickness", "outline-color",
                        "custom-scale", "color", "friendly-color", "enemy-color"),
                SourceDerivedModuleCatalog.crosshair().options().stream()
                        .map(SourceDerivedModuleCatalog.Option::id).toList());
        assertEquals(List.of("enabled", "grid", "grid-size", "grid-line-thickness", "grid-color",
                        "inner-corners", "inner-corner-thickness", "inner-chunk-corner-color",
                        "outer-corners", "outer-corner-thickness", "outer-chunk-corner-color"),
                SourceDerivedModuleCatalog.chunkBorders().options().stream()
                        .map(SourceDerivedModuleCatalog.Option::id).toList());
        assertEquals(List.of("enabled", "scale", "cooldown-circle-start-color",
                        "cooldown-circle-end-color", "cooldown-edge-color", "text-color"),
                SourceDerivedModuleCatalog.cooldowns().options().stream()
                        .map(SourceDerivedModuleCatalog.Option::id).toList());
        assertEquals(List.of("enabled", "max-distance-toggle", "max-distance",
                        "hitbox-player-show", "hitbox-player-line-width", "hitbox-player-line-color",
                        "hitbox-player-look-vector", "hitbox-item-show", "hitbox-item-line-width",
                        "hitbox-item-line-color", "hitbox-item-look-vector", "hitbox-exp-orb-show",
                        "hitbox-exp-orb-line-width", "hitbox-exp-orb-line-color", "hitbox-exp-orb-look-vector",
                        "hitbox-item-frame-show", "hitbox-item-frame-line-width", "hitbox-item-frame-line-color",
                        "hitbox-item-frame-look-vector", "hitbox-firework-show", "hitbox-firework-line-width",
                        "hitbox-firework-line-color", "hitbox-firework-look-vector", "hitbox-wither-skull-show",
                        "hitbox-wither-skull-line-width", "hitbox-wither-skull-line-color",
                        "hitbox-wither-skull-look-vector", "hitbox-snowball-show", "hitbox-snowball-line-width",
                        "hitbox-snowball-line-color", "hitbox-snowball-look-vector", "hitbox-fireball-show",
                        "hitbox-fireball-line-width", "hitbox-fireball-line-color", "hitbox-fireball-look-vector",
                        "hitbox-arrow-show", "hitbox-arrow-line-width", "hitbox-arrow-line-color",
                        "hitbox-arrow-look-vector", "hitbox-projectile-show", "hitbox-projectile-line-width",
                        "hitbox-projectile-line-color", "hitbox-projectile-look-vector", "hitbox-monster-show",
                        "hitbox-monster-line-width", "hitbox-monster-line-color", "hitbox-monster-look-vector",
                        "hitbox-passive-show", "hitbox-passive-line-width", "hitbox-passive-line-color",
                        "hitbox-passive-look-vector", "hitbox-other-show", "hitbox-other-line-width",
                        "hitbox-other-line-color", "hitbox-other-look-vector", "hitbox-mob-line-width",
                        "hitbox-mob-line-color", "hitbox-mob-look-vector", "hitbox-mob-show"),
                SourceDerivedModuleCatalog.hitbox().options().stream()
                        .map(SourceDerivedModuleCatalog.Option::id).toList());
    }

    @Test
    void deprecatedCrosshairOptionsRemainMarkedInsteadOfBeingDropped() {
        var module = SourceDerivedModuleCatalog.crosshair();
        assertTrue(module.option("crosshair-thickness").deprecated());
        assertTrue(module.option("crosshair-size").deprecated());
        assertTrue(module.option("crosshair-gap").deprecated());
        assertTrue(module.option("crosshair-dot").deprecated());
        assertTrue(module.option("crosshair-outline").deprecated());
        assertTrue(module.option("outline-thickness").deprecated());
        assertTrue(module.option("outline-color").deprecated());
        assertTrue(module.option("custom-scale").deprecated());
        assertTrue(module.option("color").deprecated());
        assertTrue(module.option("friendly-color").deprecated());
        assertTrue(module.option("enemy-color").deprecated());
    }

    @Test
    void chunkBordersAndCooldownColorsKeepPackedArgbDefaults() {
        assertEquals(0xFFFFFF00, SourceDerivedModuleCatalog.chunkBorders().option("grid-color").defaultValue());
        assertEquals(0xFF0000FF, SourceDerivedModuleCatalog.chunkBorders().option("inner-chunk-corner-color").defaultValue());
        assertEquals(0xFFFF0000, SourceDerivedModuleCatalog.chunkBorders().option("outer-chunk-corner-color").defaultValue());
        assertEquals(0x99595959, SourceDerivedModuleCatalog.cooldowns().option("cooldown-circle-start-color").defaultValue());
        assertEquals(0xFFE5E5E5, SourceDerivedModuleCatalog.cooldowns().option("cooldown-circle-end-color").defaultValue());
    }

    @Test
    void hitboxPreservesTheSourceEntityFamiliesAndLineRanges() {
        var module = SourceDerivedModuleCatalog.hitbox();
        assertEquals(3 + 4 * 13 + 4, module.options().size());
        assertEquals(1.0, module.option("hitbox-player-line-width").min());
        assertEquals(5.0, module.option("hitbox-player-line-width").max());
        assertEquals(64, module.option("max-distance").defaultValue());
        assertEquals(128.0, module.option("max-distance").max());
        assertTrue(module.option("hitbox-mob-line-width").deprecated());
        assertTrue(module.option("hitbox-mob-line-color").deprecated());
        assertTrue(module.option("hitbox-mob-look-vector").deprecated());
        assertTrue(module.option("hitbox-mob-show").deprecated());
    }
}
