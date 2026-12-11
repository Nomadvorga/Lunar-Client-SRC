package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.cosmetics.indexed.IndexedDefinitions;
import dev.renderhud.cosmetics.indexed.IndexedPose;
import dev.renderhud.cosmetics.indexed.IndexedTransform;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/** Native consumer of the supplemental sparse profile, separate from primary expanded HAT placement. */
final class NativeIndexedCosmeticPose {
    // Explicit modern source branch policy, not a Minecraft protocol number or Molang version query.
    static final int SOURCE_VERSION_INDEX = 8;
    static final String EVIDENCE = "Indexed placement uses SUPPLEMENTAL_SPARSE; main-JAR expanded parity is unestablished";

    /** Nullable conditions retain unmapped bridge queries. Only inputs needed by this plan are required. */
    record Facts(boolean playerPresent, boolean invisible, boolean visiblyCrouching,
                 Boolean visibleArmor, Boolean fastRender, Boolean helmetCondition,
                 Boolean chestplateCondition, Boolean skinLayerCondition, Boolean globalHelmetScale) {}

    private NativeIndexedCosmeticPose() {}

    static boolean renderAsHat(String category) {
        return switch (category) {
            case "hat", "bandanna", "mask", "glasses" -> true;
            case "belts", "backpack", "neckwear", "bodywear" -> false;
            default -> throw new UnsupportedOperationException("Unrecovered indexed render category: " + category);
        };
    }

    static Facts facts(IndexedDefinitions.Definition definition, NativeCosmeticContext context) {
        boolean player = context.player != null;
        if (!player) return new Facts(false, false, false, false, false, false, false, false, null);
        boolean head = NativeCosmeticContext.present(context.state.equippedHeadStack);
        boolean chest = NativeCosmeticContext.present(context.state.equippedChestStack)
                && !context.chestLayer(EquipmentModel.LayerType.WINGS);
        boolean legs = NativeCosmeticContext.present(context.state.equippedLegsStack);
        Boolean armor = switch (definition.bodyPart()) {
            case HEAD -> head ? null : Boolean.FALSE;
            case BODY -> chest ? null : Boolean.FALSE;
            case LEFT_LEG, RIGHT_LEG -> legs ? null : Boolean.FALSE;
            case LEFT_ARM, RIGHT_ARM -> Boolean.FALSE;
        };
        // Occupancy cannot establish visibility through Apollo limbs / armor-hiding modules.
        // Independent previews have no owner skin-layer replacement; world owners use actual eligibility.
        Boolean skin = context.gui || definition.skinLayerFit() == null ? Boolean.FALSE
                : context.entity == null || NativeCosmeticTransforms.skinLayerEligible(context) ? null : Boolean.FALSE;
        return new Facts(true, context.state.invisible || context.state.invisibleToPlayer || context.state.spectator,
                context.state.isInSneakingPose, armor, null, head ? null : Boolean.FALSE,
                chest ? null : Boolean.FALSE, skin, null);
    }

    static IndexedPose.Plan plan(IndexedDefinitions.Definition definition, IndexedPose.Bounds bounds,
                                String category, JsonObject metadata, CosmeticRenderSettings settings, Facts facts) {
        boolean hat = renderAsHat(category);
        boolean showArmor = switch (definition.bodyPart()) {
            case HEAD -> settings.showHatsOverHelmet();
            case BODY -> settings.showOverChestplate();
            case LEFT_LEG, RIGHT_LEG -> settings.showOverLeggings();
            case LEFT_ARM, RIGHT_ARM -> true;
        };
        boolean activePlayer = facts.playerPresent() && !facts.invisible();
        boolean armor = activePlayer && definition.bodyPart().hasArmorSlot()
                && require(facts.visibleArmor(), "visible armor in " + definition.bodyPart() + " attachment slot (including Apollo/armor-hiding state)");
        boolean fast = armor && require(facts.fastRender(), "source fast-render setting");
        boolean helmet = activePlayer && definition.bodyPart() == IndexedDefinitions.BodyPart.HEAD
                && settings.showHatsOverHelmet() && require(facts.helmetCondition(), "HELMET condition / ijltsdbahhqjgn guard");
        boolean globalHelmet = helmet && require(facts.globalHelmetScale(), "global helmet-scale setting");
        boolean chest = activePlayer && definition.bodyPart() != IndexedDefinitions.BodyPart.HEAD
                && settings.showOverChestplate() && require(facts.chestplateCondition(), "CHESTPLATE condition / ijltsdbahhqjgn guard");
        boolean skin = activePlayer && definition.skinLayerFit() != null && settings.showHatsOverSkinlayer()
                && require(facts.skinLayerCondition(), "SKIN_LAYER condition / ijltsdbahhqjgn and hat-render-state guards");
        if (!Float.isFinite(settings.hatHeightOffset())) throw new IllegalArgumentException("Non-finite indexed hat height");
        Boolean metadataHelmet = metadata.has("scaleWithHelmet") && !metadata.get("scaleWithHelmet").isJsonNull()
                ? metadata.get("scaleWithHelmet").getAsBoolean() : null;
        // This path renders ordinary biped poses; emote selection/bones remain a separate boundary.
        var eligibility = new IndexedPose.Eligibility(facts.playerPresent(), facts.invisible(), false,
                true, armor, showArmor, fast);
        var context = new IndexedPose.Context(SOURCE_VERSION_INDEX, hat, eligibility, false,
                facts.playerPresent(), facts.visiblyCrouching(), settings.hatHeightOffset(), metadataHelmet,
                globalHelmet, helmet, chest, skin);
        return IndexedPose.plan(definition, bounds, context);
    }

    private static boolean require(Boolean value, String input) {
        if (value == null) throw new UnsupportedOperationException("Indexed SUPPLEMENTAL_SPARSE requires native " + input);
        return value;
    }

    static void apply(IndexedPose.Plan plan, ModelPart nativePart, MatrixStack matrices) {
        if (!plan.eligible()) throw new IllegalArgumentException("Rejected indexed plan: " + plan.rejection());
        var local = new Matrix4f();
        apply(local, plan.beforeAttachment());
        switch (plan.attachment()) {
            case NATIVE_PART -> {
                if (nativePart == null) throw new UnsupportedOperationException("Missing indexed native attachment: " + plan.bodyPart());
                var posed = new MatrixStack(); nativePart.rotate(posed);
                local.mul(posed.peek().getPositionMatrix());
            }
            case EMOTE_BONE -> throw new UnsupportedOperationException("Indexed emote bone requires its actual source matrix: " + plan.emoteBone());
            case NONE -> { }
        }
        apply(local, plan.local());
        matrices.peek().getPositionMatrix().mul(local);
        // Sparse armor fitting can be nonuniform. Preserve the caller normal and append inverse transpose.
        matrices.peek().getNormalMatrix().mul(new Matrix3f(local).invert().transpose());
    }

    private static void apply(Matrix4f matrix, IndexedTransform transform) {
        for (var operation : transform.operations()) {
            if (operation instanceof IndexedTransform.Translate t) matrix.translate(t.x(), t.y(), t.z());
            else if (operation instanceof IndexedTransform.Scale s) matrix.scale(s.x(), s.y(), s.z());
            else if (operation instanceof IndexedTransform.Rotate r) {
                if (r.form() == IndexedTransform.RotationForm.AXIS_MATRIX) {
                    switch (r.axis()) {
                        case X -> matrix.rotateX(r.radians());
                        case Y -> matrix.rotateY(r.radians());
                        case Z -> matrix.rotateZ(r.radians());
                    }
                } else {
                    var rotation = new Quaternionf();
                    switch (r.axis()) {
                        case X -> rotation.rotationX(r.radians());
                        case Y -> rotation.rotationY(r.radians());
                        case Z -> rotation.rotationZ(r.radians());
                    }
                    matrix.rotate(rotation);
                }
            }
        }
    }
}
