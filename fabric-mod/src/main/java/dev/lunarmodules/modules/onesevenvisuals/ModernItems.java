package dev.lunarmodules.modules.onesevenvisuals;

import java.util.function.BooleanSupplier;
import static dev.lunarmodules.modules.onesevenvisuals.Item.Trait.*;

/** OneSevenItemsModern plus C_03152 and the C_04498 event's transform policy. */
public final class ModernItems {
    public static final int TRANSFORM_EVENT_PRIORITY = Integer.MAX_VALUE;
    public enum Phase { BEFORE_TRANSFORMS, AFTER_TRANSFORMS }
    public enum View { FIRST_PERSON_RIGHT, THIRD_PERSON_RIGHT, OTHER }
    public record Context(boolean localPlayerPresent, Item heldItem, boolean mainHandSwapped,
                          boolean useKey, Item offHand, Item itemInUse, boolean usingItem) {}
    public record RenderInput(Item item, View view, Phase phase, boolean renderEntityIsLocal,
                              boolean renderEntityUsingItem, Item renderEntityItemInUse) {}
    public record Vec(float x, float y, float z) {}
    public record Transform(Vec translation, Vec rotation, Float scale) {}
    public record Pair(Transform first, Transform third) {}
    public enum Kind { ROD, CARPET, TOOL, BOW, DOOR, TRAPDOOR, ANVIL_FENCE, BED, BLAZE_ROD, OTHER_BLOCK, OTHER_ITEM }
    private final int version;
    private final OneSevenVisuals.Options options;
    private final BooleanSupplier enabled;
    private boolean previousAttackKey;
    ModernItems(int version, OneSevenVisuals.Options options, BooleanSupplier enabled) {
        this.version = version; this.options = options; this.enabled = enabled;
    }
    public boolean previousAttackKey() { return previousAttackKey; }
    public boolean accepts(Item item) {
        if (!enabled.getAsBoolean()) return false;
        if (!options.get("firstPersonCarpet") && item.is(CARPET)) return false;
        if (!options.get("firstPersonFishingRod") && item.is(ROD)) return false;
        if (!options.get("firstPersonSword") && item.is(SWORD)) return false;
        if (!options.get("firstPersonPotions") && item.splashPotion()) return false;
        Item.Action action = item.action();
        if (action == Item.Action.DRINK && !options.get("firstPersonPotions")) return false;
        return action == Item.Action.EAT && !options.get("firstPersonFood") ? false : action != Item.Action.BOW || options.get("firstPersonBow");
    }
    public boolean hookM16158(Item item) { return enabled.getAsBoolean() && accepts(item); }
    public boolean hookM16159(Item item) { return enabled.getAsBoolean() && accepts(item); }
    public boolean splashPotionHook(Item item) { return item.splashPotion() && options.get("firstPersonPotions") && enabled.getAsBoolean(); }
    public boolean blockHit(Context c, Item item, boolean thirdPerson) {
        if (item == null || !c.localPlayerPresent() || c.heldItem() != item || c.mainHandSwapped()
                || !options.get("blockHitAnimation") || !enabled.getAsBoolean() || !c.useKey()) return false;
        if (thirdPerson && !options.get("thirdPersonHeldItems")) return false;
        if (c.offHand() != null && c.offHand().is(SHIELD)) return false;
        return accepts(item) && (c.itemInUse() == null || c.itemInUse().empty() || c.itemInUse() == item);
    }
    public boolean swordBlockHit(Context c, boolean thirdPerson) {
        return c.heldItem() != null && c.heldItem().is(SWORD) && blockHit(c, c.heldItem(), thirdPerson);
    }
    /** C_04582: returns the number of native bridge$swingHandVisually(0) calls (0 or 1). */
    public int attackInput(Context c, boolean attackKey, boolean hitPresentAndBlock) {
        if (!enabled.getAsBoolean()) return 0;
        if (attackKey != previousAttackKey) {
            previousAttackKey = attackKey;
            if (attackKey && blockHit(c, c.heldItem(), false)) return 1;
        }
        if (attackKey && hitPresentAndBlock) {
            Item held = c.heldItem();
            if (held != null && !held.is(SWORD) && blockHit(c, held, false)) return 1;
        }
        return 0;
    }
    public void render(Context c, RenderInput f, RenderMatrix matrix) {
        if (!enabled.getAsBoolean() || !c.localPlayerPresent() || f.view() == View.OTHER) return;
        EventTransform e = new EventTransform(version, f.view(), f.phase(), matrix);
        boolean third = f.view() == View.THIRD_PERSON_RIGHT;
        boolean transform = options.get(third ? "thirdPersonHeldItems" : "itemTransforms");
        if (!third) {
            if (!accepts(f.item())) return;
            if (c.usingItem()) {
                Item.Action action = f.item().action();
                if (transform) {
                    if (action == Item.Action.BOW) {
                        e.translate(-0.03F, 0.04F, 0.01F - (version == 5 ? 0.025F : 0.0F)); e.x(-1.3F); e.y(-7.17F);
                    } else if (action == Item.Action.EAT || action == Item.Action.DRINK) e.translate(version == 5 ? 0.07F : 0, version == 5 ? 0 : -0.1F, 0.09F);
                }
                if (action == Item.Action.BLOCK && swordBlockHit(c, false)) e.translate(0, 0, 0.07F);
            } else if (f.item().action() != Item.Action.BLOCK && swordBlockHit(c, false)) {
                if (version == 5) { e.translate(-0.39F, 0.05F, 0); e.euler(180, 100, -80); e.scale(0.9F); }
                else { e.translate(-0.15F, 0.15F, 0.12F); e.euler(-110, 15, 75); e.scale(0.95F); }
            }
        }
        if (transform) {
            Pair pair = transforms(f.item());
            Transform t = pair == null ? null : third ? pair.third() : pair.first();
            if (t != null) {
                Vec p = t.translation(), r = t.rotation();
                e.translate(p == null ? 0 : p.x(), p == null ? 0 : p.y(), p == null ? 0 : p.z());
                e.x(r == null ? 0 : r.x()); e.y(r == null ? 0 : r.y()); e.z(r == null ? 0 : r.z());
                e.scale(t.scale() == null ? 1.0F : t.scale());
            }
            if (third && options.get("blockHitAnimation")) {
                Item used = f.renderEntityItemInUse();
                boolean blocking = f.renderEntityIsLocal() ? swordBlockHit(c, true)
                        : f.renderEntityUsingItem() && used != null && used.is(SWORD) && used.action() == Item.Action.BLOCK;
                if (blocking) { e.translate(0.28F, version == 5 ? -0.15F : 0.14F, version == 5 ? 0.02F : -0.12F); e.euler(-25.31F, 63.28F, 72.77F); }
            }
        }
    }
    /** C_01874's version-5 cosmetic consumer applies this exact alternate transform. */
    public boolean cosmeticSwordTransform(Context c, boolean thirdPerson, boolean itemPresent, boolean leftHand, RenderMatrix matrix) {
        if (version == 5 && itemPresent && swordBlockHit(c, thirdPerson)) { OldItemTransforms.cosmeticSword(matrix, leftHand); return true; }
        return false;
    }
    private static final class EventTransform {
        final int version; final View view; final Phase phase; final RenderMatrix m;
        EventTransform(int version, View view, Phase phase, RenderMatrix m) { this.version = version; this.view = view; this.phase = phase; this.m = m; }
        void translate(float x, float y, float z) {
            if (phase == Phase.BEFORE_TRANSFORMS || version > 5) {
                if (version > 5 && view == View.THIRD_PERSON_RIGHT) { x = -x; float oldY = y; y = z; z = oldY; y = -y; }
                m.translate(x, y, z);
            }
        }
        void scale(float value) { if (phase == Phase.AFTER_TRANSFORMS) m.scale(value, value, value); }
        void x(float value) { if (phase == Phase.AFTER_TRANSFORMS) { if (version > 5 && view == View.FIRST_PERSON_RIGHT) value += -1.13F; m.rotate(value, 1, 0, 0); } }
        void y(float value) { if (phase == Phase.AFTER_TRANSFORMS) m.rotate(value, 0, 1, 0); }
        void z(float value) { if (phase == Phase.AFTER_TRANSFORMS) m.rotate(value, 0, 0, 1); }
        void euler(float x, float y, float z) { if (phase == Phase.AFTER_TRANSFORMS) { if (version > 5 && view == View.FIRST_PERSON_RIGHT) x += -1.13F; m.euler(x, y, z); } }
    }
    public static Kind kind(Item item) {
        if (item.is(ROD) || item.is(CARROT_ON_STICK)) return Kind.ROD;
        if (item.is(CARPET)) return Kind.CARPET;
        if (item.is(BASIC_TOOL) || item.is(SWORD) || item.is(STICK) || item.is(BONE)) return Kind.TOOL;
        if (item.is(BOW)) return Kind.BOW;
        if (item.is(DOOR)) return Kind.DOOR;
        if (item.is(TRAPDOOR)) return Kind.TRAPDOOR;
        if (item.is(ANVIL) || item.is(FENCE)) return Kind.ANVIL_FENCE;
        if (item.is(BED)) return Kind.BED;
        if (item.is(BLAZE_ROD)) return Kind.BLAZE_ROD;
        return item.cubeBlock() ? Kind.OTHER_BLOCK : Kind.OTHER_ITEM;
    }
    private static Transform t(float x, float y, float z, Float rx, Float ry, Float rz, Float scale) {
        return new Transform(new Vec(x, y, z), rx == null ? null : new Vec(rx, ry, rz), scale);
    }
    public static Pair entry(Kind kind) {
        return switch (kind) {
            case ROD -> new Pair(t(0.01F, 0.13F, -0.19F, 1.6F, 4.57F, 1.63F, 0.9F), t(0, 0, 0.11F, -13.04F, 0F, 0F, 1.05F));
            case CARPET -> new Pair(t(0, -0.26F, 0, null, null, null, null), t(0, 0.1F, 0, null, null, null, null));
            case TOOL -> new Pair(null, t(-0.02F, 0.01F, 0.05F, 19.24F, -4.24F, 2.5F, 1.05F));
            case BOW -> new Pair(null, t(0.09F, -0.05F, 0, 4.57F, 0F, 13.37F, 1.05F));
            case DOOR -> new Pair(null, t(0.04F, 0.01F, 0.01F, 10.43F, -7.17F, 13.37F, null));
            case TRAPDOOR -> new Pair(null, t(0, -0.04F, 0.01F, null, null, null, null));
            case ANVIL_FENCE -> new Pair(null, t(0.16F, 0, -0.11F, -13.04F, -18.91F, -86.41F, null));
            case BED -> new Pair(null, t(0.03F, -0.04F, -0.09F, 60.33F, -39.46F, -10.11F, null));
            case BLAZE_ROD -> new Pair(null, t(0.16F, -0.07F, -0.04F, 30.98F, -104.02F, 22.17F, 0.7F));
            case OTHER_BLOCK -> new Pair(null, t(0, 0, 0.04F, -6F, 0F, 0F, 1.05F));
            case OTHER_ITEM -> new Pair(t(-0.01F, -0.01F, -0.02F, 1.63F, 4.57F, 0F, null), t(0.05F, -0.01F, -0.01F, 22.17F, -10.11F, 16F, null));
        };
    }
    public static Pair transforms(Item item) {
        if (item == null) return null;
        Kind kind = kind(item); Pair specific = entry(kind);
        if (kind == Kind.OTHER_BLOCK || kind == Kind.OTHER_ITEM || specific.first() != null && specific.third() != null) return specific;
        Pair fallback = entry(item.cubeBlock() ? Kind.OTHER_BLOCK : Kind.OTHER_ITEM);
        return new Pair(specific.first() == null ? fallback.first() : specific.first(), specific.third() == null ? fallback.third() : specific.third());
    }
}
