package dev.renderhud.cosmetics.cloth;

import com.google.gson.JsonObject;

/** Per-equipped-cosmetic metadata, with defaults from the original CosmeticSettings. */
public record CosmeticRenderSettings(boolean clothCloak, boolean showHatsOverHelmet,
        boolean showOverChestplate, boolean showOverLeggings, boolean showOverBoots,
        boolean showHatsOverSkinlayer, boolean flipShoulder, float hatHeightOffset) {
    public static final CosmeticRenderSettings DEFAULT =
            new CosmeticRenderSettings(false, true, true, true, true, true, false, 0);

    public static CosmeticRenderSettings fromMetadata(JsonObject metadata) {
        if (metadata == null) return DEFAULT;
        return new CosmeticRenderSettings(bool(metadata, "clothCloak", false),
                bool(metadata, "showHatsOverHelmet", true), bool(metadata, "showOverChestplate", true),
                bool(metadata, "showOverLeggings", true), bool(metadata, "showOverBoots", true),
                bool(metadata, "showHatsOverSkinlayer", true), bool(metadata, "flipShoulder", false),
                metadata.has("hatHeightOffset") ? metadata.get("hatHeightOffset").getAsFloat() : 0);
    }

    /** Original option IDs differ from their persisted metadata keys. */
    public static String metadataKeyForOption(String optionId) {
        return switch (optionId) {
            case "showClothCloaksForOthers" -> "clothCloak";
            case "flipArm" -> "flipShoulder";
            case "cosmeticHeight" -> "hatHeightOffset";
            case "showHatAboveHelmet" -> "showHatsOverHelmet";
            case "showHatsOverHelmet", "showOverChestplate", "showOverLeggings", "showOverBoots" -> optionId;
            default -> throw new IllegalArgumentException("Unrecovered cosmetic option: " + optionId);
        };
    }

    private static boolean bool(JsonObject object, String key, boolean fallback) {
        return object.has(key) ? object.get(key).getAsBoolean() : fallback;
    }
}
