package dev.renderhud.cosmetics.render;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.deobfuscated.model.ModelModules;
import dev.renderhud.deobfuscated.model.SkinNative;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

import java.util.Locale;

/** Original transform-array order, then condition-enum order within each values object. */
final class NativeCosmeticTransforms {
    private static final String[] CONDITIONS = {"world", "gui", "player", "first_person", "third_person",
            "helmet", "chestplate", "leggings", "boots", "skin_layer", "none"};
    record Facts(boolean gui, boolean previewPlayer, boolean hasPlayer, boolean firstPerson,
                 boolean suppressed, boolean helmet, boolean chest, boolean legs, boolean boots,
                 boolean skinLayerEligible) {}

    private NativeCosmeticTransforms() {}

    static void apply(JsonObject definition, CosmeticRenderSettings settings, NativeCosmeticContext context,
                      MatrixStack matrices) {
        // Preview models have no owner entity; never borrow the live player's skin-layer state.
        var facts = new Facts(context.gui, context.previewPlayer, context.player != null, false, false,
                NativeCosmeticContext.present(context.state.equippedHeadStack),
                NativeCosmeticContext.present(context.state.equippedChestStack),
                NativeCosmeticContext.present(context.state.equippedLegsStack),
                NativeCosmeticContext.present(context.state.equippedFeetStack), skinLayerEligible(context));
        apply(definition, settings, facts, matrices);
    }

    static boolean skinLayerEligible(NativeCosmeticContext context) {
        if (context.gui || context.entity == null || context.player == null || !context.player.head.visible || !context.state.hatVisible) return false;
        var input = SkinNative.player(context.entity); var owner = ModelModules.SKINS;
        return owner.shouldRender(input, SkinNative.local())
                && (!input.wearingSkull() || input.helmetHiddenByLimb() || input.helmetHiddenByOtherModule())
                && owner.hasHatPixels(input)
                && owner.head(input).isPresent();
    }

    static void apply(JsonObject definition, CosmeticRenderSettings settings, Facts facts, MatrixStack matrices) {
        if (!definition.has("transformations")) return;
        for (JsonElement raw : definition.getAsJsonArray("transformations"))
            applyTransform(raw.getAsJsonObject(), settings, facts, matrices, 0);
    }

    private static void applyTransform(JsonObject transform, CosmeticRenderSettings settings, Facts facts,
                                       MatrixStack matrices, int depth) {
        if (depth > 32) throw new IllegalArgumentException("Original transform nesting exceeds native limit");
        if (!transform.has("transformType")) return; // Original decoder logs and skips this form.
        String type = transform.get("transformType").getAsString().toLowerCase(Locale.ROOT);
        if (!type.equals("scale") && !type.equals("translate") && !type.equals("rotate") && !type.equals("mixed"))
            throw new UnsupportedOperationException("Unsupported original transform: " + type);
        JsonObject values = transform.getAsJsonObject("values");
        boolean conditional = false;
        for (String condition : CONDITIONS) if (values.has(condition)) {
            conditional = true;
            if (applies(condition, settings, facts) && !type.equals("mixed"))
                applyValue(type, values.getAsJsonObject(condition), matrices);
        }
        if (conditional || !values.has("x") || !values.has("y") || !values.has("z")) return;
        // The original fallback ignores the serialized 'condition' field and uses NONE.
        if (type.equals("mixed")) {
            for (JsonElement raw : transform.getAsJsonArray("transformations"))
                applyTransform(raw.getAsJsonObject(), settings, facts, matrices, depth + 1);
        } else applyValue(type, values, matrices);
    }

    static boolean applies(String condition, CosmeticRenderSettings settings, Facts facts) {
        boolean playerContext = facts.hasPlayer && (!facts.gui || facts.previewPlayer);
        return switch (condition) {
            case "world" -> !facts.gui && !facts.hasPlayer;
            case "gui" -> facts.gui && !facts.hasPlayer && !facts.previewPlayer;
            case "player" -> playerContext;
            case "third_person" -> playerContext && !facts.firstPerson;
            case "first_person" -> playerContext && facts.firstPerson;
            case "helmet" -> playerContext && armor(settings, facts, CosmeticRenderPolicy.ArmorSlot.HEAD, facts.helmet);
            case "chestplate" -> playerContext && armor(settings, facts, CosmeticRenderPolicy.ArmorSlot.CHEST, facts.chest);
            case "leggings" -> playerContext && armor(settings, facts, CosmeticRenderPolicy.ArmorSlot.LEGS, facts.legs);
            case "boots" -> playerContext && armor(settings, facts, CosmeticRenderPolicy.ArmorSlot.FEET, facts.boots);
            case "skin_layer" -> playerContext && CosmeticRenderPolicy.skinLayerTransform(settings, facts.hasPlayer,
                    facts.suppressed, facts.helmet, facts.skinLayerEligible);
            case "none" -> true;
            default -> throw new IllegalArgumentException("Unknown original transform condition: " + condition);
        };
    }

    private static boolean armor(CosmeticRenderSettings settings, Facts facts,
                                 CosmeticRenderPolicy.ArmorSlot slot, boolean present) {
        return CosmeticRenderPolicy.armorTransform(settings, slot, facts.hasPlayer, facts.suppressed, present);
    }

    private static void applyValue(String type, JsonObject values, MatrixStack matrices) {
        float x = finite(values, "x"), y = finite(values, "y"), z = finite(values, "z");
        switch (type) {
            case "scale" -> matrices.scale(x, y, z);
            case "translate" -> matrices.translate(x, y, z);
            case "rotate" -> {
                // Original modern Matrix4f path uses ordered Euler components (axis * angle).
                float angle = finite(values, "angle");
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(x * angle));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(y * angle));
                matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(z * angle));
            }
            default -> throw new IllegalArgumentException(type);
        }
    }

    private static float finite(JsonObject object, String name) {
        if (!object.has(name)) throw new IllegalArgumentException("Original transform is missing " + name);
        float value = object.get(name).getAsFloat();
        if (!Float.isFinite(value)) throw new IllegalArgumentException("Non-finite original transform " + name);
        return value;
    }
}
