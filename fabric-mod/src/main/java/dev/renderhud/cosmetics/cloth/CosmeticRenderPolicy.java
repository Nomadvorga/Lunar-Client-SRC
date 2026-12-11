package dev.renderhud.cosmetics.cloth;

import java.util.ArrayList;
import java.util.List;

/** Source-backed decisions; the Minecraft adapter supplies the player and model facts. */
public final class CosmeticRenderPolicy {
    public enum ArmorSlot { HEAD, CHEST, LEGS, FEET }
    public record GlobalSettings(boolean renderClothCloaks, boolean showCloakOnElytra,
                                 boolean scaleHatWithSkinLayer) {
        public static final GlobalSettings DEFAULT = new GlobalSettings(true, true, true);
    }
    public record CloakState(boolean invisible, boolean spectator, boolean invisibleToViewer,
                             boolean elytraEquipped, boolean emoteAllowsCape) {}
    /** Model facts are supplied by the decoder; category alone cannot establish armor/height support. */
    public record OptionFacts(boolean cloak, boolean pet, boolean hasHeightRange,
                              boolean armorAdjustmentEnabled, ArmorSlot armorSlot) {}

    private CosmeticRenderPolicy() {}

    public static boolean usesCloth(CosmeticRenderSettings settings, GlobalSettings global) {
        return global.renderClothCloaks && settings.clothCloak();
    }

    /** Original built-in option order; custom model options follow these in the web provider. */
    public static List<String> offeredOptions(OptionFacts facts) {
        List<String> options = new ArrayList<>();
        if (facts.cloak) options.add("showClothCloaksForOthers");
        if (facts.armorAdjustmentEnabled && facts.armorSlot != null) {
            options.add(switch (facts.armorSlot) {
                case HEAD -> "showHatAboveHelmet";
                case CHEST -> "showOverChestplate";
                case LEGS -> "showOverLeggings";
                case FEET -> "showOverBoots";
            });
        }
        if (facts.pet) options.add("flipArm");
        if (facts.hasHeightRange) options.add("cosmeticHeight");
        return List.copyOf(options);
    }

    /** showCloakOnElytra controls the elytra texture, and does not bypass this visibility test. */
    public static boolean clothVisible(CosmeticRenderSettings settings, GlobalSettings global,
                                       CloakState state) {
        return usesCloth(settings, global) && !state.invisible && !state.spectator
                && !state.invisibleToViewer && !state.elytraEquipped && state.emoteAllowsCape;
    }

    /**
     * Whether a model transform carrying HELMET/CHESTPLATE/LEGGINGS/BOOTS applies.
     * This is not a blanket visibility rule for the cosmetic.
     * suppressedState is the original state bridge's OOOCHRCHHIOOHICCOICIHIHOHRRCOR().
     */
    public static boolean armorTransform(CosmeticRenderSettings settings, ArmorSlot slot,
                                         boolean hasPlayer, boolean suppressedState, boolean armorPresent) {
        if (!hasPlayer || suppressedState || !armorPresent) return false;
        return switch (slot) {
            case HEAD -> settings.showHatsOverHelmet();
            case CHEST -> settings.showOverChestplate();
            case LEGS -> settings.showOverLeggings();
            case FEET -> settings.showOverBoots();
        };
    }

    /** The original SKIN_LAYER predicate; skinLayerEligible comes from the skin-layer module. */
    public static boolean skinLayerTransform(CosmeticRenderSettings settings, boolean hasPlayer,
                                             boolean suppressedState, boolean helmetPresent,
                                             boolean skinLayerEligible) {
        return hasPlayer && !suppressedState && skinLayerEligible && settings.showHatsOverSkinlayer()
                && !armorTransform(settings, ArmorSlot.HEAD, hasPlayer, suppressedState, helmetPresent);
    }

    /** Legacy context, or the modern renderer branch with an inverted Y axis. */
    public static double hatHeightTranslation(CosmeticRenderSettings settings, boolean rendersAsHat,
                                              boolean hasPlayer, boolean invertedY) {
        if (!rendersAsHat || !hasPlayer) return 0;
        return (double) (invertedY ? -settings.hatHeightOffset() : settings.hatHeightOffset()) * 0.1;
    }

    /** Original early gates before generating a cloak-derived elytra texture. */
    public static boolean cloakTextureOnElytra(GlobalSettings global, boolean hasPlayer,
                                               boolean cloakCanShow, boolean textureAvailable,
                                               boolean hasExcludedCustomAnimation) {
        return global.showCloakOnElytra && hasPlayer && cloakCanShow && textureAvailable
                && !hasExcludedCustomAnimation;
    }
}
