package dev.lunarmodules.modules.onesevenvisuals;

import java.util.Objects;
import java.util.function.BooleanSupplier;
import static dev.lunarmodules.modules.onesevenvisuals.Item.Trait.*;

public final class LegacyItems {
    public record SwingInput(boolean worldPresent, boolean playerPresent, int armSwingEnd,
            float swingAtOne, float swingAtZero, boolean attackKey, boolean useKey,
            boolean usingItem, boolean hitPresentAndBlock, boolean hittingBlock) {}
    public record SwingState(boolean swinging, int ticks, float current, float previous, boolean restartAllowed, boolean blockHitFlag, boolean renderingLegacy) {}
    public record FirstPerson(Item item, float partialTicks, float equip, float nativeSwing,
                              int useCount, boolean render3D, boolean nativeBlockEqualsM01010,
                              boolean customizerDisablesEatingTransform) {}
    public enum Cosmetic { ABSENT, PRESENT_WITHOUT_PLAYER_RENDERER, PRESENT_WITH_PLAYER_RENDERER }
    public interface NativeRenderer {
        void cancelVanilla(); void renderVanilla(); void renderLegacy();
        void afterTransformsEvent(Item item, RenderMatrix matrix);
        Cosmetic cosmetic();
        /** Actual selected cosmetic mesh/model draw, after the portable cosmetic transform. */
        void renderCosmetic();
    }
    public record ThirdPerson(boolean entityIsC00767, boolean playerAndBlocking, boolean sneaking, Item item) {}
    private final int version;
    private final OneSevenVisuals.Options options;
    private final BooleanSupplier enabled;
    private boolean swinging, restartAllowed = true, blockHitFlag, renderingLegacy;
    private int swingTicks;
    private float swingCurrent, swingPrevious;
    LegacyItems(int version, OneSevenVisuals.Options options, BooleanSupplier enabled) {
        this.version = version; this.options = options; this.enabled = enabled;
    }
    public SwingState state() { return new SwingState(swinging, swingTicks, swingCurrent, swingPrevious, restartAllowed, blockHitFlag, renderingLegacy); }
    public boolean blockHitFlag() { return blockHitFlag; }
    public void blockHitFlag(boolean value) { blockHitFlag = value; }
    public boolean renderingLegacy() { return renderingLegacy; }
    public boolean blockHitHook() { return enabled.getAsBoolean() && options.get("blockHitAnimation"); }
    public void tick(SwingInput i) {
        if (!enabled.getAsBoolean() || !i.worldPresent() || !i.playerPresent() || !options.get("blockHitAnimation")) return;
        int end = i.armSwingEnd();
        int current = Math.round(i.swingAtOne() * end);
        boolean blockingAttack = i.usingItem() && i.attackKey() && i.hitPresentAndBlock();
        if (version == 1 && i.attackKey() && i.useKey() && i.hittingBlock()) blockHitFlag = true;
        if (current > 0) {
            if (current < end / 2 || !blockingAttack) {
                swingTicks = current; swinging = true; swingPrevious = i.swingAtZero(); swingCurrent = i.swingAtOne(); restartAllowed = true; return;
            }
            if (restartAllowed) { swingTicks = -1; swinging = true; }
            restartAllowed = false;
        } else if (blockingAttack) {
            if (restartAllowed || !swinging || swingTicks >= end / 2 || swingTicks < 0) { swingTicks = -1; swinging = true; }
            restartAllowed = false;
        }
        if (swinging) {
            if (++swingTicks >= end) { swingTicks = 0; swinging = false; }
        } else swingTicks = 0;
        swingPrevious = swingCurrent; swingCurrent = (float) swingTicks / end;
    }
    /** m_16106 deliberately checks the setting alone, just as the public source hook. */
    public float swingProgress(float nativeProgress, float partial) {
        if (!options.get("blockHitAnimation")) return nativeProgress;
        float delta = swingCurrent - swingPrevious;
        if (delta < 0.0F) delta++;
        return swingPrevious + delta * partial;
    }
    public boolean accepts(Item.Action action) {
        return switch (action) {
            case NONE -> true;
            case EAT -> options.get("firstPersonFood");
            case DRINK -> options.get("firstPersonPotions");
            case BLOCK -> options.get("firstPersonSword");
            case BOW -> options.get("firstPersonBow");
            default -> false;
        };
    }
    public boolean renderFirstPerson(FirstPerson f, RenderMatrix m, NativeRenderer renderer) {
        if (!enabled.getAsBoolean()) return false;
        Item item = f.item();
        if (item.is(LEGACY_M00925)) return false;
        boolean carpet = false;
        if (f.render3D()) {
            if (!options.get("firstPersonCarpet") || !f.nativeBlockEqualsM01010()) return false;
            carpet = true;
        }
        if (item.is(LEGACY_RODS_M00897_M00896) && !options.get("firstPersonFishingRod")) return false;
        if (!accepts(item.action())) return false;
        Objects.requireNonNull(renderer).cancelVanilla();
        float swing = swingProgress(f.nativeSwing(), f.partialTicks()), equip = f.equip();
        if (item.action() == Item.Action.BLOCK && swing > 0.01F && f.useCount() > 0) equip = 1.0F;
        m.push();
        try {
            if (f.useCount() > 0 && item.action() != Item.Action.NONE) {
                switch (item.action()) {
                    case EAT, DRINK -> {
                        OldItemTransforms.eat(m, f.useCount(), item.maxUseDuration(), f.partialTicks(), f.customizerDisablesEatingTransform());
                        OldItemTransforms.equip(m, equip, swing);
                    }
                    case BLOCK -> {
                        if (!(swing < 0.01F) && !options.get("blockHitAnimation")) {
                            OldItemTransforms.swing(m, swing); OldItemTransforms.equip(m, equip, swing);
                        } else { OldItemTransforms.equip(m, equip, swing); OldItemTransforms.block(m); }
                    }
                    case BOW -> { OldItemTransforms.equip(m, equip, swing); OldItemTransforms.bow(m, f.useCount(), item.maxUseDuration(), f.partialTicks()); }
                    default -> throw new AssertionError("unreachable source use action");
                }
            } else { OldItemTransforms.swing(m, swing); OldItemTransforms.equip(m, equip, swing); }
            if (!options.get("itemTransforms")) renderer.renderVanilla();
            else {
                renderer.afterTransformsEvent(item, m);
                if (version <= 5 && item.rotateAroundWhenRendering()) m.rotate(180, 0, 1, 0);
                Cosmetic cosmetic = Objects.requireNonNull(renderer.cosmetic());
                if (cosmetic != Cosmetic.ABSENT) {
                    if (cosmetic == Cosmetic.PRESENT_WITH_PLAYER_RENDERER) {
                        m.scale(2.5F, 2.5F, 2.5F); m.rotateSourceM01268(-45, 0, 1, 0);
                        m.translate(-0.56F, 0.52F, 0.71999997F); m.translate(0.58F, -0.53F, -0.77F);
                        renderer.renderCosmetic();
                    }
                } else {
                    OldItemTransforms.legacyItem(m);
                    try {
                        renderingLegacy = true;
                        if (carpet) { OldItemTransforms.carpet(m); m.translate(0.0, -0.6F, 0.0); renderer.renderVanilla(); }
                        else renderer.renderLegacy();
                    } finally { renderingLegacy = false; }
                }
            }
        } finally { m.pop(); }
        return true;
    }
    /** m_16110 modifies the caller's matrix; there is no stack ownership here. */
    public void thirdPerson(ThirdPerson f, RenderMatrix m) {
        if (!enabled.getAsBoolean() || f.entityIsC00767() || f.item() == null || f.item().is(LEGACY_EXCLUDED_F08710)) return;
        Item item = f.item(); boolean blocking = f.playerAndBlocking();
        if (blocking && options.get("blockHitAnimation")) {
            m.translate(-0.05F, 0.1F, -0.12F); m.rotate(-45, 0, 1, 0); m.rotate(-30, 1, 0, 0); m.rotate(-60, 0, 0, 1);
        }
        if (!options.get("thirdPersonHeldItems")) return;
        if (item.is(LEGACY_TOOLCLASS_OR_M00905_M00902)) {
            if (!blocking) { m.rotate(20, -1, 0, 0); m.rotate(5, 0, 0, 1); m.translate(-0.01F, 0.03F, 0.1F); }
            else { m.rotate(15, 0, 1, 0); m.translate(0.1F, 0.08F, 0.0); }
        } else if (!item.is(LEGACY_C00258)) {
            if (item.is(LEGACY_M00903)) { m.translate(0.03F, -0.05F, -0.1F); m.rotate(10, -1.5F, -1, 1); }
            else {
                m.rotate(180, 0, 0, 1); m.translate(0.0, -(f.sneaking() ? 0.695F : 0.295F), -0.03F);
                m.rotate(13.5F, 1, 0.15F, 0); m.rotate(15, 0, 0.9F, 0.8F); m.translate(0.01F, 0.0, 0.0);
            }
        }
    }
}
