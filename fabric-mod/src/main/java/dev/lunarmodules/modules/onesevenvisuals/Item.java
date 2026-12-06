package dev.lunarmodules.modules.onesevenvisuals;

import java.util.Set;

/** The adapter supplies native class/identity predicates; no registry-name heuristics. */
public record Item(Set<Trait> traits, Action action, int maxUseDuration, boolean splashPotion,
                   boolean cubeBlock, boolean empty, boolean rotateAroundWhenRendering) {
    public Item { traits = Set.copyOf(traits); }
    public enum Action { NONE, EAT, DRINK, BLOCK, BOW, OTHER }
    public enum Trait {
        ROD, CARROT_ON_STICK, CARPET, BASIC_TOOL, SWORD, STICK, BONE, BOW, DOOR,
        TRAPDOOR, ANVIL, FENCE, BED, BLAZE_ROD, SHIELD,
        LEGACY_M00925, LEGACY_RODS_M00897_M00896, LEGACY_EXCLUDED_F08710,
        LEGACY_TOOLCLASS_OR_M00905_M00902, LEGACY_C00258, LEGACY_M00903
    }
    public boolean is(Trait trait) { return traits.contains(trait); }
}
