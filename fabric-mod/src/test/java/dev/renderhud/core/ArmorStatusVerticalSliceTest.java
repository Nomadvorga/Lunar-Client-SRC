package dev.renderhud.core;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArmorStatusVerticalSliceTest {
    private static final ArmorStatusLayout.TextMetrics METRICS =
            new ArmorStatusLayout.TextMetrics(String::length, 9.0f);

    @Test
    void defaultsContainRecoveredAggregateAndIndividualOffsets() {
        ArmorStatusState state = ArmorStatusState.defaults();
        assertTrue(state.settings().enabled);
        assertFalse(state.settings().moveArmorIndividually);
        assertEquals(new HudWidgetPlacement(0, 0, HudAnchor.BOTTOM_RIGHT, 1), state.aggregatePlacement());
        assertEquals(new HudWidgetPlacement(0, -60, HudAnchor.BOTTOM_RIGHT, 1),
                state.placements().get(ArmorStatusSlot.HELMET));
        assertEquals(List.of(ArmorStatusSlot.HELD_ITEM, ArmorStatusSlot.HELMET,
                ArmorStatusSlot.CHESTPLATE, ArmorStatusSlot.LEGGINGS,
                ArmorStatusSlot.BOOTS, ArmorStatusSlot.OFF_HAND_HELD_ITEM), List.of(ArmorStatusSlot.values()));
    }

    @Test
    void missingItemsAreOmittedAndDamageIsOptionalPerItem() {
        ArmorStatusInput.ItemData helmet = ArmorStatusInput.ItemData.of(
                "minecraft:helmet", 1, null, false, false);
        ArmorStatusInput.ItemData boots = ArmorStatusInput.ItemData.named(
                "minecraft:boots", "§aBoots", 1, new ArmorStatusInput.Damage(25, 100));
        ArmorStatusInput input = new ArmorStatusInput(Map.of(
                ArmorStatusSlot.HELMET, Optional.of(helmet),
                ArmorStatusSlot.BOOTS, Optional.of(boots)), false);

        ArmorStatusLayout.Layout layout = ArmorStatusLayout.measure(input,
                ArmorStatusSettings.defaults(), METRICS);
        assertEquals(List.of(ArmorStatusSlot.HELMET, ArmorStatusSlot.BOOTS),
                layout.aggregate().orElseThrow().items().stream().map(ArmorStatusLayout.Item::slot).toList());
        assertTrue(layout.aggregate().orElseThrow().items().getFirst().durabilityText().isEmpty());
        assertEquals(Optional.of("75"), layout.aggregate().orElseThrow().items().get(1).durabilityText());
        assertEquals(22.0f, layout.aggregate().orElseThrow().width());
    }

    @Test
    void aggregateOrderAndIndividualModeAreDeterministic() {
        ArmorStatusInput input = new ArmorStatusInput(Map.of(
                ArmorStatusSlot.OFF_HAND_HELD_ITEM, Optional.of(ArmorStatusInput.ItemData.of("off", 1, null, false, false)),
                ArmorStatusSlot.HELD_ITEM, Optional.of(ArmorStatusInput.ItemData.of("held", 1, null, false, false)),
                ArmorStatusSlot.BOOTS, Optional.of(ArmorStatusInput.ItemData.of("boots", 1, null, false, false))), false);
        ArmorStatusSettings settings = ArmorStatusSettings.defaults();
        ArmorStatusLayout.Layout aggregate = ArmorStatusLayout.measure(input, settings, METRICS);
        assertEquals(List.of(ArmorStatusSlot.HELD_ITEM, ArmorStatusSlot.BOOTS, ArmorStatusSlot.OFF_HAND_HELD_ITEM),
                aggregate.aggregate().orElseThrow().items().stream().map(ArmorStatusLayout.Item::slot).toList());

        settings.moveArmorIndividually = true;
        ArmorStatusRenderData individual = ArmorStatusRenderData.build(
                ArmorStatusState.defaults().withSettings(settings), input, METRICS);
        assertTrue(individual.visible());
        assertEquals(List.of(ArmorStatusSlot.HELD_ITEM, ArmorStatusSlot.BOOTS, ArmorStatusSlot.OFF_HAND_HELD_ITEM),
                individual.children().stream().map(ArmorStatusRenderData.IndividualChild::slot).toList());
        assertEquals(-15.0f, individual.children().get(1).placement().y());
    }

    @Test
    void damageColorLogicSupportsStaticBucketsAndInterpolatedColors() {
        ArmorStatusSettings settings = ArmorStatusSettings.defaults();
        ArmorStatusInput.Damage empty = new ArmorStatusInput.Damage(100, 100);
        ArmorStatusInput.Damage full = new ArmorStatusInput.Damage(0, 100);
        assertEquals(settings.lowestColor, ArmorStatusLayout.damageColor(empty, settings));
        assertEquals(settings.highestColor, ArmorStatusLayout.damageColor(full, settings));

        assertEquals(settings.mediumColor,
                ArmorStatusLayout.damageColor(new ArmorStatusInput.Damage(50, 100), settings));
        settings.staticDamageColors = true;
        assertEquals(settings.highestColor,
                ArmorStatusLayout.damageColor(new ArmorStatusInput.Damage(50, 100), settings));
    }

    @Test
    void unbreakableAndTypingPoliciesDoNotFabricateDamageOrVisibility() {
        ArmorStatusInput.ItemData unbreakable = ArmorStatusInput.ItemData.of(
                "unbreakable", 1, new ArmorStatusInput.Damage(5, 10), true, true);
        ArmorStatusInput input = new ArmorStatusInput(Map.of(
                ArmorStatusSlot.HELMET, Optional.of(unbreakable)), true);
        ArmorStatusState state = ArmorStatusState.defaults();
        ArmorStatusLayout.Layout layout = ArmorStatusLayout.measure(input, state.settings(), METRICS);
        assertTrue(layout.aggregate().orElseThrow().items().getFirst().durabilityText().isEmpty());
        assertFalse(ArmorStatusRenderData.build(state, input, METRICS).visible());
    }

    @Test
    void boundsAndVersionedConfigRoundTripAndMigrate() {
        ArmorStatusSettings settings = ArmorStatusSettings.defaults();
        settings.scale = Double.NaN;
        settings.normalize();
        assertEquals(1.0, settings.scale);

        ArmorStatusState configured = ArmorStatusState.defaults()
                .withSettings(settings)
                .withAggregatePlacement(new HudWidgetPlacement(-4, 8, HudAnchor.BOTTOM_RIGHT, 1.5f));
        ArmorStatusState loaded = ArmorStatusStateConfig.load(
                new ArmorStatusStateConfig(ArmorStatusStateConfig.CURRENT_VERSION, configured).save()).state();
        assertEquals(configured.settings(), loaded.settings());
        assertEquals(configured.aggregatePlacement(), loaded.aggregatePlacement());

        ArmorStatusState migrated = ArmorStatusStateConfig.load(
                "{\"enabled\":false,\"aggregate\":{\"x\":11,\"y\":12},\"unknown\":true}").state();
        assertFalse(migrated.settings().enabled);
        assertEquals(11.0f, migrated.aggregatePlacement().x());
        assertEquals(HudLifecycleReducer.Phase.MIGRATED, migrated.lifecycle().phase());
    }
}
