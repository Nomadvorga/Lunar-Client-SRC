package dev.lunarmodules.modules.onesevenvisuals;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Parent and four original children, retaining independent enablement and runtime state. */
public final class OneSevenVisuals {
    public static final String ID = "ONE_SEVEN_VISUALS";
    public static final float MIN_SNEAK_SPEED = 0.0F, MAX_SNEAK_SPEED = 2.0F;
    public static final List<String> ITEM_KEYS = List.of("blockHitAnimation", "itemTransforms", "thirdPersonHeldItems", "firstPersonCarpet", "firstPersonFishingRod", "firstPersonSword", "firstPersonPotions", "firstPersonFood", "firstPersonBow");
    public static final List<String> ANIMATION_KEYS = List.of("healthAnimation", "glintAnimation", "hurtCameraShake", "sneakAnimation", "sneakEyeHeight");
    public static final Set<String> CHILD_IDS = Set.of("ONE_SEVEN_ITEMS_LEGACY", "ONE_SEVEN_ANIMATIONS_LEGACY", "ONE_SEVEN_ITEMS_MODERN", "ONE_SEVEN_ANIMATIONS_MODERN");
    public static final class Options {
        private boolean enabled;
        private final Map<String, Boolean> flags = new LinkedHashMap<>();
        private float sneakSpeed = 1.0F;
        private final boolean defaultEnabled;
        Options(boolean enabled, List<String> keys) {
            this.defaultEnabled = enabled; this.enabled = enabled; keys.forEach(key -> flags.put(key, true));
        }
        public boolean enabled() { return enabled; }
        public void enabled(boolean value) { enabled = value; }
        public boolean get(String key) {
            Boolean value = flags.get(key); if (value == null) throw new IllegalArgumentException("Unknown original option: " + key); return value;
        }
        public void set(String key, boolean value) { get(key); flags.put(key, value); }
        public float sneakSpeed() { return sneakSpeed; }
        public void sneakSpeed(float value) { sneakSpeed = value; }
        public OptionSnapshot save() { return new OptionSnapshot(enabled, Map.copyOf(flags), sneakSpeed); }
        public void load(OptionSnapshot value) {
            value.flags().forEach(this::set); enabled = value.enabled(); sneakSpeed = value.sneakSpeed();
        }
        public void reset() { enabled = defaultEnabled; flags.replaceAll((key, value) -> true); sneakSpeed = 1.0F; }
    }
    public record OptionSnapshot(boolean enabled, Map<String, Boolean> flags, float sneakSpeed) {
        public OptionSnapshot { flags = Map.copyOf(flags); }
    }
    public record Configuration(boolean enabled, boolean useItemWhileDigging, boolean alwaysSwing,
            OptionSnapshot legacyItems, OptionSnapshot legacyAnimations, OptionSnapshot modernItems, OptionSnapshot modernAnimations) {}
    private final int version;
    private final boolean originalSupportPredicate;
    public final Options legacyItemsOptions = new Options(true, ITEM_KEYS), modernItemsOptions = new Options(false, ITEM_KEYS);
    public final Options legacyAnimationsOptions = new Options(true, ANIMATION_KEYS), modernAnimationsOptions = new Options(false, ANIMATION_KEYS);
    public final LegacyItems legacyItems;
    public final ModernItems modernItems;
    public final SneakAnimation legacySneak, modernSneak;
    private boolean enabled = true, useItemWhileDigging = true, alwaysSwing = true;

    /** supportPredicate is C_04303.m_26565(IOOHHIHIRCOIRRCRROCHIOHIHHRCCH), supplied exactly by the adapter. */
    public OneSevenVisuals(int version, boolean supportPredicate) {
        this.version = version; this.originalSupportPredicate = supportPredicate;
        legacyItems = new LegacyItems(version, legacyItemsOptions, () -> childEnabled(false, false));
        modernItems = new ModernItems(version, modernItemsOptions, () -> childEnabled(true, false));
        legacySneak = new SneakAnimation(version); modernSneak = new SneakAnimation(version);
    }
    public boolean enabled() { return enabled && originalSupportPredicate; }
    public void enabled(boolean value) { enabled = value; }
    public boolean alwaysSwing() { return enabled() && alwaysSwing; }
    public boolean useItemWhileDigging() { return enabled() && useItemWhileDigging; }
    public void alwaysSwing(boolean value) { alwaysSwing = value; }
    public void useItemWhileDigging(boolean value) { useItemWhileDigging = value; }
    public List<String> children() {
        return version > 1 ? List.of("ONE_SEVEN_ANIMATIONS_MODERN", "ONE_SEVEN_ITEMS_MODERN") : version == 1 ? List.of("ONE_SEVEN_ANIMATIONS_LEGACY", "ONE_SEVEN_ITEMS_LEGACY") : List.of();
    }
    public boolean childEnabled(boolean modern, boolean animations) {
        Options options = modern ? (animations ? modernAnimationsOptions : modernItemsOptions) : (animations ? legacyAnimationsOptions : legacyItemsOptions);
        return enabled() && (modern ? version > 1 : version == 1) && options.enabled();
    }
    public boolean healthAnimation(boolean modern) { return childEnabled(modern, true) && animationOptions(modern).get("healthAnimation"); }
    public boolean hurtCameraShake(boolean modern) { return childEnabled(modern, true) && animationOptions(modern).get("hurtCameraShake"); }
    public boolean modernGlintHook() { return childEnabled(true, true) && modernAnimationsOptions.get("glintAnimation"); }
    public boolean glintListenerRegistered(boolean modern) { return modern ? version == 5 : version == 1; }
    /** Raw UI predicates passed to m_12681 (they are not runtime rendering gates). */
    public boolean glintPriorityPanelPredicate(boolean glintColorizerEnabled) { return !glintColorizerEnabled; }
    public boolean sneakingPanelPredicate(boolean modern) { return !animationOptions(modern).get("sneakAnimation"); }
    public boolean sneakEyeHeightOptionVisible() { return version >= 6; }
    public boolean glintPriorityVersionVisible(boolean modern) { return !modern || version <= 5; }
    /** useItemWhileDigging UI equality is to a different enum than the parent support exclusion. */
    public boolean useItemWhileDiggingOptionVisible(boolean exactIHRHCIIRRORCHOCRIHHHCRIRRIOHOO) { return exactIHRHCIIRRORCHOCRIHHHCRIRRIOHOO; }
    public boolean renderGlint(boolean modern, GlintAnimation.Input input, GlintAnimation.Backend backend) {
        if (!childEnabled(modern, true) || !glintListenerRegistered(modern)) return input.cancelled();
        return GlintAnimation.render(input, animationOptions(modern).get("glintAnimation"), backend);
    }
    private Options animationOptions(boolean modern) { return modern ? modernAnimationsOptions : legacyAnimationsOptions; }
    public void sneakTick(boolean modern, float sourceModernAnimationSpeed) {
        if (!childEnabled(modern, true)) return;
        SneakAnimation helper = modern ? modernSneak : legacySneak;
        helper.speedChanged(animationOptions(modern).sneakSpeed());
        helper.tick(sourceModernAnimationSpeed);
    }
    public SneakAnimation.EyeResult eyeHeight(boolean modern, SneakAnimation.EyeInput input) {
        if (!childEnabled(modern, true)) return new SneakAnimation.EyeResult(false, input.eyeHeight());
        Options options = animationOptions(modern);
        return (modern ? modernSneak : legacySneak).eyeHeight(input, options.get("sneakAnimation"), options.get("sneakEyeHeight"));
    }
    public Configuration save() { return new Configuration(enabled, useItemWhileDigging, alwaysSwing, legacyItemsOptions.save(), legacyAnimationsOptions.save(), modernItemsOptions.save(), modernAnimationsOptions.save()); }
    public void load(Configuration c) {
        enabled = c.enabled(); useItemWhileDigging = c.useItemWhileDigging(); alwaysSwing = c.alwaysSwing();
        legacyItemsOptions.load(c.legacyItems()); legacyAnimationsOptions.load(c.legacyAnimations());
        modernItemsOptions.load(c.modernItems()); modernAnimationsOptions.load(c.modernAnimations());
        legacySneak.speedChanged(legacyAnimationsOptions.sneakSpeed()); modernSneak.speedChanged(modernAnimationsOptions.sneakSpeed());
    }
    /** The source has no disable/reset override clearing swing, sneak, or attack-key history. */
    public void resetConfiguration() {
        enabled = useItemWhileDigging = alwaysSwing = true;
        legacyItemsOptions.reset(); modernItemsOptions.reset(); legacyAnimationsOptions.reset(); modernAnimationsOptions.reset();
        legacySneak.speedChanged(1.0F); modernSneak.speedChanged(1.0F);
    }
}
