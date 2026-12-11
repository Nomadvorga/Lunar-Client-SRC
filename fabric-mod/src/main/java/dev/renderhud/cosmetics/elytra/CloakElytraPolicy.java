package dev.renderhud.cosmetics.elytra;

import java.util.Objects;

/** Pure inputs to the original texture replacement factory; native code supplies player/resource state. */
public final class CloakElytraPolicy {
    private CloakElytraPolicy() {}

    public static final boolean DEFAULT_SHOW_CLOAK_ON_ELYTRA = true;

    public record Inputs(boolean showCloakOnElytra, boolean playerBridge, boolean cloakEquipped,
                         boolean categoryVisible, boolean sourceTexturePresent, boolean shaderCloak) {}
    public enum Eligibility { ELIGIBLE, DISABLED, NOT_PLAYER, NO_CLOAK, HIDDEN_CATEGORY, SOURCE_UNAVAILABLE, SHADER_CLOAK }
    public enum Action { KEEP_ORIGINAL_TEXTURE, REQUEST_CONVERSION, USE_CONVERTED_TEXTURE }

    public static Eligibility eligibility(Inputs input) {
        Objects.requireNonNull(input, "input");
        if (!input.showCloakOnElytra()) return Eligibility.DISABLED;
        if (!input.playerBridge()) return Eligibility.NOT_PLAYER;
        if (!input.cloakEquipped()) return Eligibility.NO_CLOAK;
        if (!input.categoryVisible()) return Eligibility.HIDDEN_CATEGORY;
        if (!input.sourceTexturePresent()) return Eligibility.SOURCE_UNAVAILABLE;
        if (input.shaderCloak()) return Eligibility.SHADER_CLOAK;
        return Eligibility.ELIGIBLE;
    }

    public static Action action(Inputs input, boolean convertedTextureReady) {
        if (eligibility(input) != Eligibility.ELIGIBLE) return Action.KEEP_ORIGINAL_TEXTURE;
        return convertedTextureReady ? Action.USE_CONVERTED_TEXTURE : Action.REQUEST_CONVERSION;
    }

    /** Original factory drops the source namespace and prefixes its path in the lunar namespace. */
    public static String convertedResource(String sourceResource) {
        Objects.requireNonNull(sourceResource, "sourceResource");
        int colon = sourceResource.indexOf(':');
        if (colon <= 0 || colon == sourceResource.length() - 1)
            throw new IllegalArgumentException("Expected namespace:path");
        return "lunar:elytra_" + sourceResource.substring(colon + 1);
    }

    public static String vanillaTemplate(int originalMcVersion) {
        return "minecraft:textures/entity/" + (originalMcVersion >= 26 ? "equipment/wings/elytra.png" : "elytra.png");
    }
}
